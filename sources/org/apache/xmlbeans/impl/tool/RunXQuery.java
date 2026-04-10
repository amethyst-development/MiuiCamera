package org.apache.xmlbeans.impl.tool;

import A.W;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.HashSet;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;

/* JADX INFO: loaded from: classes7.dex */
public class RunXQuery {
    public static void main(String[] strArr) throws Exception {
        HashSet hashSet = new HashSet();
        hashSet.add("h");
        hashSet.add("help");
        hashSet.add("usage");
        hashSet.add("license");
        hashSet.add("version");
        hashSet.add("verbose");
        hashSet.add("pretty");
        CommandLine commandLine = new CommandLine(strArr, hashSet, Arrays.asList("q", "qf"));
        if (commandLine.getOpt("h") != null || commandLine.getOpt("help") != null || commandLine.getOpt("usage") != null) {
            printUsage();
            System.exit(0);
            return;
        }
        String[] badOpts = commandLine.getBadOpts();
        if (badOpts.length > 0) {
            for (String str : badOpts) {
                PrintStream printStream = System.out;
                StringBuffer stringBuffer = new StringBuffer("Unrecognized option: ");
                stringBuffer.append(str);
                printStream.println(stringBuffer.toString());
            }
            printUsage();
            System.exit(0);
            return;
        }
        if (commandLine.getOpt("license") != null) {
            CommandLine.printLicense();
            System.exit(0);
            return;
        }
        if (commandLine.getOpt("version") != null) {
            CommandLine.printVersion();
            System.exit(0);
            return;
        }
        if (commandLine.args().length == 0) {
            printUsage();
            System.exit(0);
            return;
        }
        boolean z4 = commandLine.getOpt("verbose") != null;
        boolean z7 = commandLine.getOpt("pretty") != null;
        String opt = commandLine.getOpt("q");
        String opt2 = commandLine.getOpt("qf");
        if (opt == null && opt2 == null) {
            System.err.println("No query specified");
            System.exit(0);
            return;
        }
        if (opt != null && opt2 != null) {
            System.err.println("Specify -qf or -q, not both.");
            System.exit(0);
            return;
        }
        if (opt2 != null) {
            try {
                FileInputStream fileInputStream = new FileInputStream(new File(opt2));
                InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream);
                StringBuffer stringBuffer2 = new StringBuffer();
                while (true) {
                    int i10 = inputStreamReader.read();
                    if (i10 < 0) {
                        break;
                    } else {
                        stringBuffer2.append((char) i10);
                    }
                }
                inputStreamReader.close();
                fileInputStream.close();
                opt = stringBuffer2.toString();
            } catch (Throwable th2) {
                PrintStream printStream2 = System.err;
                StringBuffer stringBuffer3 = new StringBuffer("Cannot read query file: ");
                stringBuffer3.append(th2.getMessage());
                printStream2.println(stringBuffer3.toString());
                System.exit(1);
                return;
            }
        }
        if (z4) {
            PrintStream printStream3 = System.out;
            printStream3.println("Compile Query:");
            printStream3.println(opt);
            printStream3.println();
        }
        try {
            String strCompileQuery = XmlBeans.compileQuery(opt);
            File[] files = commandLine.getFiles();
            for (int i11 = 0; i11 < files.length; i11++) {
                if (z4) {
                    try {
                        FileInputStream fileInputStream2 = new FileInputStream(files[i11]);
                        while (true) {
                            int i12 = fileInputStream2.read();
                            if (i12 < 0) {
                                break;
                            } else {
                                System.out.write(i12);
                            }
                        }
                        fileInputStream2.close();
                        System.out.println();
                    } catch (Throwable th3) {
                        PrintStream printStream4 = System.err;
                        StringBuffer stringBuffer4 = new StringBuffer("Error parsing instance: ");
                        stringBuffer4.append(th3.getMessage());
                        printStream4.println(stringBuffer4.toString());
                        System.exit(1);
                        return;
                    }
                }
                XmlObject xmlObject = XmlObject.Factory.parse(files[i11]);
                if (z4) {
                    System.out.println("Executing Query...");
                    System.err.println();
                }
                try {
                    XmlObject[] xmlObjectArrExecQuery = xmlObject.execQuery(strCompileQuery);
                    if (z4) {
                        System.out.println("Query Result:");
                    }
                    XmlOptions xmlOptions = new XmlOptions();
                    xmlOptions.setSaveOuter();
                    if (z7) {
                        xmlOptions.setSavePrettyPrint();
                    }
                    for (XmlObject xmlObject2 : xmlObjectArrExecQuery) {
                        PrintStream printStream5 = System.out;
                        xmlObject2.save(printStream5, xmlOptions);
                        printStream5.println();
                    }
                } catch (Throwable th4) {
                    PrintStream printStream6 = System.err;
                    StringBuffer stringBuffer5 = new StringBuffer("Error executing query: ");
                    stringBuffer5.append(th4.getMessage());
                    printStream6.println(stringBuffer5.toString());
                    System.exit(1);
                    return;
                }
            }
        } catch (Exception e) {
            PrintStream printStream7 = System.err;
            StringBuffer stringBuffer6 = new StringBuffer("Error compiling query: ");
            stringBuffer6.append(e.getMessage());
            printStream7.println(stringBuffer6.toString());
            System.exit(1);
        }
    }

    public static void printUsage() {
        PrintStream printStream = System.out;
        W.j(printStream, "Run an XQuery against an XML instance", "Usage:", "xquery [-verbose] [-pretty] [-q <query> | -qf query.xq] [file.xml]*", " -q <query> to specify a query on the command-line");
        W.j(printStream, " -qf <query> to specify a file containing a query", " -pretty pretty-prints the results", " -license prints license information", " the query is run on each XML file specified");
        printStream.println("");
    }
}
