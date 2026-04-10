package Af;

import A.C0535a3;
import Af.n;
import Ag.b;
import Bf.InterfaceC0752e;
import kotlin.jvm.internal.C;

/* JADX INFO: loaded from: classes6.dex */
public final class s extends b.AbstractC0003b<InterfaceC0752e, n.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f963a;
    public final /* synthetic */ C<n.a> b;

    public s(String str, C<n.a> c6) {
        this.f963a = str;
        this.b = c6;
    }

    @Override // Ag.b.d
    public final Object a() {
        n.a aVar = this.b.f23410a;
        return aVar == null ? n.a.f958c : aVar;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [Af.n$a, T] */
    /* JADX WARN: Type inference failed for: r2v5, types: [Af.n$a, T] */
    /* JADX WARN: Type inference failed for: r2v6, types: [Af.n$a, T] */
    @Override // Ag.b.d
    public final boolean b(Object obj) {
        InterfaceC0752e javaClassDescriptor = (InterfaceC0752e) obj;
        kotlin.jvm.internal.l.f(javaClassDescriptor, "javaClassDescriptor");
        String strD = C0535a3.D(javaClassDescriptor, this.f963a);
        boolean zContains = w.b.contains(strD);
        C<n.a> c6 = this.b;
        if (zContains) {
            c6.f23410a = n.a.f957a;
        } else if (w.f967c.contains(strD)) {
            c6.f23410a = n.a.b;
        } else if (w.f966a.contains(strD)) {
            c6.f23410a = n.a.d;
        }
        return c6.f23410a == null;
    }
}
