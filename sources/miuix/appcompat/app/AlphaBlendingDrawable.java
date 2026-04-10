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
import miuix.animation.styles.AlphaBlendingStateEffect;
import oh.C3113a;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes6.dex */
public class AlphaBlendingDrawable extends Drawable implements AlphaBlendingStateEffect.AlphaObserver {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final boolean f24559r = !bc.f.n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final AlphaBlendingStateEffect f24560a;

    @NonNull
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f24561c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f24562f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RectF f24563g = new RectF();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f24564h = new Paint();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f24565i = 255;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f24566j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f24567k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f24568l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f24569m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f24570n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f24571o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f24572p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f24573q;

    public static final class a extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f24574a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f24575c;
        public int d;
        public float e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f24576f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f24577g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f24578h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f24579i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f24580j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f24581k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f24582l;

        public a(@NonNull a aVar) {
            this.f24574a = aVar.f24574a;
            this.b = aVar.b;
            this.f24575c = aVar.f24575c;
            this.d = aVar.d;
            this.e = aVar.e;
            this.f24576f = aVar.f24576f;
            this.f24577g = aVar.f24577g;
            this.f24581k = aVar.f24581k;
            this.f24578h = aVar.f24578h;
            this.f24579i = aVar.f24579i;
            this.f24580j = aVar.f24580j;
            this.f24582l = aVar.f24582l;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public final Drawable newDrawable() {
            return new AlphaBlendingDrawable(new a(this), null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public final Drawable newDrawable(@Nullable Resources resources) {
            return new AlphaBlendingDrawable(new a(this), resources);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AlphaBlendingDrawable() {
        AlphaBlendingStateEffect alphaBlendingStateEffect = new AlphaBlendingStateEffect(this);
        this.f24560a = alphaBlendingStateEffect;
        alphaBlendingStateEffect.setEnableAnim(f24559r);
        this.b = new a();
    }

    public final void a() {
        this.f24564h.setColor(this.f24562f);
        float f10 = this.f24566j;
        AlphaBlendingStateEffect alphaBlendingStateEffect = this.f24560a;
        alphaBlendingStateEffect.normalAlpha = f10;
        alphaBlendingStateEffect.pressedAlpha = this.f24567k;
        alphaBlendingStateEffect.hoveredAlpha = this.f24568l;
        alphaBlendingStateEffect.focusedAlpha = this.f24572p;
        alphaBlendingStateEffect.checkedAlpha = this.f24570n;
        alphaBlendingStateEffect.activatedAlpha = this.f24569m;
        alphaBlendingStateEffect.hoveredCheckedAlpha = this.f24571o;
        alphaBlendingStateEffect.disabledAlpha = this.f24573q;
        alphaBlendingStateEffect.initStates();
    }

    public final void b() {
        int i10 = this.f24562f;
        a aVar = this.b;
        aVar.f24574a = i10;
        aVar.b = this.f24561c;
        aVar.f24575c = this.d;
        aVar.d = this.e;
        aVar.e = this.f24566j;
        aVar.f24576f = this.f24567k;
        aVar.f24577g = this.f24568l;
        aVar.f24581k = this.f24572p;
        aVar.f24578h = this.f24569m;
        aVar.f24579i = this.f24570n;
        aVar.f24580j = this.f24571o;
        aVar.f24582l = this.f24573q;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        this.f24560a.draw(canvas);
        if (isVisible()) {
            int i10 = this.e;
            canvas.drawRoundRect(this.f24563g, i10, i10, this.f24564h);
        }
    }

    @Override // android.graphics.drawable.Drawable
    @Nullable
    public final Drawable.ConstantState getConstantState() {
        return this.b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.b.f24575c;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.b.b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        super.inflate(resources, xmlPullParser, attributeSet, theme);
        TypedArray typedArrayObtainStyledAttributes = theme != null ? theme.obtainStyledAttributes(attributeSet, C3113a.m.StateTransitionDrawable, 0, 0) : resources.obtainAttributes(attributeSet, C3113a.m.StateTransitionDrawable);
        this.f24562f = typedArrayObtainStyledAttributes.getColor(C3113a.m.StateTransitionDrawable_miuixDrawableTintColor, ViewCompat.MEASURED_STATE_MASK);
        this.e = typedArrayObtainStyledAttributes.getDimensionPixelSize(C3113a.m.StateTransitionDrawable_miuixDrawableTintRadius, 0);
        this.f24566j = typedArrayObtainStyledAttributes.getFloat(C3113a.m.StateTransitionDrawable_normalAlpha, 0.0f);
        this.f24567k = typedArrayObtainStyledAttributes.getFloat(C3113a.m.StateTransitionDrawable_pressedAlpha, 0.0f);
        float f10 = typedArrayObtainStyledAttributes.getFloat(C3113a.m.StateTransitionDrawable_hoveredAlpha, 0.0f);
        this.f24568l = f10;
        this.f24572p = typedArrayObtainStyledAttributes.getFloat(C3113a.m.StateTransitionDrawable_focusedAlpha, f10);
        this.f24569m = typedArrayObtainStyledAttributes.getFloat(C3113a.m.StateTransitionDrawable_activatedAlpha, 0.0f);
        this.f24570n = typedArrayObtainStyledAttributes.getFloat(C3113a.m.StateTransitionDrawable_checkedAlpha, 0.0f);
        this.f24571o = typedArrayObtainStyledAttributes.getFloat(C3113a.m.StateTransitionDrawable_hoveredCheckedAlpha, 0.0f);
        this.f24573q = typedArrayObtainStyledAttributes.getFloat(C3113a.m.StateTransitionDrawable_disabledAlpha, 0.0f);
        this.f24561c = typedArrayObtainStyledAttributes.getDimensionPixelSize(C3113a.m.StateTransitionDrawable_android_width, -1);
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(C3113a.m.StateTransitionDrawable_android_height, -1);
        typedArrayObtainStyledAttributes.recycle();
        a();
        b();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        this.f24560a.jumpToCurrentState();
    }

    @Override // miuix.animation.styles.AlphaBlendingStateEffect.AlphaObserver
    public final void onAlphaChanged(float f10) {
        this.f24564h.setAlpha((int) (((Math.min(Math.max(f10, 0.0f), 1.0f) * this.f24565i) / 255.0f) * 255.0f));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(@NonNull Rect rect) {
        RectF rectF = this.f24563g;
        rectF.set(rect);
        float f10 = 0;
        rectF.left += f10;
        rectF.top += f10;
        rectF.right -= f10;
        rectF.bottom -= f10;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(@NonNull int[] iArr) {
        return this.f24560a.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        if (this.f24565i != i10) {
            this.f24565i = i10;
            this.b.getClass();
            this.f24564h.setAlpha((int) (i10 * this.f24560a.getAlphaF()));
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(@Nullable ColorFilter colorFilter) {
    }

    public AlphaBlendingDrawable(a aVar, Resources resources) {
        AlphaBlendingStateEffect alphaBlendingStateEffect = new AlphaBlendingStateEffect(this);
        this.f24560a = alphaBlendingStateEffect;
        alphaBlendingStateEffect.setEnableAnim(f24559r);
        this.f24562f = aVar.f24574a;
        this.d = aVar.f24575c;
        this.e = aVar.d;
        this.f24566j = aVar.e;
        this.f24567k = aVar.f24576f;
        this.f24568l = aVar.f24577g;
        this.f24572p = aVar.f24581k;
        this.f24569m = aVar.f24578h;
        this.f24570n = aVar.f24579i;
        this.f24571o = aVar.f24580j;
        this.f24573q = aVar.f24582l;
        this.b = new a();
        b();
        a();
    }
}
