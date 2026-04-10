package com.android.camera.ui;

import A.C0628t2;
import A.E3;
import A3.C0724s;
import V3.c1;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.PluralsRes;
import androidx.annotation.StringRes;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera2.compat.theme.MiThemeCompat;
import d0.C2189b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public class SlideSwitchButton extends ViewGroup implements View.OnClickListener {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ int f16602W = 0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final int f16603V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Paint f16604a;
    public Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16605c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f16606f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f16607g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f16608h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f16609i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f16610j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f16611k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f16612l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ValueAnimator f16613m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList f16614n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f16615o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f16616p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f16617q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final float f16618r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ArgbEvaluator f16619s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public b f16620t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f16621u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f16622w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f16623x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f16624y;

    @JacocoForceIgnore
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @DrawableRes
        public int f16625a;
        public String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f16626c;

        @StringRes
        public int d;

        @PluralsRes
        public int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f16627f = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @StringRes
        public int f16628g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f16629h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f16630i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f16631j;

        public final boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }
            a aVar = (a) obj;
            return aVar.f16625a == this.f16625a && aVar.b.equals(this.b) && aVar.d == this.d && aVar.f16629h == this.f16629h && aVar.f16631j == this.f16631j;
        }
    }

    public interface b {
        void G(int i10, String str, String str2);

        boolean s();
    }

    public SlideSwitchButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f16611k = -1;
        this.f16612l = -1.0f;
        this.f16623x = false;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, E3.SlideSwitchButton, 0, 0);
        this.f16610j = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 12);
        this.f16605c = MiThemeCompat.getImpl().getOperationNewTopMenu().getSlideSwitchOnColor(this.f16623x);
        this.f16615o = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, C3294f.f28101g);
        this.f16616p = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 160);
        this.f16617q = typedArrayObtainStyledAttributes.getBoolean(4, false);
        this.f16618r = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, 48);
        this.f16622w = typedArrayObtainStyledAttributes.getBoolean(8, false);
        this.f16624y = MiThemeCompat.getImpl().getOperationNewTopMenu().getSlideSwitchBackgroundRadius(context);
        this.f16603V = MiThemeCompat.getImpl().getOperationNewTopMenu().getSlideSwitchSelectRadius(context);
        typedArrayObtainStyledAttributes.recycle();
        setWillNotDraw(false);
        i(context);
        this.f16619s = new ArgbEvaluator();
        this.f16621u = Xb.I.b(getContext());
    }

    public static void h(int i10, View view) {
        if (view instanceof ColorImageView) {
            ColorImageView colorImageView = (ColorImageView) view;
            if (colorImageView.getColor() != i10) {
                colorImageView.setColorAndRefresh(i10);
                return;
            }
            return;
        }
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            if (textView.getCurrentTextColor() != i10) {
                textView.setTextColor(i10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @JacocoForceIgnore
    public void setIndex(int i10) {
        f(i10, this.f16605c);
        int i11 = this.f16611k;
        if (i11 != -1) {
            f(i11, this.f16606f);
            d(this.f16611k, false);
        }
        int paddingLeft = (int) (((this.f16608h + 0.0f + 0.0f) * i10) + getPaddingLeft() + this.f16610j);
        this.b.setColor(c(i10));
        this.f16611k = i10;
        d(i10, true);
        this.f16612l = paddingLeft;
        invalidate();
    }

    public final void b(String str, int i10, a aVar) {
        TextView textView = new TextView(getContext());
        textView.setGravity(17);
        textView.setTextSize(0, this.f16618r);
        String str2 = aVar.f16626c;
        if (str2 != null) {
            textView.setText(str2);
        } else if (aVar.f16627f) {
            textView.setText(getResources().getQuantityString(aVar.e, Integer.parseInt(aVar.b), Integer.valueOf(Integer.parseInt(aVar.b))));
        } else {
            textView.setText(aVar.d);
        }
        textView.setTag(aVar.b);
        textView.setFocusable(false);
        textView.getPaint().setFakeBoldText(this.f16622w);
        M.i.n(textView);
        if (str.equals(aVar.b)) {
            textView.setTextColor(this.f16605c);
            this.f16611k = i10;
            textView.setEnabled(true);
            this.b.setColor(c(i10));
        } else if (aVar.f16630i) {
            textView.setTextColor(this.f16607g);
            textView.setEnabled(false);
        } else {
            textView.setTextColor(this.f16606f);
            textView.setEnabled(true);
        }
        e(textView, aVar, str.equals(aVar.b));
        textView.setOnClickListener(this);
        addView(textView);
    }

    public final int c(int i10) {
        ArrayList arrayList = this.f16614n;
        if (arrayList == null || arrayList.size() <= i10 || i10 < 0) {
            return 0;
        }
        int i11 = ((a) this.f16614n.get(i10)).f16629h;
        return i11 == 0 ? this.d : i11;
    }

    public final void d(int i10, boolean z4) {
        ArrayList arrayList = this.f16614n;
        if (arrayList == null || arrayList.size() <= i10 || i10 < 0) {
            return;
        }
        e(getChildAt(i10), (a) this.f16614n.get(i10), z4);
    }

    public final void e(View view, a aVar, boolean z4) {
        StringBuilder sb2 = new StringBuilder();
        String quantityString = TextUtils.isEmpty(aVar.f16626c) ? aVar.f16627f ? getResources().getQuantityString(aVar.e, Integer.parseInt(aVar.b), Integer.valueOf(Integer.parseInt(aVar.b))) : getResources().getString(aVar.d) : aVar.f16626c;
        if (aVar.f16628g > 0) {
            quantityString = getResources().getString(aVar.f16628g);
        }
        sb2.append(quantityString);
        if (z4) {
            sb2.append(", ");
            sb2.append(getResources().getString(R.string.eu1));
        }
        view.setContentDescription(sb2.toString());
    }

    public final void f(int i10, int i11) {
        if (getChildAt(i10) instanceof TextView) {
            ((TextView) getChildAt(i10)).setTextColor(i11);
        } else if (c(i10) == this.d) {
            ((ColorImageView) getChildAt(i10)).setColorAndRefresh(i11);
        }
    }

    public final void g(com.android.camera.data.data.c cVar, int i10) {
        int i11;
        List<com.android.camera.data.data.d> items = cVar.getItems();
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < items.size(); i12++) {
            a aVar = new a();
            aVar.f16625a = items.get(i12).f12793c;
            aVar.d = items.get(i12).f12799k;
            aVar.f16626c = items.get(i12).f12802n;
            aVar.f16628g = items.get(i12).f12801m;
            aVar.f16630i = items.get(i12).f12807s;
            items.get(i12).getClass();
            aVar.f16631j = items.get(i12).f12805q;
            aVar.f16629h = items.get(i12).f12806r;
            aVar.b = items.get(i12).f12804p;
            aVar.f16627f = items.get(i12).f12809u;
            aVar.e = items.get(i12).f12803o;
            arrayList.add(aVar);
        }
        if (this.f16621u) {
            Collections.reverse(arrayList);
        }
        e0.q qVarF = Z.a.f();
        String componentValue = cVar.getComponentValue(qVarF.B(qVarF.f21573r));
        ArrayList arrayList2 = this.f16614n;
        if (arrayList2 != null && arrayList.size() == arrayList2.size() && arrayList.containsAll(arrayList2) && arrayList2.containsAll(arrayList) && !this.f16617q) {
            if (componentValue != null) {
                i11 = 0;
                while (i11 < arrayList.size()) {
                    if (((a) arrayList.get(i11)).b.equals(componentValue)) {
                        break;
                    } else {
                        i11++;
                    }
                }
                i11 = -1;
            } else {
                i11 = -1;
            }
            ValueAnimator valueAnimator = this.f16613m;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                if (i11 != this.f16611k) {
                    setIndex(i11);
                }
                for (int i13 = 0; i13 < arrayList.size(); i13++) {
                    View childAt = getChildAt(i13);
                    if (((a) arrayList.get(i13)).f16630i) {
                        childAt.setEnabled(false);
                        h(this.f16607g, childAt);
                    } else if (this.f16611k == i13) {
                        this.b.setColor(c(i13));
                        childAt.setEnabled(true);
                        h(this.f16605c, childAt);
                    } else {
                        childAt.setEnabled(true);
                        ((a) arrayList.get(i13)).getClass();
                        h(this.f16606f, childAt);
                    }
                    if (c(i13) != this.d) {
                        h(this.f16606f, childAt);
                    }
                }
                return;
            }
            return;
        }
        this.f16614n = arrayList;
        this.f16617q = false;
        removeAllViews();
        setTag(Integer.valueOf(i10));
        this.f16612l = -1.0f;
        for (int i14 = 0; i14 < this.f16614n.size(); i14++) {
            a aVar2 = (a) this.f16614n.get(i14);
            if (this.f16617q) {
                b(componentValue, i14, aVar2);
            } else if (aVar2.f16631j) {
                b(componentValue, i14, aVar2);
            } else {
                ColorImageView colorImageView = new ColorImageView(getContext());
                colorImageView.setImageResource(aVar2.f16625a);
                colorImageView.setTag(aVar2.b);
                colorImageView.setScaleType(ImageView.ScaleType.CENTER);
                colorImageView.setFocusable(false);
                M.i.n(colorImageView);
                if (componentValue.equals(aVar2.b)) {
                    this.f16611k = i14;
                    if (aVar2.f16630i) {
                        this.b.setColor(this.e);
                        colorImageView.setColorAndRefresh(this.f16607g);
                    } else if (c(i14) != this.d) {
                        this.b.setColor(c(i14));
                        colorImageView.setColorAndRefresh(this.f16606f);
                    } else {
                        this.b.setColor(c(i14));
                        colorImageView.setColorAndRefresh(this.f16605c);
                    }
                    colorImageView.setEnabled(true);
                } else if (aVar2.f16630i) {
                    colorImageView.setColorAndRefresh(this.f16607g);
                    colorImageView.setEnabled(false);
                } else {
                    colorImageView.setColorAndRefresh(this.f16606f);
                    colorImageView.setEnabled(true);
                }
                e(colorImageView, aVar2, componentValue.equals(aVar2.b));
                colorImageView.setOnClickListener(this);
                addView(colorImageView);
            }
        }
    }

    public final void i(Context context) {
        this.f16606f = MiThemeCompat.getImpl().getOperationNewTopMenu().getSlideSwitchOffColor(this.f16623x);
        this.f16607g = Y.d.f10231c.a(R.color.slide_switch_button_disable_cv, this.f16623x);
        this.f16604a = MiThemeCompat.getImpl().getOperationNewTopMenu().getSlideSwitchBackgroundPainter(context, this.f16623x);
        Paint slideSwitchSelectPainter = MiThemeCompat.getImpl().getOperationNewTopMenu().getSlideSwitchSelectPainter(this.f16623x);
        this.b = slideSwitchSelectPainter;
        this.d = slideSwitchSelectPainter.getColor();
        this.e = this.f16604a.getColor();
    }

    @Override // android.view.View.OnClickListener
    @SuppressLint({"WrongConstant"})
    public final void onClick(View view) {
        if (isEnabled()) {
            b bVar = this.f16620t;
            if ((bVar == null || bVar.s()) && isShown()) {
                C2189b c2189b = (C2189b) Z.a.g().v(C2189b.class);
                String str = (String) view.getTag();
                c2189b.getClass();
                e0.q qVarF = Z.a.f();
                if (qVarF.B(qVarF.f21573r) == 227 && ((f0.u0) Z.a.i().v(f0.u0.class)).b() != 1 && str.equals("frame_line")) {
                    c1.impl().ifPresent(new C0724s(String.format(getResources().getString(R.string.goy), "9", "16"), 5));
                    return;
                }
                int i10 = 0;
                int i11 = 0;
                while (true) {
                    if (i11 >= getChildCount()) {
                        break;
                    }
                    if (!view.getTag().equals(getChildAt(i11).getTag())) {
                        i11++;
                    } else {
                        if (i11 == this.f16611k) {
                            if (C0628t2.f402f.d) {
                                view.sendAccessibilityEvent(32768);
                                return;
                            }
                            return;
                        }
                        i10 = i11;
                    }
                }
                ValueAnimator valueAnimator = this.f16613m;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.f16613m.cancel();
                }
                if (this.f16611k != i10) {
                    int paddingLeft = (int) (((this.f16608h + 0.0f + 0.0f) * i10) + getPaddingLeft() + this.f16610j);
                    float f10 = this.f16612l;
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.f16613m = valueAnimatorOfFloat;
                    valueAnimatorOfFloat.setDuration(200L);
                    this.f16613m.setInterpolator(new h0(this, f10, paddingLeft, i10));
                    this.f16613m.addListener(new i0(this, i10));
                    this.f16613m.start();
                    this.f16620t.G(((Integer) getTag()).intValue(), (String) getChildAt(i10).getTag(), ((Object) getChildAt(i10).getContentDescription()) + ", " + getResources().getString(R.string.eu1));
                }
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f10 = this.f16612l;
        float f11 = this.f16610j;
        if (f10 == -1.0f) {
            this.f16612l = (int) (((this.f16608h + 0.0f + 0.0f) * this.f16611k) + getPaddingLeft() + f11);
        }
        int i10 = this.f16624y;
        canvas.drawRoundRect(3.0f, 3.0f, getWidth() - 3.0f, getHeight() - 3.0f, i10, i10, this.f16604a);
        float f12 = this.f16612l + this.f16608h;
        float paddingTop = getPaddingTop() + f11 + this.f16609i;
        int i11 = this.f16603V;
        canvas.drawRoundRect(this.f16612l, getPaddingTop() + f11, f12, paddingTop, i11, i11, this.b);
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        float paddingLeft = getPaddingLeft();
        float f10 = this.f16610j;
        int i14 = (int) (paddingLeft + f10);
        int paddingTop = (int) (getPaddingTop() + f10);
        int childCount = getChildCount();
        for (int i15 = 0; i15 < childCount; i15++) {
            float f11 = i14;
            getChildAt(i15).layout(i14, paddingTop, (int) (this.f16608h + f11), (int) (paddingTop + this.f16609i));
            i14 = (int) (this.f16608h + 0.0f + 0.0f + f11);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        setMeasuredDimension(View.resolveSizeAndState(this.f16615o, i10, 0), View.resolveSizeAndState(this.f16616p, i11, 0));
        float measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        float f10 = this.f16610j;
        this.f16608h = (measuredWidth - (f10 * 2.0f)) / getChildCount();
        this.f16609i = ((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - (f10 * 2.0f);
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            getChildAt(i12).measure(View.MeasureSpec.makeMeasureSpec((int) this.f16608h, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.f16609i, 1073741824));
        }
    }

    @Override // android.view.View
    @JacocoForceIgnore
    public void setBackgroundColor(int i10) {
        this.e = i10;
        this.f16604a.setColor(i10);
        invalidate();
    }

    public void setChangeColor(boolean z4) {
        this.f16623x = z4;
    }

    @JacocoForceIgnore
    public void setIndicatorColor(int i10) {
        this.d = i10;
        this.b.setColor(i10);
        invalidate();
    }

    public void setSelectColor(int i10) {
        this.f16605c = i10;
    }

    public void setSlideSwitchListener(b bVar) {
        this.f16620t = bVar;
    }
}
