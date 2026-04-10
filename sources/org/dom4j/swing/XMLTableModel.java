package org.dom4j.swing;

import java.io.PrintStream;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import org.dom4j.Document;
import org.dom4j.Element;
import org.dom4j.XPath;

/* JADX INFO: loaded from: classes7.dex */
public class XMLTableModel extends AbstractTableModel {
    private XMLTableDefinition definition;
    private List rows;
    private Object source;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XMLTableModel(Element element, Object obj) {
        this(XMLTableDefinition.load(element), obj);
    }

    public Class getColumnClass(int i10) {
        return this.definition.getColumnClass(i10);
    }

    public int getColumnCount() {
        return this.definition.getColumnCount();
    }

    public String getColumnName(int i10) {
        XPath columnNameXPath = this.definition.getColumnNameXPath(i10);
        if (columnNameXPath == null) {
            return this.definition.getColumnName(i10);
        }
        PrintStream printStream = System.out;
        StringBuffer stringBuffer = new StringBuffer("Evaluating column xpath: ");
        stringBuffer.append(columnNameXPath);
        stringBuffer.append(" value: ");
        stringBuffer.append(columnNameXPath.valueOf(this.source));
        printStream.println(stringBuffer.toString());
        return columnNameXPath.valueOf(this.source);
    }

    public XMLTableDefinition getDefinition() {
        return this.definition;
    }

    public int getRowCount() {
        return getRows().size();
    }

    public Object getRowValue(int i10) {
        return getRows().get(i10);
    }

    public List getRows() {
        if (this.rows == null) {
            this.rows = this.definition.getRowXPath().selectNodes(this.source);
        }
        return this.rows;
    }

    public Object getSource() {
        return this.source;
    }

    public Object getValueAt(int i10, int i11) {
        try {
            return this.definition.getValueAt(getRowValue(i10), i11);
        } catch (Exception e) {
            this.handleException(e);
            return null;
        }
    }

    public void handleException(Exception exc) {
        PrintStream printStream = System.out;
        StringBuffer stringBuffer = new StringBuffer("Caught: ");
        stringBuffer.append(exc);
        printStream.println(stringBuffer.toString());
    }

    public void setDefinition(XMLTableDefinition xMLTableDefinition) {
        this.definition = xMLTableDefinition;
    }

    public void setSource(Object obj) {
        this.source = obj;
        this.rows = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public XMLTableModel(Document document, Object obj) {
        this(XMLTableDefinition.load(document), obj);
    }

    public XMLTableModel(XMLTableDefinition xMLTableDefinition, Object obj) {
        this.definition = xMLTableDefinition;
        this.source = obj;
    }
}
