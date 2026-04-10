package org.apache.poi.hslf.model;

import A.C0644w3;
import java.awt.Rectangle;
import java.awt.geom.Rectangle2D;
import org.apache.poi.ddf.EscherContainerRecord;
import org.apache.poi.ddf.EscherOptRecord;
import org.apache.poi.ddf.EscherProperties;

/* JADX INFO: loaded from: classes7.dex */
public final class TableCell extends TextBox {
    protected static final int DEFAULT_HEIGHT = 40;
    protected static final int DEFAULT_WIDTH = 100;
    private Line borderBottom;
    private Line borderLeft;
    private Line borderRight;
    private Line borderTop;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public TableCell(EscherContainerRecord escherContainerRecord, Shape shape) {
        super(escherContainerRecord, shape);
    }

    public void anchorBorder(int i10, Line line) {
        Rectangle anchor = getAnchor();
        Rectangle rectangle = new Rectangle();
        if (i10 == 1) {
            rectangle.x = anchor.x;
            rectangle.y = anchor.y;
            rectangle.width = anchor.width;
            rectangle.height = 0;
        } else if (i10 == 2) {
            rectangle.x = anchor.x + anchor.width;
            rectangle.y = anchor.y;
            rectangle.width = 0;
            rectangle.height = anchor.height;
        } else if (i10 == 3) {
            rectangle.x = anchor.x;
            rectangle.y = anchor.y + anchor.height;
            rectangle.width = anchor.width;
            rectangle.height = 0;
        } else {
            if (i10 != 4) {
                throw new IllegalArgumentException(C0644w3.i("Unknown border type: ", i10));
            }
            rectangle.x = anchor.x;
            rectangle.y = anchor.y;
            rectangle.width = 0;
            rectangle.height = anchor.height;
        }
        line.setAnchor(rectangle);
    }

    @Override // org.apache.poi.hslf.model.TextBox, org.apache.poi.hslf.model.SimpleShape, org.apache.poi.hslf.model.Shape
    public EscherContainerRecord createSpContainer(boolean z4) {
        EscherContainerRecord escherContainerRecordCreateSpContainer = super.createSpContainer(z4);
        this._escherContainer = escherContainerRecordCreateSpContainer;
        EscherOptRecord escherOptRecord = (EscherOptRecord) Shape.getEscherChild(escherContainerRecordCreateSpContainer, -4085);
        Shape.setEscherProperty(escherOptRecord, (short) 128, 0);
        Shape.setEscherProperty(escherOptRecord, (short) 191, 131072);
        Shape.setEscherProperty(escherOptRecord, EscherProperties.FILL__NOFILLHITTEST, 1376257);
        Shape.setEscherProperty(escherOptRecord, EscherProperties.SHADOWSTYLE__SHADOWOBSURED, 131072);
        Shape.setEscherProperty(escherOptRecord, (short) 127, 262144);
        return this._escherContainer;
    }

    public Line getBorderBottom() {
        return this.borderBottom;
    }

    public Line getBorderLeft() {
        return this.borderLeft;
    }

    public Line getBorderRight() {
        return this.borderRight;
    }

    public Line getBorderTop() {
        return this.borderTop;
    }

    public void setAnchor(Rectangle rectangle) {
        super.setAnchor((Rectangle2D) rectangle);
        Line line = this.borderTop;
        if (line != null) {
            anchorBorder(1, line);
        }
        Line line2 = this.borderRight;
        if (line2 != null) {
            anchorBorder(2, line2);
        }
        Line line3 = this.borderBottom;
        if (line3 != null) {
            anchorBorder(3, line3);
        }
        Line line4 = this.borderLeft;
        if (line4 != null) {
            anchorBorder(4, line4);
        }
    }

    public void setBorderBottom(Line line) {
        if (line != null) {
            anchorBorder(3, line);
        }
        this.borderBottom = line;
    }

    public void setBorderLeft(Line line) {
        if (line != null) {
            anchorBorder(4, line);
        }
        this.borderLeft = line;
    }

    public void setBorderRight(Line line) {
        if (line != null) {
            anchorBorder(2, line);
        }
        this.borderRight = line;
    }

    public void setBorderTop(Line line) {
        if (line != null) {
            anchorBorder(1, line);
        }
        this.borderTop = line;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public TableCell(Shape shape) {
        super(shape);
        setShapeType(1);
    }
}
