package Af;

import A3.s2;
import Ef.I;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.E;
import sf.InterfaceC3339k;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends yf.j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ InterfaceC3339k<Object>[] f944h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k f945f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final qg.i f946g;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final I f947a;

        public a(I i10) {
            this.f947a = i10;
        }
    }

    static {
        E e = D.f23411a;
        f944h = new InterfaceC3339k[]{e.f(new kotlin.jvm.internal.v(e.b(h.class), "customizer", "getCustomizer()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer;"))};
    }

    public h(qg.c cVar) {
        super(cVar);
        this.f946g = cVar.e(new j(this, cVar));
    }

    public final n J() {
        return (n) s2.k(this.f946g, f944h[0]);
    }

    @Override // yf.j
    public final Df.a d() {
        return J();
    }

    @Override // yf.j
    public final Iterable l() {
        Iterable<Df.b> iterableL = super.l();
        qg.c cVar = this.d;
        I builtInsModule = k();
        kotlin.jvm.internal.l.e(builtInsModule, "builtInsModule");
        return Xe.u.f0(iterableL, new f(cVar, builtInsModule));
    }

    @Override // yf.j
    public final Df.c p() {
        return J();
    }
}
