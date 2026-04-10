package org.apache.xmlbeans.impl.inst2xsd;

import A.W;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.io.Reader;
import java.util.ArrayList;
import java.util.HashSet;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.SchemaTypeLoader;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlError;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.impl.inst2xsd.util.TypeSystemHolder;
import org.apache.xmlbeans.impl.tool.CommandLine;
import org.apache.xmlbeans.impl.xb.xsdschema.SchemaDocument;

/* JADX INFO: loaded from: classes7.dex */
public class Inst2Xsd {
    private Inst2Xsd() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static SchemaDocument[] inst2xsd(Reader[] readerArr, Inst2XsdOptions inst2XsdOptions) throws XmlException, IOException {
        XmlObject[] xmlObjectArr = new XmlObject[readerArr.length];
        for (int i10 = 0; i10 < readerArr.length; i10++) {
            xmlObjectArr[i10] = XmlObject.Factory.parse(readerArr[i10]);
        }
        return inst2xsd(xmlObjectArr, inst2XsdOptions);
    }

    public static void main(String[] strArr) throws Throwable {
        if (strArr == null || strArr.length == 0) {
            printHelp();
            System.exit(0);
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add("h");
        hashSet.add("help");
        hashSet.add("usage");
        hashSet.add("license");
        hashSet.add("version");
        hashSet.add("verbose");
        hashSet.add("validate");
        HashSet hashSet2 = new HashSet();
        hashSet2.add("design");
        hashSet2.add("simple-content-types");
        hashSet2.add("enumerations");
        hashSet2.add("outDir");
        hashSet2.add("outPrefix");
        CommandLine commandLine = new CommandLine(strArr, hashSet, hashSet2);
        Inst2XsdOptions inst2XsdOptions = new Inst2XsdOptions();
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
        if (commandLine.getOpt("h") != null || commandLine.getOpt("help") != null || commandLine.getOpt("usage") != null) {
            printHelp();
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
            printHelp();
            System.exit(0);
            return;
        }
        String opt = commandLine.getOpt("design");
        if (opt != null) {
            if (opt.equals("vb")) {
                inst2XsdOptions.setDesign(3);
            } else if (opt.equals("rd")) {
                inst2XsdOptions.setDesign(1);
            } else {
                if (!opt.equals("ss")) {
                    printHelp();
                    System.exit(0);
                    return;
                }
                inst2XsdOptions.setDesign(2);
            }
        }
        String opt2 = commandLine.getOpt("simple-content-types");
        if (opt2 != null) {
            if (opt2.equals("smart")) {
                inst2XsdOptions.setSimpleContentTypes(1);
            } else {
                if (!opt2.equals(TypedValues.Custom.S_STRING)) {
                    printHelp();
                    System.exit(0);
                    return;
                }
                inst2XsdOptions.setSimpleContentTypes(2);
            }
        }
        String opt3 = commandLine.getOpt("enumerations");
        if (opt3 != null) {
            if (opt3.equals("never")) {
                inst2XsdOptions.setUseEnumerations(1);
            } else {
                try {
                    inst2XsdOptions.setUseEnumerations(Integer.parseInt(opt3));
                } catch (NumberFormatException unused) {
                    printHelp();
                    System.exit(0);
                    return;
                }
            }
        }
        File file = new File(commandLine.getOpt("outDir") == null ? "." : commandLine.getOpt("outDir"));
        String opt4 = commandLine.getOpt("outPrefix");
        if (opt4 == null) {
            opt4 = "schema";
        }
        inst2XsdOptions.setVerbose(commandLine.getOpt("verbose") != null);
        boolean z4 = commandLine.getOpt("validate") != null;
        File[] fileArrFilesEndingWith = commandLine.filesEndingWith(".xml");
        int length = fileArrFilesEndingWith.length;
        XmlObject[] xmlObjectArr = new XmlObject[length];
        if (length == 0) {
            printHelp();
            System.exit(0);
            return;
        }
        for (int i10 = 0; i10 < fileArrFilesEndingWith.length; i10++) {
            try {
                xmlObjectArr[i10] = XmlObject.Factory.parse(fileArrFilesEndingWith[i10]);
            } catch (IOException e) {
                PrintStream printStream2 = System.err;
                StringBuffer stringBuffer2 = new StringBuffer("Could not read file: '");
                stringBuffer2.append(fileArrFilesEndingWith[i10].getName());
                stringBuffer2.append("'. ");
                stringBuffer2.append(e.getMessage());
                printStream2.println(stringBuffer2.toString());
                return;
            } catch (XmlException e2) {
                PrintStream printStream3 = System.err;
                StringBuffer stringBuffer3 = new StringBuffer("Invalid xml file: '");
                stringBuffer3.append(fileArrFilesEndingWith[i10].getName());
                stringBuffer3.append("'. ");
                stringBuffer3.append(e2.getMessage());
                printStream3.println(stringBuffer3.toString());
                return;
            }
        }
        SchemaDocument[] schemaDocumentArrInst2xsd = inst2xsd(xmlObjectArr, inst2XsdOptions);
        for (int i11 = 0; i11 < schemaDocumentArrInst2xsd.length; i11++) {
            try {
                SchemaDocument schemaDocument = schemaDocumentArrInst2xsd[i11];
                if (inst2XsdOptions.isVerbose()) {
                    PrintStream printStream4 = System.out;
                    StringBuffer stringBuffer4 = new StringBuffer();
                    stringBuffer4.append("----------------------\n\n");
                    stringBuffer4.append(schemaDocument);
                    printStream4.println(stringBuffer4.toString());
                }
                StringBuffer stringBuffer5 = new StringBuffer();
                stringBuffer5.append(opt4);
                stringBuffer5.append(i11);
                stringBuffer5.append(".xsd");
                schemaDocument.save(new File(file, stringBuffer5.toString()), new XmlOptions().setSavePrettyPrint());
            } catch (IOException e4) {
                PrintStream printStream5 = System.err;
                StringBuffer stringBuffer6 = new StringBuffer("Could not write file: '");
                stringBuffer6.append(file);
                stringBuffer6.append(File.pathSeparator);
                stringBuffer6.append(opt4);
                stringBuffer6.append(i11);
                stringBuffer6.append(".xsd'. ");
                stringBuffer6.append(e4.getMessage());
                printStream5.println(stringBuffer6.toString());
                return;
            }
        }
        if (z4) {
            validateInstances(schemaDocumentArrInst2xsd, xmlObjectArr);
        }
    }

    private static void printHelp() {
        PrintStream printStream = System.out;
        W.j(printStream, "Generates XMLSchema from instance xml documents.", "Usage: inst2xsd [opts] [instance.xml]*", "Options include:", "    -design [rd|ss|vb] - XMLSchema design type");
        W.j(printStream, "             rd  - Russian Doll Design - local elements and local types", "             ss  - Salami Slice Design - global elements and local types", "             vb  - Venetian Blind Design (default) - local elements and global complex types", "    -simple-content-types [smart|string] - Simple content types detection (leaf text). Smart is the default");
        W.j(printStream, "    -enumerations [never|NUMBER] - Use enumerations. Default value is 10.", "    -outDir [dir] - Directory for output files. Default is '.'", "    -outPrefix [file_name_prefix] - Prefix for output file names. Default is 'schema'", "    -validate - Validates input instances agaist generated schemas.");
        printStream.println("    -verbose - print more informational messages");
        printStream.println("    -license - print license information");
        printStream.println("    -help - help imformation");
    }

    private static boolean validateInstances(SchemaDocument[] schemaDocumentArr, XmlObject[] xmlObjectArr) {
        XmlObject xmlObject;
        ArrayList<XmlError> arrayList;
        ArrayList<XmlError> arrayList2 = new ArrayList();
        XmlOptions xmlOptions = new XmlOptions();
        xmlOptions.setErrorListener(arrayList2);
        try {
            SchemaTypeLoader schemaTypeLoaderLoadXsd = XmlBeans.loadXsd(schemaDocumentArr, xmlOptions);
            System.out.println("\n-------------------");
            boolean z4 = true;
            for (int i10 = 0; i10 < xmlObjectArr.length; i10++) {
                try {
                    xmlObject = schemaTypeLoaderLoadXsd.parse(xmlObjectArr[i10].newXMLStreamReader(), (SchemaType) null, new XmlOptions().setLoadLineNumbers());
                    arrayList = new ArrayList();
                } catch (XmlException e) {
                    PrintStream printStream = System.out;
                    StringBuffer stringBuffer = new StringBuffer("Error:\n");
                    stringBuffer.append(xmlObjectArr[i10].documentProperties().getSourceName());
                    stringBuffer.append(" not loadable: ");
                    stringBuffer.append(e);
                    printStream.println(stringBuffer.toString());
                    e.printStackTrace(printStream);
                }
                if (xmlObject.schemaType() == XmlObject.type) {
                    PrintStream printStream2 = System.out;
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append(xmlObjectArr[i10].documentProperties().getSourceName());
                    stringBuffer2.append(" NOT valid.  ");
                    printStream2.println(stringBuffer2.toString());
                    printStream2.println("  Document type not found.");
                } else if (xmlObject.validate(new XmlOptions().setErrorListener(arrayList))) {
                    PrintStream printStream3 = System.out;
                    StringBuffer stringBuffer3 = new StringBuffer("Instance[");
                    stringBuffer3.append(i10);
                    stringBuffer3.append("] valid - ");
                    stringBuffer3.append(xmlObjectArr[i10].documentProperties().getSourceName());
                    printStream3.println(stringBuffer3.toString());
                } else {
                    PrintStream printStream4 = System.out;
                    StringBuffer stringBuffer4 = new StringBuffer("Instance[");
                    stringBuffer4.append(i10);
                    stringBuffer4.append("] NOT valid - ");
                    stringBuffer4.append(xmlObjectArr[i10].documentProperties().getSourceName());
                    printStream4.println(stringBuffer4.toString());
                    for (XmlError xmlError : arrayList) {
                        PrintStream printStream5 = System.out;
                        StringBuffer stringBuffer5 = new StringBuffer();
                        stringBuffer5.append(xmlError.getLine());
                        stringBuffer5.append(":");
                        stringBuffer5.append(xmlError.getColumn());
                        stringBuffer5.append(" ");
                        stringBuffer5.append(xmlError.getMessage());
                        printStream5.println(stringBuffer5.toString());
                    }
                }
                z4 = false;
            }
            return z4;
        } catch (Exception e2) {
            if (arrayList2.isEmpty() || !(e2 instanceof XmlException)) {
                e2.printStackTrace(System.out);
            }
            System.out.println("\n-------------------\n\nInvalid schemas.");
            for (XmlError xmlError2 : arrayList2) {
                PrintStream printStream6 = System.out;
                StringBuffer stringBuffer6 = new StringBuffer();
                stringBuffer6.append(xmlError2.getLine());
                stringBuffer6.append(":");
                stringBuffer6.append(xmlError2.getColumn());
                stringBuffer6.append(" ");
                stringBuffer6.append(xmlError2.getMessage());
                printStream6.println(stringBuffer6.toString());
            }
            return false;
        }
    }

    public static SchemaDocument[] inst2xsd(XmlObject[] xmlObjectArr, Inst2XsdOptions inst2XsdOptions) {
        XsdGenStrategy russianDollStrategy;
        if (inst2XsdOptions == null) {
            inst2XsdOptions = new Inst2XsdOptions();
        }
        TypeSystemHolder typeSystemHolder = new TypeSystemHolder();
        int design = inst2XsdOptions.getDesign();
        if (design == 1) {
            russianDollStrategy = new RussianDollStrategy();
        } else if (design == 2) {
            russianDollStrategy = new SalamiSliceStrategy();
        } else if (design == 3) {
            russianDollStrategy = new VenetianBlindStrategy();
        } else {
            throw new IllegalArgumentException("Unknown design.");
        }
        russianDollStrategy.processDoc(xmlObjectArr, inst2XsdOptions, typeSystemHolder);
        if (inst2XsdOptions.isVerbose()) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer("typeSystemHolder.toString(): ");
            stringBuffer.append(typeSystemHolder);
            printStream.println(stringBuffer.toString());
        }
        return typeSystemHolder.getSchemaDocuments();
    }
}
