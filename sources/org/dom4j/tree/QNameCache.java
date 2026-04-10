package org.dom4j.tree;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.dom4j.DocumentFactory;
import org.dom4j.Namespace;
import org.dom4j.QName;

/* JADX INFO: loaded from: classes7.dex */
public class QNameCache {
    private DocumentFactory documentFactory;
    protected Map noNamespaceCache = Collections.synchronizedMap(new WeakHashMap());
    protected Map namespaceCache = Collections.synchronizedMap(new WeakHashMap());

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public QNameCache() {
    }

    public Map createMap() {
        return Collections.synchronizedMap(new HashMap());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public QName createQName(String str) {
        return new QName(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public QName get(String str) {
        QName qName;
        if (str != null) {
            qName = (QName) this.noNamespaceCache.get(str);
        } else {
            qName = null;
            str = "";
        }
        if (qName != null) {
            return qName;
        }
        QName qNameCreateQName = createQName(str);
        qNameCreateQName.setDocumentFactory(this.documentFactory);
        this.noNamespaceCache.put(str, qNameCreateQName);
        return qNameCreateQName;
    }

    public Map getNamespaceCache(Namespace namespace) {
        if (namespace == Namespace.NO_NAMESPACE) {
            return this.noNamespaceCache;
        }
        Map map = namespace != null ? (Map) this.namespaceCache.get(namespace) : null;
        if (map != null) {
            return map;
        }
        Map mapCreateMap = createMap();
        this.namespaceCache.put(namespace, mapCreateMap);
        return mapCreateMap;
    }

    public List getQNames() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.noNamespaceCache.values());
        Iterator it = this.namespaceCache.values().iterator();
        while (it.hasNext()) {
            arrayList.addAll(((Map) it.next()).values());
        }
        return arrayList;
    }

    public QName intern(QName qName) {
        return get(qName.getName(), qName.getNamespace(), qName.getQualifiedName());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public QName createQName(String str, Namespace namespace) {
        return new QName(str, namespace);
    }

    public QName createQName(String str, Namespace namespace, String str2) {
        return new QName(str, namespace, str2);
    }

    public QNameCache(DocumentFactory documentFactory) {
        this.documentFactory = documentFactory;
    }

    public QName get(String str, Namespace namespace) {
        QName qName;
        Map namespaceCache = getNamespaceCache(namespace);
        if (str != null) {
            qName = (QName) namespaceCache.get(str);
        } else {
            qName = null;
            str = "";
        }
        if (qName != null) {
            return qName;
        }
        QName qNameCreateQName = createQName(str, namespace);
        qNameCreateQName.setDocumentFactory(this.documentFactory);
        namespaceCache.put(str, qNameCreateQName);
        return qNameCreateQName;
    }

    public QName get(String str, Namespace namespace, String str2) {
        QName qName;
        Map namespaceCache = getNamespaceCache(namespace);
        if (str != null) {
            qName = (QName) namespaceCache.get(str);
        } else {
            qName = null;
            str = "";
        }
        if (qName != null) {
            return qName;
        }
        QName qNameCreateQName = createQName(str, namespace, str2);
        qNameCreateQName.setDocumentFactory(this.documentFactory);
        namespaceCache.put(str, qNameCreateQName);
        return qNameCreateQName;
    }

    public QName get(String str, String str2) {
        int iIndexOf = str.indexOf(58);
        if (iIndexOf < 0) {
            return get(str, Namespace.get(str2));
        }
        return get(str.substring(iIndexOf + 1), Namespace.get(str.substring(0, iIndexOf), str2));
    }
}
