package j8;

import android.util.Log;
import f8.C2347b;
import java.io.IOException;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: j8.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C2805a extends i8.b {
    public static final byte[] b = "MPF\u0000".getBytes(C2347b.f22083k0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C2806b f23021a;

    @Override // i8.b
    public final byte[] b() {
        return null;
    }

    @Override // i8.b
    public final byte[] c() {
        return b;
    }

    @Override // i8.b
    public final byte d() {
        return (byte) -30;
    }

    @Override // i8.b
    public final String e() {
        return "MpfIdentifier";
    }

    @Override // i8.b
    public final boolean f() {
        byte[] bArr = b;
        if (bArr == null || bArr.length == 0) {
            Log.d("MpfIdentifier", "identifier is an invalid data");
            return false;
        }
        C2806b c2806b = this.f23021a;
        if (c2806b != null && c2806b.b.size() > 0) {
            return true;
        }
        Log.d("MpfIdentifier", "mpfInfo is an invalid data");
        return false;
    }

    @Override // i8.b
    public final void h(byte[] bArr) {
        this.f23021a = new C2806b(bArr);
    }

    @Override // i8.b
    public final void i(C2347b.c cVar) throws IOException {
        HashMap<String, C2347b.e> map;
        C2806b c2806b = this.f23021a;
        if (c2806b == null || c2806b.b.size() <= 0) {
            Log.d("MpfIdentifier", "MPF INFO is empty return");
            return;
        }
        byte[] bArr = b;
        int length = bArr.length + 10;
        C2806b c2806b2 = this.f23021a;
        c2806b2.getClass();
        C2347b.e[] eVarArr = C2806b.d;
        int i10 = 2;
        for (int i11 = 0; i11 < 5; i11++) {
            C2347b.e eVar = eVarArr[i11];
            C2347b.e eVar2 = C2806b.f23022f.get(eVar.b);
            C2347b.d dVar = c2806b2.b.get(eVar.b);
            if (eVar2 != null && dVar != null) {
                i10 += 12;
                int iN = dVar.n();
                if (iN > 4) {
                    i10 += iN;
                }
            }
        }
        cVar.c((short) (-30));
        cVar.c((short) (i10 + 4 + length));
        cVar.write(bArr);
        C2806b c2806b3 = this.f23021a;
        c2806b3.getClass();
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        ByteOrder byteOrder2 = c2806b3.f23024c;
        cVar.c(byteOrder2 == byteOrder ? (short) 19789 : (short) 18761);
        ByteOrder byteOrder3 = cVar.b;
        cVar.b = byteOrder2;
        cVar.c((short) 42);
        cVar.b((int) 8);
        HashMap<String, C2347b.d> map2 = c2806b3.b;
        cVar.c((short) map2.size());
        int size = (map2.size() * 12) + 14;
        C2347b.e[] eVarArr2 = C2806b.d;
        int i12 = 0;
        while (true) {
            map = C2806b.f23022f;
            if (i12 >= 5) {
                break;
            }
            C2347b.e eVar3 = eVarArr2[i12];
            C2347b.e eVar4 = map.get(eVar3.b);
            C2347b.d dVar2 = map2.get(eVar3.b);
            if (eVar4 != null && dVar2 != null) {
                cVar.c((short) eVar4.f22121a);
                cVar.c((short) dVar2.f22119a);
                cVar.b(dVar2.b);
                int iN2 = dVar2.n();
                if (iN2 > 4) {
                    cVar.b(size);
                    size += iN2;
                } else {
                    cVar.write(dVar2.d);
                    if (iN2 < 4) {
                        while (iN2 < 4) {
                            cVar.a(0);
                            iN2++;
                        }
                    }
                }
            }
            i12++;
        }
        cVar.b((int) 0);
        for (int i13 = 0; i13 < 5; i13++) {
            C2347b.e eVar5 = eVarArr2[i13];
            C2347b.e eVar6 = map.get(eVar5.b);
            C2347b.d dVar3 = map2.get(eVar5.b);
            if (eVar6 != null && dVar3 != null && dVar3.n() > 4) {
                if (eVar6.b.equals("MPEntry")) {
                    for (Map.Entry<Integer, k8.a> entry : c2806b3.f23023a.b.entrySet()) {
                        Log.d("MpEntryMap", "writeMpEntry " + entry.getValue().f23285a);
                        k8.a value = entry.getValue();
                        cVar.b(value.f23285a);
                        cVar.b(value.b);
                        cVar.b(value.f23286c);
                        cVar.b(value.d);
                    }
                } else {
                    cVar.write(dVar3.d);
                }
            }
        }
        cVar.b = byteOrder3;
    }
}
