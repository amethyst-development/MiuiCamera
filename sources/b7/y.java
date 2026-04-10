package b7;

import A.Q;
import java.io.IOException;
import z6.AbstractC3745f;
import z6.InterfaceC3754o;

/* JADX INFO: loaded from: classes2.dex */
public final class y implements J6.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f11457a;

    @Override // J6.m
    public final void b(AbstractC3745f abstractC3745f, J6.C c6, U6.h hVar) throws IOException {
        CharSequence charSequence = this.f11457a;
        if (charSequence instanceof J6.m) {
            ((J6.m) charSequence).b(abstractC3745f, c6, hVar);
        } else if (charSequence instanceof InterfaceC3754o) {
            f(abstractC3745f, c6);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        String str = this.f11457a;
        String str2 = ((y) obj).f11457a;
        if (str == str2) {
            return true;
        }
        return str != null && str.equals(str2);
    }

    @Override // J6.m
    public final void f(AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
        CharSequence charSequence = this.f11457a;
        if (charSequence instanceof J6.m) {
            ((J6.m) charSequence).f(abstractC3745f, c6);
        } else if (charSequence instanceof InterfaceC3754o) {
            abstractC3745f.H((InterfaceC3754o) charSequence);
        } else {
            abstractC3745f.G(String.valueOf(charSequence));
        }
    }

    public final int hashCode() {
        String str = this.f11457a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return Q.e("[RawValue of type ", i.f(this.f11457a), "]");
    }
}
