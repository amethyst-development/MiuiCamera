package org.apache.poi.xwpf.usermodel;

import A.C0644w3;
import androidx.exifinterface.media.ExifInterface;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.xml.namespace.QName;
import org.apache.poi.POIXMLException;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.util.Internal;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlCursor;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlToken;
import org.apache.xmlbeans.impl.values.XmlAnyTypeImpl;
import org.openxmlformats.schemas.drawingml.x2006.main.CTBlipFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGraphicalObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualDrawingProps;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPoint2D;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPositiveSize2D;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPresetGeometry2D;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTransform2D;
import org.openxmlformats.schemas.drawingml.x2006.main.STShapeType;
import org.openxmlformats.schemas.drawingml.x2006.picture.CTPicture;
import org.openxmlformats.schemas.drawingml.x2006.picture.CTPictureNonVisual;
import org.openxmlformats.schemas.drawingml.x2006.wordprocessingDrawing.CTAnchor;
import org.openxmlformats.schemas.drawingml.x2006.wordprocessingDrawing.CTInline;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTBr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDrawing;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTEmpty;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTOnOff;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPTab;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTR;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTRPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTText;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STBrClear;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STBrType;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STOnOff;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STUnderline;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STVerticalAlignRun;
import org.w3c.dom.NodeList;
import org.w3c.dom.Text;

/* JADX INFO: loaded from: classes7.dex */
public class XWPFRun {
    private XWPFParagraph paragraph;
    private String pictureText;
    private List<XWPFPicture> pictures;
    private CTR run;

    public XWPFRun(CTR ctr, XWPFParagraph xWPFParagraph) {
        this.run = ctr;
        this.paragraph = xWPFParagraph;
        List<CTDrawing> drawingList = ctr.getDrawingList();
        for (CTDrawing cTDrawing : drawingList) {
            for (CTAnchor cTAnchor : cTDrawing.getAnchorList()) {
                if (cTAnchor.getDocPr() != null) {
                    getDocument().getDrawingIdManager().reserve(cTAnchor.getDocPr().getId());
                }
            }
            for (CTInline cTInline : cTDrawing.getInlineList()) {
                if (cTInline.getDocPr() != null) {
                    getDocument().getDrawingIdManager().reserve(cTInline.getDocPr().getId());
                }
            }
        }
        StringBuffer stringBuffer = new StringBuffer();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(ctr.getPictList());
        arrayList.addAll(drawingList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            for (XmlObject xmlObject : ((XmlObject) it.next()).selectPath("declare namespace w='http://schemas.openxmlformats.org/wordprocessingml/2006/main' .//w:t")) {
                NodeList childNodes = xmlObject.getDomNode().getChildNodes();
                for (int i10 = 0; i10 < childNodes.getLength(); i10++) {
                    if (childNodes.item(i10) instanceof Text) {
                        if (stringBuffer.length() > 0) {
                            stringBuffer.append("\n");
                        }
                        stringBuffer.append(childNodes.item(i10).getNodeValue());
                    }
                }
            }
        }
        this.pictureText = stringBuffer.toString();
        this.pictures = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Iterator<CTPicture> it3 = getCTPictures((XmlObject) it2.next()).iterator();
            while (it3.hasNext()) {
                this.pictures.add(new XWPFPicture(it3.next(), this));
            }
        }
    }

    private List<CTPicture> getCTPictures(XmlObject xmlObject) {
        ArrayList arrayList = new ArrayList();
        XmlObject[] xmlObjectArrSelectPath = xmlObject.selectPath("declare namespace pic='" + CTPicture.type.getName().getNamespaceURI() + "' .//pic:pic");
        int length = xmlObjectArrSelectPath.length;
        for (int i10 = 0; i10 < length; i10++) {
            XmlObject xmlObject2 = xmlObjectArrSelectPath[i10];
            if (xmlObject2 instanceof XmlAnyTypeImpl) {
                try {
                    xmlObject2 = CTPicture.Factory.parse(xmlObject2.toString());
                } catch (XmlException e) {
                    throw new POIXMLException(e);
                }
            }
            if (xmlObject2 instanceof CTPicture) {
                arrayList.add((CTPicture) xmlObject2);
            }
        }
        return arrayList;
    }

    private boolean isCTOnOff(CTOnOff cTOnOff) {
        return !cTOnOff.isSetVal() || cTOnOff.getVal() == STOnOff.ON || cTOnOff.getVal() == STOnOff.TRUE;
    }

    public static void preserveSpaces(XmlString xmlString) {
        String stringValue = xmlString.getStringValue();
        if (stringValue != null) {
            if (stringValue.startsWith(" ") || stringValue.endsWith(" ")) {
                XmlCursor xmlCursorNewCursor = xmlString.newCursor();
                xmlCursorNewCursor.toNextToken();
                xmlCursorNewCursor.insertAttributeWithValue(new QName("http://www.w3.org/XML/1998/namespace", "space"), "preserve");
                xmlCursorNewCursor.dispose();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void addBreak() {
        this.run.addNewBr();
    }

    public void addCarriageReturn() {
        this.run.addNewCr();
    }

    public XWPFPicture addPicture(InputStream inputStream, int i10, String str, int i11, int i12) throws InvalidFormatException, IOException {
        XWPFDocument xWPFDocument = this.paragraph.document;
        XWPFPictureData xWPFPictureData = (XWPFPictureData) xWPFDocument.getRelationById(xWPFDocument.addPictureData(inputStream, i10));
        try {
            CTInline cTInlineAddNewInline = this.run.addNewDrawing().addNewInline();
            StringBuilder sb2 = new StringBuilder("<a:graphic xmlns:a=\"");
            sb2.append(CTGraphicalObject.type.getName().getNamespaceURI());
            sb2.append("\"><a:graphicData uri=\"");
            SchemaType schemaType = CTPicture.type;
            sb2.append(schemaType.getName().getNamespaceURI());
            sb2.append("\"><pic:pic xmlns:pic=\"");
            sb2.append(schemaType.getName().getNamespaceURI());
            sb2.append("\" /></a:graphicData></a:graphic>");
            cTInlineAddNewInline.set(XmlToken.Factory.parse(sb2.toString()));
            cTInlineAddNewInline.setDistT(0L);
            cTInlineAddNewInline.setDistR(0L);
            cTInlineAddNewInline.setDistB(0L);
            cTInlineAddNewInline.setDistL(0L);
            CTNonVisualDrawingProps cTNonVisualDrawingPropsAddNewDocPr = cTInlineAddNewInline.addNewDocPr();
            long jReserveNew = getParagraph().document.getDrawingIdManager().reserveNew();
            cTNonVisualDrawingPropsAddNewDocPr.setId(jReserveNew);
            cTNonVisualDrawingPropsAddNewDocPr.setName("Drawing " + jReserveNew);
            cTNonVisualDrawingPropsAddNewDocPr.setDescr(str);
            CTPositiveSize2D cTPositiveSize2DAddNewExtent = cTInlineAddNewInline.addNewExtent();
            long j10 = i11;
            cTPositiveSize2DAddNewExtent.setCx(j10);
            long j11 = i12;
            cTPositiveSize2DAddNewExtent.setCy(j11);
            CTPicture cTPicture = getCTPictures(cTInlineAddNewInline.getGraphic().getGraphicData()).get(0);
            CTPictureNonVisual cTPictureNonVisualAddNewNvPicPr = cTPicture.addNewNvPicPr();
            CTNonVisualDrawingProps cTNonVisualDrawingPropsAddNewCNvPr = cTPictureNonVisualAddNewNvPicPr.addNewCNvPr();
            cTNonVisualDrawingPropsAddNewCNvPr.setId(0L);
            cTNonVisualDrawingPropsAddNewCNvPr.setName("Picture " + jReserveNew);
            cTNonVisualDrawingPropsAddNewCNvPr.setDescr(str);
            cTPictureNonVisualAddNewNvPicPr.addNewCNvPicPr().addNewPicLocks().setNoChangeAspect(true);
            CTBlipFillProperties cTBlipFillPropertiesAddNewBlipFill = cTPicture.addNewBlipFill();
            cTBlipFillPropertiesAddNewBlipFill.addNewBlip().setEmbed(xWPFPictureData.getPackageRelationship().getId());
            cTBlipFillPropertiesAddNewBlipFill.addNewStretch().addNewFillRect();
            CTShapeProperties cTShapePropertiesAddNewSpPr = cTPicture.addNewSpPr();
            CTTransform2D cTTransform2DAddNewXfrm = cTShapePropertiesAddNewSpPr.addNewXfrm();
            CTPoint2D cTPoint2DAddNewOff = cTTransform2DAddNewXfrm.addNewOff();
            cTPoint2DAddNewOff.setX(0L);
            cTPoint2DAddNewOff.setY(0L);
            CTPositiveSize2D cTPositiveSize2DAddNewExt = cTTransform2DAddNewXfrm.addNewExt();
            cTPositiveSize2DAddNewExt.setCx(j10);
            cTPositiveSize2DAddNewExt.setCy(j11);
            CTPresetGeometry2D cTPresetGeometry2DAddNewPrstGeom = cTShapePropertiesAddNewSpPr.addNewPrstGeom();
            cTPresetGeometry2DAddNewPrstGeom.setPrst(STShapeType.RECT);
            cTPresetGeometry2DAddNewPrstGeom.addNewAvLst();
            XWPFPicture xWPFPicture = new XWPFPicture(cTPicture, this);
            this.pictures.add(xWPFPicture);
            return xWPFPicture;
        } catch (XmlException e) {
            throw new IllegalStateException(e);
        }
    }

    @Internal
    public CTR getCTR() {
        return this.run;
    }

    public String getColor() {
        if (this.run.isSetRPr()) {
            CTRPr rPr = this.run.getRPr();
            if (rPr.isSetColor()) {
                return rPr.getColor().xgetVal().getStringValue();
            }
        }
        return null;
    }

    public XWPFDocument getDocument() {
        XWPFParagraph xWPFParagraph = this.paragraph;
        if (xWPFParagraph != null) {
            return xWPFParagraph.getDocument();
        }
        return null;
    }

    public List<XWPFPicture> getEmbeddedPictures() {
        return this.pictures;
    }

    public String getFontFamily() {
        CTRPr rPr = this.run.getRPr();
        if (rPr == null || !rPr.isSetRFonts()) {
            return null;
        }
        return rPr.getRFonts().getAscii();
    }

    public int getFontSize() {
        CTRPr rPr = this.run.getRPr();
        if (rPr == null || !rPr.isSetSz()) {
            return -1;
        }
        return rPr.getSz().getVal().divide(new BigInteger(ExifInterface.GPS_MEASUREMENT_2D)).intValue();
    }

    public XWPFParagraph getParagraph() {
        return this.paragraph;
    }

    public String getPictureText() {
        return this.pictureText;
    }

    public VerticalAlign getSubscript() {
        CTRPr rPr = this.run.getRPr();
        return (rPr == null || !rPr.isSetVertAlign()) ? VerticalAlign.BASELINE : VerticalAlign.valueOf(rPr.getVertAlign().getVal().intValue());
    }

    public String getText(int i10) {
        if (this.run.sizeOfTArray() == 0) {
            return null;
        }
        return this.run.getTArray(i10).getStringValue();
    }

    public int getTextPosition() {
        CTRPr rPr = this.run.getRPr();
        if (rPr == null || !rPr.isSetPosition()) {
            return -1;
        }
        return rPr.getPosition().getVal().intValue();
    }

    public UnderlinePatterns getUnderline() {
        CTRPr rPr = this.run.getRPr();
        return (rPr == null || !rPr.isSetU()) ? UnderlinePatterns.NONE : UnderlinePatterns.valueOf(rPr.getU().getVal().intValue());
    }

    public boolean isBold() {
        CTRPr rPr = this.run.getRPr();
        if (rPr == null || !rPr.isSetB()) {
            return false;
        }
        return isCTOnOff(rPr.getB());
    }

    public boolean isItalic() {
        CTRPr rPr = this.run.getRPr();
        if (rPr == null || !rPr.isSetI()) {
            return false;
        }
        return isCTOnOff(rPr.getI());
    }

    public boolean isStrike() {
        CTRPr rPr = this.run.getRPr();
        if (rPr == null || !rPr.isSetStrike()) {
            return false;
        }
        return isCTOnOff(rPr.getStrike());
    }

    public void removeBreak() {
    }

    public void removeCarriageReturn() {
    }

    public void setBold(boolean z4) {
        boolean zIsSetRPr = this.run.isSetRPr();
        CTR ctr = this.run;
        CTRPr rPr = zIsSetRPr ? ctr.getRPr() : ctr.addNewRPr();
        (rPr.isSetB() ? rPr.getB() : rPr.addNewB()).setVal(z4 ? STOnOff.TRUE : STOnOff.FALSE);
    }

    public void setColor(String str) {
        boolean zIsSetRPr = this.run.isSetRPr();
        CTR ctr = this.run;
        CTRPr rPr = zIsSetRPr ? ctr.getRPr() : ctr.addNewRPr();
        (rPr.isSetColor() ? rPr.getColor() : rPr.addNewColor()).setVal(str);
    }

    public void setFontFamily(String str) {
        boolean zIsSetRPr = this.run.isSetRPr();
        CTR ctr = this.run;
        CTRPr rPr = zIsSetRPr ? ctr.getRPr() : ctr.addNewRPr();
        (rPr.isSetRFonts() ? rPr.getRFonts() : rPr.addNewRFonts()).setAscii(str);
    }

    public void setFontSize(int i10) {
        BigInteger bigInteger = new BigInteger(C0644w3.i("", i10));
        boolean zIsSetRPr = this.run.isSetRPr();
        CTR ctr = this.run;
        CTRPr rPr = zIsSetRPr ? ctr.getRPr() : ctr.addNewRPr();
        (rPr.isSetSz() ? rPr.getSz() : rPr.addNewSz()).setVal(bigInteger.multiply(new BigInteger(ExifInterface.GPS_MEASUREMENT_2D)));
    }

    public void setItalic(boolean z4) {
        boolean zIsSetRPr = this.run.isSetRPr();
        CTR ctr = this.run;
        CTRPr rPr = zIsSetRPr ? ctr.getRPr() : ctr.addNewRPr();
        (rPr.isSetI() ? rPr.getI() : rPr.addNewI()).setVal(z4 ? STOnOff.TRUE : STOnOff.FALSE);
    }

    public void setStrike(boolean z4) {
        boolean zIsSetRPr = this.run.isSetRPr();
        CTR ctr = this.run;
        CTRPr rPr = zIsSetRPr ? ctr.getRPr() : ctr.addNewRPr();
        (rPr.isSetStrike() ? rPr.getStrike() : rPr.addNewStrike()).setVal(z4 ? STOnOff.TRUE : STOnOff.FALSE);
    }

    public void setSubscript(VerticalAlign verticalAlign) {
        boolean zIsSetRPr = this.run.isSetRPr();
        CTR ctr = this.run;
        CTRPr rPr = zIsSetRPr ? ctr.getRPr() : ctr.addNewRPr();
        (rPr.isSetVertAlign() ? rPr.getVertAlign() : rPr.addNewVertAlign()).setVal(STVerticalAlignRun.Enum.forInt(verticalAlign.getValue()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setText(String str) {
        setText(str, this.run.getTList().size());
    }

    public void setTextPosition(int i10) {
        BigInteger bigInteger = new BigInteger(C0644w3.i("", i10));
        boolean zIsSetRPr = this.run.isSetRPr();
        CTR ctr = this.run;
        CTRPr rPr = zIsSetRPr ? ctr.getRPr() : ctr.addNewRPr();
        (rPr.isSetPosition() ? rPr.getPosition() : rPr.addNewPosition()).setVal(bigInteger);
    }

    public void setUnderline(UnderlinePatterns underlinePatterns) {
        boolean zIsSetRPr = this.run.isSetRPr();
        CTR ctr = this.run;
        CTRPr rPr = zIsSetRPr ? ctr.getRPr() : ctr.addNewRPr();
        (rPr.getU() == null ? rPr.addNewU() : rPr.getU()).setVal(STUnderline.Enum.forInt(underlinePatterns.getValue()));
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        XmlCursor xmlCursorNewCursor = this.run.newCursor();
        xmlCursorNewCursor.selectPath("./*");
        while (xmlCursorNewCursor.toNextSelection()) {
            XmlObject object = xmlCursorNewCursor.getObject();
            if ((object instanceof CTText) && !"w:instrText".equals(object.getDomNode().getNodeName())) {
                stringBuffer.append(((CTText) object).getStringValue());
            }
            if (object instanceof CTPTab) {
                stringBuffer.append("\t");
            }
            if (object instanceof CTBr) {
                stringBuffer.append("\n");
            }
            if (object instanceof CTEmpty) {
                String nodeName = object.getDomNode().getNodeName();
                if ("w:tab".equals(nodeName)) {
                    stringBuffer.append("\t");
                }
                if ("w:br".equals(nodeName)) {
                    stringBuffer.append("\n");
                }
                if ("w:cr".equals(nodeName)) {
                    stringBuffer.append("\n");
                }
            }
        }
        xmlCursorNewCursor.dispose();
        String str = this.pictureText;
        if (str != null && str.length() > 0) {
            stringBuffer.append("\n");
            stringBuffer.append(this.pictureText);
        }
        return stringBuffer.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void addBreak(BreakType breakType) {
        this.run.addNewBr().setType(STBrType.Enum.forInt(breakType.getValue()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setText(String str, int i10) {
        if (i10 > this.run.sizeOfTArray()) {
            throw new ArrayIndexOutOfBoundsException("Value too large for the parameter position in XWPFRun.setText(String value,int pos)");
        }
        CTText cTTextAddNewT = (i10 >= this.run.sizeOfTArray() || i10 < 0) ? this.run.addNewT() : this.run.getTArray(i10);
        cTTextAddNewT.setStringValue(str);
        preserveSpaces(cTTextAddNewT);
    }

    public void addBreak(BreakClear breakClear) {
        CTBr cTBrAddNewBr = this.run.addNewBr();
        cTBrAddNewBr.setType(STBrType.Enum.forInt(BreakType.TEXT_WRAPPING.getValue()));
        cTBrAddNewBr.setClear(STBrClear.Enum.forInt(breakClear.getValue()));
    }
}
