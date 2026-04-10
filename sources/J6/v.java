package J6;

import W6.k;
import X6.j;
import java.io.Closeable;
import java.io.IOException;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import z6.AbstractC3745f;
import z6.C3743d;
import z6.InterfaceC3753n;

/* JADX INFO: loaded from: classes2.dex */
public final class v implements Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final I6.l f4029f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f4030a;
    public final X6.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final X6.f f4031c;
    public final C3743d d;
    public final a e = a.b;

    public static final class a implements Serializable {
        public static final a b = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InterfaceC3753n f4032a;

        public a(InterfaceC3753n interfaceC3753n) {
            this.f4032a = interfaceC3753n;
        }
    }

    static {
        String str = InterfaceC3753n.f30638U.f1691a;
        I6.l lVar = new I6.l();
        lVar.f3717a = str;
        lVar.b = InterfaceC3753n.f30637Q;
        f4029f = lVar;
    }

    public v(t tVar, A a10) {
        this.f4030a = a10;
        this.b = tVar.e;
        this.f4031c = tVar.f4024f;
        this.d = tVar.f4022a;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: W6.k$b */
    /* JADX WARN: Multi-variable type inference failed */
    public final void a(AbstractC3745f abstractC3745f, k.b bVar) throws IOException {
        B b = B.CLOSE_CLOSEABLE;
        A a10 = this.f4030a;
        boolean zR = a10.r(b);
        X6.f fVar = this.f4031c;
        X6.j jVar = this.b;
        if (zR && (bVar instanceof Closeable)) {
            Closeable closeable = (Closeable) bVar;
            try {
                j.a aVar = (j.a) jVar;
                aVar.getClass();
                new j.a(aVar, a10, fVar).I(abstractC3745f, bVar);
            } catch (Exception e) {
                e = e;
            }
            try {
                closeable.close();
                abstractC3745f.close();
                return;
            } catch (Exception e2) {
                e = e2;
                closeable = null;
                b7.i.g(abstractC3745f, closeable, e);
                throw null;
            }
        }
        try {
            j.a aVar2 = (j.a) jVar;
            aVar2.getClass();
            new j.a(aVar2, a10, fVar).I(abstractC3745f, bVar);
            abstractC3745f.close();
        } catch (Exception e4) {
            Annotation[] annotationArr = b7.i.f11433a;
            abstractC3745f.e(AbstractC3745f.a.AUTO_CLOSE_JSON_CONTENT);
            try {
                abstractC3745f.close();
            } catch (Exception e7) {
                e4.addSuppressed(e7);
            }
            b7.i.D(e4);
            b7.i.E(e4);
            throw new RuntimeException(e4);
        }
    }

    public final AbstractC3745f b(C6.i iVar) throws IOException {
        AbstractC3745f abstractC3745fD = this.d.d(iVar);
        this.f4030a.p(abstractC3745fD);
        InterfaceC3753n interfaceC3753nI = this.e.f4032a;
        if (interfaceC3753nI != null) {
            if (interfaceC3753nI == f4029f) {
                abstractC3745fD.f30577a = null;
            } else {
                if (interfaceC3753nI instanceof I6.f) {
                    interfaceC3753nI = ((I6.f) interfaceC3753nI).i();
                }
                abstractC3745fD.f30577a = interfaceC3753nI;
            }
        }
        return abstractC3745fD;
    }
}
