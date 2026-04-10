package org.apache.poi.xssf.usermodel;

import Bj.b;
import Bj.c;
import Cj.d;
import Cj.e;
import Cj.f;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.xml.namespace.QName;
import org.apache.poi.POIXMLDocumentPart;
import org.apache.poi.openxml4j.opc.PackagePart;
import org.apache.poi.openxml4j.opc.PackageRelationship;
import org.apache.poi.xssf.util.EvilUnclosedBRFixingInputStream;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlCursor;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public final class XSSFVMLDrawing extends POIXMLDocumentPart {
    private List<XmlObject> _items;
    private List<QName> _qnames;
    private int _shapeId;
    private String _shapeTypeId;
    private static final QName QNAME_SHAPE_LAYOUT = new QName("urn:schemas-microsoft-com:office:office", "shapelayout");
    private static final QName QNAME_SHAPE_TYPE = new QName("urn:schemas-microsoft-com:vml", "shapetype");
    private static final QName QNAME_SHAPE = new QName("urn:schemas-microsoft-com:vml", "shape");
    private static final Pattern ptrn_shapeId = Pattern.compile("_x0000_s(\\d+)");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XSSFVMLDrawing() {
        this._qnames = new ArrayList();
        this._items = new ArrayList();
        this._shapeId = 1024;
        newDrawing();
    }

    private void newDrawing() {
        b bVar = (b) XmlBeans.getContextTypeLoader().newInstance(b.f1296z, null);
        SchemaType schemaType = f.f1832G;
        bVar.h();
        bVar.m();
        throw null;
    }

    @Override // org.apache.poi.POIXMLDocumentPart
    public void commit() throws IOException {
        OutputStream outputStream = getPackagePart().getOutputStream();
        write(outputStream);
        outputStream.close();
    }

    public d findCommentShape(int i10, int i11) {
        for (XmlObject xmlObject : this._items) {
            if (xmlObject instanceof d) {
                d dVar = (d) xmlObject;
                if (dVar.c() > 0) {
                    dVar.g();
                    throw null;
                }
            }
        }
        return null;
    }

    public List<XmlObject> getItems() {
        return this._items;
    }

    public d newCommentShape() {
        d dVar = (d) XmlBeans.getContextTypeLoader().newInstance(d.f1830D, null);
        StringBuilder sb2 = new StringBuilder("_x0000_s");
        int i10 = this._shapeId + 1;
        this._shapeId = i10;
        sb2.append(i10);
        dVar.setId(sb2.toString());
        dVar.setType("#" + this._shapeTypeId);
        dVar.j();
        dVar.b();
        SchemaType schemaType = c.f1297A;
        dVar.e();
        dVar.addNewFill();
        throw null;
    }

    public void read(InputStream inputStream) throws XmlException, IOException {
        XmlObject xmlObject = XmlObject.Factory.parse(new EvilUnclosedBRFixingInputStream(inputStream));
        this._qnames = new ArrayList();
        this._items = new ArrayList();
        for (XmlObject xmlObject2 : xmlObject.selectPath("$this/xml/*")) {
            Node domNode = xmlObject2.getDomNode();
            QName qName = new QName(domNode.getNamespaceURI(), domNode.getLocalName());
            if (qName.equals(QNAME_SHAPE_LAYOUT)) {
                this._items.add((b) XmlBeans.getContextTypeLoader().parse(xmlObject2.xmlText(), b.f1296z, (XmlOptions) null));
            } else if (qName.equals(QNAME_SHAPE_TYPE)) {
                e eVar = (e) XmlBeans.getContextTypeLoader().parse(xmlObject2.xmlText(), e.f1831F, (XmlOptions) null);
                this._items.add(eVar);
                this._shapeTypeId = eVar.getId();
            } else if (qName.equals(QNAME_SHAPE)) {
                d dVar = (d) XmlBeans.getContextTypeLoader().parse(xmlObject2.xmlText(), d.f1830D, (XmlOptions) null);
                String id2 = dVar.getId();
                if (id2 != null) {
                    Matcher matcher = ptrn_shapeId.matcher(id2);
                    if (matcher.find()) {
                        this._shapeId = Math.max(this._shapeId, Integer.parseInt(matcher.group(1)));
                    }
                }
                this._items.add(dVar);
            } else {
                this._items.add(XmlObject.Factory.parse(xmlObject2.xmlText()));
            }
            this._qnames.add(qName);
        }
    }

    public boolean removeCommentShape(int i10, int i11) {
        d dVarFindCommentShape = findCommentShape(i10, i11);
        return dVarFindCommentShape != null && this._items.remove(dVarFindCommentShape);
    }

    public void write(OutputStream outputStream) throws IOException {
        XmlObject xmlObjectNewInstance = XmlObject.Factory.newInstance();
        XmlCursor xmlCursorNewCursor = xmlObjectNewInstance.newCursor();
        xmlCursorNewCursor.toNextToken();
        xmlCursorNewCursor.beginElement("xml");
        for (int i10 = 0; i10 < this._items.size(); i10++) {
            XmlCursor xmlCursorNewCursor2 = this._items.get(i10).newCursor();
            xmlCursorNewCursor.beginElement(this._qnames.get(i10));
            while (xmlCursorNewCursor2.toNextToken() == XmlCursor.TokenType.ATTR) {
                Node domNode = xmlCursorNewCursor2.getDomNode();
                xmlCursorNewCursor.insertAttributeWithValue(domNode.getLocalName(), domNode.getNamespaceURI(), domNode.getNodeValue());
            }
            xmlCursorNewCursor2.toStartDoc();
            xmlCursorNewCursor2.copyXmlContents(xmlCursorNewCursor);
            xmlCursorNewCursor.toNextToken();
            xmlCursorNewCursor2.dispose();
        }
        xmlCursorNewCursor.dispose();
        XmlOptions xmlOptions = new XmlOptions(POIXMLDocumentPart.DEFAULT_XML_OPTIONS);
        xmlOptions.setSavePrettyPrint();
        HashMap map = new HashMap();
        map.put("urn:schemas-microsoft-com:vml", "v");
        map.put("urn:schemas-microsoft-com:office:office", "o");
        map.put("urn:schemas-microsoft-com:office:excel", "x");
        xmlOptions.setSaveSuggestedPrefixes(map);
        xmlObjectNewInstance.save(outputStream, xmlOptions);
    }

    public XSSFVMLDrawing(PackagePart packagePart, PackageRelationship packageRelationship) throws XmlException, IOException {
        super(packagePart, packageRelationship);
        this._qnames = new ArrayList();
        this._items = new ArrayList();
        this._shapeId = 1024;
        read(getPackagePart().getInputStream());
    }
}
