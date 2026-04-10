package com.android.camera.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.Rect;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoIgnore;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class FlashHaloView extends ShapeBackGroundView {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final int f16208q0 = Color.argb(204, 0, 0, 0);

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f16209g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public Rect f16210h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public Rect f16211i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public Rect f16212j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public Path f16213k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public float[] f16214l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public ObjectAnimator f16215m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public ObjectAnimator f16216n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public AnimatorSet f16217o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public AnimatorSet f16218p0;

    public FlashHaloView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16209g0 = false;
        this.f16214l0 = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
    }

    @Override // com.android.camera.ui.ShapeBackGroundView
    @JacocoIgnore(ignore = false, key = "!useNewScreenHaloStyle", type = 0)
    public final void i(int i10, int i11) {
        if (this.f16209g0) {
            return;
        }
        if (Z.a.f().S() && (i11 == 4 || i11 == 2)) {
            this.e.setColor(getResources().getColor(R.color.foreground_normal, null));
        } else {
            this.e.setColor(Y.d.f10231c.a(R.color.foreground_normal, true));
            this.e.setAlpha(i10);
        }
        invalidate();
    }

    @JacocoIgnore(ignore = false, key = "!useNewScreenHaloStyle", type = 0)
    public final void j(int i10, int i11, float f10, float[] fArr, int i12) {
        this.f16213k0.reset();
        Path path = this.f16213k0;
        float f11 = i10;
        float f12 = i11;
        Path.Direction direction = Path.Direction.CW;
        path.addRect(0.0f, 0.0f, f11, f12, direction);
        this.f16213k0.close();
        float[] fArr2 = this.f16214l0;
        float f13 = fArr2[0];
        float f14 = f13 - ((f13 - fArr[0]) * f10);
        float f15 = fArr2[1];
        float f16 = f15 - ((f15 - fArr[1]) * f10);
        float f17 = fArr2[2];
        float f18 = f17 - ((f17 - fArr[2]) * f10);
        float f19 = fArr2[3];
        float f20 = f19 - ((f19 - fArr[3]) * f10);
        if (Float.compare(f10, 1.0f) == 0) {
            this.f16214l0 = fArr;
        }
        float f21 = i12;
        this.f16213k0.addRoundRect(f14, f16, f11 - f18, f12 - f20, f21, f21, direction);
        this.f16213k0.close();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // com.android.camera.ui.ShapeBackGroundView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f16209g0) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (!C3594c.c()) {
                if (this.e.getColor() == f16208q0) {
                    return;
                }
            }
        }
        canvas.drawPath(this.f16213k0, this.e);
    }
}
