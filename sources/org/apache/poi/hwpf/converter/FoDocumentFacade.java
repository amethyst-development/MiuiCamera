package org.apache.poi.hwpf.converter;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.Text;

/* JADX INFO: loaded from: classes7.dex */
public class FoDocumentFacade {
    private static final String NS_RDF = "http://www.w3.org/1999/02/22-rdf-syntax-ns#";
    private static final String NS_XSLFO = "http://www.w3.org/1999/XSL/Format";
    protected final Element declarations;
    protected final Document document;
    protected final Element layoutMasterSet;
    protected Element propertiesRoot;
    protected final Element root;

    public FoDocumentFacade(Document document) {
        this.document = document;
        Element elementCreateElementNS = document.createElementNS(NS_XSLFO, "fo:root");
        this.root = elementCreateElementNS;
        document.appendChild(elementCreateElementNS);
        Element elementCreateElementNS2 = document.createElementNS(NS_XSLFO, "fo:layout-master-set");
        this.layoutMasterSet = elementCreateElementNS2;
        elementCreateElementNS.appendChild(elementCreateElementNS2);
        Element elementCreateElementNS3 = document.createElementNS(NS_XSLFO, "fo:declarations");
        this.declarations = elementCreateElementNS3;
        elementCreateElementNS.appendChild(elementCreateElementNS3);
    }

    public Element addFlowToPageSequence(Element element, String str) {
        Element elementCreateElementNS = this.document.createElementNS(NS_XSLFO, "fo:flow");
        elementCreateElementNS.setAttribute("flow-name", str);
        element.appendChild(elementCreateElementNS);
        return elementCreateElementNS;
    }

    public Element addListItem(Element element) {
        Element elementCreateListItem = createListItem();
        element.appendChild(elementCreateListItem);
        return elementCreateListItem;
    }

    public Element addListItemBody(Element element) {
        Element elementCreateListItemBody = createListItemBody();
        element.appendChild(elementCreateListItemBody);
        return elementCreateListItemBody;
    }

    public Element addListItemLabel(Element element, String str) {
        Element elementCreateListItemLabel = createListItemLabel(str);
        element.appendChild(elementCreateListItemLabel);
        return elementCreateListItemLabel;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void addPageSequence(Element element) {
        this.root.appendChild(element);
    }

    public Element addRegionBody(Element element) {
        Element elementCreateElementNS = this.document.createElementNS(NS_XSLFO, "fo:region-body");
        element.appendChild(elementCreateElementNS);
        return elementCreateElementNS;
    }

    public Element addSimplePageMaster(String str) {
        Element elementCreateElementNS = this.document.createElementNS(NS_XSLFO, "fo:simple-page-master");
        elementCreateElementNS.setAttribute("master-name", str);
        this.layoutMasterSet.appendChild(elementCreateElementNS);
        return elementCreateElementNS;
    }

    public Element createBasicLinkExternal(String str) {
        Element elementCreateElementNS = this.document.createElementNS(NS_XSLFO, "fo:basic-link");
        elementCreateElementNS.setAttribute("external-destination", str);
        return elementCreateElementNS;
    }

    public Element createBasicLinkInternal(String str) {
        Element elementCreateElementNS = this.document.createElementNS(NS_XSLFO, "fo:basic-link");
        elementCreateElementNS.setAttribute("internal-destination", str);
        return elementCreateElementNS;
    }

    public Element createBlock() {
        return this.document.createElementNS(NS_XSLFO, "fo:block");
    }

    public Element createExternalGraphic(String str) {
        Element elementCreateElementNS = this.document.createElementNS(NS_XSLFO, "fo:external-graphic");
        elementCreateElementNS.setAttribute("src", "url('" + str + "')");
        return elementCreateElementNS;
    }

    public Element createFootnote() {
        return this.document.createElementNS(NS_XSLFO, "fo:footnote");
    }

    public Element createFootnoteBody() {
        return this.document.createElementNS(NS_XSLFO, "fo:footnote-body");
    }

    public Element createInline() {
        return this.document.createElementNS(NS_XSLFO, "fo:inline");
    }

    public Element createLeader() {
        return this.document.createElementNS(NS_XSLFO, "fo:leader");
    }

    public Element createListBlock() {
        return this.document.createElementNS(NS_XSLFO, "fo:list-block");
    }

    public Element createListItem() {
        return this.document.createElementNS(NS_XSLFO, "fo:list-item");
    }

    public Element createListItemBody() {
        return this.document.createElementNS(NS_XSLFO, "fo:list-item-body");
    }

    public Element createListItemLabel(String str) {
        Element elementCreateElementNS = this.document.createElementNS(NS_XSLFO, "fo:list-item-label");
        Element elementCreateBlock = createBlock();
        elementCreateBlock.appendChild(this.document.createTextNode(str));
        elementCreateElementNS.appendChild(elementCreateBlock);
        return elementCreateElementNS;
    }

    public Element createPageSequence(String str) {
        Element elementCreateElementNS = this.document.createElementNS(NS_XSLFO, "fo:page-sequence");
        elementCreateElementNS.setAttribute("master-reference", str);
        return elementCreateElementNS;
    }

    public Element createTable() {
        return this.document.createElementNS(NS_XSLFO, "fo:table");
    }

    public Element createTableBody() {
        return this.document.createElementNS(NS_XSLFO, "fo:table-body");
    }

    public Element createTableCell() {
        return this.document.createElementNS(NS_XSLFO, "fo:table-cell");
    }

    public Element createTableColumn() {
        return this.document.createElementNS(NS_XSLFO, "fo:table-column");
    }

    public Element createTableHeader() {
        return this.document.createElementNS(NS_XSLFO, "fo:table-header");
    }

    public Element createTableRow() {
        return this.document.createElementNS(NS_XSLFO, "fo:table-row");
    }

    public Text createText(String str) {
        return this.document.createTextNode(str);
    }

    public Document getDocument() {
        return this.document;
    }

    public Element getOrCreatePropertiesRoot() {
        Element element = this.propertiesRoot;
        if (element != null) {
            return element;
        }
        Element elementCreateElementNS = this.document.createElementNS("adobe:ns:meta/", "x:xmpmeta");
        this.declarations.appendChild(elementCreateElementNS);
        Element elementCreateElementNS2 = this.document.createElementNS(NS_RDF, "rdf:RDF");
        elementCreateElementNS.appendChild(elementCreateElementNS2);
        Element elementCreateElementNS3 = this.document.createElementNS(NS_RDF, "rdf:Description");
        this.propertiesRoot = elementCreateElementNS3;
        elementCreateElementNS3.setAttributeNS(NS_RDF, "rdf:about", "");
        elementCreateElementNS2.appendChild(this.propertiesRoot);
        return this.propertiesRoot;
    }

    public void setCreator(String str) {
        setDublinCoreProperty("creator", str);
    }

    public void setCreatorTool(String str) {
        setXmpProperty("CreatorTool", str);
    }

    public void setDescription(String str) {
        Element dublinCoreProperty = setDublinCoreProperty("description", str);
        if (dublinCoreProperty != null) {
            dublinCoreProperty.setAttributeNS("http://www.w3.org/XML/1998/namespace", "xml:lang", "x-default");
        }
    }

    public Element setDublinCoreProperty(String str, String str2) {
        return setProperty("http://purl.org/dc/elements/1.1/", "dc", str, str2);
    }

    public void setKeywords(String str) {
        setPdfProperty("Keywords", str);
    }

    public Element setPdfProperty(String str, String str2) {
        return setProperty("http://ns.adobe.com/pdf/1.3/", "pdf", str, str2);
    }

    public void setProducer(String str) {
        setPdfProperty("Producer", str);
    }

    public Element setProperty(String str, String str2, String str3, String str4) {
        Element orCreatePropertiesRoot = getOrCreatePropertiesRoot();
        NodeList childNodes = orCreatePropertiesRoot.getChildNodes();
        int i10 = 0;
        while (true) {
            if (i10 >= childNodes.getLength()) {
                break;
            }
            Node nodeItem = childNodes.item(i10);
            if (nodeItem.getNodeType() == 1) {
                Element element = (Element) nodeItem;
                if (AbstractWordUtils.isNotEmpty(element.getNamespaceURI()) && AbstractWordUtils.isNotEmpty(element.getLocalName()) && str.equals(element.getNamespaceURI()) && str3.equals(element.getLocalName())) {
                    orCreatePropertiesRoot.removeChild(element);
                    break;
                }
            }
            i10++;
        }
        if (!AbstractWordUtils.isNotEmpty(str4)) {
            return null;
        }
        Element elementCreateElementNS = this.document.createElementNS(str, str2 + ":" + str3);
        elementCreateElementNS.appendChild(this.document.createTextNode(str4));
        orCreatePropertiesRoot.appendChild(elementCreateElementNS);
        return elementCreateElementNS;
    }

    public void setSubject(String str) {
        setDublinCoreProperty("title", str);
    }

    public void setTitle(String str) {
        setDublinCoreProperty("title", str);
    }

    public Element setXmpProperty(String str, String str2) {
        return setProperty("http://ns.adobe.com/xap/1.0/", "xmp", str, str2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public Element addPageSequence(String str) {
        Element elementCreatePageSequence = createPageSequence(str);
        this.root.appendChild(elementCreatePageSequence);
        return elementCreatePageSequence;
    }
}
