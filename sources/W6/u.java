package W6;

import A.N2;
import J6.C;
import java.io.IOException;
import z6.AbstractC3745f;
import z6.C3740a;
import z6.C3741b;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public final class u extends w {
    public static final u b = new u("");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9840a;

    public u(String str) {
        this.f9840a = str;
    }

    @Override // J6.l
    public final String B() {
        return this.f9840a;
    }

    public final byte[] C(C3740a c3740a) throws IOException {
        String strTrim = this.f9840a.trim();
        I6.c cVar = new I6.c(Math.max(16, Math.min(65536, ((strTrim.length() >> 2) * 3) + 4)));
        try {
            c3740a.b(strTrim, cVar);
            return cVar.f();
        } catch (IllegalArgumentException e) {
            throw new P6.c(null, N2.g("Cannot access contents of TextNode as binary due to broken Base64 encoding: ", e.getMessage()), strTrim);
        }
    }

    @Override // z6.InterfaceC3759t
    public final EnumC3751l d() {
        return EnumC3751l.VALUE_STRING;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof u)) {
            return ((u) obj).f9840a.equals(this.f9840a);
        }
        return false;
    }

    @Override // W6.b, J6.m
    public final void f(AbstractC3745f abstractC3745f, C c6) throws IOException {
        String str = this.f9840a;
        if (str == null) {
            abstractC3745f.t();
        } else {
            abstractC3745f.O(str);
        }
    }

    @Override // J6.l
    public final int h() {
        return C6.g.a(this.f9840a);
    }

    public final int hashCode() {
        return this.f9840a.hashCode();
    }

    @Override // J6.l
    public final long j() {
        return C6.g.b(this.f9840a);
    }

    @Override // J6.l
    public final String l() {
        return this.f9840a;
    }

    @Override // J6.l
    public final byte[] n() throws IOException {
        return C(C3741b.f30567a);
    }

    @Override // J6.l
    public final m u() {
        return m.f9826i;
    }
}
