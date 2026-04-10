package t;

import java.util.Arrays;
import java.util.List;
import m.C2938j;
import o.C3067c;
import o.InterfaceC3066b;

/* JADX INFO: loaded from: classes.dex */
public final class o implements InterfaceC3359b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28424a;
    public final List<InterfaceC3359b> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f28425c;

    public o(String str, List<InterfaceC3359b> list, boolean z4) {
        this.f28424a = str;
        this.b = list;
        this.f28425c = z4;
    }

    @Override // t.InterfaceC3359b
    public final InterfaceC3066b a(C2938j c2938j, u.b bVar) {
        return new C3067c(c2938j, bVar, this);
    }

    public final String toString() {
        return "ShapeGroup{name='" + this.f28424a + "' Shapes: " + Arrays.toString(this.b.toArray()) + '}';
    }
}
