package org.dom4j.bean;

import java.io.PrintStream;
import org.dom4j.Attribute;
import org.dom4j.DocumentFactory;
import org.dom4j.Element;
import org.dom4j.QName;
import org.dom4j.tree.DefaultAttribute;
import org.xml.sax.Attributes;

/* JADX INFO: loaded from: classes7.dex */
public class BeanDocumentFactory extends DocumentFactory {
    static /* synthetic */ Class class$org$dom4j$bean$BeanDocumentFactory;
    private static BeanDocumentFactory singleton = new BeanDocumentFactory();

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    public static DocumentFactory getInstance() {
        return singleton;
    }

    @Override // org.dom4j.DocumentFactory
    public Attribute createAttribute(Element element, QName qName, String str) {
        return new DefaultAttribute(qName, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Object createBean(QName qName) {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.dom4j.DocumentFactory
    public Element createElement(QName qName) {
        Object objCreateBean = createBean(qName);
        return objCreateBean == null ? new BeanElement(qName) : new BeanElement(qName, objCreateBean);
    }

    public void handleException(Exception exc) {
        PrintStream printStream = System.out;
        StringBuffer stringBuffer = new StringBuffer("#### Warning: couldn't create bean: ");
        stringBuffer.append(exc);
        printStream.println(stringBuffer.toString());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public Object createBean(QName qName, Attributes attributes) {
        String value = attributes.getValue("class");
        if (value == null) {
            return null;
        }
        try {
            Class clsClass$ = class$org$dom4j$bean$BeanDocumentFactory;
            if (clsClass$ == null) {
                clsClass$ = class$("org.dom4j.bean.BeanDocumentFactory");
                class$org$dom4j$bean$BeanDocumentFactory = clsClass$;
            }
            return Class.forName(value, true, clsClass$.getClassLoader()).newInstance();
        } catch (Exception e) {
            this.handleException(e);
            return null;
        }
    }

    public Element createElement(QName qName, Attributes attributes) {
        Object objCreateBean = createBean(qName, attributes);
        if (objCreateBean == null) {
            return new BeanElement(qName);
        }
        return new BeanElement(qName, objCreateBean);
    }
}
