package V1;

import java.util.HashMap;
import s0.C3290b;
import s0.EnumC3297i;

/* JADX INFO: renamed from: V1.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1055f {
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<Integer, C1051b> f8925c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8924a = -1;
    public int d = -1;

    public C1055f(C1051b... c1051bArr) {
        this.f8925c = new HashMap<>(c1051bArr.length);
        for (C1051b c1051b : c1051bArr) {
            if (c1051b != null) {
                this.f8925c.put(Integer.valueOf(c1051b.getClass().hashCode()), c1051b);
            }
        }
    }

    public int a() {
        if (C3290b.P()) {
            return 8;
        }
        if (C3290b.N()) {
            return 1;
        }
        if (C3290b.f()) {
            return 0;
        }
        if (EnumC3297i.f28119a.equals(C3290b.r())) {
            return 1;
        }
        if (C3290b.e()) {
            return 2;
        }
        if (C3290b.d()) {
            return 3;
        }
        if (C3290b.L()) {
            return 12;
        }
        return C3290b.Z() ? 13 : 4;
    }
}
