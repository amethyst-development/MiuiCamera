package org.apache.xmlbeans.impl.jam.internal;

import A.C0594m2;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;
import java.util.Vector;
import org.apache.xmlbeans.impl.jam.provider.JamLogger;

/* JADX INFO: loaded from: classes7.dex */
public class DirectoryScanner {
    private Vector mDirsIncluded;
    private String[] mExcludes;
    private Vector mFilesIncluded;
    private String[] mIncludes;
    private JamLogger mLogger;
    private File mRoot;
    private boolean mCaseSensitive = true;
    private List mIncludeList = null;
    private List mExcludeList = null;
    private boolean mIsDirty = false;
    private String[] mIncludedFilesCache = null;

    public DirectoryScanner(File file, JamLogger jamLogger) {
        if (jamLogger == null) {
            throw new IllegalArgumentException("null logger");
        }
        this.mLogger = jamLogger;
        this.mRoot = file;
    }

    private boolean couldHoldIncluded(String str) {
        int i10 = 0;
        while (true) {
            String[] strArr = this.mIncludes;
            if (i10 >= strArr.length) {
                return false;
            }
            if (matchPatternStart(strArr[i10], str, this.mCaseSensitive)) {
                return true;
            }
            i10++;
        }
    }

    private boolean isExcluded(String str) {
        int i10 = 0;
        while (true) {
            String[] strArr = this.mExcludes;
            if (i10 >= strArr.length) {
                return false;
            }
            if (matchPath(strArr[i10], str, this.mCaseSensitive)) {
                return true;
            }
            i10++;
        }
    }

    private boolean isIncluded(String str) {
        int i10 = 0;
        while (true) {
            String[] strArr = this.mIncludes;
            if (i10 >= strArr.length) {
                return false;
            }
            if (matchPath(strArr[i10], str, this.mCaseSensitive)) {
                return true;
            }
            i10++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0042, code lost:
    
        if (r7 <= r4) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0044, code lost:
    
        if (r6 > r2) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0048, code lost:
    
        if (r0[r6] == '*') goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004b, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x004e, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x004f, code lost:
    
        r10 = r0[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0051, code lost:
    
        if (r10 == '*') goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0053, code lost:
    
        if (r7 > r4) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0055, code lost:
    
        if (r10 == '?') goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0057, code lost:
    
        if (r19 == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x005b, code lost:
    
        if (r10 == r1[r4]) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x005d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x005e, code lost:
    
        if (r19 != false) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x006a, code lost:
    
        if (java.lang.Character.toUpperCase(r10) == java.lang.Character.toUpperCase(r1[r4])) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x006c, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x006d, code lost:
    
        r2 = r2 - 1;
        r4 = r4 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0072, code lost:
    
        if (r7 <= r4) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0074, code lost:
    
        if (r6 > r2) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0078, code lost:
    
        if (r0[r6] == '*') goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x007a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x007b, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x007e, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x007f, code lost:
    
        if (r6 == r2) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0081, code lost:
    
        if (r7 > r4) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0083, code lost:
    
        r10 = r6 + 1;
        r11 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0087, code lost:
    
        if (r11 > r2) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x008b, code lost:
    
        if (r0[r11] != '*') goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x008e, code lost:
    
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0091, code lost:
    
        r11 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0092, code lost:
    
        if (r11 != r10) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0094, code lost:
    
        r6 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0096, code lost:
    
        r10 = (r11 - r6) - (r3 ? 1 : 0);
        r13 = (r4 - r7) + (r3 ? 1 : 0);
        r14 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x009f, code lost:
    
        if (r14 > (r13 - r10)) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00a1, code lost:
    
        r15 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00a2, code lost:
    
        if (r15 >= r10) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00a4, code lost:
    
        r3 = r0[(r6 + r15) + 1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00aa, code lost:
    
        if (r3 == r8) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00ac, code lost:
    
        if (r19 == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00b4, code lost:
    
        if (r3 == r1[(r7 + r14) + r15]) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00b7, code lost:
    
        if (r19 != false) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00c6, code lost:
    
        if (java.lang.Character.toUpperCase(r3) == java.lang.Character.toUpperCase(r1[(r7 + r14) + r15])) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00c8, code lost:
    
        r14 = r14 + 1;
        r8 = '?';
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00ce, code lost:
    
        r15 = r15 + 1;
        r8 = '?';
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00d4, code lost:
    
        r7 = r7 + r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x00d6, code lost:
    
        r7 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x00d7, code lost:
    
        if (r7 != (-1)) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x00d9, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x00da, code lost:
    
        r7 = r7 + r10;
        r6 = r11;
        r3 = true;
        r8 = '?';
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x00e0, code lost:
    
        if (r6 > r2) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x00e4, code lost:
    
        if (r0[r6] == '*') goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x00e6, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x00e7, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x00ea, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean match(String str, String str2, boolean z4) {
        char[] charArray = str.toCharArray();
        char[] charArray2 = str2.toCharArray();
        boolean z7 = true;
        int length = charArray.length - 1;
        int length2 = charArray2.length - 1;
        int i10 = 0;
        while (true) {
            char c6 = '?';
            if (i10 >= charArray.length) {
                if (length != length2) {
                    return false;
                }
                for (int i11 = 0; i11 <= length; i11++) {
                    char c10 = charArray[i11];
                    if (c10 != '?') {
                        if (z4 && c10 != charArray2[i11]) {
                            return false;
                        }
                        if (!z4 && Character.toUpperCase(c10) != Character.toUpperCase(charArray2[i11])) {
                            return false;
                        }
                    }
                }
                return true;
            }
            if (charArray[i10] != '*') {
                i10++;
                z7 = true;
            } else {
                if (length == 0) {
                    return z7;
                }
                int i12 = 0;
                int i13 = 0;
                while (true) {
                    char c11 = charArray[i12];
                    if (c11 == '*' || i13 > length2) {
                        break;
                    }
                    if (c11 != '?') {
                        if (z4 && c11 != charArray2[i13]) {
                            return false;
                        }
                        if (!z4 && Character.toUpperCase(c11) != Character.toUpperCase(charArray2[i13])) {
                            return false;
                        }
                    }
                    i12++;
                    i13++;
                }
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v3, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    private static boolean matchPath(String str, String str2, boolean z4) {
        int i10;
        String str3 = File.separator;
        int i11 = 0;
        if (str2.startsWith(str3) != str.startsWith(str3)) {
            return false;
        }
        Vector vector = tokenizePath(str);
        Vector vector2 = tokenizePath(str2);
        int i12 = 1;
        int size = vector.size() - 1;
        int size2 = vector2.size() - 1;
        int i13 = 0;
        int i14 = 0;
        while (i13 <= size && i14 <= size2) {
            String str4 = (String) vector.elementAt(i13);
            if (str4.equals("**")) {
                break;
            }
            if (!match(str4, (String) vector2.elementAt(i14), z4)) {
                return false;
            }
            i13++;
            i14++;
        }
        if (i14 > size2) {
            while (i13 <= size) {
                if (!vector.elementAt(i13).equals("**")) {
                    return false;
                }
                i13++;
            }
            return true;
        }
        if (i13 > size) {
            return false;
        }
        while (i13 <= size && i14 <= size2) {
            String str5 = (String) vector.elementAt(size);
            if (str5.equals("**")) {
                break;
            }
            if (!match(str5, (String) vector2.elementAt(size2), z4)) {
                return false;
            }
            size--;
            size2--;
        }
        if (i14 > size2) {
            while (i13 <= size) {
                if (!vector.elementAt(i13).equals("**")) {
                    return false;
                }
                i13++;
            }
            return true;
        }
        while (i13 != size && i14 <= size2) {
            int i15 = i13 + 1;
            int i16 = i15;
            while (true) {
                if (i16 > size) {
                    i16 = -1;
                    break;
                }
                if (vector.elementAt(i16).equals("**")) {
                    break;
                }
                i16++;
            }
            if (i16 == i15) {
                i13 = i15;
            } else {
                int i17 = (i16 - i13) - i12;
                int i18 = (size2 - i14) + i12;
                int i19 = i11;
                while (true) {
                    if (i19 > i18 - i17) {
                        i10 = -1;
                        break;
                    }
                    for (int i20 = i11; i20 < i17; i20++) {
                        if (!match((String) vector.elementAt(i13 + i20 + 1), (String) vector2.elementAt(i14 + i19 + i20), z4)) {
                            break;
                        }
                    }
                    i10 = i14 + i19;
                    break;
                    i19++;
                    i11 = 0;
                }
                if (i10 == -1) {
                    return false;
                }
                i14 = i10 + i17;
                i11 = 0;
                i13 = i16;
                i12 = 1;
            }
        }
        boolean z7 = i11;
        while (i13 <= size) {
            if (!vector.elementAt(i13).equals("**")) {
                return z7;
            }
            i13++;
        }
        return true;
    }

    private static boolean matchPatternStart(String str, String str2, boolean z4) {
        String str3 = File.separator;
        if (str2.startsWith(str3) != str.startsWith(str3)) {
            return false;
        }
        Vector vector = tokenizePath(str);
        Vector vector2 = tokenizePath(str2);
        int size = vector.size() - 1;
        int size2 = vector2.size() - 1;
        int i10 = 0;
        int i11 = 0;
        while (i10 <= size && i11 <= size2) {
            String str4 = (String) vector.elementAt(i10);
            if (str4.equals("**")) {
                break;
            }
            if (!match(str4, (String) vector2.elementAt(i11), z4)) {
                return false;
            }
            i10++;
            i11++;
        }
        return i11 > size2 || i10 <= size;
    }

    private void scan() throws IllegalStateException, IOException {
        if (this.mIncludes == null) {
            this.mIncludes = new String[]{"**"};
        }
        if (this.mExcludes == null) {
            this.mExcludes = new String[0];
        }
        this.mFilesIncluded = new Vector();
        this.mDirsIncluded = new Vector();
        if (isIncluded("") && !isExcluded("")) {
            this.mDirsIncluded.addElement("");
        }
        scandir(this.mRoot, "", true);
    }

    private void scandir(File file, String str, boolean z4) throws IOException {
        if (this.mLogger.isVerbose(this)) {
            JamLogger jamLogger = this.mLogger;
            StringBuffer stringBuffer = new StringBuffer("[DirectoryScanner] scanning dir ");
            stringBuffer.append(file);
            stringBuffer.append(" for '");
            stringBuffer.append(str);
            stringBuffer.append("'");
            jamLogger.verbose(stringBuffer.toString());
        }
        String[] list = file.list();
        if (list == null) {
            StringBuffer stringBuffer2 = new StringBuffer("IO error scanning directory ");
            stringBuffer2.append(file.getAbsolutePath());
            throw new IOException(stringBuffer2.toString());
        }
        for (int i10 = 0; i10 < list.length; i10++) {
            StringBuffer stringBufferJ = C0594m2.j(str);
            stringBufferJ.append(list[i10]);
            String string = stringBufferJ.toString();
            File file2 = new File(file, list[i10]);
            if (file2.isDirectory()) {
                if (isIncluded(string) && !isExcluded(string)) {
                    this.mDirsIncluded.addElement(string);
                    if (this.mLogger.isVerbose(this)) {
                        JamLogger jamLogger2 = this.mLogger;
                        StringBuffer stringBuffer3 = new StringBuffer("...including dir ");
                        stringBuffer3.append(string);
                        jamLogger2.verbose(stringBuffer3.toString());
                    }
                    StringBuffer stringBufferJ2 = C0594m2.j(string);
                    stringBufferJ2.append(File.separator);
                    scandir(file2, stringBufferJ2.toString(), z4);
                } else if (couldHoldIncluded(string)) {
                    StringBuffer stringBufferJ3 = C0594m2.j(string);
                    stringBufferJ3.append(File.separator);
                    scandir(file2, stringBufferJ3.toString(), z4);
                }
            } else if (file2.isFile() && isIncluded(string)) {
                if (!isExcluded(string)) {
                    this.mFilesIncluded.addElement(string);
                    if (this.mLogger.isVerbose(this)) {
                        JamLogger jamLogger3 = this.mLogger;
                        StringBuffer stringBuffer4 = new StringBuffer("...including ");
                        stringBuffer4.append(string);
                        stringBuffer4.append(" under '");
                        stringBuffer4.append(file);
                        jamLogger3.verbose(stringBuffer4.toString());
                    }
                } else if (this.mLogger.isVerbose(this)) {
                    JamLogger jamLogger4 = this.mLogger;
                    StringBuffer stringBuffer5 = new StringBuffer("...EXCLUDING ");
                    stringBuffer5.append(string);
                    stringBuffer5.append(" under '");
                    stringBuffer5.append(file);
                    jamLogger4.verbose(stringBuffer5.toString());
                }
            }
        }
    }

    private void setExcludes(String[] strArr) {
        if (strArr == null) {
            this.mExcludes = null;
            return;
        }
        this.mExcludes = new String[strArr.length];
        for (int i10 = 0; i10 < strArr.length; i10++) {
            String str = strArr[i10];
            char c6 = File.separatorChar;
            String strReplace = str.replace('/', c6).replace('\\', c6);
            if (strReplace.endsWith(File.separator)) {
                strReplace = strReplace.concat("**");
            }
            this.mExcludes[i10] = strReplace;
        }
    }

    private void setIncludes(String[] strArr) {
        if (strArr == null) {
            this.mIncludes = null;
            return;
        }
        this.mIncludes = new String[strArr.length];
        for (int i10 = 0; i10 < strArr.length; i10++) {
            String str = strArr[i10];
            char c6 = File.separatorChar;
            String strReplace = str.replace('/', c6).replace('\\', c6);
            if (strReplace.endsWith(File.separator)) {
                strReplace = strReplace.concat("**");
            }
            this.mIncludes[i10] = strReplace;
        }
    }

    private static Vector tokenizePath(String str) {
        Vector vector = new Vector();
        StringTokenizer stringTokenizer = new StringTokenizer(str, File.separator);
        while (stringTokenizer.hasMoreTokens()) {
            vector.addElement(stringTokenizer.nextToken());
        }
        return vector;
    }

    public void exclude(String str) {
        if (this.mExcludeList == null) {
            this.mExcludeList = new ArrayList();
        }
        this.mExcludeList.add(str);
        this.mIsDirty = true;
    }

    public String[] getIncludedFiles() throws IOException {
        String[] strArr;
        if (!this.mIsDirty && (strArr = this.mIncludedFilesCache) != null) {
            return strArr;
        }
        List list = this.mIncludeList;
        if (list != null) {
            String[] strArr2 = new String[list.size()];
            this.mIncludeList.toArray(strArr2);
            setIncludes(strArr2);
        } else {
            setIncludes(null);
        }
        List list2 = this.mExcludeList;
        if (list2 != null) {
            String[] strArr3 = new String[list2.size()];
            this.mExcludeList.toArray(strArr3);
            setExcludes(strArr3);
        } else {
            setExcludes(null);
        }
        scan();
        String[] strArr4 = new String[this.mFilesIncluded.size()];
        this.mIncludedFilesCache = strArr4;
        this.mFilesIncluded.copyInto(strArr4);
        return this.mIncludedFilesCache;
    }

    public File getRoot() {
        return this.mRoot;
    }

    public void include(String str) {
        if (this.mIncludeList == null) {
            this.mIncludeList = new ArrayList();
        }
        this.mIncludeList.add(str);
        this.mIsDirty = true;
    }

    public void setDirty() {
        this.mIsDirty = true;
    }
}
