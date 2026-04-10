package bi;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ miuix.internal.widget.a f11585a;

    public e(miuix.internal.widget.a aVar) {
        this.f11585a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        miuix.internal.widget.a aVar = this.f11585a;
        WindowInsets rootWindowInsets = aVar.f25740c.getDecorView().getRootWindowInsets();
        if (rootWindowInsets != null) {
            aVar.f(rootWindowInsets);
        }
    }
}
