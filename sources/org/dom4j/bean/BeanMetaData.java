package org.dom4j.bean;

import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import org.dom4j.DocumentFactory;
import org.dom4j.QName;

/* JADX INFO: loaded from: classes7.dex */
public class BeanMetaData {
    private Class beanClass;
    private Map nameMap = new HashMap();
    private PropertyDescriptor[] propertyDescriptors;
    private QName[] qNames;
    private Method[] readMethods;
    private Method[] writeMethods;
    protected static final Object[] NULL_ARGS = new Object[0];
    private static Map singletonCache = new HashMap();
    private static final DocumentFactory DOCUMENT_FACTORY = BeanDocumentFactory.getInstance();

    public BeanMetaData(Class cls) {
        this.beanClass = cls;
        if (cls != null) {
            try {
                this.propertyDescriptors = Introspector.getBeanInfo(cls).getPropertyDescriptors();
            } catch (IntrospectionException e) {
                handleException(e);
            }
        }
        if (this.propertyDescriptors == null) {
            this.propertyDescriptors = new PropertyDescriptor[0];
        }
        int length = this.propertyDescriptors.length;
        this.qNames = new QName[length];
        this.readMethods = new Method[length];
        this.writeMethods = new Method[length];
        for (int i10 = 0; i10 < length; i10++) {
            PropertyDescriptor propertyDescriptor = this.propertyDescriptors[i10];
            String name = propertyDescriptor.getName();
            QName qNameCreateQName = DOCUMENT_FACTORY.createQName(name);
            this.qNames[i10] = qNameCreateQName;
            this.readMethods[i10] = propertyDescriptor.getReadMethod();
            this.writeMethods[i10] = propertyDescriptor.getWriteMethod();
            Integer num = new Integer(i10);
            this.nameMap.put(name, num);
            this.nameMap.put(qNameCreateQName, num);
        }
    }

    public static BeanMetaData get(Class cls) {
        BeanMetaData beanMetaData = (BeanMetaData) singletonCache.get(cls);
        if (beanMetaData != null) {
            return beanMetaData;
        }
        BeanMetaData beanMetaData2 = new BeanMetaData(cls);
        singletonCache.put(cls, beanMetaData2);
        return beanMetaData2;
    }

    public int attributeCount() {
        return this.propertyDescriptors.length;
    }

    public BeanAttributeList createAttributeList(BeanElement beanElement) {
        return new BeanAttributeList(beanElement, this);
    }

    public Object getData(int i10, Object obj) {
        try {
            return this.readMethods[i10].invoke(obj, NULL_ARGS);
        } catch (Exception e) {
            this.handleException(e);
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int getIndex(String str) {
        Integer num = (Integer) this.nameMap.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public QName getQName(int i10) {
        return this.qNames[i10];
    }

    public void handleException(Exception exc) {
    }

    public void setData(int i10, Object obj, Object obj2) {
        try {
            this.writeMethods[i10].invoke(obj, obj2);
        } catch (Exception e) {
            handleException(e);
        }
    }

    public int getIndex(QName qName) {
        Integer num = (Integer) this.nameMap.get(qName);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }
}
