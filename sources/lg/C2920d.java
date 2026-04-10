package lg;

import Bf.InterfaceC0752e;
import kotlin.jvm.internal.l;
import rg.AbstractC3250C;
import rg.J;

/* JADX INFO: renamed from: lg.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2920d implements InterfaceC2922f, InterfaceC2924h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0752e f23885a;
    public final InterfaceC0752e b;

    public C2920d(InterfaceC0752e classDescriptor) {
        l.f(classDescriptor, "classDescriptor");
        this.f23885a = classDescriptor;
        this.b = classDescriptor;
    }

    public final boolean equals(Object obj) {
        C2920d c2920d = obj instanceof C2920d ? (C2920d) obj : null;
        return l.a(this.f23885a, c2920d != null ? c2920d.f23885a : null);
    }

    @Override // lg.InterfaceC2922f
    public final AbstractC3250C getType() {
        J jM = this.f23885a.m();
        l.e(jM, "classDescriptor.defaultType");
        return jM;
    }

    @Override // lg.InterfaceC2924h
    public final InterfaceC0752e h() {
        return this.f23885a;
    }

    public final int hashCode() {
        return this.f23885a.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Class{");
        J jM = this.f23885a.m();
        l.e(jM, "classDescriptor.defaultType");
        sb2.append(jM);
        sb2.append('}');
        return sb2.toString();
    }
}
