package ui;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import qi.C3197a;

/* JADX INFO: renamed from: ui.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3441i extends ViewOutlineProvider {
    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        if (view.getWidth() == 0 || view.getHeight() == 0) {
            return;
        }
        outline.setAlpha(Zh.d.h(view.getContext(), C3197a.popupWindowShadowAlpha, 0.3f));
        if (view.getBackground() != null) {
            view.getBackground().getOutline(outline);
        }
    }
}
