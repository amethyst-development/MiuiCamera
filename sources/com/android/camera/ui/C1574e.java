package com.android.camera.ui;

import com.android.camera.log.Log;
import miuix.view.i;

/* JADX INFO: renamed from: com.android.camera.ui.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1574e implements i.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BlurBackgroundView f16910a;

    public C1574e(BlurBackgroundView blurBackgroundView) {
        this.f16910a = blurBackgroundView;
    }

    @Override // miuix.view.i.a
    public final void c(miuix.view.i iVar) {
        int[] iArr = Ri.a.f8305a;
        int[] iArr2 = Ri.c.f8307a;
        int i10 = this.f16910a.f15962l;
        iVar.f26632j = iArr;
        iVar.f26633k = iArr2;
        iVar.f26634l = i10;
    }

    @Override // miuix.view.i.a
    public final void d(boolean z4) {
        Log.d("BaseBlurView", A.O.b("onBlurEnableStateChanged ", z4), new Object[0]);
        this.f16910a.i(z4);
    }

    @Override // miuix.view.i.a
    public final void e(boolean z4) {
        Log.d("BaseBlurView", A.O.b("onBlurApplyStateChanged ", z4), new Object[0]);
        BlurBackgroundView blurBackgroundView = this.f16910a;
        if (z4) {
            blurBackgroundView.setBackground(null);
        } else {
            blurBackgroundView.setBackground(blurBackgroundView.f15961k);
        }
    }
}
