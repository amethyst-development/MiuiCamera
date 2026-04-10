package Z6;

import J6.InterfaceC0893c;
import java.io.IOException;
import java.util.Objects;
import java.util.UUID;
import org.apache.xmlbeans.impl.common.NameUtil;
import y6.InterfaceC3687k;
import z6.AbstractC3745f;
import z6.C3741b;

/* JADX INFO: loaded from: classes2.dex */
public final class Y extends P<UUID> implements X6.i {
    public static final char[] d = "0123456789abcdef".toCharArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Boolean f10444c;

    public Y(Boolean bool) {
        super(UUID.class);
        this.f10444c = bool;
    }

    public static final void o(int i10, int i11, byte[] bArr) {
        bArr[i11] = (byte) (i10 >> 24);
        bArr[i11 + 1] = (byte) (i10 >> 16);
        bArr[i11 + 2] = (byte) (i10 >> 8);
        bArr[i11 + 3] = (byte) i10;
    }

    public static void p(char[] cArr, int i10, int i11) {
        char[] cArr2 = d;
        cArr[i11] = cArr2[(i10 >> 12) & 15];
        cArr[i11 + 1] = cArr2[(i10 >> 8) & 15];
        cArr[i11 + 2] = cArr2[(i10 >> 4) & 15];
        cArr[i11 + 3] = cArr2[i10 & 15];
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0018  */
    @Override // X6.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final J6.n<?> a(J6.C c6, InterfaceC0893c interfaceC0893c) throws J6.k {
        Boolean bool;
        InterfaceC3687k.d dVarK = Q.k(c6, interfaceC0893c, this.f10442a);
        if (dVarK != null) {
            InterfaceC3687k.c cVar = InterfaceC3687k.c.f30280j;
            InterfaceC3687k.c cVar2 = dVarK.b;
            bool = cVar2 == cVar ? Boolean.TRUE : cVar2 == InterfaceC3687k.c.f30279i ? Boolean.FALSE : null;
        }
        return !Objects.equals(bool, this.f10444c) ? new Y(bool) : this;
    }

    @Override // J6.n
    public final boolean d(J6.C c6, Object obj) {
        UUID uuid = (UUID) obj;
        return uuid.getLeastSignificantBits() == 0 && uuid.getMostSignificantBits() == 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0019  */
    @Override // J6.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
        boolean zBooleanValue;
        UUID uuid = (UUID) obj;
        Boolean bool = this.f10444c;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else if (!(abstractC3745f instanceof b7.C)) {
            abstractC3745f.getClass();
            zBooleanValue = abstractC3745f instanceof b7.C;
        }
        if (zBooleanValue) {
            byte[] bArr = new byte[16];
            long mostSignificantBits = uuid.getMostSignificantBits();
            long leastSignificantBits = uuid.getLeastSignificantBits();
            o((int) (mostSignificantBits >> 32), 0, bArr);
            o((int) mostSignificantBits, 4, bArr);
            o((int) (leastSignificantBits >> 32), 8, bArr);
            o((int) leastSignificantBits, 12, bArr);
            abstractC3745f.getClass();
            abstractC3745f.m(C3741b.f30567a, bArr, 0, 16);
            return;
        }
        char[] cArr = new char[36];
        long mostSignificantBits2 = uuid.getMostSignificantBits();
        int i10 = (int) (mostSignificantBits2 >> 32);
        p(cArr, i10 >> 16, 0);
        p(cArr, i10, 4);
        cArr[8] = NameUtil.HYPHEN;
        int i11 = (int) mostSignificantBits2;
        p(cArr, i11 >>> 16, 9);
        cArr[13] = NameUtil.HYPHEN;
        p(cArr, i11, 14);
        cArr[18] = NameUtil.HYPHEN;
        long leastSignificantBits2 = uuid.getLeastSignificantBits();
        p(cArr, (int) (leastSignificantBits2 >>> 48), 19);
        cArr[23] = NameUtil.HYPHEN;
        p(cArr, (int) (leastSignificantBits2 >>> 32), 24);
        int i12 = (int) leastSignificantBits2;
        p(cArr, i12 >> 16, 28);
        p(cArr, i12, 32);
        abstractC3745f.Q(cArr, 0, 36);
    }
}
