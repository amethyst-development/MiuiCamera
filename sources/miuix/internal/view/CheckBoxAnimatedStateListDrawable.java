package miuix.internal.view;

import ai.C1203a;
import ai.C1205c;
import ai.e;
import android.R;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import androidx.annotation.RequiresApi;
import miuix.internal.view.a;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
@RequiresApi(api = 21)
public class CheckBoxAnimatedStateListDrawable extends miuix.internal.view.a {
    public C1205c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f25671c;
    public float d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f25672f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f25673g;

    public static class a extends a.C0349a {
        @Override // miuix.internal.view.a.C0349a
        public final Drawable a(Resources resources, Resources.Theme theme, a.C0349a c0349a) {
            return new CheckBoxAnimatedStateListDrawable(resources, theme, c0349a);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CheckBoxAnimatedStateListDrawable() {
        this.f25671c = 1.0f;
        this.d = 1.0f;
        this.e = false;
        this.f25672f = false;
    }

    public static int c(TypedArray typedArray, int i10, int i11) {
        try {
            return typedArray.getColor(i10, i11);
        } catch (UnsupportedOperationException e) {
            Log.w("MiuixCheckbox", "try catch UnsupportedOperationException insafeGetColor", e);
            return i11;
        }
    }

    public static int d(TypedArray typedArray, int i10, int i11) {
        try {
            return typedArray.getInt(i10, i11);
        } catch (Exception e) {
            Log.w("MiuixCheckbox", "try catch Exception insafeGetInt", e);
            return i11;
        }
    }

    @Override // miuix.internal.view.a
    public a.C0349a a() {
        return new a();
    }

    @Override // android.graphics.drawable.AnimatedStateListDrawable, android.graphics.drawable.StateListDrawable, android.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(b(), C3113a.m.CheckWidgetDrawable);
        TypedValue typedValue = new TypedValue();
        theme.resolveAttribute(R.attr.isLightTheme, typedValue, true);
        boolean zEquals = com.xiaomi.onetrack.util.a.f20365i.equals(TypedValue.coerceToString(typedValue.type, typedValue.data));
        int color = zEquals ? Color.parseColor("#000000") : Color.parseColor("#ffffff");
        this.f25675a.b = c(typedArrayObtainStyledAttributes, C3113a.m.CheckWidgetDrawable_checkwidget_disableBackgroundColor, color);
        this.f25675a.f25677c = c(typedArrayObtainStyledAttributes, C3113a.m.CheckWidgetDrawable_checkwidget_checkOnAlphaBackgroundColor, color);
        this.f25675a.d = c(typedArrayObtainStyledAttributes, C3113a.m.CheckWidgetDrawable_checkwidget_checkOnBackgroundColor, Color.parseColor(zEquals ? "#3482FF" : "#277AF7"));
        this.f25675a.e = c(typedArrayObtainStyledAttributes, C3113a.m.CheckWidgetDrawable_checkwidget_strokeColor, Color.parseColor("#ffffff"));
        this.f25675a.f25678f = d(typedArrayObtainStyledAttributes, C3113a.m.CheckWidgetDrawable_checkwidget_backgroundNormalAlpha, zEquals ? 15 : 51);
        this.f25675a.f25679g = d(typedArrayObtainStyledAttributes, C3113a.m.CheckWidgetDrawable_checkwidget_backgroundDisableAlpha, zEquals ? 15 : 51);
        boolean z4 = false;
        this.f25675a.f25680h = d(typedArrayObtainStyledAttributes, C3113a.m.CheckWidgetDrawable_checkwidget_strokeNormalAlpha, zEquals ? 255 : 0);
        this.f25675a.f25681i = d(typedArrayObtainStyledAttributes, C3113a.m.CheckWidgetDrawable_checkwidget_strokeDisableAlpha, zEquals ? 255 : 0);
        a.C0349a c0349a = this.f25675a;
        try {
            z4 = typedArrayObtainStyledAttributes.getBoolean(C3113a.m.CheckWidgetDrawable_checkwidget_touchAnimEnable, false);
        } catch (Exception e) {
            Log.w("MiuixCheckbox", "try catch Exception insafeGetBoolean", e);
        }
        c0349a.f25682j = z4;
        typedArrayObtainStyledAttributes.recycle();
        a.C0349a c0349a2 = this.f25675a;
        this.b = new C1205c(this, this instanceof RadioButtonAnimatedStateListDrawable, c0349a2.b, c0349a2.f25677c, c0349a2.d, c0349a2.f25678f, c0349a2.f25679g, c0349a2.e, c0349a2.f25680h, c0349a2.f25681i);
    }

    public int b() {
        return C3113a.l.CheckWidgetDrawable_CheckBox;
    }

    @Override // android.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable current = getCurrent();
        if (current != null && (current instanceof BitmapDrawable)) {
            super.draw(canvas);
            return;
        }
        if (!this.f25675a.f25682j) {
            C1205c c1205c = this.b;
            if (c1205c != null) {
                c1205c.d.draw(canvas);
                c1205c.e.draw(canvas);
                c1205c.f10904f.draw(canvas);
            }
            super.draw(canvas);
            return;
        }
        canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 2));
        if (this.f25673g) {
            C1205c c1205c2 = this.b;
            if (c1205c2 != null) {
                c1205c2.d.draw(canvas);
                c1205c2.e.draw(canvas);
                c1205c2.f10904f.draw(canvas);
            }
            setAlpha((int) (this.d * 255.0f));
        } else {
            setAlpha(76);
        }
        canvas.save();
        Rect bounds = getBounds();
        float f10 = this.f25671c;
        canvas.scale(f10, f10, (bounds.left + bounds.right) / 2, (bounds.top + bounds.bottom) / 2);
        super.draw(canvas);
        canvas.restore();
    }

    public void e(int i10, int i11, int i12, int i13) {
        C1205c c1205c = this.b;
        if (c1205c != null) {
            c1205c.d.setBounds(i10, i11, i12, i13);
            c1205c.e.setBounds(i10, i11, i12, i13);
            c1205c.f10904f.setBounds(i10, i11, i12, i13);
        }
    }

    public void f(Rect rect) {
        C1205c c1205c = this.b;
        if (c1205c != null) {
            c1205c.d.setBounds(rect);
            c1205c.e.setBounds(rect);
            c1205c.f10904f.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.AnimatedStateListDrawable, android.graphics.drawable.StateListDrawable, android.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        C1205c c1205c;
        C1205c c1205c2;
        boolean zOnStateChange = super.onStateChange(iArr);
        if (this.b == null) {
            return zOnStateChange;
        }
        Drawable current = getCurrent();
        if (current != null && (current instanceof BitmapDrawable)) {
            return super.onStateChange(iArr);
        }
        this.f25673g = false;
        boolean z4 = false;
        boolean z7 = false;
        for (int i10 : iArr) {
            if (i10 == 16842919) {
                z4 = true;
            } else if (i10 == 16842912) {
                z7 = true;
            } else if (i10 == 16842910) {
                this.f25673g = true;
            }
        }
        if (z4 && (c1205c2 = this.b) != null && this.f25675a.f25682j && Thread.currentThread() == Looper.getMainLooper().getThread()) {
            if (!c1205c2.f10906h.isRunning()) {
                c1205c2.f10906h.start();
            }
            if (!c1205c2.f10912n.isRunning()) {
                c1205c2.f10912n.start();
            }
            if (!z7 && !c1205c2.f10907i.isRunning()) {
                c1205c2.f10907i.start();
            }
            if (c1205c2.f10908j.isRunning()) {
                c1205c2.f10908j.cancel();
            }
            if (c1205c2.f10909k.isRunning()) {
                c1205c2.f10909k.cancel();
            }
            if (c1205c2.f10913o.isRunning()) {
                c1205c2.f10913o.cancel();
            }
            if (c1205c2.f10914p.isRunning()) {
                c1205c2.f10914p.cancel();
            }
            if (c1205c2.f10915q.isRunning()) {
                c1205c2.f10915q.cancel();
            }
            if (c1205c2.f10911m.isRunning()) {
                c1205c2.f10911m.cancel();
            }
            if (c1205c2.f10910l.isRunning()) {
                c1205c2.f10910l.cancel();
            }
        }
        if (!this.e && !z4) {
            boolean z10 = this.f25673g;
            C1205c c1205c3 = this.b;
            if (c1205c3 != null) {
                C1203a c1203a = c1205c3.d;
                C1203a c1203a2 = c1205c3.e;
                C1203a c1203a3 = c1205c3.f10904f;
                if (z10) {
                    if (z7) {
                        c1203a3.setAlpha(255);
                        c1203a2.setAlpha(25);
                    } else {
                        c1203a3.setAlpha(0);
                        c1203a2.setAlpha(0);
                    }
                    c1203a.setAlpha(c1205c3.f10902a);
                } else {
                    c1203a3.setAlpha(0);
                    c1203a2.setAlpha(0);
                    c1203a.setAlpha(c1205c3.b);
                }
                invalidateSelf();
            }
        }
        if (!z4 && ((this.e || z7 != this.f25672f) && (c1205c = this.b) != null)) {
            if (this.f25675a.f25682j && Thread.currentThread() == Looper.getMainLooper().getThread()) {
                if (c1205c.f10906h.isRunning()) {
                    c1205c.f10906h.cancel();
                }
                if (c1205c.f10912n.isRunning()) {
                    c1205c.f10912n.cancel();
                }
                if (c1205c.f10907i.isRunning()) {
                    c1205c.f10907i.cancel();
                }
                if (!c1205c.f10908j.isRunning()) {
                    c1205c.f10908j.start();
                }
                if (z7) {
                    if (c1205c.f10911m.isRunning()) {
                        c1205c.f10911m.cancel();
                    }
                    if (!c1205c.f10910l.isRunning()) {
                        c1205c.f10910l.start();
                    }
                    new Handler().postDelayed(new e(c1205c), 50L);
                    if (c1205c.f10916r) {
                        c1205c.f10909k.setStartVelocity(10.0f);
                    } else {
                        c1205c.f10909k.setStartVelocity(5.0f);
                    }
                } else {
                    if (c1205c.f10910l.isRunning()) {
                        c1205c.f10910l.cancel();
                    }
                    if (!c1205c.f10911m.isRunning()) {
                        c1205c.f10911m.start();
                    }
                    if (!c1205c.f10915q.isRunning()) {
                        c1205c.f10915q.start();
                    }
                }
                c1205c.f10909k.start();
            } else {
                C1203a c1203a4 = c1205c.f10904f;
                if (z7) {
                    c1203a4.setAlpha((int) (c1205c.f10910l.getSpring().getFinalPosition() * 255.0f));
                } else {
                    c1203a4.setAlpha((int) (c1205c.f10911m.getSpring().getFinalPosition() * 255.0f));
                }
            }
        }
        this.e = z4;
        this.f25672f = z7;
        return zOnStateChange;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i10, int i11, int i12, int i13) {
        super.setBounds(i10, i11, i12, i13);
        e(i10, i11, i12, i13);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(Rect rect) {
        super.setBounds(rect);
        f(rect);
    }

    public CheckBoxAnimatedStateListDrawable(Resources resources, Resources.Theme theme, a.C0349a c0349a) {
        super(resources, theme, c0349a);
        this.f25671c = 1.0f;
        this.d = 1.0f;
        this.e = false;
        this.f25672f = false;
        this.b = new C1205c(this, this instanceof RadioButtonAnimatedStateListDrawable, c0349a.b, c0349a.f25677c, c0349a.d, c0349a.f25678f, c0349a.f25679g, c0349a.e, c0349a.f25680h, c0349a.f25681i);
    }
}
