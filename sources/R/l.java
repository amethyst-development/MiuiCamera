package R;

import Eg.C0833f;
import Eg.F;
import S.e;
import We.s;
import af.InterfaceC1188e;
import android.app.Application;
import androidx.view.ViewModelKt;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import com.android.camera.base.activity.BaseActivityViewModel;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import lf.p;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Q9.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseActivityViewModel f8120a;
    public final /* synthetic */ Lg.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BaseActivityViewModel f8121c;

    @InterfaceC1448e(c = "com.android.camera.base.activity.BaseActivityViewModel$enableOrientationObserver$$inlined$invokeWithCTAPermitted$1$1", f = "BaseActivityViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class a extends AbstractC1452i implements p<F, InterfaceC1188e<? super s>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ BaseActivityViewModel f8122a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC1188e interfaceC1188e, BaseActivityViewModel baseActivityViewModel) {
            super(2, interfaceC1188e);
            this.f8122a = baseActivityViewModel;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            return new a(interfaceC1188e, this.f8122a);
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
            Log.d("BaseActivityViewModel", "enableOrientationObserver", new Object[0]);
            S.e eVar = (S.e) this.f8122a.b.getValue();
            if (eVar.f8333a == null) {
                Application application = Global.getApplication();
                kotlin.jvm.internal.l.e(application, "getApplication(...)");
                eVar.f8333a = new e.a(application, eVar);
            }
            e.a aVar = eVar.f8333a;
            if (aVar != null) {
                aVar.enable();
            }
            return s.f9920a;
        }
    }

    public l(BaseActivityViewModel baseActivityViewModel, Lg.b bVar, BaseActivityViewModel baseActivityViewModel2) {
        this.f8120a = baseActivityViewModel;
        this.b = bVar;
        this.f8121c = baseActivityViewModel2;
    }

    @Override // Q9.b
    public final void a() {
        C0833f.b(ViewModelKt.getViewModelScope(this.f8120a), this.b, new a(null, this.f8121c), 2);
        com.xiaomi.camera.cta.requester.c.e(this);
    }
}
