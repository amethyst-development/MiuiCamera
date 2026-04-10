package org.xml.sax.helpers;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes8.dex */
class NewInstance {
    static /* synthetic */ Class class$java$lang$Thread;
    static /* synthetic */ Class class$org$xml$sax$helpers$NewInstance;

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    public static ClassLoader getClassLoader() {
        try {
            Class clsClass$ = class$java$lang$Thread;
            if (clsClass$ == null) {
                clsClass$ = class$("java.lang.Thread");
                class$java$lang$Thread = clsClass$;
            }
            try {
                return (ClassLoader) clsClass$.getMethod("getContextClassLoader", null).invoke(Thread.currentThread(), null);
            } catch (IllegalAccessException e) {
                throw new UnknownError(e.getMessage());
            } catch (InvocationTargetException e2) {
                throw new UnknownError(e2.getMessage());
            }
        } catch (NoSuchMethodException unused) {
            Class clsClass$2 = class$org$xml$sax$helpers$NewInstance;
            if (clsClass$2 == null) {
                clsClass$2 = class$("org.xml.sax.helpers.NewInstance");
                class$org$xml$sax$helpers$NewInstance = clsClass$2;
            }
            return clsClass$2.getClassLoader();
        }
    }

    public static Object newInstance(ClassLoader classLoader, String str) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        return (classLoader == null ? Class.forName(str) : classLoader.loadClass(str)).newInstance();
    }
}
