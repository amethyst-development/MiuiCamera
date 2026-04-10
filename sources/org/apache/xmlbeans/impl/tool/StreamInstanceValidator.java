package org.apache.xmlbeans.impl.tool;

import A.W;
import java.io.File;
import java.io.FileInputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import javax.xml.stream.Location;
import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaTypeLoader;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlError;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.impl.validator.ValidatingXMLStreamReader;

/* JADX INFO: loaded from: classes7.dex */
public class StreamInstanceValidator {
    private static final XMLInputFactory XML_INPUT_FACTORY = XMLInputFactory.newInstance();

    public static void main(String[] strArr) throws Throwable {
        HashSet hashSet = new HashSet();
        hashSet.add("h");
        hashSet.add("help");
        hashSet.add("usage");
        hashSet.add("license");
        hashSet.add("version");
        hashSet.add("dl");
        hashSet.add("noupr");
        hashSet.add("noupa");
        CommandLine commandLine = new CommandLine(strArr, hashSet, Collections.EMPTY_SET);
        if (commandLine.getOpt("h") == null && commandLine.getOpt("help") == null && commandLine.getOpt("usage") == null) {
            if (strArr.length >= 1) {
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
                boolean z4 = commandLine.getOpt("dl") != null;
                boolean z7 = commandLine.getOpt("nopvr") != null;
                boolean z10 = commandLine.getOpt("noupa") != null;
                File[] fileArrFilesEndingWith = commandLine.filesEndingWith(".xsd");
                File[] fileArrFilesEndingWith2 = commandLine.filesEndingWith(".xml");
                File[] fileArrFilesEndingWith3 = commandLine.filesEndingWith(".jar");
                ArrayList arrayList = new ArrayList();
                XmlOptions loadLineNumbers = new XmlOptions().setLoadLineNumbers();
                for (int i10 = 0; i10 < fileArrFilesEndingWith.length; i10++) {
                    try {
                        arrayList.add(XmlObject.Factory.parse(fileArrFilesEndingWith[i10], loadLineNumbers.setLoadMessageDigest()));
                    } catch (Exception e) {
                        PrintStream printStream2 = System.err;
                        StringBuffer stringBuffer2 = new StringBuffer();
                        stringBuffer2.append(fileArrFilesEndingWith[i10]);
                        stringBuffer2.append(" not loadable: ");
                        stringBuffer2.append(e);
                        printStream2.println(stringBuffer2.toString());
                    }
                }
                XmlObject[] xmlObjectArr = (XmlObject[]) arrayList.toArray(new XmlObject[0]);
                ArrayList arrayList2 = new ArrayList();
                XmlOptions xmlOptions = new XmlOptions();
                xmlOptions.setErrorListener(arrayList2);
                if (z4) {
                    xmlOptions.setCompileDownloadUrls();
                }
                if (z7) {
                    xmlOptions.setCompileNoPvrRule();
                }
                if (z10) {
                    xmlOptions.setCompileNoUpaRule();
                }
                SchemaTypeLoader schemaTypeLoaderTypeLoaderForResource = (fileArrFilesEndingWith3 == null || fileArrFilesEndingWith3.length <= 0) ? null : XmlBeans.typeLoaderForResource(XmlBeans.resourceLoaderForPath(fileArrFilesEndingWith3));
                if (xmlObjectArr != null) {
                    try {
                        if (xmlObjectArr.length > 0) {
                            schemaTypeLoaderTypeLoaderForResource = XmlBeans.compileXsd(xmlObjectArr, schemaTypeLoaderTypeLoaderForResource, xmlOptions);
                        }
                    } catch (Exception e2) {
                        if (arrayList2.isEmpty() || !(e2 instanceof XmlException)) {
                            e2.printStackTrace(System.err);
                        }
                        System.out.println("Schema invalid");
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            System.out.println(it.next());
                        }
                        return;
                    }
                }
                validateFiles(fileArrFilesEndingWith2, schemaTypeLoaderTypeLoaderForResource, loadLineNumbers);
                return;
            }
        }
        printUsage();
        System.exit(0);
    }

    public static void printUsage() {
        PrintStream printStream = System.out;
        W.j(printStream, "Validates the specified instance against the specified schema.", "A streaming validation useful for validating very large instance ", "documents with less memory. Contrast with the validate tool.", "Usage: svalidate [-dl] [-nopvr] [-noupa] [-license] schema.xsd instance.xml");
        W.j(printStream, "Options:", "    -dl - permit network downloads for imports and includes (default is off)", "    -noupa - do not enforce the unique particle attribution rule", "    -nopvr - do not enforce the particle valid (restriction) rule");
        printStream.println("    -license - prints license information");
    }

    private static String stringFromError(XmlError xmlError, String str) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(XmlError.severityAsString(xmlError.getSeverity()));
        stringBuffer.append(": ");
        stringBuffer.append(str);
        stringBuffer.append(":");
        stringBuffer.append(xmlError.getLine());
        stringBuffer.append(":");
        stringBuffer.append(xmlError.getColumn());
        stringBuffer.append(" ");
        stringBuffer.append(xmlError.getMessage());
        stringBuffer.append(" ");
        return stringBuffer.toString();
    }

    public static void validateFiles(File[] fileArr, SchemaTypeLoader schemaTypeLoader, XmlOptions xmlOptions) {
        FileInputStream fileInputStream;
        XMLStreamReader xMLStreamReaderCreateXMLStreamReader;
        long jCurrentTimeMillis;
        ValidatingXMLStreamReader validatingXMLStreamReader = new ValidatingXMLStreamReader();
        ArrayList arrayList = new ArrayList();
        for (File file : fileArr) {
            String path = file.getPath();
            arrayList.clear();
            long jCurrentTimeMillis2 = 0;
            try {
                try {
                    fileInputStream = new FileInputStream(file);
                    xMLStreamReaderCreateXMLStreamReader = XML_INPUT_FACTORY.createXMLStreamReader(path, fileInputStream);
                    while (!xMLStreamReaderCreateXMLStreamReader.isStartElement()) {
                        xMLStreamReaderCreateXMLStreamReader.next();
                    }
                    jCurrentTimeMillis = System.currentTimeMillis();
                } catch (XMLStreamException e) {
                    e = e;
                }
                try {
                    validatingXMLStreamReader.init(xMLStreamReaderCreateXMLStreamReader, true, null, schemaTypeLoader, xmlOptions, arrayList);
                    while (validatingXMLStreamReader.hasNext()) {
                        validatingXMLStreamReader.next();
                    }
                    jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    validatingXMLStreamReader.close();
                    fileInputStream.close();
                } catch (XMLStreamException e2) {
                    e = e2;
                    jCurrentTimeMillis2 = jCurrentTimeMillis;
                    Location location = e.getLocation();
                    arrayList.add(XmlError.forLocation(e.getMessage(), path, location.getLineNumber(), location.getColumnNumber(), location.getCharacterOffset()));
                }
                if (arrayList.isEmpty()) {
                    PrintStream printStream = System.out;
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append(file);
                    stringBuffer.append(" valid. (");
                    stringBuffer.append(jCurrentTimeMillis2);
                    stringBuffer.append(" ms)");
                    printStream.println(stringBuffer.toString());
                } else {
                    PrintStream printStream2 = System.out;
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append(file);
                    stringBuffer2.append(" NOT valid (");
                    stringBuffer2.append(jCurrentTimeMillis2);
                    stringBuffer2.append(" ms):");
                    printStream2.println(stringBuffer2.toString());
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        System.out.println(stringFromError((XmlError) it.next(), path));
                    }
                }
            } catch (Exception e4) {
                PrintStream printStream3 = System.err;
                StringBuffer stringBuffer3 = new StringBuffer("error for file: ");
                stringBuffer3.append(file);
                stringBuffer3.append(": ");
                stringBuffer3.append(e4);
                printStream3.println(stringBuffer3.toString());
                e4.printStackTrace(printStream3);
            }
        }
    }
}
