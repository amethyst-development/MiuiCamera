package com.android.camera.ui;

import M.i;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;

/* JADX INFO: renamed from: com.android.camera.ui.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1585p implements i.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DragLayout f16977a;

    public C1585p(DragLayout dragLayout) {
        this.f16977a = dragLayout;
    }

    @Override // M.i.c
    public final void a(float f10) {
        DragLayout dragLayout = this.f16977a;
        if (dragLayout.f16074n != 2) {
            return;
        }
        dragLayout.f16066f = f10;
        dragLayout.l((int) f10, dragLayout.f16068h);
    }

    @Override // M.i.c
    public final void b() {
        DragLayout dragLayout = this.f16977a;
        if (dragLayout.f16074n == 2) {
            dragLayout.setState(dragLayout.f16068h ? 4 : 3);
            dragLayout.k(dragLayout.f16068h);
            Log.d("DragLayout", "anim end.", new Object[0]);
        }
    }

    @Override // M.i.c
    @JacocoForceIgnore
    public final void onCancel() {
    }

    @Override // M.i.c
    public final void onStart() {
        DragLayout dragLayout = this.f16977a;
        int i10 = dragLayout.f16074n;
        if (i10 == 4 || i10 == 3) {
            boolean z4 = i10 == 3;
            dragLayout.f16069i = z4;
            dragLayout.f16068h = z4;
            dragLayout.setState(2);
            dragLayout.m(dragLayout.f16069i);
            Log.d("DragLayout", "anim start. mCurDirectionIsUp = " + dragLayout.f16068h, new Object[0]);
        }
    }
}
