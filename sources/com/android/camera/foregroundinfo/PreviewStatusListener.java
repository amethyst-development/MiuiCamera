package com.android.camera.foregroundinfo;

import androidx.annotation.NonNull;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import miui.process.ForegroundInfo;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class PreviewStatusListener implements IForegroundInfoCamera {

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13265a;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            f13265a = iArr;
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13265a[Lifecycle.Event.ON_PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    static {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
    }

    @Override // com.android.camera.foregroundinfo.IForegroundInfoCamera
    public final void onForegroundInfoChanged(ForegroundInfo foregroundInfo) {
        throw null;
    }

    @Override // androidx.view.LifecycleEventObserver
    public final void onStateChanged(@NonNull LifecycleOwner lifecycleOwner, @NonNull Lifecycle.Event event) {
        int i10 = a.f13265a[event.ordinal()];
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
