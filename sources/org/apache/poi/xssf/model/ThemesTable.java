package org.apache.poi.xssf.model;

import java.io.IOException;
import org.apache.poi.POIXMLDocumentPart;
import org.apache.poi.openxml4j.opc.PackagePart;
import org.apache.poi.openxml4j.opc.PackageRelationship;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTColor;
import org.openxmlformats.schemas.drawingml.x2006.main.ThemeDocument;

/* JADX INFO: loaded from: classes7.dex */
public class ThemesTable extends POIXMLDocumentPart {
    private ThemeDocument theme;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ThemesTable(PackagePart packagePart, PackageRelationship packageRelationship) throws IOException {
        super(packagePart, packageRelationship);
        try {
            this.theme = ThemeDocument.Factory.parse(packagePart.getInputStream());
        } catch (XmlException e) {
            throw new IOException(e.getLocalizedMessage());
        }
    }

    public XSSFColor getThemeColor(int i10) {
        XmlObject[] xmlObjectArrSelectPath = this.theme.getTheme().getThemeElements().getClrScheme().selectPath("./*");
        int length = xmlObjectArrSelectPath.length;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            byte[] lastClr = null;
            if (i11 >= length) {
                return null;
            }
            XmlObject xmlObject = xmlObjectArrSelectPath[i11];
            if (xmlObject instanceof CTColor) {
                if (i12 == i10) {
                    CTColor cTColor = (CTColor) xmlObject;
                    if (cTColor.getSrgbClr() != null) {
                        lastClr = cTColor.getSrgbClr().getVal();
                    } else if (cTColor.getSysClr() != null) {
                        lastClr = cTColor.getSysClr().getLastClr();
                    }
                    return new XSSFColor(lastClr);
                }
                i12++;
            }
            i11++;
        }
    }

    public void inheritFromThemeAsRequired(XSSFColor xSSFColor) {
        if (xSSFColor != null && xSSFColor.getCTColor().isSetTheme()) {
            xSSFColor.getCTColor().setRgb(getThemeColor(xSSFColor.getTheme()).getCTColor().getRgb());
        }
    }

    public ThemesTable(ThemeDocument themeDocument) {
        this.theme = themeDocument;
    }
}
