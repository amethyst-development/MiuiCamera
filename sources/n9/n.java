package n9;

import A.C0535a3;
import Eg.AbstractC0823a;
import Eg.C0827c;
import Eg.C0843k;
import Eg.M;
import Eg.N;
import Eg.X;
import Eg.y0;
import af.InterfaceC1188e;
import af.InterfaceC1191h;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC1448e(c = "com.xiaomi.cam.watermark.FileUtil$initWatermarks$6", f = "FileUtil.kt", l = {140}, m = "invokeSuspend")
public final class n extends AbstractC1452i implements lf.p<Eg.F, InterfaceC1188e<? super List<? extends String>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f26718a;
    public final /* synthetic */ ArrayList b;

    @InterfaceC1448e(c = "com.xiaomi.cam.watermark.FileUtil$initWatermarks$6$1", f = "FileUtil.kt", l = {149}, m = "invokeSuspend")
    public static final class a extends AbstractC1452i implements lf.p<Eg.F, InterfaceC1188e<? super List<? extends String>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26719a;
        public /* synthetic */ Object b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ArrayList f26720c;
        public final /* synthetic */ ArrayList d;

        /* JADX INFO: renamed from: n9.n$a$a, reason: collision with other inner class name */
        @InterfaceC1448e(c = "com.xiaomi.cam.watermark.FileUtil$initWatermarks$6$1$1$1$ret$1", f = "FileUtil.kt", l = {}, m = "invokeSuspend")
        public static final class C0359a extends AbstractC1452i implements lf.p<Eg.F, InterfaceC1188e<? super String>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.xiaomi.cam.watermark.b f26721a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0359a(com.xiaomi.cam.watermark.b bVar, InterfaceC1188e<? super C0359a> interfaceC1188e) {
                super(2, interfaceC1188e);
                this.f26721a = bVar;
            }

            @Override // cf.AbstractC1444a
            public final InterfaceC1188e<We.s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
                return new C0359a(this.f26721a, interfaceC1188e);
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // lf.p
            /* JADX INFO: renamed from: invoke */
            public final Object mo1invoke(Eg.F f10, InterfaceC1188e<? super String> interfaceC1188e) {
                return ((C0359a) create(f10, interfaceC1188e)).invokeSuspend(We.s.f9920a);
            }

            @Override // cf.AbstractC1444a
            public final Object invokeSuspend(Object obj) {
                EnumC1371a enumC1371a = EnumC1371a.f11494a;
                We.l.b(obj);
                return this.f26721a.z();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ArrayList arrayList, ArrayList arrayList2, InterfaceC1188e interfaceC1188e) {
            super(2, interfaceC1188e);
            this.f26720c = arrayList;
            this.d = arrayList2;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<We.s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            a aVar = new a(this.f26720c, this.d, interfaceC1188e);
            aVar.b = obj;
            return aVar;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke */
        public final Object mo1invoke(Eg.F f10, InterfaceC1188e<? super List<? extends String>> interfaceC1188e) {
            return ((a) create(f10, interfaceC1188e)).invokeSuspend(We.s.f9920a);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) throws Throwable {
            ArrayList arrayList;
            Object objQ;
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            int i10 = this.f26719a;
            if (i10 == 0) {
                We.l.b(obj);
                Eg.F f10 = (Eg.F) this.b;
                Iterator it = this.f26720c.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    arrayList = this.d;
                    if (!zHasNext) {
                        break;
                    }
                    for (com.xiaomi.cam.watermark.b bVar : ((C3009B) it.next()).b) {
                        Lg.c cVar = X.f2441a;
                        C0359a c0359a = new C0359a(bVar, null);
                        Eg.H h10 = Eg.H.f2429a;
                        InterfaceC1191h interfaceC1191hB = Eg.A.b(f10, cVar);
                        Eg.H h11 = Eg.H.f2429a;
                        AbstractC0823a n5 = new N(interfaceC1191hB, true);
                        n5.j0(h10, n5, c0359a);
                        arrayList.add(n5);
                    }
                }
                this.f26719a = 1;
                if (arrayList.isEmpty()) {
                    objQ = Xe.w.f10168a;
                } else {
                    M[] mArr = (M[]) arrayList.toArray(new M[0]);
                    C0827c c0827c = new C0827c(mArr);
                    C0843k c0843k = new C0843k(1, Ae.b.m(this));
                    c0843k.s();
                    int length = mArr.length;
                    C0827c.a[] aVarArr = new C0827c.a[length];
                    for (int i11 = 0; i11 < length; i11++) {
                        M m4 = mArr[i11];
                        m4.start();
                        C0827c.a aVar = new C0827c.a(c0843k);
                        aVar.f2448f = C0535a3.w(m4, true, aVar);
                        We.s sVar = We.s.f9920a;
                        aVarArr[i11] = aVar;
                    }
                    C0827c.b bVar2 = new C0827c.b(aVarArr);
                    for (int i12 = 0; i12 < length; i12++) {
                        C0827c.a aVar2 = aVarArr[i12];
                        aVar2.getClass();
                        C0827c.a.f2447h.set(aVar2, bVar2);
                    }
                    if (C0843k.f2468g.get(c0843k) instanceof y0) {
                        c0843k.v(bVar2);
                    } else {
                        bVar2.b();
                    }
                    objQ = c0843k.q();
                    EnumC1371a enumC1371a2 = EnumC1371a.f11494a;
                }
                obj = objQ;
                if (obj == enumC1371a) {
                    return enumC1371a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                We.l.b(obj);
            }
            return obj;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(ArrayList arrayList, InterfaceC1188e interfaceC1188e) {
        super(2, interfaceC1188e);
        this.b = arrayList;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<We.s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        return new n(this.b, interfaceC1188e);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo1invoke(Eg.F f10, InterfaceC1188e<? super List<? extends String>> interfaceC1188e) {
        return ((n) create(f10, interfaceC1188e)).invokeSuspend(We.s.f9920a);
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) throws Throwable {
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i10 = this.f26718a;
        if (i10 == 0) {
            We.l.b(obj);
            a aVar = new a(this.b, new ArrayList(), null);
            this.f26718a = 1;
            obj = Eg.G.b(aVar, this);
            if (obj == enumC1371a) {
                return enumC1371a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            We.l.b(obj);
        }
        return obj;
    }
}
