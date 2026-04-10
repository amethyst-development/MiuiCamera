package org.apache.xmlbeans.impl.tool;

import A.C0542c0;
import A.S;
import A.W;
import A3.H2;
import Mf.f;
import com.iqiyi.android.qigsaw.core.common.SplitConstants;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.QNameSet;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.impl.common.QNameHelper;
import org.apache.xmlbeans.impl.util.HexBin;
import org.apache.xmlbeans.soap.SOAPArrayType;

/* JADX INFO: loaded from: classes7.dex */
public class XsbDumper {
    static final /* synthetic */ boolean $assertionsDisabled;
    public static final int DATA_BABE = -629491010;
    public static final int FIELD_GLOBAL = 1;
    public static final int FIELD_LOCALATTR = 2;
    public static final int FIELD_LOCALELT = 3;
    public static final int FIELD_NONE = 0;
    public static final int FILETYPE_SCHEMAATTRIBUTE = 4;
    public static final int FILETYPE_SCHEMAATTRIBUTEGROUP = 7;
    public static final int FILETYPE_SCHEMAELEMENT = 3;
    public static final int FILETYPE_SCHEMAINDEX = 1;
    public static final int FILETYPE_SCHEMAMODELGROUP = 6;
    public static final int FILETYPE_SCHEMAPOINTER = 5;
    public static final int FILETYPE_SCHEMATYPE = 2;
    static final int FLAG_ABSTRACT = 262144;
    static final int FLAG_ATTRIBUTE_TYPE = 524288;
    static final int FLAG_BLOCK_EXT = 4096;
    static final int FLAG_BLOCK_REST = 8192;
    static final int FLAG_BOUNDED = 8;
    static final int FLAG_COMPILED = 2048;
    static final int FLAG_DOCUMENT_TYPE = 2;
    static final int FLAG_FINAL_EXT = 16384;
    static final int FLAG_FINAL_LIST = 131072;
    static final int FLAG_FINAL_REST = 32768;
    static final int FLAG_FINAL_UNION = 65536;
    static final int FLAG_FINITE = 16;
    static final int FLAG_HAS_PATTERN = 256;
    static final int FLAG_NUMERIC = 32;
    static final int FLAG_ORDERED = 4;
    static final int FLAG_ORDER_SENSITIVE = 512;
    public static final int FLAG_PART_ABSTRACT = 128;
    public static final int FLAG_PART_BLOCKEXT = 16;
    public static final int FLAG_PART_BLOCKREST = 32;
    public static final int FLAG_PART_BLOCKSUBST = 64;
    public static final int FLAG_PART_FINALEXT = 256;
    public static final int FLAG_PART_FINALREST = 512;
    public static final int FLAG_PART_FIXED = 4;
    public static final int FLAG_PART_NILLABLE = 8;
    public static final int FLAG_PART_SKIPPABLE = 1;
    public static final int FLAG_PROP_ISATTR = 1;
    public static final int FLAG_PROP_JAVAARRAY = 8;
    public static final int FLAG_PROP_JAVAOPTIONAL = 4;
    public static final int FLAG_PROP_JAVASINGLETON = 2;
    static final int FLAG_SIMPLE_TYPE = 1;
    static final int FLAG_STRINGENUM = 64;
    static final int FLAG_TOTAL_ORDER = 1024;
    static final int FLAG_UNION_OF_LISTS = 128;
    public static final int MAJOR_VERSION = 2;
    public static final int MINOR_VERSION = 24;
    static final byte[] SINGLE_ZERO_BYTE;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$tool$XsbDumper;
    private static final XmlOptions prettyOptions;
    private String _indent;
    DataInputStream _input;
    private int _majorver;
    private int _minorver;
    private PrintStream _out;
    private int _releaseno;
    StringPool _stringPool;

    public class StringPool {
        private List intsToStrings = new ArrayList();
        private Map stringsToInts = new HashMap();

        public StringPool() {
            this.intsToStrings.add(null);
        }

        public int codeForString(String str) {
            if (str == null) {
                return 0;
            }
            Integer num = (Integer) this.stringsToInts.get(str);
            if (num == null) {
                num = new Integer(this.intsToStrings.size());
                this.intsToStrings.add(str);
                this.stringsToInts.put(str, num);
            }
            return num.intValue();
        }

        public void readFrom(DataInputStream dataInputStream) {
            if (this.intsToStrings.size() != 1 || this.stringsToInts.size() != 0) {
                throw new IllegalStateException();
            }
            try {
                short s9 = dataInputStream.readShort();
                XsbDumper xsbDumper = XsbDumper.this;
                StringBuffer stringBuffer = new StringBuffer("String pool (");
                stringBuffer.append((int) s9);
                stringBuffer.append("):");
                xsbDumper.emit(stringBuffer.toString());
                XsbDumper.this.indent();
                for (int i10 = 1; i10 < s9; i10++) {
                    String utf = dataInputStream.readUTF();
                    int iCodeForString = codeForString(utf);
                    if (iCodeForString != i10) {
                        throw new IllegalStateException();
                    }
                    XsbDumper xsbDumper2 = XsbDumper.this;
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append(iCodeForString);
                    stringBuffer2.append(" = \"");
                    stringBuffer2.append(utf);
                    stringBuffer2.append("\"");
                    xsbDumper2.emit(stringBuffer2.toString());
                }
                XsbDumper.this.outdent();
            } catch (IOException e) {
                XsbDumper.this.emit(e.toString());
            }
        }

        public String stringForCode(int i10) {
            if (i10 == 0) {
                return null;
            }
            return (String) this.intsToStrings.get(i10);
        }
    }

    static {
        if (class$org$apache$xmlbeans$impl$tool$XsbDumper == null) {
            class$org$apache$xmlbeans$impl$tool$XsbDumper = class$("org.apache.xmlbeans.impl.tool.XsbDumper");
        }
        $assertionsDisabled = true;
        prettyOptions = new XmlOptions().setSavePrettyPrint();
        SINGLE_ZERO_BYTE = new byte[]{0};
    }

    private XsbDumper(InputStream inputStream, String str, PrintStream printStream) {
        this._input = new DataInputStream(inputStream);
        this._indent = str;
        this._out = printStream;
    }

    public static String alwaysString(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? H2.h(i10, "Unknown frequency code (", ")") : "CONSISTENTLY" : "VARIABLE" : "NEVER";
    }

    public static String attruseCodeString(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? H2.h(i10, "Unknown use code (", ")") : "REQUIRED" : "OPTIONAL" : "PROHIBITED";
    }

    public static String bigIntegerString(BigInteger bigInteger) {
        return bigInteger == null ? "(null)" : bigInteger.toString();
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    public static String complexVarietyString(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? H2.h(i10, "Unknown complex variety (", ")") : "MIXED_CONTENT" : "ELEMENT_CONTENT" : "SIMPLE_CONTENT" : "EMPTY_CONTENT";
    }

    public static String containerfieldTypeString(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? H2.h(i10, "Unknown container field type (", ")") : "FIELD_LOCALELT" : "FIELD_LOCALATTR" : "FIELD_GLOBAL" : "FIELD_NONE";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void dump(File file, boolean z4) {
        if (file.isDirectory()) {
            for (File file2 : file.listFiles(new FileFilter() { // from class: org.apache.xmlbeans.impl.tool.XsbDumper.1
                @Override // java.io.FileFilter
                public boolean accept(File file3) {
                    return file3.isDirectory() || (file3.isFile() && file3.getName().endsWith(".xsb"));
                }
            })) {
                dump(file2, false);
            }
            return;
        }
        if (file.getName().endsWith(".jar") || file.getName().endsWith(SplitConstants.DOT_ZIP)) {
            dumpZip(file);
            return;
        }
        if (z4 || file.getName().endsWith(".xsb")) {
            try {
                PrintStream printStream = System.out;
                printStream.println(file.toString());
                dump(new FileInputStream(file), "  ");
                printStream.println();
            } catch (FileNotFoundException e) {
                System.out.println(e.toString());
            }
        }
    }

    public static void dumpZip(File file) {
        try {
            ZipFile zipFile = new ZipFile(file);
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            while (enumerationEntries.hasMoreElements()) {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                if (zipEntryNextElement.getName().endsWith(".xsb")) {
                    PrintStream printStream = System.out;
                    printStream.println(zipEntryNextElement.getName());
                    dump(zipFile.getInputStream(zipEntryNextElement), "  ");
                    printStream.println();
                }
            }
        } catch (IOException e) {
            System.out.println(e.toString());
        }
    }

    public static String filetypeString(int i10) {
        switch (i10) {
            case 1:
                return "FILETYPE_SCHEMAINDEX";
            case 2:
                return "FILETYPE_SCHEMATYPE";
            case 3:
                return "FILETYPE_SCHEMAELEMENT";
            case 4:
                return "FILETYPE_SCHEMAATTRIBUTE";
            case 5:
                return "FILETYPE_SCHEMAPOINTER";
            case 6:
                return "FILETYPE_SCHEMAMODELGROUP";
            case 7:
                return "FILETYPE_SCHEMAATTRIBUTEGROUP";
            default:
                return H2.h(i10, "Unknown FILETYPE (", ")");
        }
    }

    public static String hex32String(int i10) {
        return Integer.toHexString(i10);
    }

    public static String jtcString(int i10) {
        switch (i10) {
            case 0:
                return "XML_OBJECT";
            case 1:
                return "JAVA_BOOLEAN";
            case 2:
                return "JAVA_FLOAT";
            case 3:
                return "JAVA_DOUBLE";
            case 4:
                return "JAVA_BYTE";
            case 5:
                return "JAVA_SHORT";
            case 6:
                return "JAVA_INT";
            case 7:
                return "JAVA_LONG";
            case 8:
                return "JAVA_BIG_DECIMAL";
            case 9:
                return "JAVA_BIG_INTEGER";
            case 10:
                return "JAVA_STRING";
            case 11:
                return "JAVA_BYTE_ARRAY";
            case 12:
                return "JAVA_GDATE";
            case 13:
                return "JAVA_GDURATION";
            case 14:
                return "JAVA_DATE";
            case 15:
                return "JAVA_QNAME";
            case 16:
                return "JAVA_LIST";
            case 17:
                return "JAVA_CALENDAR";
            case 18:
                return "JAVA_ENUM";
            case 19:
                return "JAVA_OBJECT";
            default:
                return H2.h(i10, "Unknown java type code (", ")");
        }
    }

    public static void main(String[] strArr) {
        if (strArr.length == 0) {
            printUsage();
            System.exit(0);
        } else {
            for (String str : strArr) {
                dump(new File(str), true);
            }
        }
    }

    public static String particleTypeString(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? H2.h(i10, "Unknown particle type (", ")") : "WILDCARD" : "ELEMENT" : "SEQUENCE" : "CHOICE" : "ALL";
    }

    public static String particleflagsString(int i10) {
        StringBuffer stringBuffer = new StringBuffer();
        if ((i10 & 1) != 0) {
            stringBuffer.append("FLAG_PART_SKIPPABLE | ");
        }
        if ((i10 & 4) != 0) {
            stringBuffer.append("FLAG_PART_FIXED | ");
        }
        if ((i10 & 8) != 0) {
            stringBuffer.append("FLAG_PART_NILLABLE | ");
        }
        if ((i10 & 16) != 0) {
            stringBuffer.append("FLAG_PART_BLOCKEXT | ");
        }
        if ((i10 & 32) != 0) {
            stringBuffer.append("FLAG_PART_BLOCKREST | ");
        }
        if ((i10 & 64) != 0) {
            stringBuffer.append("FLAG_PART_BLOCKSUBST | ");
        }
        if ((i10 & 128) != 0) {
            stringBuffer.append("FLAG_PART_ABSTRACT | ");
        }
        if ((i10 & 256) != 0) {
            stringBuffer.append("FLAG_PART_FINALEXT | ");
        }
        if ((i10 & 512) != 0) {
            stringBuffer.append("FLAG_PART_FINALREST | ");
        }
        if (stringBuffer.length() == 0) {
            stringBuffer.append("0 | ");
        }
        return stringBuffer.substring(0, stringBuffer.length() - 3);
    }

    public static void printUsage() {
        PrintStream printStream = System.out;
        W.j(printStream, "Prints the contents of an XSB file in human-readable form.", "An XSB file contains schema meta information needed to ", "perform tasks such as binding and validation.", "Usage: dumpxsb myfile.xsb");
        printStream.println("    myfile.xsb - Path to an XSB file.");
        printStream.println();
    }

    public static String propertyflagsString(int i10) {
        StringBuffer stringBuffer = new StringBuffer();
        if ((i10 & 1) != 0) {
            stringBuffer.append("FLAG_PROP_ISATTR | ");
        }
        if ((i10 & 2) != 0) {
            stringBuffer.append("FLAG_PROP_JAVASINGLETON | ");
        }
        if ((i10 & 4) != 0) {
            stringBuffer.append("FLAG_PROP_JAVAOPTIONAL | ");
        }
        if ((i10 & 8) != 0) {
            stringBuffer.append("FLAG_PROP_JAVAARRAY | ");
        }
        if (stringBuffer.length() == 0) {
            stringBuffer.append("0 | ");
        }
        return stringBuffer.substring(0, stringBuffer.length() - 3);
    }

    public static String qnameSetString(QNameSet qNameSet) {
        return qNameSet.toString();
    }

    public static String qnameString(QName qName) {
        if (qName == null) {
            return "(null)";
        }
        if (qName.getNamespaceURI() == null) {
            return qName.getLocalPart();
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(qName.getLocalPart());
        stringBuffer.append("@");
        stringBuffer.append(qName.getNamespaceURI());
        return stringBuffer.toString();
    }

    public static String simpleVarietyString(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? H2.h(i10, "Unknown simple variety (", ")") : "LIST" : "UNION" : "ATOMIC";
    }

    public static String typeflagsString(int i10) {
        StringBuffer stringBuffer = new StringBuffer();
        if ((i10 & 1) != 0) {
            stringBuffer.append("FLAG_SIMPLE_TYPE | ");
        }
        if ((i10 & 2) != 0) {
            stringBuffer.append("FLAG_DOCUMENT_TYPE | ");
        }
        if ((524288 & i10) != 0) {
            stringBuffer.append("FLAG_ATTRIBUTE_TYPE | ");
        }
        if ((i10 & 4) != 0) {
            stringBuffer.append("FLAG_ORDERED | ");
        }
        if ((i10 & 8) != 0) {
            stringBuffer.append("FLAG_BOUNDED | ");
        }
        if ((i10 & 16) != 0) {
            stringBuffer.append("FLAG_FINITE | ");
        }
        if ((i10 & 32) != 0) {
            stringBuffer.append("FLAG_NUMERIC | ");
        }
        if ((i10 & 64) != 0) {
            stringBuffer.append("FLAG_STRINGENUM | ");
        }
        if ((i10 & 128) != 0) {
            stringBuffer.append("FLAG_UNION_OF_LISTS | ");
        }
        if ((i10 & 256) != 0) {
            stringBuffer.append("FLAG_HAS_PATTERN | ");
        }
        if ((i10 & 1024) != 0) {
            stringBuffer.append("FLAG_TOTAL_ORDER | ");
        }
        if ((i10 & 2048) != 0) {
            stringBuffer.append("FLAG_COMPILED | ");
        }
        if ((i10 & 4096) != 0) {
            stringBuffer.append("FLAG_BLOCK_EXT | ");
        }
        if ((i10 & 8192) != 0) {
            stringBuffer.append("FLAG_BLOCK_REST | ");
        }
        if ((i10 & 16384) != 0) {
            stringBuffer.append("FLAG_FINAL_EXT | ");
        }
        if ((32768 & i10) != 0) {
            stringBuffer.append("FLAG_FINAL_REST | ");
        }
        if ((65536 & i10) != 0) {
            stringBuffer.append("FLAG_FINAL_UNION | ");
        }
        if ((131072 & i10) != 0) {
            stringBuffer.append("FLAG_FINAL_LIST | ");
        }
        if ((i10 & 262144) != 0) {
            stringBuffer.append("FLAG_ABSTRACT | ");
        }
        if (stringBuffer.length() == 0) {
            stringBuffer.append("0 | ");
        }
        return stringBuffer.substring(0, stringBuffer.length() - 3);
    }

    public static String wcprocessString(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? H2.h(i10, "Unknown process type (", ")") : "SKIP" : "LAX" : "STRICT" : "NOT_WILDCARD";
    }

    public String SOAPArrayTypeString(SOAPArrayType sOAPArrayType) {
        if (sOAPArrayType == null) {
            return "null";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(QNameHelper.pretty(sOAPArrayType.getQName()));
        stringBuffer.append(sOAPArrayType.soap11DimensionString());
        return stringBuffer.toString();
    }

    public boolean atLeast(int i10, int i11, int i12) {
        int i13 = this._majorver;
        if (i13 > i10) {
            return true;
        }
        if (i13 < i10) {
            return false;
        }
        int i14 = this._minorver;
        if (i14 > i11) {
            return true;
        }
        return i14 >= i11 && this._releaseno >= i12;
    }

    public boolean atMost(int i10, int i11, int i12) {
        int i13 = this._majorver;
        if (i13 > i10) {
            return false;
        }
        if (i13 < i10) {
            return true;
        }
        int i14 = this._minorver;
        if (i14 > i11) {
            return false;
        }
        return i14 < i11 || this._releaseno <= i12;
    }

    public String derivationTypeString(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? H2.h(i10, "Unknown derivation code (", ")") : "DT_EXTENSION" : "DT_RESTRICTION" : "DT_NOT_DERIVED";
    }

    public void dumpAll() {
        switch (dumpHeader()) {
            case 1:
                dumpIndexData();
                return;
            case 2:
                dumpTypeFileData();
                break;
            case 3:
                dumpParticleData(true);
                break;
            case 4:
                dumpAttributeData(true);
                break;
            case 5:
                dumpPointerData();
                break;
            case 6:
                dumpModelGroupData();
                break;
            case 7:
                dumpAttributeGroupData();
                break;
        }
        readEnd();
    }

    public void dumpAnnotation() {
        int i10;
        boolean z4;
        boolean z7 = false;
        if (atLeast(2, 19, 0) && (i10 = readInt()) != -1) {
            emit("Annotation");
            indent();
            if (i10 > 0) {
                StringBuffer stringBuffer = new StringBuffer("Attributes (");
                stringBuffer.append(i10);
                stringBuffer.append("):");
                emit(stringBuffer.toString());
                indent();
                for (int i11 = 0; i11 < i10; i11++) {
                    if (atLeast(2, 24, 0)) {
                        StringBuffer stringBuffer2 = new StringBuffer("Name: ");
                        stringBuffer2.append(qnameString(readQName()));
                        stringBuffer2.append(", Value: ");
                        stringBuffer2.append(readString());
                        stringBuffer2.append(", ValueURI: ");
                        stringBuffer2.append(readString());
                        emit(stringBuffer2.toString());
                    } else {
                        StringBuffer stringBuffer3 = new StringBuffer("Name: ");
                        stringBuffer3.append(qnameString(readQName()));
                        stringBuffer3.append(", Value: ");
                        stringBuffer3.append(readString());
                        emit(stringBuffer3.toString());
                    }
                }
                outdent();
                z4 = false;
            } else {
                z4 = true;
            }
            int i12 = readInt();
            if (i12 > 0) {
                StringBuffer stringBuffer4 = new StringBuffer("Documentation elements (");
                stringBuffer4.append(i12);
                stringBuffer4.append("):");
                emit(stringBuffer4.toString());
                indent();
                for (int i13 = 0; i13 < i12; i13++) {
                    emit(readString());
                }
                outdent();
                z4 = false;
            }
            int i14 = readInt();
            if (i14 > 0) {
                StringBuffer stringBuffer5 = new StringBuffer("Appinfo elements (");
                stringBuffer5.append(i14);
                stringBuffer5.append("):");
                emit(stringBuffer5.toString());
                indent();
                for (int i15 = 0; i15 < i14; i15++) {
                    emit(readString());
                }
                outdent();
            } else {
                z7 = z4;
            }
            if (z7) {
                emit("<empty>");
            }
            outdent();
        }
    }

    public void dumpAnnotations() {
        int i10 = readInt();
        if (i10 > 0) {
            StringBuffer stringBuffer = new StringBuffer("Top-level annotations (");
            stringBuffer.append(i10);
            stringBuffer.append("):");
            emit(stringBuffer.toString());
            indent();
            for (int i11 = 0; i11 < i10; i11++) {
                dumpAnnotation();
            }
            outdent();
        }
    }

    public void dumpAttributeData(boolean z4) {
        StringBuffer stringBuffer = new StringBuffer("Name: ");
        stringBuffer.append(qnameString(readQName()));
        emit(stringBuffer.toString());
        StringBuffer stringBuffer2 = new StringBuffer("Type: ");
        stringBuffer2.append(readType());
        emit(stringBuffer2.toString());
        StringBuffer stringBuffer3 = new StringBuffer("Use: ");
        stringBuffer3.append(attruseCodeString(readShort()));
        emit(stringBuffer3.toString());
        StringBuffer stringBuffer4 = new StringBuffer("Default: ");
        stringBuffer4.append(readString());
        emit(stringBuffer4.toString());
        if (atLeast(2, 16, 0)) {
            StringBuffer stringBuffer5 = new StringBuffer("Default value: ");
            stringBuffer5.append(readXmlValueObject());
            emit(stringBuffer5.toString());
        }
        StringBuffer stringBuffer6 = new StringBuffer("Fixed: ");
        stringBuffer6.append(readShort());
        emit(stringBuffer6.toString());
        StringBuffer stringBuffer7 = new StringBuffer("WsdlArrayType: ");
        stringBuffer7.append(SOAPArrayTypeString(readSOAPArrayType()));
        emit(stringBuffer7.toString());
        dumpAnnotation();
        if (z4) {
            StringBuffer stringBuffer8 = new StringBuffer("Filename: ");
            stringBuffer8.append(readString());
            emit(stringBuffer8.toString());
        }
    }

    public void dumpAttributeGroupData() {
        StringBuffer stringBuffer = new StringBuffer("Name: ");
        stringBuffer.append(qnameString(readQName()));
        emit(stringBuffer.toString());
        StringBuffer stringBuffer2 = new StringBuffer("Target namespace: ");
        stringBuffer2.append(readString());
        emit(stringBuffer2.toString());
        StringBuffer stringBuffer3 = new StringBuffer("Chameleon: ");
        stringBuffer3.append(readShort());
        emit(stringBuffer3.toString());
        if (atLeast(2, 22, 0)) {
            StringBuffer stringBuffer4 = new StringBuffer("Form default: ");
            stringBuffer4.append(readString());
            emit(stringBuffer4.toString());
        }
        if (atLeast(2, 15, 0)) {
            StringBuffer stringBuffer5 = new StringBuffer("Redefine: ");
            stringBuffer5.append(readShort());
            emit(stringBuffer5.toString());
        }
        emit("Attribute Group Xml: ");
        dumpXml();
        dumpAnnotation();
        if (atLeast(2, 21, 0)) {
            StringBuffer stringBuffer6 = new StringBuffer("Filename: ");
            stringBuffer6.append(readString());
            emit(stringBuffer6.toString());
        }
    }

    public void dumpClassnameIndex(String str) {
        int i10 = readShort();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(" (");
        stringBuffer.append(i10);
        stringBuffer.append("):");
        emit(stringBuffer.toString());
        indent();
        for (int i11 = 0; i11 < i10; i11++) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(readString());
            stringBuffer2.append(" = ");
            stringBuffer2.append(readType());
            emit(stringBuffer2.toString());
        }
        outdent();
    }

    public int dumpHeader() {
        int i10 = readInt();
        StringBuffer stringBuffer = new StringBuffer("Magic cookie: ");
        stringBuffer.append(hex32String(i10));
        emit(stringBuffer.toString());
        if (i10 != -629491010) {
            emit("Wrong magic cookie.");
            return 0;
        }
        this._majorver = readShort();
        this._minorver = readShort();
        if (atLeast(2, 18, 0)) {
            this._releaseno = readShort();
        }
        StringBuffer stringBuffer2 = new StringBuffer("Major version: ");
        stringBuffer2.append(this._majorver);
        emit(stringBuffer2.toString());
        StringBuffer stringBuffer3 = new StringBuffer("Minor version: ");
        stringBuffer3.append(this._minorver);
        emit(stringBuffer3.toString());
        StringBuffer stringBuffer4 = new StringBuffer("Release number: ");
        stringBuffer4.append(this._releaseno);
        emit(stringBuffer4.toString());
        if (this._majorver != 2 || this._minorver > 24) {
            emit("Incompatible version.");
            return 0;
        }
        int i11 = readShort();
        StringBuffer stringBuffer5 = new StringBuffer("Filetype: ");
        stringBuffer5.append(filetypeString(i11));
        emit(stringBuffer5.toString());
        StringPool stringPool = new StringPool();
        this._stringPool = stringPool;
        stringPool.readFrom(this._input);
        return i11;
    }

    public void dumpIndexData() {
        int i10 = readShort();
        StringBuffer stringBuffer = new StringBuffer("Handle pool (");
        stringBuffer.append(i10);
        stringBuffer.append("):");
        emit(stringBuffer.toString());
        indent();
        for (int i11 = 0; i11 < i10; i11++) {
            String string = readString();
            int i12 = readShort();
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(string);
            stringBuffer2.append(" (");
            stringBuffer2.append(filetypeString(i12));
            stringBuffer2.append(")");
            emit(stringBuffer2.toString());
        }
        outdent();
        dumpQNameMap("Global elements");
        dumpQNameMap("Global attributes");
        dumpQNameMap("Model groups");
        dumpQNameMap("Attribute groups");
        dumpQNameMap("Identity constraints");
        dumpQNameMap("Global types");
        dumpQNameMap("Document types");
        dumpQNameMap("Attribute types");
        dumpClassnameIndex("All types by classname");
        dumpStringArray("Defined namespaces");
        if (atLeast(2, 15, 0)) {
            dumpQNameMap("Redefined global types");
            dumpQNameMap("Redfined model groups");
            dumpQNameMap("Redfined attribute groups");
        }
        if (atLeast(2, 19, 0)) {
            dumpAnnotations();
        }
        readEnd();
    }

    public void dumpModelGroupData() {
        StringBuffer stringBuffer = new StringBuffer("Name: ");
        stringBuffer.append(qnameString(readQName()));
        emit(stringBuffer.toString());
        StringBuffer stringBuffer2 = new StringBuffer("Target namespace: ");
        stringBuffer2.append(readString());
        emit(stringBuffer2.toString());
        StringBuffer stringBuffer3 = new StringBuffer("Chameleon: ");
        stringBuffer3.append(readShort());
        emit(stringBuffer3.toString());
        if (atLeast(2, 22, 0)) {
            StringBuffer stringBuffer4 = new StringBuffer("Element form default: ");
            stringBuffer4.append(readString());
            emit(stringBuffer4.toString());
        }
        if (atLeast(2, 22, 0)) {
            StringBuffer stringBuffer5 = new StringBuffer("Attribute form default: ");
            stringBuffer5.append(readString());
            emit(stringBuffer5.toString());
        }
        if (atLeast(2, 15, 0)) {
            StringBuffer stringBuffer6 = new StringBuffer("Redefine: ");
            stringBuffer6.append(readShort());
            emit(stringBuffer6.toString());
        }
        emit("Model Group Xml: ");
        dumpXml();
        dumpAnnotation();
        if (atLeast(2, 21, 0)) {
            StringBuffer stringBuffer7 = new StringBuffer("Filename: ");
            stringBuffer7.append(readString());
            emit(stringBuffer7.toString());
        }
    }

    public void dumpParticleArray(String str) {
        int i10 = readShort();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append("(");
        stringBuffer.append(i10);
        stringBuffer.append("):");
        emit(stringBuffer.toString());
        indent();
        for (int i11 = 0; i11 < i10; i11++) {
            dumpParticleData(false);
        }
        outdent();
    }

    public void dumpParticleData(boolean z4) {
        int i10 = readShort();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(particleTypeString(i10));
        stringBuffer.append(":");
        emit(stringBuffer.toString());
        indent();
        int i11 = readShort();
        StringBuffer stringBuffer2 = new StringBuffer("Flags: ");
        stringBuffer2.append(particleflagsString(i11));
        emit(stringBuffer2.toString());
        StringBuffer stringBuffer3 = new StringBuffer("MinOccurs: ");
        stringBuffer3.append(bigIntegerString(readBigInteger()));
        emit(stringBuffer3.toString());
        StringBuffer stringBuffer4 = new StringBuffer("MaxOccurs: ");
        stringBuffer4.append(bigIntegerString(readBigInteger()));
        emit(stringBuffer4.toString());
        StringBuffer stringBuffer5 = new StringBuffer("Transition: ");
        stringBuffer5.append(qnameSetString(readQNameSet()));
        emit(stringBuffer5.toString());
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            dumpParticleArray("Particle children");
        } else if (i10 == 4) {
            StringBuffer stringBuffer6 = new StringBuffer("Name: ");
            stringBuffer6.append(qnameString(readQName()));
            emit(stringBuffer6.toString());
            StringBuffer stringBuffer7 = new StringBuffer("Type: ");
            stringBuffer7.append(readType());
            emit(stringBuffer7.toString());
            StringBuffer stringBuffer8 = new StringBuffer("Default: ");
            stringBuffer8.append(readString());
            emit(stringBuffer8.toString());
            if (atLeast(2, 16, 0)) {
                StringBuffer stringBuffer9 = new StringBuffer("Default value: ");
                stringBuffer9.append(readXmlValueObject());
                emit(stringBuffer9.toString());
            }
            StringBuffer stringBuffer10 = new StringBuffer("WsdlArrayType: ");
            stringBuffer10.append(SOAPArrayTypeString(readSOAPArrayType()));
            emit(stringBuffer10.toString());
            dumpAnnotation();
            if (z4) {
                if (atLeast(2, 17, 0)) {
                    StringBuffer stringBuffer11 = new StringBuffer("Substitution group ref: ");
                    stringBuffer11.append(readHandle());
                    emit(stringBuffer11.toString());
                }
                int i12 = readShort();
                StringBuffer stringBuffer12 = new StringBuffer("Substitution group members (");
                stringBuffer12.append(i12);
                stringBuffer12.append(")");
                emit(stringBuffer12.toString());
                indent();
                for (int i13 = 0; i13 < i12; i13++) {
                    emit(qnameString(readQName()));
                }
                outdent();
            }
            int i14 = readShort();
            StringBuffer stringBuffer13 = new StringBuffer("Identity constraints (");
            stringBuffer13.append(i14);
            stringBuffer13.append("):");
            emit(stringBuffer13.toString());
            indent();
            for (int i15 = 0; i15 < i14; i15++) {
                emit(readHandle());
            }
            outdent();
            if (z4) {
                StringBuffer stringBuffer14 = new StringBuffer("Filename: ");
                stringBuffer14.append(readString());
                emit(stringBuffer14.toString());
            }
        } else if (i10 != 5) {
            error("Unrecognized schema particle type");
        } else {
            StringBuffer stringBuffer15 = new StringBuffer("Wildcard set: ");
            stringBuffer15.append(qnameSetString(readQNameSet()));
            emit(stringBuffer15.toString());
            StringBuffer stringBuffer16 = new StringBuffer("Wildcard process: ");
            stringBuffer16.append(wcprocessString(readShort()));
            emit(stringBuffer16.toString());
        }
        outdent();
    }

    public void dumpPointerData() {
        StringBuffer stringBuffer = new StringBuffer("Type system: ");
        stringBuffer.append(readString());
        emit(stringBuffer.toString());
    }

    public void dumpPropertyData() {
        emit("Property");
        indent();
        StringBuffer stringBuffer = new StringBuffer("Name: ");
        stringBuffer.append(qnameString(readQName()));
        emit(stringBuffer.toString());
        StringBuffer stringBuffer2 = new StringBuffer("Type: ");
        stringBuffer2.append(readType());
        emit(stringBuffer2.toString());
        int i10 = readShort();
        StringBuffer stringBuffer3 = new StringBuffer("Flags: ");
        stringBuffer3.append(propertyflagsString(i10));
        emit(stringBuffer3.toString());
        StringBuffer stringBuffer4 = new StringBuffer("Container type: ");
        stringBuffer4.append(readType());
        emit(stringBuffer4.toString());
        StringBuffer stringBuffer5 = new StringBuffer("Min occurances: ");
        stringBuffer5.append(bigIntegerString(readBigInteger()));
        emit(stringBuffer5.toString());
        StringBuffer stringBuffer6 = new StringBuffer("Max occurances: ");
        stringBuffer6.append(bigIntegerString(readBigInteger()));
        emit(stringBuffer6.toString());
        StringBuffer stringBuffer7 = new StringBuffer("Nillable: ");
        stringBuffer7.append(alwaysString(readShort()));
        emit(stringBuffer7.toString());
        StringBuffer stringBuffer8 = new StringBuffer("Default: ");
        stringBuffer8.append(alwaysString(readShort()));
        emit(stringBuffer8.toString());
        StringBuffer stringBuffer9 = new StringBuffer("Fixed: ");
        stringBuffer9.append(alwaysString(readShort()));
        emit(stringBuffer9.toString());
        StringBuffer stringBuffer10 = new StringBuffer("Default text: ");
        stringBuffer10.append(readString());
        emit(stringBuffer10.toString());
        StringBuffer stringBuffer11 = new StringBuffer("Java prop name: ");
        stringBuffer11.append(readString());
        emit(stringBuffer11.toString());
        StringBuffer stringBuffer12 = new StringBuffer("Java type code: ");
        stringBuffer12.append(jtcString(readShort()));
        emit(stringBuffer12.toString());
        StringBuffer stringBuffer13 = new StringBuffer("Type for java signature: ");
        stringBuffer13.append(readType());
        emit(stringBuffer13.toString());
        if (atMost(2, 19, 0)) {
            StringBuffer stringBuffer14 = new StringBuffer("Java setter delimiter: ");
            stringBuffer14.append(qnameSetString(readQNameSet()));
            emit(stringBuffer14.toString());
        }
        if (atLeast(2, 16, 0)) {
            StringBuffer stringBuffer15 = new StringBuffer("Default value: ");
            stringBuffer15.append(readXmlValueObject());
            emit(stringBuffer15.toString());
        }
        if ((i10 & 1) == 0 && atLeast(2, 17, 0)) {
            int i11 = readShort();
            StringBuffer stringBuffer16 = new StringBuffer("Accepted substitutions (");
            stringBuffer16.append(i11);
            stringBuffer16.append("):");
            emit(stringBuffer16.toString());
            for (int i12 = 0; i12 < i11; i12++) {
                StringBuffer stringBuffer17 = new StringBuffer("  Accepted name ");
                stringBuffer17.append(readQName());
                emit(stringBuffer17.toString());
            }
        }
        outdent();
    }

    public void dumpQNameMap(String str) {
        int i10 = readShort();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(" (");
        stringBuffer.append(i10);
        stringBuffer.append("):");
        emit(stringBuffer.toString());
        indent();
        for (int i11 = 0; i11 < i10; i11++) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(qnameString(readQName()));
            stringBuffer2.append(" = ");
            stringBuffer2.append(readHandle());
            emit(stringBuffer2.toString());
        }
        outdent();
    }

    public void dumpStringArray(String str) {
        int i10 = readShort();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(" (");
        stringBuffer.append(i10);
        stringBuffer.append("):");
        emit(stringBuffer.toString());
        indent();
        for (int i11 = 0; i11 < i10; i11++) {
            emit(readString());
        }
        outdent();
    }

    public void dumpTypeArray(String str) {
        int i10 = readShort();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(" (");
        stringBuffer.append(i10);
        stringBuffer.append("):");
        emit(stringBuffer.toString());
        indent();
        for (int i11 = 0; i11 < i10; i11++) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(i11);
            stringBuffer2.append(" = ");
            stringBuffer2.append(readType());
            emit(stringBuffer2.toString());
        }
        outdent();
    }

    public void dumpTypeFileData() {
        int i10;
        StringBuffer stringBuffer = new StringBuffer("Name: ");
        stringBuffer.append(qnameString(readQName()));
        emit(stringBuffer.toString());
        StringBuffer stringBuffer2 = new StringBuffer("Outer type: ");
        stringBuffer2.append(readType());
        emit(stringBuffer2.toString());
        StringBuffer stringBuffer3 = new StringBuffer("Depth: ");
        stringBuffer3.append(readShort());
        emit(stringBuffer3.toString());
        StringBuffer stringBuffer4 = new StringBuffer("Base type: ");
        stringBuffer4.append(readType());
        emit(stringBuffer4.toString());
        StringBuffer stringBuffer5 = new StringBuffer("Derivation type: ");
        stringBuffer5.append(derivationTypeString(readShort()));
        emit(stringBuffer5.toString());
        dumpAnnotation();
        emit("Container field:");
        indent();
        int i11 = readShort();
        StringBuffer stringBuffer6 = new StringBuffer("Reftype: ");
        stringBuffer6.append(containerfieldTypeString(i11));
        emit(stringBuffer6.toString());
        if (i11 == 1) {
            StringBuffer stringBuffer7 = new StringBuffer("Handle: ");
            stringBuffer7.append(readHandle());
            emit(stringBuffer7.toString());
        } else if (i11 == 2) {
            StringBuffer stringBuffer8 = new StringBuffer("Index: ");
            stringBuffer8.append(readShort());
            emit(stringBuffer8.toString());
        } else if (i11 == 3) {
            StringBuffer stringBuffer9 = new StringBuffer("Index: ");
            stringBuffer9.append(readShort());
            emit(stringBuffer9.toString());
        }
        outdent();
        StringBuffer stringBuffer10 = new StringBuffer("Java class name: ");
        stringBuffer10.append(readString());
        emit(stringBuffer10.toString());
        StringBuffer stringBuffer11 = new StringBuffer("Java impl class name: ");
        stringBuffer11.append(readString());
        emit(stringBuffer11.toString());
        dumpTypeArray("Anonymous types");
        StringBuffer stringBuffer12 = new StringBuffer("Anonymous union member ordinal: ");
        stringBuffer12.append(readShort());
        emit(stringBuffer12.toString());
        int i12 = readInt();
        StringBuffer stringBuffer13 = new StringBuffer("Flags: ");
        stringBuffer13.append(typeflagsString(i12));
        emit(stringBuffer13.toString());
        boolean z4 = (i12 & 1) == 0;
        if (z4) {
            i10 = readShort();
            StringBuffer stringBuffer14 = new StringBuffer("Complex variety: ");
            stringBuffer14.append(complexVarietyString(i10));
            emit(stringBuffer14.toString());
            if (atLeast(2, 23, 0)) {
                StringBuffer stringBuffer15 = new StringBuffer("Content based on type: ");
                stringBuffer15.append(readType());
                emit(stringBuffer15.toString());
            }
            int i13 = readShort();
            StringBuffer stringBuffer16 = new StringBuffer("Attribute model (");
            stringBuffer16.append(i13);
            stringBuffer16.append("):");
            emit(stringBuffer16.toString());
            indent();
            for (int i14 = 0; i14 < i13; i14++) {
                dumpAttributeData(false);
            }
            StringBuffer stringBuffer17 = new StringBuffer("Wildcard set: ");
            stringBuffer17.append(qnameSetString(readQNameSet()));
            emit(stringBuffer17.toString());
            StringBuffer stringBuffer18 = new StringBuffer("Wildcard process: ");
            stringBuffer18.append(wcprocessString(readShort()));
            emit(stringBuffer18.toString());
            outdent();
            int i15 = readShort();
            StringBuffer stringBuffer19 = new StringBuffer("Attribute properties (");
            stringBuffer19.append(i15);
            stringBuffer19.append("):");
            emit(stringBuffer19.toString());
            indent();
            for (int i16 = 0; i16 < i15; i16++) {
                dumpPropertyData();
            }
            outdent();
            if (i10 == 3 || i10 == 4) {
                StringBuffer stringBuffer20 = new StringBuffer("IsAll: ");
                stringBuffer20.append(readShort());
                emit(stringBuffer20.toString());
                dumpParticleArray("Content model");
                int i17 = readShort();
                StringBuffer stringBuffer21 = new StringBuffer("Element properties (");
                stringBuffer21.append(i17);
                stringBuffer21.append("):");
                emit(stringBuffer21.toString());
                indent();
                for (int i18 = 0; i18 < i17; i18++) {
                    dumpPropertyData();
                }
                outdent();
            }
        } else {
            i10 = 0;
        }
        if (!z4 || i10 == 2) {
            int i19 = readShort();
            StringBuffer stringBuffer22 = new StringBuffer("Simple type variety: ");
            stringBuffer22.append(simpleVarietyString(i19));
            emit(stringBuffer22.toString());
            boolean z7 = (i12 & 64) != 0;
            int i20 = readShort();
            StringBuffer stringBuffer23 = new StringBuffer("Facets (");
            stringBuffer23.append(i20);
            stringBuffer23.append("):");
            emit(stringBuffer23.toString());
            indent();
            for (int i21 = 0; i21 < i20; i21++) {
                emit(facetCodeString(readShort()));
                StringBuffer stringBuffer24 = new StringBuffer("Value: ");
                stringBuffer24.append(readXmlValueObject());
                emit(stringBuffer24.toString());
                StringBuffer stringBuffer25 = new StringBuffer("Fixed: ");
                stringBuffer25.append(readShort());
                emit(stringBuffer25.toString());
            }
            outdent();
            StringBuffer stringBuffer26 = new StringBuffer("Whitespace rule: ");
            stringBuffer26.append(whitespaceCodeString(readShort()));
            emit(stringBuffer26.toString());
            int i22 = readShort();
            StringBuffer stringBuffer27 = new StringBuffer("Patterns (");
            stringBuffer27.append(i22);
            stringBuffer27.append("):");
            emit(stringBuffer27.toString());
            indent();
            for (int i23 = 0; i23 < i22; i23++) {
                emit(readString());
            }
            outdent();
            int i24 = readShort();
            StringBuffer stringBuffer28 = new StringBuffer("Enumeration values (");
            stringBuffer28.append(i24);
            stringBuffer28.append("):");
            emit(stringBuffer28.toString());
            indent();
            for (int i25 = 0; i25 < i24; i25++) {
                emit(readXmlValueObject());
            }
            outdent();
            StringBuffer stringBuffer29 = new StringBuffer("Base enum type: ");
            stringBuffer29.append(readType());
            emit(stringBuffer29.toString());
            if (z7) {
                int i26 = readShort();
                StringBuffer stringBuffer30 = new StringBuffer("String enum entries (");
                stringBuffer30.append(i26);
                stringBuffer30.append("):");
                emit(stringBuffer30.toString());
                indent();
                for (int i27 = 0; i27 < i26; i27++) {
                    StringBuffer stringBuffer31 = new StringBuffer("\"");
                    stringBuffer31.append(readString());
                    stringBuffer31.append("\" -> ");
                    stringBuffer31.append(readShort());
                    stringBuffer31.append(" = ");
                    stringBuffer31.append(readString());
                    emit(stringBuffer31.toString());
                }
                outdent();
            }
            if (i19 == 1) {
                StringBuffer stringBuffer32 = new StringBuffer("Primitive type: ");
                stringBuffer32.append(readType());
                emit(stringBuffer32.toString());
                StringBuffer stringBuffer33 = new StringBuffer("Decimal size: ");
                stringBuffer33.append(readInt());
                emit(stringBuffer33.toString());
            } else if (i19 == 2) {
                dumpTypeArray("Union members");
            } else if (i19 != 3) {
                error("Unknown simple type variety");
            } else {
                StringBuffer stringBuffer34 = new StringBuffer("List item type: ");
                stringBuffer34.append(readType());
                emit(stringBuffer34.toString());
            }
        }
        StringBuffer stringBuffer35 = new StringBuffer("Filename: ");
        stringBuffer35.append(readString());
        emit(stringBuffer35.toString());
    }

    public void dumpXml() {
        String string = readString();
        try {
            emit(XmlObject.Factory.parse(string).xmlText(prettyOptions));
        } catch (XmlException unused) {
            emit("!!!!!! BAD XML !!!!!");
            emit(string);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void emit(String str) {
        PrintStream printStream = this._out;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this._indent);
        stringBuffer.append(str);
        printStream.println(stringBuffer.toString());
        flush();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void error(Exception exc) {
        this._out.println(exc.toString());
        flush();
        IllegalStateException illegalStateException = new IllegalStateException(exc.getMessage());
        illegalStateException.initCause(exc);
        throw illegalStateException;
    }

    public String facetCodeString(int i10) {
        switch (i10) {
            case 0:
                return "FACET_LENGTH";
            case 1:
                return "FACET_MIN_LENGTH";
            case 2:
                return "FACET_MAX_LENGTH";
            case 3:
                return "FACET_MIN_EXCLUSIVE";
            case 4:
                return "FACET_MIN_INCLUSIVE";
            case 5:
                return "FACET_MAX_INCLUSIVE";
            case 6:
                return "FACET_MAX_EXCLUSIVE";
            case 7:
                return "FACET_TOTAL_DIGITS";
            case 8:
                return "FACET_FRACTION_DIGITS";
            default:
                return H2.h(i10, "Unknown facet code (", ")");
        }
    }

    public void flush() {
        this._out.flush();
    }

    public void indent() {
        this._indent = f.f(new StringBuffer(), this._indent, "  ");
    }

    public void outdent() {
        this._indent = S.i(this._indent, 2, 0);
    }

    public BigInteger readBigInteger() {
        byte[] byteArray = readByteArray();
        if (byteArray.length == 0) {
            return null;
        }
        return (byteArray.length == 1 && byteArray[0] == 0) ? BigInteger.ZERO : (byteArray.length == 1 && byteArray[0] == 1) ? BigInteger.ONE : new BigInteger(byteArray);
    }

    public byte[] readByteArray() {
        try {
            byte[] bArr = new byte[this._input.readShort()];
            this._input.readFully(bArr);
            return bArr;
        } catch (IOException e) {
            error(e);
            return null;
        }
    }

    public double readDouble() {
        try {
            return this._input.readDouble();
        } catch (IOException e) {
            error(e);
            return 0.0d;
        }
    }

    public void readEnd() {
        try {
            this._input.close();
        } catch (IOException unused) {
        }
        this._input = null;
        this._stringPool = null;
    }

    public String readHandle() {
        return readString();
    }

    public int readInt() {
        try {
            return this._input.readInt();
        } catch (IOException e) {
            this.error(e);
            return 0;
        }
    }

    public QName readQName() {
        String string = readString();
        String string2 = readString();
        if (string2 == null) {
            return null;
        }
        return new QName(string, string2);
    }

    public QNameSet readQNameSet() {
        int i10 = readShort();
        HashSet hashSet = new HashSet();
        int i11 = readShort();
        for (int i12 = 0; i12 < i11; i12++) {
            hashSet.add(readString());
        }
        HashSet hashSet2 = new HashSet();
        int i13 = readShort();
        for (int i14 = 0; i14 < i13; i14++) {
            hashSet2.add(readQName());
        }
        HashSet hashSet3 = new HashSet();
        int i15 = readShort();
        for (int i16 = 0; i16 < i15; i16++) {
            hashSet3.add(readQName());
        }
        return i10 == 1 ? QNameSet.forSets(hashSet, null, hashSet2, hashSet3) : QNameSet.forSets(null, hashSet, hashSet3, hashSet2);
    }

    public SOAPArrayType readSOAPArrayType() {
        QName qName = readQName();
        String string = readString();
        if (qName == null) {
            return null;
        }
        return new SOAPArrayType(qName, string);
    }

    public int readShort() {
        try {
            return this._input.readUnsignedShort();
        } catch (IOException e) {
            this.error(e);
            return 0;
        }
    }

    public String readString() {
        return this._stringPool.stringForCode(readShort());
    }

    public String readType() {
        return readHandle();
    }

    public String readXmlValueObject() {
        String string;
        String type = readType();
        if (type == null) {
            return "null";
        }
        int i10 = readShort();
        if (i10 != 0) {
            switch (i10) {
                case 2:
                case 3:
                case 6:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                    string = readString();
                    break;
                case 4:
                case 5:
                    String str = new String(HexBin.encode(readByteArray()));
                    if (str.length() <= 19) {
                        string = str;
                    } else {
                        StringBuffer stringBuffer = new StringBuffer();
                        stringBuffer.append((Object) str.subSequence(0, 16));
                        stringBuffer.append("...");
                        string = stringBuffer.toString();
                    }
                    break;
                case 7:
                case 8:
                    string = QNameHelper.pretty(readQName());
                    break;
                case 9:
                case 10:
                    string = Double.toString(readDouble());
                    break;
                default:
                    if (!$assertionsDisabled) {
                        throw new AssertionError();
                    }
                    string = "nil";
                    break;
            }
        } else {
            string = "nil";
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(string);
        stringBuffer2.append(" (");
        stringBuffer2.append(type);
        stringBuffer2.append(": ");
        stringBuffer2.append(i10);
        stringBuffer2.append(")");
        return stringBuffer2.toString();
    }

    public String whitespaceCodeString(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? H2.h(i10, "Unknown whitespace code (", ")") : "WS_COLLAPSE" : "WS_REPLACE" : "WS_PRESERVE" : "WS_UNSPECIFIED";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void emit() {
        this._out.println();
        flush();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void error(String str) {
        this._out.println(str);
        flush();
        throw new IllegalStateException(str);
    }

    public static void dump(InputStream inputStream) {
        dump(inputStream, "", System.out);
    }

    public static void dump(InputStream inputStream, String str) {
        dump(inputStream, str, System.out);
    }

    public static void dump(InputStream inputStream, String str, PrintStream printStream) {
        new XsbDumper(inputStream, str, printStream).dumpAll();
    }
}
