package org.apache.xmlbeans.impl.jam.internal.javadoc;

import A.C0542c0;
import com.sun.javadoc.RootDoc;

/* JADX INFO: loaded from: classes7.dex */
public class JavadocResults {
    private static final JavadocResults INSTANCE = new JavadocResults();
    static /* synthetic */ Class class$com$sun$javadoc$RootDoc;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$jam$internal$javadoc$JavadocResults;
    private ThreadLocal mRootsPerThread = new ThreadLocal();

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    private static Object getHolder() throws Exception {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        Class clsClass$ = class$org$apache$xmlbeans$impl$jam$internal$javadoc$JavadocResults;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.xmlbeans.impl.jam.internal.javadoc.JavadocResults");
            class$org$apache$xmlbeans$impl$jam$internal$javadoc$JavadocResults = clsClass$;
        }
        return contextClassLoader.loadClass(clsClass$.getName()).getMethod("getInstance", null).invoke(null, null);
    }

    public static JavadocResults getInstance() {
        return INSTANCE;
    }

    public static RootDoc getRoot() {
        try {
            Object holder = getHolder();
            return (RootDoc) holder.getClass().getMethod("_getRoot", null).invoke(holder, null);
        } catch (Exception e) {
            e.printStackTrace();
            throw new IllegalStateException();
        }
    }

    public static void prepare() throws Throwable {
        Thread threadCurrentThread = Thread.currentThread();
        Class clsClass$ = class$org$apache$xmlbeans$impl$jam$internal$javadoc$JavadocResults;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.xmlbeans.impl.jam.internal.javadoc.JavadocResults");
            class$org$apache$xmlbeans$impl$jam$internal$javadoc$JavadocResults = clsClass$;
        }
        threadCurrentThread.setContextClassLoader(clsClass$.getClassLoader());
    }

    public static void setRoot(RootDoc rootDoc) throws Throwable {
        try {
            Object holder = getHolder();
            Class<?> cls = holder.getClass();
            Class clsClass$ = class$com$sun$javadoc$RootDoc;
            if (clsClass$ == null) {
                clsClass$ = class$("com.sun.javadoc.RootDoc");
                class$com$sun$javadoc$RootDoc = clsClass$;
            }
            cls.getMethod("_setRoot", clsClass$).invoke(holder, rootDoc);
        } catch (Exception e) {
            e.printStackTrace();
            throw new IllegalStateException();
        }
    }

    public RootDoc _getRoot() {
        return (RootDoc) this.mRootsPerThread.get();
    }

    public void _setRoot(RootDoc rootDoc) {
        this.mRootsPerThread.set(rootDoc);
    }
}
