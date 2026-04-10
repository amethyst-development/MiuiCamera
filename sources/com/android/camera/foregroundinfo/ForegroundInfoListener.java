package com.android.camera.foregroundinfo;

import Q1.e;
import androidx.annotation.NonNull;
import androidx.view.Lifecycle;
import androidx.view.LifecycleEventObserver;
import androidx.view.LifecycleOwner;
import com.android.camera.log.Log;
import java.util.HashSet;
import java.util.Iterator;
import miui.process.ForegroundInfo;
import miui.process.IForegroundInfoListener;
import s0.C3299k;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class ForegroundInfoListener extends IForegroundInfoListener.Stub implements LifecycleEventObserver {
    public static volatile ForegroundInfoListener b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashSet f13262c = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f13263a = false;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13264a;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            f13264a = iArr;
            try {
                iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13264a[Lifecycle.Event.ON_DESTROY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private ForegroundInfoListener() {
    }

    public static ForegroundInfoListener u0() {
        if (b == null) {
            synchronized (ForegroundInfoListener.class) {
                try {
                    if (b == null) {
                        b = new ForegroundInfoListener();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public static boolean v0() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        boolean z7 = C3593b.G() && C3594c.c() && e.c().d();
        c3593b.e.getClass();
        return z7 || C3299k.c();
    }

    @Override // miui.process.IForegroundInfoListener
    public final void onForegroundInfoChanged(ForegroundInfo foregroundInfo) {
        Log.d("ForegroundInfoListener", "onForegroundInfoChanged1, foregroundInfo " + foregroundInfo, new Object[0]);
        try {
            Iterator it = f13262c.iterator();
            while (it.hasNext()) {
                ((IForegroundInfoCamera) it.next()).onForegroundInfoChanged(foregroundInfo);
            }
        } catch (Exception e) {
            Log.e("ForegroundInfoListener", "onForegroundInfoChanged: ", e);
        }
    }

    @Override // androidx.view.LifecycleEventObserver
    public final void onStateChanged(@NonNull LifecycleOwner lifecycleOwner, @NonNull Lifecycle.Event event) {
        int i10 = a.f13264a[event.ordinal()];
        if (i10 == 1) {
            ForegroundInfoListener foregroundInfoListenerU0 = u0();
            if (this.f13263a) {
                return;
            }
            try {
                Class.forName("miui.process.ProcessManager").getMethod("registerForegroundInfoListener", IForegroundInfoListener.class).invoke(null, foregroundInfoListenerU0);
                this.f13263a = true;
                return;
            } catch (Exception e) {
                Log.e("ForegroundInfoListener", "registerForegroundInfoListener: ", e);
                return;
            }
        }
        if (i10 != 2) {
            return;
        }
        ForegroundInfoListener foregroundInfoListenerU02 = u0();
        if (this.f13263a) {
            try {
                Class.forName("miui.process.ProcessManager").getMethod("unregisterForegroundInfoListener", IForegroundInfoListener.class).invoke(null, foregroundInfoListenerU02);
                this.f13263a = false;
            } catch (Exception e2) {
                Log.e("ForegroundInfoListener", "unregisterForegroundInfoListener: ", e2);
            }
        }
    }
}
