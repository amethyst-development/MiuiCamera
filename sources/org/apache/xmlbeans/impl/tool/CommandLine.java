package org.apache.xmlbeans.impl.tool;

import A.C0542c0;
import java.io.File;
import java.io.PrintStream;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.impl.common.IOUtil;

/* JADX INFO: loaded from: classes7.dex */
public class CommandLine {
    private static final File[] EMPTY_FILEARRAY = new File[0];
    private static final URL[] EMPTY_URLARRAY = new URL[0];
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$tool$CommandLine;
    private String[] _args;
    private String[] _badopts;
    private File _baseDir;
    private List _files;
    private Map _options;
    private List _urls;

    public CommandLine(String[] strArr, Collection collection, Collection collection2) {
        if (collection == null || collection2 == null) {
            throw new IllegalArgumentException("collection required (use Collections.EMPTY_SET if no options)");
        }
        this._options = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i10 = 0;
        while (i10 < strArr.length) {
            if (strArr[i10].indexOf(45) == 0) {
                String strSubstring = strArr[i10].substring(1);
                String str = "";
                if (!collection.contains(strSubstring)) {
                    if (collection2.contains(strSubstring)) {
                        int i11 = i10 + 1;
                        if (i11 < strArr.length) {
                            str = strArr[i11];
                            i10 = i11;
                        }
                    } else {
                        arrayList.add(strArr[i10]);
                        str = null;
                    }
                }
                this._options.put(strSubstring, str);
            } else {
                arrayList2.add(strArr[i10]);
            }
            i10++;
        }
        this._badopts = (String[]) arrayList.toArray(new String[arrayList.size()]);
        this._args = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    private static List collectFiles(File[] fileArr) {
        ArrayList arrayList = new ArrayList();
        for (File file : fileArr) {
            if (file.isDirectory()) {
                arrayList.addAll(collectFiles(file.listFiles()));
            } else {
                arrayList.add(file);
            }
        }
        return arrayList;
    }

    private List getFileList() {
        if (this._files == null) {
            String[] strArrArgs = args();
            File[] fileArr = new File[strArrArgs.length];
            boolean z4 = false;
            for (int i10 = 0; i10 < strArrArgs.length; i10++) {
                File file = new File(strArrArgs[i10]);
                fileArr[i10] = file;
                if (z4 || this._baseDir != null) {
                    URI uri = file.toURI();
                    File file2 = this._baseDir;
                    if (file2 != null && file2.toURI().relativize(uri).equals(uri)) {
                        this._baseDir = null;
                        z4 = true;
                    }
                } else if (file.isDirectory()) {
                    this._baseDir = fileArr[i10];
                } else {
                    this._baseDir = fileArr[i10].getParentFile();
                }
            }
            this._files = Collections.unmodifiableList(collectFiles(fileArr));
        }
        return this._files;
    }

    private List getUrlList() {
        if (this._urls == null) {
            String[] strArrArgs = args();
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < strArrArgs.length; i10++) {
                if (looksLikeURL(strArrArgs[i10])) {
                    try {
                        arrayList.add(new URL(strArrArgs[i10]));
                    } catch (MalformedURLException e) {
                        PrintStream printStream = System.err;
                        StringBuffer stringBuffer = new StringBuffer("ignoring invalid url: ");
                        stringBuffer.append(strArrArgs[i10]);
                        stringBuffer.append(": ");
                        stringBuffer.append(e.getMessage());
                        printStream.println(stringBuffer.toString());
                    }
                }
            }
            this._urls = Collections.unmodifiableList(arrayList);
        }
        return this._urls;
    }

    private static boolean looksLikeURL(String str) {
        return str.startsWith("http:") || str.startsWith("https:") || str.startsWith("ftp:") || str.startsWith("file:");
    }

    public static void printLicense() throws Throwable {
        try {
            Class clsClass$ = class$org$apache$xmlbeans$impl$tool$CommandLine;
            if (clsClass$ == null) {
                clsClass$ = class$("org.apache.xmlbeans.impl.tool.CommandLine");
                class$org$apache$xmlbeans$impl$tool$CommandLine = clsClass$;
            }
            IOUtil.copyCompletely(clsClass$.getClassLoader().getResourceAsStream("LICENSE.txt"), System.out);
        } catch (Exception unused) {
            System.out.println("License available in this JAR in LICENSE.txt");
        }
    }

    public static void printVersion() {
        PrintStream printStream = System.out;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(XmlBeans.getVendor());
        stringBuffer.append(", ");
        stringBuffer.append(XmlBeans.getTitle());
        stringBuffer.append(".XmlBeans version ");
        stringBuffer.append(XmlBeans.getVersion());
        printStream.println(stringBuffer.toString());
    }

    public String[] args() {
        String[] strArr = this._args;
        String[] strArr2 = new String[strArr.length];
        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        return strArr2;
    }

    public File[] filesEndingWith(String str) {
        ArrayList arrayList = new ArrayList();
        for (File file : getFileList()) {
            if (file.getName().endsWith(str) && !looksLikeURL(file.getPath())) {
                arrayList.add(file);
            }
        }
        return (File[]) arrayList.toArray(EMPTY_FILEARRAY);
    }

    public String[] getBadOpts() {
        return this._badopts;
    }

    public File getBaseDir() {
        return this._baseDir;
    }

    public File[] getFiles() {
        return (File[]) getFileList().toArray(EMPTY_FILEARRAY);
    }

    public String getOpt(String str) {
        return (String) this._options.get(str);
    }

    public URL[] getURLs() {
        return (URL[]) getUrlList().toArray(EMPTY_URLARRAY);
    }
}
