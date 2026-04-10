package org.apache.poi.hslf.model;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.geom.Rectangle2D;
import java.util.Iterator;
import org.apache.poi.ddf.EscherChildAnchorRecord;
import org.apache.poi.ddf.EscherClientAnchorRecord;
import org.apache.poi.ddf.EscherContainerRecord;
import org.apache.poi.ddf.EscherOptRecord;
import org.apache.poi.ddf.EscherProperty;
import org.apache.poi.ddf.EscherRecord;
import org.apache.poi.ddf.EscherSimpleProperty;
import org.apache.poi.ddf.EscherSpRecord;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
public abstract class Shape {
    public static final int EMU_PER_CENTIMETER = 360000;
    public static final int EMU_PER_INCH = 914400;
    public static final int EMU_PER_POINT = 12700;
    public static final int MASTER_DPI = 576;
    public static final int PIXEL_DPI = 96;
    public static final int POINT_DPI = 72;
    protected EscherContainerRecord _escherContainer;
    protected Fill _fill;
    protected Shape _parent;
    protected Sheet _sheet;
    protected POILogger logger = POILogFactory.getLogger(getClass());

    public Shape(EscherContainerRecord escherContainerRecord, Shape shape) {
        this._escherContainer = escherContainerRecord;
        this._parent = shape;
    }

    public static EscherRecord getEscherChild(EscherContainerRecord escherContainerRecord, int i10) {
        Iterator<EscherRecord> childIterator = escherContainerRecord.getChildIterator();
        while (childIterator.hasNext()) {
            EscherRecord next = childIterator.next();
            if (next.getRecordId() == i10) {
                return next;
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static EscherProperty getEscherProperty(EscherOptRecord escherOptRecord, int i10) {
        if (escherOptRecord == null) {
            return null;
        }
        for (EscherProperty escherProperty : escherOptRecord.getEscherProperties()) {
            if (escherProperty.getPropertyNumber() == i10) {
                return escherProperty;
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void setEscherProperty(EscherOptRecord escherOptRecord, short s9, int i10) {
        Iterator<EscherProperty> it = escherOptRecord.getEscherProperties().iterator();
        while (it.hasNext()) {
            if (it.next().getId() == s9) {
                it.remove();
            }
        }
        if (i10 != -1) {
            escherOptRecord.addEscherProperty(new EscherSimpleProperty(s9, i10));
            escherOptRecord.sortProperties();
        }
    }

    public void afterInsert(Sheet sheet) {
        Fill fill = this._fill;
        if (fill != null) {
            fill.afterInsert(sheet);
        }
    }

    public abstract EscherContainerRecord createSpContainer(boolean z4);

    public void draw(Graphics2D graphics2D) {
        this.logger.log(3, "Rendering " + getShapeName());
    }

    public Rectangle getAnchor() {
        return getAnchor2D().getBounds();
    }

    public Rectangle2D getAnchor2D() {
        if ((((EscherSpRecord) this._escherContainer.getChildById(EscherSpRecord.RECORD_ID)).getFlags() & 2) == 0) {
            EscherClientAnchorRecord escherClientAnchorRecord = (EscherClientAnchorRecord) getEscherChild(this._escherContainer, -4080);
            new Rectangle();
            return new Rectangle2D.Float((escherClientAnchorRecord.getCol1() * 72.0f) / 576.0f, (escherClientAnchorRecord.getFlag() * 72.0f) / 576.0f, ((escherClientAnchorRecord.getDx1() - escherClientAnchorRecord.getCol1()) * 72.0f) / 576.0f, ((escherClientAnchorRecord.getRow1() - escherClientAnchorRecord.getFlag()) * 72.0f) / 576.0f);
        }
        EscherChildAnchorRecord escherChildAnchorRecord = (EscherChildAnchorRecord) getEscherChild(this._escherContainer, -4081);
        new Rectangle();
        if (escherChildAnchorRecord != null) {
            return new Rectangle2D.Float((escherChildAnchorRecord.getDx1() * 72.0f) / 576.0f, (escherChildAnchorRecord.getDy1() * 72.0f) / 576.0f, ((escherChildAnchorRecord.getDx2() - escherChildAnchorRecord.getDx1()) * 72.0f) / 576.0f, ((escherChildAnchorRecord.getDy2() - escherChildAnchorRecord.getDy1()) * 72.0f) / 576.0f);
        }
        this.logger.log(5, "EscherSpRecord.FLAG_CHILD is set but EscherChildAnchorRecord was not found");
        EscherClientAnchorRecord escherClientAnchorRecord2 = (EscherClientAnchorRecord) getEscherChild(this._escherContainer, -4080);
        new Rectangle();
        return new Rectangle2D.Float((escherClientAnchorRecord2.getCol1() * 72.0f) / 576.0f, (escherClientAnchorRecord2.getFlag() * 72.0f) / 576.0f, ((escherClientAnchorRecord2.getDx1() - escherClientAnchorRecord2.getCol1()) * 72.0f) / 576.0f, ((escherClientAnchorRecord2.getRow1() - escherClientAnchorRecord2.getFlag()) * 72.0f) / 576.0f);
    }

    public Color getColor(short s9, short s10, int i10) {
        EscherOptRecord escherOptRecord = (EscherOptRecord) getEscherChild(this._escherContainer, -4085);
        EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) getEscherProperty(escherOptRecord, s9);
        if (escherSimpleProperty == null && i10 == -1) {
            return null;
        }
        if (escherSimpleProperty != null) {
            i10 = escherSimpleProperty.getPropertyValue();
        }
        int i11 = i10 >> 24;
        int i12 = (i10 >> 16) & 255;
        int i13 = (i10 >> 8) & 255;
        int i14 = i10 & 255;
        boolean z4 = (i11 & 8) != 0;
        Sheet sheet = getSheet();
        if (z4 && sheet != null) {
            int color = sheet.getColorScheme().getColor(i14);
            i14 = color & 255;
            i13 = (color >> 8) & 255;
            i12 = (color >> 16) & 255;
        }
        EscherSimpleProperty escherSimpleProperty2 = (EscherSimpleProperty) getEscherProperty(escherOptRecord, s10);
        int propertyValue = escherSimpleProperty2 == null ? 65536 : escherSimpleProperty2.getPropertyValue();
        return new Color(i14, i13, i12, (int) (((((double) (propertyValue & 65535)) / 65536.0d) + ((double) (propertyValue >> 16))) * 255.0d));
    }

    public Fill getFill() {
        if (this._fill == null) {
            this._fill = new Fill(this);
        }
        return this._fill;
    }

    public Hyperlink getHyperlink() {
        return Hyperlink.find(this);
    }

    public Rectangle2D getLogicalAnchor2D() {
        return getAnchor2D();
    }

    public java.awt.Shape getOutline() {
        return getLogicalAnchor2D();
    }

    public Shape getParent() {
        return this._parent;
    }

    public int getShapeId() {
        EscherSpRecord escherSpRecord = (EscherSpRecord) this._escherContainer.getChildById(EscherSpRecord.RECORD_ID);
        if (escherSpRecord == null) {
            return 0;
        }
        return escherSpRecord.getShapeId();
    }

    public String getShapeName() {
        return ShapeTypes.typeName(getShapeType());
    }

    public int getShapeType() {
        return ((EscherSpRecord) this._escherContainer.getChildById(EscherSpRecord.RECORD_ID)).getShapeType();
    }

    public Sheet getSheet() {
        return this._sheet;
    }

    public EscherContainerRecord getSpContainer() {
        return this._escherContainer;
    }

    public void moveTo(float f10, float f11) {
        Rectangle2D anchor2D = getAnchor2D();
        anchor2D.setRect(f10, f11, anchor2D.getWidth(), anchor2D.getHeight());
        setAnchor(anchor2D);
    }

    public void setAnchor(Rectangle2D rectangle2D) {
        if ((((EscherSpRecord) this._escherContainer.getChildById(EscherSpRecord.RECORD_ID)).getFlags() & 2) != 0) {
            EscherChildAnchorRecord escherChildAnchorRecord = (EscherChildAnchorRecord) getEscherChild(this._escherContainer, -4081);
            escherChildAnchorRecord.setDx1((int) ((rectangle2D.getX() * 576.0d) / 72.0d));
            escherChildAnchorRecord.setDy1((int) ((rectangle2D.getY() * 576.0d) / 72.0d));
            escherChildAnchorRecord.setDx2((int) (((rectangle2D.getWidth() + rectangle2D.getX()) * 576.0d) / 72.0d));
            escherChildAnchorRecord.setDy2((int) (((rectangle2D.getHeight() + rectangle2D.getY()) * 576.0d) / 72.0d));
            return;
        }
        EscherClientAnchorRecord escherClientAnchorRecord = (EscherClientAnchorRecord) getEscherChild(this._escherContainer, -4080);
        escherClientAnchorRecord.setFlag((short) ((rectangle2D.getY() * 576.0d) / 72.0d));
        escherClientAnchorRecord.setCol1((short) ((rectangle2D.getX() * 576.0d) / 72.0d));
        escherClientAnchorRecord.setDx1((short) (((rectangle2D.getWidth() + rectangle2D.getX()) * 576.0d) / 72.0d));
        escherClientAnchorRecord.setRow1((short) (((rectangle2D.getHeight() + rectangle2D.getY()) * 576.0d) / 72.0d));
    }

    public void setShapeId(int i10) {
        EscherSpRecord escherSpRecord = (EscherSpRecord) this._escherContainer.getChildById(EscherSpRecord.RECORD_ID);
        if (escherSpRecord != null) {
            escherSpRecord.setShapeId(i10);
        }
    }

    public void setShapeType(int i10) {
        EscherSpRecord escherSpRecord = (EscherSpRecord) this._escherContainer.getChildById(EscherSpRecord.RECORD_ID);
        escherSpRecord.setShapeType((short) i10);
        escherSpRecord.setVersion((short) 2);
    }

    public void setSheet(Sheet sheet) {
        this._sheet = sheet;
    }

    public Color toRGB(int i10) {
        int i11 = (i10 >> 24) & 255;
        int i12 = (i10 >> 16) & 255;
        int i13 = (i10 >> 8) & 255;
        int i14 = i10 & 255;
        if (i11 != 254 && i11 != 255) {
            int color = getSheet().getColorScheme().getColor(i11);
            i14 = color & 255;
            i13 = (color >> 8) & 255;
            i12 = (color >> 16) & 255;
        }
        return new Color(i14, i13, i12);
    }

    public int getEscherProperty(short s9) {
        EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) getEscherProperty((EscherOptRecord) getEscherChild(this._escherContainer, -4085), s9);
        if (escherSimpleProperty == null) {
            return 0;
        }
        return escherSimpleProperty.getPropertyValue();
    }

    public int getEscherProperty(short s9, int i10) {
        EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) getEscherProperty((EscherOptRecord) getEscherChild(this._escherContainer, -4085), s9);
        return escherSimpleProperty == null ? i10 : escherSimpleProperty.getPropertyValue();
    }

    public void setEscherProperty(short s9, int i10) {
        setEscherProperty((EscherOptRecord) getEscherChild(this._escherContainer, -4085), s9, i10);
    }
}
