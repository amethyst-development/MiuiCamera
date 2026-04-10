package org.apache.poi.xssf.usermodel;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.util.Internal;
import org.openxmlformats.schemas.drawingml.x2006.main.CTFontReference;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualDrawingProps;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPoint2D;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPositiveSize2D;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPresetGeometry2D;
import org.openxmlformats.schemas.drawingml.x2006.main.CTRegularTextRun;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSchemeColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeStyle;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSolidColorFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTStyleMatrixReference;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBodyProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextCharacterProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextParagraph;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTransform2D;
import org.openxmlformats.schemas.drawingml.x2006.main.STFontCollectionIndex;
import org.openxmlformats.schemas.drawingml.x2006.main.STSchemeColorVal;
import org.openxmlformats.schemas.drawingml.x2006.main.STShapeType;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextAlignType;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextAnchoringType;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextUnderlineType;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTShape;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTShapeNonVisual;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTColor;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTRElt;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTRPrElt;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STUnderlineValues;

/* JADX INFO: loaded from: classes7.dex */
public class XSSFSimpleShape extends XSSFShape {
    private static CTShape prototype;
    private CTShape ctShape;

    public XSSFSimpleShape(XSSFDrawing xSSFDrawing, CTShape cTShape) {
        this.drawing = xSSFDrawing;
        this.ctShape = cTShape;
    }

    private static void applyAttributes(CTRPrElt cTRPrElt, CTTextCharacterProperties cTTextCharacterProperties) {
        HSSFColor hSSFColor;
        if (cTRPrElt.sizeOfBArray() > 0) {
            cTTextCharacterProperties.setB(cTRPrElt.getBArray(0).getVal());
        }
        if (cTRPrElt.sizeOfUArray() > 0) {
            STUnderlineValues.Enum val = cTRPrElt.getUArray(0).getVal();
            if (val == STUnderlineValues.SINGLE) {
                cTTextCharacterProperties.setU(STTextUnderlineType.SNG);
            } else if (val == STUnderlineValues.DOUBLE) {
                cTTextCharacterProperties.setU(STTextUnderlineType.DBL);
            } else if (val == STUnderlineValues.NONE) {
                cTTextCharacterProperties.setU(STTextUnderlineType.NONE);
            }
        }
        if (cTRPrElt.sizeOfIArray() > 0) {
            cTTextCharacterProperties.setI(cTRPrElt.getIArray(0).getVal());
        }
        if (cTRPrElt.sizeOfFamilyArray() > 0) {
            cTTextCharacterProperties.addNewLatin().setTypeface(cTRPrElt.getRFontArray(0).getVal());
        }
        if (cTRPrElt.sizeOfSzArray() > 0) {
            cTTextCharacterProperties.setSz((int) (cTRPrElt.getSzArray(0).getVal() * 100.0d));
        }
        if (cTRPrElt.sizeOfColorArray() > 0) {
            CTSolidColorFillProperties solidFill = cTTextCharacterProperties.isSetSolidFill() ? cTTextCharacterProperties.getSolidFill() : cTTextCharacterProperties.addNewSolidFill();
            CTColor colorArray = cTRPrElt.getColorArray(0);
            if (colorArray.isSetRgb()) {
                (solidFill.isSetSrgbClr() ? solidFill.getSrgbClr() : solidFill.addNewSrgbClr()).setVal(colorArray.getRgb());
            } else {
                if (!colorArray.isSetIndexed() || (hSSFColor = HSSFColor.getIndexHash().get(Integer.valueOf((int) colorArray.getIndexed()))) == null) {
                    return;
                }
                (solidFill.isSetSrgbClr() ? solidFill.getSrgbClr() : solidFill.addNewSrgbClr()).setVal(new byte[]{(byte) hSSFColor.getTriplet()[0], (byte) hSSFColor.getTriplet()[1], (byte) hSSFColor.getTriplet()[2]});
            }
        }
    }

    public static CTShape prototype() {
        if (prototype == null) {
            CTShape cTShapeNewInstance = CTShape.Factory.newInstance();
            CTShapeNonVisual cTShapeNonVisualAddNewNvSpPr = cTShapeNewInstance.addNewNvSpPr();
            CTNonVisualDrawingProps cTNonVisualDrawingPropsAddNewCNvPr = cTShapeNonVisualAddNewNvSpPr.addNewCNvPr();
            cTNonVisualDrawingPropsAddNewCNvPr.setId(1L);
            cTNonVisualDrawingPropsAddNewCNvPr.setName("Shape 1");
            cTShapeNonVisualAddNewNvSpPr.addNewCNvSpPr();
            CTShapeProperties cTShapePropertiesAddNewSpPr = cTShapeNewInstance.addNewSpPr();
            CTTransform2D cTTransform2DAddNewXfrm = cTShapePropertiesAddNewSpPr.addNewXfrm();
            CTPositiveSize2D cTPositiveSize2DAddNewExt = cTTransform2DAddNewXfrm.addNewExt();
            cTPositiveSize2DAddNewExt.setCx(0L);
            cTPositiveSize2DAddNewExt.setCy(0L);
            CTPoint2D cTPoint2DAddNewOff = cTTransform2DAddNewXfrm.addNewOff();
            cTPoint2DAddNewOff.setX(0L);
            cTPoint2DAddNewOff.setY(0L);
            CTPresetGeometry2D cTPresetGeometry2DAddNewPrstGeom = cTShapePropertiesAddNewSpPr.addNewPrstGeom();
            cTPresetGeometry2DAddNewPrstGeom.setPrst(STShapeType.RECT);
            cTPresetGeometry2DAddNewPrstGeom.addNewAvLst();
            CTShapeStyle cTShapeStyleAddNewStyle = cTShapeNewInstance.addNewStyle();
            CTSchemeColor cTSchemeColorAddNewSchemeClr = cTShapeStyleAddNewStyle.addNewLnRef().addNewSchemeClr();
            STSchemeColorVal.Enum r52 = STSchemeColorVal.ACCENT_1;
            cTSchemeColorAddNewSchemeClr.setVal(r52);
            cTSchemeColorAddNewSchemeClr.addNewShade().setVal(50000);
            cTShapeStyleAddNewStyle.getLnRef().setIdx(2L);
            CTStyleMatrixReference cTStyleMatrixReferenceAddNewFillRef = cTShapeStyleAddNewStyle.addNewFillRef();
            cTStyleMatrixReferenceAddNewFillRef.setIdx(1L);
            cTStyleMatrixReferenceAddNewFillRef.addNewSchemeClr().setVal(r52);
            CTStyleMatrixReference cTStyleMatrixReferenceAddNewEffectRef = cTShapeStyleAddNewStyle.addNewEffectRef();
            cTStyleMatrixReferenceAddNewEffectRef.setIdx(0L);
            cTStyleMatrixReferenceAddNewEffectRef.addNewSchemeClr().setVal(r52);
            CTFontReference cTFontReferenceAddNewFontRef = cTShapeStyleAddNewStyle.addNewFontRef();
            cTFontReferenceAddNewFontRef.setIdx(STFontCollectionIndex.MINOR);
            cTFontReferenceAddNewFontRef.addNewSchemeClr().setVal(STSchemeColorVal.LT_1);
            CTTextBody cTTextBodyAddNewTxBody = cTShapeNewInstance.addNewTxBody();
            CTTextBodyProperties cTTextBodyPropertiesAddNewBodyPr = cTTextBodyAddNewTxBody.addNewBodyPr();
            cTTextBodyPropertiesAddNewBodyPr.setAnchor(STTextAnchoringType.CTR);
            cTTextBodyPropertiesAddNewBodyPr.setRtlCol(false);
            CTTextParagraph cTTextParagraphAddNewP = cTTextBodyAddNewTxBody.addNewP();
            cTTextParagraphAddNewP.addNewPPr().setAlgn(STTextAlignType.CTR);
            CTTextCharacterProperties cTTextCharacterPropertiesAddNewEndParaRPr = cTTextParagraphAddNewP.addNewEndParaRPr();
            cTTextCharacterPropertiesAddNewEndParaRPr.setLang("en-US");
            cTTextCharacterPropertiesAddNewEndParaRPr.setSz(1100);
            cTTextBodyAddNewTxBody.addNewLstStyle();
            prototype = cTShapeNewInstance;
        }
        return prototype;
    }

    @Internal
    public CTShape getCTShape() {
        return this.ctShape;
    }

    @Override // org.apache.poi.xssf.usermodel.XSSFShape
    public CTShapeProperties getShapeProperties() {
        return this.ctShape.getSpPr();
    }

    public int getShapeType() {
        return this.ctShape.getSpPr().getPrstGeom().getPrst().intValue();
    }

    public void setShapeType(int i10) {
        this.ctShape.getSpPr().getPrstGeom().setPrst(STShapeType.Enum.forInt(i10));
    }

    public void setText(XSSFRichTextString xSSFRichTextString) {
        xSSFRichTextString.setStylesTableReference(((XSSFWorkbook) getDrawing().getParent().getParent()).getStylesSource());
        CTTextParagraph cTTextParagraphNewInstance = CTTextParagraph.Factory.newInstance();
        if (xSSFRichTextString.numFormattingRuns() == 0) {
            CTRegularTextRun cTRegularTextRunAddNewR = cTTextParagraphNewInstance.addNewR();
            CTTextCharacterProperties cTTextCharacterPropertiesAddNewRPr = cTRegularTextRunAddNewR.addNewRPr();
            cTTextCharacterPropertiesAddNewRPr.setLang("en-US");
            cTTextCharacterPropertiesAddNewRPr.setSz(1100);
            cTRegularTextRunAddNewR.setT(xSSFRichTextString.getString());
        } else {
            for (int i10 = 0; i10 < xSSFRichTextString.getCTRst().sizeOfRArray(); i10++) {
                CTRElt rArray = xSSFRichTextString.getCTRst().getRArray(i10);
                CTRPrElt rPr = rArray.getRPr();
                if (rPr == null) {
                    rPr = rArray.addNewRPr();
                }
                CTRegularTextRun cTRegularTextRunAddNewR2 = cTTextParagraphNewInstance.addNewR();
                CTTextCharacterProperties cTTextCharacterPropertiesAddNewRPr2 = cTRegularTextRunAddNewR2.addNewRPr();
                cTTextCharacterPropertiesAddNewRPr2.setLang("en-US");
                applyAttributes(rPr, cTTextCharacterPropertiesAddNewRPr2);
                cTRegularTextRunAddNewR2.setT(rArray.getT());
            }
        }
        this.ctShape.getTxBody().setPArray(new CTTextParagraph[]{cTTextParagraphNewInstance});
    }
}
