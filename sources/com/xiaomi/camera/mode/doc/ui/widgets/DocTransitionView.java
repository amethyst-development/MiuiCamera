package com.xiaomi.camera.mode.doc.ui.widgets;

import A.B2;
import A.C0622s1;
import A.N;
import A.S;
import A3.m2;
import O1.C0968b;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import Wb.f;
import Xb.C1113c;
import Xb.C1115e;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.util.Size;
import android.view.View;
import com.android.camera.log.Log;
import com.xiaomi.camera.mode.doc.ui.fragments.FragmentDocShot;
import gd.h;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import s0.C3294f;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 62\u00020\u0001:\u00043456B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001bJ$\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001b2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00180\u001eH\u0003J\u0018\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\"\u001a\u00020\u00182\u0006\u0010#\u001a\u00020$H\u0002J\u0018\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020)H\u0002J\u0018\u0010*\u001a\u00020&2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010(\u001a\u00020)H\u0002J \u0010+\u001a\u00020\u00182\u0006\u0010,\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020.H\u0002J\u0010\u00100\u001a\u00020\u00182\u0006\u00101\u001a\u000202H\u0014R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/xiaomi/camera/mode/doc/ui/widgets/DocTransitionView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "maxWidth", "maxHeight", "bmpPaint", "Landroid/graphics/Paint;", "drawMat", "Landroid/graphics/Matrix;", "roundPath", "Landroid/graphics/Path;", "curAnim", "Landroid/animation/AnimatorSet;", "transitionImg", "Landroid/graphics/Bitmap;", "cancelTransition", "", "startTransition", "params", "Lcom/xiaomi/camera/mode/doc/ui/widgets/DocTransitionView$Params;", "animIn", "onAnimInDone", "Lkotlin/Function1;", "Landroid/graphics/Rect;", "animOut", "startRect", "onTransitionEnd", "eventListener", "Lcom/xiaomi/camera/mode/doc/ui/widgets/DocTransitionView$EventListener;", "getAnimInStartPoints", "", "scaledPoints", "displayInfo", "Lcom/xiaomi/camera/mode/doc/ui/widgets/DocTransitionView$DisplayInfo;", "getAnimInEndPoints", "updateRoundPath", "curRect", "animFactor", "", "bottomPickerRadius", "onDraw", "canvas", "Landroid/graphics/Canvas;", "Params", "DisplayInfo", "EventListener", "Companion", "mode-doc_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DocTransitionView extends View {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f18520h = f.f("camera.doc.duration.enter", 500);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f18521i = f.f("camera.doc.duration.suspend", 500);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final long f18522j = f.f("camera.doc.duration.exit", 500);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f18523k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18524a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f18525c;
    public final Matrix d;
    public final Path e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AnimatorSet f18526f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Bitmap f18527g;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Za.b f18528a;
        public final m2 b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Bitmap f18529c;
        public final float[] d;
        public final float[] e;

        public a(Bitmap image, float[] points, Za.b bVar, m2 m2Var) {
            final float fMax;
            l.f(image, "image");
            l.f(points, "points");
            this.f18528a = bVar;
            this.b = m2Var;
            float fWidth = bVar.a().width();
            float fHeight = bVar.a().height();
            if (bVar.a().isEmpty()) {
                fMax = 1.0f;
            } else {
                float fMin = Math.min(fWidth, fHeight);
                Size size = bVar.f10549a;
                fMax = Math.max(fMin / Math.min(size.getWidth(), size.getHeight()), Math.max(fWidth, fHeight) / Math.max(size.getWidth(), size.getHeight()));
            }
            Log.d("DocTransitionView", S.e(fMax, "Params: screenScaleRatio="), new Object[0]);
            Bitmap bitmapI = C1115e.i(image, 360 - C3294f.f(bVar.b.getActivity()), fMax, false);
            l.c(bitmapI);
            Log.d("DocTransitionView", B2.e(bitmapI.getWidth(), bitmapI.getHeight(), "Params: width=", ", height="), new Object[0]);
            this.f18529c = bitmapI;
            this.d = new float[]{0.0f, 0.0f, bitmapI.getWidth(), 0.0f, bitmapI.getWidth(), bitmapI.getHeight(), 0.0f, bitmapI.getHeight()};
            float[] fArrL = fMax == 1.0f ? points : C1113c.l(points, new lf.l() { // from class: db.c
                @Override // lf.l
                public final Object invoke(Object obj) {
                    return Float.valueOf(((Float) obj).floatValue() * fMax);
                }
            });
            String string = Arrays.toString(points);
            l.e(string, "toString(...)");
            String string2 = Arrays.toString(fArrL);
            l.e(string2, "toString(...)");
            Log.d("DocTransitionView", N.g("Params: points=", string, ", scaledPoints=", string2), new Object[0]);
            this.e = fArrL;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DocTransitionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        l.f(context, "context");
        this.f18524a = getResources().getDimensionPixelOffset(Sa.b.document_preview_max_width);
        this.b = getResources().getDimensionPixelOffset(Sa.b.document_preview_max_height);
        this.f18525c = new Paint(1);
        this.d = new Matrix();
        this.e = new Path();
    }

    public static final void a(DocTransitionView docTransitionView, m2 m2Var) {
        docTransitionView.e.reset();
        docTransitionView.f18527g = null;
        docTransitionView.setVisibility(8);
        InterfaceC1064d.impl().ifPresent(new C0622s1(27));
        int i10 = FragmentDocShot.f18492c;
        InterfaceC1065d0.impl().ifPresent(new E3.b(new C0968b(2), 7));
        ((h) m2Var.f773a).run();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        l.f(canvas, "canvas");
        super.onDraw(canvas);
        Path path = this.e;
        boolean zIsEmpty = path.isEmpty();
        Paint paint = this.f18525c;
        Matrix matrix = this.d;
        if (zIsEmpty) {
            Bitmap bitmap = this.f18527g;
            l.c(bitmap);
            canvas.drawBitmap(bitmap, matrix, paint);
            return;
        }
        int iSave = canvas.save();
        canvas.clipPath(path);
        try {
            Bitmap bitmap2 = this.f18527g;
            l.c(bitmap2);
            canvas.drawBitmap(bitmap2, matrix, paint);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }
}
