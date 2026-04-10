package f8;

import Eg.J;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import f8.C2347b;
import h8.InterfaceC2691b;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.jvm.internal.l;
import m6.C2960b;

/* JADX INFO: renamed from: f8.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C2346a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f22044a = Charset.forName(C.ASCII_NAME);
    public static final SimpleDateFormat b = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.ENGLISH);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final DateTimeFormatter f22045c = DateTimeFormatter.ofPattern("SSS");
    public static J d = new C0300a();
    public static InterfaceC2691b e = null;

    /* JADX INFO: renamed from: f8.a$a, reason: collision with other inner class name */
    public class C0300a extends J {
        @Override // Eg.J
        @Nullable
        public final ArrayList<g8.c> e() {
            return null;
        }
    }

    /* JADX INFO: renamed from: f8.a$b */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte[] f22046a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ByteOrder f22047c;

        public final byte a() {
            byte[] bArr = this.f22046a;
            int i10 = this.b;
            int i11 = bArr[i10] & 255;
            this.b = i10 + 1;
            return (byte) i11;
        }

        public final int b() throws IOException {
            byte[] bArr = this.f22046a;
            int i10 = this.b;
            int i11 = bArr[i10] & 255;
            int i12 = i10 + 1;
            this.b = i12;
            int i13 = bArr[i12] & 255;
            int i14 = i10 + 2;
            this.b = i14;
            int i15 = bArr[i14] & 255;
            int i16 = i10 + 3;
            this.b = i16;
            int i17 = bArr[i16] & 255;
            this.b = i10 + 4;
            if ((i11 | i13 | i15 | i17) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f22047c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i17 << 24) + (i15 << 16) + (i13 << 8) + i11;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i11 << 24) + (i13 << 16) + (i15 << 8) + i17;
            }
            throw new IOException("Invalid byte order: " + this.f22047c);
        }

        public final int c() {
            byte[] bArr = this.f22046a;
            int i10 = this.b;
            int i11 = bArr[i10] & 255;
            int i12 = i10 + 1;
            this.b = i12;
            int i13 = bArr[i12] & 255;
            this.b = i10 + 2;
            ByteOrder byteOrder = this.f22047c;
            return byteOrder == ByteOrder.LITTLE_ENDIAN ? (i13 << 8) + i11 : byteOrder == ByteOrder.BIG_ENDIAN ? (i11 << 8) + i13 : (i11 << 8) + i13;
        }

        public final void d(int i10) {
            this.b += i10;
        }
    }

    public static void a(ByteArrayInputStream byteArrayInputStream) {
        try {
            byteArrayInputStream.close();
        } catch (IOException unused) {
        }
    }

    public static Vg.e b() {
        J j10 = d;
        if (j10 == null) {
            return null;
        }
        Vg.e eVar = new Vg.e();
        ArrayList<g8.c> arrayListE = j10.e();
        if (arrayListE != null) {
            for (g8.c iPlugin : arrayListE) {
                l.f(iPlugin, "iPlugin");
                ((ArrayList) eVar.b).add(iPlugin);
            }
        }
        eVar.c();
        return eVar;
    }

    public static C2347b c(@NonNull byte[] bArr) {
        boolean z4;
        C2960b c2960bD;
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                C2347b c2347b = new C2347b(byteArrayInputStream);
                InterfaceC2691b interfaceC2691b = e;
                if (interfaceC2691b == null || (c2960bD = interfaceC2691b.d(c2347b.d)) == null) {
                    z4 = false;
                } else {
                    c2347b.f22097i = c2960bD;
                    z4 = true;
                }
                if (z4) {
                    c2347b.f22097i.c(bArr);
                }
                byteArrayInputStream.close();
                return c2347b;
            } finally {
            }
        } catch (IOException e2) {
            Log.e("ExifHelper", "createExifInterface byte[] error", e2);
            return null;
        }
    }

    public static Pair<Integer, Integer> d(byte[] bArr) throws Exception {
        if (bArr == null || bArr.length == 0) {
            Log.d("ExifHelper", "getJpegCrcData jpegData is invalid");
            return null;
        }
        b bVar = new b();
        bVar.b = 0;
        bVar.f22047c = ByteOrder.BIG_ENDIAN;
        bVar.f22046a = bArr;
        if (bVar.a() != -1) {
            throw new IOException("Invalid marker");
        }
        if (bVar.a() != -40) {
            throw new IOException("Invalid marker");
        }
        int iMin = 0;
        while (bVar.a() == -1) {
            byte bA = bVar.a();
            if (bA == -38) {
                int i10 = bVar.b - 2;
                if (iMin == 0) {
                    iMin = Math.min(bArr.length - i10, 3000000) + i10;
                }
                return new Pair<>(Integer.valueOf(i10), Integer.valueOf(iMin));
            }
            if (bA == -30) {
                int iC = bVar.c() - 2;
                if (iC < 0) {
                    throw new IOException("Invalid length");
                }
                byte[] bytes = "MPF\u0000".getBytes(f22044a);
                int length = bytes.length;
                if (iC > length) {
                    int i11 = length - 1;
                    int i12 = bVar.b;
                    if (i11 == ((i12 + length) - 1) - i12) {
                        for (int i13 = 0; i13 < i11; i13++) {
                            if (bytes[i13] == bArr[i12 + i13]) {
                            }
                        }
                        bVar.d(length);
                        int i14 = bVar.b;
                        if (bVar.c() == 18761) {
                            bVar.f22047c = ByteOrder.LITTLE_ENDIAN;
                        } else {
                            bVar.f22047c = ByteOrder.BIG_ENDIAN;
                        }
                        bVar.d(6);
                        int iC2 = bVar.c();
                        for (int i15 = 0; i15 < iC2; i15++) {
                            if (bVar.c() == 45058) {
                                bVar.c();
                                int iB = bVar.b();
                                int iB2 = bVar.b() + i14;
                                bVar.b = iB2;
                                bVar.d(24);
                                iMin = Math.min(bVar.b() + i14, iMin);
                                bVar.b = iB2 + iB;
                                bVar.f22047c = ByteOrder.BIG_ENDIAN;
                            } else {
                                bVar.d(10);
                            }
                        }
                    }
                }
                bVar.d(iC);
                break;
            } else {
                int iC3 = bVar.c() - 2;
                if (iC3 < 0) {
                    throw new IOException("Invalid length");
                }
                bVar.d(iC3);
            }
        }
        throw new IOException("Invalid marker");
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    public static byte[] e(C2347b c2347b) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(263000);
            try {
                C2347b.c cVar = new C2347b.c(byteArrayOutputStream, c2347b.f22101m);
                try {
                    cVar.b = ByteOrder.BIG_ENDIAN;
                    cVar.write(C2347b.f22084l0);
                    cVar.c((short) -31);
                    c2347b.b0(cVar);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    cVar.close();
                    byteArrayOutputStream.close();
                    return byteArray;
                } finally {
                }
            } finally {
            }
        } catch (IOException e2) {
            Log.d("ExifHelper", "writeExifSegment error ", e2);
            return null;
        }
    }

    /* JADX DEBUG: Duplicate block (B:40:0x003d) to fix multi-entry loop: BACK_EDGE: B:40:0x003d -> B:48:0x003d */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:40:0x003d
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public static byte[] f(f8.C2347b r6, byte[] r7) {
        /*
            r0 = 0
            java.lang.String r1 = "ExifHelper"
            if (r6 != 0) goto Lb
            java.lang.String r6 = "writeImageWithExif exif is null"
            android.util.Log.e(r1, r6)
            return r0
        Lb:
            if (r7 == 0) goto L82
            int r2 = r7.length
            if (r2 != 0) goto L12
            goto L82
        L12:
            int r2 = r6.d
            r3 = 12
            if (r2 != r3) goto L24
            byte[] r0 = r6.P()     // Catch: java.io.IOException -> L1d
            goto L50
        L1d:
            r2 = move-exception
            java.lang.String r3 = "writeImageWithExif error heif"
            android.util.Log.e(r1, r3, r2)
            goto L50
        L24:
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream
            int r3 = r7.length
            r4 = 263000(0x40358, float:3.68541E-40)
            int r3 = r3 + r4
            r2.<init>(r3)
            java.io.ByteArrayInputStream r3 = new java.io.ByteArrayInputStream
            r3.<init>(r7)
            r6.O(r3, r2)     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            byte[] r0 = r2.toByteArray()     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            r2.flush()     // Catch: java.io.IOException -> L3d
        L3d:
            r2.close()     // Catch: java.io.IOException -> L40
        L40:
            a(r3)
            goto L50
        L44:
            r6 = move-exception
            goto L78
        L46:
            r4 = move-exception
            java.lang.String r5 = "writeImageWithExif error"
            android.util.Log.e(r1, r5, r4)     // Catch: java.lang.Throwable -> L44
            r2.flush()     // Catch: java.io.IOException -> L3d
            goto L3d
        L50:
            if (r0 == 0) goto L64
            int r2 = r0.length
            if (r2 != 0) goto L56
            goto L64
        L56:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r2 = "writeImageWithExif Exif Success "
            r7.<init>(r2)
            int r6 = r6.d
            A.W.l(r7, r1, r6)
            r7 = r0
            goto L77
        L64:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "user origin jpeg, data mimeType is "
            r0.<init>(r2)
            int r6 = r6.d
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            android.util.Log.e(r1, r6)
        L77:
            return r7
        L78:
            r2.flush()     // Catch: java.io.IOException -> L7b
        L7b:
            r2.close()     // Catch: java.io.IOException -> L7e
        L7e:
            a(r3)
            throw r6
        L82:
            java.lang.String r6 = "writeImageWithExif jpeg is null or length == 0"
            android.util.Log.e(r1, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: f8.C2346a.f(f8.b, byte[]):byte[]");
    }
}
