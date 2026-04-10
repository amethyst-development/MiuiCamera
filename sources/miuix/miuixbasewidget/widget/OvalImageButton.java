package miuix.miuixbasewidget.widget;

import Ih.f;
import Ih.g;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.ImageButton;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import ei.e;
import miuix.theme.token.MaterialDayNightToken;
import miuix.theme.token.MaterialToken;
import miuix.view.HapticCompat;
import miuix.view.b;

/* JADX INFO: loaded from: classes6.dex */
public class OvalImageButton extends AppCompatImageView implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25867a;

    @Nullable
    public e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public ColorStateList f25868c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f25869f;

    private Drawable getDefaultBackground() {
        return null;
    }

    @Nullable
    private e getOvalBackground() {
        return this.b;
    }

    @Override // android.widget.ImageView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return ImageButton.class.getName();
    }

    @Override // android.view.View
    public float getAlpha() {
        return (float) (((double) this.f25867a) / 255.0d);
    }

    @Nullable
    public f getCurrentMaterial() {
        return null;
    }

    @Override // android.widget.ImageView
    public int getImageAlpha() {
        return this.f25867a;
    }

    @Nullable
    public g getMaterial() {
        return null;
    }

    public int getStrokeColor() {
        return this.e;
    }

    public int getStrokeWidth() {
        return this.d;
    }

    public int getThemeType() {
        return this.f25869f;
    }

    @Override // miuix.view.b
    public final void i(boolean z4) {
        throw null;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        throw null;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        getPaddingLeft();
        getPaddingTop();
        getPaddingRight();
        getWidth();
        throw null;
    }

    @Override // android.view.View
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        super.onLayout(z4, i10, i11, i12, i13);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        getMeasuredWidth();
        throw null;
    }

    @Override // android.view.View
    public final boolean performClick() {
        HapticCompat.d(miuix.view.g.f26625z, this, miuix.view.g.f26606g);
        return super.performClick();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.ImageView
    public void setAlpha(int i10) {
        int iMax = Math.max(0, Math.min(i10, 255));
        boolean z4 = this.f25867a != iMax;
        this.f25867a = iMax;
        Drawable background = getBackground();
        if (background != null) {
            background.setAlpha(iMax);
        }
        Drawable drawable = getDrawable();
        if (drawable != null && z4) {
            drawable.mutate().setAlpha(iMax);
        }
        invalidate();
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == null) {
            drawable = getDefaultBackground();
        }
        super.setBackground(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        this.f25868c = ColorStateList.valueOf(i10);
        e eVar = new e(this.f25868c);
        this.b = eVar;
        super.setBackground(eVar);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    public void setBackgroundResource(int i10) {
        if (i10 == 0) {
            super.setBackground(getDefaultBackground());
        } else {
            super.setBackgroundResource(i10);
        }
    }

    public void setEnableBlur(boolean z4) {
    }

    @Override // android.widget.ImageView
    public void setImageAlpha(int i10) {
        boolean z4 = this.f25867a != i10;
        this.f25867a = i10;
        Drawable background = getBackground();
        if (background != null) {
            background.setAlpha(i10);
        }
        Drawable drawable = getDrawable();
        if (drawable != null && z4) {
            drawable.mutate().setAlpha(i10);
        }
        invalidate();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setMaterial(@Nullable MaterialToken materialToken) {
        setMaterial(g.a(new MaterialDayNightToken(materialToken)));
    }

    public void setStrokeColor(int i10) {
        int i11;
        if (this.e != i10) {
            this.e = i10;
            e ovalBackground = getOvalBackground();
            if (ovalBackground == null || ovalBackground.f21702i == (i11 = this.e)) {
                return;
            }
            ovalBackground.f21702i = i11;
            ovalBackground.e = true;
            Paint paint = ovalBackground.f21703j;
            if (paint != null) {
                paint.setColor(i11);
            }
            ovalBackground.invalidateSelf();
        }
    }

    public void setStrokeWidth(int i10) {
        if (this.d != i10) {
            this.d = i10;
            e ovalBackground = getOvalBackground();
            if (ovalBackground == null || ovalBackground.f21701h == i10) {
                return;
            }
            ovalBackground.f21701h = i10;
            ovalBackground.e = true;
            Paint paint = ovalBackground.f21703j;
            if (paint != null) {
                paint.setStrokeWidth(i10);
            } else if (i10 > 0) {
                Paint paint2 = new Paint(1);
                ovalBackground.f21703j = paint2;
                paint2.setStyle(Paint.Style.STROKE);
                ovalBackground.f21703j.setColor(ovalBackground.f21702i);
                ovalBackground.f21703j.setStrokeWidth(ovalBackground.f21701h);
            }
            ovalBackground.invalidateSelf();
        }
    }

    public void setSupportBlur(boolean z4) {
    }

    public void setThemeType(int i10) {
        if (this.f25869f == i10) {
            return;
        }
        this.f25869f = i10;
        throw null;
    }

    public void setTouchColor(int i10) {
        throw null;
    }

    public void setTouchScalable(boolean z4) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setMaterial(@Nullable MaterialDayNightToken materialDayNightToken) {
        setMaterial(g.a(materialDayNightToken));
    }

    public void setMaterial(@Nullable f fVar) {
        setMaterial(new g(fVar));
    }

    public void setMaterial(@Nullable g gVar) {
    }

    @Override // android.view.View
    public void setAlpha(float f10) {
        float f11 = f10 * 255.0f;
        boolean z4 = ((float) this.f25867a) != f11;
        int i10 = (int) f11;
        this.f25867a = i10;
        Drawable background = getBackground();
        if (background != null) {
            background.setAlpha(i10);
        }
        Drawable drawable = getDrawable();
        if (drawable != null && z4) {
            drawable.mutate().setAlpha(i10);
        }
        invalidate();
    }
}
