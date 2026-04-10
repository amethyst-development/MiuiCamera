package com.android.camera2.compat.theme.custom.lc.equipstreet;

import Q3.a;
import android.content.Context;
import android.graphics.Rect;
import com.android.camera.R;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000eH\u0016R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/android/camera2/compat/theme/custom/lc/equipstreet/EquipStreetPreviewConfigNew;", "Lcom/android/camera/preview/IPreviewConfig;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "mWidth", "", "getMWidth", "()I", "setMWidth", "(I)V", "mLeftOrRight", "overlayRect", "Landroid/graphics/Rect;", "uiStyle", "rect", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EquipStreetPreviewConfigNew implements a {
    private int mLeftOrRight;
    private int mWidth;

    public EquipStreetPreviewConfigNew(Context context) {
        l.f(context, "context");
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.brm);
        this.mLeftOrRight = dimensionPixelSize;
        this.mWidth = C3294f.f28101g - (dimensionPixelSize * 2);
    }

    public final int getMWidth() {
        return this.mWidth;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    @Override // Q3.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Rect overlayRect(int uiStyle, Rect rect) {
        int i10;
        l.f(rect, "rect");
        int iRound = Math.round(C3294f.f28100f * 0.4397f);
        if (!C3290b.S()) {
            i10 = 0;
        } else if (uiStyle == 0) {
            i10 = (this.mWidth * 4) / 3;
        } else if (uiStyle == 2) {
            i10 = (this.mWidth * 3) / 2;
        } else if (uiStyle == 4) {
            i10 = this.mWidth;
        }
        if (this.mWidth == 0 || i10 == 0) {
            return rect;
        }
        int i11 = iRound - (i10 / 2);
        int i12 = this.mLeftOrRight;
        return new Rect(i12, i11, this.mWidth + i12, i10 + i11);
    }

    public final void setMWidth(int i10) {
        this.mWidth = i10;
    }
}
