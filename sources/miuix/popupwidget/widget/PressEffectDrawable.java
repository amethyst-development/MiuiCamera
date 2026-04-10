package miuix.popupwidget.widget;

import android.R;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import java.io.IOException;
import miuix.animation.Folme;
import miuix.animation.FolmeObject;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.utils.EaseManager;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import qi.h;

/* JADX INFO: loaded from: classes6.dex */
public class PressEffectDrawable extends Drawable implements FolmeObject {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final boolean f26188V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final AnimConfig f26189W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final AnimConfig f26190Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final AnimConfig f26191Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final AnimConfig f26192a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final AnimConfig f26193b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final AnimConfig f26194c0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int[] f26195s = {R.attr.state_pressed};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int[] f26196t = {R.attr.state_drag_hovered};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int[] f26197u = {R.attr.state_selected};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int[] f26198w = {R.attr.state_hovered, R.attr.state_activated};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int[] f26199x = {R.attr.state_hovered};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f26200y = {R.attr.state_activated};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f26201a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f26202c;
    public final Paint d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f26203f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f26204g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f26205h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f26206i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f26207j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f26208k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f26209l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public AnimState f26210m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public AnimState f26211n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public AnimState f26212o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public AnimState f26213p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public AnimState f26214q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Folme.ObjectFolmeImpl f26215r;

    public static final class a extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26216a;
        public float b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f26217c;
        public float d;
        public float e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f26218f;

        public a(@NonNull a aVar) {
            this.f26216a = aVar.f26216a;
            this.b = aVar.b;
            this.f26217c = aVar.f26217c;
            this.d = aVar.d;
            this.e = aVar.e;
            this.f26218f = aVar.f26218f;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public final Drawable newDrawable() {
            return new PressEffectDrawable(new a(this), null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public final Drawable newDrawable(@Nullable Resources resources) {
            return new PressEffectDrawable(new a(this), resources);
        }
    }

    static {
        boolean z4 = (Lh.a.k() || Lh.a.i() || Lh.a.l()) ? false : true;
        f26188V = z4;
        if (!z4) {
            f26189W = null;
            f26190Y = null;
            f26191Z = null;
            f26192a0 = null;
            f26193b0 = null;
            f26194c0 = null;
            return;
        }
        f26189W = new AnimConfig().setEase(EaseManager.getStyle(-2, 0.99f, 0.6f));
        f26190Y = new AnimConfig().setEase(EaseManager.getStyle(-2, 0.9f, 0.2f));
        AnimConfig ease = new AnimConfig().setEase(EaseManager.getStyle(-2, 0.99f, 0.25f));
        f26191Z = ease;
        AnimConfig ease2 = new AnimConfig().setEase(EaseManager.getStyle(-2, 0.99f, 0.35f));
        f26192a0 = ease2;
        f26193b0 = ease;
        f26194c0 = ease2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PressEffectDrawable() {
        this.f26202c = new RectF();
        this.d = new Paint();
        this.f26201a = new a();
    }

    public final void a() {
        int i10 = this.b;
        Paint paint = this.d;
        paint.setColor(i10);
        paint.setAlpha(0);
        if (!f26188V) {
            setAlphaF(this.f26205h);
            return;
        }
        this.f26210m = new AnimState().add("alphaF", this.f26205h);
        this.f26212o = new AnimState().add("alphaF", this.f26206i);
        this.f26211n = new AnimState().add("alphaF", this.f26207j);
        this.f26213p = new AnimState().add("alphaF", this.f26208k);
        this.f26214q = new AnimState().add("alphaF", this.f26209l);
    }

    public final boolean b() {
        return f26188V && this.f26215r != null;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        if (f26188V && this.f26215r == null) {
            this.f26215r = Folme.use((FolmeObject) this);
        }
        if (isVisible()) {
            canvas.drawRect(this.f26202c, this.d);
        }
    }

    @Override // miuix.animation.FolmeObject
    public final Folme.ObjectFolmeImpl folme() {
        return null;
    }

    public float getAlphaF() {
        return this.d.getAlpha() / 255.0f;
    }

    @Override // android.graphics.drawable.Drawable
    @Nullable
    public final Drawable.ConstantState getConstantState() {
        return this.f26201a;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        super.inflate(resources, xmlPullParser, attributeSet, theme);
        TypedArray typedArrayObtainStyledAttributes = theme != null ? theme.obtainStyledAttributes(attributeSet, h.StateTransitionDrawable, 0, 0) : resources.obtainAttributes(attributeSet, h.StateTransitionDrawable);
        this.b = typedArrayObtainStyledAttributes.getColor(h.StateTransitionDrawable_miuixDrawableTintColor, ViewCompat.MEASURED_STATE_MASK);
        this.f26205h = typedArrayObtainStyledAttributes.getFloat(h.StateTransitionDrawable_normalAlpha, 0.0f);
        this.f26206i = typedArrayObtainStyledAttributes.getFloat(h.StateTransitionDrawable_pressedAlpha, 0.0f);
        this.f26207j = typedArrayObtainStyledAttributes.getFloat(h.StateTransitionDrawable_hoveredAlpha, 0.0f);
        this.f26208k = typedArrayObtainStyledAttributes.getFloat(h.StateTransitionDrawable_activatedAlpha, 0.0f);
        this.f26209l = typedArrayObtainStyledAttributes.getFloat(h.StateTransitionDrawable_hoveredActivatedAlpha, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        a();
        int i10 = this.b;
        a aVar = this.f26201a;
        aVar.f26216a = i10;
        aVar.b = this.f26205h;
        aVar.f26217c = this.f26206i;
        aVar.d = this.f26207j;
        aVar.e = this.f26208k;
        aVar.f26218f = this.f26209l;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        if (b()) {
            Folme.ObjectFolmeImpl objectFolmeImpl = this.f26215r;
            objectFolmeImpl.setTo(objectFolmeImpl.state().getCurrentState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(@NonNull Rect rect) {
        RectF rectF = this.f26202c;
        rectF.set(rect);
        float f10 = 0;
        rectF.left += f10;
        rectF.top += f10;
        rectF.right -= f10;
        rectF.bottom -= f10;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(@NonNull int[] iArr) {
        if (StateSet.stateSetMatches(f26195s, iArr) || StateSet.stateSetMatches(f26196t, iArr) || StateSet.stateSetMatches(f26197u, iArr)) {
            if (this.e) {
                return false;
            }
            if (b()) {
                this.f26215r.to(this.f26212o, f26191Z);
            } else {
                setAlphaF(this.f26206i);
            }
            this.e = true;
            this.f26203f = false;
            this.f26204g = false;
            return true;
        }
        boolean zStateSetMatches = StateSet.stateSetMatches(f26198w, iArr);
        AnimConfig animConfig = f26189W;
        AnimConfig animConfig2 = f26193b0;
        AnimConfig animConfig3 = f26192a0;
        if (zStateSetMatches) {
            if (this.e) {
                this.e = false;
                this.f26203f = true;
                this.f26204g = true;
                if (b()) {
                    this.f26215r.to(this.f26214q, animConfig3);
                    return true;
                }
                setAlphaF(this.f26209l);
                return true;
            }
            boolean z4 = this.f26203f;
            if (z4 && this.f26204g) {
                return false;
            }
            if (z4) {
                this.f26204g = true;
                if (b()) {
                    this.f26215r.to(this.f26214q, animConfig2);
                    return true;
                }
                setAlphaF(this.f26209l);
                return true;
            }
            if (this.f26204g) {
                this.f26203f = true;
                if (b()) {
                    this.f26215r.to(this.f26214q, animConfig);
                    return true;
                }
                setAlphaF(this.f26209l);
                return true;
            }
            this.f26204g = true;
            this.f26203f = true;
            if (b()) {
                this.f26215r.to(this.f26214q, animConfig);
                return true;
            }
            setAlphaF(this.f26209l);
            return true;
        }
        boolean zStateSetMatches2 = StateSet.stateSetMatches(f26199x, iArr);
        AnimConfig animConfig4 = f26190Y;
        if (zStateSetMatches2) {
            if (this.e) {
                this.e = false;
                this.f26203f = true;
                this.f26204g = false;
                if (b()) {
                    this.f26215r.to(this.f26211n, animConfig3);
                    return true;
                }
                setAlphaF(this.f26207j);
                return true;
            }
            if (this.f26203f) {
                if (!this.f26204g) {
                    return false;
                }
                if (b()) {
                    this.f26215r.to(this.f26211n, animConfig4);
                    return true;
                }
                setAlphaF(this.f26207j);
                return true;
            }
            this.f26203f = true;
            this.f26204g = false;
            if (b()) {
                this.f26215r.to(this.f26211n, animConfig);
                return true;
            }
            setAlphaF(this.f26207j);
            return true;
        }
        if (StateSet.stateSetMatches(f26200y, iArr)) {
            if (this.e) {
                this.e = false;
                this.f26203f = false;
                this.f26204g = true;
                if (b()) {
                    this.f26215r.to(this.f26213p, animConfig3);
                    return true;
                }
                setAlphaF(this.f26208k);
                return true;
            }
            if (this.f26203f) {
                this.f26203f = false;
                this.f26204g = true;
                if (b()) {
                    this.f26215r.to(this.f26213p, animConfig4);
                    return true;
                }
                setAlphaF(this.f26208k);
                return true;
            }
            if (this.f26204g) {
                return false;
            }
            this.f26204g = true;
            if (b()) {
                this.f26215r.to(this.f26213p, animConfig2);
                return true;
            }
            setAlphaF(this.f26208k);
            return true;
        }
        if (this.e) {
            this.e = false;
            this.f26203f = false;
            this.f26204g = false;
            if (b()) {
                this.f26215r.to(this.f26210m, animConfig3);
                return true;
            }
            setAlphaF(this.f26205h);
            return true;
        }
        if (this.f26203f) {
            this.f26203f = false;
            this.f26204g = false;
            if (b()) {
                this.f26215r.to(this.f26210m, animConfig4);
                return true;
            }
            setAlphaF(this.f26205h);
            return true;
        }
        if (!this.f26204g) {
            return false;
        }
        this.f26204g = false;
        if (b()) {
            this.f26215r.to(this.f26210m, f26194c0);
            return true;
        }
        setAlphaF(this.f26205h);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
    }

    public void setAlphaF(float f10) {
        this.d.setAlpha((int) (f10 * 255.0f));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(@Nullable ColorFilter colorFilter) {
    }

    @Override // miuix.animation.FolmeObject
    public final void setFolmeImpl(Folme.ObjectFolmeImpl objectFolmeImpl) {
    }

    public PressEffectDrawable(a aVar, Resources resources) {
        this.f26202c = new RectF();
        this.d = new Paint();
        this.b = aVar.f26216a;
        this.f26205h = aVar.b;
        this.f26206i = aVar.f26217c;
        this.f26207j = aVar.d;
        this.f26208k = aVar.e;
        this.f26209l = aVar.f26218f;
        a aVar2 = new a();
        this.f26201a = aVar2;
        aVar2.f26216a = this.b;
        aVar2.b = this.f26205h;
        aVar2.f26217c = this.f26206i;
        aVar2.d = this.f26207j;
        aVar2.e = this.f26208k;
        aVar2.f26218f = this.f26209l;
        a();
    }
}
