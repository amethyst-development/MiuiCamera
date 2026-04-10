package org.apache.xmlbeans.impl.tool;

import A.W;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.apache.xmlbeans.impl.common.IOUtil;

/* JADX INFO: loaded from: classes7.dex */
public class SchemaResourceManager extends BaseSchemaResourceManager {
    private File _directory;

    public SchemaResourceManager(File file) {
        this._directory = file;
        init();
    }

    private static List collectXSDFiles(File[] fileArr) {
        ArrayList arrayList = new ArrayList();
        for (File file : fileArr) {
            if (file.isDirectory()) {
                arrayList.addAll(collectXSDFiles(file.listFiles(new FileFilter() { // from class: org.apache.xmlbeans.impl.tool.SchemaResourceManager.1
                    @Override // java.io.FileFilter
                    public boolean accept(File file2) {
                        return file2.isDirectory() || (file2.isFile() && file2.getName().endsWith(".xsd"));
                    }
                })));
            } else {
                arrayList.add(file);
            }
        }
        return arrayList;
    }

    private static boolean isInDirectory(File file, File file2) {
        if (file == null) {
            return false;
        }
        if (file.equals(file2)) {
            return true;
        }
        return isInDirectory(file.getParentFile(), file2);
    }

    private static boolean looksLikeURL(String str) {
        return str.startsWith("http:") || str.startsWith("https:") || str.startsWith("ftp:") || str.startsWith("file:");
    }

    public static void main(String[] strArr) throws Throwable {
        if (strArr.length == 0) {
            printUsage();
            System.exit(0);
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add("h");
        hashSet.add("help");
        hashSet.add("usage");
        hashSet.add("license");
        hashSet.add("version");
        hashSet.add("sync");
        hashSet.add("refresh");
        hashSet.add("recurse");
        HashSet hashSet2 = new HashSet();
        hashSet2.add("dir");
        CommandLine commandLine = new CommandLine(strArr, hashSet, hashSet2);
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
        String[] strArrArgs = commandLine.args();
        boolean z4 = commandLine.getOpt("sync") != null;
        boolean z7 = commandLine.getOpt("refresh") != null;
        boolean z10 = commandLine.getOpt("recurse") != null;
        String opt = commandLine.getOpt("dir");
        if (opt == null) {
            opt = ".";
        }
        File file = new File(opt);
        try {
            SchemaResourceManager schemaResourceManager = new SchemaResourceManager(file);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i10 = 0; i10 < strArrArgs.length; i10++) {
                if (looksLikeURL(strArrArgs[i10])) {
                    arrayList.add(strArrArgs[i10]);
                } else {
                    arrayList2.add(new File(file, strArrArgs[i10]));
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                File file2 = (File) it.next();
                if (!isInDirectory(file2, file)) {
                    PrintStream printStream2 = System.err;
                    StringBuffer stringBuffer2 = new StringBuffer("File not within directory: ");
                    stringBuffer2.append(file2);
                    printStream2.println(stringBuffer2.toString());
                    it.remove();
                }
            }
            List listCollectXSDFiles = collectXSDFiles((File[]) arrayList2.toArray(new File[0]));
            String[] strArr2 = (String[]) arrayList.toArray(new String[0]);
            String[] strArrRelativeFilenames = relativeFilenames((File[]) listCollectXSDFiles.toArray(new File[0]), file);
            if (strArr2.length + strArrRelativeFilenames.length > 0) {
                schemaResourceManager.process(strArr2, strArrRelativeFilenames, z4, z7, z10);
            } else {
                schemaResourceManager.processAll(z4, z7, z10);
            }
            schemaResourceManager.writeCache();
            System.exit(0);
        } catch (IllegalStateException e) {
            if (e.getMessage() != null) {
                System.out.println(e.getMessage());
            } else {
                e.printStackTrace();
            }
            System.exit(1);
        }
    }

    public static void printUsage() {
        PrintStream printStream = System.out;
        W.j(printStream, "Maintains \"xsdownload.xml\", an index of locally downloaded .xsd files", "usage: sdownload [-dir directory] [-refresh] [-recurse] [-sync] [url/file...]", "", "URLs that are specified are downloaded if they aren't already cached.");
        W.j(printStream, "In addition:", "  -dir specifies the directory for the xsdownload.xml file (default .).", "  -sync synchronizes the index to any local .xsd files in the tree.", "  -recurse recursively downloads imported and included .xsd files.");
        printStream.println("  -refresh redownloads all indexed .xsd files.");
        printStream.println("If no files or URLs are specified, all indexed files are relevant.");
    }

    private static String relativeFilename(File file, File file2) {
        if (file == null || file.equals(file2)) {
            return ".";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(relativeFilename(file.getParentFile(), file2));
        stringBuffer.append("/");
        stringBuffer.append(file.getName());
        return stringBuffer.toString();
    }

    private static String[] relativeFilenames(File[] fileArr, File file) {
        String[] strArr = new String[fileArr.length];
        for (int i10 = 0; i10 < fileArr.length; i10++) {
            strArr[i10] = relativeFilename(fileArr[i10], file);
        }
        return strArr;
    }

    @Override // org.apache.xmlbeans.impl.tool.BaseSchemaResourceManager
    public void deleteFile(String str) {
        new File(this._directory, str).delete();
    }

    @Override // org.apache.xmlbeans.impl.tool.BaseSchemaResourceManager
    public boolean fileExists(String str) {
        return new File(this._directory, str).exists();
    }

    @Override // org.apache.xmlbeans.impl.tool.BaseSchemaResourceManager
    public String[] getAllXSDFilenames() {
        return relativeFilenames((File[]) collectXSDFiles(new File[]{this._directory}).toArray(new File[0]), this._directory);
    }

    @Override // org.apache.xmlbeans.impl.tool.BaseSchemaResourceManager
    public InputStream inputStreamForFile(String str) throws IOException {
        return new FileInputStream(new File(this._directory, str));
    }

    @Override // org.apache.xmlbeans.impl.tool.BaseSchemaResourceManager
    public void warning(String str) {
        System.out.println(str);
    }

    @Override // org.apache.xmlbeans.impl.tool.BaseSchemaResourceManager
    public void writeInputStreamToFile(InputStream inputStream, String str) throws IOException {
        File file = new File(this._directory, str);
        File parentFile = file.getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        IOUtil.copyCompletely(inputStream, new FileOutputStream(file));
    }
}
