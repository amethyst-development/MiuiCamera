package bi;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.widget.FrameLayout;
import java.util.Arrays;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float[] f11597a;
    public final Path b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f11598c;
    public final Region d;
    public final RectF e;

    public o(Context context) {
        super(context, null, 0);
        float dimensionPixelSize = getContext().getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_immersion_menu_background_radius);
        this.f11597a = new float[]{dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize};
        this.e = new RectF();
        miuix.smooth.c.b(this, true);
        this.b = new Path();
        this.d = new Region();
        Paint paint = new Paint();
        this.f11598c = paint;
        paint.setColor(-1);
        this.f11598c.setAntiAlias(true);
    }

    public final void a() {
        if (this.f11597a == null) {
            return;
        }
        int iWidth = (int) this.e.width();
        int iHeight = (int) this.e.height();
        RectF rectF = new RectF();
        rectF.left = getPaddingLeft();
        rectF.top = getPaddingTop();
        rectF.right = iWidth - getPaddingRight();
        rectF.bottom = iHeight - getPaddingBottom();
        this.b.reset();
        this.b.addRoundRect(rectF, this.f11597a, Path.Direction.CW);
        this.d.setPath(this.b, new Region((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.f11597a != null) {
            canvas.clipPath(this.b);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.e.set(0.0f, 0.0f, i10, i11);
        a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setRadius(float f10) {
        setRadius(new float[]{f10, f10, f10, f10, f10, f10, f10, f10});
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setRadius(float[] fArr) {
        if (Arrays.equals(this.f11597a, fArr)) {
            return;
        }
        this.f11597a = fArr;
        a();
        invalidate();
    }
}
