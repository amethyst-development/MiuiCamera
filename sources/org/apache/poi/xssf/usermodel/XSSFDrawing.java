package org.apache.poi.xssf.usermodel;

import Cj.d;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import javax.xml.namespace.QName;
import org.apache.poi.POIXMLDocumentPart;
import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.openxml4j.opc.PackagePart;
import org.apache.poi.openxml4j.opc.PackageRelationship;
import org.apache.poi.openxml4j.opc.TargetMode;
import org.apache.poi.ss.usermodel.ClientAnchor;
import org.apache.poi.ss.usermodel.Drawing;
import org.apache.poi.util.Internal;
import org.apache.poi.xssf.model.CommentsTable;
import org.apache.xmlbeans.XmlCursor;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTConnector;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTDrawing;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTGraphicalObjectFrame;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTGroupShape;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTMarker;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTOneCellAnchor;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTPicture;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTShape;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTTwoCellAnchor;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.STEditAs;
import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;

/* JADX INFO: loaded from: classes7.dex */
public final class XSSFDrawing extends POIXMLDocumentPart implements Drawing {
    protected static final String NAMESPACE_A = "http://schemas.openxmlformats.org/drawingml/2006/main";
    protected static final String NAMESPACE_C = "http://schemas.openxmlformats.org/drawingml/2006/chart";
    private CTDrawing drawing;
    private long numOfGraphicFrames;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XSSFDrawing() {
        this.numOfGraphicFrames = 0L;
        this.drawing = newDrawing();
    }

    private XSSFGraphicFrame createGraphicFrame(XSSFClientAnchor xSSFClientAnchor) {
        CTGraphicalObjectFrame cTGraphicalObjectFrameAddNewGraphicFrame = createTwoCellAnchor(xSSFClientAnchor).addNewGraphicFrame();
        cTGraphicalObjectFrameAddNewGraphicFrame.set(XSSFGraphicFrame.prototype());
        long j10 = this.numOfGraphicFrames;
        this.numOfGraphicFrames = 1 + j10;
        XSSFGraphicFrame xSSFGraphicFrame = new XSSFGraphicFrame(this, cTGraphicalObjectFrameAddNewGraphicFrame);
        xSSFGraphicFrame.setAnchor(xSSFClientAnchor);
        xSSFGraphicFrame.setId(j10);
        xSSFGraphicFrame.setName("Diagramm" + j10);
        return xSSFGraphicFrame;
    }

    private CTTwoCellAnchor createTwoCellAnchor(XSSFClientAnchor xSSFClientAnchor) {
        CTTwoCellAnchor cTTwoCellAnchorAddNewTwoCellAnchor = this.drawing.addNewTwoCellAnchor();
        cTTwoCellAnchorAddNewTwoCellAnchor.setFrom(xSSFClientAnchor.getFrom());
        cTTwoCellAnchorAddNewTwoCellAnchor.setTo(xSSFClientAnchor.getTo());
        cTTwoCellAnchorAddNewTwoCellAnchor.addNewClientData();
        xSSFClientAnchor.setTo(cTTwoCellAnchorAddNewTwoCellAnchor.getTo());
        xSSFClientAnchor.setFrom(cTTwoCellAnchorAddNewTwoCellAnchor.getFrom());
        int anchorType = xSSFClientAnchor.getAnchorType();
        STEditAs.Enum r22 = anchorType != 0 ? (anchorType == 2 || anchorType != 3) ? STEditAs.ONE_CELL : STEditAs.ABSOLUTE : STEditAs.TWO_CELL;
        cTTwoCellAnchorAddNewTwoCellAnchor.setEditAs(r22);
        return cTTwoCellAnchorAddNewTwoCellAnchor;
    }

    private XSSFAnchor getAnchorFromParent(XmlObject xmlObject) {
        XmlCursor xmlCursorNewCursor = xmlObject.newCursor();
        XmlObject object = xmlCursorNewCursor.toParent() ? xmlCursorNewCursor.getObject() : null;
        xmlCursorNewCursor.dispose();
        if (object == null) {
            return null;
        }
        if (object instanceof CTTwoCellAnchor) {
            CTTwoCellAnchor cTTwoCellAnchor = (CTTwoCellAnchor) object;
            return new XSSFClientAnchor(cTTwoCellAnchor.getFrom(), cTTwoCellAnchor.getTo());
        }
        if (object instanceof CTOneCellAnchor) {
            return new XSSFClientAnchor(((CTOneCellAnchor) object).getFrom(), CTMarker.Factory.newInstance());
        }
        return null;
    }

    private static CTDrawing newDrawing() {
        return CTDrawing.Factory.newInstance();
    }

    private long newShapeId() {
        return this.drawing.sizeOfTwoCellAnchorArray() + 1;
    }

    public PackageRelationship addPictureReference(int i10) {
        XSSFPictureData xSSFPictureData = ((XSSFWorkbook) getParent().getParent()).getAllPictures().get(i10);
        PackageRelationship packageRelationshipAddRelationship = getPackagePart().addRelationship(xSSFPictureData.getPackagePart().getPartName(), TargetMode.INTERNAL, XSSFRelation.IMAGES.getRelation());
        addRelation(packageRelationshipAddRelationship.getId(), new XSSFPictureData(xSSFPictureData.getPackagePart(), packageRelationshipAddRelationship));
        return packageRelationshipAddRelationship;
    }

    @Override // org.apache.poi.POIXMLDocumentPart
    public void commit() throws IOException {
        XmlOptions xmlOptions = new XmlOptions(POIXMLDocumentPart.DEFAULT_XML_OPTIONS);
        xmlOptions.setSaveSyntheticDocumentElement(new QName(CTDrawing.type.getName().getNamespaceURI(), "wsDr", "xdr"));
        HashMap map = new HashMap();
        map.put(NAMESPACE_A, "a");
        map.put(STRelationshipId.type.getName().getNamespaceURI(), "r");
        xmlOptions.setSaveSuggestedPrefixes(map);
        OutputStream outputStream = getPackagePart().getOutputStream();
        this.drawing.save(outputStream, xmlOptions);
        outputStream.close();
    }

    public XSSFConnector createConnector(XSSFClientAnchor xSSFClientAnchor) {
        CTConnector cTConnectorAddNewCxnSp = createTwoCellAnchor(xSSFClientAnchor).addNewCxnSp();
        cTConnectorAddNewCxnSp.set(XSSFConnector.prototype());
        XSSFConnector xSSFConnector = new XSSFConnector(this, cTConnectorAddNewCxnSp);
        xSSFConnector.anchor = xSSFClientAnchor;
        return xSSFConnector;
    }

    public XSSFShapeGroup createGroup(XSSFClientAnchor xSSFClientAnchor) {
        CTGroupShape cTGroupShapeAddNewGrpSp = createTwoCellAnchor(xSSFClientAnchor).addNewGrpSp();
        cTGroupShapeAddNewGrpSp.set(XSSFShapeGroup.prototype());
        XSSFShapeGroup xSSFShapeGroup = new XSSFShapeGroup(this, cTGroupShapeAddNewGrpSp);
        xSSFShapeGroup.anchor = xSSFClientAnchor;
        return xSSFShapeGroup;
    }

    public XSSFSimpleShape createSimpleShape(XSSFClientAnchor xSSFClientAnchor) {
        long jNewShapeId = newShapeId();
        CTShape cTShapeAddNewSp = createTwoCellAnchor(xSSFClientAnchor).addNewSp();
        cTShapeAddNewSp.set(XSSFSimpleShape.prototype());
        cTShapeAddNewSp.getNvSpPr().getCNvPr().setId(jNewShapeId);
        XSSFSimpleShape xSSFSimpleShape = new XSSFSimpleShape(this, cTShapeAddNewSp);
        xSSFSimpleShape.anchor = xSSFClientAnchor;
        return xSSFSimpleShape;
    }

    public XSSFTextBox createTextbox(XSSFClientAnchor xSSFClientAnchor) {
        long jNewShapeId = newShapeId();
        CTShape cTShapeAddNewSp = createTwoCellAnchor(xSSFClientAnchor).addNewSp();
        cTShapeAddNewSp.set(XSSFSimpleShape.prototype());
        cTShapeAddNewSp.getNvSpPr().getCNvPr().setId(jNewShapeId);
        XSSFTextBox xSSFTextBox = new XSSFTextBox(this, cTShapeAddNewSp);
        xSSFTextBox.anchor = xSSFClientAnchor;
        return xSSFTextBox;
    }

    @Internal
    public CTDrawing getCTDrawing() {
        return this.drawing;
    }

    public List<XSSFChart> getCharts() {
        ArrayList arrayList = new ArrayList();
        for (POIXMLDocumentPart pOIXMLDocumentPart : getRelations()) {
            if (pOIXMLDocumentPart instanceof XSSFChart) {
                arrayList.add((XSSFChart) pOIXMLDocumentPart);
            }
        }
        return arrayList;
    }

    public List<XSSFShape> getShapes() {
        ArrayList arrayList = new ArrayList();
        for (XmlObject xmlObject : this.drawing.selectPath("./*/*")) {
            XSSFShape xSSFPicture = xmlObject instanceof CTPicture ? new XSSFPicture(this, (CTPicture) xmlObject) : xmlObject instanceof CTConnector ? new XSSFConnector(this, (CTConnector) xmlObject) : xmlObject instanceof CTShape ? new XSSFSimpleShape(this, (CTShape) xmlObject) : xmlObject instanceof CTGraphicalObjectFrame ? new XSSFGraphicFrame(this, (CTGraphicalObjectFrame) xmlObject) : xmlObject instanceof CTGroupShape ? new XSSFShapeGroup(this, (CTGroupShape) xmlObject) : null;
            if (xSSFPicture != null) {
                xSSFPicture.anchor = getAnchorFromParent(xmlObject);
                arrayList.add(xSSFPicture);
            }
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: createAnchor(IIIIIIII)Lorg/apache/poi/ss/usermodel/ClientAnchor; */
    @Override // org.apache.poi.ss.usermodel.Drawing
    public XSSFClientAnchor createAnchor(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        return new XSSFClientAnchor(i10, i11, i12, i13, i14, i15, i16, i17);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: createCellComment(Lorg/apache/poi/ss/usermodel/ClientAnchor;)Lorg/apache/poi/ss/usermodel/Comment; */
    @Override // org.apache.poi.ss.usermodel.Drawing
    public XSSFComment createCellComment(ClientAnchor clientAnchor) {
        XSSFClientAnchor xSSFClientAnchor = (XSSFClientAnchor) clientAnchor;
        XSSFSheet xSSFSheet = (XSSFSheet) getParent();
        CommentsTable commentsTable = xSSFSheet.getCommentsTable(true);
        d dVarNewCommentShape = xSSFSheet.getVMLDrawing(true).newCommentShape();
        if (!xSSFClientAnchor.isSet()) {
            XSSFComment xSSFComment = new XSSFComment(commentsTable, commentsTable.newComment(), dVarNewCommentShape);
            xSSFComment.setColumn(xSSFClientAnchor.getCol1());
            xSSFComment.setRow(xSSFClientAnchor.getRow1());
            return xSSFComment;
        }
        xSSFClientAnchor.getCol1();
        xSSFClientAnchor.getRow1();
        xSSFClientAnchor.getCol2();
        xSSFClientAnchor.getRow2();
        dVarNewCommentShape.g();
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public XSSFChart createChart(XSSFClientAnchor xSSFClientAnchor) {
        OPCPackage oPCPackage = getPackagePart().getPackage();
        XSSFRelation xSSFRelation = XSSFRelation.CHART;
        XSSFChart xSSFChart = (XSSFChart) createRelationship(xSSFRelation, XSSFFactory.getInstance(), oPCPackage.getPartsByContentType(xSSFRelation.getContentType()).size() + 1);
        createGraphicFrame(xSSFClientAnchor).setChart(xSSFChart, xSSFChart.getPackageRelationship().getId());
        return xSSFChart;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public XSSFPicture createPicture(XSSFClientAnchor xSSFClientAnchor, int i10) {
        PackageRelationship packageRelationshipAddPictureReference = addPictureReference(i10);
        long jNewShapeId = newShapeId();
        CTPicture cTPictureAddNewPic = createTwoCellAnchor(xSSFClientAnchor).addNewPic();
        cTPictureAddNewPic.set(XSSFPicture.prototype());
        cTPictureAddNewPic.getNvPicPr().getCNvPr().setId(jNewShapeId);
        XSSFPicture xSSFPicture = new XSSFPicture(this, cTPictureAddNewPic);
        xSSFPicture.anchor = xSSFClientAnchor;
        xSSFPicture.setPictureReference(packageRelationshipAddPictureReference);
        return xSSFPicture;
    }

    public XSSFDrawing(PackagePart packagePart, PackageRelationship packageRelationship) throws XmlException, IOException {
        super(packagePart, packageRelationship);
        this.numOfGraphicFrames = 0L;
        XmlOptions xmlOptions = new XmlOptions(POIXMLDocumentPart.DEFAULT_XML_OPTIONS);
        xmlOptions.setLoadReplaceDocumentElement(null);
        this.drawing = CTDrawing.Factory.parse(packagePart.getInputStream(), xmlOptions);
    }

    /* JADX DEBUG: Method merged with bridge method: createChart(Lorg/apache/poi/ss/usermodel/ClientAnchor;)Lorg/apache/poi/ss/usermodel/Chart; */
    @Override // org.apache.poi.ss.usermodel.Drawing
    public XSSFChart createChart(ClientAnchor clientAnchor) {
        return createChart((XSSFClientAnchor) clientAnchor);
    }

    /* JADX DEBUG: Method merged with bridge method: createPicture(Lorg/apache/poi/ss/usermodel/ClientAnchor;I)Lorg/apache/poi/ss/usermodel/Picture; */
    @Override // org.apache.poi.ss.usermodel.Drawing
    public XSSFPicture createPicture(ClientAnchor clientAnchor, int i10) {
        return createPicture((XSSFClientAnchor) clientAnchor, i10);
    }
}
