package com.android.camera.fragment.top;

import V3.InterfaceC1088p;
import android.view.View;
import android.widget.FrameLayout;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually;
import java.util.function.Consumer;

/* JADX INFO: renamed from: com.android.camera.fragment.top.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1524k implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14932a;
    public final /* synthetic */ View b;

    public /* synthetic */ C1524k(View view, int i10) {
        this.f14932a = i10;
        this.b = view;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = this.f14932a;
        View view = this.b;
        switch (i10) {
            case 0:
                FragmentTopAlert.lambda$onClick$24(view, (InterfaceC1088p) obj);
                break;
            default:
                FragmentCineManually.lambda$initPortraitCineManuallyLayout$6(view, (FrameLayout.LayoutParams) obj);
                break;
        }
    }
}
