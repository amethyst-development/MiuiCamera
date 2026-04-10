package com.xiaomi.camera.cta.requester;

import Cg.f;
import Eg.C0833f;
import Eg.F;
import Eg.X;
import Fg.g;
import We.k;
import We.s;
import af.InterfaceC1188e;
import android.app.Application;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.view.Lifecycle;
import androidx.view.LifecycleDestroyedException;
import androidx.view.LifecycleOwnerKt;
import androidx.view.WithLifecycleStateKt;
import androidx.view.result.ActivityResult;
import androidx.view.result.ActivityResultCallback;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import com.android.camera.log.Log;
import com.xiaomi.camera.cta.requester.d;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;
import lf.p;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC1448e(c = "com.xiaomi.camera.cta.requester.CTARequester$requestCTAInternal$1", f = "CTARequester.kt", l = {203}, m = "invokeSuspend")
public final class e extends AbstractC1452i implements p<F, InterfaceC1188e<? super s>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18364a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f18365c;
    public final /* synthetic */ Intent d;
    public final /* synthetic */ f e;

    public static final class a<O> implements ActivityResultCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ FragmentActivity f18366a;
        public final /* synthetic */ Intent b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ f f18367c;

        public a(FragmentActivity fragmentActivity, Intent intent, f fVar) {
            this.f18366a = fragmentActivity;
            this.b = intent;
            this.f18367c = fVar;
        }

        @Override // androidx.view.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            ActivityResult it = (ActivityResult) obj;
            l.f(it, "it");
            FragmentActivity fragmentActivity = this.f18366a;
            fragmentActivity.getApplication().unregisterActivityLifecycleCallbacks(d.f18363a);
            int resultCode = it.getResultCode();
            f fVar = this.f18367c;
            if (resultCode == -3) {
                C0833f.b(LifecycleOwnerKt.getLifecycleScope(fragmentActivity), null, new e(fragmentActivity, this.b, fVar, null), 3);
            } else {
                fVar.invoke(Integer.valueOf(it.getResultCode()));
            }
        }
    }

    public static final class b extends Lambda implements InterfaceC2906a<s> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ F f18368a;
        public final /* synthetic */ FragmentActivity b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Intent f18369c;
        public final /* synthetic */ f d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(F f10, FragmentActivity fragmentActivity, Intent intent, f fVar) {
            super(0);
            this.f18368a = f10;
            this.b = fragmentActivity;
            this.f18369c = intent;
            this.d = fVar;
        }

        @Override // lf.InterfaceC2906a
        public final s invoke() {
            Object objA;
            f fVar = this.d;
            FragmentActivity fragmentActivity = this.b;
            try {
                CtaViewModel ctaViewModelA = d.a(fragmentActivity);
                Application application = fragmentActivity.getApplication();
                d.a aVar = d.f18363a;
                application.unregisterActivityLifecycleCallbacks(aVar);
                fragmentActivity.getApplication().registerActivityLifecycleCallbacks(aVar);
                Intent intent = this.f18369c;
                d.b(fragmentActivity, ctaViewModelA, intent, new a(fragmentActivity, intent, fVar));
                objA = s.f9920a;
            } catch (Throwable th2) {
                objA = We.l.a(th2);
            }
            Throwable thA = k.a(objA);
            if (thA != null) {
                Log.e("CTARequester", "request cta failed, reason: " + thA, new Object[0]);
                fVar.invoke(-789);
            }
            return s.f9920a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(FragmentActivity fragmentActivity, Intent intent, f fVar, InterfaceC1188e interfaceC1188e) {
        super(2, interfaceC1188e);
        this.f18365c = fragmentActivity;
        this.d = intent;
        this.e = fVar;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        e eVar = new e(this.f18365c, this.d, this.e, interfaceC1188e);
        eVar.b = obj;
        return eVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo1invoke(F f10, InterfaceC1188e<? super s> interfaceC1188e) {
        return ((e) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a5  */
    @Override // cf.AbstractC1444a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objA;
        F f10 = (F) this.b;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i10 = this.f18364a;
        if (i10 == 0) {
            We.l.b(obj);
            FragmentActivity fragmentActivity = this.f18365c;
            Lifecycle lifecycle = fragmentActivity.getLifecycle();
            l.e(lifecycle, "<get-lifecycle>(...)");
            Lifecycle.State state = Lifecycle.State.CREATED;
            Lg.c cVar = X.f2441a;
            g gVarK = Jg.p.f4119a.k();
            boolean zIsDispatchNeeded = gVarK.isDispatchNeeded(getContext());
            Intent intent = this.d;
            f fVar = this.e;
            if (zIsDispatchNeeded) {
                b bVar = new b(f10, fragmentActivity, intent, fVar);
                this.b = null;
                this.f18364a = 1;
                if (WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, gVarK, bVar, this) == enumC1371a) {
                    return enumC1371a;
                }
            } else {
                if (lifecycle.getState() == Lifecycle.State.DESTROYED) {
                    throw new LifecycleDestroyedException();
                }
                if (lifecycle.getState().compareTo(state) >= 0) {
                    try {
                        CtaViewModel ctaViewModelA = d.a(fragmentActivity);
                        Application application = fragmentActivity.getApplication();
                        d.a aVar = d.f18363a;
                        application.unregisterActivityLifecycleCallbacks(aVar);
                        fragmentActivity.getApplication().registerActivityLifecycleCallbacks(aVar);
                        d.b(fragmentActivity, ctaViewModelA, intent, new a(fragmentActivity, intent, fVar));
                        objA = s.f9920a;
                    } catch (Throwable th2) {
                        objA = We.l.a(th2);
                    }
                    Throwable thA = k.a(objA);
                    if (thA != null) {
                        Log.e("CTARequester", "request cta failed, reason: " + thA, new Object[0]);
                        fVar.invoke(new Integer(-789));
                    }
                    s sVar = s.f9920a;
                }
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
