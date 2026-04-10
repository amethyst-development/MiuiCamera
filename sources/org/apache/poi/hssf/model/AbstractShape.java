package org.apache.poi.hssf.model;

import org.apache.poi.ddf.EscherBoolProperty;
import org.apache.poi.ddf.EscherContainerRecord;
import org.apache.poi.ddf.EscherOptRecord;
import org.apache.poi.ddf.EscherProperties;
import org.apache.poi.ddf.EscherRGBProperty;
import org.apache.poi.ddf.EscherRecord;
import org.apache.poi.ddf.EscherSimpleProperty;
import org.apache.poi.ddf.EscherSpRecord;
import org.apache.poi.hssf.record.ObjRecord;
import org.apache.poi.hssf.usermodel.HSSFAnchor;
import org.apache.poi.hssf.usermodel.HSSFComment;
import org.apache.poi.hssf.usermodel.HSSFPolygon;
import org.apache.poi.hssf.usermodel.HSSFShape;
import org.apache.poi.hssf.usermodel.HSSFSimpleShape;
import org.apache.poi.hssf.usermodel.HSSFTextbox;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public abstract class AbstractShape {
    public static AbstractShape createShape(HSSFShape hSSFShape, int i10) {
        AbstractShape simpleFilledShape;
        AbstractShape polygonShape;
        if (hSSFShape instanceof HSSFComment) {
            polygonShape = new CommentShape((HSSFComment) hSSFShape, i10);
        } else if (hSSFShape instanceof HSSFTextbox) {
            polygonShape = new TextboxShape((HSSFTextbox) hSSFShape, i10);
        } else if (hSSFShape instanceof HSSFPolygon) {
            polygonShape = new PolygonShape((HSSFPolygon) hSSFShape, i10);
        } else {
            if (!(hSSFShape instanceof HSSFSimpleShape)) {
                throw new IllegalArgumentException("Unknown shape type");
            }
            HSSFSimpleShape hSSFSimpleShape = (HSSFSimpleShape) hSSFShape;
            int shapeType = hSSFSimpleShape.getShapeType();
            if (shapeType == 1 || shapeType == 3) {
                simpleFilledShape = new SimpleFilledShape(hSSFSimpleShape, i10);
            } else if (shapeType == 20) {
                simpleFilledShape = new LineShape(hSSFSimpleShape, i10);
            } else if (shapeType == 75) {
                simpleFilledShape = new PictureShape(hSSFSimpleShape, i10);
            } else {
                if (shapeType != 201) {
                    throw new IllegalArgumentException("Do not know how to handle this type of shape");
                }
                simpleFilledShape = new ComboboxShape(hSSFSimpleShape, i10);
            }
            polygonShape = simpleFilledShape;
        }
        EscherSpRecord escherSpRecord = (EscherSpRecord) polygonShape.getSpContainer().getChildById(EscherSpRecord.RECORD_ID);
        if (hSSFShape.getParent() != null) {
            escherSpRecord.setFlags(escherSpRecord.getFlags() | 2);
        }
        return polygonShape;
    }

    public int addStandardOptions(HSSFShape hSSFShape, EscherOptRecord escherOptRecord) {
        int i10;
        escherOptRecord.addEscherProperty(new EscherBoolProperty((short) 191, 524288));
        if (hSSFShape.isNoFill()) {
            escherOptRecord.addEscherProperty(new EscherBoolProperty(EscherProperties.FILL__NOFILLHITTEST, HSSFShape.NO_FILLHITTEST_TRUE));
        } else {
            escherOptRecord.addEscherProperty(new EscherBoolProperty(EscherProperties.FILL__NOFILLHITTEST, 65536));
        }
        escherOptRecord.addEscherProperty(new EscherRGBProperty(EscherProperties.FILL__FILLCOLOR, hSSFShape.getFillColor()));
        escherOptRecord.addEscherProperty(new EscherBoolProperty((short) 959, 524288));
        escherOptRecord.addEscherProperty(new EscherRGBProperty(EscherProperties.LINESTYLE__COLOR, hSSFShape.getLineStyleColor()));
        if (hSSFShape.getLineWidth() != 9525) {
            escherOptRecord.addEscherProperty(new EscherSimpleProperty(EscherProperties.LINESTYLE__LINEWIDTH, hSSFShape.getLineWidth()));
            i10 = 6;
        } else {
            i10 = 5;
        }
        if (hSSFShape.getLineStyle() != 0) {
            escherOptRecord.addEscherProperty(new EscherSimpleProperty(EscherProperties.LINESTYLE__LINEDASHING, hSSFShape.getLineStyle()));
            escherOptRecord.addEscherProperty(new EscherSimpleProperty(EscherProperties.LINESTYLE__LINEENDCAPSTYLE, 0));
            if (hSSFShape.getLineStyle() == -1) {
                escherOptRecord.addEscherProperty(new EscherBoolProperty(EscherProperties.LINESTYLE__NOLINEDRAWDASH, 524288));
            } else {
                escherOptRecord.addEscherProperty(new EscherBoolProperty(EscherProperties.LINESTYLE__NOLINEDRAWDASH, 524296));
            }
            i10 += 3;
        }
        escherOptRecord.sortProperties();
        return i10;
    }

    public EscherRecord createAnchor(HSSFAnchor hSSFAnchor) {
        return ConvertAnchor.createAnchor(hSSFAnchor);
    }

    public int getCmoObjectId(int i10) {
        return i10 - 1024;
    }

    public abstract ObjRecord getObjRecord();

    public abstract EscherContainerRecord getSpContainer();
}
