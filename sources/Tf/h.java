package Tf;

import A3.C0671c2;
import Bf.C0766t;
import Bf.D;
import Bf.U;
import Bf.d0;
import Ef.I;
import Tf.r;
import ag.C1195b;
import ag.C1199f;
import fg.AbstractC2610g;
import fg.C2604a;
import fg.C2609f;
import fg.C2611h;
import fg.k;
import fg.r;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import ng.C3055f;
import rg.AbstractC3250C;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends Tf.a<Cf.c, AbstractC2610g<?>> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final I f8648c;
    public final D d;
    public final C3055f e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Zf.e f8649f;

    public abstract class a implements r.a {

        /* JADX INFO: renamed from: Tf.h$a$a, reason: collision with other inner class name */
        public static final class C0106a implements r.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final ArrayList<AbstractC2610g<?>> f8651a = new ArrayList<>();
            public final /* synthetic */ h b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ C1199f f8652c;
            public final /* synthetic */ a d;

            /* JADX INFO: renamed from: Tf.h$a$a$a, reason: collision with other inner class name */
            public static final class C0107a implements r.a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ i f8653a;
                public final /* synthetic */ i b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ C0106a f8654c;
                public final /* synthetic */ ArrayList<Cf.c> d;

                public C0107a(i iVar, C0106a c0106a, ArrayList arrayList) {
                    this.b = iVar;
                    this.f8654c = c0106a;
                    this.d = arrayList;
                    this.f8653a = iVar;
                }

                @Override // Tf.r.a
                public final void a() {
                    this.b.a();
                    this.f8654c.f8651a.add(new C2604a((Cf.c) Xe.u.j0(this.d)));
                }

                @Override // Tf.r.a
                public final r.a b(C1195b c1195b, C1199f c1199f) {
                    return this.f8653a.b(c1195b, c1199f);
                }

                @Override // Tf.r.a
                public final void c(C1199f c1199f, Object obj) {
                    this.f8653a.c(c1199f, obj);
                }

                @Override // Tf.r.a
                public final void d(C1199f c1199f, C2609f c2609f) {
                    this.f8653a.d(c1199f, c2609f);
                }

                @Override // Tf.r.a
                public final void e(C1199f c1199f, C1195b c1195b, C1199f c1199f2) {
                    this.f8653a.e(c1199f, c1195b, c1199f2);
                }

                @Override // Tf.r.a
                public final r.b f(C1199f c1199f) {
                    return this.f8653a.f(c1199f);
                }
            }

            public C0106a(h hVar, C1199f c1199f, a aVar) {
                this.b = hVar;
                this.f8652c = c1199f;
                this.d = aVar;
            }

            @Override // Tf.r.b
            public final void a() {
                ArrayList<AbstractC2610g<?>> elements = this.f8651a;
                i iVar = (i) this.d;
                iVar.getClass();
                kotlin.jvm.internal.l.f(elements, "elements");
                C1199f c1199f = this.f8652c;
                d0 d0VarI = C0671c2.i(c1199f, iVar.d);
                if (d0VarI != null) {
                    HashMap<C1199f, AbstractC2610g<?>> map = iVar.b;
                    List listH = Ag.a.h(elements);
                    AbstractC3250C type = d0VarI.getType();
                    kotlin.jvm.internal.l.e(type, "parameter.type");
                    map.put(c1199f, new fg.w(listH, type));
                    return;
                }
                if (iVar.f8655c.p(iVar.e) && kotlin.jvm.internal.l.a(c1199f.b(), "value")) {
                    ArrayList arrayList = new ArrayList();
                    for (AbstractC2610g<?> abstractC2610g : elements) {
                        if (abstractC2610g instanceof C2604a) {
                            arrayList.add(abstractC2610g);
                        }
                    }
                    List<Cf.c> list = iVar.f8656f;
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        list.add((Cf.c) ((C2604a) it.next()).f22162a);
                    }
                }
            }

            @Override // Tf.r.b
            public final r.a b(C1195b c1195b) {
                ArrayList arrayList = new ArrayList();
                return new C0107a(this.b.q(c1195b, U.f1202v, arrayList), this, arrayList);
            }

            @Override // Tf.r.b
            public final void c(Object obj) {
                this.f8651a.add(h.v(this.b, this.f8652c, obj));
            }

            @Override // Tf.r.b
            public final void d(C2609f c2609f) {
                this.f8651a.add(new fg.r(new r.a.b(c2609f)));
            }

            @Override // Tf.r.b
            public final void e(C1195b c1195b, C1199f c1199f) {
                this.f8651a.add(new fg.j(c1195b, c1199f));
            }
        }

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public a() {
        }

        @Override // Tf.r.a
        public final r.a b(C1195b c1195b, C1199f c1199f) {
            ArrayList arrayList = new ArrayList();
            return new g(h.this.q(c1195b, U.f1202v, arrayList), this, c1199f, arrayList);
        }

        @Override // Tf.r.a
        public final void c(C1199f c1199f, Object obj) {
            ((i) this).b.put(c1199f, h.v(h.this, c1199f, obj));
        }

        @Override // Tf.r.a
        public final void d(C1199f c1199f, C2609f c2609f) {
            ((i) this).b.put(c1199f, new fg.r(new r.a.b(c2609f)));
        }

        @Override // Tf.r.a
        public final void e(C1199f c1199f, C1195b c1195b, C1199f c1199f2) {
            ((i) this).b.put(c1199f, new fg.j(c1195b, c1199f2));
        }

        @Override // Tf.r.a
        public final r.b f(C1199f c1199f) {
            return new C0106a(h.this, c1199f, this);
        }
    }

    public h(I i10, D d, qg.c cVar, Gf.e eVar) {
        super(cVar, eVar);
        this.f8648c = i10;
        this.d = d;
        this.e = new C3055f(i10, d);
        this.f8649f = Zf.e.f10611g;
    }

    public static final AbstractC2610g v(h hVar, C1199f c1199f, Object obj) {
        AbstractC2610g<?> abstractC2610gB = C2611h.f22163a.b(obj, hVar.f8648c);
        if (abstractC2610gB != null) {
            return abstractC2610gB;
        }
        String message = "Unsupported annotation argument: " + c1199f;
        kotlin.jvm.internal.l.f(message, "message");
        return new k.a(message);
    }

    @Override // Tf.d
    public final i q(C1195b c1195b, U u10, List result) {
        kotlin.jvm.internal.l.f(result, "result");
        return new i(this, C0766t.c(this.f8648c, c1195b, this.d), c1195b, result, u10);
    }
}
