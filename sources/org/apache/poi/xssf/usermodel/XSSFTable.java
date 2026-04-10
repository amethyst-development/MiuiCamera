package org.apache.poi.xssf.usermodel;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import org.apache.poi.POIXMLDocumentPart;
import org.apache.poi.openxml4j.opc.PackagePart;
import org.apache.poi.openxml4j.opc.PackageRelationship;
import org.apache.poi.ss.util.CellReference;
import org.apache.poi.xssf.usermodel.helpers.XSSFXmlColumnPr;
import org.apache.xmlbeans.XmlException;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTTable;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTTableColumn;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.TableDocument;

/* JADX INFO: loaded from: classes7.dex */
public class XSSFTable extends POIXMLDocumentPart {
    private String commonXPath;
    private CTTable ctTable;
    private CellReference endCellReference;
    private CellReference startCellReference;
    private List<XSSFXmlColumnPr> xmlColumnPr;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XSSFTable() {
        this.ctTable = CTTable.Factory.newInstance();
    }

    @Override // org.apache.poi.POIXMLDocumentPart
    public void commit() throws IOException {
        OutputStream outputStream = getPackagePart().getOutputStream();
        writeTo(outputStream);
        outputStream.close();
    }

    public CTTable getCTTable() {
        return this.ctTable;
    }

    public String getCommonXpath() {
        if (this.commonXPath == null) {
            String[] strArr = new String[0];
            for (CTTableColumn cTTableColumn : this.ctTable.getTableColumns().getTableColumnList()) {
                if (cTTableColumn.getXmlColumnPr() != null) {
                    String[] strArrSplit = cTTableColumn.getXmlColumnPr().getXpath().split("/");
                    if (strArr.length == 0) {
                        strArr = strArrSplit;
                    } else {
                        int length = strArr.length > strArrSplit.length ? strArrSplit.length : strArr.length;
                        int i10 = 0;
                        while (true) {
                            if (i10 >= length) {
                                break;
                            }
                            if (!strArr[i10].equals(strArrSplit[i10])) {
                                strArr = (String[]) Arrays.asList(strArr).subList(0, i10).toArray(new String[0]);
                                break;
                            }
                            i10++;
                        }
                    }
                }
            }
            this.commonXPath = "";
            for (int i11 = 1; i11 < strArr.length; i11++) {
                this.commonXPath += "/" + strArr[i11];
            }
        }
        return this.commonXPath;
    }

    public String getDisplayName() {
        return this.ctTable.getDisplayName();
    }

    public CellReference getEndCellReference() {
        if (this.endCellReference == null) {
            this.endCellReference = new CellReference(this.ctTable.getRef().split(":")[1]);
        }
        return this.endCellReference;
    }

    public String getName() {
        return this.ctTable.getName();
    }

    public long getNumerOfMappedColumns() {
        return this.ctTable.getTableColumns().getCount();
    }

    public int getRowCount() {
        CellReference startCellReference = getStartCellReference();
        CellReference endCellReference = getEndCellReference();
        if (startCellReference == null || endCellReference == null) {
            return -1;
        }
        return endCellReference.getRow() - startCellReference.getRow();
    }

    public CellReference getStartCellReference() {
        if (this.startCellReference == null) {
            this.startCellReference = new CellReference(this.ctTable.getRef().split(":")[0]);
        }
        return this.startCellReference;
    }

    public XSSFSheet getXSSFSheet() {
        return (XSSFSheet) getParent();
    }

    public List<XSSFXmlColumnPr> getXmlColumnPrs() {
        if (this.xmlColumnPr == null) {
            this.xmlColumnPr = new Vector();
            for (CTTableColumn cTTableColumn : this.ctTable.getTableColumns().getTableColumnList()) {
                if (cTTableColumn.getXmlColumnPr() != null) {
                    this.xmlColumnPr.add(new XSSFXmlColumnPr(this, cTTableColumn, cTTableColumn.getXmlColumnPr()));
                }
            }
        }
        return this.xmlColumnPr;
    }

    public boolean mapsTo(long j10) {
        Iterator<XSSFXmlColumnPr> it = getXmlColumnPrs().iterator();
        while (it.hasNext()) {
            if (it.next().getMapId() == j10) {
                return true;
            }
        }
        return false;
    }

    public void readFrom(InputStream inputStream) throws IOException {
        try {
            this.ctTable = TableDocument.Factory.parse(inputStream).getTable();
        } catch (XmlException e) {
            throw new IOException(e.getLocalizedMessage());
        }
    }

    public void setDisplayName(String str) {
        this.ctTable.setDisplayName(str);
    }

    public void setName(String str) {
        if (str == null) {
            this.ctTable.unsetName();
        } else {
            this.ctTable.setName(str);
        }
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        TableDocument tableDocumentNewInstance = TableDocument.Factory.newInstance();
        tableDocumentNewInstance.setTable(this.ctTable);
        tableDocumentNewInstance.save(outputStream, POIXMLDocumentPart.DEFAULT_XML_OPTIONS);
    }

    public XSSFTable(PackagePart packagePart, PackageRelationship packageRelationship) throws IOException {
        super(packagePart, packageRelationship);
        readFrom(packagePart.getInputStream());
    }
}
