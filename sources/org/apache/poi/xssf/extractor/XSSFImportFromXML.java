package org.apache.poi.xssf.extractor;

import A.N;
import A.N2;
import A3.H2;
import java.io.IOException;
import java.io.StringReader;
import java.util.Iterator;
import java.util.List;
import javax.xml.namespace.NamespaceContext;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFMap;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFTable;
import org.apache.poi.xssf.usermodel.helpers.XSSFSingleXmlCell;
import org.apache.poi.xssf.usermodel.helpers.XSSFXmlColumnPr;
import org.apache.xmlbeans.impl.common.Sax2Dom;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes7.dex */
public class XSSFImportFromXML {
    private static POILogger logger = POILogFactory.getLogger(XSSFImportFromXML.class);
    private final XSSFMap _map;

    public static final class DefaultNamespaceContext implements NamespaceContext {
        private final Element _docElem;

        public DefaultNamespaceContext(Document document) {
            this._docElem = document.getDocumentElement();
        }

        private String getNamespaceForPrefix(String str) {
            if (str.equals("xml")) {
                return "http://www.w3.org/XML/1998/namespace";
            }
            Node parentNode = this._docElem;
            while (parentNode != null) {
                short nodeType = parentNode.getNodeType();
                if (nodeType == 1) {
                    if (parentNode.getNodeName().startsWith(str.concat(":"))) {
                        return parentNode.getNamespaceURI();
                    }
                    NamedNodeMap attributes = parentNode.getAttributes();
                    for (int i10 = 0; i10 < attributes.getLength(); i10++) {
                        Node nodeItem = attributes.item(i10);
                        String nodeName = nodeItem.getNodeName();
                        boolean zStartsWith = nodeName.startsWith(Sax2Dom.XMLNS_STRING);
                        if (zStartsWith || nodeName.equals("xmlns")) {
                            if ((zStartsWith ? nodeName.substring(nodeName.indexOf(58) + 1) : "").equals(str)) {
                                return nodeItem.getNodeValue();
                            }
                        }
                    }
                    parentNode = parentNode.getParentNode();
                } else if (nodeType != 5) {
                    return null;
                }
            }
            return null;
        }

        @Override // javax.xml.namespace.NamespaceContext
        public String getNamespaceURI(String str) {
            return getNamespaceForPrefix(str);
        }

        @Override // javax.xml.namespace.NamespaceContext
        public String getPrefix(String str) {
            return null;
        }

        @Override // javax.xml.namespace.NamespaceContext
        public Iterator getPrefixes(String str) {
            return null;
        }
    }

    public XSSFImportFromXML(XSSFMap xSSFMap) {
        this._map = xSSFMap;
    }

    public void importFromXML(String str) throws XPathExpressionException, ParserConfigurationException, SAXException, IOException {
        String str2;
        String str3;
        DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
        short s9 = 1;
        documentBuilderFactoryNewInstance.setNamespaceAware(true);
        Document document = documentBuilderFactoryNewInstance.newDocumentBuilder().parse(new InputSource(new StringReader(str.trim())));
        List<XSSFSingleXmlCell> relatedSingleXMLCell = this._map.getRelatedSingleXMLCell();
        List<XSSFTable> relatedTables = this._map.getRelatedTables();
        XPath xPathNewXPath = XPathFactory.newInstance().newXPath();
        xPathNewXPath.setNamespaceContext(new DefaultNamespaceContext(document));
        Iterator<XSSFSingleXmlCell> it = relatedSingleXMLCell.iterator();
        while (true) {
            str2 = " in sheet ";
            str3 = "-";
            if (!it.hasNext()) {
                break;
            }
            XSSFSingleXmlCell next = it.next();
            String xpath = next.getXpath();
            String textContent = ((Node) xPathNewXPath.evaluate(xpath, document, XPathConstants.NODE)).getTextContent();
            logger.log(1, N2.h("Extracting with xpath ", xpath, " : value is '", textContent, "'"));
            XSSFCell referencedCell = next.getReferencedCell();
            POILogger pOILogger = logger;
            StringBuilder sbI = N.i("Setting '", textContent, "' to cell ");
            sbI.append(referencedCell.getColumnIndex());
            sbI.append("-");
            sbI.append(referencedCell.getRowIndex());
            sbI.append(" in sheet ");
            sbI.append(referencedCell.getSheet().getSheetName());
            pOILogger.log(1, sbI.toString());
            referencedCell.setCellValue(textContent);
        }
        Iterator<XSSFTable> it2 = relatedTables.iterator();
        while (it2.hasNext()) {
            XSSFTable next2 = it2.next();
            String commonXpath = next2.getCommonXpath();
            NodeList nodeList = (NodeList) xPathNewXPath.evaluate(commonXpath, document, XPathConstants.NODESET);
            int row = next2.getStartCellReference().getRow() + s9;
            int col = next2.getStartCellReference().getCol() - s9;
            Iterator<XSSFTable> it3 = it2;
            int i10 = 0;
            while (i10 < nodeList.getLength()) {
                Iterator<XSSFXmlColumnPr> it4 = next2.getXmlColumnPrs().iterator();
                while (it4.hasNext()) {
                    XSSFXmlColumnPr next3 = it4.next();
                    Iterator<XSSFXmlColumnPr> it5 = it4;
                    Document document2 = document;
                    int i11 = row + i10;
                    int id2 = ((int) next3.getId()) + col;
                    int i12 = row;
                    String localXPath = next3.getLocalXPath();
                    String str4 = str2;
                    int i13 = col;
                    String str5 = str3;
                    String strSubstring = localXPath.substring(localXPath.substring(1).indexOf(47) + 1);
                    StringBuilder sbI2 = H2.i(commonXpath, "[");
                    sbI2.append(i10 + 1);
                    sbI2.append("]");
                    sbI2.append(strSubstring);
                    String string = sbI2.toString();
                    String str6 = (String) xPathNewXPath.evaluate(string, nodeList.item(i10), XPathConstants.STRING);
                    logger.log(1, N2.h("Extracting with xpath ", string, " : value is '", str6, "'"));
                    XSSFRow row2 = next2.getXSSFSheet().getRow(i11);
                    if (row2 == null) {
                        row2 = next2.getXSSFSheet().createRow(i11);
                    }
                    XSSFCell cell = row2.getCell(id2);
                    if (cell == null) {
                        cell = row2.createCell(id2);
                    }
                    POILogger pOILogger2 = logger;
                    StringBuilder sbI3 = N.i("Setting '", str6, "' to cell ");
                    sbI3.append(cell.getColumnIndex());
                    sbI3.append(str5);
                    sbI3.append(cell.getRowIndex());
                    sbI3.append(str4);
                    sbI3.append(next2.getXSSFSheet().getSheetName());
                    pOILogger2.log(1, sbI3.toString());
                    cell.setCellValue(str6.trim());
                    document = document2;
                    str3 = str5;
                    str2 = str4;
                    col = i13;
                    it4 = it5;
                    row = i12;
                    next2 = next2;
                }
                i10++;
                str2 = str2;
                col = col;
                row = row;
            }
            it2 = it3;
            s9 = 1;
        }
    }
}
