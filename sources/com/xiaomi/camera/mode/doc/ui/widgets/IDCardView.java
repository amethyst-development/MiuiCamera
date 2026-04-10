package com.xiaomi.camera.mode.doc.ui.widgets;

import A.X;
import Sa.c;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import kotlin.jvm.internal.l;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes5.dex */
public class IDCardView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f18530a;
    public RectF b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RectF f18531c;
    public RectF d;
    public RectF e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RectF f18532f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f18533g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f18534h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Bitmap f18535i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Bitmap f18536j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Bitmap f18537k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Bitmap f18538l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Bitmap f18539m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f18540n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f18541o;

    public IDCardView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        this.f18530a = new Matrix();
        Paint paint = new Paint();
        this.f18533g = paint;
        paint.setAntiAlias(false);
        this.f18533g.setColor(getContext().getColor(Sa.a.id_card_big_rect_color));
        Paint paint2 = new Paint();
        this.f18534h = paint2;
        paint2.setAntiAlias(true);
    }

    @JacocoForceIgnore
    private static float getIDCardViewScale() {
        if (C3290b.c()) {
            return 1.193f;
        }
        if (C3290b.U()) {
            return 1.44f;
        }
        if (C3290b.f()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.k0();
        }
        return 1.0f;
    }

    @Nullable
    public final Bitmap a(int i10) {
        try {
            Context context = getContext();
            l.f(context, "context");
            return BitmapFactory.decodeResource(context.getResources(), i10);
        } catch (OutOfMemoryError e) {
            Log.e("IDCardView", "decodeResourceCatchOOM", e);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(@DrawableRes int i10, @DimenRes int i11, @DimenRes int i12, @DimenRes int i13, @DimenRes int i14) {
        float f10;
        float f11;
        Resources resources = getContext().getResources();
        float iDCardViewScale = getIDCardViewScale();
        float dimension = resources.getDimension(i11);
        float dimension2 = resources.getDimension(i12);
        float dimension3 = resources.getDimension(i13) * iDCardViewScale;
        float dimension4 = resources.getDimension(i14) * iDCardViewScale;
        this.f18539m = a(i10);
        Matrix matrix = this.f18530a;
        matrix.reset();
        matrix.postTranslate((-this.f18539m.getWidth()) / 2.0f, (-this.f18539m.getHeight()) / 2.0f);
        if (C3294f.z()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.T()) {
                RectF rectF = this.b;
                f11 = (dimension4 / 2.0f) + (dimension2 * iDCardViewScale) + rectF.left;
                f10 = (rectF.bottom - (dimension * iDCardViewScale)) - (dimension3 / 2.0f);
                matrix.postRotate(-90.0f);
            } else {
                RectF rectF2 = this.b;
                float f12 = (dimension * iDCardViewScale) + rectF2.left + (dimension3 / 2.0f);
                f10 = (dimension4 / 2.0f) + (dimension2 * iDCardViewScale) + rectF2.top;
                f11 = f12;
            }
        }
        matrix.postTranslate(f11, f10);
    }

    public final void c(boolean z4) {
        if (z4) {
            b(c.id_card_head, Sa.b.id_card_head_margin_left, Sa.b.id_card_head_margin_top, Sa.b.id_card_head_rect_width, Sa.b.id_card_head_rect_height);
        } else {
            b(c.id_card_emblem, Sa.b.id_card_emblem_margin_left, Sa.b.id_card_emblem_margin_top, Sa.b.id_card_emblem_rect_width, Sa.b.id_card_emblem_rect_height);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(Rect rect) {
        float dimension;
        float dimension2;
        Resources resources = getContext().getResources();
        float iDCardViewScale = getIDCardViewScale();
        if (C3294f.z()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.T()) {
                dimension = resources.getDimension(Sa.b.id_card_rect_height) * iDCardViewScale;
                dimension2 = resources.getDimension(Sa.b.id_card_rect_width);
            } else {
                dimension = resources.getDimension(Sa.b.id_card_rect_width) * iDCardViewScale;
                dimension2 = resources.getDimension(Sa.b.id_card_rect_height);
            }
        }
        float f10 = dimension2 * iDCardViewScale;
        float fE = X.e(rect.width(), dimension, 2.0f, rect.left);
        float fE2 = X.e(rect.height(), f10, 2.0f, rect.top);
        this.f18531c = new RectF(0.0f, 0.0f, C3294f.f28101g, fE2);
        float f11 = f10 + fE2;
        this.d = new RectF(0.0f, fE2, fE, f11);
        float f12 = dimension + fE;
        this.e = new RectF(f12, fE2, C3294f.f28101g, f11);
        this.f18532f = new RectF(0.0f, f11, C3294f.f28101g, C3294f.f28100f);
        RectF rectF = new RectF();
        this.b = rectF;
        rectF.left = fE;
        rectF.top = fE2;
        rectF.right = f12;
        rectF.bottom = f11;
        this.f18535i = a(c.id_card_1);
        this.f18536j = a(c.id_card_2);
        this.f18537k = a(c.id_card_3);
        this.f18538l = a(c.id_card_4);
        this.f18540n = this.f18535i.getWidth();
        this.f18541o = this.f18535i.getHeight();
        c(true);
        invalidate();
    }

    public RectF getIDCardRectF() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawRect(this.f18531c, this.f18533g);
        canvas.drawRect(this.d, this.f18533g);
        canvas.drawRect(this.e, this.f18533g);
        canvas.drawRect(this.f18532f, this.f18533g);
        Bitmap bitmap = this.f18535i;
        if (bitmap != null) {
            RectF rectF = this.b;
            canvas.drawBitmap(bitmap, rectF.left, rectF.top, this.f18534h);
        }
        Bitmap bitmap2 = this.f18536j;
        if (bitmap2 != null) {
            RectF rectF2 = this.b;
            canvas.drawBitmap(bitmap2, rectF2.right - this.f18540n, rectF2.top, this.f18534h);
        }
        Bitmap bitmap3 = this.f18537k;
        if (bitmap3 != null) {
            RectF rectF3 = this.b;
            canvas.drawBitmap(bitmap3, rectF3.left, rectF3.bottom - this.f18541o, this.f18534h);
        }
        Bitmap bitmap4 = this.f18538l;
        if (bitmap4 != null) {
            RectF rectF4 = this.b;
            canvas.drawBitmap(bitmap4, rectF4.right - this.f18540n, rectF4.bottom - this.f18541o, this.f18534h);
        }
        Bitmap bitmap5 = this.f18539m;
        if (bitmap5 != null) {
            canvas.drawBitmap(bitmap5, this.f18530a, this.f18534h);
        }
    }
}
