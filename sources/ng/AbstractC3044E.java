package ng;

import Bf.U;
import Vf.b;
import ag.C1195b;
import ag.C1196c;

/* JADX INFO: renamed from: ng.E, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC3044E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Xf.c f26820a;
    public final Xf.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final U f26821c;

    /* JADX INFO: renamed from: ng.E$a */
    public static final class a extends AbstractC3044E {
        public final Vf.b d;
        public final a e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final C1195b f26822f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final b.c f26823g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f26824h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Vf.b classProto, Xf.c nameResolver, Xf.g typeTable, U u10, a aVar) {
            super(nameResolver, typeTable, u10);
            kotlin.jvm.internal.l.f(classProto, "classProto");
            kotlin.jvm.internal.l.f(nameResolver, "nameResolver");
            kotlin.jvm.internal.l.f(typeTable, "typeTable");
            this.d = classProto;
            this.e = aVar;
            this.f26822f = Ag.a.q(nameResolver, classProto.e);
            b.c cVar = (b.c) Xf.b.f10188f.c(classProto.d);
            this.f26823g = cVar == null ? b.c.CLASS : cVar;
            this.f26824h = Xf.b.f10189g.c(classProto.d).booleanValue();
        }

        @Override // ng.AbstractC3044E
        public final C1196c a() {
            return this.f26822f.b();
        }
    }

    /* JADX INFO: renamed from: ng.E$b */
    public static final class b extends AbstractC3044E {
        public final C1196c d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C1196c fqName, Xf.c nameResolver, Xf.g typeTable, Tf.m mVar) {
            super(nameResolver, typeTable, mVar);
            kotlin.jvm.internal.l.f(fqName, "fqName");
            kotlin.jvm.internal.l.f(nameResolver, "nameResolver");
            kotlin.jvm.internal.l.f(typeTable, "typeTable");
            this.d = fqName;
        }

        @Override // ng.AbstractC3044E
        public final C1196c a() {
            return this.d;
        }
    }

    public AbstractC3044E(Xf.c cVar, Xf.g gVar, U u10) {
        this.f26820a = cVar;
        this.b = gVar;
        this.f26821c = u10;
    }

    public abstract C1196c a();

    public final String toString() {
        return getClass().getSimpleName() + ": " + a();
    }
}
