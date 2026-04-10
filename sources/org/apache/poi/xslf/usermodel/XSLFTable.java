package org.apache.poi.xslf.usermodel;

import A.B2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import javax.xml.namespace.QName;
import org.apache.poi.POIXMLException;
import org.apache.poi.util.Internal;
import org.apache.poi.util.Units;
import org.apache.xmlbeans.XmlCursor;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.impl.values.XmlAnyTypeImpl;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGraphicalObjectData;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualDrawingProps;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTable;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableRow;
import org.openxmlformats.schemas.presentationml.x2006.main.CTGraphicalObjectFrame;
import org.openxmlformats.schemas.presentationml.x2006.main.CTGraphicalObjectFrameNonVisual;

/* JADX INFO: loaded from: classes7.dex */
public class XSLFTable extends XSLFGraphicFrame implements Iterable<XSLFTableRow> {
    static String TABLE_URI = "http://schemas.openxmlformats.org/drawingml/2006/table";
    private List<XSLFTableRow> _rows;
    private CTTable _table;

    public XSLFTable(CTGraphicalObjectFrame cTGraphicalObjectFrame, XSLFSheet xSLFSheet) {
        super(cTGraphicalObjectFrame, xSLFSheet);
        XmlObject[] xmlObjectArrSelectPath = cTGraphicalObjectFrame.getGraphic().getGraphicData().selectPath("declare namespace a='http://schemas.openxmlformats.org/drawingml/2006/main' ./a:tbl");
        if (xmlObjectArrSelectPath.length == 0) {
            throw new IllegalStateException("a:tbl element was not found in\n " + cTGraphicalObjectFrame.getGraphic().getGraphicData());
        }
        XmlObject xmlObject = xmlObjectArrSelectPath[0];
        if (xmlObject instanceof XmlAnyTypeImpl) {
            try {
                xmlObjectArrSelectPath[0] = CTTable.Factory.parse(xmlObject.toString());
            } catch (XmlException e) {
                throw new POIXMLException(e);
            }
        }
        this._table = (CTTable) xmlObjectArrSelectPath[0];
        this._rows = new ArrayList(this._table.sizeOfTrArray());
        Iterator<CTTableRow> it = this._table.getTrList().iterator();
        while (it.hasNext()) {
            this._rows.add(new XSLFTableRow(it.next(), this));
        }
    }

    public static CTGraphicalObjectFrame prototype(int i10) {
        CTGraphicalObjectFrame cTGraphicalObjectFrameNewInstance = CTGraphicalObjectFrame.Factory.newInstance();
        CTGraphicalObjectFrameNonVisual cTGraphicalObjectFrameNonVisualAddNewNvGraphicFramePr = cTGraphicalObjectFrameNewInstance.addNewNvGraphicFramePr();
        CTNonVisualDrawingProps cTNonVisualDrawingPropsAddNewCNvPr = cTGraphicalObjectFrameNonVisualAddNewNvGraphicFramePr.addNewCNvPr();
        cTNonVisualDrawingPropsAddNewCNvPr.setName("Table " + i10);
        cTNonVisualDrawingPropsAddNewCNvPr.setId((long) (i10 + 1));
        cTGraphicalObjectFrameNonVisualAddNewNvGraphicFramePr.addNewCNvGraphicFramePr().addNewGraphicFrameLocks().setNoGrp(true);
        cTGraphicalObjectFrameNonVisualAddNewNvGraphicFramePr.addNewNvPr();
        cTGraphicalObjectFrameNewInstance.addNewXfrm();
        CTGraphicalObjectData cTGraphicalObjectDataAddNewGraphicData = cTGraphicalObjectFrameNewInstance.addNewGraphic().addNewGraphicData();
        XmlCursor xmlCursorNewCursor = cTGraphicalObjectDataAddNewGraphicData.newCursor();
        xmlCursorNewCursor.toNextToken();
        xmlCursorNewCursor.beginElement(new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "tbl"));
        xmlCursorNewCursor.beginElement(new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "tblPr"));
        xmlCursorNewCursor.toNextToken();
        xmlCursorNewCursor.beginElement(new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "tblGrid"));
        xmlCursorNewCursor.dispose();
        cTGraphicalObjectDataAddNewGraphicData.setUri(TABLE_URI);
        return cTGraphicalObjectFrameNewInstance;
    }

    public XSLFTableRow addRow() {
        XSLFTableRow xSLFTableRow = new XSLFTableRow(this._table.addNewTr(), this);
        xSLFTableRow.setHeight(20.0d);
        this._rows.add(xSLFTableRow);
        return xSLFTableRow;
    }

    @Internal
    public CTTable getCTTable() {
        return this._table;
    }

    public double getColumnWidth(int i10) {
        return Units.toPoints(this._table.getTblGrid().getGridColArray(i10).getW());
    }

    public int getNumberOfColumns() {
        return this._table.getTblGrid().sizeOfGridColArray();
    }

    public int getNumberOfRows() {
        return this._table.sizeOfTrArray();
    }

    public List<XSLFTableRow> getRows() {
        return Collections.unmodifiableList(this._rows);
    }

    @Override // java.lang.Iterable
    public Iterator<XSLFTableRow> iterator() {
        return this._rows.iterator();
    }

    public void mergeCells(int i10, int i11, int i12, int i13) {
        if (i10 > i11) {
            throw new IllegalArgumentException(B2.e(i10, i11, "Cannot merge, first row > last row : ", " > "));
        }
        if (i12 > i13) {
            throw new IllegalArgumentException(B2.e(i12, i13, "Cannot merge, first column > last column : ", " > "));
        }
        int i14 = (i11 - i10) + 1;
        boolean z4 = i14 > 1;
        int i15 = (i13 - i12) + 1;
        boolean z7 = i15 > 1;
        for (int i16 = i10; i16 <= i11; i16++) {
            XSLFTableRow xSLFTableRow = this._rows.get(i16);
            for (int i17 = i12; i17 <= i13; i17++) {
                XSLFTableCell xSLFTableCell = xSLFTableRow.getCells().get(i17);
                if (z4) {
                    if (i16 == i10) {
                        xSLFTableCell.setRowSpan(i14);
                    } else {
                        xSLFTableCell.setVMerge(true);
                    }
                }
                if (z7) {
                    if (i17 == i12) {
                        xSLFTableCell.setGridSpan(i15);
                    } else {
                        xSLFTableCell.setHMerge(true);
                    }
                }
            }
        }
    }

    public void setColumnWidth(int i10, double d) {
        this._table.getTblGrid().getGridColArray(i10).setW(Units.toEMU(d));
    }
}
