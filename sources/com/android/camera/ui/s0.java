package com.android.camera.ui;

import android.annotation.SuppressLint;
import com.android.camera.ui.AbstractC1571c;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"InflateParams"})
public final class s0 implements K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ZoomViewMM f16987a;

    @Override // com.android.camera.ui.K
    public final void a(J adapter, int i10) {
        kotlin.jvm.internal.l.f(adapter, "adapter");
        this.f16987a.i((AbstractC1571c.a) adapter, i10);
    }

    @Override // com.android.camera.ui.K
    public final void b(float f10) {
        this.f16987a.setSelectOffset(f10);
    }

    @Override // com.android.camera.ui.K
    public final void c(AbstractC1571c.b bVar) {
        this.f16987a.setLayoutType(bVar);
    }

    @Override // com.android.camera.ui.K
    public final void d(float f10, boolean z4) {
        this.f16987a.j(f10);
    }

    @Override // com.android.camera.ui.K
    public final void e(int i10) {
        this.f16987a.setRotate(i10);
    }

    @Override // com.android.camera.ui.K
    public final void f(AbstractC1571c.e eVar) {
        this.f16987a.setListener(eVar);
    }

    @Override // com.android.camera.ui.K
    public final ZoomViewMM g() {
        return this.f16987a;
    }

    @Override // com.android.camera.ui.K
    public final void h(boolean z4) {
        ZoomViewMM zoomViewMM = this.f16987a;
        AbstractC1571c.a aVar = zoomViewMM.b;
        if (aVar != null) {
            aVar.updateColor(z4);
        }
        zoomViewMM.postInvalidate();
    }

    @Override // com.android.camera.ui.K
    public final AbstractC1571c.a i() {
        return this.f16987a.getDrawAdapter();
    }

    @Override // com.android.camera.ui.K
    public final void setContentDescription(CharSequence charSequence) {
        this.f16987a.setContentDescription(charSequence);
    }
}
