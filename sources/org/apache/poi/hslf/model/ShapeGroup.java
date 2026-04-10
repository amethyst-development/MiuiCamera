package org.apache.poi.hslf.model;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.poi.ddf.EscherChildAnchorRecord;
import org.apache.poi.ddf.EscherClientAnchorRecord;
import org.apache.poi.ddf.EscherContainerRecord;
import org.apache.poi.ddf.EscherRecord;
import org.apache.poi.ddf.EscherSpRecord;
import org.apache.poi.ddf.EscherSpgrRecord;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public class ShapeGroup extends Shape {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ShapeGroup() {
        this(null, null);
        this._escherContainer = createSpContainer(false);
    }

    public void addShape(Shape shape) {
        this._escherContainer.addChildRecord(shape.getSpContainer());
        Sheet sheet = getSheet();
        shape.setSheet(sheet);
        shape.setShapeId(sheet.allocateShapeId());
        shape.afterInsert(sheet);
    }

    @Override // org.apache.poi.hslf.model.Shape
    public EscherContainerRecord createSpContainer(boolean z4) {
        EscherContainerRecord escherContainerRecord = new EscherContainerRecord();
        escherContainerRecord.setRecordId(EscherContainerRecord.SPGR_CONTAINER);
        escherContainerRecord.setOptions((short) 15);
        EscherContainerRecord escherContainerRecord2 = new EscherContainerRecord();
        escherContainerRecord2.setRecordId(EscherContainerRecord.SP_CONTAINER);
        escherContainerRecord2.setOptions((short) 15);
        EscherSpgrRecord escherSpgrRecord = new EscherSpgrRecord();
        escherSpgrRecord.setOptions((short) 1);
        escherContainerRecord2.addChildRecord(escherSpgrRecord);
        EscherSpRecord escherSpRecord = new EscherSpRecord();
        escherSpRecord.setOptions((short) 2);
        escherSpRecord.setFlags(513);
        escherContainerRecord2.addChildRecord(escherSpRecord);
        escherContainerRecord2.addChildRecord(new EscherClientAnchorRecord());
        escherContainerRecord.addChildRecord(escherContainerRecord2);
        return escherContainerRecord;
    }

    @Override // org.apache.poi.hslf.model.Shape
    public void draw(Graphics2D graphics2D) {
        AffineTransform transform = graphics2D.getTransform();
        for (Shape shape : getShapes()) {
            shape.draw(graphics2D);
        }
        graphics2D.setTransform(transform);
    }

    @Override // org.apache.poi.hslf.model.Shape
    public Rectangle2D getAnchor2D() {
        EscherContainerRecord escherContainerRecord = (EscherContainerRecord) this._escherContainer.getChild(0);
        EscherClientAnchorRecord escherClientAnchorRecord = (EscherClientAnchorRecord) Shape.getEscherChild(escherContainerRecord, -4080);
        Rectangle2D.Float r22 = new Rectangle2D.Float();
        if (escherClientAnchorRecord == null) {
            this.logger.log(3, "EscherClientAnchorRecord was not found for shape group. Searching for EscherChildAnchorRecord.");
            EscherChildAnchorRecord escherChildAnchorRecord = (EscherChildAnchorRecord) Shape.getEscherChild(escherContainerRecord, -4081);
            return new Rectangle2D.Float((escherChildAnchorRecord.getDx1() * 72.0f) / 576.0f, (escherChildAnchorRecord.getDy1() * 72.0f) / 576.0f, ((escherChildAnchorRecord.getDx2() - escherChildAnchorRecord.getDx1()) * 72.0f) / 576.0f, ((escherChildAnchorRecord.getDy2() - escherChildAnchorRecord.getDy1()) * 72.0f) / 576.0f);
        }
        r22.x = (escherClientAnchorRecord.getCol1() * 72.0f) / 576.0f;
        r22.y = (escherClientAnchorRecord.getFlag() * 72.0f) / 576.0f;
        r22.width = ((escherClientAnchorRecord.getDx1() - escherClientAnchorRecord.getCol1()) * 72.0f) / 576.0f;
        r22.height = ((escherClientAnchorRecord.getRow1() - escherClientAnchorRecord.getFlag()) * 72.0f) / 576.0f;
        return r22;
    }

    public Rectangle2D getCoordinates() {
        EscherSpgrRecord escherSpgrRecord = (EscherSpgrRecord) Shape.getEscherChild((EscherContainerRecord) this._escherContainer.getChild(0), -4087);
        Rectangle2D.Float r02 = new Rectangle2D.Float();
        r02.x = (escherSpgrRecord.getRectX1() * 72.0f) / 576.0f;
        r02.y = (escherSpgrRecord.getRectY1() * 72.0f) / 576.0f;
        r02.width = ((escherSpgrRecord.getRectX2() - escherSpgrRecord.getRectX1()) * 72.0f) / 576.0f;
        r02.height = ((escherSpgrRecord.getRectY2() - escherSpgrRecord.getRectY1()) * 72.0f) / 576.0f;
        return r02;
    }

    @Override // org.apache.poi.hslf.model.Shape
    public Hyperlink getHyperlink() {
        return null;
    }

    @Override // org.apache.poi.hslf.model.Shape
    public int getShapeType() {
        return ((EscherSpRecord) ((EscherContainerRecord) this._escherContainer.getChild(0)).getChildById(EscherSpRecord.RECORD_ID)).getOptions() >> 4;
    }

    public Shape[] getShapes() {
        Iterator<EscherRecord> childIterator = this._escherContainer.getChildIterator();
        if (childIterator.hasNext()) {
            childIterator.next();
        }
        ArrayList arrayList = new ArrayList();
        while (childIterator.hasNext()) {
            EscherRecord next = childIterator.next();
            if (next instanceof EscherContainerRecord) {
                Shape shapeCreateShape = ShapeFactory.createShape((EscherContainerRecord) next, this);
                shapeCreateShape.setSheet(getSheet());
                arrayList.add(shapeCreateShape);
            } else {
                this.logger.log(7, "Shape contained non container escher record, was ".concat(next.getClass().getName()));
            }
        }
        return (Shape[]) arrayList.toArray(new Shape[arrayList.size()]);
    }

    public void moveTo(int i10, int i11) {
        Rectangle anchor = getAnchor();
        int i12 = i10 - anchor.x;
        int i13 = i11 - anchor.y;
        anchor.translate(i12, i13);
        setAnchor(anchor);
        Shape[] shapes = getShapes();
        for (int i14 = 0; i14 < shapes.length; i14++) {
            Rectangle anchor2 = shapes[i14].getAnchor();
            anchor2.translate(i12, i13);
            shapes[i14].setAnchor(anchor2);
        }
    }

    public void setAnchor(Rectangle rectangle) {
        EscherContainerRecord escherContainerRecord = (EscherContainerRecord) this._escherContainer.getChild(0);
        EscherClientAnchorRecord escherClientAnchorRecord = (EscherClientAnchorRecord) Shape.getEscherChild(escherContainerRecord, -4080);
        byte[] bArr = new byte[16];
        LittleEndian.putUShort(bArr, 0, 0);
        LittleEndian.putUShort(bArr, 2, 0);
        LittleEndian.putInt(bArr, 4, 8);
        escherClientAnchorRecord.fillFields(bArr, 0, null);
        escherClientAnchorRecord.setFlag((short) ((rectangle.y * Shape.MASTER_DPI) / 72));
        escherClientAnchorRecord.setCol1((short) ((rectangle.x * Shape.MASTER_DPI) / 72));
        escherClientAnchorRecord.setDx1((short) (((rectangle.width + rectangle.x) * Shape.MASTER_DPI) / 72));
        escherClientAnchorRecord.setRow1((short) (((rectangle.height + rectangle.y) * Shape.MASTER_DPI) / 72));
        EscherSpgrRecord escherSpgrRecord = (EscherSpgrRecord) Shape.getEscherChild(escherContainerRecord, -4087);
        escherSpgrRecord.setRectX1((rectangle.x * Shape.MASTER_DPI) / 72);
        escherSpgrRecord.setRectY1((rectangle.y * Shape.MASTER_DPI) / 72);
        escherSpgrRecord.setRectX2(((rectangle.x + rectangle.width) * Shape.MASTER_DPI) / 72);
        escherSpgrRecord.setRectY2(((rectangle.y + rectangle.height) * Shape.MASTER_DPI) / 72);
    }

    public void setCoordinates(Rectangle2D rectangle2D) {
        EscherSpgrRecord escherSpgrRecord = (EscherSpgrRecord) Shape.getEscherChild((EscherContainerRecord) this._escherContainer.getChild(0), -4087);
        int iRound = (int) Math.round((rectangle2D.getX() * 576.0d) / 72.0d);
        int iRound2 = (int) Math.round((rectangle2D.getY() * 576.0d) / 72.0d);
        int iRound3 = (int) Math.round(((rectangle2D.getX() + rectangle2D.getWidth()) * 576.0d) / 72.0d);
        int iRound4 = (int) Math.round(((rectangle2D.getY() + rectangle2D.getHeight()) * 576.0d) / 72.0d);
        escherSpgrRecord.setRectX1(iRound);
        escherSpgrRecord.setRectY1(iRound2);
        escherSpgrRecord.setRectX2(iRound3);
        escherSpgrRecord.setRectY2(iRound4);
    }

    public ShapeGroup(EscherContainerRecord escherContainerRecord, Shape shape) {
        super(escherContainerRecord, shape);
    }
}
