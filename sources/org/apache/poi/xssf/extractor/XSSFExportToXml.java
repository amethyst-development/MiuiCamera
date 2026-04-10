package org.apache.poi.xssf.extractor;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.validation.SchemaFactory;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFMap;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFTable;
import org.apache.poi.xssf.usermodel.helpers.XSSFSingleXmlCell;
import org.apache.poi.xssf.usermodel.helpers.XSSFXmlColumnPr;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STXmlDataType;
import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes7.dex */
public class XSSFExportToXml implements Comparator<String> {
    private XSSFMap map;

    public XSSFExportToXml(XSSFMap xSSFMap) {
        this.map = xSSFMap;
    }

    private Node createAttribute(Document document, Node node, String str) {
        String strSubstring = str.substring(1);
        NamedNodeMap attributes = node.getAttributes();
        Node namedItem = attributes.getNamedItem(strSubstring);
        if (namedItem != null) {
            return namedItem;
        }
        Attr attrCreateAttributeNS = document.createAttributeNS("", strSubstring);
        attributes.setNamedItem(attrCreateAttributeNS);
        return attrCreateAttributeNS;
    }

    private Node createElement(Document document, Node node, String str) {
        Element elementCreateElementNS = isNamespaceDeclared() ? document.createElementNS(getNamespace(), str) : document.createElementNS("", str);
        node.appendChild(elementCreateElementNS);
        return elementCreateElementNS;
    }

    private Node getComplexTypeForElement(String str, Node node, Node node2) {
        String nodeValue;
        Node namedItem;
        String strRemoveNamespace = removeNamespace(str);
        NodeList childNodes = node2.getChildNodes();
        int i10 = 0;
        while (true) {
            if (i10 >= childNodes.getLength()) {
                nodeValue = "";
                break;
            }
            Node nodeItem = childNodes.item(i10);
            if ((nodeItem instanceof Element) && nodeItem.getLocalName().equals("element") && nodeItem.getAttributes().getNamedItem("name").getNodeValue().equals(strRemoveNamespace) && (namedItem = nodeItem.getAttributes().getNamedItem("type")) != null) {
                nodeValue = namedItem.getNodeValue();
                break;
            }
            i10++;
        }
        Node node3 = null;
        if (!"".equals(nodeValue)) {
            NodeList childNodes2 = node.getChildNodes();
            for (int i11 = 0; i11 < childNodes2.getLength(); i11++) {
                Node nodeItem2 = childNodes.item(i11);
                if ((nodeItem2 instanceof Element) && nodeItem2.getLocalName().equals("complexType") && nodeItem2.getAttributes().getNamedItem("name").getNodeValue().equals(nodeValue)) {
                    NodeList childNodes3 = nodeItem2.getChildNodes();
                    int i12 = 0;
                    while (true) {
                        if (i12 >= childNodes3.getLength()) {
                            break;
                        }
                        Node nodeItem3 = childNodes3.item(i12);
                        if ((nodeItem3 instanceof Element) && nodeItem3.getLocalName().equals("sequence")) {
                            node3 = nodeItem3;
                            break;
                        }
                        i12++;
                    }
                    if (node3 != null) {
                        break;
                    }
                }
            }
        }
        return node3;
    }

    private Document getEmptyDocument() throws ParserConfigurationException {
        return DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
    }

    private String getNamespace() {
        return this.map.getCTSchema().getNamespace();
    }

    private Node getNodeByXPath(String str, Node node, Document document, boolean z4) {
        String[] strArrSplit = str.split("/");
        int i10 = 2;
        while (i10 < strArrSplit.length) {
            String strRemoveNamespace = removeNamespace(strArrSplit[i10]);
            if (strRemoveNamespace.startsWith("@")) {
                node = createAttribute(document, node, strRemoveNamespace);
            } else {
                Node nodeSelectNode = (z4 && i10 == strArrSplit.length + (-1)) ? null : selectNode(strRemoveNamespace, node.getChildNodes());
                if (nodeSelectNode == null) {
                    nodeSelectNode = createElement(document, node, strRemoveNamespace);
                }
                node = nodeSelectNode;
            }
            i10++;
        }
        return node;
    }

    private int indexOfElementInComplexType(String str, Node node) {
        NodeList childNodes = node.getChildNodes();
        for (int i10 = 0; i10 < childNodes.getLength(); i10++) {
            Node nodeItem = childNodes.item(i10);
            if ((nodeItem instanceof Element) && nodeItem.getLocalName().equals("element") && nodeItem.getAttributes().getNamedItem("name").getNodeValue().equals(removeNamespace(str))) {
                return i10;
            }
        }
        return -1;
    }

    private boolean isNamespaceDeclared() {
        String namespace = getNamespace();
        return (namespace == null || namespace.equals("")) ? false : true;
    }

    private boolean isValid(Document document) throws SAXException {
        try {
            SchemaFactory.newInstance("http://www.w3.org/2001/XMLSchema").newSchema(new DOMSource(this.map.getSchema())).newValidator().validate(new DOMSource(document));
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    private void mapCellOnNode(XSSFCell xSSFCell, Node node, STXmlDataType.Enum r42) {
        int cellType = xSSFCell.getCellType();
        String stringCellValue = "";
        if (cellType == 0) {
            stringCellValue = "" + xSSFCell.getRawValue();
        } else if (cellType == 1 || cellType == 2) {
            stringCellValue = xSSFCell.getStringCellValue();
        } else if (cellType == 4) {
            stringCellValue = "" + xSSFCell.getBooleanCellValue();
        } else if (cellType == 5) {
            stringCellValue = xSSFCell.getErrorCellString();
        }
        if (node instanceof Element) {
            ((Element) node).setTextContent(stringCellValue);
        } else {
            node.setNodeValue(stringCellValue);
        }
    }

    private String removeNamespace(String str) {
        return str.matches(".*:.*") ? str.split(":")[1] : str;
    }

    private Node selectNode(String str, NodeList nodeList) {
        for (int i10 = 0; i10 < nodeList.getLength(); i10++) {
            Node nodeItem = nodeList.item(i10);
            if (nodeItem.getNodeName().equals(str)) {
                return nodeItem;
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void exportToXML(OutputStream outputStream, boolean z4) throws TransformerException, ParserConfigurationException, SAXException {
        exportToXML(outputStream, "UTF-8", z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: compare(Ljava/lang/Object;Ljava/lang/Object;)I */
    @Override // java.util.Comparator
    public int compare(String str, String str2) {
        Node schema = this.map.getSchema();
        String[] strArrSplit = str.split("/");
        String[] strArrSplit2 = str2.split("/");
        int length = strArrSplit.length < strArrSplit2.length ? strArrSplit.length : strArrSplit2.length;
        int i10 = 0;
        Node complexTypeForElement = schema;
        for (int i11 = 1; i11 < length; i11++) {
            String str3 = strArrSplit[i11];
            String str4 = strArrSplit2[i11];
            if (str3.equals(str4)) {
                complexTypeForElement = getComplexTypeForElement(str3, schema, complexTypeForElement);
            } else {
                int iIndexOfElementInComplexType = indexOfElementInComplexType(str3, complexTypeForElement);
                int iIndexOfElementInComplexType2 = indexOfElementInComplexType(str4, complexTypeForElement);
                if (iIndexOfElementInComplexType != -1 && iIndexOfElementInComplexType2 != -1) {
                    if (iIndexOfElementInComplexType < iIndexOfElementInComplexType2) {
                        i10 = -1;
                    }
                    if (iIndexOfElementInComplexType > iIndexOfElementInComplexType2) {
                        i10 = 1;
                    }
                }
            }
        }
        return i10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void exportToXML(OutputStream outputStream, String str, boolean z4) throws TransformerException, ParserConfigurationException, SAXException {
        Iterator it;
        List<XSSFXmlColumnPr> list;
        boolean z7;
        XSSFCell referencedCell;
        List<XSSFSingleXmlCell> relatedSingleXMLCell = this.map.getRelatedSingleXMLCell();
        List<XSSFTable> relatedTables = this.map.getRelatedTables();
        String rootElement = this.map.getCtMap().getRootElement();
        Document emptyDocument = getEmptyDocument();
        emptyDocument.appendChild(isNamespaceDeclared() ? emptyDocument.createElementNS(getNamespace(), rootElement) : emptyDocument.createElementNS("", rootElement));
        Vector vector = new Vector();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        for (XSSFSingleXmlCell xSSFSingleXmlCell : relatedSingleXMLCell) {
            vector.add(xSSFSingleXmlCell.getXpath());
            map.put(xSSFSingleXmlCell.getXpath(), xSSFSingleXmlCell);
        }
        for (XSSFTable xSSFTable : relatedTables) {
            String commonXpath = xSSFTable.getCommonXpath();
            vector.add(commonXpath);
            map2.put(commonXpath, xSSFTable);
        }
        Collections.sort(vector, this);
        Iterator it2 = vector.iterator();
        while (true) {
            boolean z10 = true;
            if (!it2.hasNext()) {
                break;
            }
            String str2 = (String) it2.next();
            XSSFSingleXmlCell xSSFSingleXmlCell2 = (XSSFSingleXmlCell) map.get(str2);
            XSSFTable xSSFTable2 = (XSSFTable) map2.get(str2);
            if (!str2.matches(".*\\[.*")) {
                boolean z11 = false;
                if (xSSFSingleXmlCell2 != null && (referencedCell = xSSFSingleXmlCell2.getReferencedCell()) != null) {
                    mapCellOnNode(referencedCell, getNodeByXPath(str2, emptyDocument.getFirstChild(), emptyDocument, false), xSSFSingleXmlCell2.getXmlDataType());
                }
                if (xSSFTable2 != null) {
                    List<XSSFXmlColumnPr> xmlColumnPrs = xSSFTable2.getXmlColumnPrs();
                    XSSFSheet xSSFSheet = xSSFTable2.getXSSFSheet();
                    int row = xSSFTable2.getStartCellReference().getRow() + 1;
                    int row2 = xSSFTable2.getEndCellReference().getRow();
                    while (row <= row2) {
                        XSSFRow row3 = xSSFSheet.getRow(row);
                        Node nodeByXPath = getNodeByXPath(xSSFTable2.getCommonXpath(), emptyDocument.getFirstChild(), emptyDocument, z10);
                        short col = xSSFTable2.getStartCellReference().getCol();
                        int i10 = col;
                        while (i10 <= xSSFTable2.getEndCellReference().getCol()) {
                            XSSFCell cell = row3.getCell(i10);
                            if (cell != null) {
                                XSSFXmlColumnPr xSSFXmlColumnPr = xmlColumnPrs.get(i10 - col);
                                it = it2;
                                list = xmlColumnPrs;
                                z7 = false;
                                mapCellOnNode(cell, getNodeByXPath(xSSFXmlColumnPr.getLocalXPath(), nodeByXPath, emptyDocument, false), xSSFXmlColumnPr.getXmlDataType());
                            } else {
                                it = it2;
                                list = xmlColumnPrs;
                                z7 = z11;
                            }
                            i10++;
                            z11 = z7;
                            it2 = it;
                            xmlColumnPrs = list;
                        }
                        row++;
                        xmlColumnPrs = xmlColumnPrs;
                        z10 = true;
                    }
                }
            }
            it2 = it2;
        }
        if (z4 ? isValid(emptyDocument) : true) {
            Transformer transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
            transformerNewTransformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "yes");
            transformerNewTransformer.setOutputProperty(OutputKeys.INDENT, "yes");
            transformerNewTransformer.setOutputProperty(OutputKeys.ENCODING, str);
            transformerNewTransformer.transform(new DOMSource(emptyDocument), new StreamResult(outputStream));
        }
    }
}
