package f8;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.xiaomi.onetrack.util.ab;
import f8.C2347b;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C2347b.e[] f22124c;
    public static final HashMap<Integer, C2347b.e> d;
    public static final HashMap<String, C2347b.e> e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22125a = 1;
    public final HashMap<String, C2347b.d> b = new HashMap<>();

    static {
        C2347b.e[] eVarArr = {new C2347b.e("HdrDisplayVersion", 1, 4), new C2347b.e("HdrDisplayEnable", 2, 4), new C2347b.e("HdrDisplayAdrcGain", 3, 4), new C2347b.e("HdrDisplayLuxIndex", 4, 11), new C2347b.e("HdrDisplayCaptureType", 5, 4)};
        f22124c = eVarArr;
        d = new HashMap<>();
        e = new HashMap<>();
        for (C2347b.e eVar : eVarArr) {
            d.put(Integer.valueOf(eVar.f22121a), eVar);
            e.put(eVar.b, eVar);
        }
    }

    public e(@Nullable byte[] bArr) {
        if (bArr == null) {
            return;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            try {
                b(new C2347b.C0301b(byteArrayInputStream, ByteOrder.BIG_ENDIAN));
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } finally {
            C2348c.b(byteArrayInputStream);
        }
    }

    @Nullable
    public final String a(@NonNull String str) {
        C2347b.d dVar = this.b.get(str);
        if (dVar == null) {
            return null;
        }
        return dVar.l(ByteOrder.BIG_ENDIAN);
    }

    public final void b(C2347b.C0301b c0301b) throws IOException {
        byte[] bytes = "Xiaomi\u0000".getBytes();
        byte[] bArr = new byte[bytes.length];
        c0301b.readFully(bArr);
        if (Arrays.equals(bytes, bArr)) {
            this.f22125a = c0301b.readByte();
            if (19789 != c0301b.readShort()) {
                return;
            }
            int unsignedShort = c0301b.readUnsignedShort();
            for (int i10 = 0; i10 < unsignedShort; i10++) {
                int unsignedShort2 = c0301b.readUnsignedShort();
                int unsignedShort3 = c0301b.readUnsignedShort();
                int i11 = c0301b.readInt();
                C2347b.e eVar = d.get(Integer.valueOf(unsignedShort2));
                if (eVar != null) {
                    int i12 = i11 * C2347b.f22073a0[unsignedShort3];
                    byte[] bArr2 = new byte[i12];
                    c0301b.readFully(bArr2);
                    this.b.put(eVar.b, new C2347b.d(0L, bArr2, unsignedShort3, i11));
                    if (i12 < 4) {
                        while (i12 < 4) {
                            c0301b.readByte();
                            i12++;
                        }
                    }
                }
            }
        }
    }

    public final void c(@NonNull String str, @Nullable String str2) {
        C2347b.e eVar;
        if (str2 == null || (eVar = e.get(str)) == null) {
            return;
        }
        HashMap<String, C2347b.d> map = this.b;
        int i10 = eVar.f22122c;
        if (i10 == 1) {
            map.put(str, C2347b.d.a(str2));
            return;
        }
        if (i10 != 2) {
            int i11 = 0;
            if (i10 == 3) {
                String[] strArrSplit = str2.split(ab.b, -1);
                int[] iArr = new int[strArrSplit.length];
                while (i11 < strArrSplit.length) {
                    iArr[i11] = Integer.parseInt(strArrSplit[i11]);
                    i11++;
                }
                map.put(str, C2347b.d.i(iArr, ByteOrder.BIG_ENDIAN));
                return;
            }
            if (i10 == 4) {
                String[] strArrSplit2 = str2.split(ab.b, -1);
                long[] jArr = new long[strArrSplit2.length];
                while (i11 < strArrSplit2.length) {
                    jArr[i11] = Long.parseLong(strArrSplit2[i11]);
                    i11++;
                }
                map.put(str, C2347b.d.f(jArr, ByteOrder.BIG_ENDIAN));
                return;
            }
            if (i10 != 7) {
                if (i10 == 9) {
                    String[] strArrSplit3 = str2.split(ab.b, -1);
                    int[] iArr2 = new int[strArrSplit3.length];
                    while (i11 < strArrSplit3.length) {
                        iArr2[i11] = Integer.parseInt(strArrSplit3[i11]);
                        i11++;
                    }
                    map.put(str, C2347b.d.c(iArr2, ByteOrder.BIG_ENDIAN));
                    return;
                }
                if (i10 != 11) {
                    if (i10 != 12) {
                        return;
                    }
                    String[] strArrSplit4 = str2.split(ab.b, -1);
                    double[] dArr = new double[strArrSplit4.length];
                    while (i11 < strArrSplit4.length) {
                        dArr[i11] = Double.parseDouble(strArrSplit4[i11]);
                        i11++;
                    }
                    map.put(str, C2347b.d.b(dArr, ByteOrder.BIG_ENDIAN));
                    return;
                }
                String[] strArrSplit5 = str2.split(ab.b, -1);
                int length = strArrSplit5.length;
                float[] fArr = new float[length];
                for (int i12 = 0; i12 < strArrSplit5.length; i12++) {
                    fArr[i12] = Float.parseFloat(strArrSplit5[i12]);
                }
                ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C2347b.f22073a0[11] * length]);
                byteBufferWrap.order(byteOrder);
                while (i11 < length) {
                    byteBufferWrap.putFloat(fArr[i11]);
                    i11++;
                }
                map.put(str, new C2347b.d(11, length, byteBufferWrap.array()));
                return;
            }
        }
        map.put(str, C2347b.d.d(str2));
    }

    public final void d(C2347b.c cVar) throws IOException {
        cVar.write("Xiaomi\u0000".getBytes());
        cVar.a(this.f22125a);
        cVar.c((short) 19789);
        HashMap<String, C2347b.d> map = this.b;
        cVar.c((short) map.size());
        C2347b.e[] eVarArr = f22124c;
        for (int i10 = 0; i10 < 5; i10++) {
            C2347b.e eVar = eVarArr[i10];
            C2347b.e eVar2 = e.get(eVar.b);
            C2347b.d dVar = map.get(eVar.b);
            if (eVar2 != null && dVar != null) {
                cVar.c((short) eVar2.f22121a);
                cVar.c((short) dVar.f22119a);
                cVar.b(dVar.b);
                int iN = dVar.n();
                cVar.write(dVar.d);
                if (iN < 4) {
                    while (iN < 4) {
                        cVar.a(0);
                        iN++;
                    }
                }
            }
        }
        cVar.b((int) 0);
    }
}
