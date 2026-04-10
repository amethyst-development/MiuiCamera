package org.apache.poi.hslf.model;

import A3.H2;
import java.awt.Rectangle;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import org.apache.poi.ddf.EscherArrayProperty;
import org.apache.poi.ddf.EscherContainerRecord;
import org.apache.poi.ddf.EscherOptRecord;
import org.apache.poi.ddf.EscherProperties;
import org.apache.poi.ddf.EscherRecord;
import org.apache.poi.ddf.EscherSimpleProperty;
import org.apache.poi.ddf.EscherTertiaryOptRecord;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public final class Table extends ShapeGroup {
    protected static final int BORDERS_ALL = 5;
    protected static final int BORDERS_INSIDE = 7;
    protected static final int BORDERS_NONE = 8;
    protected static final int BORDERS_OUTSIDE = 6;
    protected static final int BORDER_BOTTOM = 3;
    protected static final int BORDER_LEFT = 4;
    protected static final int BORDER_RIGHT = 2;
    protected static final int BORDER_TOP = 1;
    protected TableCell[][] cells;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Table(int i10, int i11) {
        if (i10 < 1) {
            throw new IllegalArgumentException("The number of rows must be greater than 1");
        }
        if (i11 < 1) {
            throw new IllegalArgumentException("The number of columns must be greater than 1");
        }
        this.cells = (TableCell[][]) Array.newInstance((Class<?>) TableCell.class, i10, i11);
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < this.cells.length; i14++) {
            i12 = 0;
            int i15 = 0;
            while (true) {
                TableCell[] tableCellArr = this.cells[i14];
                if (i15 < tableCellArr.length) {
                    tableCellArr[i15] = new TableCell(this);
                    this.cells[i14][i15].setAnchor(new Rectangle(i12, i13, 100, 40));
                    i12 += 100;
                    i15++;
                }
            }
            i13 += 40;
        }
        setAnchor(new Rectangle(0, 0, i12, i13));
        EscherContainerRecord escherContainerRecord = (EscherContainerRecord) getSpContainer().getChild(0);
        EscherOptRecord escherOptRecord = new EscherOptRecord();
        escherOptRecord.setRecordId(EscherTertiaryOptRecord.RECORD_ID);
        escherOptRecord.addEscherProperty(new EscherSimpleProperty(EscherProperties.GROUPSHAPE__TABLEPROPERTIES, 1));
        EscherArrayProperty escherArrayProperty = new EscherArrayProperty((short) 17312, false, null);
        escherArrayProperty.setSizeOfElements(4);
        escherArrayProperty.setNumberOfElementsInArray(i10);
        escherArrayProperty.setNumberOfElementsInMemory(i10);
        escherOptRecord.addEscherProperty(escherArrayProperty);
        List<EscherRecord> childRecords = escherContainerRecord.getChildRecords();
        childRecords.add(childRecords.size() - 1, escherOptRecord);
        escherContainerRecord.setChildRecords(childRecords);
    }

    private Line cloneBorder(Line line) {
        Line lineCreateBorder = createBorder();
        lineCreateBorder.setLineWidth(line.getLineWidth());
        lineCreateBorder.setLineStyle(line.getLineStyle());
        lineCreateBorder.setLineDashing(line.getLineDashing());
        lineCreateBorder.setLineColor(line.getLineColor());
        return lineCreateBorder;
    }

    @Override // org.apache.poi.hslf.model.Shape
    public void afterInsert(Sheet sheet) {
        super.afterInsert(sheet);
        EscherArrayProperty escherArrayProperty = (EscherArrayProperty) ((EscherOptRecord) H2.g(2, ((EscherContainerRecord) getSpContainer().getChild(0)).getChildRecords())).getEscherProperty(1);
        int i10 = 0;
        while (true) {
            TableCell[][] tableCellArr = this.cells;
            if (i10 >= tableCellArr.length) {
                return;
            }
            byte[] bArr = new byte[4];
            LittleEndian.putInt(bArr, (tableCellArr[i10][0].getAnchor().height * Shape.MASTER_DPI) / 72);
            escherArrayProperty.setElement(i10, bArr);
            int i11 = 0;
            while (true) {
                TableCell[] tableCellArr2 = this.cells[i10];
                if (i11 < tableCellArr2.length) {
                    TableCell tableCell = tableCellArr2[i11];
                    addShape(tableCell);
                    Shape borderTop = tableCell.getBorderTop();
                    if (borderTop != null) {
                        addShape(borderTop);
                    }
                    Shape borderRight = tableCell.getBorderRight();
                    if (borderRight != null) {
                        addShape(borderRight);
                    }
                    Shape borderBottom = tableCell.getBorderBottom();
                    if (borderBottom != null) {
                        addShape(borderBottom);
                    }
                    Shape borderLeft = tableCell.getBorderLeft();
                    if (borderLeft != null) {
                        addShape(borderLeft);
                    }
                    i11++;
                }
            }
            i10++;
        }
    }

    public Line createBorder() {
        Line line = new Line(this);
        EscherOptRecord escherOptRecord = (EscherOptRecord) Shape.getEscherChild(line.getSpContainer(), -4085);
        Shape.setEscherProperty(escherOptRecord, EscherProperties.GEOMETRY__SHAPEPATH, -1);
        Shape.setEscherProperty(escherOptRecord, EscherProperties.GEOMETRY__FILLOK, -1);
        Shape.setEscherProperty(escherOptRecord, EscherProperties.SHADOWSTYLE__SHADOWOBSURED, 131072);
        Shape.setEscherProperty(escherOptRecord, EscherProperties.THREED__LIGHTFACE, 524288);
        return line;
    }

    public TableCell getCell(int i10, int i11) {
        return this.cells[i10][i11];
    }

    public int getNumberOfColumns() {
        return this.cells[0].length;
    }

    public int getNumberOfRows() {
        return this.cells.length;
    }

    public void initTable() {
        Shape[] shapes = getShapes();
        Arrays.sort(shapes, new Comparator() { // from class: org.apache.poi.hslf.model.Table.1
            @Override // java.util.Comparator
            public int compare(Object obj, Object obj2) {
                Rectangle anchor = ((Shape) obj).getAnchor();
                Rectangle anchor2 = ((Shape) obj2).getAnchor();
                int i10 = anchor.y - anchor2.y;
                return i10 == 0 ? anchor.x - anchor2.x : i10;
            }
        });
        ArrayList arrayList = new ArrayList();
        int i10 = -1;
        ArrayList arrayList2 = null;
        int iMax = 0;
        for (int i11 = 0; i11 < shapes.length; i11++) {
            Shape shape = shapes[i11];
            if (shape instanceof TextShape) {
                Rectangle anchor = shape.getAnchor();
                if (anchor.y != i10) {
                    i10 = anchor.y;
                    arrayList2 = new ArrayList();
                    arrayList.add(arrayList2);
                }
                arrayList2.add(shapes[i11]);
                iMax = Math.max(iMax, arrayList2.size());
            }
        }
        this.cells = (TableCell[][]) Array.newInstance((Class<?>) TableCell.class, arrayList.size(), iMax);
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            ArrayList arrayList3 = (ArrayList) arrayList.get(i12);
            for (int i13 = 0; i13 < arrayList3.size(); i13++) {
                TextShape textShape = (TextShape) arrayList3.get(i13);
                this.cells[i12][i13] = new TableCell(textShape.getSpContainer(), getParent());
                this.cells[i12][i13].setSheet(textShape.getSheet());
            }
        }
    }

    public void setAllBorders(Line line) {
        for (int i10 = 0; i10 < this.cells.length; i10++) {
            int i11 = 0;
            while (true) {
                TableCell[] tableCellArr = this.cells[i10];
                if (i11 < tableCellArr.length) {
                    TableCell tableCell = tableCellArr[i11];
                    tableCell.setBorderTop(cloneBorder(line));
                    tableCell.setBorderLeft(cloneBorder(line));
                    if (i11 == this.cells[i10].length - 1) {
                        tableCell.setBorderRight(cloneBorder(line));
                    }
                    if (i10 == this.cells.length - 1) {
                        tableCell.setBorderBottom(cloneBorder(line));
                    }
                    i11++;
                }
            }
        }
    }

    public void setColumnWidth(int i10, int i11) {
        int i12 = 0;
        int i13 = i11 - this.cells[0][i10].getAnchor().width;
        while (true) {
            TableCell[][] tableCellArr = this.cells;
            if (i12 >= tableCellArr.length) {
                Rectangle anchor = getAnchor();
                anchor.width += i13;
                setAnchor(anchor);
                return;
            }
            Rectangle anchor2 = tableCellArr[i12][i10].getAnchor();
            anchor2.width = i11;
            this.cells[i12][i10].setAnchor(anchor2);
            if (i10 < this.cells[i12].length - 1) {
                int i14 = i10 + 1;
                while (true) {
                    TableCell[] tableCellArr2 = this.cells[i12];
                    if (i14 < tableCellArr2.length) {
                        Rectangle anchor3 = tableCellArr2[i14].getAnchor();
                        anchor3.x += i13;
                        this.cells[i12][i14].setAnchor(anchor3);
                        i14++;
                    }
                }
            }
            i12++;
        }
    }

    public void setInsideBorders(Line line) {
        for (int i10 = 0; i10 < this.cells.length; i10++) {
            int i11 = 0;
            while (true) {
                TableCell[] tableCellArr = this.cells[i10];
                if (i11 < tableCellArr.length) {
                    TableCell tableCell = tableCellArr[i11];
                    if (i11 != tableCellArr.length - 1) {
                        tableCell.setBorderRight(cloneBorder(line));
                    } else {
                        tableCell.setBorderLeft(null);
                        tableCell.setBorderLeft(null);
                    }
                    if (i10 != this.cells.length - 1) {
                        tableCell.setBorderBottom(cloneBorder(line));
                    } else {
                        tableCell.setBorderTop(null);
                        tableCell.setBorderBottom(null);
                    }
                    i11++;
                }
            }
        }
    }

    public void setOutsideBorders(Line line) {
        for (int i10 = 0; i10 < this.cells.length; i10++) {
            int i11 = 0;
            while (true) {
                TableCell[] tableCellArr = this.cells[i10];
                if (i11 < tableCellArr.length) {
                    TableCell tableCell = tableCellArr[i11];
                    if (i11 == 0) {
                        tableCell.setBorderLeft(cloneBorder(line));
                    }
                    if (i11 == this.cells[i10].length - 1) {
                        tableCell.setBorderRight(cloneBorder(line));
                    } else {
                        tableCell.setBorderLeft(null);
                        tableCell.setBorderLeft(null);
                    }
                    if (i10 == 0) {
                        tableCell.setBorderTop(cloneBorder(line));
                    } else if (i10 == this.cells.length - 1) {
                        tableCell.setBorderBottom(cloneBorder(line));
                    } else {
                        tableCell.setBorderTop(null);
                        tableCell.setBorderBottom(null);
                    }
                    i11++;
                }
            }
        }
    }

    public void setRowHeight(int i10, int i11) {
        int i12 = i11 - this.cells[i10][0].getAnchor().height;
        for (int i13 = i10; i13 < this.cells.length; i13++) {
            int i14 = 0;
            while (true) {
                TableCell[] tableCellArr = this.cells[i13];
                if (i14 < tableCellArr.length) {
                    Rectangle anchor = tableCellArr[i14].getAnchor();
                    if (i13 == i10) {
                        anchor.height = i11;
                    } else {
                        anchor.y += i12;
                    }
                    this.cells[i13][i14].setAnchor(anchor);
                    i14++;
                }
            }
        }
        Rectangle anchor2 = getAnchor();
        anchor2.height += i12;
        setAnchor(anchor2);
    }

    @Override // org.apache.poi.hslf.model.Shape
    public void setSheet(Sheet sheet) {
        super.setSheet(sheet);
        if (this.cells == null) {
            initTable();
        }
    }

    public Table(EscherContainerRecord escherContainerRecord, Shape shape) {
        super(escherContainerRecord, shape);
    }
}
