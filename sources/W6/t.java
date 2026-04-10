package W6;

import J6.C;
import java.io.IOException;
import z6.AbstractC3745f;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public final class t extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f9839a;

    public t(Object obj) {
        this.f9839a = obj;
    }

    @Override // z6.InterfaceC3759t
    public final EnumC3751l d() {
        return EnumC3751l.VALUE_EMBEDDED_OBJECT;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof t)) {
            return false;
        }
        Object obj2 = ((t) obj).f9839a;
        Object obj3 = this.f9839a;
        return obj3 == null ? obj2 == null : obj3.equals(obj2);
    }

    @Override // W6.b, J6.m
    public final void f(AbstractC3745f abstractC3745f, C c6) throws IOException {
        Object obj = this.f9839a;
        if (obj == null) {
            c6.o(abstractC3745f);
        } else if (obj instanceof J6.m) {
            ((J6.m) obj).f(abstractC3745f, c6);
        } else {
            c6.getClass();
            c6.v(obj.getClass()).f(obj, abstractC3745f, c6);
        }
    }

    @Override // J6.l
    public final int h() {
        Object obj = this.f9839a;
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        return 0;
    }

    public final int hashCode() {
        return this.f9839a.hashCode();
    }

    @Override // J6.l
    public final long j() {
        Object obj = this.f9839a;
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        return 0L;
    }

    @Override // J6.l
    public final String l() {
        Object obj = this.f9839a;
        return obj == null ? "null" : obj.toString();
    }

    @Override // J6.l
    public final byte[] n() throws IOException {
        Object obj = this.f9839a;
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        return null;
    }

    @Override // J6.l
    public final m u() {
        return m.f9825h;
    }
}
