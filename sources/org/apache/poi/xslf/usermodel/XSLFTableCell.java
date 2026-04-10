package org.apache.poi.xslf.usermodel;

import java.awt.Color;
import org.apache.poi.util.Units;
import org.openxmlformats.schemas.drawingml.x2006.main.CTLineEndProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTLineProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSRgbColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSolidColorFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableCell;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableCellProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody;
import org.openxmlformats.schemas.drawingml.x2006.main.STCompoundLine;
import org.openxmlformats.schemas.drawingml.x2006.main.STLineCap;
import org.openxmlformats.schemas.drawingml.x2006.main.STLineEndLength;
import org.openxmlformats.schemas.drawingml.x2006.main.STLineEndType;
import org.openxmlformats.schemas.drawingml.x2006.main.STLineEndWidth;
import org.openxmlformats.schemas.drawingml.x2006.main.STPenAlignment;
import org.openxmlformats.schemas.drawingml.x2006.main.STPresetLineDashVal;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextAnchoringType;

/* JADX INFO: loaded from: classes7.dex */
public class XSLFTableCell extends XSLFTextShape {
    static double defaultBorderWidth = 1.0d;

    public XSLFTableCell(CTTableCell cTTableCell, XSLFSheet xSLFSheet) {
        super(cTTableCell, xSLFSheet);
    }

    private Color getLineColor(CTLineProperties cTLineProperties) {
        if (cTLineProperties == null || cTLineProperties.isSetNoFill() || !cTLineProperties.isSetSolidFill()) {
            return null;
        }
        CTSolidColorFillProperties solidFill = cTLineProperties.getSolidFill();
        if (!solidFill.isSetSrgbClr()) {
            return null;
        }
        byte[] val = solidFill.getSrgbClr().getVal();
        return new Color(val[0] & 255, val[1] & 255, val[2] & 255);
    }

    public static CTTableCell prototype() {
        CTTableCell cTTableCellNewInstance = CTTableCell.Factory.newInstance();
        CTTableCellProperties cTTableCellPropertiesAddNewTcPr = cTTableCellNewInstance.addNewTcPr();
        cTTableCellPropertiesAddNewTcPr.addNewLnL().addNewNoFill();
        cTTableCellPropertiesAddNewTcPr.addNewLnR().addNewNoFill();
        cTTableCellPropertiesAddNewTcPr.addNewLnT().addNewNoFill();
        cTTableCellPropertiesAddNewTcPr.addNewLnB().addNewNoFill();
        return cTTableCellNewInstance;
    }

    private void setLineColor(CTLineProperties cTLineProperties, Color color) {
        if (color == null) {
            cTLineProperties.addNewNoFill();
            if (cTLineProperties.isSetSolidFill()) {
                cTLineProperties.unsetSolidFill();
                return;
            }
            return;
        }
        if (cTLineProperties.isSetNoFill()) {
            cTLineProperties.unsetNoFill();
        }
        if (!cTLineProperties.isSetPrstDash()) {
            cTLineProperties.addNewPrstDash().setVal(STPresetLineDashVal.SOLID);
        }
        cTLineProperties.setCmpd(STCompoundLine.SNG);
        cTLineProperties.setAlgn(STPenAlignment.CTR);
        cTLineProperties.setCap(STLineCap.FLAT);
        cTLineProperties.addNewRound();
        CTLineEndProperties cTLineEndPropertiesAddNewHeadEnd = cTLineProperties.addNewHeadEnd();
        STLineEndType.Enum r02 = STLineEndType.NONE;
        cTLineEndPropertiesAddNewHeadEnd.setType(r02);
        STLineEndWidth.Enum r12 = STLineEndWidth.MED;
        cTLineEndPropertiesAddNewHeadEnd.setW(r12);
        STLineEndLength.Enum r22 = STLineEndLength.MED;
        cTLineEndPropertiesAddNewHeadEnd.setLen(r22);
        CTLineEndProperties cTLineEndPropertiesAddNewTailEnd = cTLineProperties.addNewTailEnd();
        cTLineEndPropertiesAddNewTailEnd.setType(r02);
        cTLineEndPropertiesAddNewTailEnd.setW(r12);
        cTLineEndPropertiesAddNewTailEnd.setLen(r22);
        CTSRgbColor cTSRgbColorNewInstance = CTSRgbColor.Factory.newInstance();
        cTSRgbColorNewInstance.setVal(new byte[]{(byte) color.getRed(), (byte) color.getGreen(), (byte) color.getBlue()});
        cTLineProperties.addNewSolidFill().setSrgbClr(cTSRgbColorNewInstance);
    }

    public double getBorderBottom() {
        CTLineProperties lnB = getXmlObject().getTcPr().getLnB();
        return (lnB == null || !lnB.isSetW()) ? defaultBorderWidth : Units.toPoints(lnB.getW());
    }

    public Color getBorderBottomColor() {
        return getLineColor(getXmlObject().getTcPr().getLnB());
    }

    public double getBorderLeft() {
        CTLineProperties lnL = getXmlObject().getTcPr().getLnL();
        return (lnL == null || !lnL.isSetW()) ? defaultBorderWidth : Units.toPoints(lnL.getW());
    }

    public Color getBorderLeftColor() {
        return getLineColor(getXmlObject().getTcPr().getLnL());
    }

    public double getBorderRight() {
        CTLineProperties lnR = getXmlObject().getTcPr().getLnR();
        return (lnR == null || !lnR.isSetW()) ? defaultBorderWidth : Units.toPoints(lnR.getW());
    }

    public Color getBorderRightColor() {
        return getLineColor(getXmlObject().getTcPr().getLnR());
    }

    public double getBorderTop() {
        CTLineProperties lnT = getXmlObject().getTcPr().getLnT();
        return (lnT == null || !lnT.isSetW()) ? defaultBorderWidth : Units.toPoints(lnT.getW());
    }

    public Color getBorderTopColor() {
        return getLineColor(getXmlObject().getTcPr().getLnT());
    }

    @Override // org.apache.poi.xslf.usermodel.XSLFSimpleShape
    public Color getFillColor() {
        CTTableCellProperties tcPr = getXmlObject().getTcPr();
        if (!tcPr.isSetSolidFill()) {
            return null;
        }
        CTSolidColorFillProperties solidFill = tcPr.getSolidFill();
        if (!solidFill.isSetSrgbClr()) {
            return null;
        }
        byte[] val = solidFill.getSrgbClr().getVal();
        return new Color(val[0] & 255, val[1] & 255, val[2] & 255);
    }

    @Override // org.apache.poi.xslf.usermodel.XSLFTextShape
    public CTTextBody getTextBody(boolean z4) {
        CTTableCell xmlObject = getXmlObject();
        CTTextBody txBody = xmlObject.getTxBody();
        if (txBody != null || !z4) {
            return txBody;
        }
        CTTextBody cTTextBodyAddNewTxBody = xmlObject.addNewTxBody();
        cTTextBodyAddNewTxBody.addNewBodyPr();
        cTTextBodyAddNewTxBody.addNewLstStyle();
        return cTTextBodyAddNewTxBody;
    }

    @Override // org.apache.poi.xslf.usermodel.XSLFTextShape
    public VerticalAlignment getVerticalAlignment() {
        CTTableCellProperties tcPr = getXmlObject().getTcPr();
        VerticalAlignment verticalAlignment = VerticalAlignment.TOP;
        if (tcPr == null || !tcPr.isSetAnchor()) {
            return verticalAlignment;
        }
        return VerticalAlignment.values()[tcPr.getAnchor().intValue() - 1];
    }

    public void setBorderBottom(double d) {
        CTTableCellProperties tcPr = getXmlObject().getTcPr();
        (tcPr.isSetLnB() ? tcPr.getLnB() : tcPr.addNewLnB()).setW(Units.toEMU(d));
    }

    public void setBorderBottomColor(Color color) {
        CTTableCellProperties tcPr = getXmlObject().getTcPr();
        setLineColor(tcPr.isSetLnB() ? tcPr.getLnB() : tcPr.addNewLnB(), color);
    }

    public void setBorderLeft(double d) {
        CTTableCellProperties tcPr = getXmlObject().getTcPr();
        (tcPr.isSetLnL() ? tcPr.getLnL() : tcPr.addNewLnL()).setW(Units.toEMU(d));
    }

    public void setBorderLeftColor(Color color) {
        CTTableCellProperties tcPr = getXmlObject().getTcPr();
        setLineColor(tcPr.isSetLnL() ? tcPr.getLnL() : tcPr.addNewLnL(), color);
    }

    public void setBorderRight(double d) {
        CTTableCellProperties tcPr = getXmlObject().getTcPr();
        (tcPr.isSetLnR() ? tcPr.getLnR() : tcPr.addNewLnR()).setW(Units.toEMU(d));
    }

    public void setBorderRightColor(Color color) {
        CTTableCellProperties tcPr = getXmlObject().getTcPr();
        setLineColor(tcPr.isSetLnR() ? tcPr.getLnR() : tcPr.addNewLnR(), color);
    }

    public void setBorderTop(double d) {
        CTTableCellProperties tcPr = getXmlObject().getTcPr();
        (tcPr.isSetLnT() ? tcPr.getLnT() : tcPr.addNewLnT()).setW(Units.toEMU(d));
    }

    public void setBorderTopColor(Color color) {
        CTTableCellProperties tcPr = getXmlObject().getTcPr();
        setLineColor(tcPr.isSetLnT() ? tcPr.getLnT() : tcPr.addNewLnT(), color);
    }

    @Override // org.apache.poi.xslf.usermodel.XSLFTextShape
    public void setBottomInset(double d) {
        CTTableCellProperties tcPr = getXmlObject().getTcPr();
        if (tcPr == null) {
            tcPr = getXmlObject().addNewTcPr();
        }
        tcPr.setMarB(Units.toEMU(d));
    }

    @Override // org.apache.poi.xslf.usermodel.XSLFSimpleShape
    public void setFillColor(Color color) {
        CTTableCellProperties tcPr = getXmlObject().getTcPr();
        if (color == null) {
            if (tcPr.isSetSolidFill()) {
                tcPr.unsetSolidFill();
            }
        } else {
            CTSolidColorFillProperties solidFill = tcPr.isSetSolidFill() ? tcPr.getSolidFill() : tcPr.addNewSolidFill();
            CTSRgbColor cTSRgbColorNewInstance = CTSRgbColor.Factory.newInstance();
            cTSRgbColorNewInstance.setVal(new byte[]{(byte) color.getRed(), (byte) color.getGreen(), (byte) color.getBlue()});
            solidFill.setSrgbClr(cTSRgbColorNewInstance);
        }
    }

    public void setGridSpan(int i10) {
        getXmlObject().setGridSpan(i10);
    }

    public void setHMerge(boolean z4) {
        getXmlObject().setHMerge(z4);
    }

    @Override // org.apache.poi.xslf.usermodel.XSLFTextShape
    public void setLeftInset(double d) {
        CTTableCellProperties tcPr = getXmlObject().getTcPr();
        if (tcPr == null) {
            tcPr = getXmlObject().addNewTcPr();
        }
        tcPr.setMarL(Units.toEMU(d));
    }

    @Override // org.apache.poi.xslf.usermodel.XSLFTextShape
    public void setRightInset(double d) {
        CTTableCellProperties tcPr = getXmlObject().getTcPr();
        if (tcPr == null) {
            tcPr = getXmlObject().addNewTcPr();
        }
        tcPr.setMarR(Units.toEMU(d));
    }

    public void setRowSpan(int i10) {
        getXmlObject().setRowSpan(i10);
    }

    @Override // org.apache.poi.xslf.usermodel.XSLFTextShape
    public void setTopInset(double d) {
        CTTableCellProperties tcPr = getXmlObject().getTcPr();
        if (tcPr == null) {
            tcPr = getXmlObject().addNewTcPr();
        }
        tcPr.setMarT(Units.toEMU(d));
    }

    public void setVMerge(boolean z4) {
        getXmlObject().setVMerge(z4);
    }

    @Override // org.apache.poi.xslf.usermodel.XSLFTextShape
    public void setVerticalAlignment(VerticalAlignment verticalAlignment) {
        CTTableCellProperties tcPr = getXmlObject().getTcPr();
        if (tcPr != null) {
            if (verticalAlignment != null) {
                tcPr.setAnchor(STTextAnchoringType.Enum.forInt(verticalAlignment.ordinal() + 1));
            } else if (tcPr.isSetAnchor()) {
                tcPr.unsetAnchor();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getXmlObject()Lorg/apache/xmlbeans/XmlObject; */
    @Override // org.apache.poi.xslf.usermodel.XSLFSimpleShape, org.apache.poi.xslf.usermodel.XSLFShape
    public CTTableCell getXmlObject() {
        return (CTTableCell) super.getXmlObject();
    }
}
