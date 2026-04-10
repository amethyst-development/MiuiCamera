package org.apache.xmlbeans.impl.tool;

import A.W;
import A3.H2;
import V1.A;
import java.io.File;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.SchemaTypeSystem;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.impl.common.QNameHelper;
import org.apache.xmlbeans.impl.common.Sax2Dom;
import org.apache.xmlbeans.impl.xb.xsdschema.SchemaDocument;

/* JADX INFO: loaded from: classes7.dex */
public class TypeHierarchyPrinter {
    public static void main(String[] strArr) throws Exception {
        HashSet hashSet = new HashSet();
        hashSet.add("h");
        hashSet.add("help");
        hashSet.add("usage");
        hashSet.add("license");
        hashSet.add("version");
        hashSet.add("noanon");
        hashSet.add("noupr");
        hashSet.add("noupa");
        hashSet.add("partial");
        CommandLine commandLine = new CommandLine(strArr, hashSet, Collections.EMPTY_SET);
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
        boolean z4 = commandLine.getOpt("noanon") != null;
        boolean z7 = commandLine.getOpt("nopvr") != null;
        boolean z10 = commandLine.getOpt("noupa") != null;
        boolean z11 = commandLine.getOpt("partial") != null;
        File[] fileArrFilesEndingWith = commandLine.filesEndingWith(".xsd");
        File[] fileArrFilesEndingWith2 = commandLine.filesEndingWith(".jar");
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < fileArrFilesEndingWith.length; i10++) {
            try {
                arrayList.add(SchemaDocument.Factory.parse(fileArrFilesEndingWith[i10], new XmlOptions().setLoadLineNumbers()));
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
        xmlOptions.setCompileDownloadUrls();
        if (z7) {
            xmlOptions.setCompileNoPvrRule();
        }
        if (z10) {
            xmlOptions.setCompileNoUpaRule();
        }
        if (z11) {
            xmlOptions.put("COMPILE_PARTIAL_TYPESYSTEM");
        }
        try {
            SchemaTypeSystem schemaTypeSystemCompileXsd = XmlBeans.compileXsd(xmlObjectArr, (fileArrFilesEndingWith2 == null || fileArrFilesEndingWith2.length <= 0) ? null : XmlBeans.typeLoaderForResource(XmlBeans.resourceLoaderForPath(fileArrFilesEndingWith2)), xmlOptions);
            if (z11 && !arrayList2.isEmpty()) {
                System.out.println("Schema invalid: partial schema type system recovered");
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    System.out.println(it.next());
                }
            }
            HashMap map = new HashMap();
            map.put("http://www.w3.org/XML/1998/namespace", "xml");
            map.put("http://www.w3.org/2001/XMLSchema", "xs");
            System.out.println("xmlns:xs=\"http://www.w3.org/2001/XMLSchema\"");
            HashMap map2 = new HashMap();
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(Arrays.asList(schemaTypeSystemCompileXsd.documentTypes()));
            arrayList3.addAll(Arrays.asList(schemaTypeSystemCompileXsd.attributeTypes()));
            arrayList3.addAll(Arrays.asList(schemaTypeSystemCompileXsd.globalTypes()));
            for (int i11 = 0; i11 < arrayList3.size(); i11++) {
                SchemaType schemaType = (SchemaType) arrayList3.get(i11);
                if (!z4) {
                    arrayList3.addAll(Arrays.asList(schemaType.getAnonymousTypes()));
                }
                if (!schemaType.isDocumentType() && !schemaType.isAttributeType() && schemaType != XmlObject.type) {
                    noteNamespace(map, schemaType);
                    Collection arrayList4 = (Collection) map2.get(schemaType.getBaseType());
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                        map2.put(schemaType.getBaseType(), arrayList4);
                        if (schemaType.getBaseType().isBuiltinType()) {
                            arrayList3.add(schemaType.getBaseType());
                        }
                    }
                    arrayList4.add(schemaType);
                }
            }
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(XmlObject.type);
            StringBuffer stringBuffer3 = new StringBuffer();
            while (!arrayList5.isEmpty()) {
                SchemaType schemaType2 = (SchemaType) arrayList5.remove(arrayList5.size() - 1);
                if (schemaType2 == null) {
                    stringBuffer3.setLength(Math.max(0, stringBuffer3.length() - 2));
                } else {
                    PrintStream printStream3 = System.out;
                    StringBuffer stringBuffer4 = new StringBuffer();
                    stringBuffer4.append((Object) stringBuffer3);
                    stringBuffer4.append("+-");
                    stringBuffer4.append(QNameHelper.readable(schemaType2, map));
                    stringBuffer4.append(notes(schemaType2));
                    printStream3.println(stringBuffer4.toString());
                    Collection collection = (Collection) map2.get(schemaType2);
                    if (collection != null && collection.size() > 0) {
                        stringBuffer3.append((arrayList5.size() == 0 || H2.f(1, arrayList5) == null) ? "  " : "| ");
                        arrayList5.add(null);
                        arrayList5.addAll(collection);
                    }
                }
            }
        } catch (XmlException e2) {
            System.out.println("Schema invalid:".concat(z11 ? " couldn't recover from errors" : ""));
            if (arrayList2.isEmpty()) {
                System.out.println(e2.getMessage());
                return;
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                System.out.println(it2.next());
            }
        }
    }

    private static void noteNamespace(Map map, SchemaType schemaType) {
        String strNamespace = QNameHelper.namespace(schemaType);
        if (strNamespace.equals("") || map.containsKey(strNamespace)) {
            return;
        }
        String strSuggestPrefix = QNameHelper.suggestPrefix(strNamespace);
        int i10 = 0;
        String string = strSuggestPrefix;
        while (map.containsValue(string)) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(strSuggestPrefix);
            stringBuffer.append(i10);
            string = stringBuffer.toString();
            i10++;
        }
        map.put(strNamespace, string);
        System.out.println(A.f(Sax2Dom.XMLNS_STRING, string, "=\"", strNamespace, "\""));
    }

    private static String notes(SchemaType schemaType) {
        if (schemaType.isBuiltinType()) {
            return " (builtin)";
        }
        if (schemaType.isSimpleType()) {
            int simpleVariety = schemaType.getSimpleVariety();
            return simpleVariety != 2 ? simpleVariety != 3 ? schemaType.getEnumerationValues() != null ? " (enumeration)" : "" : " (list)" : " (union)";
        }
        int contentType = schemaType.getContentType();
        return contentType != 2 ? contentType != 4 ? "" : " (mixed)" : " (complex)";
    }

    public static void printUsage() {
        PrintStream printStream = System.out;
        W.j(printStream, "Prints the inheritance hierarchy of types defined in a schema.\n", "Usage: xsdtree [-noanon] [-nopvr] [-noupa] [-partial] [-license] schemafile.xsd*", "    -noanon - Don't include anonymous types in the tree.", "    -noupa - do not enforce the unique particle attribution rule");
        printStream.println("    -nopvr - do not enforce the particle valid (restriction) rule");
        printStream.println("    -partial - Print only part of the hierarchy.");
        printStream.println("    -license - prints license information");
        printStream.println("    schemafile.xsd - File containing the schema for which to print a tree.");
        printStream.println();
    }
}
