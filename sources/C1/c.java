package C1;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1301a;
    public final /* synthetic */ View b;

    public /* synthetic */ c(View view, int i10) {
        this.f1301a = i10;
        this.b = view;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.manually.adapter.PictureStyleAdapterMM.f(android.view.View):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1301a) {
            case 0:
                this.b.sendAccessibilityEvent(128);
                break;
            default:
                this.b.sendAccessibilityEvent(128);
                break;
        }
    }
}
