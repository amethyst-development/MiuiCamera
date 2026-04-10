package B2;

import Qc.q;
import Xe.m;
import android.app.Activity;
import android.os.Bundle;
import android.view.Display;
import android.view.View;
import com.android.camera.ActivityBase;
import com.android.camera.features.mode.cinemaster.CinemasterModule;
import com.android.camera.fragment.ambilight.FragmentAmbilight;
import com.android.camera.fragment.subtitle.FragmentSubtitle;
import com.android.camera.guide.DualScreenManager;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.M0;
import com.xiaomi.camera.rx.CameraSchedulers;
import io.reactivex.Observable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Stack;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.l;
import miuix.appcompat.app.Fragment;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1036a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1037c;

    public /* synthetic */ a(int i10, Object obj, Object obj2) {
        this.f1036a = i10;
        this.b = obj;
        this.f1037c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Display display;
        Object obj = this.f1037c;
        Object obj2 = this.b;
        switch (this.f1036a) {
            case 0:
                FragmentSubtitle.b bVar = ((b) obj2).f1043i;
                if (bVar != null) {
                    bVar.a((String) obj);
                }
                break;
            case 1:
                if (((FragmentAmbilight) obj2).isAdded()) {
                    ((View) obj).sendAccessibilityEvent(128);
                }
                break;
            case 2:
                WeakReference weakReference = (WeakReference) obj2;
                Activity activity = (Activity) weakReference.get();
                DualScreenManager dualScreenManager = (DualScreenManager) obj;
                if (activity != null) {
                    if (activity.isFinishing() || activity.isDestroyed()) {
                        activity = null;
                    }
                    if (activity != null && (display = activity.getDisplay()) != null) {
                        int displayId = display.getDisplayId();
                        dualScreenManager.getClass();
                        Stack<WeakReference<Activity>> stack = u9.a.f28769a;
                        Stack stack2 = new Stack();
                        stack2.addAll(u9.a.f28769a);
                        ArrayList arrayList = new ArrayList(m.y(stack2, 10));
                        Iterator it = stack2.iterator();
                        while (it.hasNext()) {
                            arrayList.add((Activity) ((WeakReference) it.next()).get());
                        }
                        ArrayList<Activity> arrayList2 = new ArrayList();
                        for (Object obj3 : arrayList) {
                            if (((Activity) obj3) instanceof ActivityBase) {
                                arrayList2.add(obj3);
                            }
                        }
                        ArrayList<ActivityBase> arrayList3 = new ArrayList(m.y(arrayList2, 10));
                        for (Activity activity2 : arrayList2) {
                            l.d(activity2, "null cannot be cast to non-null type com.android.camera.ActivityBase");
                            arrayList3.add((ActivityBase) activity2);
                        }
                        for (ActivityBase activityBase : arrayList3) {
                            Display display2 = activityBase != null ? activityBase.getDisplay() : null;
                            Integer numValueOf = display2 != null ? Integer.valueOf(display2.getDisplayId()) : null;
                            if (numValueOf == null || displayId != numValueOf.intValue()) {
                                Log.d("DualScreenManager", "recreateDifferentDisplayCamera " + activityBase + " ,curDisplay= " + displayId + ",display=" + numValueOf, new Object[0]);
                                if (activityBase != null) {
                                    activityBase.recreate();
                                }
                            }
                        }
                    }
                }
                dualScreenManager.getClass();
                dualScreenManager.d = Observable.timer(5000, TimeUnit.MILLISECONDS, CameraSchedulers.sMainThreadScheduler).subscribe(new q(new M0(2, weakReference, dualScreenManager), 9));
                break;
            case 3:
                ((CinemasterModule) obj2).lambda$onCineMonitorStateChanged$4((Bundle) obj);
                break;
            default:
                Fragment fragment = (Fragment) obj2;
                if (fragment.isAdded()) {
                    xh.c.a(fragment.getResources(), (View) obj, fragment.d);
                }
                break;
        }
    }
}
