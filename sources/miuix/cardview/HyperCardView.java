package miuix.cardview;

import Fh.a;
import Ih.f;
import Ih.g;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import com.miui.support.drawable.CardStateDrawable;
import miuix.theme.token.MaterialDayNightToken;
import miuix.theme.token.MaterialToken;
import miuix.view.b;

/* JADX INFO: loaded from: classes6.dex */
public class HyperCardView extends CardView implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f25622a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f25623c;
    public float d;
    public float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f25624f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f25625g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f25626h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f25627i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f25628j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f25629k;

    @Nullable
    private a getHyperBackground() {
        return null;
    }

    private void setSmoothCornerEnable(boolean z4) {
        try {
            Ci.a.e(View.class, this, "setSmoothCornerEnabled", new Class[]{Boolean.TYPE}, Boolean.valueOf(z4));
        } catch (Exception e) {
            Log.e("MiuiX.HyperCardView", "setSmoothCornerEnabled failed:" + e.getMessage());
        }
    }

    @Override // android.view.View
    public final void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        if (this.f25628j) {
            getHyperBackground();
        }
    }

    @Override // androidx.cardview.widget.CardView
    @NonNull
    public ColorStateList getCardBackgroundColor() {
        return super.getCardBackgroundColor();
    }

    @Nullable
    public f getCurrentMaterial() {
        return null;
    }

    @Nullable
    public g getMaterial() {
        throw null;
    }

    public int getShadowColor() {
        return this.f25625g;
    }

    public int getStrokeColor() {
        return this.b;
    }

    public float getStrokeWidth() {
        return this.f25622a;
    }

    public int getThemeType() {
        return this.f25629k;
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

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f25623c) {
            this.f25623c = false;
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        super.onLayout(z4, i10, i11, i12, i13);
    }

    @Override // android.view.View
    public void setAlpha(float f10) {
        this.f25627i = f10;
        super.setAlpha(f10);
    }

    public void setBlurRadius(int i10) {
        if (this.f25626h != i10) {
            this.f25626h = i10;
            if (i10 == 0) {
                return;
            }
            float f10 = getContext().getResources().getDisplayMetrics().density;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(int i10) {
        setCardBackgroundColor(ColorStateList.valueOf(i10));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f10) {
        super.setAlpha(this.f25627i);
        super.setCardElevation(f10);
    }

    public void setDrawStrokeOverlay(boolean z4) {
        if (this.f25628j != z4) {
            this.f25628j = z4;
            getHyperBackground();
        }
    }

    public void setEnableBlur(boolean z4) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setMaterial(MaterialToken materialToken) {
        setMaterial(g.a(new MaterialDayNightToken(materialToken)));
    }

    @Override // android.view.View
    public void setOutlineSpotShadowColor(int i10) {
        throw null;
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f10) {
        getHyperBackground();
        super.setRadius(f10);
        Drawable foreground = getForeground();
        if (foreground instanceof CardStateDrawable) {
            ((CardStateDrawable) foreground).c((int) f10);
        }
    }

    public void setShadowColor(int i10) {
        if (this.f25625g == i10) {
            return;
        }
        this.f25625g = i10;
        this.f25623c = true;
        throw null;
    }

    public void setShadowDx(float f10) {
        if (this.e != f10) {
            this.e = f10;
            this.f25623c = true;
            invalidate();
        }
    }

    public void setShadowDy(float f10) {
        if (this.f25624f != f10) {
            this.f25624f = f10;
            this.f25623c = true;
            invalidate();
        }
    }

    public void setShadowRadius(float f10) {
        setShadowRadiusDp(f10 != 0.0f ? (f10 / getResources().getDisplayMetrics().density) + 0.5f : 0.0f);
        throw null;
    }

    public void setShadowRadiusDp(float f10) {
        if (this.d != f10) {
            this.d = f10;
            this.f25623c = true;
            invalidate();
        }
    }

    public void setStrokeColor(int i10) {
        if (this.b != i10) {
            this.b = i10;
            getHyperBackground();
        }
    }

    public void setStrokeWidth(float f10) {
        if (this.f25622a != f10) {
            this.f25622a = f10;
            getHyperBackground();
        }
    }

    public void setSupportBlur(boolean z4) {
    }

    public void setThemeType(int i10) {
        if (this.f25629k == i10) {
            return;
        }
        this.f25629k = i10;
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(@Nullable ColorStateList colorStateList) {
        getHyperBackground();
        super.setCardBackgroundColor(colorStateList);
        this.f25623c = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setMaterial(MaterialDayNightToken materialDayNightToken) {
        setMaterial(g.a(materialDayNightToken));
    }

    public void setMaterial(@Nullable f fVar) {
        setMaterial(new g(fVar));
    }

    public void setMaterial(@Nullable g gVar) {
    }
}
