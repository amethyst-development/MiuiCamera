package V1;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8929a;
    public final /* synthetic */ View b;

    public /* synthetic */ l(View view, int i10) {
        this.f8929a = i10;
        this.b = view;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.fragment.beauty.BaseImageTextAdapter.e(android.view.View):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.f1(android.view.View):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8929a) {
            case 0:
                this.b.sendAccessibilityEvent(128);
                break;
            case 1:
                this.b.sendAccessibilityEvent(128);
                break;
            default:
                this.b.sendAccessibilityEvent(128);
                break;
        }
    }
}
