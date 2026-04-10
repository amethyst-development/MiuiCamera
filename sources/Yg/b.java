package Yg;

import We.s;
import Xg.e;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.SurfaceView;
import com.android.camera.Camera;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public class b extends SurfaceView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f10388a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f10389c;
    public final Paint d;

    public b(Camera camera) {
        super(camera, null, 0);
        this.f10388a = new Path();
        this.b = camera.getResources().getDimension(Xg.b.radius_large);
        Paint paint = new Paint();
        this.d = paint;
        setLayerType(2, null);
        int[] RoundedView = e.RoundedView;
        l.e(RoundedView, "RoundedView");
        TypedArray typedArrayObtainStyledAttributes = camera.obtainStyledAttributes(null, RoundedView, 0, 0);
        l.e(typedArrayObtainStyledAttributes, "obtainStyledAttributes(s…efStyleAttr, defStyleRes)");
        this.b = typedArrayObtainStyledAttributes.getDimension(e.RoundedView_cornerRadius, this.b);
        paint.setColor(typedArrayObtainStyledAttributes.getColor(e.RoundedView_borderColor, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(typedArrayObtainStyledAttributes.getDimension(e.RoundedView_borderWidth, 0.0f));
        paint.setAntiAlias(true);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        s sVar;
        l.f(canvas, "canvas");
        float width = getWidth();
        float height = getHeight();
        Path path = this.f10388a;
        path.reset();
        float[] fArr = this.f10389c;
        if (fArr != null) {
            path.addRoundRect(new RectF(0.0f, 0.0f, width, height), fArr, Path.Direction.CW);
            sVar = s.f9920a;
        } else {
            sVar = null;
        }
        if (sVar == null) {
            float f10 = this.b;
            path.addRoundRect(0.0f, 0.0f, width, height, f10, f10, Path.Direction.CW);
        }
        canvas.clipPath(path);
        super.dispatchDraw(canvas);
        canvas.drawPath(path, this.d);
    }

    public final void setRadii(float[] radii) {
        l.f(radii, "radii");
        this.f10389c = radii;
        invalidate();
    }

    public final void setRadius(float f10) {
        this.b = f10;
        invalidate();
    }
}
