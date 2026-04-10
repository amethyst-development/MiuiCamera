package org.apache.xmlbeans.impl.common;

import A.X;
import java.lang.ref.SoftReference;
import org.apache.xmlbeans.SchemaTypeLoader;
import org.apache.xmlbeans.SystemProperties;

/* JADX INFO: loaded from: classes7.dex */
public class SystemCache {
    private static SystemCache INSTANCE;
    private ThreadLocal tl_saxLoaders = new ThreadLocal();

    static {
        Object objNewInstance;
        INSTANCE = new SystemCache();
        String property = SystemProperties.getProperty("xmlbean.systemcacheimpl");
        if (property != null) {
            try {
                objNewInstance = Class.forName(property).newInstance();
                if (!(objNewInstance instanceof SystemCache)) {
                    StringBuffer stringBuffer = new StringBuffer("Value for system property \"xmlbean.systemcacheimpl\" points to a class (");
                    stringBuffer.append(property);
                    stringBuffer.append(") which does not derive from SystemCache");
                    throw new ClassCastException(stringBuffer.toString());
                }
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(X.i("Cache class ", property, " specified by \"xmlbean.systemcacheimpl\" was not found."), e);
            } catch (IllegalAccessException e2) {
                throw new RuntimeException(X.i("Could not instantiate class ", property, " as specified by \"xmlbean.systemcacheimpl\". A public empty constructor may be missing."), e2);
            } catch (InstantiationException e4) {
                throw new RuntimeException(X.i("Could not instantiate class ", property, " as specified by \"xmlbean.systemcacheimpl\". An empty constructor may be missing."), e4);
            }
        } else {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            INSTANCE = (SystemCache) objNewInstance;
        }
    }

    public static final SystemCache get() {
        return INSTANCE;
    }

    public static final synchronized void set(SystemCache systemCache) {
        INSTANCE = systemCache;
    }

    public void addToTypeLoaderCache(SchemaTypeLoader schemaTypeLoader, ClassLoader classLoader) {
    }

    public SchemaTypeLoader getFromTypeLoaderCache(ClassLoader classLoader) {
        return null;
    }

    public Object getSaxLoader() {
        SoftReference softReference = (SoftReference) this.tl_saxLoaders.get();
        if (softReference == null) {
            return null;
        }
        return softReference.get();
    }

    public void setSaxLoader(Object obj) {
        this.tl_saxLoaders.set(new SoftReference(obj));
    }
}
