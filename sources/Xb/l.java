package Xb;

import android.view.ViewTreeObserver;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes5.dex */
public final class l implements ViewTreeObserver.OnWindowAttachListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f10127a;

    public l(m mVar) {
        this.f10127a = mVar;
    }

    @Override // android.view.ViewTreeObserver.OnWindowAttachListener
    public final void onWindowAttached() {
        Log.v("DetachableClickListener", "dialog attach to window");
    }

    @Override // android.view.ViewTreeObserver.OnWindowAttachListener
    public final void onWindowDetached() {
        m mVar = this.f10127a;
        mVar.f10128a = null;
        mVar.b = null;
    }
}
