package R;

import Eg.C0833f;
import Eg.F;
import Q1.d;
import S.c;
import We.s;
import af.InterfaceC1188e;
import androidx.view.ViewModelKt;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import com.android.camera.SensorStateManager;
import com.android.camera.base.activity.BaseActivityViewModel;
import lf.p;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes.dex */
public final class n implements Q9.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseActivityViewModel f8124a;
    public final /* synthetic */ Lg.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BaseActivityViewModel f8125c;

    @InterfaceC1448e(c = "com.android.camera.base.activity.BaseActivityViewModel$initFoldTypeStateObserver$$inlined$invokeWithCTAPermitted$1$1", f = "BaseActivityViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class a extends AbstractC1452i implements p<F, InterfaceC1188e<? super s>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ BaseActivityViewModel f8126a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC1188e interfaceC1188e, BaseActivityViewModel baseActivityViewModel) {
            super(2, interfaceC1188e);
            this.f8126a = baseActivityViewModel;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            return new a(interfaceC1188e, this.f8126a);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke */
        public final Object mo1invoke(F f10, InterfaceC1188e<? super s> interfaceC1188e) {
            return ((a) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            We.l.b(obj);
            S.c cVar = (S.c) this.f8126a.f12774c.getValue();
            cVar.getClass();
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            c3593b.getClass();
            if (C3593b.G()) {
                c3593b.getClass();
                if (C3594c.c() && C3294f.t()) {
                    Q1.e.c().f7980a.c((d.InterfaceC0089d) cVar.d.getValue());
                }
                SensorStateManager sensorStateManager = cVar.f8327a;
                sensorStateManager.k(true);
                c.a aVar = (c.a) cVar.f8328c.getValue();
                synchronized (sensorStateManager) {
                    sensorStateManager.f12687e0.add(aVar);
                }
            }
            return s.f9920a;
        }
    }

    public n(BaseActivityViewModel baseActivityViewModel, Lg.b bVar, BaseActivityViewModel baseActivityViewModel2) {
        this.f8124a = baseActivityViewModel;
        this.b = bVar;
        this.f8125c = baseActivityViewModel2;
    }

    @Override // Q9.b
    public final void a() {
        C0833f.b(ViewModelKt.getViewModelScope(this.f8124a), this.b, new a(null, this.f8125c), 2);
        com.xiaomi.camera.cta.requester.c.e(this);
    }
}
