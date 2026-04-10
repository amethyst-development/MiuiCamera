package g5;

import A.C0587l0;
import A.RunnableC0532a0;
import A.Z;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.ui.DragLayout;
import com.android.camera.ui.PopupMenuLayout;
import com.android.camera2.compat.theme.custom.cv.more.DragAnimationConfigCV;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements DragLayout.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public PopupMenuLayout f22218a;

    @Override // com.android.camera.ui.DragLayout.c
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void E8(Z z4) {
        this.f22218a.E8(z4);
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final void L6(boolean z4) {
        a4.b.impl().ifPresent(new C0587l0(13));
        DragAnimationConfigCV.onDragStart(this.f22218a, z4, false);
    }

    @Override // com.android.camera.ui.DragLayout.c
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void T6(RunnableC0532a0 runnableC0532a0) {
        this.f22218a.T6(runnableC0532a0);
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final void Z(int i10, boolean z4) {
        if (C3290b.V()) {
            return;
        }
        PopupMenuLayout popupMenuLayout = this.f22218a;
        popupMenuLayout.setTranslationY(i10);
        DragAnimationConfigCV.onDragProgress(popupMenuLayout, i10, z4, false);
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final void h7(boolean z4) {
        PopupMenuLayout popupMenuLayout = this.f22218a;
        if (z4) {
            popupMenuLayout.setAlpha(0.0f);
            popupMenuLayout.setVisibility(8);
        } else {
            popupMenuLayout.setAlpha(1.0f);
            popupMenuLayout.setVisibility(0);
            popupMenuLayout.setTranslationY(0.0f);
        }
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final boolean i8(int i10, int i11) {
        this.f22218a.getClass();
        return false;
    }

    @Override // com.android.camera.ui.DragLayout.c
    @JacocoForceIgnore
    public final boolean na() {
        this.f22218a.getClass();
        return false;
    }
}
