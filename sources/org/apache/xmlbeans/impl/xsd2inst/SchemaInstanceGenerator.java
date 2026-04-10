package org.apache.xmlbeans.impl.xsd2inst;

import A.W;
import V1.A;
import java.io.File;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.SchemaTypeSystem;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.impl.tool.CommandLine;

/* JADX INFO: loaded from: classes7.dex */
public class SchemaInstanceGenerator {
    public static void main(String[] strArr) throws Throwable {
        SchemaTypeSystem schemaTypeSystemCompileXsd;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        hashSet.add("h");
        hashSet.add("help");
        hashSet.add("usage");
        hashSet.add("license");
        A.k(hashSet, "version", "dl", "noupa", "nopvr");
        hashSet.add("partial");
        hashSet2.add("name");
        CommandLine commandLine = new CommandLine(strArr, hashSet, hashSet2);
        if (commandLine.getOpt("h") != null || commandLine.getOpt("help") != null || commandLine.getOpt("usage") != null) {
            printUsage();
            return;
        }
        String[] badOpts = commandLine.getBadOpts();
        int i10 = 0;
        if (badOpts.length > 0) {
            while (i10 < badOpts.length) {
                PrintStream printStream = System.out;
                StringBuffer stringBuffer = new StringBuffer("Unrecognized option: ");
                stringBuffer.append(badOpts[i10]);
                printStream.println(stringBuffer.toString());
                i10++;
            }
            printUsage();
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
        boolean z4 = commandLine.getOpt("dl") != null;
        boolean z7 = commandLine.getOpt("nopvr") != null;
        boolean z10 = commandLine.getOpt("noupa") != null;
        File[] fileArrFilesEndingWith = commandLine.filesEndingWith(".xsd");
        String opt = commandLine.getOpt("name");
        if (opt == null) {
            System.out.println("Required option \"-name\" must be present");
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < fileArrFilesEndingWith.length; i11++) {
            try {
                arrayList.add(XmlObject.Factory.parse(fileArrFilesEndingWith[i11], new XmlOptions().setLoadLineNumbers().setLoadMessageDigest()));
            } catch (Exception e) {
                PrintStream printStream2 = System.err;
                StringBuffer stringBuffer2 = new StringBuffer("Can not load schema file: ");
                stringBuffer2.append(fileArrFilesEndingWith[i11]);
                stringBuffer2.append(": ");
                printStream2.println(stringBuffer2.toString());
                e.printStackTrace();
            }
        }
        XmlObject[] xmlObjectArr = (XmlObject[]) arrayList.toArray(new XmlObject[arrayList.size()]);
        SchemaType schemaType = null;
        if (xmlObjectArr.length > 0) {
            ArrayList arrayList2 = new ArrayList();
            XmlOptions xmlOptions = new XmlOptions();
            if (z4) {
                xmlOptions.setCompileDownloadUrls();
            }
            if (z7) {
                xmlOptions.setCompileNoPvrRule();
            }
            if (z10) {
                xmlOptions.setCompileNoUpaRule();
            }
            try {
                schemaTypeSystemCompileXsd = XmlBeans.compileXsd(xmlObjectArr, XmlBeans.getBuiltinTypeSystem(), xmlOptions);
            } catch (Exception e2) {
                if (arrayList2.isEmpty() || !(e2 instanceof XmlException)) {
                    e2.printStackTrace();
                }
                System.out.println("Schema compilation errors: ");
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    System.out.println(it.next());
                }
                schemaTypeSystemCompileXsd = null;
            }
        } else {
            schemaTypeSystemCompileXsd = null;
        }
        if (schemaTypeSystemCompileXsd == null) {
            System.out.println("No Schemas to process.");
            return;
        }
        SchemaType[] schemaTypeArrDocumentTypes = schemaTypeSystemCompileXsd.documentTypes();
        while (true) {
            if (i10 >= schemaTypeArrDocumentTypes.length) {
                break;
            }
            if (opt.equals(schemaTypeArrDocumentTypes[i10].getDocumentElementName().getLocalPart())) {
                schemaType = schemaTypeArrDocumentTypes[i10];
                break;
            }
            i10++;
        }
        if (schemaType != null) {
            System.out.println(SampleXmlUtil.createSampleForType(schemaType));
            return;
        }
        PrintStream printStream3 = System.out;
        StringBuffer stringBuffer3 = new StringBuffer("Could not find a global element with name \"");
        stringBuffer3.append(opt);
        stringBuffer3.append("\"");
        printStream3.println(stringBuffer3.toString());
    }

    public static void printUsage() {
        PrintStream printStream = System.out;
        W.j(printStream, "Generates a document based on the given Schema file", "having the given element as root.", "The tool makes reasonable attempts to create a valid document,", "but this is not always possible since, for example, ");
        W.j(printStream, "there are schemas for which no valid instance document ", "can be produced.", "Usage: xsd2inst [flags] schema.xsd -name element_name", "Flags:");
        W.j(printStream, "    -name    the name of the root element", "    -dl      enable network downloads for imports and includes", "    -nopvr   disable particle valid (restriction) rule", "    -noupa   diable unique particle attributeion rule");
        printStream.println("    -license prints license information");
    }
}
