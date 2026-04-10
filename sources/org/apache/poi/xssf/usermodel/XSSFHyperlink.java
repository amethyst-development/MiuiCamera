package org.apache.poi.xssf.usermodel;

import androidx.core.net.MailTo;
import java.net.URI;
import java.net.URISyntaxException;
import org.apache.poi.openxml4j.opc.PackagePart;
import org.apache.poi.openxml4j.opc.PackageRelationship;
import org.apache.poi.ss.usermodel.Hyperlink;
import org.apache.poi.ss.util.CellReference;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTHyperlink;

/* JADX INFO: loaded from: classes7.dex */
public class XSSFHyperlink implements Hyperlink {
    private CTHyperlink _ctHyperlink;
    private PackageRelationship _externalRel;
    private String _location;
    private int _type;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XSSFHyperlink(int i10) {
        this._type = i10;
        this._ctHyperlink = CTHyperlink.Factory.newInstance();
    }

    private CellReference buildCellReference() {
        return new CellReference(this._ctHyperlink.getRef());
    }

    private void validate(String str) {
        int i10 = this._type;
        if (i10 == 1 || i10 == 3 || i10 == 4) {
            try {
                new URI(str);
            } catch (URISyntaxException e) {
                IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Address of hyperlink must be a valid URI");
                illegalArgumentException.initCause(e);
                throw illegalArgumentException;
            }
        }
    }

    public void generateRelationIfNeeded(PackagePart packagePart) {
        if (this._externalRel == null && needsRelationToo()) {
            this._ctHyperlink.setId(packagePart.addExternalRelationship(this._location, XSSFRelation.SHEET_HYPERLINKS.getRelation()).getId());
        }
    }

    @Override // org.apache.poi.common.usermodel.Hyperlink
    public String getAddress() {
        return this._location;
    }

    public CTHyperlink getCTHyperlink() {
        return this._ctHyperlink;
    }

    public String getCellRef() {
        return this._ctHyperlink.getRef();
    }

    @Override // org.apache.poi.ss.usermodel.Hyperlink
    public int getFirstColumn() {
        return buildCellReference().getCol();
    }

    @Override // org.apache.poi.ss.usermodel.Hyperlink
    public int getFirstRow() {
        return buildCellReference().getRow();
    }

    @Override // org.apache.poi.common.usermodel.Hyperlink
    public String getLabel() {
        return this._ctHyperlink.getDisplay();
    }

    @Override // org.apache.poi.ss.usermodel.Hyperlink
    public int getLastColumn() {
        return buildCellReference().getCol();
    }

    @Override // org.apache.poi.ss.usermodel.Hyperlink
    public int getLastRow() {
        return buildCellReference().getRow();
    }

    public String getLocation() {
        return this._ctHyperlink.getLocation();
    }

    public String getTooltip() {
        return this._ctHyperlink.getTooltip();
    }

    @Override // org.apache.poi.common.usermodel.Hyperlink
    public int getType() {
        return this._type;
    }

    public boolean needsRelationToo() {
        return this._type != 2;
    }

    @Override // org.apache.poi.common.usermodel.Hyperlink
    public void setAddress(String str) {
        validate(str);
        this._location = str;
        if (this._type == 2) {
            setLocation(str);
        }
    }

    public void setCellReference(String str) {
        this._ctHyperlink.setRef(str);
    }

    @Override // org.apache.poi.ss.usermodel.Hyperlink
    public void setFirstColumn(int i10) {
        this._ctHyperlink.setRef(new CellReference(getFirstRow(), i10).formatAsString());
    }

    @Override // org.apache.poi.ss.usermodel.Hyperlink
    public void setFirstRow(int i10) {
        this._ctHyperlink.setRef(new CellReference(i10, getFirstColumn()).formatAsString());
    }

    @Override // org.apache.poi.common.usermodel.Hyperlink
    public void setLabel(String str) {
        this._ctHyperlink.setDisplay(str);
    }

    @Override // org.apache.poi.ss.usermodel.Hyperlink
    public void setLastColumn(int i10) {
        setFirstColumn(i10);
    }

    @Override // org.apache.poi.ss.usermodel.Hyperlink
    public void setLastRow(int i10) {
        setFirstRow(i10);
    }

    public void setLocation(String str) {
        this._ctHyperlink.setLocation(str);
    }

    public void setTooltip(String str) {
        this._ctHyperlink.setTooltip(str);
    }

    public XSSFHyperlink(CTHyperlink cTHyperlink, PackageRelationship packageRelationship) {
        this._ctHyperlink = cTHyperlink;
        this._externalRel = packageRelationship;
        if (cTHyperlink.getLocation() != null) {
            this._type = 2;
            this._location = cTHyperlink.getLocation();
            return;
        }
        PackageRelationship packageRelationship2 = this._externalRel;
        if (packageRelationship2 == null) {
            if (cTHyperlink.getId() == null) {
                this._type = 2;
                return;
            }
            throw new IllegalStateException("The hyperlink for cell " + cTHyperlink.getRef() + " references relation " + cTHyperlink.getId() + ", but that didn't exist!");
        }
        String string = packageRelationship2.getTargetURI().toString();
        this._location = string;
        if (!string.startsWith("http://") && !this._location.startsWith("https://") && !this._location.startsWith("ftp://")) {
            if (this._location.startsWith(MailTo.MAILTO_SCHEME)) {
                this._type = 3;
                return;
            } else {
                this._type = 4;
                return;
            }
        }
        this._type = 1;
    }
}
