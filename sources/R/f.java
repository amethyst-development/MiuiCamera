package R;

import Eg.F;
import We.s;
import af.InterfaceC1188e;
import androidx.view.Lifecycle;
import androidx.view.RepeatOnLifecycleKt;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import com.android.camera.base.activity.BaseActivity;
import lf.p;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1448e(c = "com.android.camera.base.activity.BaseActivity$checkStorageStatePeriodically$1", f = "BaseActivity.kt", l = {176}, m = "invokeSuspend")
public final class f extends AbstractC1452i implements p<F, InterfaceC1188e<? super s>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8111a;
    public final /* synthetic */ BaseActivity b;

    @InterfaceC1448e(c = "com.android.camera.base.activity.BaseActivity$checkStorageStatePeriodically$1$1", f = "BaseActivity.kt", l = {177}, m = "invokeSuspend")
    public static final class a extends AbstractC1452i implements p<F, InterfaceC1188e<? super s>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8112a;
        public final /* synthetic */ BaseActivity b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(BaseActivity baseActivity, InterfaceC1188e<? super a> interfaceC1188e) {
            super(2, interfaceC1188e);
            this.b = baseActivity;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            return new a(this.b, interfaceC1188e);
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
            int i10 = this.f8112a;
            if (i10 == 0) {
                We.l.b(obj);
                this.f8112a = 1;
                if (BaseActivity.Ji(this.b, this) == enumC1371a) {
                    return enumC1371a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                We.l.b(obj);
            }
            return s.f9920a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(BaseActivity baseActivity, InterfaceC1188e<? super f> interfaceC1188e) {
        super(2, interfaceC1188e);
        this.b = baseActivity;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        return new f(this.b, interfaceC1188e);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo1invoke(F f10, InterfaceC1188e<? super s> interfaceC1188e) {
        return ((f) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) {
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i10 = this.f8111a;
        if (i10 == 0) {
            We.l.b(obj);
            Lifecycle.State state = Lifecycle.State.RESUMED;
            BaseActivity baseActivity = this.b;
            a aVar = new a(baseActivity, null);
            this.f8111a = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(baseActivity, state, aVar, this) == enumC1371a) {
                return enumC1371a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            We.l.b(obj);
        }
        return s.f9920a;
    }
}
