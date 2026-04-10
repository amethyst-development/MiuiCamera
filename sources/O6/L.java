package O6;

import A.C0542c0;
import java.io.IOException;
import java.util.Arrays;
import java.util.UUID;
import z6.C3740a;
import z6.C3741b;

/* JADX INFO: loaded from: classes2.dex */
public final class L extends o<UUID> {
    public static final int[] e;

    static {
        int[] iArr = new int[127];
        e = iArr;
        Arrays.fill(iArr, -1);
        for (int i10 = 0; i10 < 10; i10++) {
            e[i10 + 48] = i10;
        }
        for (int i11 = 0; i11 < 6; i11++) {
            int[] iArr2 = e;
            int i12 = i11 + 10;
            iArr2[i11 + 97] = i12;
            iArr2[i11 + 65] = i12;
        }
    }

    public static int s0(int i10, byte[] bArr) {
        return (bArr[i10 + 3] & 255) | (bArr[i10] << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }

    @Override // J6.j
    public final Object j(J6.g gVar) {
        return new UUID(0L, 0L);
    }

    @Override // O6.o
    public final Object l0(J6.g gVar, String str) throws IOException {
        int length = str.length();
        Class<?> cls = this.f6034a;
        if (length != 36) {
            if (str.length() != 24) {
                gVar.G(cls, str, "UUID has to be represented by standard 36-char representation", new Object[0]);
                throw null;
            }
            C3740a c3740a = C3741b.f30567a;
            c3740a.getClass();
            I6.c cVar = new I6.c();
            c3740a.b(str, cVar);
            return r0(cVar.f(), gVar);
        }
        if (str.charAt(8) != '-' || str.charAt(13) != '-' || str.charAt(18) != '-' || str.charAt(23) != '-') {
            gVar.G(cls, str, "UUID has to be represented by standard 36-char representation", new Object[0]);
            throw null;
        }
        return new UUID((((long) u0(str, 0, gVar)) << 32) + ((((long) v0(str, 9, gVar)) << 16) | ((long) v0(str, 14, gVar))), ((((long) u0(str, 28, gVar)) << 32) >>> 32) | (((long) ((v0(str, 19, gVar) << 16) | v0(str, 24, gVar))) << 32));
    }

    @Override // O6.o
    public final Object m0(J6.g gVar, Object obj) throws IOException {
        if (obj instanceof byte[]) {
            return r0((byte[]) obj, gVar);
        }
        super.m0(gVar, obj);
        throw null;
    }

    public final UUID r0(byte[] bArr, J6.g gVar) throws J6.k {
        if (bArr.length != 16) {
            throw new P6.c(gVar.f3951f, C0542c0.k(new StringBuilder("Can only construct UUIDs from byte[16]; got "), " bytes", bArr.length), bArr);
        }
        return new UUID((((long) s0(0, bArr)) << 32) | ((((long) s0(4, bArr)) << 32) >>> 32), ((((long) s0(12, bArr)) << 32) >>> 32) | (((long) s0(8, bArr)) << 32));
    }

    public final int t0(String str, int i10, J6.g gVar) throws J6.k {
        int i11;
        char cCharAt = str.charAt(i10);
        char cCharAt2 = str.charAt(i10 + 1);
        int[] iArr = e;
        if (cCharAt <= 127 && cCharAt2 <= 127 && (i11 = (iArr[cCharAt] << 4) | iArr[cCharAt2]) >= 0) {
            return i11;
        }
        Class<?> cls = this.f6034a;
        if (cCharAt > 127 || iArr[cCharAt] < 0) {
            throw gVar.X(cls, str, String.format("Non-hex character '%c' (value 0x%s), not valid for UUID String", Character.valueOf(cCharAt), Integer.toHexString(cCharAt)));
        }
        throw gVar.X(cls, str, String.format("Non-hex character '%c' (value 0x%s), not valid for UUID String", Character.valueOf(cCharAt2), Integer.toHexString(cCharAt2)));
    }

    public final int u0(String str, int i10, J6.g gVar) throws J6.k {
        return t0(str, i10 + 6, gVar) + (t0(str, i10, gVar) << 24) + (t0(str, i10 + 2, gVar) << 16) + (t0(str, i10 + 4, gVar) << 8);
    }

    public final int v0(String str, int i10, J6.g gVar) throws J6.k {
        return t0(str, i10 + 2, gVar) + (t0(str, i10, gVar) << 8);
    }
}
