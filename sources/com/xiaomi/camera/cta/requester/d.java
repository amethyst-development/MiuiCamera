package com.xiaomi.camera.cta.requester;

import A.C0594m2;
import A.C0642w1;
import Cg.f;
import Eg.C0833f;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.view.Lifecycle;
import androidx.view.LifecycleEventObserver;
import androidx.view.LifecycleOwner;
import androidx.view.LifecycleOwnerKt;
import androidx.view.SavedStateViewModelFactory;
import androidx.view.ViewModelProvider;
import androidx.view.result.ActivityResult;
import androidx.view.result.ActivityResultCallback;
import androidx.view.result.ActivityResultLauncher;
import androidx.view.result.ActivityResultRegistry;
import androidx.view.result.contract.ActivityResultContracts;
import com.android.camera.log.Log;
import com.xiaomi.camera.cta.requester.CtaViewModel;
import com.xiaomi.camera.cta.requester.c;
import com.xiaomi.camera.cta.requester.e;
import j6.C2802g;
import kotlin.jvm.internal.C;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f18363a = new a();

    public static final class a implements Application.ActivityLifecycleCallbacks {
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            l.f(activity, "activity");
            if (!(activity instanceof FragmentActivity) || bundle == null) {
                return;
            }
            ((FragmentActivity) activity).getActivityResultRegistry().onRestoreInstanceState(bundle);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            l.f(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            l.f(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPreSaveInstanceState(Activity activity, Bundle outState) {
            l.f(activity, "activity");
            l.f(outState, "outState");
            super.onActivityPreSaveInstanceState(activity, outState);
            if (activity instanceof FragmentActivity) {
                FragmentActivity fragmentActivity = (FragmentActivity) activity;
                if (d.a(fragmentActivity).b.getValue() instanceof CtaViewModel.a.b) {
                    fragmentActivity.getActivityResultRegistry().onSaveInstanceState(outState);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            l.f(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            l.f(activity, "activity");
            l.f(outState, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            l.f(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            l.f(activity, "activity");
        }
    }

    public static final CtaViewModel a(FragmentActivity fragmentActivity) {
        return (CtaViewModel) new ViewModelProvider(fragmentActivity, new SavedStateViewModelFactory()).get(CtaViewModel.class);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: androidx.lifecycle.Lifecycle */
    /* JADX DEBUG: Multi-variable search result rejected for r9v11, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [androidx.lifecycle.LifecycleObserver, com.xiaomi.camera.cta.requester.CTARequester$startCTAForResult$observer$1] */
    /* JADX WARN: Type inference failed for: r9v2, types: [T, androidx.activity.result.ActivityResultLauncher] */
    public static final void b(final FragmentActivity fragmentActivity, final CtaViewModel ctaViewModel, Intent intent, final e.a aVar) {
        ActivityResultRegistry activityResultRegistry = fragmentActivity.getActivityResultRegistry();
        l.e(activityResultRegistry, "<get-activityResultRegistry>(...)");
        final C c6 = new C();
        final ?? r52 = new LifecycleEventObserver() { // from class: com.xiaomi.camera.cta.requester.CTARequester$startCTAForResult$observer$1
            @Override // androidx.view.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                l.f(source, "source");
                l.f(event, "event");
                if (event == Lifecycle.Event.ON_DESTROY) {
                    ActivityResultLauncher<Intent> activityResultLauncher = c6.f23410a;
                    if (activityResultLauncher != null) {
                        activityResultLauncher.unregister();
                    }
                    fragmentActivity.getLifecycle().removeObserver(this);
                }
            }
        };
        fragmentActivity.getLifecycle().addObserver(r52);
        c6.f23410a = activityResultRegistry.register("cta_rq_for_result", new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: Q9.a
            /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: T */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.view.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ActivityResult it = (ActivityResult) obj;
                l.f(it, "it");
                ActivityResultLauncher activityResultLauncher = (ActivityResultLauncher) c6.f23410a;
                if (activityResultLauncher != null) {
                    activityResultLauncher.unregister();
                }
                fragmentActivity.getLifecycle().removeObserver(r52);
                aVar.onActivityResult(it);
                ctaViewModel.a(new CtaViewModel.a.c(it.getResultCode()));
            }
        });
        Log.i("CTARequester", C0594m2.e(ctaViewModel.b.getValue(), "startCTAForResult state:"), new Object[0]);
        Object value = ctaViewModel.b.getValue();
        CtaViewModel.a.b bVar = CtaViewModel.a.b.f18353a;
        if (l.a(value, bVar) || c.c()) {
            return;
        }
        ctaViewModel.a(bVar);
        Log.i("CTARequester", "real request cta", new Object[0]);
        ((ActivityResultLauncher) c6.f23410a).launch(intent);
    }

    public static final void c(FragmentActivity activity, com.xiaomi.camera.cta.requester.a aVar) {
        l.f(activity, "activity");
        Intent intentF = c.b().f18355a.f(activity, C2802g.d());
        c.a aVar2 = c.a.f18358c;
        if (intentF == null) {
            if (aVar != null) {
                ((C0642w1) aVar).a(aVar2);
            }
        } else if (!c.c()) {
            C0833f.b(LifecycleOwnerKt.getLifecycleScope(activity), null, new e(activity, intentF, new f(aVar, 1), null), 3);
        } else if (aVar != null) {
            ((C0642w1) aVar).a(aVar2);
        }
    }
}
