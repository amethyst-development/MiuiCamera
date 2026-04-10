package org.apache.poi.xslf.usermodel;

import K2.j;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import javax.xml.namespace.QName;
import org.apache.poi.POIXMLDocumentPart;
import org.apache.poi.POIXMLException;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.openxml4j.opc.PackagePart;
import org.apache.poi.openxml4j.opc.PackageRelationship;
import org.apache.poi.openxml4j.opc.TargetMode;
import org.apache.poi.util.Internal;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.openxmlformats.schemas.presentationml.x2006.main.CTCommonSlideData;
import org.openxmlformats.schemas.presentationml.x2006.main.CTConnector;
import org.openxmlformats.schemas.presentationml.x2006.main.CTGraphicalObjectFrame;
import org.openxmlformats.schemas.presentationml.x2006.main.CTGroupShape;
import org.openxmlformats.schemas.presentationml.x2006.main.CTPicture;
import org.openxmlformats.schemas.presentationml.x2006.main.CTPlaceholder;
import org.openxmlformats.schemas.presentationml.x2006.main.CTShape;

/* JADX INFO: loaded from: classes7.dex */
public abstract class XSLFSheet extends POIXMLDocumentPart implements XSLFShapeContainer {
    private XSLFCommonSlideData _commonSlideData;
    private XSLFDrawing _drawing;
    private Map<Integer, XSLFSimpleShape> _placeholderByIdMap;
    private Map<Integer, XSLFSimpleShape> _placeholderByTypeMap;
    private List<XSLFTextShape> _placeholders;
    private List<XSLFShape> _shapes;
    private CTGroupShape _spTree;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XSLFSheet() {
    }

    private XSLFDrawing getDrawing() {
        if (this._drawing == null) {
            this._drawing = new XSLFDrawing(this, getSpTree());
        }
        return this._drawing;
    }

    private List<XSLFShape> getShapeList() {
        if (this._shapes == null) {
            this._shapes = buildShapes(getSpTree());
        }
        return this._shapes;
    }

    public XSLFSheet appendContent(XSLFSheet xSLFSheet) {
        CTGroupShape spTree = getSpTree();
        int size = getShapeList().size();
        for (XmlObject xmlObject : xSLFSheet.getSpTree().selectPath(CloudFilterItem.FILTER_TYPE_ALL)) {
            if (xmlObject instanceof CTShape) {
                spTree.addNewSp().set(xmlObject);
            } else if (xmlObject instanceof CTGroupShape) {
                spTree.addNewGrpSp().set(xmlObject);
            } else if (xmlObject instanceof CTConnector) {
                spTree.addNewCxnSp().set(xmlObject);
            } else if (xmlObject instanceof CTPicture) {
                spTree.addNewPic().set(xmlObject);
            } else if (xmlObject instanceof CTGraphicalObjectFrame) {
                spTree.addNewGraphicFrame().set(xmlObject);
            }
        }
        this._shapes = null;
        this._drawing = null;
        this._spTree = null;
        List<XSLFShape> shapeList = getShapeList();
        List<XSLFShape> shapeList2 = xSLFSheet.getShapeList();
        for (int i10 = 0; i10 < shapeList2.size(); i10++) {
            shapeList.get(size + i10).copy(shapeList2.get(i10));
        }
        return this;
    }

    public List<XSLFShape> buildShapes(CTGroupShape cTGroupShape) {
        ArrayList arrayList = new ArrayList();
        for (XmlObject xmlObject : cTGroupShape.selectPath(CloudFilterItem.FILTER_TYPE_ALL)) {
            if (xmlObject instanceof CTShape) {
                arrayList.add(XSLFAutoShape.create((CTShape) xmlObject, this));
            } else if (xmlObject instanceof CTGroupShape) {
                arrayList.add(new XSLFGroupShape((CTGroupShape) xmlObject, this));
            } else if (xmlObject instanceof CTConnector) {
                arrayList.add(new XSLFConnectorShape((CTConnector) xmlObject, this));
            } else if (xmlObject instanceof CTPicture) {
                arrayList.add(new XSLFPictureShape((CTPicture) xmlObject, this));
            } else if (xmlObject instanceof CTGraphicalObjectFrame) {
                arrayList.add(XSLFGraphicFrame.create((CTGraphicalObjectFrame) xmlObject, this));
            }
        }
        return arrayList;
    }

    public boolean canDraw(XSLFShape xSLFShape) {
        return true;
    }

    @Override // org.apache.poi.xslf.usermodel.XSLFShapeContainer
    public void clear() {
        for (XSLFShape xSLFShape : getShapes()) {
            removeShape(xSLFShape);
        }
    }

    @Override // org.apache.poi.POIXMLDocumentPart
    public final void commit() throws IOException {
        XmlOptions xmlOptions = new XmlOptions(POIXMLDocumentPart.DEFAULT_XML_OPTIONS);
        HashMap map = new HashMap();
        map.put(STRelationshipId.type.getName().getNamespaceURI(), "r");
        map.put("http://schemas.openxmlformats.org/drawingml/2006/main", "a");
        map.put("http://schemas.openxmlformats.org/presentationml/2006/main", TtmlNode.TAG_P);
        xmlOptions.setSaveSuggestedPrefixes(map);
        String rootElementName = getRootElementName();
        if (rootElementName != null) {
            xmlOptions.setSaveSyntheticDocumentElement(new QName("http://schemas.openxmlformats.org/presentationml/2006/main", rootElementName));
        }
        OutputStream outputStream = getPackagePart().getOutputStream();
        getXmlObject().save(outputStream, xmlOptions);
        outputStream.close();
    }

    @Override // org.apache.poi.xslf.usermodel.XSLFShapeContainer
    public XSLFAutoShape createAutoShape() {
        List<XSLFShape> shapeList = getShapeList();
        XSLFAutoShape xSLFAutoShapeCreateAutoShape = getDrawing().createAutoShape();
        shapeList.add(xSLFAutoShapeCreateAutoShape);
        return xSLFAutoShapeCreateAutoShape;
    }

    @Override // org.apache.poi.xslf.usermodel.XSLFShapeContainer
    public XSLFConnectorShape createConnector() {
        List<XSLFShape> shapeList = getShapeList();
        XSLFConnectorShape xSLFConnectorShapeCreateConnector = getDrawing().createConnector();
        shapeList.add(xSLFConnectorShapeCreateConnector);
        return xSLFConnectorShapeCreateConnector;
    }

    @Override // org.apache.poi.xslf.usermodel.XSLFShapeContainer
    public XSLFFreeformShape createFreeform() {
        List<XSLFShape> shapeList = getShapeList();
        XSLFFreeformShape xSLFFreeformShapeCreateFreeform = getDrawing().createFreeform();
        shapeList.add(xSLFFreeformShapeCreateFreeform);
        return xSLFFreeformShapeCreateFreeform;
    }

    @Override // org.apache.poi.xslf.usermodel.XSLFShapeContainer
    public XSLFGroupShape createGroup() {
        List<XSLFShape> shapeList = getShapeList();
        XSLFGroupShape xSLFGroupShapeCreateGroup = getDrawing().createGroup();
        shapeList.add(xSLFGroupShapeCreateGroup);
        return xSLFGroupShapeCreateGroup;
    }

    @Override // org.apache.poi.xslf.usermodel.XSLFShapeContainer
    public XSLFPictureShape createPicture(int i10) {
        List<PackagePart> partsByName = getPackagePart().getPackage().getPartsByName(Pattern.compile("/ppt/media/image" + (i10 + 1) + ".*?"));
        if (partsByName.size() == 0) {
            throw new IllegalArgumentException(j.g(i10, "Picture with index=", " was not found"));
        }
        PackagePart packagePart = partsByName.get(0);
        PackageRelationship packageRelationshipAddRelationship = getPackagePart().addRelationship(packagePart.getPartName(), TargetMode.INTERNAL, XSLFRelation.IMAGES.getRelation());
        addRelation(packageRelationshipAddRelationship.getId(), new XSLFPictureData(packagePart, packageRelationshipAddRelationship));
        XSLFPictureShape xSLFPictureShapeCreatePicture = getDrawing().createPicture(packageRelationshipAddRelationship.getId());
        xSLFPictureShapeCreatePicture.resize();
        getShapeList().add(xSLFPictureShapeCreatePicture);
        return xSLFPictureShapeCreatePicture;
    }

    public XSLFTable createTable() {
        List<XSLFShape> shapeList = getShapeList();
        XSLFTable xSLFTableCreateTable = getDrawing().createTable();
        shapeList.add(xSLFTableCreateTable);
        return xSLFTableCreateTable;
    }

    @Override // org.apache.poi.xslf.usermodel.XSLFShapeContainer
    public XSLFTextBox createTextBox() {
        List<XSLFShape> shapeList = getShapeList();
        XSLFTextBox xSLFTextBoxCreateTextBox = getDrawing().createTextBox();
        shapeList.add(xSLFTextBoxCreateTextBox);
        return xSLFTextBoxCreateTextBox;
    }

    public void draw(Graphics2D graphics2D) {
        XSLFSheet masterSheet = getMasterSheet();
        if (getFollowMasterGraphics() && masterSheet != null) {
            masterSheet.draw(graphics2D);
        }
        graphics2D.setRenderingHint(XSLFRenderingHint.GROUP_TRANSFORM, new AffineTransform());
        for (XSLFShape xSLFShape : getShapeList()) {
            if (canDraw(xSLFShape)) {
                AffineTransform transform = graphics2D.getTransform();
                XSLFRenderingHint xSLFRenderingHint = XSLFRenderingHint.GSAVE;
                Boolean bool = Boolean.TRUE;
                graphics2D.setRenderingHint(xSLFRenderingHint, bool);
                xSLFShape.applyTransform(graphics2D);
                xSLFShape.draw(graphics2D);
                graphics2D.setTransform(transform);
                graphics2D.setRenderingHint(XSLFRenderingHint.GRESTORE, bool);
            }
        }
    }

    public XSLFBackground getBackground() {
        return null;
    }

    @Internal
    public XSLFCommonSlideData getCommonSlideData() {
        return this._commonSlideData;
    }

    public boolean getFollowMasterGraphics() {
        return false;
    }

    public abstract XSLFSheet getMasterSheet();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XSLFSimpleShape getPlaceholder(CTPlaceholder cTPlaceholder) {
        XSLFSimpleShape placeholderById = cTPlaceholder.isSetIdx() ? getPlaceholderById((int) cTPlaceholder.getIdx()) : null;
        return (placeholderById == null && cTPlaceholder.isSetType()) ? getPlaceholderByType(cTPlaceholder.getType().intValue()) : placeholderById;
    }

    public XSLFSimpleShape getPlaceholderById(int i10) {
        initPlaceholders();
        return this._placeholderByIdMap.get(Integer.valueOf(i10));
    }

    public XSLFSimpleShape getPlaceholderByType(int i10) {
        initPlaceholders();
        return this._placeholderByTypeMap.get(Integer.valueOf(i10));
    }

    public XSLFTextShape[] getPlaceholders() {
        initPlaceholders();
        List<XSLFTextShape> list = this._placeholders;
        return (XSLFTextShape[]) list.toArray(new XSLFTextShape[list.size()]);
    }

    public abstract String getRootElementName();

    @Override // org.apache.poi.xslf.usermodel.XSLFShapeContainer
    public XSLFShape[] getShapes() {
        return (XSLFShape[]) getShapeList().toArray(new XSLFShape[this._shapes.size()]);
    }

    public XMLSlideShow getSlideShow() {
        for (POIXMLDocumentPart parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof XMLSlideShow) {
                return (XMLSlideShow) parent;
            }
        }
        throw new IllegalStateException("SlideShow was not found");
    }

    public CTGroupShape getSpTree() {
        if (this._spTree == null) {
            XmlObject[] xmlObjectArrSelectPath = getXmlObject().selectPath("declare namespace p='http://schemas.openxmlformats.org/presentationml/2006/main' .//*/p:spTree");
            if (xmlObjectArrSelectPath.length == 0) {
                throw new IllegalStateException("CTGroupShape was not found");
            }
            this._spTree = (CTGroupShape) xmlObjectArrSelectPath[0];
        }
        return this._spTree;
    }

    public XSLFTextShape getTextShapeByType(Placeholder placeholder) {
        for (XSLFShape xSLFShape : getShapes()) {
            if (xSLFShape instanceof XSLFTextShape) {
                XSLFTextShape xSLFTextShape = (XSLFTextShape) xSLFShape;
                if (xSLFTextShape.getTextType() == placeholder) {
                    return xSLFTextShape;
                }
            }
        }
        return null;
    }

    public XSLFTheme getTheme() {
        return null;
    }

    public abstract XmlObject getXmlObject();

    public String importBlip(String str, PackagePart packagePart) {
        PackageRelationship relationship = packagePart.getRelationship(str);
        try {
            XSLFPictureData xSLFPictureData = new XSLFPictureData(packagePart.getRelatedPart(relationship), null);
            XMLSlideShow slideShow = getSlideShow();
            PackagePart packagePart2 = slideShow.getAllPictures().get(slideShow.addPicture(xSLFPictureData.getData(), xSLFPictureData.getPictureType())).getPackagePart();
            PackageRelationship packageRelationshipAddRelationship = getPackagePart().addRelationship(packagePart2.getPartName(), TargetMode.INTERNAL, relationship.getRelationshipType());
            addRelation(packageRelationshipAddRelationship.getId(), new XSLFPictureData(packagePart2, packageRelationshipAddRelationship));
            return packageRelationshipAddRelationship.getId();
        } catch (InvalidFormatException e) {
            throw new POIXMLException(e);
        }
    }

    public XSLFSheet importContent(XSLFSheet xSLFSheet) {
        this._shapes = null;
        this._drawing = null;
        this._spTree = null;
        getSpTree().set(xSLFSheet.getSpTree());
        List<XSLFShape> shapeList = getShapeList();
        List<XSLFShape> shapeList2 = xSLFSheet.getShapeList();
        for (int i10 = 0; i10 < shapeList.size(); i10++) {
            shapeList.get(i10).copy(shapeList2.get(i10));
        }
        return this;
    }

    public void initPlaceholders() {
        XSLFTextShape xSLFTextShape;
        CTPlaceholder cTPlaceholder;
        if (this._placeholders == null) {
            this._placeholders = new ArrayList();
            this._placeholderByIdMap = new HashMap();
            this._placeholderByTypeMap = new HashMap();
            for (XSLFShape xSLFShape : getShapes()) {
                if ((xSLFShape instanceof XSLFTextShape) && (cTPlaceholder = (xSLFTextShape = (XSLFTextShape) xSLFShape).getCTPlaceholder()) != null) {
                    this._placeholders.add(xSLFTextShape);
                    if (cTPlaceholder.isSetIdx()) {
                        this._placeholderByIdMap.put(Integer.valueOf((int) cTPlaceholder.getIdx()), xSLFTextShape);
                    }
                    if (cTPlaceholder.isSetType()) {
                        this._placeholderByTypeMap.put(Integer.valueOf(cTPlaceholder.getType().intValue()), xSLFTextShape);
                    }
                }
            }
        }
    }

    @Override // java.lang.Iterable
    public Iterator<XSLFShape> iterator() {
        return getShapeList().iterator();
    }

    @Override // org.apache.poi.xslf.usermodel.XSLFShapeContainer
    public boolean removeShape(XSLFShape xSLFShape) {
        XmlObject xmlObject = xSLFShape.getXmlObject();
        CTGroupShape spTree = getSpTree();
        if (xmlObject instanceof CTShape) {
            spTree.getSpList().remove(xmlObject);
        } else if (xmlObject instanceof CTGroupShape) {
            spTree.getGrpSpList().remove(xmlObject);
        } else {
            if (!(xmlObject instanceof CTConnector)) {
                throw new IllegalArgumentException("Unsupported shape: " + xSLFShape);
            }
            spTree.getCxnSpList().remove(xmlObject);
        }
        return getShapeList().remove(xSLFShape);
    }

    public void setCommonSlideData(CTCommonSlideData cTCommonSlideData) {
        if (cTCommonSlideData == null) {
            this._commonSlideData = null;
        } else {
            this._commonSlideData = new XSLFCommonSlideData(cTCommonSlideData);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public XSLFSheet(PackagePart packagePart, PackageRelationship packageRelationship) {
        super(packagePart, packageRelationship);
    }

    public XSLFTextShape getPlaceholder(int i10) {
        initPlaceholders();
        return this._placeholders.get(i10);
    }
}
