package org.apache.xmlbeans.impl.tool;

import A.C0594m2;
import A.W;
import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.impl.xb.xsdschema.FormChoice;
import org.apache.xmlbeans.impl.xb.xsdschema.IncludeDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.NamedAttributeGroup;
import org.apache.xmlbeans.impl.xb.xsdschema.NamedGroup;
import org.apache.xmlbeans.impl.xb.xsdschema.SchemaDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.TopLevelAttribute;
import org.apache.xmlbeans.impl.xb.xsdschema.TopLevelComplexType;
import org.apache.xmlbeans.impl.xb.xsdschema.TopLevelElement;
import org.apache.xmlbeans.impl.xb.xsdschema.TopLevelSimpleType;

/* JADX INFO: loaded from: classes7.dex */
public class FactorImports {
    private static URI commonAncestor(URI uri, URI uri2) {
        String string = uri.toString();
        String string2 = uri2.toString();
        int length = string.length();
        if (string2.length() < length) {
            length = string2.length();
        }
        int i10 = 0;
        while (i10 < length && string.charAt(i10) == string2.charAt(i10)) {
            i10++;
        }
        int iLastIndexOf = i10 - 1;
        if (iLastIndexOf >= 0) {
            iLastIndexOf = string.lastIndexOf(47, iLastIndexOf);
        }
        if (iLastIndexOf < 0) {
            return null;
        }
        try {
            return new URI(string.substring(0, iLastIndexOf));
        } catch (URISyntaxException unused) {
            return null;
        }
    }

    private static File commonFileFor(String str, String str2, int i10, File file) {
        if (i10 > 0) {
            int iLastIndexOf = str.lastIndexOf(46);
            if (iLastIndexOf < 0) {
                iLastIndexOf = str.length();
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str.substring(0, iLastIndexOf));
            stringBuffer.append(i10);
            stringBuffer.append(str.substring(iLastIndexOf));
            str = stringBuffer.toString();
        }
        return new File(file, str);
    }

    private static boolean isDuplicate(String str, String str2, Set set) {
        if (str == null) {
            return false;
        }
        return set.contains(new QName(str2, str));
    }

    private static boolean isFirstDuplicate(String str, String str2, Set set, Set set2) {
        if (str == null) {
            return false;
        }
        QName qName = new QName(str2, str);
        if (!set2.contains(qName) || !set.contains(qName)) {
            return false;
        }
        set.remove(qName);
        return true;
    }

    public static void main(String[] strArr) throws Exception {
        File file;
        HashMap map;
        HashMap map2;
        HashSet hashSet;
        HashSet hashSet2;
        File file2;
        Iterator it;
        int i10;
        String str;
        HashMap map3;
        HashSet hashSet3;
        SchemaDocument schemaDocument;
        HashSet hashSet4;
        String targetNamespace;
        String str2 = "warning: ";
        HashSet hashSet5 = new HashSet();
        hashSet5.add("h");
        hashSet5.add("help");
        hashSet5.add("usage");
        hashSet5.add("license");
        hashSet5.add("version");
        String str3 = "out";
        CommandLine commandLine = new CommandLine(strArr, hashSet5, Arrays.asList("import", "out"));
        if (commandLine.getOpt("h") != null || commandLine.getOpt("help") != null || commandLine.getOpt("usage") != null || strArr.length < 1) {
            printUsage();
            System.exit(0);
            return;
        }
        String[] badOpts = commandLine.getBadOpts();
        if (badOpts.length > 0) {
            for (String str4 : badOpts) {
                PrintStream printStream = System.out;
                StringBuffer stringBuffer = new StringBuffer("Unrecognized option: ");
                stringBuffer.append(str4);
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
        String[] strArrArgs = commandLine.args();
        if (strArrArgs.length != 1) {
            System.exit(0);
            return;
        }
        String opt = commandLine.getOpt("import");
        if (opt == null) {
            opt = "common.xsd";
        }
        String opt2 = commandLine.getOpt("out");
        if (opt2 == null) {
            System.out.println("Using output directory 'out'");
        } else {
            str3 = opt2;
        }
        File file3 = new File(str3);
        File file4 = new File(strArrArgs[0]);
        File[] files = commandLine.getFiles();
        HashMap map4 = new HashMap();
        HashSet hashSet6 = new HashSet();
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        HashSet hashSet10 = new HashSet();
        HashSet hashSet11 = new HashSet();
        HashSet hashSet12 = new HashSet();
        HashSet hashSet13 = new HashSet();
        HashSet hashSet14 = new HashSet();
        File file5 = file4;
        HashSet hashSet15 = new HashSet();
        String str5 = opt;
        HashSet hashSet16 = new HashSet();
        int i11 = 0;
        while (i11 < files.length) {
            try {
                try {
                    schemaDocument = SchemaDocument.Factory.parse(files[i11]);
                    hashSet4 = hashSet15;
                    try {
                        map4.put(schemaDocument, files[i11]);
                        if (schemaDocument.getSchema().sizeOfImportArray() > 0 || schemaDocument.getSchema().sizeOfIncludeArray() > 0) {
                            PrintStream printStream2 = System.out;
                            map3 = map4;
                            try {
                                StringBuffer stringBuffer2 = new StringBuffer();
                                stringBuffer2.append(str2);
                                str = str2;
                                stringBuffer2.append(files[i11]);
                                stringBuffer2.append(" contains imports or includes that are being ignored.");
                                printStream2.println(stringBuffer2.toString());
                            } catch (XmlException e) {
                                e = e;
                                str = str2;
                                i10 = i11;
                                hashSet3 = hashSet4;
                                PrintStream printStream3 = System.out;
                                StringBuffer stringBuffer3 = new StringBuffer(str);
                                stringBuffer3.append(files[i10]);
                                stringBuffer3.append(" is not a schema file - ");
                                stringBuffer3.append(e.getError().toString());
                                printStream3.println(stringBuffer3.toString());
                                i11 = i10 + 1;
                                hashSet15 = hashSet3;
                                map4 = map3;
                                str2 = str;
                            }
                        } else {
                            str = str2;
                            map3 = map4;
                        }
                        targetNamespace = schemaDocument.getSchema().getTargetNamespace();
                        if (targetNamespace == null) {
                            targetNamespace = "";
                        }
                    } catch (XmlException e2) {
                        e = e2;
                        str = str2;
                        i10 = i11;
                        map3 = map4;
                    }
                } catch (XmlException e4) {
                    e = e4;
                    str = str2;
                    i10 = i11;
                    map3 = map4;
                    hashSet3 = hashSet15;
                }
                try {
                    i10 = i11;
                    for (TopLevelComplexType topLevelComplexType : schemaDocument.getSchema().getComplexTypeArray()) {
                        try {
                            try {
                                noteName(topLevelComplexType.getName(), targetNamespace, hashSet8, hashSet13, hashSet16);
                            } catch (IOException e7) {
                                e = e7;
                                PrintStream printStream4 = System.err;
                                StringBuffer stringBuffer4 = new StringBuffer("Unable to load ");
                                stringBuffer4.append(files[i10]);
                                stringBuffer4.append(" - ");
                                stringBuffer4.append(e.getMessage());
                                printStream4.println(stringBuffer4.toString());
                                System.exit(1);
                                return;
                            }
                        } catch (XmlException e10) {
                            e = e10;
                            hashSet3 = hashSet4;
                            PrintStream printStream32 = System.out;
                            StringBuffer stringBuffer32 = new StringBuffer(str);
                            stringBuffer32.append(files[i10]);
                            stringBuffer32.append(" is not a schema file - ");
                            stringBuffer32.append(e.getError().toString());
                            printStream32.println(stringBuffer32.toString());
                            i11 = i10 + 1;
                            hashSet15 = hashSet3;
                            map4 = map3;
                            str2 = str;
                        }
                    }
                    for (TopLevelSimpleType topLevelSimpleType : schemaDocument.getSchema().getSimpleTypeArray()) {
                        noteName(topLevelSimpleType.getName(), targetNamespace, hashSet8, hashSet13, hashSet16);
                    }
                    for (TopLevelElement topLevelElement : schemaDocument.getSchema().getElementArray()) {
                        noteName(topLevelElement.getName(), targetNamespace, hashSet6, hashSet11, hashSet16);
                    }
                    for (TopLevelAttribute topLevelAttribute : schemaDocument.getSchema().getAttributeArray()) {
                        noteName(topLevelAttribute.getName(), targetNamespace, hashSet7, hashSet12, hashSet16);
                    }
                    for (NamedGroup namedGroup : schemaDocument.getSchema().getGroupArray()) {
                        noteName(namedGroup.getName(), targetNamespace, hashSet9, hashSet14, hashSet16);
                    }
                    NamedAttributeGroup[] attributeGroupArray = schemaDocument.getSchema().getAttributeGroupArray();
                    int i12 = 0;
                    while (i12 < attributeGroupArray.length) {
                        hashSet3 = hashSet4;
                        try {
                            noteName(attributeGroupArray[i12].getName(), targetNamespace, hashSet10, hashSet3, hashSet16);
                            i12++;
                            hashSet4 = hashSet3;
                        } catch (XmlException e11) {
                            e = e11;
                            PrintStream printStream322 = System.out;
                            StringBuffer stringBuffer322 = new StringBuffer(str);
                            stringBuffer322.append(files[i10]);
                            stringBuffer322.append(" is not a schema file - ");
                            stringBuffer322.append(e.getError().toString());
                            printStream322.println(stringBuffer322.toString());
                            i11 = i10 + 1;
                            hashSet15 = hashSet3;
                            map4 = map3;
                            str2 = str;
                        }
                    }
                    hashSet3 = hashSet4;
                } catch (XmlException e12) {
                    e = e12;
                    i10 = i11;
                    hashSet3 = hashSet4;
                    PrintStream printStream3222 = System.out;
                    StringBuffer stringBuffer3222 = new StringBuffer(str);
                    stringBuffer3222.append(files[i10]);
                    stringBuffer3222.append(" is not a schema file - ");
                    stringBuffer3222.append(e.getError().toString());
                    printStream3222.println(stringBuffer3222.toString());
                    i11 = i10 + 1;
                    hashSet15 = hashSet3;
                    map4 = map3;
                    str2 = str;
                }
                i11 = i10 + 1;
                hashSet15 = hashSet3;
                map4 = map3;
                str2 = str;
            } catch (IOException e13) {
                e = e13;
                i10 = i11;
            }
        }
        HashMap map5 = map4;
        HashSet hashSet17 = hashSet15;
        if (map5.size() == 0) {
            System.out.println("No schema files found.");
            System.exit(0);
            return;
        }
        if (hashSet17.size() + hashSet14.size() + hashSet12.size() + hashSet11.size() + hashSet13.size() == 0) {
            System.out.println("No duplicate names found.");
            System.exit(0);
            return;
        }
        HashMap map6 = new HashMap();
        HashMap map7 = new HashMap();
        int i13 = hashSet16.size() == 1 ? 0 : 1;
        Iterator it2 = hashSet16.iterator();
        while (it2.hasNext()) {
            String str6 = (String) it2.next();
            SchemaDocument schemaDocument2 = SchemaDocument.Factory.parse("<xs:schema xmlns:xs='http://www.w3.org/2001/XMLSchema'/>");
            if (str6.length() > 0) {
                it = it2;
                schemaDocument2.getSchema().setTargetNamespace(str6);
            } else {
                it = it2;
            }
            HashSet hashSet18 = hashSet10;
            schemaDocument2.getSchema().setElementFormDefault(FormChoice.QUALIFIED);
            map6.put(str6, schemaDocument2);
            String str7 = str5;
            map7.put(schemaDocument2, commonFileFor(str7, str6, i13, file3));
            i13++;
            it2 = it;
            str5 = str7;
            hashSet10 = hashSet18;
        }
        HashSet hashSet19 = hashSet10;
        File file6 = file3;
        Iterator it3 = map5.keySet().iterator();
        while (it3.hasNext()) {
            SchemaDocument schemaDocument3 = (SchemaDocument) it3.next();
            String targetNamespace2 = schemaDocument3.getSchema().getTargetNamespace();
            if (targetNamespace2 == null) {
                targetNamespace2 = "";
            }
            SchemaDocument schemaDocument4 = (SchemaDocument) map6.get(targetNamespace2);
            HashMap map8 = map6;
            TopLevelComplexType[] complexTypeArray = schemaDocument3.getSchema().getComplexTypeArray();
            Iterator it4 = it3;
            int length = complexTypeArray.length - 1;
            boolean z4 = false;
            while (length >= 0) {
                HashMap map9 = map7;
                if (isDuplicate(complexTypeArray[length].getName(), targetNamespace2, hashSet13)) {
                    if (isFirstDuplicate(complexTypeArray[length].getName(), targetNamespace2, hashSet8, hashSet13)) {
                        file2 = file6;
                        schemaDocument4.getSchema().addNewComplexType().set(complexTypeArray[length]);
                    } else {
                        file2 = file6;
                    }
                    schemaDocument3.getSchema().removeComplexType(length);
                    z4 = true;
                } else {
                    file2 = file6;
                }
                length--;
                file6 = file2;
                map7 = map9;
            }
            HashMap map10 = map7;
            File file7 = file6;
            TopLevelSimpleType[] simpleTypeArray = schemaDocument3.getSchema().getSimpleTypeArray();
            for (int i14 = 0; i14 < simpleTypeArray.length; i14++) {
                if (isDuplicate(simpleTypeArray[i14].getName(), targetNamespace2, hashSet13)) {
                    if (isFirstDuplicate(simpleTypeArray[i14].getName(), targetNamespace2, hashSet8, hashSet13)) {
                        schemaDocument4.getSchema().addNewSimpleType().set(simpleTypeArray[i14]);
                    }
                    schemaDocument3.getSchema().removeSimpleType(i14);
                    z4 = true;
                }
            }
            TopLevelElement[] elementArray = schemaDocument3.getSchema().getElementArray();
            for (int i15 = 0; i15 < elementArray.length; i15++) {
                if (isDuplicate(elementArray[i15].getName(), targetNamespace2, hashSet11)) {
                    if (isFirstDuplicate(elementArray[i15].getName(), targetNamespace2, hashSet6, hashSet11)) {
                        schemaDocument4.getSchema().addNewElement().set(elementArray[i15]);
                    }
                    schemaDocument3.getSchema().removeElement(i15);
                    z4 = true;
                }
            }
            TopLevelAttribute[] attributeArray = schemaDocument3.getSchema().getAttributeArray();
            for (int i16 = 0; i16 < attributeArray.length; i16++) {
                if (isDuplicate(attributeArray[i16].getName(), targetNamespace2, hashSet12)) {
                    if (isFirstDuplicate(attributeArray[i16].getName(), targetNamespace2, hashSet7, hashSet12)) {
                        schemaDocument4.getSchema().addNewElement().set(attributeArray[i16]);
                    }
                    schemaDocument3.getSchema().removeElement(i16);
                    z4 = true;
                }
            }
            NamedGroup[] groupArray = schemaDocument3.getSchema().getGroupArray();
            for (int i17 = 0; i17 < groupArray.length; i17++) {
                if (isDuplicate(groupArray[i17].getName(), targetNamespace2, hashSet14)) {
                    if (isFirstDuplicate(groupArray[i17].getName(), targetNamespace2, hashSet9, hashSet14)) {
                        schemaDocument4.getSchema().addNewElement().set(groupArray[i17]);
                    }
                    schemaDocument3.getSchema().removeElement(i17);
                    z4 = true;
                }
            }
            NamedAttributeGroup[] attributeGroupArray2 = schemaDocument3.getSchema().getAttributeGroupArray();
            int i18 = 0;
            while (i18 < attributeGroupArray2.length) {
                if (isDuplicate(attributeGroupArray2[i18].getName(), targetNamespace2, hashSet17)) {
                    hashSet = hashSet19;
                    if (isFirstDuplicate(attributeGroupArray2[i18].getName(), targetNamespace2, hashSet, hashSet17)) {
                        hashSet2 = hashSet14;
                        schemaDocument4.getSchema().addNewElement().set(attributeGroupArray2[i18]);
                    } else {
                        hashSet2 = hashSet14;
                    }
                    schemaDocument3.getSchema().removeElement(i18);
                    z4 = true;
                } else {
                    hashSet = hashSet19;
                    hashSet2 = hashSet14;
                }
                i18++;
                hashSet14 = hashSet2;
                hashSet19 = hashSet;
            }
            HashSet hashSet20 = hashSet19;
            HashSet hashSet21 = hashSet14;
            if (z4) {
                IncludeDocument.Include includeAddNewInclude = schemaDocument3.getSchema().addNewInclude();
                map = map5;
                File file8 = (File) map.get(schemaDocument3);
                file = file5;
                file6 = file7;
                map2 = map10;
                includeAddNewInclude.setSchemaLocation(relativeURIFor(outputFileFor(file8, file, file6), (File) map2.get(schemaDocument4)));
            } else {
                file = file5;
                map = map5;
                file6 = file7;
                map2 = map10;
            }
            map5 = map;
            file5 = file;
            map7 = map2;
            map6 = map8;
            hashSet14 = hashSet21;
            hashSet19 = hashSet20;
            it3 = it4;
        }
        HashMap map11 = map7;
        File file9 = file5;
        HashMap map12 = map5;
        if (!file6.isDirectory() && !file6.mkdirs()) {
            PrintStream printStream5 = System.err;
            StringBuffer stringBuffer5 = new StringBuffer("Unable to makedir ");
            stringBuffer5.append(file6);
            printStream5.println(stringBuffer5.toString());
            System.exit(1);
            return;
        }
        for (SchemaDocument schemaDocument5 : map12.keySet()) {
            File file10 = (File) map12.get(schemaDocument5);
            File fileOutputFileFor = outputFileFor(file10, file9, file6);
            if (fileOutputFileFor == null) {
                PrintStream printStream6 = System.out;
                StringBuffer stringBuffer6 = new StringBuffer("Cannot copy ");
                stringBuffer6.append(file10);
                printStream6.println(stringBuffer6.toString());
            } else {
                schemaDocument5.save(fileOutputFileFor, new XmlOptions().setSavePrettyPrint().setSaveAggresiveNamespaces());
            }
        }
        for (SchemaDocument schemaDocument6 : map11.keySet()) {
            schemaDocument6.save((File) map11.get(schemaDocument6), new XmlOptions().setSavePrettyPrint().setSaveAggresiveNamespaces());
        }
    }

    private static void noteName(String str, String str2, Set set, Set set2, Set set3) {
        if (str == null) {
            return;
        }
        QName qName = new QName(str2, str);
        if (!set.contains(qName)) {
            set.add(qName);
        } else {
            set2.add(qName);
            set3.add(str2);
        }
    }

    private static File outputFileFor(File file, File file2, File file3) {
        URI uriRelativize = file2.getAbsoluteFile().toURI().relativize(file.getAbsoluteFile().toURI());
        if (!uriRelativize.isAbsolute()) {
            return new File(CodeGenUtil.resolve(file3.toURI(), uriRelativize));
        }
        PrintStream printStream = System.out;
        StringBuffer stringBuffer = new StringBuffer("Cannot relativize ");
        stringBuffer.append(file);
        printStream.println(stringBuffer.toString());
        return null;
    }

    public static void printUsage() {
        PrintStream printStream = System.out;
        W.j(printStream, "Refactors a directory of XSD files to remove name conflicts.", "Usage: sfactor [-import common.xsd] [-out outputdir] inputdir", "    -import common.xsd - The XSD file to contain redundant ", "                         definitions for importing.");
        W.j(printStream, "    -out outputdir - The directory into which to place XSD ", "                     files resulting from refactoring, ", "                     plus a commonly imported common.xsd.", "    inputdir - The directory containing the XSD files with");
        printStream.println("               redundant definitions.");
        printStream.println("    -license - Print license information.");
        printStream.println();
    }

    private static String relativeURIFor(File file, File file2) {
        int iIndexOf;
        URI uri = file.getAbsoluteFile().toURI();
        URI uri2 = file2.getAbsoluteFile().toURI();
        URI uriCommonAncestor = commonAncestor(uri, uri2);
        if (uriCommonAncestor == null) {
            return uri2.toString();
        }
        URI uriRelativize = uriCommonAncestor.relativize(uri);
        URI uriRelativize2 = uriCommonAncestor.relativize(uri2);
        if (uriRelativize.isAbsolute() || uriRelativize2.isAbsolute()) {
            return uri2.toString();
        }
        String string = uriRelativize.toString();
        String string2 = "";
        int i10 = 0;
        while (i10 < string.length() && (iIndexOf = string.indexOf(47, i10)) >= 0) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(string2);
            stringBuffer.append("../");
            string2 = stringBuffer.toString();
            i10 = iIndexOf + 1;
        }
        StringBuffer stringBufferJ = C0594m2.j(string2);
        stringBufferJ.append(uriRelativize2.toString());
        return stringBufferJ.toString();
    }
}
