package miuix.appcompat.app.floatingactivity;

import A.D;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import miuix.animation.listener.TransitionListener;
import miuix.appcompat.app.AppCompatActivity;
import miuix.appcompat.app.floatingactivity.FloatingActivitySwitcher;
import miuix.appcompat.app.m;
import qh.b;
import rh.AbstractC3279a;

/* JADX INFO: loaded from: classes6.dex */
public class SingleAppFloatingLifecycleObserver extends FloatingLifecycleObserver {

    public class a extends TransitionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<AppCompatActivity> f24663a;

        @Override // miuix.animation.listener.TransitionListener
        public final void onComplete(Object obj) {
            FloatingActivitySwitcher floatingActivitySwitcher;
            super.onComplete(obj);
            AppCompatActivity appCompatActivity = this.f24663a.get();
            if (appCompatActivity == null || appCompatActivity.isDestroyed() || (floatingActivitySwitcher = FloatingActivitySwitcher.e) == null) {
                return;
            }
            WeakReference<View> weakReference = floatingActivitySwitcher.f24657c;
            View view = weakReference == null ? null : weakReference.get();
            if (view != null) {
                ((ViewGroup) appCompatActivity.Hi().getParent()).getOverlay().remove(view);
            }
        }
    }

    @Override // miuix.appcompat.app.floatingactivity.FloatingLifecycleObserver
    public final void onCreate() {
        FloatingActivitySwitcher floatingActivitySwitcher = FloatingActivitySwitcher.e;
        if (floatingActivitySwitcher != null) {
            AppCompatActivity appCompatActivityB = floatingActivitySwitcher.b(this.b, this.f24662a);
            if (appCompatActivityB != null) {
                AppCompatActivity appCompatActivityD = floatingActivitySwitcher.d(appCompatActivityB);
                m mVar = appCompatActivityB.b;
                if (appCompatActivityD == null) {
                    FloatingActivitySwitcher floatingActivitySwitcher2 = FloatingActivitySwitcher.e;
                    if (b.b(appCompatActivityB) < 0 || mVar.q() || floatingActivitySwitcher2 == null) {
                        return;
                    }
                    FloatingActivitySwitcher.f(appCompatActivityB);
                    b.c(appCompatActivityB, false);
                    return;
                }
                if (!mVar.q()) {
                    FloatingActivitySwitcher.f(appCompatActivityB);
                    b.c(appCompatActivityB, false);
                    return;
                }
                FloatingActivitySwitcher.ActivitySpec activitySpec = FloatingActivitySwitcher.f24655f.get(mVar.f24704g0);
                if (activitySpec == null || !activitySpec.e) {
                    FloatingActivitySwitcher.f(appCompatActivityB);
                    if (b.f27775a) {
                        b.c(appCompatActivityB, mVar.q());
                    } else {
                        appCompatActivityB.r9();
                    }
                }
            }
        }
    }

    @Override // miuix.appcompat.app.floatingactivity.FloatingLifecycleObserver
    public final void onDestroy() {
        FloatingActivitySwitcher floatingActivitySwitcher = FloatingActivitySwitcher.e;
        if (floatingActivitySwitcher != null) {
            SparseArray<ArrayList<AppCompatActivity>> sparseArray = floatingActivitySwitcher.f24656a;
            int i10 = this.b;
            ArrayList<AppCompatActivity> arrayList = sparseArray.get(i10);
            String str = this.f24662a;
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    AppCompatActivity appCompatActivity = arrayList.get(size);
                    if (appCompatActivity.b.f24704g0.equals(str)) {
                        arrayList.remove(size);
                    }
                    floatingActivitySwitcher.d.remove(appCompatActivity);
                }
                if (arrayList.isEmpty()) {
                    sparseArray.remove(i10);
                }
            }
            HashMap<String, FloatingActivitySwitcher.ActivitySpec> map = FloatingActivitySwitcher.f24655f;
            map.remove(str);
            if (sparseArray.size() == 0) {
                sparseArray.clear();
                map.clear();
                floatingActivitySwitcher.f24657c = null;
                FloatingActivitySwitcher.e = null;
            }
        }
    }

    @Override // miuix.appcompat.app.floatingactivity.FloatingLifecycleObserver
    public final void onResume() {
        int iC;
        AppCompatActivity appCompatActivity;
        FloatingActivitySwitcher floatingActivitySwitcher;
        AbstractC3279a abstractC3279a;
        FloatingActivitySwitcher floatingActivitySwitcher2 = FloatingActivitySwitcher.e;
        if (floatingActivitySwitcher2 != null) {
            AppCompatActivity appCompatActivityB = floatingActivitySwitcher2.b(this.b, this.f24662a);
            if (appCompatActivityB == null || !appCompatActivityB.b.q()) {
                return;
            }
            if (floatingActivitySwitcher2.d(appCompatActivityB) != null && (abstractC3279a = appCompatActivityB.b.f24702e0) != null) {
                abstractC3279a.e();
            }
            FloatingActivitySwitcher floatingActivitySwitcher3 = FloatingActivitySwitcher.e;
            if (floatingActivitySwitcher3 != null) {
                ArrayList<AppCompatActivity> arrayList = floatingActivitySwitcher3.f24656a.get(appCompatActivityB.getTaskId());
                if (arrayList == null || (iC = floatingActivitySwitcher3.c(appCompatActivityB) + 1) >= arrayList.size() || (appCompatActivity = arrayList.get(iC)) == null || !appCompatActivity.isFinishing() || b.f27775a || (floatingActivitySwitcher = FloatingActivitySwitcher.e) == null) {
                    return;
                }
                WeakReference<View> weakReference = floatingActivitySwitcher.f24657c;
                View view = weakReference == null ? null : weakReference.get();
                if (view != null) {
                    view.post(new D(4, this, view, appCompatActivityB));
                }
            }
        }
    }
}
