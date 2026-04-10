package ei;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import androidx.vectordrawable.graphics.drawable.ArgbEvaluator;
import di.i;
import di.j;
import miuix.animation.Folme;
import miuix.animation.FolmeEase;
import miuix.animation.base.AnimConfig;
import miuix.animation.property.ViewProperty;
import miuix.preference.GalleryPreference;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends View {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final a f21710V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21711a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f21712c;
    public final float d;
    public float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f21713f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f21714g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f21715h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f21716i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f21717j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArgbEvaluator f21718k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f21719l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f21720m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f21721n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f21722o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f21723p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f21724q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f21725r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f21726s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f21727t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Paint f21728u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f21729w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f21730x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public b f21731y;

    public class a extends ViewProperty {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // miuix.animation.property.FloatProperty
        public final float getValue(View view) {
            if (view.getBackground() != null) {
                return r0.getAlpha();
            }
            return 0.0f;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, float] */
        @Override // miuix.animation.property.FloatProperty
        public final void setValue(View view, float f10) {
            Drawable background;
            View view2 = view;
            if (f10 < 0.0f || f10 > 255.0f || (background = view2.getBackground()) == null) {
                return;
            }
            background.setAlpha((int) f10);
        }
    }

    public interface b {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public f(Context context) {
        int i10 = i.Widget_PageIndicator_DayNight;
        super(context, null, 0, i10);
        this.f21718k = ArgbEvaluator.getInstance();
        this.f21710V = new a("backgroundDrawableAlpha", 1.0f);
        this.f21723p = context.getResources().getDimensionPixelOffset(di.c.miuix_appcompat_page_indicator_small_size_horizontal_padding);
        this.f21724q = context.getResources().getDimensionPixelOffset(di.c.miuix_appcompat_page_indicator_large_size_horizontal_padding);
        this.f21721n = context.getResources().getDimensionPixelOffset(di.c.miuix_appcompat_page_indicator_small_size__vertical_padding);
        this.f21722o = context.getResources().getDimensionPixelOffset(di.c.miuix_appcompat_page_indicator_large_size__vertical_padding);
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        this.f21728u = paint;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, j.PageIndicator, 0, i10);
        this.f21711a = typedArrayObtainStyledAttributes.getInt(j.PageIndicator_totalCount, 0);
        this.f21729w = typedArrayObtainStyledAttributes.getBoolean(j.PageIndicator_needBackground, false);
        this.f21726s = typedArrayObtainStyledAttributes.getColor(j.PageIndicator_selectedColor, 0);
        this.f21727t = typedArrayObtainStyledAttributes.getColor(j.PageIndicator_unselectedColor, 0);
        this.f21719l = typedArrayObtainStyledAttributes.getInt(j.PageIndicator_sizeLevel, 0);
        this.f21712c = typedArrayObtainStyledAttributes.getDimension(j.PageIndicator_smallSizeRadius, 0.0f);
        this.d = typedArrayObtainStyledAttributes.getDimension(j.PageIndicator_largeSizeRadius, 0.0f);
        this.f21714g = typedArrayObtainStyledAttributes.getDimension(j.PageIndicator_smallSizeGap, 0.0f);
        this.f21715h = typedArrayObtainStyledAttributes.getDimension(j.PageIndicator_largeSizeGap, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        setSize(this.f21719l);
        if (getBackground() == null || this.f21729w) {
            return;
        }
        getBackground().setAlpha(0);
    }

    public int getIndicatorCount() {
        return this.f21711a;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i10 = 0;
        boolean z4 = getLayoutDirection() == 1;
        this.f21730x = z4;
        float f10 = this.f21725r;
        float f11 = this.b;
        float f12 = f10 + f11;
        float f13 = this.f21720m + f11;
        int i11 = this.f21726s;
        int i12 = this.f21727t;
        ArgbEvaluator argbEvaluator = this.f21718k;
        if (!z4) {
            while (i10 < this.f21711a) {
                int i13 = this.f21716i;
                int iIntValue = i10 == i13 ? ((Integer) argbEvaluator.evaluate(this.f21717j, Integer.valueOf(i11), Integer.valueOf(i12))).intValue() : i10 == i13 + 1 ? ((Integer) argbEvaluator.evaluate(this.f21717j, Integer.valueOf(i12), Integer.valueOf(i11))).intValue() : i12;
                float f14 = this.b;
                Paint paint = this.f21728u;
                paint.setColor(iIntValue);
                canvas.drawCircle(f12, f13, f14, paint);
                f12 += this.e;
                i10++;
            }
            return;
        }
        while (true) {
            int i14 = this.f21711a;
            if (i10 >= i14) {
                return;
            }
            int i15 = i14 - this.f21716i;
            int iIntValue2 = i10 == i15 + (-1) ? ((Integer) argbEvaluator.evaluate(this.f21717j, Integer.valueOf(i11), Integer.valueOf(i12))).intValue() : i10 == i15 + (-2) ? ((Integer) argbEvaluator.evaluate(this.f21717j, Integer.valueOf(i12), Integer.valueOf(i11))).intValue() : i12;
            float f15 = this.b;
            Paint paint2 = this.f21728u;
            paint2.setColor(iIntValue2);
            canvas.drawCircle(f12, f13, f15, paint2);
            f12 += this.e;
            i10++;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        float f10 = (this.f21711a - 1) * this.e;
        float f11 = this.b;
        setMeasuredDimension((int) ((f11 * 2.0f) + f10 + (this.f21725r * 2)), (int) ((this.f21720m * 2.0f) + (f11 * 2.0f)));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        b bVar;
        if (motionEvent.getAction() == 0) {
            float x2 = motionEvent.getX();
            int i10 = this.f21716i;
            if (this.f21730x) {
                float f10 = this.f21725r;
                int i11 = this.f21711a;
                float f11 = this.b;
                float f12 = (((f11 * 2.0f) + this.f21713f) * ((i11 - i10) - 1)) + f10;
                float f13 = (f11 * 2.0f) + f12;
                if (x2 < f12 && i10 < i11 - 1) {
                    i10++;
                } else if (x2 > f13 && i10 > 0) {
                    i10--;
                }
                bVar = this.f21731y;
                if (bVar != null) {
                    GalleryPreference.this.f26266q.setCurrentItem(i10);
                    return true;
                }
            } else {
                float f14 = this.f21725r;
                float f15 = this.b;
                float f16 = (((f15 * 2.0f) + this.f21713f) * i10) + f14;
                float f17 = (f15 * 2.0f) + f16;
                if (x2 >= f16 || i10 <= 0) {
                    if (x2 > f17 && i10 < this.f21711a - 1) {
                    }
                }
                bVar = this.f21731y;
                if (bVar != null) {
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBackgroundVisible(boolean z4) {
        if (getBackground() == null || this.f21729w == z4) {
            return;
        }
        this.f21729w = z4;
        setBackgroundVisibleInternal(z4);
    }

    public void setBackgroundVisibleInternal(boolean z4) {
        a aVar = this.f21710V;
        if (z4) {
            Folme.use((View) this).to(aVar, Float.valueOf(255.0f), new AnimConfig().setEase(FolmeEase.sinOut(300L)));
        } else {
            Folme.use((View) this).to(aVar, Float.valueOf(1.0f), new AnimConfig().setEase(FolmeEase.sinOut(100L)));
        }
    }

    public void setCurrentPosition(int i10) {
        if (this.f21716i != i10) {
            this.f21716i = i10;
            invalidate();
        }
    }

    public void setCurrentPositionOffset(float f10) {
        if (this.f21717j != f10) {
            this.f21717j = f10;
            invalidate();
        }
    }

    public void setIndicatorCount(int i10) {
        if (i10 >= 0) {
            this.f21711a = i10;
            requestLayout();
        }
    }

    public void setOnPageChangeListener(b bVar) {
        this.f21731y = bVar;
    }

    public void setSize(int i10) {
        if (i10 == 0 || i10 == 1) {
            this.f21719l = i10;
            if (i10 == 0) {
                this.b = this.f21712c;
                this.f21720m = this.f21721n;
                this.f21725r = this.f21723p;
                this.f21713f = this.f21714g;
            } else {
                this.b = this.d;
                this.f21720m = this.f21722o;
                this.f21725r = this.f21724q;
                this.f21713f = this.f21715h;
            }
            this.e = (this.b * 2.0f) + this.f21713f;
            requestLayout();
        }
    }
}
