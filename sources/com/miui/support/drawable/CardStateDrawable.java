package com.miui.support.drawable;

import Ae.b;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import java.io.IOException;
import miuix.animation.styles.AlphaBlendingStateEffect;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes4.dex */
public class CardStateDrawable extends Drawable implements AlphaBlendingStateEffect.AlphaObserver {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final boolean f18118x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AlphaBlendingStateEffect f18119a;
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18120c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RectF f18121f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f18122g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Path f18123h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f18124i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f18125j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f18126k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f18127l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f18128m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f18129n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f18130o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f18131p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f18132q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f18133r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f18134s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f18135t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f18136u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f18137w;

    public static class a extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f18138a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f18139c;
        public int d;
        public float e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f18140f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f18141g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f18142h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f18143i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f18144j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f18145k;

        public a(@NonNull a aVar) {
            this.f18138a = aVar.f18138a;
            this.b = aVar.b;
            this.e = aVar.e;
            this.f18140f = aVar.f18140f;
            this.f18141g = aVar.f18141g;
            this.f18145k = aVar.f18145k;
            this.f18142h = aVar.f18142h;
            this.f18143i = aVar.f18143i;
            this.f18144j = aVar.f18144j;
            this.f18139c = aVar.f18139c;
            this.d = aVar.d;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return new CardStateDrawable(new a(this), null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(@Nullable Resources resources) {
            return new CardStateDrawable(new a(this), resources);
        }
    }

    static {
        if (b.f919a == null) {
            b.f919a = Boolean.valueOf(Lh.a.k() || Lh.a.i() || Lh.a.l());
        }
        f18118x = !b.f919a.booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CardStateDrawable() {
        this.d = -1;
        this.f18121f = new RectF();
        this.f18122g = new float[8];
        this.f18123h = new Path();
        this.f18124i = new Paint();
        this.f18136u = -1;
        this.f18137w = -1;
        AlphaBlendingStateEffect alphaBlendingStateEffect = new AlphaBlendingStateEffect(this);
        this.f18119a = alphaBlendingStateEffect;
        alphaBlendingStateEffect.setEnableAnim(f18118x);
        this.b = new a();
        e();
        a();
    }

    public final void a() {
        this.f18124i.setColor(this.e);
        float f10 = this.f18129n;
        AlphaBlendingStateEffect alphaBlendingStateEffect = this.f18119a;
        alphaBlendingStateEffect.normalAlpha = f10;
        alphaBlendingStateEffect.pressedAlpha = this.f18130o;
        alphaBlendingStateEffect.hoveredAlpha = this.f18131p;
        alphaBlendingStateEffect.focusedAlpha = this.f18135t;
        alphaBlendingStateEffect.checkedAlpha = this.f18133r;
        alphaBlendingStateEffect.activatedAlpha = this.f18132q;
        alphaBlendingStateEffect.hoveredCheckedAlpha = this.f18134s;
        alphaBlendingStateEffect.initStates();
    }

    public final void b(int i10, int i11) {
        if (i11 == 3) {
            this.f18122g = new float[8];
            return;
        }
        if (i11 == 2) {
            float f10 = i10;
            this.f18122g = new float[]{f10, f10, f10, f10, 0.0f, 0.0f, 0.0f, 0.0f};
        } else if (i11 == 4) {
            float f11 = i10;
            this.f18122g = new float[]{0.0f, 0.0f, 0.0f, 0.0f, f11, f11, f11, f11};
        } else {
            float f12 = i10;
            this.f18122g = new float[]{f12, f12, f12, f12, f12, f12, f12, f12};
        }
    }

    public final void c(int i10) {
        if (this.f18120c == i10) {
            return;
        }
        this.f18120c = i10;
        this.b.b = i10;
        this.f18122g = new float[]{i10, i10, i10, i10, i10, i10, i10, i10};
        invalidateSelf();
    }

    public final void d(int i10, int i11) {
        this.f18120c = i10;
        this.b.b = i10;
        this.d = i11;
        b(i10, i11);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        this.f18119a.draw(canvas);
        if (isVisible()) {
            Path path = this.f18123h;
            path.reset();
            path.addRoundRect(this.f18121f, this.f18122g, Path.Direction.CW);
            canvas.drawPath(path, this.f18124i);
        }
    }

    public final void e() {
        int i10 = this.e;
        a aVar = this.b;
        aVar.f18138a = i10;
        int i11 = this.f18120c;
        aVar.b = i11;
        aVar.e = this.f18129n;
        aVar.f18140f = this.f18130o;
        aVar.f18141g = this.f18131p;
        aVar.f18145k = this.f18135t;
        aVar.f18142h = this.f18132q;
        aVar.f18143i = this.f18133r;
        aVar.f18144j = this.f18134s;
        aVar.f18139c = this.f18136u;
        aVar.d = this.f18137w;
        b(i11, this.d);
    }

    @Override // android.graphics.drawable.Drawable
    @Nullable
    public Drawable.ConstantState getConstantState() {
        return this.b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f18137w;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f18136u;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        super.inflate(resources, xmlPullParser, attributeSet, theme);
        TypedArray typedArrayObtainStyledAttributes = theme != null ? theme.obtainStyledAttributes(attributeSet, J8.b.CardStateDrawable, 0, 0) : resources.obtainAttributes(attributeSet, J8.b.CardStateDrawable);
        this.e = typedArrayObtainStyledAttributes.getColor(J8.b.CardStateDrawable_tintColor, ViewCompat.MEASURED_STATE_MASK);
        this.f18120c = typedArrayObtainStyledAttributes.getDimensionPixelSize(J8.b.CardStateDrawable_tintRadius, 0);
        this.f18129n = typedArrayObtainStyledAttributes.getFloat(J8.b.CardStateDrawable_normalAlpha, 0.0f);
        this.f18130o = typedArrayObtainStyledAttributes.getFloat(J8.b.CardStateDrawable_pressedAlpha, 0.0f);
        float f10 = typedArrayObtainStyledAttributes.getFloat(J8.b.CardStateDrawable_hoveredAlpha, 0.0f);
        this.f18131p = f10;
        this.f18135t = typedArrayObtainStyledAttributes.getFloat(J8.b.CardStateDrawable_focusedAlpha, f10);
        this.f18132q = typedArrayObtainStyledAttributes.getFloat(J8.b.CardStateDrawable_activatedAlpha, 0.0f);
        this.f18133r = typedArrayObtainStyledAttributes.getFloat(J8.b.CardStateDrawable_checkedAlpha, 0.0f);
        this.f18134s = typedArrayObtainStyledAttributes.getFloat(J8.b.CardStateDrawable_hoveredCheckedAlpha, 0.0f);
        this.f18136u = typedArrayObtainStyledAttributes.getDimensionPixelSize(J8.b.CardStateDrawable_width, -1);
        this.f18137w = typedArrayObtainStyledAttributes.getDimensionPixelSize(J8.b.CardStateDrawable_height, -1);
        typedArrayObtainStyledAttributes.recycle();
        a();
        e();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        this.f18119a.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public final Drawable mutate() {
        return this;
    }

    @Override // miuix.animation.styles.AlphaBlendingStateEffect.AlphaObserver
    public final void onAlphaChanged(float f10) {
        this.f18124i.setAlpha((int) (Math.min(Math.max(f10, 0.0f), 1.0f) * 255.0f));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(@NonNull Rect rect) {
        RectF rectF = this.f18121f;
        rectF.set(rect);
        rectF.left += this.f18125j;
        rectF.top += this.f18126k;
        rectF.right -= this.f18127l;
        rectF.bottom -= this.f18128m;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(@NonNull int[] iArr) {
        return this.f18119a.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(@Nullable ColorFilter colorFilter) {
    }

    public CardStateDrawable(a aVar, Resources resources) {
        this.d = -1;
        this.f18121f = new RectF();
        this.f18122g = new float[8];
        this.f18123h = new Path();
        this.f18124i = new Paint();
        this.f18136u = -1;
        this.f18137w = -1;
        AlphaBlendingStateEffect alphaBlendingStateEffect = new AlphaBlendingStateEffect(this);
        this.f18119a = alphaBlendingStateEffect;
        alphaBlendingStateEffect.setEnableAnim(f18118x);
        this.e = aVar.f18138a;
        this.f18120c = aVar.b;
        this.f18129n = aVar.e;
        this.f18130o = aVar.f18140f;
        this.f18131p = aVar.f18141g;
        this.f18135t = aVar.f18145k;
        this.f18132q = aVar.f18142h;
        this.f18133r = aVar.f18143i;
        this.f18134s = aVar.f18144j;
        this.f18136u = aVar.f18139c;
        this.f18137w = aVar.d;
        this.b = new a();
        e();
        a();
    }
}
