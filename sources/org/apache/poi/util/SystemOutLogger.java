package org.apache.poi.util;

import java.io.PrintStream;

/* JADX INFO: loaded from: classes7.dex */
public class SystemOutLogger extends POILogger {
    private String _cat;

    @Override // org.apache.poi.util.POILogger
    public boolean check(int i10) {
        int i11;
        try {
            i11 = Integer.parseInt(System.getProperty("poi.log.level", "5"));
        } catch (SecurityException unused) {
            i11 = 1;
        }
        return i10 >= i11;
    }

    @Override // org.apache.poi.util.POILogger
    public void initialize(String str) {
        this._cat = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.util.POILogger
    public void log(int i10, Object obj) {
        log(i10, obj, (Throwable) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.util.POILogger
    public void log(int i10, Object obj, Throwable th2) {
        if (check(i10)) {
            PrintStream printStream = System.out;
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(this._cat);
            sb2.append("]");
            sb2.append(POILogger.LEVEL_STRINGS_SHORT[Math.min(r3.length - 1, i10)]);
            sb2.append(" ");
            sb2.append(obj);
            printStream.println(sb2.toString());
            if (th2 != null) {
                th2.printStackTrace(printStream);
            }
        }
    }
}
