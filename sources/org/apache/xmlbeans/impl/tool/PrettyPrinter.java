package org.apache.xmlbeans.impl.tool;

import A.W;
import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.io.StringWriter;
import java.util.Collections;
import java.util.HashSet;
import javax.xml.transform.OutputKeys;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;

/* JADX INFO: loaded from: classes7.dex */
public class PrettyPrinter {
    private static final int DEFAULT_INDENT = 2;

    public static String indent(String str) throws XmlException, IOException {
        StringWriter stringWriter = new StringWriter();
        XmlObject.Factory.parse(str, new XmlOptions().setLoadLineNumbers()).save(stringWriter, new XmlOptions().setSavePrettyPrint().setSavePrettyPrintIndent(2));
        stringWriter.close();
        return stringWriter.getBuffer().toString();
    }

    public static void main(String[] strArr) throws Throwable {
        HashSet hashSet = new HashSet();
        hashSet.add("h");
        hashSet.add("help");
        hashSet.add("usage");
        hashSet.add("license");
        hashSet.add("version");
        CommandLine commandLine = new CommandLine(strArr, hashSet, Collections.singleton(OutputKeys.INDENT));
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
            return;
        }
        String opt = commandLine.getOpt(OutputKeys.INDENT);
        int i10 = opt == null ? 2 : Integer.parseInt(opt);
        File[] files = commandLine.getFiles();
        for (int i11 = 0; i11 < files.length; i11++) {
            try {
                try {
                    XmlObject.Factory.parse(files[i11], new XmlOptions().setLoadLineNumbers()).save(System.out, new XmlOptions().setSavePrettyPrint().setSavePrettyPrintIndent(i10));
                } catch (IOException e) {
                    PrintStream printStream2 = System.err;
                    StringBuffer stringBuffer2 = new StringBuffer("Unable to pretty print ");
                    stringBuffer2.append(files[i11]);
                    stringBuffer2.append(": ");
                    stringBuffer2.append(e.getMessage());
                    printStream2.println(stringBuffer2.toString());
                }
            } catch (Exception e2) {
                PrintStream printStream3 = System.err;
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append(files[i11]);
                stringBuffer3.append(" not loadable: ");
                stringBuffer3.append(e2.getMessage());
                printStream3.println(stringBuffer3.toString());
            }
        }
    }

    public static void printUsage() {
        PrintStream printStream = System.out;
        W.j(printStream, "Pretty prints XML files.", "Usage: xpretty [switches] file.xml", "Switches:", "    -indent #   use the given indent");
        printStream.println("    -license prints license information");
    }
}
