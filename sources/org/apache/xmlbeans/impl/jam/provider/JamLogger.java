package org.apache.xmlbeans.impl.jam.provider;

/* JADX INFO: loaded from: classes7.dex */
public interface JamLogger {
    void error(String str);

    void error(Throwable th2);

    boolean isVerbose();

    boolean isVerbose(Class cls);

    boolean isVerbose(Object obj);

    void setShowWarnings(boolean z4);

    void setVerbose(Class cls);

    void verbose(String str);

    void verbose(String str, Object obj);

    void verbose(Throwable th2);

    void verbose(Throwable th2, Object obj);

    void warning(String str);

    void warning(Throwable th2);
}
