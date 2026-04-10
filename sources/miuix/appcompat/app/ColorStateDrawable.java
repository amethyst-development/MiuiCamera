package miuix.appcompat.app;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import java.io.IOException;
import miuix.animation.styles.ColorStateEffect;
import oh.C3113a;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes6.dex */
public class ColorStateDrawable extends Drawable implements ColorStateEffect.ColorObserver {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f24587f = !bc.f.n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateEffect f24588a;
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f24589c = new RectF();
    public int d = 255;
    public final Paint e = new Paint();

    public static final class a extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f24590a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f24591c;
        public int d;
        public int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f24592f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f24593g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f24594h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f24595i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f24596j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f24597k;

        public a(@NonNull a aVar) {
            this.f24591c = aVar.f24591c;
            this.f24590a = aVar.f24590a;
            this.b = aVar.b;
            this.d = aVar.d;
            this.e = aVar.e;
            this.f24592f = aVar.f24592f;
            this.f24596j = aVar.f24596j;
            this.f24593g = aVar.f24593g;
            this.f24594h = aVar.f24594h;
            this.f24595i = aVar.f24595i;
            this.f24597k = aVar.f24597k;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public final Drawable newDrawable() {
            return new ColorStateDrawable(new a(this), null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public final Drawable newDrawable(@Nullable Resources resources) {
            return new ColorStateDrawable(new a(this), resources);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ColorStateDrawable() {
        ColorStateEffect colorStateEffect = new ColorStateEffect(this);
        this.f24588a = colorStateEffect;
        colorStateEffect.setEnableAnim(f24587f);
        this.b = new a();
    }

    public final void a() {
        a aVar = this.b;
        this.e.setColor(aVar.d);
        int i10 = aVar.d;
        ColorStateEffect colorStateEffect = this.f24588a;
        colorStateEffect.normalColor = i10;
        colorStateEffect.pressedColor = aVar.e;
        colorStateEffect.hoveredColor = aVar.f24592f;
        colorStateEffect.focusedColor = aVar.f24596j;
        colorStateEffect.checkedColor = aVar.f24594h;
        colorStateEffect.activatedColor = aVar.f24593g;
        colorStateEffect.hoveredCheckedColor = aVar.f24595i;
        colorStateEffect.disabledColor = aVar.f24597k;
        colorStateEffect.initStates();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        this.f24588a.draw(canvas);
        if (isVisible()) {
            int i10 = this.b.f24591c;
            canvas.drawRoundRect(this.f24589c, i10, i10, this.e);
        }
    }

    @Override // android.graphics.drawable.Drawable
    @Nullable
    public final Drawable.ConstantState getConstantState() {
        return this.b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.b.b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.b.f24590a;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        super.inflate(resources, xmlPullParser, attributeSet, theme);
        TypedArray typedArrayObtainStyledAttributes = theme != null ? theme.obtainStyledAttributes(attributeSet, C3113a.m.StateTransitionDrawable, 0, 0) : resources.obtainAttributes(attributeSet, C3113a.m.StateTransitionDrawable);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C3113a.m.StateTransitionDrawable_miuixDrawableTintRadius, 0);
        a aVar = this.b;
        aVar.f24591c = dimensionPixelSize;
        aVar.f24590a = typedArrayObtainStyledAttributes.getDimensionPixelSize(C3113a.m.StateTransitionDrawable_android_width, -1);
        aVar.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(C3113a.m.StateTransitionDrawable_android_height, -1);
        aVar.d = typedArrayObtainStyledAttributes.getColor(C3113a.m.StateTransitionDrawable_normalColor, 0);
        aVar.e = typedArrayObtainStyledAttributes.getColor(C3113a.m.StateTransitionDrawable_pressedColor, aVar.d);
        aVar.f24592f = typedArrayObtainStyledAttributes.getColor(C3113a.m.StateTransitionDrawable_hoveredColor, aVar.d);
        aVar.f24596j = typedArrayObtainStyledAttributes.getColor(C3113a.m.StateTransitionDrawable_focusedColor, aVar.f24592f);
        aVar.f24593g = typedArrayObtainStyledAttributes.getColor(C3113a.m.StateTransitionDrawable_activatedColor, aVar.d);
        aVar.f24594h = typedArrayObtainStyledAttributes.getColor(C3113a.m.StateTransitionDrawable_checkedColor, aVar.d);
        aVar.f24595i = typedArrayObtainStyledAttributes.getColor(C3113a.m.StateTransitionDrawable_hoveredCheckedColor, aVar.d);
        aVar.f24597k = typedArrayObtainStyledAttributes.getColor(C3113a.m.StateTransitionDrawable_disabledColor, aVar.d);
        typedArrayObtainStyledAttributes.recycle();
        int i10 = aVar.f24591c;
        a();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        this.f24588a.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(@NonNull Rect rect) {
        RectF rectF = this.f24589c;
        rectF.set(rect);
        float f10 = rectF.left;
        this.b.getClass();
        float f11 = 0;
        rectF.left = f10 + f11;
        rectF.top += f11;
        rectF.right -= f11;
        rectF.bottom -= f11;
    }

    @Override // miuix.animation.styles.ColorStateEffect.ColorObserver
    public final void onColorChanged(int i10) {
        this.e.setColor((i10 & ViewCompat.MEASURED_SIZE_MASK) | ((((i10 >>> 24) * this.d) / 255) << 24));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(@NonNull int[] iArr) {
        return this.f24588a.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        int iMax = Math.max(0, Math.min(i10, 255));
        if (this.d != iMax) {
            this.d = iMax;
            int stateColor = this.f24588a.getStateColor();
            this.e.setColor((stateColor & ViewCompat.MEASURED_SIZE_MASK) | ((((stateColor >>> 24) * this.d) / 255) << 24));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(@Nullable ColorFilter colorFilter) {
    }

    public ColorStateDrawable(a aVar, Resources resources) {
        ColorStateEffect colorStateEffect = new ColorStateEffect(this);
        this.f24588a = colorStateEffect;
        colorStateEffect.setEnableAnim(f24587f);
        this.b = new a(aVar);
        a();
    }
}
