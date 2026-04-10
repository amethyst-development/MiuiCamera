package R;

import Eg.F;
import We.s;
import af.InterfaceC1188e;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import com.android.camera.ActivityBase;
import com.android.camera.base.activity.BaseActivity;
import lf.p;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1448e(c = "com.android.camera.base.activity.BaseActivity$checkStorageState$1", f = "BaseActivity.kt", l = {187}, m = "invokeSuspend")
public final class c extends AbstractC1452i implements p<F, InterfaceC1188e<? super s>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8107a;
    public final /* synthetic */ ActivityBase b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(ActivityBase activityBase, InterfaceC1188e interfaceC1188e) {
        super(2, interfaceC1188e);
        this.b = activityBase;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        return new c(this.b, interfaceC1188e);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo1invoke(F f10, InterfaceC1188e<? super s> interfaceC1188e) {
        return ((c) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) {
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i10 = this.f8107a;
        if (i10 == 0) {
            We.l.b(obj);
            this.f8107a = 1;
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
