package com.android.camera.guide;

import A.C0644w3;
import A.H0;
import A.N1;
import A.P1;
import A3.B2;
import A3.C0693i0;
import F1.C0863b;
import G0.b;
import J2.c;
import O1.s;
import V3.B;
import V3.InterfaceC1108z0;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.content.ComponentName;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.view.Display;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import com.android.camera.ActivityBase;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.data.data.j;
import com.android.camera.foregroundinfo.ForegroundInfoListener;
import com.android.camera.foregroundinfo.IForegroundInfoCamera;
import com.android.camera.fragment.dialog.FragmentSecondScreenAuthorize;
import com.android.camera.fragment.presentation.MainScreenSelfieActivity;
import com.android.camera.log.Log;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.idm.api.IDMServer;
import d3.e;
import d3.k;
import d3.m;
import io.reactivex.disposables.Disposable;
import j6.C2796a;
import j6.C2799d;
import j6.C2802g;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import miui.process.ForegroundInfo;
import s0.C3299k;
import t2.h;

/* JADX INFO: loaded from: classes2.dex */
public final class DualScreenManager {
    public static final b e = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile DualScreenManager f15411f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public DualScreenForegroundInfo f15412a;
    public h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f15413c;
    public Disposable d;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0007H\u0016J\b\u0010\u0011\u001a\u00020\u0003H\u0016J\u0018\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/android/camera/guide/DualScreenManager$DualScreenForegroundInfo;", "Lcom/android/camera/foregroundinfo/IForegroundInfoCamera;", "displayId", "", "<init>", "(I)V", "showSecondHomeListener", "Lcom/android/camera/guide/DualScreenManager$ShowSecondHomeListener;", "homePkg", "", "secondScreenHomePkg", "onForegroundInfoChanged", "", "foregroundInfo", "Lmiui/process/ForegroundInfo;", "setShowSecondHomeListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "getDisplayId", "onStateChanged", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "event", "Landroidx/lifecycle/Lifecycle$Event;", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DualScreenForegroundInfo implements IForegroundInfoCamera {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f15414a;
        public N1 b;

        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f15415a;

            static {
                int[] iArr = new int[Lifecycle.Event.values().length];
                try {
                    iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f15415a = iArr;
            }
        }

        public DualScreenForegroundInfo(int i10) {
            this.f15414a = i10;
        }

        /* JADX WARN: Removed duplicated region for block: B:49:0x00f8  */
        @Override // com.android.camera.foregroundinfo.IForegroundInfoCamera
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void onForegroundInfoChanged(ForegroundInfo foregroundInfo) {
            l.f(foregroundInfo, "foregroundInfo");
            boolean zEquals = "com.xiaomi.subscreencenter".equals(foregroundInfo.mForegroundPackageName);
            boolean z4 = true;
            int i10 = this.f15414a;
            boolean z7 = zEquals && i10 == 0;
            boolean z10 = "com.miui.home".equals(foregroundInfo.mForegroundPackageName) && i10 == 0;
            Log.d("DualScreenManager", "onForegroundInfoChanged  " + foregroundInfo.mForegroundPackageName + ", displayId is " + i10, new Object[0]);
            b.a aVar = G0.b.b;
            G0.a aVar2 = aVar.a().f2975a;
            if (aVar2 != null ? aVar2.f2973a : false) {
                if (z7 || z10) {
                    aVar.a().a("goHomeOrback", false);
                    DualScreenManager.e.a();
                    DualScreenManager.c(i10);
                    if (z10) {
                        B.impl().ifPresent(new H0(new s(2), 27));
                        return;
                    }
                    N1 n12 = this.b;
                    if (n12 != null) {
                        Activity activity = (Activity) n12.f112a;
                        Object systemService = activity.getSystemService(IDMServer.PERSIST_TYPE_ACTIVITY);
                        l.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                        List<ActivityManager.AppTask> appTasks = ((ActivityManager) systemService).getAppTasks();
                        ActivityBase activityBase = activity instanceof ActivityBase ? (ActivityBase) activity : null;
                        for (ActivityManager.AppTask appTask : appTasks) {
                            if (activity.getTaskId() == appTask.getTaskInfo().taskId) {
                                if (activityBase != null ? activityBase.dj() : false) {
                                    ComponentName componentName = appTask.getTaskInfo().topActivity;
                                    if ("com.miui.securitycenter".equals(componentName != null ? componentName.getPackageName() : null)) {
                                        ComponentName componentName2 = appTask.getTaskInfo().topActivity;
                                        if ("com.miui.appmanager.ApplicationsDetailsActivity".equals(componentName2 != null ? componentName2.getClassName() : null)) {
                                        }
                                        Log.d("DualScreenManager", C0644w3.i("mainscreen finishAndRemoveTask  ", appTask.getTaskInfo().taskId), new Object[0]);
                                        appTask.finishAndRemoveTask();
                                        break;
                                    }
                                    ComponentName componentName3 = appTask.getTaskInfo().topActivity;
                                    if ("com.android.permissioncontroller".equals(componentName3 != null ? componentName3.getPackageName() : null)) {
                                        Log.d("DualScreenManager", C0644w3.i("mainscreen finishAndRemoveTask  ", appTask.getTaskInfo().taskId), new Object[0]);
                                        appTask.finishAndRemoveTask();
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        z4 = false;
                        if (z4) {
                            return;
                        }
                        Log.d("DualScreenManager", "mainScreen finish", new Object[0]);
                        activity.finish();
                    }
                }
            }
        }

        @Override // androidx.view.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            l.f(lifecycleOwner, "lifecycleOwner");
            l.f(event, "event");
            int i10 = a.f15415a[event.ordinal()];
            if (i10 == 1) {
                ForegroundInfoListener.u0().getClass();
                ForegroundInfoListener.f13262c.add(this);
            } else {
                if (i10 != 2) {
                    return;
                }
                ForegroundInfoListener.u0().getClass();
                ForegroundInfoListener.f13262c.remove(this);
            }
        }
    }

    public interface a {
        void b();
    }

    public static final class b {
        public final DualScreenManager a() {
            DualScreenManager dualScreenManager = DualScreenManager.f15411f;
            if (dualScreenManager == null) {
                synchronized (this) {
                    dualScreenManager = DualScreenManager.f15411f;
                    if (dualScreenManager == null) {
                        dualScreenManager = new DualScreenManager();
                        DualScreenManager.f15411f = dualScreenManager;
                    }
                }
            }
            return dualScreenManager;
        }
    }

    public static void a(Handler handler) {
        l.f(handler, "handler");
        if (C3299k.c()) {
            Stack<WeakReference<Activity>> stackA = u9.a.a();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = stackA.iterator();
            while (it.hasNext()) {
                Activity activity = (Activity) ((WeakReference) it.next()).get();
                if (activity != null) {
                    arrayList.add(activity);
                }
            }
            ArrayList<MainScreenSelfieActivity> arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (obj instanceof MainScreenSelfieActivity) {
                    arrayList2.add(obj);
                }
            }
            for (MainScreenSelfieActivity mainScreenSelfieActivity : arrayList2) {
                if (!mainScreenSelfieActivity.isFinishing() && d(mainScreenSelfieActivity)) {
                    mainScreenSelfieActivity.getWindow().addFlags(128);
                    handler.sendEmptyMessageDelayed(111, 120000L);
                }
            }
        }
    }

    public static void b() {
        if (C3299k.c()) {
            Stack<WeakReference<Activity>> stackA = u9.a.a();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = stackA.iterator();
            while (it.hasNext()) {
                Activity activity = (Activity) ((WeakReference) it.next()).get();
                if (activity != null) {
                    arrayList.add(activity);
                }
            }
            ArrayList<MainScreenSelfieActivity> arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (obj instanceof MainScreenSelfieActivity) {
                    arrayList2.add(obj);
                }
            }
            for (MainScreenSelfieActivity mainScreenSelfieActivity : arrayList2) {
                if (!mainScreenSelfieActivity.isFinishing() && d(mainScreenSelfieActivity)) {
                    mainScreenSelfieActivity.getWindow().clearFlags(128);
                    C2799d.b(mainScreenSelfieActivity, 0);
                }
            }
        }
    }

    public static void c(int i10) {
        G0.a aVar = G0.b.b.a().f2975a;
        if (aVar != null ? aVar.f2973a : false) {
            return;
        }
        Stack<WeakReference<Activity>> stackA = u9.a.a();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = stackA.iterator();
        while (it.hasNext()) {
            Activity activity = (Activity) ((WeakReference) it.next()).get();
            if (activity != null) {
                arrayList.add(activity);
            }
        }
        ArrayList<ActivityBase> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof ActivityBase) {
                arrayList2.add(obj);
            }
        }
        for (ActivityBase activityBase : arrayList2) {
            Display display = activityBase.getDisplay();
            Integer numValueOf = display != null ? Integer.valueOf(display.getDisplayId()) : null;
            if (numValueOf == null || i10 != numValueOf.intValue()) {
                Log.d("DualScreenManager", "closeAllActivitiesBut " + activityBase + " ,curDisplay= " + i10 + ",display=" + numValueOf, new Object[0]);
                if (activityBase.f11989l) {
                    if (activityBase instanceof Camera) {
                        Camera camera = (Camera) activityBase;
                        camera.Oj();
                        Log.d("TAG", "setCloseFromCamera: true", new Object[0]);
                        camera.f12094T1 = true;
                    }
                    activityBase.finishAndRemoveTask();
                } else {
                    Object systemService = activityBase.getSystemService(IDMServer.PERSIST_TYPE_ACTIVITY);
                    l.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                    List<ActivityManager.AppTask> appTasks = ((ActivityManager) systemService).getAppTasks();
                    l.c(appTasks);
                    for (ActivityManager.AppTask appTask : appTasks) {
                        ActivityManager.RecentTaskInfo taskInfo = appTask.getTaskInfo();
                        if (taskInfo != null) {
                            int i11 = taskInfo.taskId;
                            Integer numValueOf2 = Integer.valueOf(i11);
                            if (i11 != activityBase.getTaskId()) {
                                numValueOf2 = null;
                            }
                            if (numValueOf2 != null) {
                                appTask.setExcludeFromRecents(true);
                            }
                        }
                    }
                }
            }
        }
    }

    public static boolean d(Activity activity) {
        l.f(activity, "activity");
        Display display = activity.getDisplay();
        return (display != null ? display.getDisplayId() : 0) == 0;
    }

    public static boolean e() {
        IBinder service = ServiceManager.getService("power");
        boolean z4 = false;
        if (service == null) {
            return false;
        }
        Parcel parcelObtain = Parcel.obtain();
        l.e(parcelObtain, "obtain(...)");
        Parcel parcelObtain2 = Parcel.obtain();
        l.e(parcelObtain2, "obtain(...)");
        try {
            try {
                parcelObtain.writeInterfaceToken("android.os.IPowerManager");
                service.transact(16777209, parcelObtain, parcelObtain2, 0);
                int i10 = parcelObtain2.readInt();
                Log.d("DualScreenManager", "the second screen status is : " + i10, new Object[0]);
                if (i10 == 1) {
                    z4 = true;
                }
            } catch (RemoteException unused) {
                Log.e("DualScreenManager", "getSecondScreenStatus failed!", new Object[0]);
            }
            return z4;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public static void f(int i10, boolean z4) {
        Log.d("DualScreenManager", C0644w3.i("start camera display id is : ", i10), new Object[0]);
        Stack<WeakReference<Activity>> stackA = u9.a.a();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = stackA.iterator();
        while (it.hasNext()) {
            Activity activity = (Activity) ((WeakReference) it.next()).get();
            if (activity != null) {
                arrayList.add(activity);
            }
        }
        ArrayList<Camera> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof Camera) {
                arrayList2.add(obj);
            }
        }
        for (Camera camera : arrayList2) {
            if (camera.f11989l && !camera.isFinishing() && i10 == camera.getDisplay().getDisplayId()) {
                Log.d("DualScreenManager", "camera has started return", new Object[0]);
                return;
            }
        }
        Intent intent = new Intent(Global.getContext(), (Class<?>) Camera.class);
        intent.addFlags(402653184);
        if (i10 == C2799d.a()) {
            intent.addFlags(8388608);
        }
        intent.putExtra("isOpenFromSelfie", z4);
        Global.getContext().startActivity(intent, ActivityOptions.makeBasic().setLaunchDisplayId(i10).toBundle());
    }

    public static void i(int i10) {
        Log.d("DualScreenManager", C0644w3.i("stop camera display id is : ", i10), new Object[0]);
        Stack<WeakReference<Activity>> stackA = u9.a.a();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = stackA.iterator();
        while (it.hasNext()) {
            Activity activity = (Activity) ((WeakReference) it.next()).get();
            if (activity != null) {
                arrayList.add(activity);
            }
        }
        ArrayList<Camera> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof Camera) {
                arrayList2.add(obj);
            }
        }
        for (Camera camera : arrayList2) {
            if (camera.f11989l && i10 == camera.getDisplay().getDisplayId() && !camera.isFinishing()) {
                Log.d("DualScreenManager", "stop camera", new Object[0]);
                camera.f12093S1 = true;
                camera.finishAndRemoveTask();
            }
        }
    }

    public static void j(int i10, boolean z4) {
        Log.d("DualScreenManager", C0644w3.i("stop selfie display id is : ", i10), new Object[0]);
        Stack<WeakReference<Activity>> stackA = u9.a.a();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = stackA.iterator();
        while (it.hasNext()) {
            Activity activity = (Activity) ((WeakReference) it.next()).get();
            if (activity != null) {
                arrayList.add(activity);
            }
        }
        ArrayList<MainScreenSelfieActivity> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof MainScreenSelfieActivity) {
                arrayList2.add(obj);
            }
        }
        for (MainScreenSelfieActivity mainScreenSelfieActivity : arrayList2) {
            Display display = mainScreenSelfieActivity.getDisplay();
            if (display != null && display.getDisplayId() == i10 && (mainScreenSelfieActivity.f14525k || (i10 == 0 && C2802g.d()))) {
                Log.d("DualScreenManager", "stop selfie", new Object[0]);
                mainScreenSelfieActivity.f14528n = z4;
                mainScreenSelfieActivity.finishAndRemoveTask();
            }
        }
    }

    public final void g(int i10, boolean z4) {
        Log.d("DualScreenManager", "start selfie display id is : " + i10 + " , " + this.f15413c, new Object[0]);
        Intent intent = new Intent(Global.getContext(), (Class<?>) MainScreenSelfieActivity.class);
        intent.addFlags(402653184);
        if (i10 == C2799d.a()) {
            intent.addFlags(8388608);
        }
        intent.putExtra("isLaunchFromThirdApp", this.f15413c);
        intent.putExtra("isOpenFromCamera", z4);
        Global.getContext().startActivity(intent, ActivityOptions.makeBasic().setLaunchDisplayId(i10).toBundle());
    }

    public final void h(Activity activity) {
        l.f(activity, "activity");
        Stack<WeakReference<Activity>> stackA = u9.a.a();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = stackA.iterator();
        while (it.hasNext()) {
            Activity activity2 = (Activity) ((WeakReference) it.next()).get();
            if (activity2 != null) {
                arrayList.add(activity2);
            }
        }
        ArrayList<MainScreenSelfieActivity> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof MainScreenSelfieActivity) {
                arrayList2.add(obj);
            }
        }
        for (MainScreenSelfieActivity mainScreenSelfieActivity : arrayList2) {
            if (mainScreenSelfieActivity.f14525k && !mainScreenSelfieActivity.isFinishing() && activity.getDisplay().getDisplayId() != mainScreenSelfieActivity.getDisplay().getDisplayId()) {
                return;
            }
        }
        Stack<WeakReference<Activity>> stackA2 = u9.a.a();
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it2 = stackA2.iterator();
        while (it2.hasNext()) {
            Activity activity3 = (Activity) ((WeakReference) it2.next()).get();
            if (activity3 != null) {
                arrayList3.add(activity3);
            }
        }
        ArrayList<MainScreenSelfieActivity> arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (obj2 instanceof MainScreenSelfieActivity) {
                arrayList4.add(obj2);
            }
        }
        for (MainScreenSelfieActivity mainScreenSelfieActivity2 : arrayList4) {
            if (!mainScreenSelfieActivity2.isFinishing() && !mainScreenSelfieActivity2.isDestroyed()) {
                mainScreenSelfieActivity2.f14528n = true;
                if (mainScreenSelfieActivity2.getTaskId() == activity.getTaskId()) {
                    mainScreenSelfieActivity2.finish();
                } else {
                    mainScreenSelfieActivity2.finishAndRemoveTask();
                }
            }
        }
        if (!d(activity)) {
            if (d(activity)) {
                return;
            }
            Log.d("DualScreenManager", "the main screen show", new Object[0]);
            g(0, true);
            return;
        }
        Log.d("DualScreenManager", "the second screen registerSubScreenState", new Object[0]);
        if (this.b == null) {
            this.b = new h();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("miui.intent.action.SUB_SCREEN_ON");
            intentFilter.addAction("miui.intent.action.SUB_SCREEN_OFF");
            Global.getContext().registerReceiver(this.b, intentFilter, C2796a.d());
        }
        if (j.I() || !e()) {
            return;
        }
        Log.d("DualScreenManager", "the second screen show", new Object[0]);
        new Handler(Looper.getMainLooper()).post(new B2(this, 22));
    }

    public final void k(Activity activity, FragmentManager fragmentManager, boolean z4) {
        Disposable disposable;
        l.f(activity, "activity");
        l.f(fragmentManager, "fragmentManager");
        if (!z4) {
            G0.b.b.a().a("secondScreen_finish", false);
            Display display = activity.getDisplay();
            if (display != null) {
                c(display.getDisplayId());
            }
            h(activity);
            if (k.b() < 0) {
                m.impl().ifPresent(new P1(new C0863b(5), 24));
            }
            B.impl().ifPresent(new C0693i0(new c(4), 24));
            InterfaceC1108z0.impl().ifPresent(new e(new V2.e(2), 0));
            return;
        }
        Disposable disposable2 = this.d;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.d) != null) {
            disposable.dispose();
        }
        B2.a aVar = new B2.a(2, new WeakReference(activity), this);
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("FragmentSecondScreenAuthorize");
        DialogFragment dialogFragment = fragmentFindFragmentByTag instanceof DialogFragment ? (DialogFragment) fragmentFindFragmentByTag : null;
        if (dialogFragment != null) {
            fragmentManager.beginTransaction().remove(dialogFragment).commitAllowingStateLoss();
        }
        FragmentSecondScreenAuthorize fragmentSecondScreenAuthorize = new FragmentSecondScreenAuthorize();
        fragmentSecondScreenAuthorize.setStyle(2, R.style.h4v);
        fragmentSecondScreenAuthorize.f14015a = new X0.a(this, activity);
        fragmentManager.beginTransaction().add(fragmentSecondScreenAuthorize, "FragmentSecondScreenAuthorize").commitAllowingStateLoss();
        aVar.run();
    }

    public final void l(Camera camera) {
        if (this.b == null) {
            return;
        }
        if (!d(camera)) {
            Log.d("DualScreenManager", "the screen is not main", new Object[0]);
        } else {
            Global.getContext().unregisterReceiver(this.b);
            this.b = null;
        }
    }
}
