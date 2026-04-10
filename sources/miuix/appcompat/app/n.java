package miuix.appcompat.app;

import androidx.view.OnBackPressedCallback;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends OnBackPressedCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f24716a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(m mVar) {
        super(true);
        this.f24716a = mVar;
    }

    @Override // androidx.view.OnBackPressedCallback
    public final void handleOnBackPressed() {
        this.f24716a.f24702e0.i();
    }
}
