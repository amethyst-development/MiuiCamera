package com.uber.autodispose.android.lifecycle;

import S8.a;
import androidx.view.GeneratedAdapter;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import androidx.view.MethodCallsLogger;

/* JADX INFO: loaded from: classes4.dex */
public class LifecycleEventsObservable_ArchLifecycleObserver_LifecycleAdapter implements GeneratedAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f18146a;

    public LifecycleEventsObservable_ArchLifecycleObserver_LifecycleAdapter(a aVar) {
        this.f18146a = aVar;
    }

    @Override // androidx.view.GeneratedAdapter
    public final void callMethods(LifecycleOwner lifecycleOwner, Lifecycle.Event event, boolean z4, MethodCallsLogger methodCallsLogger) {
        boolean z7 = methodCallsLogger != null;
        if (z4) {
            if (!z7 || methodCallsLogger.approveCall("onStateChange", 4)) {
                this.f18146a.onStateChange(lifecycleOwner, event);
            }
        }
    }
}
