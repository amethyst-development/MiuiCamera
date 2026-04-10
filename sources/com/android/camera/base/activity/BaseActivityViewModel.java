package com.android.camera.base.activity;

import Ag.a;
import Cd.d;
import We.n;
import androidx.view.SavedStateHandle;
import androidx.view.ViewModel;
import com.android.camera.SensorStateManager;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0080@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0006\u0010\u001e\u001a\u00020\u001fJ\u0006\u0010 \u001a\u00020\u001fJ\u0006\u0010!\u001a\u00020\u001fJ#\u0010\"\u001a\u00020\u001f2\b\b\u0002\u0010#\u001a\u00020$2\u000e\b\u0004\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001f0&H\u0082\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148G¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0016R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00148G¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0016¨\u0006'"}, d2 = {"Lcom/android/camera/base/activity/BaseActivityViewModel;", "Landroidx/lifecycle/ViewModel;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "sensorStateManager", "Lcom/android/camera/SensorStateManager;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lcom/android/camera/SensorStateManager;)V", "orientationObserver", "Lcom/android/camera/base/sensor/OrientationObserver;", "getOrientationObserver", "()Lcom/android/camera/base/sensor/OrientationObserver;", "orientationObserver$delegate", "Lkotlin/Lazy;", "foldStateObserver", "Lcom/android/camera/base/sensor/FoldStateObserver;", "getFoldStateObserver", "()Lcom/android/camera/base/sensor/FoldStateObserver;", "foldStateObserver$delegate", "foldTypeState", "Landroidx/lifecycle/LiveData;", "Lcom/android/camera/base/sensor/FoldTypeState;", "()Landroidx/lifecycle/LiveData;", "orientationState", "", "checkStorageState", "Lkotlinx/coroutines/flow/Flow;", "", "checkStorageState$base_module_release", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initFoldTypeStateObserver", "", "enableOrientationObserver", "disableOrientationObserver", "invokeWithCTAPermitted", "context", "Lkotlin/coroutines/CoroutineContext;", "block", "Lkotlin/Function0;", "base-module_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BaseActivityViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SensorStateManager f12773a;
    public final n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f12774c;

    public BaseActivityViewModel(SavedStateHandle savedStateHandle, SensorStateManager sensorStateManager) {
        l.f(savedStateHandle, "savedStateHandle");
        l.f(sensorStateManager, "sensorStateManager");
        this.f12773a = sensorStateManager;
        this.b = a.w(new d(7));
        this.f12774c = a.w(new InterfaceC2906a() { // from class: R.g
            @Override // lf.InterfaceC2906a
            public final Object invoke() {
                return new S.c(this.f8113a.f12773a);
            }
        });
    }
}
