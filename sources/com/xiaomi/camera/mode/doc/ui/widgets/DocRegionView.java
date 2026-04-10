package com.xiaomi.camera.mode.doc.ui.widgets;

import Wb.f;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 *2\u00020\u0001:\u0001*B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0015J\u000e\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u0007J \u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0007J\b\u0010\"\u001a\u00020\u0018H\u0002J\u0010\u0010#\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001fH\u0003J\u0010\u0010$\u001a\u00020\u00182\u0006\u0010%\u001a\u00020&H\u0014J\b\u0010'\u001a\u00020\u0018H\u0003J\b\u0010(\u001a\u00020\u0018H\u0007J\b\u0010)\u001a\u00020\u0018H\u0007R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/xiaomi/camera/mode/doc/ui/widgets/DocRegionView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "flickerAnimatorSet", "Landroid/animation/AnimatorSet;", "regionPaint", "Landroid/graphics/Paint;", "shadowPaint", "regionPath", "Landroid/graphics/Path;", "canvasMat", "Landroid/graphics/Matrix;", "previewBound", "Landroid/graphics/Rect;", "displayRotation", "updatePreviewBound", "", "bound", "updateDisplayRotation", "updateDocument", "regionPoints", "", "quadStatus", "Lcom/xiaomi/ocr/sdk/imgprocess/DocumentProcess$QuadStatus;", "frameSize", "Landroid/util/Size;", "updateCanvasMatrix", "playOrStopUpdateAnim", "onDraw", "canvas", "Landroid/graphics/Canvas;", "clear", "show", "hide", "Companion", "mode-doc_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DocRegionView extends View {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f18515h = f.f("camera.doc.duration.flicker", 400);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AnimatorSet f18516a;
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f18517c;
    public final Path d;
    public final Matrix e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f18518f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f18519g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DocRegionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        l.f(context, "context");
        this.f18516a = new AnimatorSet();
        Paint paint = new Paint();
        this.b = paint;
        Paint paint2 = new Paint();
        this.f18517c = paint2;
        this.d = new Path();
        this.e = new Matrix();
        this.f18518f = new Rect();
        paint.setAntiAlias(true);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(getResources().getDimensionPixelOffset(Sa.b.document_preview_rect_width));
        paint.setColor(context.getColor(Sa.a.camera_colorPrimary_select_color));
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(context.getColor(Sa.a.doc_view_layer));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        l.f(canvas, "canvas");
        super.onDraw(canvas);
        int iSave = canvas.save();
        canvas.clipRect(this.f18518f);
        try {
            canvas.concat(this.e);
            Path path = this.d;
            canvas.drawPath(path, this.b);
            canvas.drawPath(path, this.f18517c);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }
}
