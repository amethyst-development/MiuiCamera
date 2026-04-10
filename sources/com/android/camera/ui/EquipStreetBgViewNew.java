package com.android.camera.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.android.camera.R;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\bH\u0016J\u0010\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#H\u0016J\u0010\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020&H\u0014R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/android/camera/ui/EquipStreetBgViewNew;", "Landroid/view/View;", "Lcom/android/camera/ui/IEquipStreetBgView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "mPreviewRect", "Landroid/graphics/RectF;", "mPreview3OutRect", "mPreview2OutRect", "mFirstBackGroundPaint", "Landroid/graphics/Paint;", "mSecondBackGroundPaint", "mThirdBackGroundPaint", "mClearPaint", "mPath", "Landroid/graphics/Path;", "mInner1DiffRect", "Landroid/graphics/Rect;", "mInner2DiffRect", "mInnerRadius", "", "mOutRadius", "setPreviewRect", "", "previewRect", "screenHeight", "setTheme", "theme", "", "onDraw", "canvas", "Landroid/graphics/Canvas;", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EquipStreetBgViewNew extends View implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RectF f16106a;
    public final RectF b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f16107c;
    public final Paint d;
    public final Paint e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f16108f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f16109g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Path f16110h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Rect f16111i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Rect f16112j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f16113k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f16114l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EquipStreetBgViewNew(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        kotlin.jvm.internal.l.f(context, "context");
        this.f16106a = new RectF();
        this.b = new RectF();
        this.f16107c = new RectF();
        Paint paint = new Paint(1);
        this.d = paint;
        Paint paint2 = new Paint(1);
        this.e = paint2;
        Paint paint3 = new Paint(1);
        this.f16108f = paint3;
        Paint paint4 = new Paint(1);
        this.f16109g = paint4;
        Path path = new Path();
        this.f16110h = path;
        Rect rect = new Rect();
        this.f16111i = rect;
        Rect rect2 = new Rect();
        this.f16112j = rect2;
        setLayerType(1, null);
        path.setFillType(Path.FillType.EVEN_ODD);
        rect2.set(getResources().getDimensionPixelSize(R.dimen.brm), getResources().getDimensionPixelSize(R.dimen.bsf), getResources().getDimensionPixelSize(R.dimen.brm), getResources().getDimensionPixelSize(R.dimen.brl));
        rect.set(0, getResources().getDimensionPixelSize(R.dimen.brk), 0, getResources().getDimensionPixelSize(R.dimen.brk));
        this.f16113k = getResources().getDimensionPixelSize(R.dimen.brn);
        this.f16114l = getResources().getDimensionPixelSize(R.dimen.bro);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setColor(getResources().getColor(R.color.widget_background_color_dark, null));
        paint2.setStyle(style);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
        paint2.setColor(getResources().getColor(R.color.equipstreet_new_second_bg_color, null));
        paint3.setStyle(style);
        paint3.setColor(getResources().getColor(R.color.black, null));
        paint4.setStyle(style);
        paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    @Override // com.android.camera.ui.H
    public final void a(int i10, Rect rect) {
        if (!kotlin.jvm.internal.l.a(this.f16106a, new RectF(rect))) {
            RectF rectF = new RectF(rect);
            this.f16106a = rectF;
            RectF rectF2 = this.b;
            float f10 = rectF.left;
            Rect rect2 = this.f16112j;
            rectF2.set(f10 - rect2.left, rectF.top - rect2.top, rectF.right + rect2.right, rectF.bottom + rect2.bottom);
            RectF rectF3 = this.f16107c;
            float f11 = rectF2.left;
            Rect rect3 = this.f16111i;
            rectF3.set(f11 - rect3.left, rectF2.top - rect3.top, rectF2.right + rect3.right, rectF2.bottom + rect3.bottom);
            Path path = this.f16110h;
            path.reset();
            RectF rectF4 = new RectF(rectF2);
            Path.Direction direction = Path.Direction.CW;
            float f12 = this.f16113k;
            path.addRoundRect(rectF4, f12, f12, direction);
            path.close();
            path.addRoundRect(new RectF(this.f16106a), f12, f12, direction);
            path.close();
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        kotlin.jvm.internal.l.f(canvas, "canvas");
        canvas.save();
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.d);
        RectF rectF = this.f16107c;
        Paint paint = this.e;
        float f10 = this.f16114l;
        canvas.drawRoundRect(rectF, f10, f10, paint);
        canvas.drawPath(this.f16110h, this.f16108f);
        RectF rectF2 = this.f16106a;
        Paint paint2 = this.f16109g;
        float f11 = this.f16113k;
        canvas.drawRoundRect(rectF2, f11, f11, paint2);
        canvas.restore();
    }

    @Override // com.android.camera.ui.H
    public void setTheme(String theme) {
        kotlin.jvm.internal.l.f(theme, "theme");
    }
}
