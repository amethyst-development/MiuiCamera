package org.apache.xmlbeans.impl.tool;

import A.W;
import java.io.File;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.SchemaTypeLoader;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;

/* JADX INFO: loaded from: classes7.dex */
public class InstanceValidator {
    public static void main(String[] strArr) throws Throwable {
        HashSet hashSet = new HashSet();
        hashSet.add("h");
        hashSet.add("help");
        hashSet.add("usage");
        hashSet.add("license");
        hashSet.add("version");
        hashSet.add("dl");
        hashSet.add("noupa");
        hashSet.add("nopvr");
        hashSet.add("partial");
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
                    return;
                }
                boolean z4 = commandLine.getOpt("dl") != null;
                boolean z7 = commandLine.getOpt("nopvr") != null;
                boolean z10 = commandLine.getOpt("noupa") != null;
                boolean z11 = commandLine.getOpt("partial") != null;
                File[] fileArrFilesEndingWith = commandLine.filesEndingWith(".xsd");
                File[] fileArrFilesEndingWith2 = commandLine.filesEndingWith(".xml");
                File[] fileArrFilesEndingWith3 = commandLine.filesEndingWith(".jar");
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < fileArrFilesEndingWith.length; i10++) {
                    try {
                        arrayList.add(XmlObject.Factory.parse(fileArrFilesEndingWith[i10], new XmlOptions().setLoadLineNumbers().setLoadMessageDigest()));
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
                if (z11) {
                    xmlOptions.put("COMPILE_PARTIAL_TYPESYSTEM");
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
                        System.out.println("Schema invalid:".concat(z11 ? " couldn't recover from errors" : ""));
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            System.out.println(it.next());
                        }
                        return;
                    }
                }
                if (z11 && !arrayList2.isEmpty()) {
                    System.out.println("Schema invalid: partial schema type system recovered");
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        System.out.println(it2.next());
                    }
                }
                if (schemaTypeLoaderTypeLoaderForResource == null) {
                    schemaTypeLoaderTypeLoaderForResource = XmlBeans.getContextTypeLoader();
                }
                for (int i11 = 0; i11 < fileArrFilesEndingWith2.length; i11++) {
                    try {
                        XmlObject xmlObject = schemaTypeLoaderTypeLoaderForResource.parse(fileArrFilesEndingWith2[i11], (SchemaType) null, new XmlOptions().setLoadLineNumbers(XmlOptions.LOAD_LINE_NUMBERS_END_ELEMENT));
                        ArrayList arrayList3 = new ArrayList();
                        if (xmlObject.schemaType() == XmlObject.type) {
                            PrintStream printStream3 = System.out;
                            StringBuffer stringBuffer3 = new StringBuffer();
                            stringBuffer3.append(fileArrFilesEndingWith2[i11]);
                            stringBuffer3.append(" NOT valid.  ");
                            printStream3.println(stringBuffer3.toString());
                            printStream3.println("  Document type not found.");
                        } else if (xmlObject.validate(new XmlOptions().setErrorListener(arrayList3))) {
                            PrintStream printStream4 = System.out;
                            StringBuffer stringBuffer4 = new StringBuffer();
                            stringBuffer4.append(fileArrFilesEndingWith2[i11]);
                            stringBuffer4.append(" valid.");
                            printStream4.println(stringBuffer4.toString());
                        } else {
                            PrintStream printStream5 = System.out;
                            StringBuffer stringBuffer5 = new StringBuffer();
                            stringBuffer5.append(fileArrFilesEndingWith2[i11]);
                            stringBuffer5.append(" NOT valid.");
                            printStream5.println(stringBuffer5.toString());
                            Iterator it3 = arrayList3.iterator();
                            while (it3.hasNext()) {
                                System.out.println(it3.next());
                            }
                        }
                    } catch (Exception e4) {
                        PrintStream printStream6 = System.err;
                        StringBuffer stringBuffer6 = new StringBuffer();
                        stringBuffer6.append(fileArrFilesEndingWith2[i11]);
                        stringBuffer6.append(" not loadable: ");
                        stringBuffer6.append(e4);
                        printStream6.println(stringBuffer6.toString());
                        e4.printStackTrace(printStream6);
                    }
                }
                return;
            }
        }
        printUsage();
        System.exit(0);
    }

    public static void printUsage() {
        PrintStream printStream = System.out;
        W.j(printStream, "Validates the specified instance against the specified schema.", "Contrast with the svalidate tool, which validates using a stream.", "Usage: validate [-dl] [-nopvr] [-noupa] [-license] schema.xsd instance.xml", "Options:");
        W.j(printStream, "    -dl - permit network downloads for imports and includes (default is off)", "    -noupa - do not enforce the unique particle attribution rule", "    -nopvr - do not enforce the particle valid (restriction) rule", "    -partial - allow partial schema type system");
        printStream.println("    -license - prints license information");
    }
}
