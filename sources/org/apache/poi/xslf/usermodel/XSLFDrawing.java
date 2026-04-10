package org.apache.poi.xslf.usermodel;

import java.awt.Color;
import java.awt.Rectangle;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualDrawingProps;
import org.openxmlformats.schemas.presentationml.x2006.main.CTConnector;
import org.openxmlformats.schemas.presentationml.x2006.main.CTGraphicalObjectFrame;
import org.openxmlformats.schemas.presentationml.x2006.main.CTGroupShape;
import org.openxmlformats.schemas.presentationml.x2006.main.CTPicture;
import org.openxmlformats.schemas.presentationml.x2006.main.CTShape;

/* JADX INFO: loaded from: classes7.dex */
public class XSLFDrawing {
    private int _shapeId;
    private XSLFSheet _sheet;
    private CTGroupShape _spTree;

    public XSLFDrawing(XSLFSheet xSLFSheet, CTGroupShape cTGroupShape) {
        this._shapeId = 1;
        this._sheet = xSLFSheet;
        this._spTree = cTGroupShape;
        for (XmlObject xmlObject : xSLFSheet.getSpTree().selectPath("declare namespace p='http://schemas.openxmlformats.org/presentationml/2006/main' .//*/p:cNvPr")) {
            this._shapeId = (int) Math.max(this._shapeId, ((CTNonVisualDrawingProps) xmlObject).getId());
        }
    }

    public XSLFAutoShape createAutoShape() {
        CTShape cTShapeAddNewSp = this._spTree.addNewSp();
        int i10 = this._shapeId;
        this._shapeId = i10 + 1;
        cTShapeAddNewSp.set(XSLFAutoShape.prototype(i10));
        XSLFAutoShape xSLFAutoShape = new XSLFAutoShape(cTShapeAddNewSp, this._sheet);
        xSLFAutoShape.setAnchor(new Rectangle());
        return xSLFAutoShape;
    }

    public XSLFConnectorShape createConnector() {
        CTConnector cTConnectorAddNewCxnSp = this._spTree.addNewCxnSp();
        int i10 = this._shapeId;
        this._shapeId = i10 + 1;
        cTConnectorAddNewCxnSp.set(XSLFConnectorShape.prototype(i10));
        XSLFConnectorShape xSLFConnectorShape = new XSLFConnectorShape(cTConnectorAddNewCxnSp, this._sheet);
        xSLFConnectorShape.setAnchor(new Rectangle());
        xSLFConnectorShape.setLineColor(Color.black);
        xSLFConnectorShape.setLineWidth(0.75d);
        return xSLFConnectorShape;
    }

    public XSLFFreeformShape createFreeform() {
        CTShape cTShapeAddNewSp = this._spTree.addNewSp();
        int i10 = this._shapeId;
        this._shapeId = i10 + 1;
        cTShapeAddNewSp.set(XSLFFreeformShape.prototype(i10));
        XSLFFreeformShape xSLFFreeformShape = new XSLFFreeformShape(cTShapeAddNewSp, this._sheet);
        xSLFFreeformShape.setAnchor(new Rectangle());
        return xSLFFreeformShape;
    }

    public XSLFGroupShape createGroup() {
        CTGroupShape cTGroupShapeAddNewGrpSp = this._spTree.addNewGrpSp();
        int i10 = this._shapeId;
        this._shapeId = i10 + 1;
        cTGroupShapeAddNewGrpSp.set(XSLFGroupShape.prototype(i10));
        XSLFGroupShape xSLFGroupShape = new XSLFGroupShape(cTGroupShapeAddNewGrpSp, this._sheet);
        xSLFGroupShape.setAnchor(new Rectangle());
        return xSLFGroupShape;
    }

    public XSLFPictureShape createPicture(String str) {
        CTPicture cTPictureAddNewPic = this._spTree.addNewPic();
        int i10 = this._shapeId;
        this._shapeId = i10 + 1;
        cTPictureAddNewPic.set(XSLFPictureShape.prototype(i10, str));
        XSLFPictureShape xSLFPictureShape = new XSLFPictureShape(cTPictureAddNewPic, this._sheet);
        xSLFPictureShape.setAnchor(new Rectangle());
        return xSLFPictureShape;
    }

    public XSLFTable createTable() {
        CTGraphicalObjectFrame cTGraphicalObjectFrameAddNewGraphicFrame = this._spTree.addNewGraphicFrame();
        int i10 = this._shapeId;
        this._shapeId = i10 + 1;
        cTGraphicalObjectFrameAddNewGraphicFrame.set(XSLFTable.prototype(i10));
        XSLFTable xSLFTable = new XSLFTable(cTGraphicalObjectFrameAddNewGraphicFrame, this._sheet);
        xSLFTable.setAnchor(new Rectangle());
        return xSLFTable;
    }

    public XSLFTextBox createTextBox() {
        CTShape cTShapeAddNewSp = this._spTree.addNewSp();
        int i10 = this._shapeId;
        this._shapeId = i10 + 1;
        cTShapeAddNewSp.set(XSLFTextBox.prototype(i10));
        XSLFTextBox xSLFTextBox = new XSLFTextBox(cTShapeAddNewSp, this._sheet);
        xSLFTextBox.setAnchor(new Rectangle());
        return xSLFTextBox;
    }
}
