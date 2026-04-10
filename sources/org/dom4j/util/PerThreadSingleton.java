package org.dom4j.util;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes7.dex */
public class PerThreadSingleton implements SingletonStrategy {
    private String singletonClassName = null;
    private ThreadLocal perThreadCache = new ThreadLocal();

    @Override // org.dom4j.util.SingletonStrategy
    public Object instance() {
        Object objNewInstance;
        WeakReference weakReference = (WeakReference) this.perThreadCache.get();
        if (weakReference != null && weakReference.get() != null) {
            return weakReference.get();
        }
        try {
            try {
                objNewInstance = Thread.currentThread().getContextClassLoader().loadClass(this.singletonClassName).newInstance();
            } catch (Exception unused) {
                objNewInstance = Class.forName(this.singletonClassName).newInstance();
            }
        } catch (Exception unused2) {
            objNewInstance = null;
        }
        this.perThreadCache.set(new WeakReference(objNewInstance));
        return objNewInstance;
    }

    @Override // org.dom4j.util.SingletonStrategy
    public void reset() {
        this.perThreadCache = new ThreadLocal();
    }

    @Override // org.dom4j.util.SingletonStrategy
    public void setSingletonClassName(String str) {
        this.singletonClassName = str;
    }
}
