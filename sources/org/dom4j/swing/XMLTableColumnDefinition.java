package org.dom4j.swing;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.io.PrintStream;
import java.io.Serializable;
import org.dom4j.DocumentHelper;
import org.dom4j.XPath;

/* JADX INFO: loaded from: classes7.dex */
public class XMLTableColumnDefinition implements Serializable {
    public static final int NODE_TYPE = 3;
    public static final int NUMBER_TYPE = 2;
    public static final int OBJECT_TYPE = 0;
    public static final int STRING_TYPE = 1;
    static /* synthetic */ Class class$java$lang$Number;
    static /* synthetic */ Class class$java$lang$Object;
    static /* synthetic */ Class class$java$lang$String;
    static /* synthetic */ Class class$org$dom4j$Node;
    private XPath columnNameXPath;
    private String name;
    private int type;
    private XPath xpath;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XMLTableColumnDefinition() {
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    public static int parseType(String str) {
        if (str == null || str.length() <= 0) {
            return 0;
        }
        if (str.equals(TypedValues.Custom.S_STRING)) {
            return 1;
        }
        if (str.equals("number")) {
            return 2;
        }
        return str.equals("node") ? 3 : 0;
    }

    public XPath createXPath(String str) {
        return DocumentHelper.createXPath(str);
    }

    public Class getColumnClass() {
        int i10 = this.type;
        if (i10 == 1) {
            Class cls = class$java$lang$String;
            if (cls != null) {
                return cls;
            }
            Class clsClass$ = class$("java.lang.String");
            class$java$lang$String = clsClass$;
            return clsClass$;
        }
        if (i10 == 2) {
            Class cls2 = class$java$lang$Number;
            if (cls2 != null) {
                return cls2;
            }
            Class clsClass$2 = class$("java.lang.Number");
            class$java$lang$Number = clsClass$2;
            return clsClass$2;
        }
        if (i10 != 3) {
            Class cls3 = class$java$lang$Object;
            if (cls3 != null) {
                return cls3;
            }
            Class clsClass$3 = class$("java.lang.Object");
            class$java$lang$Object = clsClass$3;
            return clsClass$3;
        }
        Class cls4 = class$org$dom4j$Node;
        if (cls4 != null) {
            return cls4;
        }
        Class clsClass$4 = class$("org.dom4j.Node");
        class$org$dom4j$Node = clsClass$4;
        return clsClass$4;
    }

    public XPath getColumnNameXPath() {
        return this.columnNameXPath;
    }

    public String getName() {
        return this.name;
    }

    public int getType() {
        return this.type;
    }

    public Object getValue(Object obj) {
        int i10 = this.type;
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? this.xpath.evaluate(obj) : this.xpath.selectSingleNode(obj) : this.xpath.numberValueOf(obj) : this.xpath.valueOf(obj);
    }

    public XPath getXPath() {
        return this.xpath;
    }

    public void handleException(Exception exc) {
        PrintStream printStream = System.out;
        StringBuffer stringBuffer = new StringBuffer("Caught: ");
        stringBuffer.append(exc);
        printStream.println(stringBuffer.toString());
    }

    public void setColumnNameXPath(XPath xPath) {
        this.columnNameXPath = xPath;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setType(int i10) {
        this.type = i10;
    }

    public void setXPath(XPath xPath) {
        this.xpath = xPath;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public XMLTableColumnDefinition(String str, String str2, int i10) {
        this.name = str;
        this.type = i10;
        this.xpath = createXPath(str2);
    }

    public XMLTableColumnDefinition(String str, XPath xPath, int i10) {
        this.name = str;
        this.xpath = xPath;
        this.type = i10;
    }

    public XMLTableColumnDefinition(XPath xPath, XPath xPath2, int i10) {
        this.xpath = xPath2;
        this.columnNameXPath = xPath;
        this.type = i10;
    }
}
