package vj;

import Eg.C0843k;
import af.InterfaceC1188e;
import bf.EnumC1371a;
import javax.annotation.Nullable;
import okhttp3.Call;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes8.dex */
public abstract class i<ResponseT, ReturnT> extends w<ReturnT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f29684a;
    public final Call.Factory b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f<ResponseBody, ResponseT> f29685c;

    public static final class a<ResponseT, ReturnT> extends i<ResponseT, ReturnT> {
        public final vj.c<ResponseT, ReturnT> d;

        public a(t tVar, Call.Factory factory, f<ResponseBody, ResponseT> fVar, vj.c<ResponseT, ReturnT> cVar) {
            super(tVar, factory, fVar);
            this.d = cVar;
        }

        @Override // vj.i
        public final Object c(m mVar, Object[] objArr) {
            return this.d.a(mVar);
        }
    }

    public static final class b<ResponseT> extends i<ResponseT, Object> {
        public final vj.c<ResponseT, vj.b<ResponseT>> d;

        public b(t tVar, Call.Factory factory, f fVar, vj.c cVar) {
            super(tVar, factory, fVar);
            this.d = cVar;
        }

        @Override // vj.i
        public final Object c(m mVar, Object[] objArr) throws Throwable {
            vj.b bVar = (vj.b) this.d.a(mVar);
            InterfaceC1188e interfaceC1188e = (InterfaceC1188e) objArr[objArr.length - 1];
            try {
                C0843k c0843k = new C0843k(1, Ae.b.m(interfaceC1188e));
                c0843k.u(new k(bVar));
                bVar.f(new Ue.a(c0843k));
                Object objQ = c0843k.q();
                EnumC1371a enumC1371a = EnumC1371a.f11494a;
                return objQ;
            } catch (Exception e) {
                return l.a(e, interfaceC1188e);
            }
        }
    }

    public static final class c<ResponseT> extends i<ResponseT, Object> {
        public final vj.c<ResponseT, vj.b<ResponseT>> d;

        public c(t tVar, Call.Factory factory, f<ResponseBody, ResponseT> fVar, vj.c<ResponseT, vj.b<ResponseT>> cVar) {
            super(tVar, factory, fVar);
            this.d = cVar;
        }

        @Override // vj.i
        public final Object c(m mVar, Object[] objArr) throws Throwable {
            vj.b bVar = (vj.b) this.d.a(mVar);
            InterfaceC1188e interfaceC1188e = (InterfaceC1188e) objArr[objArr.length - 1];
            try {
                C0843k c0843k = new C0843k(1, Ae.b.m(interfaceC1188e));
                c0843k.u(new Hf.p(bVar, 1));
                bVar.f(new G1.l(c0843k, 7));
                Object objQ = c0843k.q();
                EnumC1371a enumC1371a = EnumC1371a.f11494a;
                return objQ;
            } catch (Exception e) {
                return l.a(e, interfaceC1188e);
            }
        }
    }

    public i(t tVar, Call.Factory factory, f<ResponseBody, ResponseT> fVar) {
        this.f29684a = tVar;
        this.b = factory;
        this.f29685c = fVar;
    }

    @Override // vj.w
    @Nullable
    public final ReturnT a(Object[] objArr) {
        return (ReturnT) c(new m(this.f29684a, objArr, this.b, this.f29685c), objArr);
    }

    @Nullable
    public abstract Object c(m mVar, Object[] objArr);
}
