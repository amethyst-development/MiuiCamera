package org.apache.xmlbeans.impl.jam.internal.javadoc;

import com.sun.javadoc.Doclet;
import com.sun.javadoc.RootDoc;
import com.sun.tools.javadoc.Main;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Arrays;
import org.apache.xmlbeans.impl.jam.provider.JamLogger;

/* JADX INFO: loaded from: classes7.dex */
public class JavadocRunner extends Doclet {
    private static final String JAVADOC_RUNNER_150 = "org.apache.xmlbeans.impl.jam.internal.javadoc.JavadocRunner_150";

    public static JavadocRunner newInstance() {
        try {
            Class.forName("com.sun.javadoc.AnnotationDesc");
            try {
                return (JavadocRunner) Class.forName(JAVADOC_RUNNER_150).newInstance();
            } catch (ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
                return new JavadocRunner();
            }
        } catch (ClassNotFoundException unused2) {
            return new JavadocRunner();
        }
    }

    public static boolean start(RootDoc rootDoc) throws Throwable {
        JavadocResults.setRoot(rootDoc);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x0132, code lost:
    
        throw r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0015, code lost:
    
        r8 = move-exception;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized RootDoc run(File[] fileArr, PrintWriter printWriter, String str, String str2, String[] strArr, JamLogger jamLogger) throws IOException {
        StringWriter stringWriter;
        ClassLoader contextClassLoader;
        RootDoc root;
        if (fileArr != null) {
            try {
                if (fileArr.length != 0) {
                    ArrayList arrayList = new ArrayList();
                    if (strArr != null) {
                        arrayList.addAll(Arrays.asList(strArr));
                    }
                    arrayList.add("-private");
                    if (str != null) {
                        arrayList.add("-sourcepath");
                        arrayList.add(str);
                    }
                    if (str2 != null) {
                        arrayList.add("-classpath");
                        arrayList.add(str2);
                        arrayList.add("-docletpath");
                        arrayList.add(str2);
                    }
                    for (int i10 = 0; i10 < fileArr.length; i10++) {
                        arrayList.add(fileArr[i10].toString());
                        if (printWriter != null) {
                            printWriter.println(fileArr[i10].toString());
                        }
                    }
                    int size = arrayList.size();
                    String[] strArr2 = new String[size];
                    arrayList.toArray(strArr2);
                    if (printWriter == null) {
                        stringWriter = new StringWriter();
                        printWriter = new PrintWriter(stringWriter);
                    } else {
                        stringWriter = null;
                    }
                    contextClassLoader = Thread.currentThread().getContextClassLoader();
                    try {
                        JavadocResults.prepare();
                        if (jamLogger.isVerbose(this)) {
                            jamLogger.verbose("Invoking javadoc.  Command line equivalent is: ");
                            StringWriter stringWriter2 = new StringWriter();
                            stringWriter2.write("javadoc ");
                            for (int i11 = 0; i11 < size; i11++) {
                                stringWriter2.write("'");
                                stringWriter2.write(strArr2[i11]);
                                stringWriter2.write("' ");
                            }
                            StringBuffer stringBuffer = new StringBuffer();
                            stringBuffer.append("  ");
                            stringBuffer.append(stringWriter2.toString());
                            jamLogger.verbose(stringBuffer.toString());
                        }
                        int iExecute = Main.execute("JAM", printWriter, printWriter, printWriter, getClass().getName(), strArr2);
                        root = JavadocResults.getRoot();
                        if (iExecute != 0 || root == null) {
                            printWriter.flush();
                            if (JavadocClassloadingException.isClassloadingProblemPresent()) {
                                throw new JavadocClassloadingException();
                            }
                            StringBuffer stringBuffer2 = new StringBuffer();
                            stringBuffer2.append("Unknown javadoc problem: result=");
                            stringBuffer2.append(iExecute);
                            stringBuffer2.append(", root=");
                            stringBuffer2.append(root);
                            stringBuffer2.append(":\n");
                            stringBuffer2.append(stringWriter == null ? "" : stringWriter.toString());
                            throw new RuntimeException(stringBuffer2.toString());
                        }
                        Thread.currentThread().setContextClassLoader(contextClassLoader);
                    } catch (RuntimeException e) {
                        throw e;
                    }
                }
            } finally {
                Thread.currentThread().setContextClassLoader(contextClassLoader);
            }
        }
        throw new FileNotFoundException("No input files found.");
        return root;
    }
}
