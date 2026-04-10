package org.apache.xmlbeans.impl.common;

import A.C0542c0;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import org.apache.xmlbeans.SystemProperties;

/* JADX INFO: loaded from: classes7.dex */
public class XBeanDebug {
    public static final int TRACE_SCHEMA_LOADING = 1;
    static PrintStream _err = null;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$common$XBeanDebug = null;
    public static final String defaultProp = "";
    public static final String traceProp = "org.apache.xmlbeans.impl.debug";
    private static int _enabled = initializeBitsFromProperty();
    private static int _indent = 0;
    private static String _indentspace = "                                                                                ";

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    public static void disable(int i10) {
        _enabled = (~i10) & _enabled;
    }

    public static void enable(int i10) {
        _enabled = i10 | _enabled;
    }

    private static int initializeBitsFromProperty() {
        return SystemProperties.getProperty(traceProp, "").indexOf("TRACE_SCHEMA_LOADING") >= 0 ? 1 : 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String log(String str) {
        log(str, null);
        return str;
    }

    public static Throwable logException(Throwable th2) {
        log(th2.getMessage(), th2);
        return th2;
    }

    public static String logStackTrace(String str) {
        log(str, new Throwable());
        return str;
    }

    public static boolean test(int i10) {
        return (i10 & _enabled) != 0;
    }

    public static void trace(int i10, String str, int i11) throws Throwable {
        if (test(i10)) {
            Class clsClass$ = class$org$apache$xmlbeans$impl$common$XBeanDebug;
            if (clsClass$ == null) {
                clsClass$ = class$("org.apache.xmlbeans.impl.common.XBeanDebug");
                class$org$apache$xmlbeans$impl$common$XBeanDebug = clsClass$;
            }
            synchronized (clsClass$) {
                if (i11 < 0) {
                    try {
                        _indent += i11;
                    } finally {
                    }
                }
                int i12 = _indent;
                String strSubstring = i12 < 0 ? "" : i12 > _indentspace.length() ? _indentspace : _indentspace.substring(0, _indent);
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(Thread.currentThread().getName());
                stringBuffer.append(": ");
                stringBuffer.append(strSubstring);
                stringBuffer.append(str);
                stringBuffer.append("\n");
                System.err.print(stringBuffer.toString());
                if (i11 > 0) {
                    _indent += i11;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003c A[Catch: all -> 0x002f, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x0005, B:6:0x0009, B:11:0x0035, B:13:0x003c, B:10:0x0031), top: B:20:0x0005, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static synchronized String log(String str, Throwable th2) {
        if (_err == null) {
            try {
                File fileCreateTempFile = File.createTempFile("xmlbeandebug", ".log");
                _err = new PrintStream(new FileOutputStream(fileCreateTempFile));
                PrintStream printStream = System.err;
                StringBuffer stringBuffer = new StringBuffer("Diagnostic XML Bean debug log file created: ");
                stringBuffer.append(fileCreateTempFile);
                printStream.println(stringBuffer.toString());
            } catch (IOException unused) {
                _err = System.err;
            }
            _err.println(str);
            if (th2 != null) {
                th2.printStackTrace(_err);
            }
        } else {
            _err.println(str);
            if (th2 != null) {
            }
        }
        return str;
    }
}
