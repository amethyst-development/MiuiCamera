package miuix.appcompat.app.floatingactivity.multiapp;

import android.os.Bundle;
import android.util.SparseArray;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import miuix.appcompat.app.AppCompatActivity;
import miuix.appcompat.app.floatingactivity.FloatingLifecycleObserver;
import miuix.appcompat.app.floatingactivity.multiapp.MultiAppFloatingActivitySwitcher;
import miuix.appcompat.app.m;
import oh.C3113a;
import sh.RunnableC3356a;

/* JADX INFO: loaded from: classes6.dex */
public class MultiAppFloatingLifecycleObserver extends FloatingLifecycleObserver {

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AppCompatActivity f24686a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public a(AppCompatActivity appCompatActivity) {
            this.f24686a = appCompatActivity;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MultiAppFloatingActivitySwitcher multiAppFloatingActivitySwitcher = MultiAppFloatingActivitySwitcher.f24664k;
            if (multiAppFloatingActivitySwitcher != null) {
                MultiAppFloatingLifecycleObserver multiAppFloatingLifecycleObserver = MultiAppFloatingLifecycleObserver.this;
                if (multiAppFloatingActivitySwitcher.d(multiAppFloatingLifecycleObserver.b) > 1 || multiAppFloatingActivitySwitcher.e(multiAppFloatingLifecycleObserver.b) > 1) {
                    boolean z4 = qh.b.f27775a;
                    AppCompatActivity appCompatActivity = this.f24686a;
                    if (z4) {
                        qh.b.c(appCompatActivity, appCompatActivity.b.q());
                        return;
                    }
                    if (appCompatActivity.b.q()) {
                        appCompatActivity.r9();
                        MultiAppFloatingActivitySwitcher.ActivitySpec activitySpecC = multiAppFloatingActivitySwitcher.c(multiAppFloatingLifecycleObserver.b, multiAppFloatingLifecycleObserver.f24662a);
                        if (activitySpecC == null) {
                            return;
                        }
                        c cVar = new c(multiAppFloatingActivitySwitcher, activitySpecC);
                        if (multiAppFloatingActivitySwitcher.d != null) {
                            cVar.run();
                        } else {
                            activitySpecC.f24675f.add(cVar);
                        }
                    }
                }
            }
        }
    }

    @Override // miuix.appcompat.app.floatingactivity.FloatingLifecycleObserver
    public final void onCreate() {
        MultiAppFloatingActivitySwitcher.ActivitySpec activitySpecC;
        MultiAppFloatingActivitySwitcher.ActivitySpec activitySpecC2;
        MultiAppFloatingActivitySwitcher multiAppFloatingActivitySwitcher = MultiAppFloatingActivitySwitcher.f24664k;
        if (multiAppFloatingActivitySwitcher != null) {
            int i10 = this.b;
            String str = this.f24662a;
            MultiAppFloatingActivitySwitcher.ActivitySpec activitySpecC3 = multiAppFloatingActivitySwitcher.c(i10, str);
            AppCompatActivity appCompatActivity = activitySpecC3 != null ? activitySpecC3.f24676g : null;
            if (appCompatActivity != null) {
                a aVar = new a(appCompatActivity);
                MultiAppFloatingActivitySwitcher.ActivitySpec activitySpecC4 = multiAppFloatingActivitySwitcher.c(i10, str);
                if (!(activitySpecC4 != null ? activitySpecC4.f24679j : false)) {
                    if ((multiAppFloatingActivitySwitcher.d(i10) > 1 || multiAppFloatingActivitySwitcher.e(i10) > 1) && (activitySpecC2 = multiAppFloatingActivitySwitcher.c(i10, str)) != null) {
                        activitySpecC2.f24679j = true;
                    }
                    if (multiAppFloatingActivitySwitcher.d != null) {
                        aVar.run();
                    } else {
                        MultiAppFloatingActivitySwitcher.ActivitySpec activitySpecC5 = multiAppFloatingActivitySwitcher.c(i10, str);
                        if (activitySpecC5 != null) {
                            activitySpecC5.f24675f.add(aVar);
                        }
                    }
                }
                int iB = qh.b.b(appCompatActivity);
                m mVar = appCompatActivity.b;
                boolean z4 = iB >= 0 && !mVar.q();
                MultiAppFloatingActivitySwitcher multiAppFloatingActivitySwitcher2 = MultiAppFloatingActivitySwitcher.f24664k;
                if (multiAppFloatingActivitySwitcher2 != null) {
                    if (!z4 || iB != 0) {
                        if (!z4 || (activitySpecC = multiAppFloatingActivitySwitcher2.c(appCompatActivity.getTaskId(), mVar.f24704g0)) == null) {
                            return;
                        }
                        activitySpecC.f24679j = true;
                        return;
                    }
                    MultiAppFloatingActivitySwitcher.ActivitySpec activitySpecC6 = multiAppFloatingActivitySwitcher2.c(appCompatActivity.getTaskId(), mVar.f24704g0);
                    if (activitySpecC6 != null) {
                        activitySpecC6.f24679j = true;
                    }
                    if (qh.b.f27775a) {
                        qh.b.c(appCompatActivity, false);
                    } else {
                        appCompatActivity.overridePendingTransition(C3113a.C0372a.miuix_appcompat_floating_window_enter_anim_normal_rom_enter, C3113a.C0372a.miuix_appcompat_floating_window_enter_anim_normal_rom_exit);
                    }
                }
            }
        }
    }

    @Override // miuix.appcompat.app.floatingactivity.FloatingLifecycleObserver
    public final void onDestroy() {
        MultiAppFloatingActivitySwitcher multiAppFloatingActivitySwitcher = MultiAppFloatingActivitySwitcher.f24664k;
        if (multiAppFloatingActivitySwitcher != null) {
            int i10 = this.b;
            String str = this.f24662a;
            MultiAppFloatingActivitySwitcher.ActivitySpec activitySpecC = multiAppFloatingActivitySwitcher.c(i10, str);
            if (activitySpecC != null) {
                activitySpecC.f24675f.clear();
            }
            MultiAppFloatingActivitySwitcher.ActivitySpec activitySpecC2 = multiAppFloatingActivitySwitcher.c(i10, str);
            if (activitySpecC2 != null && activitySpecC2.f24676g != null) {
                multiAppFloatingActivitySwitcher.k(i10, str);
                SparseArray<ArrayList<MultiAppFloatingActivitySwitcher.ActivitySpec>> sparseArray = multiAppFloatingActivitySwitcher.b;
                ArrayList<MultiAppFloatingActivitySwitcher.ActivitySpec> arrayList = sparseArray.get(i10);
                if (arrayList != null) {
                    arrayList.remove(activitySpecC2);
                    if (arrayList.isEmpty()) {
                        sparseArray.remove(i10);
                    }
                }
                if (sparseArray.size() == 0) {
                    AppCompatActivity appCompatActivity = activitySpecC2.f24676g;
                    if (multiAppFloatingActivitySwitcher.f24671i) {
                        multiAppFloatingActivitySwitcher.f24671i = false;
                        appCompatActivity.getApplicationContext().unbindService(multiAppFloatingActivitySwitcher.f24672j);
                    }
                    sparseArray.clear();
                    multiAppFloatingActivitySwitcher.f24670h = null;
                }
            }
            if (multiAppFloatingActivitySwitcher.d(i10) <= 0) {
                multiAppFloatingActivitySwitcher.f24670h = new WeakReference<>(null);
            }
        }
    }

    @Override // miuix.appcompat.app.floatingactivity.FloatingLifecycleObserver
    public final void onPause() {
        MultiAppFloatingActivitySwitcher.ActivitySpec activitySpecC;
        MultiAppFloatingActivitySwitcher multiAppFloatingActivitySwitcher = MultiAppFloatingActivitySwitcher.f24664k;
        if (multiAppFloatingActivitySwitcher == null || (activitySpecC = multiAppFloatingActivitySwitcher.c(this.b, this.f24662a)) == null) {
            return;
        }
        activitySpecC.b = false;
    }

    @Override // miuix.appcompat.app.floatingactivity.FloatingLifecycleObserver
    public final void onResume() {
        MultiAppFloatingActivitySwitcher multiAppFloatingActivitySwitcher = MultiAppFloatingActivitySwitcher.f24664k;
        if (multiAppFloatingActivitySwitcher != null) {
            int i10 = this.b;
            String str = this.f24662a;
            MultiAppFloatingActivitySwitcher.ActivitySpec activitySpecC = multiAppFloatingActivitySwitcher.c(i10, str);
            AppCompatActivity appCompatActivity = activitySpecC != null ? activitySpecC.f24676g : null;
            if (appCompatActivity != null) {
                MultiAppFloatingActivitySwitcher.ActivitySpec activitySpecC2 = multiAppFloatingActivitySwitcher.c(i10, str);
                if (activitySpecC2 != null) {
                    activitySpecC2.b = true;
                }
                multiAppFloatingActivitySwitcher.b(i10, str);
                MultiAppFloatingActivitySwitcher.ActivitySpec activitySpecC3 = multiAppFloatingActivitySwitcher.c(i10, str);
                if (activitySpecC3 == null) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("key_request_identity", String.valueOf(activitySpecC3.f24674c.hashCode()));
                bundle.putInt("key_task_id", i10);
                Bundle bundleI = multiAppFloatingActivitySwitcher.i(9, bundle);
                if (bundleI == null || !bundleI.getBoolean("check_finishing") || qh.b.f27775a) {
                    return;
                }
                appCompatActivity.We();
                MultiAppFloatingActivitySwitcher multiAppFloatingActivitySwitcher2 = MultiAppFloatingActivitySwitcher.f24664k;
                if (multiAppFloatingActivitySwitcher2 != null) {
                    WeakReference<View> weakReference = multiAppFloatingActivitySwitcher2.f24670h;
                    View view = weakReference != null ? weakReference.get() : null;
                    if (view != null) {
                        view.post(new RunnableC3356a(view, appCompatActivity.Hi()));
                    }
                }
            }
        }
    }
}
