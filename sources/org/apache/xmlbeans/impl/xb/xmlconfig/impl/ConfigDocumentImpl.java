package org.apache.xmlbeans.impl.xb.xmlconfig.impl;

import com.xiaomi.onetrack.c.ah;
import java.util.ArrayList;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.TypeStore;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.apache.xmlbeans.impl.xb.xmlconfig.ConfigDocument;
import org.apache.xmlbeans.impl.xb.xmlconfig.Extensionconfig;
import org.apache.xmlbeans.impl.xb.xmlconfig.Nsconfig;
import org.apache.xmlbeans.impl.xb.xmlconfig.Qnameconfig;

/* JADX INFO: loaded from: classes7.dex */
public class ConfigDocumentImpl extends XmlComplexContentImpl implements ConfigDocument {
    private static final QName CONFIG$0 = new QName("http://xml.apache.org/xmlbeans/2004/02/xbean/config", ah.f20051a);

    public ConfigDocumentImpl(SchemaType schemaType) {
        super(schemaType);
    }

    @Override // org.apache.xmlbeans.impl.xb.xmlconfig.ConfigDocument
    public ConfigDocument.Config addNewConfig() {
        ConfigDocument.Config config;
        synchronized (monitor()) {
            check_orphaned();
            config = (ConfigDocument.Config) get_store().add_element_user(CONFIG$0);
        }
        return config;
    }

    @Override // org.apache.xmlbeans.impl.xb.xmlconfig.ConfigDocument
    public ConfigDocument.Config getConfig() {
        synchronized (monitor()) {
            try {
                check_orphaned();
                ConfigDocument.Config config = (ConfigDocument.Config) get_store().find_element_user(CONFIG$0, 0);
                if (config == null) {
                    return null;
                }
                return config;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // org.apache.xmlbeans.impl.xb.xmlconfig.ConfigDocument
    public void setConfig(ConfigDocument.Config config) {
        synchronized (monitor()) {
            try {
                check_orphaned();
                TypeStore typeStore = get_store();
                QName qName = CONFIG$0;
                ConfigDocument.Config config2 = (ConfigDocument.Config) typeStore.find_element_user(qName, 0);
                if (config2 == null) {
                    config2 = (ConfigDocument.Config) get_store().add_element_user(qName);
                }
                config2.set(config);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static class ConfigImpl extends XmlComplexContentImpl implements ConfigDocument.Config {
        private static final QName NAMESPACE$0 = new QName("http://xml.apache.org/xmlbeans/2004/02/xbean/config", "namespace");
        private static final QName QNAME$2 = new QName("http://xml.apache.org/xmlbeans/2004/02/xbean/config", "qname");
        private static final QName EXTENSION$4 = new QName("http://xml.apache.org/xmlbeans/2004/02/xbean/config", "extension");

        public ConfigImpl(SchemaType schemaType) {
            super(schemaType);
        }

        @Override // org.apache.xmlbeans.impl.xb.xmlconfig.ConfigDocument.Config
        public Extensionconfig addNewExtension() {
            Extensionconfig extensionconfig;
            synchronized (monitor()) {
                check_orphaned();
                extensionconfig = (Extensionconfig) get_store().add_element_user(EXTENSION$4);
            }
            return extensionconfig;
        }

        @Override // org.apache.xmlbeans.impl.xb.xmlconfig.ConfigDocument.Config
        public Nsconfig addNewNamespace() {
            Nsconfig nsconfig;
            synchronized (monitor()) {
                check_orphaned();
                nsconfig = (Nsconfig) get_store().add_element_user(NAMESPACE$0);
            }
            return nsconfig;
        }

        @Override // org.apache.xmlbeans.impl.xb.xmlconfig.ConfigDocument.Config
        public Qnameconfig addNewQname() {
            Qnameconfig qnameconfig;
            synchronized (monitor()) {
                check_orphaned();
                qnameconfig = (Qnameconfig) get_store().add_element_user(QNAME$2);
            }
            return qnameconfig;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // org.apache.xmlbeans.impl.xb.xmlconfig.ConfigDocument.Config
        public Extensionconfig[] getExtensionArray() {
            Extensionconfig[] extensionconfigArr;
            synchronized (monitor()) {
                check_orphaned();
                ArrayList arrayList = new ArrayList();
                get_store().find_all_element_users(EXTENSION$4, arrayList);
                extensionconfigArr = new Extensionconfig[arrayList.size()];
                arrayList.toArray(extensionconfigArr);
            }
            return extensionconfigArr;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // org.apache.xmlbeans.impl.xb.xmlconfig.ConfigDocument.Config
        public Nsconfig[] getNamespaceArray() {
            Nsconfig[] nsconfigArr;
            synchronized (monitor()) {
                check_orphaned();
                ArrayList arrayList = new ArrayList();
                get_store().find_all_element_users(NAMESPACE$0, arrayList);
                nsconfigArr = new Nsconfig[arrayList.size()];
                arrayList.toArray(nsconfigArr);
            }
            return nsconfigArr;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // org.apache.xmlbeans.impl.xb.xmlconfig.ConfigDocument.Config
        public Qnameconfig[] getQnameArray() {
            Qnameconfig[] qnameconfigArr;
            synchronized (monitor()) {
                check_orphaned();
                ArrayList arrayList = new ArrayList();
                get_store().find_all_element_users(QNAME$2, arrayList);
                qnameconfigArr = new Qnameconfig[arrayList.size()];
                arrayList.toArray(qnameconfigArr);
            }
            return qnameconfigArr;
        }

        @Override // org.apache.xmlbeans.impl.xb.xmlconfig.ConfigDocument.Config
        public Extensionconfig insertNewExtension(int i10) {
            Extensionconfig extensionconfig;
            synchronized (monitor()) {
                check_orphaned();
                extensionconfig = (Extensionconfig) get_store().insert_element_user(EXTENSION$4, i10);
            }
            return extensionconfig;
        }

        @Override // org.apache.xmlbeans.impl.xb.xmlconfig.ConfigDocument.Config
        public Nsconfig insertNewNamespace(int i10) {
            Nsconfig nsconfig;
            synchronized (monitor()) {
                check_orphaned();
                nsconfig = (Nsconfig) get_store().insert_element_user(NAMESPACE$0, i10);
            }
            return nsconfig;
        }

        @Override // org.apache.xmlbeans.impl.xb.xmlconfig.ConfigDocument.Config
        public Qnameconfig insertNewQname(int i10) {
            Qnameconfig qnameconfig;
            synchronized (monitor()) {
                check_orphaned();
                qnameconfig = (Qnameconfig) get_store().insert_element_user(QNAME$2, i10);
            }
            return qnameconfig;
        }

        @Override // org.apache.xmlbeans.impl.xb.xmlconfig.ConfigDocument.Config
        public void removeExtension(int i10) {
            synchronized (monitor()) {
                check_orphaned();
                get_store().remove_element(EXTENSION$4, i10);
            }
        }

        @Override // org.apache.xmlbeans.impl.xb.xmlconfig.ConfigDocument.Config
        public void removeNamespace(int i10) {
            synchronized (monitor()) {
                check_orphaned();
                get_store().remove_element(NAMESPACE$0, i10);
            }
        }

        @Override // org.apache.xmlbeans.impl.xb.xmlconfig.ConfigDocument.Config
        public void removeQname(int i10) {
            synchronized (monitor()) {
                check_orphaned();
                get_store().remove_element(QNAME$2, i10);
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // org.apache.xmlbeans.impl.xb.xmlconfig.ConfigDocument.Config
        public void setExtensionArray(Extensionconfig[] extensionconfigArr) {
            synchronized (monitor()) {
                check_orphaned();
                arraySetterHelper(extensionconfigArr, EXTENSION$4);
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // org.apache.xmlbeans.impl.xb.xmlconfig.ConfigDocument.Config
        public void setNamespaceArray(Nsconfig[] nsconfigArr) {
            synchronized (monitor()) {
                check_orphaned();
                arraySetterHelper(nsconfigArr, NAMESPACE$0);
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // org.apache.xmlbeans.impl.xb.xmlconfig.ConfigDocument.Config
        public void setQnameArray(Qnameconfig[] qnameconfigArr) {
            synchronized (monitor()) {
                check_orphaned();
                arraySetterHelper(qnameconfigArr, QNAME$2);
            }
        }

        @Override // org.apache.xmlbeans.impl.xb.xmlconfig.ConfigDocument.Config
        public int sizeOfExtensionArray() {
            int iCount_elements;
            synchronized (monitor()) {
                check_orphaned();
                iCount_elements = get_store().count_elements(EXTENSION$4);
            }
            return iCount_elements;
        }

        @Override // org.apache.xmlbeans.impl.xb.xmlconfig.ConfigDocument.Config
        public int sizeOfNamespaceArray() {
            int iCount_elements;
            synchronized (monitor()) {
                check_orphaned();
                iCount_elements = get_store().count_elements(NAMESPACE$0);
            }
            return iCount_elements;
        }

        @Override // org.apache.xmlbeans.impl.xb.xmlconfig.ConfigDocument.Config
        public int sizeOfQnameArray() {
            int iCount_elements;
            synchronized (monitor()) {
                check_orphaned();
                iCount_elements = get_store().count_elements(QNAME$2);
            }
            return iCount_elements;
        }

        @Override // org.apache.xmlbeans.impl.xb.xmlconfig.ConfigDocument.Config
        public void setExtensionArray(int i10, Extensionconfig extensionconfig) {
            synchronized (monitor()) {
                try {
                    check_orphaned();
                    Extensionconfig extensionconfig2 = (Extensionconfig) get_store().find_element_user(EXTENSION$4, i10);
                    if (extensionconfig2 != null) {
                        extensionconfig2.set(extensionconfig);
                    } else {
                        throw new IndexOutOfBoundsException();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // org.apache.xmlbeans.impl.xb.xmlconfig.ConfigDocument.Config
        public void setNamespaceArray(int i10, Nsconfig nsconfig) {
            synchronized (monitor()) {
                try {
                    check_orphaned();
                    Nsconfig nsconfig2 = (Nsconfig) get_store().find_element_user(NAMESPACE$0, i10);
                    if (nsconfig2 != null) {
                        nsconfig2.set(nsconfig);
                    } else {
                        throw new IndexOutOfBoundsException();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // org.apache.xmlbeans.impl.xb.xmlconfig.ConfigDocument.Config
        public void setQnameArray(int i10, Qnameconfig qnameconfig) {
            synchronized (monitor()) {
                try {
                    check_orphaned();
                    Qnameconfig qnameconfig2 = (Qnameconfig) get_store().find_element_user(QNAME$2, i10);
                    if (qnameconfig2 != null) {
                        qnameconfig2.set(qnameconfig);
                    } else {
                        throw new IndexOutOfBoundsException();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // org.apache.xmlbeans.impl.xb.xmlconfig.ConfigDocument.Config
        public Extensionconfig getExtensionArray(int i10) {
            Extensionconfig extensionconfig;
            synchronized (monitor()) {
                try {
                    check_orphaned();
                    extensionconfig = (Extensionconfig) get_store().find_element_user(EXTENSION$4, i10);
                    if (extensionconfig == null) {
                        throw new IndexOutOfBoundsException();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return extensionconfig;
        }

        @Override // org.apache.xmlbeans.impl.xb.xmlconfig.ConfigDocument.Config
        public Nsconfig getNamespaceArray(int i10) {
            Nsconfig nsconfig;
            synchronized (monitor()) {
                try {
                    check_orphaned();
                    nsconfig = (Nsconfig) get_store().find_element_user(NAMESPACE$0, i10);
                    if (nsconfig == null) {
                        throw new IndexOutOfBoundsException();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return nsconfig;
        }

        @Override // org.apache.xmlbeans.impl.xb.xmlconfig.ConfigDocument.Config
        public Qnameconfig getQnameArray(int i10) {
            Qnameconfig qnameconfig;
            synchronized (monitor()) {
                try {
                    check_orphaned();
                    qnameconfig = (Qnameconfig) get_store().find_element_user(QNAME$2, i10);
                    if (qnameconfig == null) {
                        throw new IndexOutOfBoundsException();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return qnameconfig;
        }
    }
}
