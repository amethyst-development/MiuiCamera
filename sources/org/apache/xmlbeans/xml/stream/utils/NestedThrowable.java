package org.apache.xmlbeans.xml.stream.utils;

import Mf.f;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes7.dex */
public interface NestedThrowable {
    Throwable getNested();

    void superPrintStackTrace(PrintStream printStream);

    void superPrintStackTrace(PrintWriter printWriter);

    String superToString();

    public static class Util {
        private static String EOL = System.getProperty("line.separator");

        private static String nestedToString(Throwable th2) {
            if (!(th2 instanceof InvocationTargetException)) {
                return th2.toString();
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(th2.toString());
            stringBuffer.append(" - with target exception:");
            stringBuffer.append(EOL);
            stringBuffer.append("[");
            stringBuffer.append(((InvocationTargetException) th2).getTargetException().toString());
            stringBuffer.append("]");
            return stringBuffer.toString();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static void printStackTrace(NestedThrowable nestedThrowable, PrintStream printStream) {
            Throwable nested = nestedThrowable.getNested();
            if (nested != null) {
                nested.printStackTrace(printStream);
                printStream.println("--------------- nested within: ------------------");
            }
            nestedThrowable.superPrintStackTrace(printStream);
        }

        public static String toString(NestedThrowable nestedThrowable) {
            Throwable nested = nestedThrowable.getNested();
            if (nested == null) {
                return nestedThrowable.superToString();
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(nestedThrowable.superToString());
            stringBuffer.append(" - with nested exception:");
            stringBuffer.append(EOL);
            stringBuffer.append("[");
            return f.f(stringBuffer, nestedToString(nested), "]");
        }

        public static void printStackTrace(NestedThrowable nestedThrowable, PrintWriter printWriter) {
            Throwable nested = nestedThrowable.getNested();
            if (nested != null) {
                nested.printStackTrace(printWriter);
                printWriter.println("--------------- nested within: ------------------");
            }
            nestedThrowable.superPrintStackTrace(printWriter);
        }
    }
}
