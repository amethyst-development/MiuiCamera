package com.miui.support.drawable;

import J8.b;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.miui.support.drawable.CardStateDrawable;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes4.dex */
public class CardDrawable extends CardStateDrawable {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final Rect f18100V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f18101W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public int f18102Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public int f18103Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f18104a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f18105b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f18106c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f18107d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final a f18108e0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Paint f18109y;

    public static final class a extends CardStateDrawable.a {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f18110l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f18111m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f18112n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f18113o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f18114p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f18115q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f18116r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public boolean f18117s;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public a(@NonNull a aVar) {
            super(aVar);
            this.f18117s = true;
            this.f18110l = aVar.f18110l;
            this.f18111m = aVar.f18111m;
            this.f18112n = aVar.f18112n;
            this.f18113o = aVar.f18113o;
            this.f18114p = aVar.f18114p;
            this.f18115q = aVar.f18115q;
            this.f18116r = aVar.f18116r;
            this.f18117s = aVar.f18117s;
        }

        @Override // com.miui.support.drawable.CardStateDrawable.a, android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.miui.support.drawable.CardStateDrawable.a, android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public final Drawable newDrawable() {
            return new CardDrawable();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // com.miui.support.drawable.CardStateDrawable.a, android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public final Drawable newDrawable(@Nullable Resources resources) {
            return new CardDrawable(new a(this), resources);
        }

        public a() {
            this.f18117s = true;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CardDrawable() {
        this.f18109y = new Paint();
        this.f18100V = new Rect();
        this.f18107d0 = true;
        this.f18108e0 = new a();
    }

    @Override // com.miui.support.drawable.CardStateDrawable, android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        if (isVisible()) {
            Path path = this.f18123h;
            path.reset();
            path.addRoundRect(this.f18121f, this.f18122g, Path.Direction.CW);
            canvas.drawPath(path, this.f18109y);
        }
        super.draw(canvas);
    }

    public final void f() {
        int i10 = this.f18101W;
        a aVar = this.f18108e0;
        aVar.f18110l = i10;
        aVar.f18115q = this.f18106c0;
        aVar.f18111m = this.f18102Y;
        aVar.f18113o = this.f18104a0;
        aVar.f18112n = this.f18103Z;
        aVar.f18114p = this.f18105b0;
        aVar.f18116r = this.d;
        aVar.f18117s = this.f18107d0;
        aVar.f18138a = this.e;
        aVar.b = this.f18120c;
        aVar.e = this.f18129n;
        aVar.f18140f = this.f18130o;
        aVar.f18141g = this.f18131p;
        aVar.f18145k = this.f18135t;
        aVar.f18142h = this.f18132q;
        aVar.f18143i = this.f18133r;
        aVar.f18144j = this.f18134s;
    }

    @Override // com.miui.support.drawable.CardStateDrawable, android.graphics.drawable.Drawable
    @Nullable
    public final Drawable.ConstantState getConstantState() {
        return this.f18108e0;
    }

    @Override // com.miui.support.drawable.CardStateDrawable, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(@NonNull Outline outline) {
        if (!this.f18107d0) {
            super.getOutline(outline);
        } else if (Build.VERSION.SDK_INT >= 30) {
            outline.setPath(this.f18123h);
        } else {
            outline.setRoundRect(getBounds(), this.f18106c0);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        rect.set(this.f18100V);
        return true;
    }

    @Override // com.miui.support.drawable.CardStateDrawable, android.graphics.drawable.Drawable
    public final void inflate(@NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        super.inflate(resources, xmlPullParser, attributeSet, theme);
        TypedArray typedArrayObtainStyledAttributes = theme != null ? theme.obtainStyledAttributes(attributeSet, b.CardDrawable, 0, 0) : resources.obtainAttributes(attributeSet, b.CardDrawable);
        Paint paint = this.f18109y;
        paint.setStyle(Paint.Style.FILL);
        this.f18101W = typedArrayObtainStyledAttributes.getColor(b.CardDrawable_backgroundColor, ViewCompat.MEASURED_STATE_MASK);
        this.f18102Y = typedArrayObtainStyledAttributes.getDimensionPixelSize(b.CardDrawable_paddingLeft, 0);
        this.f18103Z = typedArrayObtainStyledAttributes.getDimensionPixelSize(b.CardDrawable_paddingRight, 0);
        this.f18104a0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(b.CardDrawable_paddingTop, 0);
        this.f18105b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(b.CardDrawable_paddingBottom, 0);
        this.f18106c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(b.CardDrawable_cardRadius, 0);
        this.d = typedArrayObtainStyledAttributes.getInteger(b.CardDrawable_radiusMode, 0);
        this.f18107d0 = typedArrayObtainStyledAttributes.getBoolean(b.CardDrawable_supportOutline, true);
        this.f18100V.set(this.f18102Y, this.f18104a0, this.f18103Z, this.f18105b0);
        paint.setColor(this.f18101W);
        d(this.f18106c0, this.d);
        f();
        typedArrayObtainStyledAttributes.recycle();
    }

    public CardDrawable(a aVar, Resources resources) {
        super(aVar, resources);
        Paint paint = new Paint();
        this.f18109y = paint;
        Rect rect = new Rect();
        this.f18100V = rect;
        this.f18107d0 = true;
        this.f18108e0 = new a(aVar);
        paint.setStyle(Paint.Style.FILL);
        this.f18101W = aVar.f18110l;
        int i10 = aVar.f18111m;
        this.f18102Y = i10;
        int i11 = aVar.f18112n;
        this.f18103Z = i11;
        int i12 = aVar.f18113o;
        this.f18104a0 = i12;
        int i13 = aVar.f18114p;
        this.f18105b0 = i13;
        this.f18106c0 = aVar.f18115q;
        this.d = aVar.f18116r;
        this.f18107d0 = aVar.f18117s;
        rect.set(i10, i12, i11, i13);
        paint.setColor(this.f18101W);
        d(this.f18106c0, this.d);
        f();
    }
}
