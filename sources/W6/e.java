package W6;

import J6.C;
import java.io.IOException;
import z6.AbstractC3745f;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends w {
    public static final e b = new e(true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f9807c = new e(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f9808a;

    public e(boolean z4) {
        this.f9808a = z4;
    }

    @Override // z6.InterfaceC3759t
    public final EnumC3751l d() {
        return this.f9808a ? EnumC3751l.VALUE_TRUE : EnumC3751l.VALUE_FALSE;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof e)) {
            return this.f9808a == ((e) obj).f9808a;
        }
        return false;
    }

    @Override // W6.b, J6.m
    public final void f(AbstractC3745f abstractC3745f, C c6) throws IOException {
        abstractC3745f.n(this.f9808a);
    }

    @Override // J6.l
    public final int h() {
        return this.f9808a ? 1 : 0;
    }

    public final int hashCode() {
        return this.f9808a ? 3 : 1;
    }

    @Override // J6.l
    public final long j() {
        return this.f9808a ? 1L : 0L;
    }

    @Override // J6.l
    public final String l() {
        return this.f9808a ? com.xiaomi.onetrack.util.a.f20365i : "false";
    }

    @Override // J6.l
    public final m u() {
        return m.f9822c;
    }
}
