package j8;

import android.util.Log;
import android.util.SparseArray;
import f8.C2347b;
import java.io.IOException;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.TreeMap;
import k8.b.a;

/* JADX INFO: renamed from: j8.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C2806b {
    public static final C2347b.e[] d;
    public static final HashMap<Integer, C2347b.e> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final HashMap<String, C2347b.e> f23022f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k8.b f23023a;
    public final HashMap<String, C2347b.d> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ByteOrder f23024c;

    static {
        C2347b.e[] eVarArr = {new C2347b.e("MPFVersion", 45056, 7), new C2347b.e("NumberOfImages", 45057, 4), new C2347b.e("MPEntry", 45058, 7), new C2347b.e("ImageUIDList", 45059, 7), new C2347b.e("TotalFrames", 45060, 4)};
        d = eVarArr;
        e = new HashMap<>();
        f23022f = new HashMap<>();
        for (C2347b.e eVar : eVarArr) {
            e.put(Integer.valueOf(eVar.f22121a), eVar);
            f23022f.put(eVar.b, eVar);
        }
    }

    public C2806b(byte[] bArr) {
        k8.b bVar = new k8.b();
        bVar.f23287a = new SparseArray<>();
        bVar.b = new TreeMap<>(bVar.new a());
        this.f23023a = bVar;
        this.b = new HashMap<>();
        this.f23024c = ByteOrder.BIG_ENDIAN;
        if (bArr == null) {
            return;
        }
        try {
            C2347b.f fVar = new C2347b.f(bArr);
            ByteOrder byteOrderI = C2347b.I(fVar);
            this.f23024c = byteOrderI;
            fVar.f22116c = byteOrderI;
            fVar.readShort();
            fVar.readInt();
            a(fVar);
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d9 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(C2347b.f fVar) throws IOException {
        int i10;
        int i11;
        int unsignedShort = fVar.readUnsignedShort();
        int i12 = 0;
        while (i12 < unsignedShort) {
            int unsignedShort2 = fVar.readUnsignedShort();
            int unsignedShort3 = fVar.readUnsignedShort();
            int i13 = fVar.readInt();
            long j10 = ((long) fVar.b) + 4;
            C2347b.e eVar = e.get(Integer.valueOf(unsignedShort2));
            if (eVar == null) {
                i10 = unsignedShort;
                i11 = i12;
            } else {
                int i14 = C2347b.f22073a0[unsignedShort3] * i13;
                if (i14 > 4) {
                    fVar.b(fVar.readInt());
                }
                String str = eVar.b;
                if (str.equals("MPEntry")) {
                    int i15 = i14 % 16;
                    k8.b bVar = this.f23023a;
                    if (i15 != 0) {
                        bVar.getClass();
                        Log.e("MpEntryMap", "readUidData data data.length % 16 != 0");
                        i10 = unsignedShort;
                        i11 = i12;
                        byte[] bArr = new byte[i14];
                        int i16 = fVar.b;
                        fVar.readFully(bArr);
                        this.b.put(str, new C2347b.d(i16, bArr, unsignedShort3, i13));
                        if (fVar.b != j10) {
                            fVar.b(j10);
                        }
                    } else {
                        SparseArray<Integer> sparseArray = bVar.f23287a;
                        sparseArray.clear();
                        int i17 = fVar.b;
                        int i18 = 0;
                        for (int i19 = i14 / 16; i18 < i19; i19 = i19) {
                            int i20 = unsignedShort;
                            k8.a aVar = new k8.a();
                            int i21 = i12;
                            aVar.d = 0;
                            int i22 = fVar.readInt();
                            aVar.f23285a = i22;
                            aVar.b = fVar.readInt();
                            aVar.f23286c = fVar.readInt();
                            aVar.d = fVar.readInt();
                            sparseArray.put(i22, Integer.valueOf(i18));
                            bVar.b.put(Integer.valueOf(i22), aVar);
                            Log.d("MpEntryMap", aVar.toString());
                            i18++;
                            unsignedShort = i20;
                            i12 = i21;
                        }
                        i10 = unsignedShort;
                        i11 = i12;
                        fVar.b(i17);
                        byte[] bArr2 = new byte[i14];
                        int i162 = fVar.b;
                        fVar.readFully(bArr2);
                        this.b.put(str, new C2347b.d(i162, bArr2, unsignedShort3, i13));
                        if (fVar.b != j10) {
                        }
                    }
                } else {
                    i10 = unsignedShort;
                    i11 = i12;
                    byte[] bArr22 = new byte[i14];
                    int i1622 = fVar.b;
                    fVar.readFully(bArr22);
                    this.b.put(str, new C2347b.d(i1622, bArr22, unsignedShort3, i13));
                    if (fVar.b != j10) {
                    }
                }
            }
            i12 = i11 + 1;
            unsignedShort = i10;
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        C2347b.e[] eVarArr = d;
        for (int i10 = 0; i10 < 5; i10++) {
            C2347b.e eVar = eVarArr[i10];
            C2347b.e eVar2 = f23022f.get(eVar.b);
            C2347b.d dVar = this.b.get(eVar.b);
            if (eVar2 != null && dVar != null) {
                String str = eVar2.b;
                if (str.equals("MPEntry")) {
                    sb2.append(this.f23023a.toString());
                } else {
                    sb2.append(str);
                    sb2.append(":");
                    sb2.append(dVar.l(this.f23024c));
                }
                sb2.append("\n");
            }
        }
        return "MPFInfo{" + sb2.toString() + "}";
    }
}
