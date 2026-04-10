package org.dom4j.swing;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.io.PrintStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import miuix.smartaction.SmartAction;
import org.apache.xmlbeans.impl.jam.xml.JamXmlElements;
import org.dom4j.Document;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import org.dom4j.XPath;
import org.jaxen.VariableContext;

/* JADX INFO: loaded from: classes7.dex */
public class XMLTableDefinition implements Serializable, VariableContext {
    private XMLTableColumnDefinition[] columnArray;
    private Map columnNameIndex;
    private List columns = new ArrayList();
    private Object rowValue;
    private XPath rowXPath;
    private VariableContext variableContext;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static XMLTableDefinition load(Document document) {
        return load(document.getRootElement());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void addColumn(String str, String str2) {
        addColumn(str, str2, 0);
    }

    public void addColumnWithXPathName(String str, String str2, int i10) {
        addColumn(new XMLTableColumnDefinition(createColumnXPath(str), createColumnXPath(str2), i10));
    }

    public void addNumberColumn(String str, String str2) {
        addColumn(str, str2, 2);
    }

    public void addStringColumn(String str, String str2) {
        addColumn(str, str2, 1);
    }

    public void clear() {
        clearCaches();
        this.columns.clear();
    }

    public void clearCaches() {
        this.columnArray = null;
        this.columnNameIndex = null;
    }

    public XPath createColumnXPath(String str) {
        XPath xPathCreateXPath = createXPath(str);
        xPathCreateXPath.setVariableContext(this);
        return xPathCreateXPath;
    }

    public XPath createXPath(String str) {
        return DocumentHelper.createXPath(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XMLTableColumnDefinition getColumn(int i10) {
        if (this.columnArray == null) {
            XMLTableColumnDefinition[] xMLTableColumnDefinitionArr = new XMLTableColumnDefinition[this.columns.size()];
            this.columnArray = xMLTableColumnDefinitionArr;
            this.columns.toArray(xMLTableColumnDefinitionArr);
        }
        return this.columnArray[i10];
    }

    public Class getColumnClass(int i10) {
        return getColumn(i10).getColumnClass();
    }

    public int getColumnCount() {
        return this.columns.size();
    }

    public String getColumnName(int i10) {
        return getColumn(i10).getName();
    }

    public XPath getColumnNameXPath(int i10) {
        return getColumn(i10).getColumnNameXPath();
    }

    public XPath getColumnXPath(int i10) {
        return getColumn(i10).getXPath();
    }

    public XPath getRowXPath() {
        return this.rowXPath;
    }

    public synchronized Object getValueAt(Object obj, int i10) {
        Object value;
        XMLTableColumnDefinition column = getColumn(i10);
        synchronized (this) {
            this.rowValue = obj;
            value = column.getValue(obj);
            this.rowValue = null;
        }
        return value;
        return value;
    }

    public Object getVariableValue(String str, String str2, String str3) {
        XMLTableColumnDefinition column = getColumn(str3);
        if (column != null) {
            return column.getValue(this.rowValue);
        }
        return null;
    }

    public void handleException(Exception exc) {
        PrintStream printStream = System.out;
        StringBuffer stringBuffer = new StringBuffer("Caught: ");
        stringBuffer.append(exc);
        printStream.println(stringBuffer.toString());
    }

    public void removeColumn(XMLTableColumnDefinition xMLTableColumnDefinition) {
        clearCaches();
        this.columns.remove(xMLTableColumnDefinition);
    }

    public void setRowExpression(String str) {
        setRowXPath(createXPath(str));
    }

    public void setRowXPath(XPath xPath) {
        this.rowXPath = xPath;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static XMLTableDefinition load(Element element) {
        XMLTableDefinition xMLTableDefinition = new XMLTableDefinition();
        xMLTableDefinition.setRowExpression(element.attributeValue(SmartAction.Feature.SELECT));
        Iterator itElementIterator = element.elementIterator(JamXmlElements.COLUMN);
        while (itElementIterator.hasNext()) {
            Element element2 = (Element) itElementIterator.next();
            String strAttributeValue = element2.attributeValue(SmartAction.Feature.SELECT);
            String text = element2.getText();
            String strAttributeValue2 = element2.attributeValue("type", TypedValues.Custom.S_STRING);
            String strAttributeValue3 = element2.attributeValue("columnNameXPath");
            int type = XMLTableColumnDefinition.parseType(strAttributeValue2);
            if (strAttributeValue3 != null) {
                xMLTableDefinition.addColumnWithXPathName(strAttributeValue3, strAttributeValue, type);
            } else {
                xMLTableDefinition.addColumn(text, strAttributeValue, type);
            }
        }
        return xMLTableDefinition;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void addColumn(String str, String str2, int i10) {
        addColumn(new XMLTableColumnDefinition(str, createColumnXPath(str2), i10));
    }

    public void addColumn(XMLTableColumnDefinition xMLTableColumnDefinition) {
        clearCaches();
        this.columns.add(xMLTableColumnDefinition);
    }

    public XMLTableColumnDefinition getColumn(String str) {
        if (this.columnNameIndex == null) {
            this.columnNameIndex = new HashMap();
            for (XMLTableColumnDefinition xMLTableColumnDefinition : this.columns) {
                this.columnNameIndex.put(xMLTableColumnDefinition.getName(), xMLTableColumnDefinition);
            }
        }
        return (XMLTableColumnDefinition) this.columnNameIndex.get(str);
    }
}
