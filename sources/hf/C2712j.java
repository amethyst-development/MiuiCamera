package hf;

import A3.C0671c2;
import Cg.p;
import Eg.J;
import We.s;
import Xe.u;
import hf.C2708f;
import hf.C2708f.b;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: renamed from: hf.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public class C2712j extends C0671c2 {
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static void H(File file, File file2, boolean z4) {
        if (!file.exists()) {
            throw new C2714l(file, null, "The source file doesn't exist.");
        }
        if (file2.exists()) {
            if (!z4) {
                throw new C2705c(file, file2, "The destination file already exists.");
            }
            if (!file2.delete()) {
                throw new C2705c(file, file2, "Tried to overwrite the destination, but failed to delete it.");
            }
        }
        if (file.isDirectory()) {
            if (!file2.mkdirs()) {
                throw new C2707e(file, file2, "Failed to create target directory.");
            }
            return;
        }
        File parentFile = file2.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                Ae.b.g(fileInputStream, fileOutputStream, 8192);
                J.b(fileOutputStream, null);
                J.b(fileInputStream, null);
            } finally {
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                J.b(fileInputStream, th2);
                throw th3;
            }
        }
    }

    public static boolean I(File file) {
        kotlin.jvm.internal.l.f(file, "<this>");
        C2708f.b bVar = P(file, EnumC2709g.b).new b();
        while (true) {
            boolean z4 = true;
            while (bVar.hasNext()) {
                File next = bVar.next();
                if (!next.delete() && next.exists()) {
                    z4 = false;
                } else {
                    if (z4) {
                        break;
                    }
                    z4 = false;
                }
            }
            return z4;
        }
    }

    public static String J(File file) {
        kotlin.jvm.internal.l.f(file, "<this>");
        String name = file.getName();
        kotlin.jvm.internal.l.e(name, "getName(...)");
        return p.k0(NameUtil.PERIOD, name, "");
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, java.util.List] */
    public static final C2706d K(C2706d c2706d) {
        File file = c2706d.f22489a;
        ?? r62 = c2706d.b;
        ArrayList arrayList = new ArrayList(r62.size());
        for (File file2 : r62) {
            String name = file2.getName();
            if (kotlin.jvm.internal.l.a(name, ".")) {
                s sVar = s.f9920a;
            } else if (!kotlin.jvm.internal.l.a(name, "..")) {
                arrayList.add(file2);
            } else if (arrayList.isEmpty() || kotlin.jvm.internal.l.a(((File) u.c0(arrayList)).getName(), "..")) {
                arrayList.add(file2);
            }
        }
        return new C2706d(file, arrayList);
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static byte[] L(File file) {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new OutOfMemoryError("File " + file + " is too big (" + length + " bytes) to fit in memory.");
            }
            int i10 = (int) length;
            byte[] bArrCopyOf = new byte[i10];
            int i11 = i10;
            int i12 = 0;
            while (i11 > 0) {
                int i13 = fileInputStream.read(bArrCopyOf, i12, i11);
                if (i13 < 0) {
                    break;
                }
                i11 -= i13;
                i12 += i13;
            }
            if (i11 > 0) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i12);
                kotlin.jvm.internal.l.e(bArrCopyOf, "copyOf(...)");
            } else {
                int i14 = fileInputStream.read();
                if (i14 != -1) {
                    C2704b c2704b = new C2704b(8193);
                    c2704b.write(i14);
                    Ae.b.g(fileInputStream, c2704b, 8192);
                    int size = c2704b.size() + i10;
                    if (size < 0) {
                        throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                    }
                    byte[] bArrA = c2704b.a();
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, size);
                    kotlin.jvm.internal.l.e(bArrCopyOf, "copyOf(...)");
                    Jg.i.e(bArrA, bArrCopyOf, i10, 0, c2704b.size());
                }
            }
            J.b(fileInputStream, null);
            return bArrCopyOf;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                J.b(fileInputStream, th2);
                throw th3;
            }
        }
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static String M(File file, Charset charset) {
        kotlin.jvm.internal.l.f(file, "<this>");
        kotlin.jvm.internal.l.f(charset, "charset");
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            StringWriter stringWriter = new StringWriter();
            char[] cArr = new char[8192];
            for (int i10 = inputStreamReader.read(cArr); i10 >= 0; i10 = inputStreamReader.read(cArr)) {
                stringWriter.write(cArr, 0, i10);
            }
            String string = stringWriter.toString();
            kotlin.jvm.internal.l.e(string, "toString(...)");
            J.b(inputStreamReader, null);
            return string;
        } finally {
        }
    }

    public static File N(File file, String str) {
        File file2 = new File(str);
        String path = file2.getPath();
        kotlin.jvm.internal.l.e(path, "getPath(...)");
        if (C0671c2.k(path) > 0) {
            return file2;
        }
        String string = file.toString();
        kotlin.jvm.internal.l.e(string, "toString(...)");
        if (string.length() != 0) {
            char c6 = File.separatorChar;
            if (!p.S(string, c6)) {
                return new File(string + c6 + file2);
            }
        }
        return new File(string + file2);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006e  */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String O(File file, File file2) {
        C2706d c2706dK = K(C0671c2.E(file));
        C2706d c2706dK2 = K(C0671c2.E(file2));
        String string = null;
        if (c2706dK.f22489a.equals(c2706dK2.f22489a)) {
            ?? r12 = c2706dK2.b;
            int size = r12.size();
            ?? r02 = c2706dK.b;
            int size2 = r02.size();
            int iMin = Math.min(size2, size);
            int i10 = 0;
            while (i10 < iMin && kotlin.jvm.internal.l.a(r02.get(i10), r12.get(i10))) {
                i10++;
            }
            StringBuilder sb2 = new StringBuilder();
            int i11 = size - 1;
            if (i10 <= i11) {
                while (!kotlin.jvm.internal.l.a(((File) r12.get(i11)).getName(), "..")) {
                    sb2.append("..");
                    if (i11 != i10) {
                        sb2.append(File.separatorChar);
                    }
                    if (i11 != i10) {
                        i11--;
                    } else {
                        if (i10 < size2) {
                            if (i10 < size) {
                                sb2.append(File.separatorChar);
                            }
                            List listP = u.P((Iterable) r02, i10);
                            String separator = File.separator;
                            kotlin.jvm.internal.l.e(separator, "separator");
                            u.Y(listP, sb2, separator, (124 & 4) != 0 ? "" : null, (124 & 8) != 0 ? "" : null, -1, "...", (124 & 64) != 0 ? null : null);
                        }
                        string = sb2.toString();
                    }
                }
            } else {
                if (i10 < size2) {
                }
                string = sb2.toString();
            }
        }
        if (string != null) {
            return string;
        }
        throw new IllegalArgumentException("this and base files have different roots: " + file + " and " + file2 + NameUtil.PERIOD);
    }

    public static final C2708f P(File file, EnumC2709g direction) {
        kotlin.jvm.internal.l.f(file, "<this>");
        kotlin.jvm.internal.l.f(direction, "direction");
        return new C2708f(file, direction, null, Integer.MAX_VALUE);
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static void Q(File file, String text, Charset charset) {
        kotlin.jvm.internal.l.f(text, "text");
        kotlin.jvm.internal.l.f(charset, "charset");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            R(fileOutputStream, text, charset);
            s sVar = s.f9920a;
            J.b(fileOutputStream, null);
        } finally {
        }
    }

    public static final void R(FileOutputStream fileOutputStream, String text, Charset charset) throws IOException {
        kotlin.jvm.internal.l.f(text, "text");
        kotlin.jvm.internal.l.f(charset, "charset");
        if (text.length() < 16384) {
            byte[] bytes = text.getBytes(charset);
            kotlin.jvm.internal.l.e(bytes, "getBytes(...)");
            fileOutputStream.write(bytes);
            return;
        }
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        CharsetEncoder charsetEncoderOnUnmappableCharacter = charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        CharBuffer charBufferAllocate = CharBuffer.allocate(8192);
        kotlin.jvm.internal.l.c(charsetEncoderOnUnmappableCharacter);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8192 * ((int) Math.ceil(charsetEncoderOnUnmappableCharacter.maxBytesPerChar())));
        kotlin.jvm.internal.l.e(byteBufferAllocate, "allocate(...)");
        int i10 = 0;
        int i11 = 0;
        while (i10 < text.length()) {
            int iMin = Math.min(8192 - i11, text.length() - i10);
            int i12 = i10 + iMin;
            char[] cArrArray = charBufferAllocate.array();
            kotlin.jvm.internal.l.e(cArrArray, "array(...)");
            text.getChars(i10, i12, cArrArray, i11);
            charBufferAllocate.limit(iMin + i11);
            i11 = 1;
            if (!charsetEncoderOnUnmappableCharacter.encode(charBufferAllocate, byteBufferAllocate, i12 == text.length()).isUnderflow()) {
                throw new IllegalStateException("Check failed.");
            }
            fileOutputStream.write(byteBufferAllocate.array(), 0, byteBufferAllocate.position());
            if (charBufferAllocate.position() != charBufferAllocate.limit()) {
                charBufferAllocate.put(0, charBufferAllocate.get());
            } else {
                i11 = 0;
            }
            charBufferAllocate.clear();
            byteBufferAllocate.clear();
            i10 = i12;
        }
    }
}
