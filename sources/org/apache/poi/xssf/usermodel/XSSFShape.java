package org.apache.poi.xssf.usermodel;

import org.openxmlformats.schemas.drawingml.x2006.main.CTLineProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNoFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPresetLineDashProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSRgbColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSolidColorFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.STPresetLineDashVal;

/* JADX INFO: loaded from: classes7.dex */
public abstract class XSSFShape {
    public static final int EMU_PER_PIXEL = 9525;
    public static final int EMU_PER_POINT = 12700;
    public static final int PIXEL_DPI = 96;
    public static final int POINT_DPI = 72;
    protected XSSFAnchor anchor;
    protected XSSFDrawing drawing;
    protected XSSFShapeGroup parent;

    public XSSFAnchor getAnchor() {
        return this.anchor;
    }

    public XSSFDrawing getDrawing() {
        return this.drawing;
    }

    public XSSFShapeGroup getParent() {
        return this.parent;
    }

    public abstract CTShapeProperties getShapeProperties();

    public boolean isNoFill() {
        return getShapeProperties().isSetNoFill();
    }

    public void setFillColor(int i10, int i11, int i12) {
        CTShapeProperties shapeProperties = getShapeProperties();
        CTSolidColorFillProperties solidFill = shapeProperties.isSetSolidFill() ? shapeProperties.getSolidFill() : shapeProperties.addNewSolidFill();
        CTSRgbColor cTSRgbColorNewInstance = CTSRgbColor.Factory.newInstance();
        cTSRgbColorNewInstance.setVal(new byte[]{(byte) i10, (byte) i11, (byte) i12});
        solidFill.setSrgbClr(cTSRgbColorNewInstance);
    }

    public void setLineStyle(int i10) {
        CTShapeProperties shapeProperties = getShapeProperties();
        CTLineProperties ln = shapeProperties.isSetLn() ? shapeProperties.getLn() : shapeProperties.addNewLn();
        CTPresetLineDashProperties cTPresetLineDashPropertiesNewInstance = CTPresetLineDashProperties.Factory.newInstance();
        cTPresetLineDashPropertiesNewInstance.setVal(STPresetLineDashVal.Enum.forInt(i10 + 1));
        ln.setPrstDash(cTPresetLineDashPropertiesNewInstance);
    }

    public void setLineStyleColor(int i10, int i11, int i12) {
        CTShapeProperties shapeProperties = getShapeProperties();
        CTLineProperties ln = shapeProperties.isSetLn() ? shapeProperties.getLn() : shapeProperties.addNewLn();
        CTSolidColorFillProperties solidFill = ln.isSetSolidFill() ? ln.getSolidFill() : ln.addNewSolidFill();
        CTSRgbColor cTSRgbColorNewInstance = CTSRgbColor.Factory.newInstance();
        cTSRgbColorNewInstance.setVal(new byte[]{(byte) i10, (byte) i11, (byte) i12});
        solidFill.setSrgbClr(cTSRgbColorNewInstance);
    }

    public void setLineWidth(double d) {
        CTShapeProperties shapeProperties = getShapeProperties();
        (shapeProperties.isSetLn() ? shapeProperties.getLn() : shapeProperties.addNewLn()).setW((int) (d * 12700.0d));
    }

    public void setNoFill(boolean z4) {
        CTShapeProperties shapeProperties = getShapeProperties();
        if (shapeProperties.isSetPattFill()) {
            shapeProperties.unsetPattFill();
        }
        if (shapeProperties.isSetSolidFill()) {
            shapeProperties.unsetSolidFill();
        }
        shapeProperties.setNoFill(CTNoFillProperties.Factory.newInstance());
    }
}
