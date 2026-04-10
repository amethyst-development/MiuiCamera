package com.xiaomi.camera.features.ocr.ui.widgets;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.android.camera.log.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import pa.C3150a;
import pa.C3151b;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 >2\u00020\u0001:\u0001>B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010%\u001a\u00020&2\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010'\u001a\u00020&2\u0006\u0010 \u001a\u00020\u0007J\u0018\u0010(\u001a\u00020&2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0007J+\u0010-\u001a\u00020&2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001f0/2\u0006\u00100\u001a\u00020\u000e2\u0006\u00101\u001a\u00020\u000eH\u0002¢\u0006\u0002\u00102J\u0018\u00103\u001a\u00020&2\u0006\u00100\u001a\u00020\u000e2\u0006\u00101\u001a\u00020\u000eH\u0002J,\u00104\u001a\u00020&*\u00020\u00182\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u000e2\u0006\u00108\u001a\u00020\u000e2\u0006\u00109\u001a\u00020\u000eH\u0002J\u0010\u0010:\u001a\u00020&2\u0006\u0010;\u001a\u00020<H\u0014J\b\u0010=\u001a\u00020&H\u0007R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020\"8G@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u0006?"}, d2 = {"Lcom/xiaomi/camera/features/ocr/ui/widgets/OCRRegionView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "regionColor", "shadowColor", "regionStokeWidth", "", "shadowStokeWidth", "regionCornerLength", "shadowCornerLength", "roundRadius", "regionMinSize", "regionPaint", "Landroid/graphics/Paint;", "shadowPaint", "regionPath", "Landroid/graphics/Path;", "shadowPath", "canvasMat", "Landroid/graphics/Matrix;", "previewBound", "Landroid/graphics/Rect;", "regionCenter", "Landroid/graphics/PointF;", "displayRotation", "value", "", "hasRegion", "()Z", "updatePreviewBound", "", "updateDisplayRotation", "updateRegion", "regionPoints", "", "frameSize", "Landroid/util/Size;", "updateCanvasMatrix", "regionPointFs", "", "regionWidth", "regionHeight", "([Landroid/graphics/PointF;FF)V", "setupDrawingPath", "refill", "regionRect", "Landroid/graphics/RectF;", "cornerLen", "radius", "addition", "onDraw", "canvas", "Landroid/graphics/Canvas;", "clear", "Companion", "ocr_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OCRRegionView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f18417a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f18418c;
    public final float d;
    public final float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f18419f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f18420g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f18421h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Path f18422i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Path f18423j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Matrix f18424k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Rect f18425l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final PointF f18426m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f18427n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f18428o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OCRRegionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        l.f(context, "context");
        int color = getResources().getColor(C3150a.ocr_region_color, null);
        int color2 = getResources().getColor(C3150a.ocr_region_shadow_color, null);
        float dimension = getResources().getDimension(C3151b.ocr_region_stroke_width);
        this.f18417a = dimension;
        float dimension2 = getResources().getDimension(C3151b.ocr_region_shadow_stroke_width);
        this.b = dimension2;
        this.f18418c = getResources().getDimension(C3151b.ocr_region_corner_length);
        this.d = getResources().getDimension(C3151b.ocr_region_shadow_corner_length);
        this.e = getResources().getDimension(C3151b.ocr_region_round_radius);
        this.f18419f = getResources().getDimension(C3151b.ocr_region_view_min_stoke_width);
        Paint paint = new Paint();
        this.f18420g = paint;
        Paint paint2 = new Paint();
        this.f18421h = paint2;
        this.f18422i = new Path();
        this.f18423j = new Path();
        this.f18424k = new Matrix();
        this.f18425l = new Rect();
        this.f18426m = new PointF();
        paint.setAntiAlias(true);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Join join = Paint.Join.ROUND;
        paint.setStrokeJoin(join);
        paint.setStrokeWidth(dimension);
        paint.setColor(color);
        paint2.setAntiAlias(true);
        paint2.setStyle(style);
        paint2.setStrokeJoin(join);
        paint2.setStrokeWidth(dimension2);
        paint2.setColor(color2);
    }

    public static void a(Path path, RectF rectF, float f10, float f11, float f12) {
        float f13 = rectF.top;
        float f14 = rectF.bottom;
        float f15 = rectF.right;
        float f16 = rectF.left;
        path.reset();
        float f17 = f13 + f10;
        path.moveTo(f16, f17);
        float f18 = (f13 + f11) - f12;
        path.lineTo(f16, f18);
        float f19 = (f16 + f11) - f12;
        path.moveTo(f19, f13);
        float f20 = f16 + f10;
        path.lineTo(f20, f13);
        float f21 = f11 * 2;
        float f22 = f16 + f21;
        float f23 = f13 + f21;
        path.arcTo(f16, f13, f22, f23, 180.0f, 90.0f, true);
        path.moveTo(f15, f17);
        path.lineTo(f15, f18);
        float f24 = (f15 - f11) + f12;
        path.moveTo(f24, f13);
        float f25 = f15 - f10;
        path.lineTo(f25, f13);
        float f26 = f15 - f21;
        path.arcTo(f26, f13, f15, f23, 270.0f, 90.0f, true);
        float f27 = f14 - f10;
        path.moveTo(f15, f27);
        float f28 = (f14 - f11) + f12;
        path.lineTo(f15, f28);
        path.moveTo(f24, f14);
        path.lineTo(f25, f14);
        float f29 = f14 - f21;
        path.arcTo(f26, f29, f15, f14, 0.0f, 90.0f, true);
        path.moveTo(f16, f27);
        path.lineTo(f16, f28);
        path.moveTo(f19, f14);
        path.lineTo(f20, f14);
        path.arcTo(f16, f29, f22, f14, 90.0f, 90.0f, true);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        l.f(canvas, "canvas");
        super.onDraw(canvas);
        Rect rect = this.f18425l;
        if (rect.isEmpty()) {
            Log.v("OCRRegionView", "onDraw: previewBound empty, skip");
            return;
        }
        int iSave = canvas.save();
        canvas.clipRect(rect);
        try {
            canvas.concat(this.f18424k);
            canvas.drawPath(this.f18423j, this.f18421h);
            canvas.drawPath(this.f18422i, this.f18420g);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }
}
