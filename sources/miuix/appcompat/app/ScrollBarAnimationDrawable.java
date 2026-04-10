package miuix.appcompat.app;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.animation.LinearInterpolator;
import androidx.annotation.Nullable;
import com.android.camera.fragment.M;
import java.io.IOException;
import oh.C3113a;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes6.dex */
public class ScrollBarAnimationDrawable extends Drawable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f24624k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RectF f24625a = new RectF();
    public final Paint b = new Paint();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f24626c;
    public float d;
    public float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f24627f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f24628g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f24629h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f24630i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ValueAnimator f24631j;

    public ScrollBarAnimationDrawable() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f24631j = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(250L);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new M(this, 2));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        RectF rectF = this.f24625a;
        float f10 = this.f24627f;
        canvas.drawRoundRect(rectF, f10, f10, this.b);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f24629h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        super.inflate(resources, xmlPullParser, attributeSet, theme);
        TypedArray typedArrayObtainStyledAttributes = theme != null ? theme.obtainStyledAttributes(attributeSet, C3113a.m.ScrollBarAnimationDrawable, 0, 0) : resources.obtainAttributes(attributeSet, C3113a.m.ScrollBarAnimationDrawable);
        this.f24627f = typedArrayObtainStyledAttributes.getDimensionPixelSize(C3113a.m.ScrollBarAnimationDrawable_android_radius, 0);
        int color = typedArrayObtainStyledAttributes.getColor(C3113a.m.ScrollBarAnimationDrawable_solidColor, 0);
        this.f24628g = Color.alpha(color);
        this.f24629h = typedArrayObtainStyledAttributes.getDimensionPixelSize(C3113a.m.ScrollBarAnimationDrawable_android_width, 0);
        float f10 = (-resources.getDisplayMetrics().density) * 4.0f;
        this.d = f10;
        this.f24626c = f10;
        typedArrayObtainStyledAttributes.recycle();
        this.b.setColor(color);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        RectF rectF = this.f24625a;
        rectF.set(rect);
        rectF.left += this.f24626c;
        rectF.right += this.d;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        int i11 = this.f24630i;
        ValueAnimator valueAnimator = this.f24631j;
        if (i10 > i11 && this.e < 1.0f) {
            valueAnimator.start();
        }
        int iMax = Math.max((int) Math.min((i10 / 255.0f) * this.f24628g * this.e, 255.0f), 0);
        this.b.setAlpha(iMax);
        if (this.f24630i > i10 && iMax == 0) {
            valueAnimator.cancel();
            this.e = 0.0f;
        }
        this.f24630i = i10;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(@Nullable ColorFilter colorFilter) {
    }
}
