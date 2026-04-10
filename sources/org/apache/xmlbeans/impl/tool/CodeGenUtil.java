package org.apache.xmlbeans.impl.tool;

import A.C0542c0;
import A.X;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.apache.xmlbeans.SystemProperties;
import org.apache.xmlbeans.XmlOptions;

/* JADX INFO: loaded from: classes7.dex */
public class CodeGenUtil {
    static final /* synthetic */ boolean $assertionsDisabled;
    public static String DEFAULT_COMPILER;
    public static String DEFAULT_JAR;
    public static String DEFAULT_MEM_MAX;
    public static String DEFAULT_MEM_START;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$tool$CodeGenUtil;

    public static class ThreadedReader {
        public ThreadedReader(InputStream inputStream, final StringBuffer stringBuffer) {
            final BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            new Thread(new Runnable() { // from class: org.apache.xmlbeans.impl.tool.CodeGenUtil.2
                @Override // java.lang.Runnable
                public void run() {
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                return;
                            }
                            StringBuffer stringBuffer2 = stringBuffer;
                            StringBuffer stringBuffer3 = new StringBuffer();
                            stringBuffer3.append(line);
                            stringBuffer3.append("\n");
                            stringBuffer2.append(stringBuffer3.toString());
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
            }).start();
        }
    }

    static {
        if (class$org$apache$xmlbeans$impl$tool$CodeGenUtil == null) {
            class$org$apache$xmlbeans$impl$tool$CodeGenUtil = class$("org.apache.xmlbeans.impl.tool.CodeGenUtil");
        }
        $assertionsDisabled = true;
        DEFAULT_MEM_START = "8m";
        DEFAULT_MEM_MAX = "256m";
        DEFAULT_COMPILER = "javac";
        DEFAULT_JAR = "jar";
    }

    public static void addAllJavaFiles(List list, List list2) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            if (file.isDirectory()) {
                addAllJavaFiles(Arrays.asList(file.listFiles(new FileFilter() { // from class: org.apache.xmlbeans.impl.tool.CodeGenUtil.1
                    @Override // java.io.FileFilter
                    public boolean accept(File file2) {
                        return (file2.isFile() && file2.getName().endsWith(".java")) || file2.isDirectory();
                    }
                })), list2);
            } else {
                list2.add(quoteAndEscapeFilename(file.getAbsolutePath()));
            }
        }
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean externalCompile(List list, File file, File[] fileArr, boolean z4) {
        return externalCompile(list, file, fileArr, z4, DEFAULT_COMPILER, null, DEFAULT_MEM_START, DEFAULT_MEM_MAX, false, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean externalJar(File file, File file2) {
        return externalJar(file, file2, DEFAULT_JAR, false, false);
    }

    private static File findJavaTool(String str) {
        File file = new File(str);
        if (file.isFile()) {
            return file;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(".exe");
        File file2 = new File(stringBuffer.toString());
        if (file2.isFile()) {
            return file2;
        }
        String property = SystemProperties.getProperty("java.home");
        String str2 = File.separator;
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(property);
        stringBuffer2.append(str2);
        stringBuffer2.append("..");
        stringBuffer2.append(str2);
        stringBuffer2.append("bin");
        File file3 = new File(stringBuffer2.toString(), str);
        if (file3.isFile()) {
            return file3;
        }
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append(file3.getPath());
        stringBuffer3.append(".exe");
        File file4 = new File(stringBuffer3.toString());
        if (file4.isFile()) {
            return file4;
        }
        StringBuffer stringBuffer4 = new StringBuffer();
        stringBuffer4.append(property);
        stringBuffer4.append(str2);
        stringBuffer4.append("bin");
        File file5 = new File(stringBuffer4.toString(), str);
        if (file5.isFile()) {
            return file5;
        }
        StringBuffer stringBuffer5 = new StringBuffer();
        stringBuffer5.append(file5.getPath());
        stringBuffer5.append(".exe");
        File file6 = new File(stringBuffer5.toString());
        return file6.isFile() ? file6 : file;
    }

    private static String quoteAndEscapeFilename(String str) {
        if (str.indexOf(" ") < 0) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer("\"");
        stringBuffer.append(str.replaceAll("\\\\", "\\\\\\\\"));
        stringBuffer.append("\"");
        return stringBuffer.toString();
    }

    private static String quoteNoEscapeFilename(String str) {
        return (str.indexOf(" ") < 0 || File.separatorChar == '/') ? str : X.i("\"", str, "\"");
    }

    public static URI resolve(URI uri, URI uri2) {
        URI uriResolve = uri.resolve(uri2);
        if (!"file".equals(uriResolve.getScheme()) || uri2.equals(uriResolve) || !uri.getPath().startsWith("//") || uriResolve.getPath().startsWith("//")) {
            return uriResolve;
        }
        try {
            return new URI("file", null, "///".concat(uriResolve.getPath()), uriResolve.getQuery(), uriResolve.getFragment());
        } catch (URISyntaxException unused) {
            return uriResolve;
        }
    }

    public static File[] systemClasspath() {
        ArrayList arrayList = new ArrayList();
        for (String str : SystemProperties.getProperty("java.class.path").split(File.pathSeparator)) {
            arrayList.add(new File(str));
        }
        return (File[]) arrayList.toArray(new File[arrayList.size()]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static boolean externalCompile(List list, File file, File[] fileArr, boolean z4, String str, String str2, String str3, boolean z7, boolean z10) {
        return externalCompile(list, file, fileArr, z4, str, null, str2, str3, z7, z10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static boolean externalJar(File file, File file2, String str, boolean z4, boolean z7) {
        ArrayList arrayList = new ArrayList();
        if (str == null) {
            str = DEFAULT_JAR;
        }
        File fileFindJavaTool = findJavaTool(str);
        if (!$assertionsDisabled && !fileFindJavaTool.exists()) {
            StringBuffer stringBuffer = new StringBuffer("jar not found ");
            stringBuffer.append(fileFindJavaTool);
            throw new AssertionError(stringBuffer.toString());
        }
        arrayList.add(fileFindJavaTool.getAbsolutePath());
        arrayList.add("cf");
        arrayList.add(quoteNoEscapeFilename(file2.getAbsolutePath()));
        arrayList.add("-C");
        arrayList.add(quoteNoEscapeFilename(file.getAbsolutePath()));
        arrayList.add(".");
        try {
            String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
            if (z7) {
                System.out.print("jar command:");
                for (String str2 : strArr) {
                    PrintStream printStream = System.out;
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append(" ");
                    stringBuffer2.append(str2);
                    printStream.print(stringBuffer2.toString());
                }
                System.out.println();
            }
            Process processExec = Runtime.getRuntime().exec(strArr);
            StringBuffer stringBuffer3 = new StringBuffer();
            StringBuffer stringBuffer4 = new StringBuffer();
            new ThreadedReader(processExec.getInputStream(), stringBuffer4);
            new ThreadedReader(processExec.getErrorStream(), stringBuffer3);
            processExec.waitFor();
            if (!z7 && processExec.exitValue() == 0) {
                return true;
            }
            if (stringBuffer4.length() > 0) {
                PrintStream printStream2 = System.out;
                printStream2.println(stringBuffer4.toString());
                printStream2.flush();
            }
            if (stringBuffer3.length() > 0) {
                PrintStream printStream3 = System.err;
                printStream3.println(stringBuffer3.toString());
                printStream3.flush();
            }
            return processExec.exitValue() == 0;
        } catch (Throwable th2) {
            th2.printStackTrace(System.err);
            return false;
        }
    }

    public static boolean externalCompile(List list, File file, File[] fileArr, boolean z4, String str, String str2, String str3, String str4, boolean z7, boolean z10) {
        ArrayList arrayList = new ArrayList();
        if (str == null) {
            str = DEFAULT_COMPILER;
        }
        File fileFindJavaTool = findJavaTool(str);
        if (!$assertionsDisabled && !fileFindJavaTool.exists()) {
            StringBuffer stringBuffer = new StringBuffer("compiler not found ");
            stringBuffer.append(fileFindJavaTool);
            throw new AssertionError(stringBuffer.toString());
        }
        arrayList.add(fileFindJavaTool.getAbsolutePath());
        if (file == null) {
            file = new File(".");
        } else {
            arrayList.add("-d");
            arrayList.add(quoteAndEscapeFilename(file.getAbsolutePath()));
        }
        if (fileArr == null) {
            fileArr = systemClasspath();
        }
        if (fileArr.length > 0) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(file.getAbsolutePath());
            for (File file2 : fileArr) {
                stringBuffer2.append(File.pathSeparator);
                stringBuffer2.append(file2.getAbsolutePath());
            }
            arrayList.add("-classpath");
            arrayList.add(quoteAndEscapeFilename(stringBuffer2.toString()));
        }
        if (str2 == null) {
            str2 = XmlOptions.GENERATE_JAVA_14;
        }
        arrayList.add("-source");
        arrayList.add(str2);
        arrayList.add("-target");
        arrayList.add(str2);
        arrayList.add(z4 ? "-g" : "-g:none");
        if (z10) {
            arrayList.add("-verbose");
        }
        addAllJavaFiles(list, arrayList);
        File fileCreateTempFile = null;
        try {
            fileCreateTempFile = File.createTempFile("javac", "");
            FileWriter fileWriter = new FileWriter(fileCreateTempFile);
            Iterator it = arrayList.iterator();
            it.next();
            while (it.hasNext()) {
                fileWriter.write((String) it.next());
                fileWriter.write(10);
            }
            fileWriter.close();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(arrayList.get(0));
            if (str3 != null && str3.length() != 0) {
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append("-J-Xms");
                stringBuffer3.append(str3);
                arrayList2.add(stringBuffer3.toString());
            }
            if (str4 != null && str4.length() != 0) {
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append("-J-Xmx");
                stringBuffer4.append(str4);
                arrayList2.add(stringBuffer4.toString());
            }
            StringBuffer stringBuffer5 = new StringBuffer();
            stringBuffer5.append("@");
            stringBuffer5.append(fileCreateTempFile.getAbsolutePath());
            arrayList2.add(stringBuffer5.toString());
            arrayList = arrayList2;
        } catch (Exception unused) {
            System.err.println("Could not create command-line file for javac");
        }
        try {
            String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
            if (z10) {
                System.out.print("compile command:");
                for (String str5 : strArr) {
                    PrintStream printStream = System.out;
                    StringBuffer stringBuffer6 = new StringBuffer();
                    stringBuffer6.append(" ");
                    stringBuffer6.append(str5);
                    printStream.print(stringBuffer6.toString());
                }
                System.out.println();
            }
            Process processExec = Runtime.getRuntime().exec(strArr);
            StringBuffer stringBuffer7 = new StringBuffer();
            StringBuffer stringBuffer8 = new StringBuffer();
            new ThreadedReader(processExec.getInputStream(), stringBuffer8);
            new ThreadedReader(processExec.getErrorStream(), stringBuffer7);
            processExec.waitFor();
            if (z10 || processExec.exitValue() != 0) {
                if (stringBuffer8.length() > 0) {
                    PrintStream printStream2 = System.out;
                    printStream2.println(stringBuffer8.toString());
                    printStream2.flush();
                }
                if (stringBuffer7.length() > 0) {
                    PrintStream printStream3 = System.err;
                    printStream3.println(stringBuffer7.toString());
                    printStream3.flush();
                }
                if (processExec.exitValue() != 0) {
                    return false;
                }
            }
            if (fileCreateTempFile == null) {
                return true;
            }
            fileCreateTempFile.delete();
            return true;
        } catch (Throwable th2) {
            PrintStream printStream4 = System.err;
            printStream4.println(th2.toString());
            printStream4.println(th2.getCause());
            th2.printStackTrace(printStream4);
            return false;
        }
    }
}
