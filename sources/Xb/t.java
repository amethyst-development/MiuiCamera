package Xb;

import A.B2;
import Bg.e;
import We.k;
import hf.C2705c;
import hf.C2708f;
import hf.C2708f.b;
import hf.C2710h;
import hf.C2711i;
import hf.C2712j;
import hf.C2714l;
import hf.C2716n;
import hf.EnumC2709g;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.zip.ZipFile;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes5.dex */
public final class t {
    public static final void a(File file, File file2, boolean z4) throws IOException {
        C2711i c2711i = C2711i.f22500a;
        if (!file.exists()) {
            c2711i.mo1invoke(file, new C2714l(file, null, "The source file doesn't exist."));
            throw null;
        }
        try {
            C2708f c2708fP = C2712j.P(file, EnumC2709g.f22497a);
            C2708f.b bVar = new C2708f(c2708fP.f22490a, c2708fP.b, new C2710h(c2711i), Integer.MAX_VALUE).new b();
            while (bVar.hasNext()) {
                File next = bVar.next();
                if (!next.exists()) {
                    c2711i.mo1invoke(next, new C2714l(next, null, "The source file doesn't exist."));
                    throw null;
                }
                File file3 = new File(file2, C2712j.O(next, file));
                if (file3.exists() && (!next.isDirectory() || !file3.isDirectory())) {
                    if (file3.isDirectory()) {
                        if (!C2712j.I(file3)) {
                            c2711i.mo1invoke(file3, new C2705c(next, file3, "The destination file already exists."));
                            throw null;
                        }
                    } else if (!file3.delete()) {
                        c2711i.mo1invoke(file3, new C2705c(next, file3, "The destination file already exists."));
                        throw null;
                    }
                }
                if (next.isDirectory()) {
                    file3.mkdirs();
                } else {
                    C2712j.H(next, file3, true);
                    if (file3.length() != next.length()) {
                        c2711i.mo1invoke(next, new IOException("Source file wasn't copied completely, length of destination file differs."));
                        throw null;
                    }
                }
            }
        } catch (C2716n unused) {
        }
        if (z4) {
            file2.setLastModified(file.lastModified());
        }
    }

    public static final void b(String... filePaths) {
        kotlin.jvm.internal.l.f(filePaths, "filePaths");
        for (String str : filePaths) {
            C2712j.I(new File(str));
        }
    }

    public static final void c(String filePath) {
        File[] fileArrListFiles;
        kotlin.jvm.internal.l.f(filePath, "filePath");
        File file = new File(filePath);
        if (!file.exists() || !file.isDirectory()) {
            file = null;
        }
        if (file == null || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            kotlin.jvm.internal.l.c(file2);
            C2712j.I(file2);
        }
        We.s sVar = We.s.f9920a;
    }

    public static final String d(String title, String ext) {
        CharSequence charSequenceSubSequence;
        kotlin.jvm.internal.l.f(title, "title");
        kotlin.jvm.internal.l.f(ext, "ext");
        int i10 = 0;
        char[] cArr = {NameUtil.PERIOD};
        int length = title.length() - 1;
        CharSequence charSequenceSubSequence2 = "";
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (!Xe.k.C(cArr, title.charAt(length))) {
                    charSequenceSubSequence = title.subSequence(0, length + 1);
                    break;
                }
                if (i11 < 0) {
                    break;
                }
                length = i11;
            }
            charSequenceSubSequence = "";
        } else {
            charSequenceSubSequence = "";
        }
        String string = charSequenceSubSequence.toString();
        char[] cArr2 = {NameUtil.PERIOD};
        int length2 = ext.length();
        while (true) {
            if (i10 >= length2) {
                break;
            }
            if (!Xe.k.C(cArr2, ext.charAt(i10))) {
                charSequenceSubSequence2 = ext.subSequence(i10, ext.length());
                break;
            }
            i10++;
        }
        return B2.g(string, ".", charSequenceSubSequence2.toString());
    }

    public static final String e(byte[] input) {
        kotlin.jvm.internal.l.f(input, "input");
        String string = new BigInteger(1, MessageDigest.getInstance("MD5").digest(input)).toString(16);
        kotlin.jvm.internal.l.e(string, "toString(...)");
        return Cg.p.b0(32, string);
    }

    public static final long f(File file) {
        kotlin.jvm.internal.l.f(file, "<this>");
        if (!file.isDirectory()) {
            return file.length();
        }
        e.a aVar = new e.a(Bg.w.E(C2712j.P(file, EnumC2709g.f22497a), new s(file, 0)));
        long jF = 0;
        while (aVar.hasNext()) {
            jF += f((File) aVar.next());
        }
        return jF;
    }

    public static final String g(File file) {
        String name = file.getName();
        kotlin.jvm.internal.l.e(name, "getName(...)");
        return Cg.p.m0(name, name);
    }

    public static final boolean h(String filePath) {
        kotlin.jvm.internal.l.f(filePath, "filePath");
        File file = new File(filePath);
        return file.exists() && file.isDirectory();
    }

    public static final boolean i(String filePath) {
        kotlin.jvm.internal.l.f(filePath, "filePath");
        return new File(filePath).exists();
    }

    public static final void j(String... strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (!Cg.p.Y(str)) {
                arrayList.add(str);
            }
        }
        ArrayList arrayList2 = new ArrayList(Xe.m.y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new File((String) it.next()));
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (!((File) obj).exists()) {
                arrayList3.add(obj);
            }
        }
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            ((File) it2.next()).mkdirs();
        }
    }

    public static final void k(File file) {
        Object objA;
        try {
            File canonicalFile = file.getCanonicalFile();
            File parentFile = canonicalFile.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            objA = Boolean.valueOf(canonicalFile.createNewFile());
        } catch (Throwable th2) {
            objA = We.l.a(th2);
        }
        Object obj = Boolean.FALSE;
        if (objA instanceof k.a) {
            objA = obj;
        }
    }

    public static final String l(File file) throws IOException {
        kotlin.jvm.internal.l.f(file, "<this>");
        return C2712j.M(file, Cg.a.b);
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static final void m(File file, File file2) throws IOException {
        ZipFile zipFile = new ZipFile(file);
        try {
            J.a(zipFile, file2, null);
            We.s sVar = We.s.f9920a;
            Eg.J.b(zipFile, null);
        } finally {
        }
    }

    public static final String n(String str, String suffix) {
        kotlin.jvm.internal.l.f(suffix, "suffix");
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("Path is empty");
        }
        if (Cg.p.Q(str, "..", false)) {
            throw new IllegalArgumentException("Directory traversal not allowed");
        }
        if (Cg.m.H(str, suffix, false)) {
            return str;
        }
        return null;
    }

    public static final boolean o(File file, String content) {
        Object objA;
        kotlin.jvm.internal.l.f(content, "content");
        if (content.length() <= 0) {
            file = null;
        }
        if (file != null) {
            try {
                k(file);
                C2712j.Q(file, content, Cg.a.b);
                objA = Boolean.TRUE;
            } catch (Throwable th2) {
                objA = We.l.a(th2);
            }
            Boolean bool = (Boolean) (objA instanceof k.a ? null : objA);
            if (bool != null) {
                return bool.booleanValue();
            }
        }
        return false;
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static final void p(File file, byte[] bytes) throws IOException {
        kotlin.jvm.internal.l.f(bytes, "bytes");
        k(file);
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bytes);
            We.s sVar = We.s.f9920a;
            Eg.J.b(fileOutputStream, null);
        } finally {
        }
    }
}
