package org.apache.xmlbeans.impl.tool;

import A.C0542c0;
import Mf.f;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.io.Reader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.List;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.zip.ZipEntry;
import org.apache.xmlbeans.SystemProperties;
import org.apache.xmlbeans.impl.schema.SchemaTypeSystemImpl;

/* JADX INFO: loaded from: classes7.dex */
public class Diff {
    static final /* synthetic */ boolean $assertionsDisabled;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$tool$Diff;

    public static class FileNameComparator implements Comparator {
        static final /* synthetic */ boolean $assertionsDisabled;

        static {
            if (Diff.class$org$apache$xmlbeans$impl$tool$Diff == null) {
                Diff.class$org$apache$xmlbeans$impl$tool$Diff = Diff.class$("org.apache.xmlbeans.impl.tool.Diff");
            }
            $assertionsDisabled = true;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private FileNameComparator() {
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            boolean z4 = $assertionsDisabled;
            if (!z4 && !(obj instanceof File)) {
                throw new AssertionError("Must pass in a java.io.File as argument");
            }
            if (z4 || (obj2 instanceof File)) {
                return ((File) obj).getName().compareTo(((File) obj2).getName());
            }
            throw new AssertionError("Must pass in a java.io.File as argument");
        }

        @Override // java.util.Comparator
        public boolean equals(Object obj) {
            return this == obj;
        }
    }

    public static class XsbFilenameFilter implements FilenameFilter {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private XsbFilenameFilter() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.endsWith(".xsb");
        }
    }

    public static class ZipEntryNameComparator implements Comparator {
        static final /* synthetic */ boolean $assertionsDisabled;

        static {
            if (Diff.class$org$apache$xmlbeans$impl$tool$Diff == null) {
                Diff.class$org$apache$xmlbeans$impl$tool$Diff = Diff.class$("org.apache.xmlbeans.impl.tool.Diff");
            }
            $assertionsDisabled = true;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private ZipEntryNameComparator() {
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            boolean z4 = $assertionsDisabled;
            if (!z4 && !(obj instanceof ZipEntry)) {
                throw new AssertionError("Must pass in a java.util.zip.ZipEntry as argument");
            }
            if (z4 || (obj2 instanceof ZipEntry)) {
                return ((ZipEntry) obj).getName().compareTo(((ZipEntry) obj2).getName());
            }
            throw new AssertionError("Must pass in a java.util.zip.ZipEntry as argument");
        }

        @Override // java.util.Comparator
        public boolean equals(Object obj) {
            return this == obj;
        }
    }

    static {
        if (class$org$apache$xmlbeans$impl$tool$Diff == null) {
            class$org$apache$xmlbeans$impl$tool$Diff = class$("org.apache.xmlbeans.impl.tool.Diff");
        }
        $assertionsDisabled = true;
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    public static void dirsAsTypeSystems(File file, File file2, List list) {
        boolean z4 = $assertionsDisabled;
        if (!z4 && !file.isDirectory()) {
            throw new AssertionError("Parameters must be directories");
        }
        if (!z4 && !file2.isDirectory()) {
            throw new AssertionError("Parameters must be directories");
        }
        File file3 = new File(file, f.f(new StringBuffer("schema"), SchemaTypeSystemImpl.METADATA_PACKAGE_GEN, "/system"));
        File file4 = new File(file2, f.f(new StringBuffer("schema"), SchemaTypeSystemImpl.METADATA_PACKAGE_GEN, "/system"));
        int i10 = 0;
        if (file3.exists() && file4.exists()) {
            File[] fileArrListFiles = file3.listFiles();
            File[] fileArrListFiles2 = file4.listFiles();
            if (fileArrListFiles.length == 1 && fileArrListFiles2.length == 1) {
                file3 = fileArrListFiles[0];
                file4 = fileArrListFiles2[0];
            } else {
                if (fileArrListFiles.length == 0) {
                    file3 = null;
                }
                if (fileArrListFiles2.length == 0) {
                    file4 = null;
                }
                if (fileArrListFiles.length > 1) {
                    StringBuffer stringBuffer = new StringBuffer("More than one typesystem found in dir \"");
                    stringBuffer.append(file.getName());
                    stringBuffer.append("\"");
                    list.add(stringBuffer.toString());
                    return;
                }
                if (fileArrListFiles2.length > 1) {
                    StringBuffer stringBuffer2 = new StringBuffer("More than one typesystem found in dir \"");
                    stringBuffer2.append(file2.getName());
                    stringBuffer2.append("\"");
                    list.add(stringBuffer2.toString());
                    return;
                }
            }
        } else {
            if (!file3.exists()) {
                file3 = null;
            }
            if (!file4.exists()) {
                file4 = null;
            }
        }
        if (file3 == null && file4 == null) {
            return;
        }
        if (file3 == null || file4 == null) {
            if (file3 == null) {
                StringBuffer stringBuffer3 = new StringBuffer("No typesystems found in dir \"");
                stringBuffer3.append(file);
                stringBuffer3.append("\"");
                list.add(stringBuffer3.toString());
            }
            if (file4 == null) {
                StringBuffer stringBuffer4 = new StringBuffer("No typesystems found in dir \"");
                stringBuffer4.append(file2);
                stringBuffer4.append("\"");
                list.add(stringBuffer4.toString());
                return;
            }
            return;
        }
        boolean zIsDiffIndex = isDiffIndex();
        XsbFilenameFilter xsbFilenameFilter = new XsbFilenameFilter();
        File[] fileArrListFiles3 = file3.listFiles(xsbFilenameFilter);
        File[] fileArrListFiles4 = file4.listFiles(xsbFilenameFilter);
        FileNameComparator fileNameComparator = new FileNameComparator();
        Arrays.sort(fileArrListFiles3, fileNameComparator);
        Arrays.sort(fileArrListFiles4, fileNameComparator);
        int i11 = 0;
        while (i10 < fileArrListFiles3.length && i11 < fileArrListFiles4.length) {
            String name = fileArrListFiles3[i10].getName();
            String name2 = fileArrListFiles4[i11].getName();
            int iCompareTo = name.compareTo(name2);
            if (iCompareTo == 0) {
                if (zIsDiffIndex || !fileArrListFiles3[i10].getName().equals("index.xsb")) {
                    filesAsXsb(fileArrListFiles3[i10], fileArrListFiles4[i11], list);
                }
                i10++;
            } else if (iCompareTo < 0) {
                StringBuffer stringBuffer5 = new StringBuffer("Dir \"");
                stringBuffer5.append(file3.getName());
                stringBuffer5.append("\" contains an extra file: \"");
                stringBuffer5.append(name);
                stringBuffer5.append("\"");
                list.add(stringBuffer5.toString());
                i10++;
            } else if (iCompareTo > 0) {
                StringBuffer stringBuffer6 = new StringBuffer("Dir \"");
                stringBuffer6.append(file4.getName());
                stringBuffer6.append("\" contains an extra file: \"");
                stringBuffer6.append(name2);
                stringBuffer6.append("\"");
                list.add(stringBuffer6.toString());
            }
            i11++;
        }
        while (i10 < fileArrListFiles3.length) {
            StringBuffer stringBuffer7 = new StringBuffer("Dir \"");
            stringBuffer7.append(file3.getName());
            stringBuffer7.append("\" contains an extra file: \"");
            stringBuffer7.append(fileArrListFiles3[i10].getName());
            stringBuffer7.append("\"");
            list.add(stringBuffer7.toString());
            i10++;
        }
        while (i11 < fileArrListFiles4.length) {
            StringBuffer stringBuffer8 = new StringBuffer("Dir \"");
            stringBuffer8.append(file4.getName());
            stringBuffer8.append("\" contains an extra file: \"");
            stringBuffer8.append(fileArrListFiles4[i11].getName());
            stringBuffer8.append("\"");
            list.add(stringBuffer8.toString());
            i11++;
        }
    }

    public static void filesAsXsb(File file, File file2, List list) {
        boolean z4 = $assertionsDisabled;
        if (!z4 && !file.exists()) {
            StringBuffer stringBuffer = new StringBuffer("File \"");
            stringBuffer.append(file.getAbsolutePath());
            stringBuffer.append("\" does not exist.");
            throw new AssertionError(stringBuffer.toString());
        }
        if (!z4 && !file2.exists()) {
            StringBuffer stringBuffer2 = new StringBuffer("File \"");
            stringBuffer2.append(file2.getAbsolutePath());
            stringBuffer2.append("\" does not exist.");
            throw new AssertionError(stringBuffer2.toString());
        }
        try {
            streamsAsXsb(new FileInputStream(file), file.getName(), new FileInputStream(file2), file2.getName(), list);
        } catch (FileNotFoundException | IOException unused) {
        }
    }

    private static boolean isDiffIndex() {
        String property = SystemProperties.getProperty("xmlbeans.diff.diffIndex");
        if (property == null) {
            return true;
        }
        return (SessionDescription.SUPPORTED_SDP_VERSION.equals(property) || "false".equalsIgnoreCase(property)) ? false : true;
    }

    public static void jarsAsTypeSystems(JarFile jarFile, JarFile jarFile2, List list) {
        Enumeration<JarEntry> enumerationEntries = jarFile.entries();
        Enumeration<JarEntry> enumerationEntries2 = jarFile2.entries();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        while (enumerationEntries.hasMoreElements()) {
            JarEntry jarEntryNextElement = enumerationEntries.nextElement();
            String name = jarEntryNextElement.getName();
            StringBuffer stringBuffer = new StringBuffer("schema");
            stringBuffer.append(SchemaTypeSystemImpl.METADATA_PACKAGE_GEN);
            stringBuffer.append("/system/s");
            if (name.startsWith(stringBuffer.toString()) && name.endsWith(".xsb")) {
                arrayList.add(jarEntryNextElement);
            }
        }
        while (enumerationEntries2.hasMoreElements()) {
            JarEntry jarEntryNextElement2 = enumerationEntries2.nextElement();
            String name2 = jarEntryNextElement2.getName();
            StringBuffer stringBuffer2 = new StringBuffer("schema");
            stringBuffer2.append(SchemaTypeSystemImpl.METADATA_PACKAGE_GEN);
            stringBuffer2.append("/system/s");
            if (name2.startsWith(stringBuffer2.toString()) && name2.endsWith(".xsb")) {
                arrayList2.add(jarEntryNextElement2);
            }
        }
        ZipEntry[] zipEntryArr = (ZipEntry[]) arrayList.toArray(new ZipEntry[arrayList.size()]);
        ZipEntry[] zipEntryArr2 = (ZipEntry[]) arrayList2.toArray(new ZipEntry[arrayList2.size()]);
        ZipEntryNameComparator zipEntryNameComparator = new ZipEntryNameComparator();
        Arrays.sort(zipEntryArr, zipEntryNameComparator);
        Arrays.sort(zipEntryArr2, zipEntryNameComparator);
        int i10 = 0;
        int i11 = 0;
        while (i10 < zipEntryArr.length && i11 < zipEntryArr2.length) {
            String name3 = zipEntryArr[i10].getName();
            String name4 = zipEntryArr2[i11].getName();
            int iCompareTo = name3.compareTo(name4);
            if (iCompareTo == 0) {
                zipEntriesAsXsb(zipEntryArr[i10], jarFile, zipEntryArr2[i11], jarFile2, list);
                i10++;
            } else if (iCompareTo < 0) {
                StringBuffer stringBuffer3 = new StringBuffer("Jar \"");
                stringBuffer3.append(jarFile.getName());
                stringBuffer3.append("\" contains an extra file: \"");
                stringBuffer3.append(name3);
                stringBuffer3.append("\"");
                list.add(stringBuffer3.toString());
                i10++;
            } else if (iCompareTo > 0) {
                StringBuffer stringBuffer4 = new StringBuffer("Jar \"");
                stringBuffer4.append(jarFile2.getName());
                stringBuffer4.append("\" contains an extra file: \"");
                stringBuffer4.append(name4);
                stringBuffer4.append("\"");
                list.add(stringBuffer4.toString());
            }
            i11++;
        }
        while (i10 < zipEntryArr.length) {
            StringBuffer stringBuffer5 = new StringBuffer("Jar \"");
            stringBuffer5.append(jarFile.getName());
            stringBuffer5.append("\" contains an extra file: \"");
            stringBuffer5.append(zipEntryArr[i10].getName());
            stringBuffer5.append("\"");
            list.add(stringBuffer5.toString());
            i10++;
        }
        while (i11 < zipEntryArr2.length) {
            StringBuffer stringBuffer6 = new StringBuffer("Jar \"");
            stringBuffer6.append(jarFile2.getName());
            stringBuffer6.append("\" contains an extra file: \"");
            stringBuffer6.append(zipEntryArr2[i11].getName());
            stringBuffer6.append("\"");
            list.add(stringBuffer6.toString());
            i11++;
        }
    }

    public static void main(String[] strArr) {
        if (strArr.length != 2) {
            PrintStream printStream = System.out;
            printStream.println("Usage: diff <jarname1> <jarname2> to compare two jars");
            printStream.println("  or   diff <dirname1> <dirname2> to compare two dirs");
            return;
        }
        File file = new File(strArr[0]);
        if (!file.exists()) {
            PrintStream printStream2 = System.out;
            StringBuffer stringBuffer = new StringBuffer("File \"");
            stringBuffer.append(strArr[0]);
            stringBuffer.append("\" not found.");
            printStream2.println(stringBuffer.toString());
            return;
        }
        File file2 = new File(strArr[1]);
        if (!file2.exists()) {
            PrintStream printStream3 = System.out;
            StringBuffer stringBuffer2 = new StringBuffer("File \"");
            stringBuffer2.append(strArr[1]);
            stringBuffer2.append("\" not found.");
            printStream3.println(stringBuffer2.toString());
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (file.isDirectory()) {
            if (!file2.isDirectory()) {
                System.out.println("Both parameters have to be directories if the first parameter is a directory.");
                return;
            }
            dirsAsTypeSystems(file, file2, arrayList);
        } else if (file2.isDirectory()) {
            System.out.println("Both parameters have to be jar files if the first parameter is a jar file.");
            return;
        } else {
            try {
                jarsAsTypeSystems(new JarFile(file), new JarFile(file2), arrayList);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        if (arrayList.size() < 1) {
            System.out.println("No differences encountered.");
            return;
        }
        System.out.println("Differences:");
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            System.out.println(arrayList.get(i10).toString());
        }
    }

    public static void readersAsText(Reader reader, String str, Reader reader2, String str2, List list) throws IOException {
        org.apache.xmlbeans.impl.util.Diff.readersAsText(reader, str, reader2, str2, list);
    }

    public static void streamsAsXsb(InputStream inputStream, String str, InputStream inputStream2, String str2, List list) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        XsbDumper.dump(inputStream, "", new PrintStream(byteArrayOutputStream));
        XsbDumper.dump(inputStream2, "", new PrintStream(byteArrayOutputStream2));
        inputStream.close();
        inputStream2.close();
        readersAsText(new StringReader(byteArrayOutputStream.toString()), str, new StringReader(byteArrayOutputStream2.toString()), str2, list);
    }

    public static void zipEntriesAsXsb(ZipEntry zipEntry, JarFile jarFile, ZipEntry zipEntry2, JarFile jarFile2, List list) {
        try {
            streamsAsXsb(jarFile.getInputStream(zipEntry), zipEntry.getName(), jarFile2.getInputStream(zipEntry2), zipEntry2.getName(), list);
        } catch (IOException unused) {
        }
    }
}
