package rg;

import java.util.ArrayDeque;
import sg.InterfaceC3354b;

/* JADX INFO: loaded from: classes6.dex */
public class Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f27992a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC3354b f27993c;
    public final sg.e d;
    public final sg.g e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f27994f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayDeque<ug.h> f27995g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Ag.g f27996h;

    public interface a {

        /* JADX INFO: renamed from: rg.Z$a$a, reason: collision with other inner class name */
        public static final class C0396a implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public boolean f27997a;

            @Override // rg.Z.a
            public final void a(C3258e c3258e) {
                if (this.f27997a) {
                    return;
                }
                this.f27997a = ((Boolean) c3258e.invoke()).booleanValue();
            }
        }

        void a(C3258e c3258e);
    }

    public static abstract class b {

        public static abstract class a extends b {
        }

        /* JADX INFO: renamed from: rg.Z$b$b, reason: collision with other inner class name */
        public static final class C0397b extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0397b f27998a = new C0397b();

            @Override // rg.Z.b
            public final ug.h a(Z state, ug.g type) {
                kotlin.jvm.internal.l.f(state, "state");
                kotlin.jvm.internal.l.f(type, "type");
                return state.f27993c.p(type);
            }
        }

        public static final class c extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final c f27999a = new c();

            @Override // rg.Z.b
            public final ug.h a(Z state, ug.g type) {
                kotlin.jvm.internal.l.f(state, "state");
                kotlin.jvm.internal.l.f(type, "type");
                throw new UnsupportedOperationException("Should not be called");
            }
        }

        public static final class d extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final d f28000a = new d();

            @Override // rg.Z.b
            public final ug.h a(Z state, ug.g type) {
                kotlin.jvm.internal.l.f(state, "state");
                kotlin.jvm.internal.l.f(type, "type");
                return state.f27993c.U(type);
            }
        }

        public abstract ug.h a(Z z4, ug.g gVar);
    }

    public Z(boolean z4, boolean z7, InterfaceC3354b typeSystemContext, sg.e kotlinTypePreparator, sg.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.f(typeSystemContext, "typeSystemContext");
        kotlin.jvm.internal.l.f(kotlinTypePreparator, "kotlinTypePreparator");
        kotlin.jvm.internal.l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        this.f27992a = z4;
        this.b = z7;
        this.f27993c = typeSystemContext;
        this.d = kotlinTypePreparator;
        this.e = kotlinTypeRefiner;
    }

    public final void a() {
        ArrayDeque<ug.h> arrayDeque = this.f27995g;
        kotlin.jvm.internal.l.c(arrayDeque);
        arrayDeque.clear();
        Ag.g gVar = this.f27996h;
        kotlin.jvm.internal.l.c(gVar);
        gVar.clear();
    }

    public final void b() {
        if (this.f27995g == null) {
            this.f27995g = new ArrayDeque<>(4);
        }
        if (this.f27996h == null) {
            this.f27996h = new Ag.g();
        }
    }

    public final ug.g c(ug.g type) {
        kotlin.jvm.internal.l.f(type, "type");
        return this.d.B(type);
    }
}
