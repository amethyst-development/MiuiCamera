package n3;

import A.B2;
import A.C0644w3;
import A.X;
import A3.H2;
import L0.C0917i;
import android.graphics.Bitmap;
import android.net.Uri;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import h.C2661c;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlSerializer;
import w7.C3593b;

/* JADX INFO: renamed from: n3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2996a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f26660a;

    static {
        String str = com.android.camera.litegallery.b.f15543a;
        f26660a = "LGal_".concat("DngXmpUtils");
    }

    public static void a(XmlSerializer xmlSerializer, long j10, int i10, int i11) {
        try {
            xmlSerializer.startTag(null, "thumb");
            xmlSerializer.attribute(null, SessionDescription.ATTR_LENGTH, String.valueOf(j10));
            xmlSerializer.attribute(null, "width", String.valueOf(i10));
            xmlSerializer.attribute(null, "height", String.valueOf(i11));
            xmlSerializer.endTag(null, "thumb");
        } catch (IOException e) {
            Log.e(f26660a, X.h(e, new StringBuilder("appendXmpMeta: ")), new Object[0]);
        }
    }

    public static Bitmap b(Uri uri) {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        try {
            System.currentTimeMillis();
            throw null;
        } catch (C2661c e) {
            Log.d(f26660a, "XMP parse error: " + e, new Object[0]);
            return null;
        }
    }

    public static byte[] c(int i10) {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.putInt(i10);
        return byteBufferOrder.array();
    }

    public static short d(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[2];
        inputStream.read(bArr);
        return ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).getShort();
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static void e(File file, C2997b c2997b, byte[] bArr, byte[] bArr2) {
        FileInputStream fileInputStream;
        long length;
        String str = f26660a;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                length = file.length();
            } finally {
            }
        } catch (IOException e) {
            Log.d(str, X.h(e, new StringBuilder("Could not parse file: ")), new Object[0]);
            return;
        }
        if (fileInputStream.read() == 73 && fileInputStream.read() == 73 && fileInputStream.read() == 42) {
            fileInputStream.read();
            short sD = d(fileInputStream);
            Log.d(str, "parseDNG offset: " + ((int) sD), new Object[0]);
            fileInputStream.skip((long) (sD + (-6)));
            short sD2 = d(fileInputStream);
            Log.d(str, "parseDNG ifd0_entries: " + ((int) sD2), new Object[0]);
            int i10 = sD2 * 12;
            int i11 = sD + 2 + i10;
            byte[] bArr3 = new byte[i10];
            fileInputStream.read(bArr3);
            ArrayList arrayListF = f(sD2, bArr3);
            C2997b c2997b2 = (C2997b) arrayListF.get(sD2 - 1);
            int iA = c2997b2.a();
            Log.d(str, "parseDNG lastDataByteCounts: " + iA, new Object[0]);
            if (iA <= 4) {
                throw new RuntimeException("parseDNG lastDataByteCounts <= 4");
            }
            int i12 = c2997b2.d;
            Log.d(str, "parseDNG lastDataOffset: " + i12, new Object[0]);
            int i13 = (i12 + iA) - i11;
            byte[] bArr4 = new byte[i13];
            fileInputStream.read(bArr4);
            h(arrayListF, i11, bArr4, c2997b);
            int i14 = (int) (length - ((long) (i11 + i13)));
            byte[] bArr5 = new byte[i14];
            fileInputStream.read(bArr5);
            Log.d(str, "parseDNG dngDataLength: " + i14, new Object[0]);
            g(arrayListF, c2997b);
            fileInputStream.close();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                fileOutputStream.write(73);
                fileOutputStream.write(73);
                fileOutputStream.write(42);
                fileOutputStream.write(0);
                fileOutputStream.write(c(sD));
                ByteBuffer byteBufferOrder = ByteBuffer.allocate(2).order(ByteOrder.LITTLE_ENDIAN);
                byteBufferOrder.putShort((short) (sD2 + 1));
                fileOutputStream.write(byteBufferOrder.array());
                i(fileOutputStream, arrayListF);
                fileOutputStream.write(bArr4);
                fileOutputStream.write(bArr);
                fileOutputStream.write(bArr5);
                fileOutputStream.write(bArr2);
                fileOutputStream.flush();
                fileOutputStream.close();
                Log.d(str, "parseDNG done", new Object[0]);
                fileInputStream.close();
                return;
            } finally {
            }
            Log.d(str, X.h(e, new StringBuilder("Could not parse file: ")), new Object[0]);
            return;
        }
        Log.e(str, "parseDNG not dng", new Object[0]);
        fileInputStream.close();
    }

    public static ArrayList f(int i10, byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        for (int i11 = 0; i11 < i10; i11++) {
            C2997b c2997b = new C2997b();
            c2997b.f26661a = byteBufferOrder.getShort();
            c2997b.b = byteBufferOrder.getShort();
            c2997b.f26662c = byteBufferOrder.getInt();
            c2997b.d = byteBufferOrder.getInt();
            arrayList.add(c2997b);
        }
        return arrayList;
    }

    public static void g(ArrayList arrayList, C2997b c2997b) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C2997b c2997b2 = (C2997b) it.next();
            if (c2997b2.f26661a == 273) {
                c2997b2.d = c2997b.a() + c2997b2.d + 12;
            } else if (c2997b2.a() > 4) {
                c2997b2.d += 12;
            }
        }
        C2997b c2997b3 = (C2997b) H2.f(1, arrayList);
        int iA = c2997b3.a();
        String str = f26660a;
        Log.d(str, C0644w3.i("parseDNG lastDataByteCounts: ", iA), new Object[0]);
        int i10 = c2997b3.d;
        Log.d(str, C0644w3.i("parseDNG lastDataOffset: ", i10), new Object[0]);
        c2997b.d = iA + i10;
        arrayList.add(c2997b);
    }

    public static void h(ArrayList arrayList, int i10, byte[] bArr, C2997b c2997b) {
        C2997b c2997b2 = (C2997b) arrayList.stream().filter(new C0917i(6)).findFirst().orElse(null);
        if (c2997b2 != null) {
            int iA = c2997b2.a();
            int i11 = c2997b2.d - i10;
            int i12 = iA + i11;
            Log.d(f26660a, B2.e(i11, i12, "reInitTileOffsetIfNeed first: ", ", last: "), new Object[0]);
            byte[] bArrC = new byte[4];
            int iA2 = c2997b.a();
            while (i11 < i12) {
                System.arraycopy(bArr, i11, bArrC, 0, 4);
                bArrC = c(ByteBuffer.wrap(bArrC).order(ByteOrder.LITTLE_ENDIAN).getInt() + iA2 + 12);
                System.arraycopy(bArrC, 0, bArr, i11, 4);
                i11 += 4;
            }
        }
    }

    public static void i(FileOutputStream fileOutputStream, ArrayList arrayList) throws IOException {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C2997b c2997b = (C2997b) it.next();
            short s9 = (short) c2997b.f26661a;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(2);
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            ByteBuffer byteBufferOrder = byteBufferAllocate.order(byteOrder);
            byteBufferOrder.putShort(s9);
            fileOutputStream.write(byteBufferOrder.array());
            short s10 = (short) c2997b.b;
            ByteBuffer byteBufferOrder2 = ByteBuffer.allocate(2).order(byteOrder);
            byteBufferOrder2.putShort(s10);
            fileOutputStream.write(byteBufferOrder2.array());
            fileOutputStream.write(c(c2997b.f26662c));
            fileOutputStream.write(c(c2997b.d));
        }
    }
}
