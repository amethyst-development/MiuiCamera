package org.apache.poi.xslf.usermodel;

import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
import javax.xml.namespace.QName;
import org.apache.poi.POIXMLDocumentPart;
import org.apache.poi.openxml4j.opc.PackagePart;
import org.apache.poi.openxml4j.opc.PackageRelationship;
import org.apache.poi.util.Internal;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.openxmlformats.schemas.drawingml.x2006.main.CTColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTColorMapping;
import org.openxmlformats.schemas.drawingml.x2006.main.CTColorScheme;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeStyleSheet;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextParagraphProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.ThemeDocument;

/* JADX INFO: loaded from: classes7.dex */
public class XSLFTheme extends POIXMLDocumentPart {
    private Map<String, CTColor> _schemeColors;
    private CTOfficeStyleSheet _theme;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XSLFTheme() {
        this._theme = CTOfficeStyleSheet.Factory.newInstance();
    }

    private void initialize() {
        CTColorScheme clrScheme = this._theme.getThemeElements().getClrScheme();
        this._schemeColors = new HashMap(12);
        for (XmlObject xmlObject : clrScheme.selectPath(CloudFilterItem.FILTER_TYPE_ALL)) {
            CTColor cTColor = (CTColor) xmlObject;
            this._schemeColors.put(cTColor.getDomNode().getLocalName(), cTColor);
        }
    }

    @Override // org.apache.poi.POIXMLDocumentPart
    public final void commit() throws IOException {
        XmlOptions xmlOptions = new XmlOptions(POIXMLDocumentPart.DEFAULT_XML_OPTIONS);
        HashMap map = new HashMap();
        map.put("http://schemas.openxmlformats.org/drawingml/2006/main", "a");
        xmlOptions.setSaveSuggestedPrefixes(map);
        xmlOptions.setSaveSyntheticDocumentElement(new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "theme"));
        OutputStream outputStream = getPackagePart().getOutputStream();
        getXmlObject().save(outputStream, xmlOptions);
        outputStream.close();
    }

    public CTColor getCTColor(String str) {
        return this._schemeColors.get(str);
    }

    public CTTextParagraphProperties getDefaultParagraphStyle() {
        XmlObject[] xmlObjectArrSelectPath = this._theme.selectPath("declare namespace p='http://schemas.openxmlformats.org/presentationml/2006/main' declare namespace a='http://schemas.openxmlformats.org/drawingml/2006/main' .//a:objectDefaults/a:spDef/a:lstStyle/a:defPPr");
        if (xmlObjectArrSelectPath.length == 1) {
            return (CTTextParagraphProperties) xmlObjectArrSelectPath[0];
        }
        return null;
    }

    public String getMajorFont() {
        return this._theme.getThemeElements().getFontScheme().getMajorFont().getLatin().getTypeface();
    }

    public String getMinorFont() {
        return this._theme.getThemeElements().getFontScheme().getMinorFont().getLatin().getTypeface();
    }

    public String getName() {
        return this._theme.getName();
    }

    @Internal
    public CTOfficeStyleSheet getXmlObject() {
        return this._theme;
    }

    public void initColorMap(CTColorMapping cTColorMapping) {
        Map<String, CTColor> map = this._schemeColors;
        map.put("bg1", map.get(cTColorMapping.getBg1().toString()));
        Map<String, CTColor> map2 = this._schemeColors;
        map2.put("bg2", map2.get(cTColorMapping.getBg2().toString()));
        Map<String, CTColor> map3 = this._schemeColors;
        map3.put("tx1", map3.get(cTColorMapping.getTx1().toString()));
        Map<String, CTColor> map4 = this._schemeColors;
        map4.put("tx2", map4.get(cTColorMapping.getTx2().toString()));
    }

    public void setName(String str) {
        this._theme.setName(str);
    }

    public XSLFTheme(PackagePart packagePart, PackageRelationship packageRelationship) throws XmlException, IOException {
        super(packagePart, packageRelationship);
        this._theme = ThemeDocument.Factory.parse(getPackagePart().getInputStream()).getTheme();
        initialize();
    }
}
