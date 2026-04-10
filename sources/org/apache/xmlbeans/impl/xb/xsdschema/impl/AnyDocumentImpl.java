package org.apache.xmlbeans.impl.xb.xsdschema.impl;

import java.math.BigInteger;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlNonNegativeInteger;
import org.apache.xmlbeans.impl.values.TypeStore;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.apache.xmlbeans.impl.xb.xsdschema.AllNNI;
import org.apache.xmlbeans.impl.xb.xsdschema.AnyDocument;

/* JADX INFO: loaded from: classes7.dex */
public class AnyDocumentImpl extends XmlComplexContentImpl implements AnyDocument {
    private static final QName ANY$0 = new QName("http://www.w3.org/2001/XMLSchema", "any");

    public static class AnyImpl extends WildcardImpl implements AnyDocument.Any {
        private static final QName MINOCCURS$0 = new QName("", "minOccurs");
        private static final QName MAXOCCURS$2 = new QName("", "maxOccurs");

        public AnyImpl(SchemaType schemaType) {
            super(schemaType);
        }

        @Override // org.apache.xmlbeans.impl.xb.xsdschema.AnyDocument.Any
        public Object getMaxOccurs() {
            synchronized (monitor()) {
                try {
                    check_orphaned();
                    TypeStore typeStore = get_store();
                    QName qName = MAXOCCURS$2;
                    SimpleValue simpleValue = (SimpleValue) typeStore.find_attribute_user(qName);
                    if (simpleValue == null) {
                        simpleValue = (SimpleValue) get_default_attribute_value(qName);
                    }
                    if (simpleValue == null) {
                        return null;
                    }
                    return simpleValue.getObjectValue();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // org.apache.xmlbeans.impl.xb.xsdschema.AnyDocument.Any
        public BigInteger getMinOccurs() {
            synchronized (monitor()) {
                try {
                    check_orphaned();
                    TypeStore typeStore = get_store();
                    QName qName = MINOCCURS$0;
                    SimpleValue simpleValue = (SimpleValue) typeStore.find_attribute_user(qName);
                    if (simpleValue == null) {
                        simpleValue = (SimpleValue) get_default_attribute_value(qName);
                    }
                    if (simpleValue == null) {
                        return null;
                    }
                    return simpleValue.getBigIntegerValue();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // org.apache.xmlbeans.impl.xb.xsdschema.AnyDocument.Any
        public boolean isSetMaxOccurs() {
            boolean z4;
            synchronized (monitor()) {
                check_orphaned();
                z4 = get_store().find_attribute_user(MAXOCCURS$2) != null;
            }
            return z4;
        }

        @Override // org.apache.xmlbeans.impl.xb.xsdschema.AnyDocument.Any
        public boolean isSetMinOccurs() {
            boolean z4;
            synchronized (monitor()) {
                check_orphaned();
                z4 = get_store().find_attribute_user(MINOCCURS$0) != null;
            }
            return z4;
        }

        @Override // org.apache.xmlbeans.impl.xb.xsdschema.AnyDocument.Any
        public void setMaxOccurs(Object obj) {
            synchronized (monitor()) {
                try {
                    check_orphaned();
                    TypeStore typeStore = get_store();
                    QName qName = MAXOCCURS$2;
                    SimpleValue simpleValue = (SimpleValue) typeStore.find_attribute_user(qName);
                    if (simpleValue == null) {
                        simpleValue = (SimpleValue) get_store().add_attribute_user(qName);
                    }
                    simpleValue.setObjectValue(obj);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // org.apache.xmlbeans.impl.xb.xsdschema.AnyDocument.Any
        public void setMinOccurs(BigInteger bigInteger) {
            synchronized (monitor()) {
                try {
                    check_orphaned();
                    TypeStore typeStore = get_store();
                    QName qName = MINOCCURS$0;
                    SimpleValue simpleValue = (SimpleValue) typeStore.find_attribute_user(qName);
                    if (simpleValue == null) {
                        simpleValue = (SimpleValue) get_store().add_attribute_user(qName);
                    }
                    simpleValue.setBigIntegerValue(bigInteger);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // org.apache.xmlbeans.impl.xb.xsdschema.AnyDocument.Any
        public void unsetMaxOccurs() {
            synchronized (monitor()) {
                check_orphaned();
                get_store().remove_attribute(MAXOCCURS$2);
            }
        }

        @Override // org.apache.xmlbeans.impl.xb.xsdschema.AnyDocument.Any
        public void unsetMinOccurs() {
            synchronized (monitor()) {
                check_orphaned();
                get_store().remove_attribute(MINOCCURS$0);
            }
        }

        @Override // org.apache.xmlbeans.impl.xb.xsdschema.AnyDocument.Any
        public AllNNI xgetMaxOccurs() {
            AllNNI allNNI;
            synchronized (monitor()) {
                try {
                    check_orphaned();
                    TypeStore typeStore = get_store();
                    QName qName = MAXOCCURS$2;
                    allNNI = (AllNNI) typeStore.find_attribute_user(qName);
                    if (allNNI == null) {
                        allNNI = (AllNNI) get_default_attribute_value(qName);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return allNNI;
        }

        @Override // org.apache.xmlbeans.impl.xb.xsdschema.AnyDocument.Any
        public XmlNonNegativeInteger xgetMinOccurs() {
            XmlNonNegativeInteger xmlNonNegativeInteger;
            synchronized (monitor()) {
                try {
                    check_orphaned();
                    TypeStore typeStore = get_store();
                    QName qName = MINOCCURS$0;
                    xmlNonNegativeInteger = (XmlNonNegativeInteger) typeStore.find_attribute_user(qName);
                    if (xmlNonNegativeInteger == null) {
                        xmlNonNegativeInteger = (XmlNonNegativeInteger) get_default_attribute_value(qName);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return xmlNonNegativeInteger;
        }

        @Override // org.apache.xmlbeans.impl.xb.xsdschema.AnyDocument.Any
        public void xsetMaxOccurs(AllNNI allNNI) {
            synchronized (monitor()) {
                try {
                    check_orphaned();
                    TypeStore typeStore = get_store();
                    QName qName = MAXOCCURS$2;
                    AllNNI allNNI2 = (AllNNI) typeStore.find_attribute_user(qName);
                    if (allNNI2 == null) {
                        allNNI2 = (AllNNI) get_store().add_attribute_user(qName);
                    }
                    allNNI2.set(allNNI);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // org.apache.xmlbeans.impl.xb.xsdschema.AnyDocument.Any
        public void xsetMinOccurs(XmlNonNegativeInteger xmlNonNegativeInteger) {
            synchronized (monitor()) {
                try {
                    check_orphaned();
                    TypeStore typeStore = get_store();
                    QName qName = MINOCCURS$0;
                    XmlNonNegativeInteger xmlNonNegativeInteger2 = (XmlNonNegativeInteger) typeStore.find_attribute_user(qName);
                    if (xmlNonNegativeInteger2 == null) {
                        xmlNonNegativeInteger2 = (XmlNonNegativeInteger) get_store().add_attribute_user(qName);
                    }
                    xmlNonNegativeInteger2.set(xmlNonNegativeInteger);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public AnyDocumentImpl(SchemaType schemaType) {
        super(schemaType);
    }

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.AnyDocument
    public AnyDocument.Any addNewAny() {
        AnyDocument.Any any;
        synchronized (monitor()) {
            check_orphaned();
            any = (AnyDocument.Any) get_store().add_element_user(ANY$0);
        }
        return any;
    }

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.AnyDocument
    public AnyDocument.Any getAny() {
        synchronized (monitor()) {
            try {
                check_orphaned();
                AnyDocument.Any any = (AnyDocument.Any) get_store().find_element_user(ANY$0, 0);
                if (any == null) {
                    return null;
                }
                return any;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // org.apache.xmlbeans.impl.xb.xsdschema.AnyDocument
    public void setAny(AnyDocument.Any any) {
        synchronized (monitor()) {
            try {
                check_orphaned();
                TypeStore typeStore = get_store();
                QName qName = ANY$0;
                AnyDocument.Any any2 = (AnyDocument.Any) typeStore.find_element_user(qName, 0);
                if (any2 == null) {
                    any2 = (AnyDocument.Any) get_store().add_element_user(qName);
                }
                any2.set(any);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
