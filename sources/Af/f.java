package Af;

import A3.s2;
import Bf.B;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0758k;
import Ef.C0811n;
import Ef.I;
import Xe.y;
import ag.C1195b;
import ag.C1196c;
import ag.C1197d;
import ag.C1199f;
import java.util.Collection;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.E;
import sf.InterfaceC3339k;
import yf.m;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements Df.b {
    public static final a d;
    public static final /* synthetic */ InterfaceC3339k<Object>[] e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C1196c f937f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C1199f f938g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C1195b f939h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I f940a;
    public final lf.l<B, InterfaceC0758k> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final qg.i f941c;

    public static final class a {
    }

    static {
        E e2 = D.f23411a;
        e = new InterfaceC3339k[]{e2.f(new kotlin.jvm.internal.v(e2.b(f.class), "cloneable", "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;"))};
        d = new a();
        f937f = yf.m.f30450k;
        C1197d c1197d = m.a.f30484c;
        C1199f c1199fF = c1197d.f();
        kotlin.jvm.internal.l.e(c1199fF, "cloneable.shortName()");
        f938g = c1199fF;
        f939h = C1195b.j(c1197d.g());
    }

    public f() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public f(qg.c cVar, I i10) {
        e computeContainingDeclaration = e.f936a;
        kotlin.jvm.internal.l.f(computeContainingDeclaration, "computeContainingDeclaration");
        this.f940a = i10;
        this.b = computeContainingDeclaration;
        this.f941c = cVar.e(new g(0, this, cVar));
    }

    @Override // Df.b
    public final Collection<InterfaceC0752e> a(C1196c packageFqName) {
        kotlin.jvm.internal.l.f(packageFqName, "packageFqName");
        if (!packageFqName.equals(f937f)) {
            return y.f10170a;
        }
        return Jg.i.z((C0811n) s2.k(this.f941c, e[0]));
    }

    @Override // Df.b
    public final InterfaceC0752e b(C1195b classId) {
        kotlin.jvm.internal.l.f(classId, "classId");
        if (!classId.equals(f939h)) {
            return null;
        }
        return (C0811n) s2.k(this.f941c, e[0]);
    }

    @Override // Df.b
    public final boolean c(C1196c packageFqName, C1199f name) {
        kotlin.jvm.internal.l.f(packageFqName, "packageFqName");
        kotlin.jvm.internal.l.f(name, "name");
        return name.equals(f938g) && packageFqName.equals(f937f);
    }
}
