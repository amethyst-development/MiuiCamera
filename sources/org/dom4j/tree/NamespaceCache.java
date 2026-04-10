package org.dom4j.tree;

import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.Map;
import org.dom4j.Namespace;

/* JADX INFO: loaded from: classes7.dex */
public class NamespaceCache {
    private static final String CONCURRENTREADERHASHMAP_CLASS = "EDU.oswego.cs.dl.util.concurrent.ConcurrentReaderHashMap";
    protected static Map cache;
    protected static Map noPrefixCache;

    static {
        try {
            try {
                Class<?> cls = Class.forName("java.util.concurrent.ConcurrentHashMap");
                Class cls2 = Integer.TYPE;
                Constructor<?> constructor = cls.getConstructor(cls2, Float.TYPE, cls2);
                cache = (Map) constructor.newInstance(new Integer(11), new Float(0.75f), new Integer(1));
                noPrefixCache = (Map) constructor.newInstance(new Integer(11), new Float(0.75f), new Integer(1));
            } catch (Throwable unused) {
                cache = new ConcurrentReaderHashMap();
                noPrefixCache = new ConcurrentReaderHashMap();
            }
        } catch (Throwable unused2) {
            Class<?> cls3 = Class.forName(CONCURRENTREADERHASHMAP_CLASS);
            cache = (Map) cls3.newInstance();
            noPrefixCache = (Map) cls3.newInstance();
        }
    }

    public Namespace createNamespace(String str, String str2) {
        return new Namespace(str, str2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Namespace get(String str, String str2) {
        Map uRICache = getURICache(str2);
        WeakReference weakReference = (WeakReference) uRICache.get(str);
        Namespace namespace = weakReference != null ? (Namespace) weakReference.get() : null;
        if (namespace == null) {
            synchronized (uRICache) {
                try {
                    WeakReference weakReference2 = (WeakReference) uRICache.get(str);
                    if (weakReference2 != null) {
                        namespace = (Namespace) weakReference2.get();
                    }
                    if (namespace == null) {
                        Namespace namespaceCreateNamespace = createNamespace(str, str2);
                        uRICache.put(str, new WeakReference(namespaceCreateNamespace));
                        namespace = namespaceCreateNamespace;
                    }
                } finally {
                }
            }
        }
        return namespace;
    }

    public Map getURICache(String str) {
        Map concurrentReaderHashMap = (Map) cache.get(str);
        if (concurrentReaderHashMap == null) {
            synchronized (cache) {
                try {
                    concurrentReaderHashMap = (Map) cache.get(str);
                    if (concurrentReaderHashMap == null) {
                        concurrentReaderHashMap = new ConcurrentReaderHashMap();
                        cache.put(str, concurrentReaderHashMap);
                    }
                } finally {
                }
            }
        }
        return concurrentReaderHashMap;
    }

    public Namespace get(String str) {
        WeakReference weakReference = (WeakReference) noPrefixCache.get(str);
        Namespace namespace = weakReference != null ? (Namespace) weakReference.get() : null;
        if (namespace == null) {
            synchronized (noPrefixCache) {
                try {
                    WeakReference weakReference2 = (WeakReference) noPrefixCache.get(str);
                    if (weakReference2 != null) {
                        namespace = (Namespace) weakReference2.get();
                    }
                    if (namespace == null) {
                        Namespace namespaceCreateNamespace = createNamespace("", str);
                        noPrefixCache.put(str, new WeakReference(namespaceCreateNamespace));
                        namespace = namespaceCreateNamespace;
                    }
                } finally {
                }
            }
        }
        return namespace;
    }
}
