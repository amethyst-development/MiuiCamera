package org.apache.xmlbeans.impl.jam.internal;

import A.C0542c0;
import org.apache.xmlbeans.impl.jam.internal.elements.ElementContext;
import org.apache.xmlbeans.impl.jam.provider.JamLogger;

/* JADX INFO: loaded from: classes7.dex */
public abstract class TigerDelegate {
    private static final String SOME_TIGER_SPECIFIC_JAVADOC_CLASS = "com.sun.javadoc.AnnotationDesc";
    private static final String SOME_TIGER_SPECIFIC_REFLECT_CLASS = "java.lang.annotation.Annotation";
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$jam$internal$TigerDelegate = null;
    private static boolean m14BuildWarningDone = false;
    private static boolean m14RuntimeWarningDone = false;
    protected JamLogger mLogger = null;
    protected ElementContext mContext = null;

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    public static boolean isTigerJavadocAvailable(JamLogger jamLogger) throws Throwable {
        try {
            Class.forName(SOME_TIGER_SPECIFIC_JAVADOC_CLASS);
            return true;
        } catch (ClassNotFoundException e) {
            issue14RuntimeWarning(e, jamLogger);
            return false;
        }
    }

    public static boolean isTigerReflectionAvailable(JamLogger jamLogger) {
        return true;
    }

    public static void issue14BuildWarning(Throwable th2, JamLogger jamLogger) throws Throwable {
        if (m14BuildWarningDone) {
            return;
        }
        jamLogger.warning("This build of JAM was not made with JDK 1.5.Even though you are now running under JDK 1.5, JSR175-style annotations will not be available");
        Class clsClass$ = class$org$apache$xmlbeans$impl$jam$internal$TigerDelegate;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.xmlbeans.impl.jam.internal.TigerDelegate");
            class$org$apache$xmlbeans$impl$jam$internal$TigerDelegate = clsClass$;
        }
        if (jamLogger.isVerbose(clsClass$)) {
            jamLogger.verbose(th2);
        }
        m14BuildWarningDone = true;
    }

    public static void issue14RuntimeWarning(Throwable th2, JamLogger jamLogger) throws Throwable {
        if (m14RuntimeWarningDone) {
            return;
        }
        jamLogger.warning("You are running under a pre-1.5 JDK.  JSR175-style source annotations will not be available");
        Class clsClass$ = class$org$apache$xmlbeans$impl$jam$internal$TigerDelegate;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.xmlbeans.impl.jam.internal.TigerDelegate");
            class$org$apache$xmlbeans$impl$jam$internal$TigerDelegate = clsClass$;
        }
        if (jamLogger.isVerbose(clsClass$)) {
            jamLogger.verbose(th2);
        }
        m14RuntimeWarningDone = true;
    }

    public JamLogger getLogger() {
        return this.mLogger;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void init(ElementContext elementContext) {
        this.mContext = elementContext;
        init(elementContext.getLogger());
    }

    public void init(JamLogger jamLogger) {
        this.mLogger = jamLogger;
    }
}
