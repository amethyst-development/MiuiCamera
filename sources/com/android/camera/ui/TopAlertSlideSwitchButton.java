package com.android.camera.ui;

import A.C0542c0;
import A.C0628t2;
import A.E3;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.core.view.ViewCompat;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera2.compat.theme.MiThemeCompat;
import java.util.ArrayList;
import java.util.List;
import q2.InterfaceC3174b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public class TopAlertSlideSwitchButton extends LinearLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ int f16687V = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f16688a;
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16689c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f16690f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f16691g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f16692h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f16693i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ValueAnimator f16694j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList f16695k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f16696l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f16697m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f16698n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f16699o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float f16700p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ArgbEvaluator f16701q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public InterfaceC3174b f16702r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f16703s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f16704t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f16705u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ArrayList f16706w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ArrayList f16707x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f16708y;

    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f16709a;

        public a(int i10) {
            this.f16709a = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        @JacocoForceIgnore
        public final void onAnimationCancel(Animator animator) {
            super.onAnimationCancel(animator);
            TopAlertSlideSwitchButton topAlertSlideSwitchButton = TopAlertSlideSwitchButton.this;
            topAlertSlideSwitchButton.setEnabled(true);
            topAlertSlideSwitchButton.setIndex(this.f16709a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            TopAlertSlideSwitchButton topAlertSlideSwitchButton = TopAlertSlideSwitchButton.this;
            topAlertSlideSwitchButton.setEnabled(true);
            int i10 = this.f16709a;
            if (topAlertSlideSwitchButton.getChildAt(i10) instanceof TextView) {
                if (topAlertSlideSwitchButton.getChildAt(topAlertSlideSwitchButton.f16692h) != null) {
                    ((TextView) topAlertSlideSwitchButton.getChildAt(topAlertSlideSwitchButton.f16692h)).setEllipsize(null);
                }
                ((TextView) topAlertSlideSwitchButton.getChildAt(i10)).setEllipsize(TextUtils.TruncateAt.MARQUEE);
            }
            topAlertSlideSwitchButton.f16692h = i10;
            topAlertSlideSwitchButton.g(i10, true);
        }
    }

    @JacocoForceIgnore
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @DrawableRes
        public int f16710a;
        public String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @StringRes
        public int f16711c;

        @StringRes
        public int d;
        public int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f16712f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f16713g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f16714h;

        public final boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }
            b bVar = (b) obj;
            return bVar.f16710a == this.f16710a && bVar.b.equals(this.b) && bVar.f16711c == this.f16711c && bVar.e == this.e && bVar.f16713g == this.f16713g;
        }
    }

    public TopAlertSlideSwitchButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.e = 855638016;
        this.f16690f = -1;
        this.f16692h = 0;
        this.f16693i = -1.0f;
        this.f16705u = -1.0f;
        this.f16708y = false;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, E3.SlideSwitchButton, 0, 0);
        this.f16691g = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 12);
        this.d = com.android.camera.data.data.o.x();
        this.f16689c = typedArrayObtainStyledAttributes.getColor(7, ViewCompat.MEASURED_STATE_MASK);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(6, C3294f.f28101g);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 160);
        this.f16696l = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, getResources().getDimensionPixelSize(R.dimen.di0));
        this.f16697m = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -2);
        this.f16698n = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -2);
        this.f16699o = typedArrayObtainStyledAttributes.getBoolean(4, false);
        this.f16700p = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, 48);
        this.f16703s = typedArrayObtainStyledAttributes.getBoolean(8, false);
        typedArrayObtainStyledAttributes.recycle();
        setWillNotDraw(false);
        Paint paint = new Paint(1);
        this.f16688a = paint;
        paint.setColor(this.e);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        Paint paint2 = new Paint(1);
        this.b = paint2;
        paint2.setColor(this.d);
        paint2.setStyle(style);
        this.f16701q = new ArgbEvaluator();
        this.f16707x = new ArrayList();
    }

    public static int d(String str) {
        str.getClass();
        switch (str) {
            case "circle":
                return R.drawable.ic_config_tilt_circle_cv;
            case "0":
                return R.drawable.ic_config_street_af_cv;
            case "1":
                return R.drawable.ic_config_street_middle_cv;
            case "3":
                return R.drawable.ic_config_street_farplus_cv;
            case "5":
                return R.drawable.ic_config_street_farplus_5m_cv;
            case "0.6":
                return R.drawable.ic_config_street_near_cv;
            case "body":
                return Y.a.f10219f.b ? R.drawable.ic_master_body_cv_light : R.drawable.ic_master_body_cv;
            case "head":
                return Y.a.f10219f.b ? R.drawable.ic_master_head_cv_light : R.drawable.ic_master_head_cv;
            case "parallel":
                return R.drawable.ic_config_tilt_parallel_cv;
            default:
                return R.drawable.ic_config_street_far_cv;
        }
    }

    public static ArrayList e(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            b bVar = new b();
            bVar.f16710a = ((com.android.camera.data.data.d) list.get(i10)).f12793c;
            int i11 = ((com.android.camera.data.data.d) list.get(i10)).e;
            bVar.f16711c = ((com.android.camera.data.data.d) list.get(i10)).f12799k;
            bVar.d = ((com.android.camera.data.data.d) list.get(i10)).f12801m;
            bVar.f16712f = ((com.android.camera.data.data.d) list.get(i10)).f12807s;
            bVar.f16713g = ((com.android.camera.data.data.d) list.get(i10)).f12805q;
            bVar.e = ((com.android.camera.data.data.d) list.get(i10)).f12806r;
            bVar.b = ((com.android.camera.data.data.d) list.get(i10)).f12804p;
            arrayList.add(bVar);
            bVar.f16714h = ((com.android.camera.data.data.d) list.get(i10)).f12810v;
        }
        return arrayList;
    }

    public static void m(int i10, View view) {
        if (view instanceof ColorImageView) {
            ((ColorImageView) view).getColor();
        } else if (view instanceof TextView) {
            TextView textView = (TextView) view;
            if (textView.getCurrentTextColor() == i10) {
                return;
            }
            textView.setTextColor(i10);
        }
    }

    public static void n(TextView textView, int i10) {
        if (Y.a.f10219f.b) {
            textView.setShadowLayer(0.0f, 0.0f, 0.0f, Integer.MIN_VALUE);
        } else {
            textView.setShadowLayer(i10, 0.0f, 0.0f, Integer.MIN_VALUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIndex(int i10) {
        i(i10, this.f16689c);
        j(i10, 0);
        int i11 = this.f16692h;
        if (i11 != -1) {
            i(i11, this.f16690f);
            j(this.f16692h, 2);
            g(this.f16692h, false);
        }
        int left = getChildAt(i10).getLeft();
        int width = getChildAt(i10).getWidth();
        this.b.setColor(c(i10));
        if (getChildAt(i10) instanceof TextView) {
            if (getChildAt(this.f16692h) != null) {
                ((TextView) getChildAt(this.f16692h)).setEllipsize(null);
            }
            ((TextView) getChildAt(i10)).setEllipsize(TextUtils.TruncateAt.MARQUEE);
        }
        this.f16692h = i10;
        g(i10, true);
        this.f16693i = left;
        this.f16705u = width;
        invalidate();
    }

    public final void b(String str, int i10, b bVar) {
        AdaptiveTextView adaptiveTextView = new AdaptiveTextView(getContext());
        adaptiveTextView.setGravity(17);
        adaptiveTextView.setMaxWidth(this.f16696l);
        adaptiveTextView.setMarqueeRepeatLimit(-1);
        adaptiveTextView.setSingleLine();
        adaptiveTextView.setFocusable(true);
        adaptiveTextView.setFocusableInTouchMode(true);
        adaptiveTextView.setHorizontallyScrolling(true);
        adaptiveTextView.setClickable(true);
        adaptiveTextView.setTextSize(0, this.f16700p);
        adaptiveTextView.setText(bVar.f16711c);
        adaptiveTextView.setTag(bVar.b);
        adaptiveTextView.getPaint().setFakeBoldText(this.f16703s);
        adaptiveTextView.setPadding(getResources().getDimensionPixelSize(R.dimen.di1), 0, getResources().getDimensionPixelSize(R.dimen.di1), 0);
        M.i.n(adaptiveTextView);
        if (str.equals(bVar.b)) {
            n(adaptiveTextView, 0);
            adaptiveTextView.setTextColor(this.f16689c);
            this.f16692h = i10;
            adaptiveTextView.setEnabled(true);
            adaptiveTextView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        } else if (bVar.f16712f) {
            adaptiveTextView.setTextColor(1308622847);
            adaptiveTextView.setEnabled(false);
        } else {
            n(adaptiveTextView, 2);
            adaptiveTextView.setTextColor(this.f16690f);
            adaptiveTextView.setEnabled(true);
        }
        h(adaptiveTextView, bVar, str.equals(bVar.b));
        adaptiveTextView.setOnClickListener(this);
        addView(adaptiveTextView);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) adaptiveTextView.getLayoutParams();
        layoutParams.width = this.f16697m;
        int i11 = this.f16698n;
        layoutParams.height = i11 > 0 ? i11 : -1;
        layoutParams.gravity = 17;
        if (i10 == 0) {
            int i12 = (int) this.f16691g;
            layoutParams.setMargins(i12, i12, 4, i12);
        } else if (i10 == this.f16695k.size() - 1) {
            int i13 = (int) this.f16691g;
            layoutParams.setMargins(0, i13, i13, i13);
        } else {
            int i14 = (int) this.f16691g;
            layoutParams.setMargins(0, i14, 4, i14);
        }
        adaptiveTextView.setLayoutParams(layoutParams);
    }

    public final int c(int i10) {
        ArrayList arrayList = this.f16695k;
        if (arrayList == null || arrayList.size() <= i10 || i10 < 0) {
            return 0;
        }
        int i11 = ((b) this.f16695k.get(i10)).e;
        return i11 == 0 ? this.d : i11;
    }

    public final void f() {
        if (this.f16706w == null) {
            return;
        }
        for (int i10 = 0; i10 < this.f16706w.size(); i10++) {
            if (getChildAt(i10) instanceof ColorImageView) {
                ((ColorImageView) getChildAt(i10)).setImageResource(d(((b) this.f16706w.get(i10)).b));
            }
        }
        p(this.f16706w);
    }

    public final void g(int i10, boolean z4) {
        ArrayList arrayList = this.f16695k;
        if (arrayList == null || arrayList.size() <= i10 || i10 < 0) {
            return;
        }
        h(getChildAt(i10), (b) this.f16695k.get(i10), z4);
    }

    public Paint getBackgroundPaint() {
        return this.f16688a;
    }

    public List<ImageView> getImageList() {
        return this.f16707x;
    }

    @JacocoForceIgnore
    public int getIndicatorCount() {
        return getChildCount();
    }

    @JacocoForceIgnore
    public int getType() {
        return this.f16704t;
    }

    public final void h(View view, b bVar, boolean z4) {
        StringBuilder sb2 = new StringBuilder();
        String str = bVar.f16714h;
        if (str != null) {
            sb2.append(str);
        } else {
            Resources resources = getResources();
            int i10 = bVar.d;
            if (i10 <= 0) {
                i10 = bVar.f16711c;
            }
            sb2.append(resources.getString(i10));
        }
        if (z4) {
            sb2.append(", ");
            sb2.append(getResources().getString(R.string.eu1));
            if (view instanceof AdaptiveTextView) {
                view.announceForAccessibility(sb2);
            }
        }
        view.setContentDescription(sb2.toString());
    }

    public final void i(int i10, int i11) {
        if (getChildAt(i10) instanceof TextView) {
            ((TextView) getChildAt(i10)).setTextColor(i11);
        }
    }

    public final void j(int i10, int i11) {
        if (getChildAt(i10) instanceof TextView) {
            n((TextView) getChildAt(i10), i11);
        } else if (i11 == 0) {
            getChildAt(i10).setSelected(true);
        } else {
            getChildAt(i10).setSelected(false);
        }
    }

    public final void k(com.android.camera.data.data.c cVar, int i10, boolean z4) {
        String componentValue = null;
        this.f16706w = null;
        try {
            this.f16706w = e(cVar.getItems());
            e0.q qVarF = Z.a.f();
            componentValue = cVar.getComponentValue(qVarF.B(qVarF.f21573r));
            ArrayList arrayList = this.f16706w;
            ArrayList arrayList2 = this.f16695k;
            if (arrayList != null && arrayList2 != null && arrayList.size() == arrayList2.size() && arrayList.containsAll(arrayList2) && arrayList2.containsAll(arrayList) && this.f16699o == z4) {
                o(componentValue);
                return;
            }
        } catch (Exception unused) {
        }
        this.f16695k = this.f16706w;
        this.f16699o = z4;
        removeAllViews();
        setTag(Integer.valueOf(i10));
        this.f16693i = -1.0f;
        this.f16705u = -1.0f;
        if (componentValue != null) {
            for (int i11 = 0; i11 < this.f16695k.size(); i11++) {
                b bVar = (b) this.f16695k.get(i11);
                if (this.f16699o) {
                    b(componentValue, i11, bVar);
                } else if (bVar.f16713g) {
                    b(componentValue, i11, bVar);
                } else {
                    ColorImageView colorImageView = new ColorImageView(getContext());
                    colorImageView.setImageResource(d(bVar.b));
                    colorImageView.setTag(bVar.b);
                    colorImageView.setScaleType(ImageView.ScaleType.CENTER);
                    colorImageView.setPadding(getResources().getDimensionPixelSize(R.dimen.dhy), 0, getResources().getDimensionPixelSize(R.dimen.dhy), 0);
                    M.i.n(colorImageView);
                    if (componentValue.equals(bVar.b)) {
                        this.f16692h = i11;
                        this.b.setColor(c(i11));
                        if (c(i11) != this.d) {
                            colorImageView.setSelected(false);
                        } else {
                            colorImageView.setSelected(true);
                        }
                        colorImageView.setEnabled(true);
                    } else if (bVar.f16712f) {
                        colorImageView.setEnabled(false);
                    } else {
                        colorImageView.setEnabled(true);
                    }
                    colorImageView.setFocusable(false);
                    h(colorImageView, bVar, componentValue.equals(bVar.b));
                    colorImageView.setOnClickListener(this);
                    addView(colorImageView);
                    this.f16707x.add(colorImageView);
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) colorImageView.getLayoutParams();
                    e0.q qVarF2 = Z.a.f();
                    if (com.android.camera.module.L.m(qVarF2.B(qVarF2.f21573r))) {
                        layoutParams.width = getResources().getDimensionPixelSize(R.dimen.dln);
                        layoutParams.height = getResources().getDimensionPixelSize(R.dimen.dln);
                        if (i11 == this.f16695k.size() - 1) {
                            layoutParams.setMarginStart(getResources().getDimensionPixelSize(R.dimen.d26));
                            layoutParams.setMarginEnd(getResources().getDimensionPixelSize(R.dimen.bce));
                        } else if (i11 != 0) {
                            layoutParams.setMarginStart(getResources().getDimensionPixelSize(R.dimen.d26));
                        }
                    } else {
                        layoutParams.width = this.f16697m;
                        int dimensionPixelSize = this.f16698n;
                        if (dimensionPixelSize <= 0) {
                            dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dhz);
                        }
                        layoutParams.height = dimensionPixelSize;
                        layoutParams.gravity = 17;
                    }
                    if (i11 == 0) {
                        int i12 = (int) this.f16691g;
                        layoutParams.setMargins(i12, i12, 4, i12);
                    } else if (i11 == this.f16695k.size() - 1) {
                        int i13 = (int) this.f16691g;
                        layoutParams.setMargins(0, i13, i13, i13);
                    } else {
                        int i14 = (int) this.f16691g;
                        layoutParams.setMargins(0, i14, 4, i14);
                    }
                    colorImageView.setLayoutParams(layoutParams);
                }
            }
        }
    }

    public final void l(final int i10, boolean z4) {
        if (this.f16692h != i10) {
            final int left = getChildAt(i10).getLeft();
            final int width = getChildAt(i10).getWidth();
            if (z4) {
                ValueAnimator valueAnimator = this.f16694j;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.f16694j.cancel();
                }
                final float f10 = this.f16693i;
                final float f11 = this.f16705u;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.f16694j = valueAnimatorOfFloat;
                valueAnimatorOfFloat.setDuration(250L);
                this.f16694j.setInterpolator(new Ui.j());
                this.f16694j.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.camera.ui.u0
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        int i11 = TopAlertSlideSwitchButton.f16687V;
                        TopAlertSlideSwitchButton topAlertSlideSwitchButton = this.f17073a;
                        topAlertSlideSwitchButton.getClass();
                        float fFloatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                        float f12 = left;
                        float f13 = f10;
                        topAlertSlideSwitchButton.f16693i = C0542c0.d(f12, f13, fFloatValue, f13);
                        float f14 = width;
                        float f15 = f11;
                        topAlertSlideSwitchButton.f16705u = C0542c0.d(f14, f15, fFloatValue, f15);
                        Paint paint = topAlertSlideSwitchButton.b;
                        ArgbEvaluator argbEvaluator = topAlertSlideSwitchButton.f16701q;
                        Integer numValueOf = Integer.valueOf(topAlertSlideSwitchButton.c(topAlertSlideSwitchButton.f16692h));
                        int i12 = i10;
                        paint.setColor(((Integer) argbEvaluator.evaluate(fFloatValue, numValueOf, Integer.valueOf(topAlertSlideSwitchButton.c(i12)))).intValue());
                        topAlertSlideSwitchButton.i(i12, ((Integer) argbEvaluator.evaluate(fFloatValue, Integer.valueOf(topAlertSlideSwitchButton.f16690f), Integer.valueOf(topAlertSlideSwitchButton.f16689c))).intValue());
                        double d = fFloatValue;
                        if (d > 0.3d) {
                            topAlertSlideSwitchButton.j(i12, 0);
                        }
                        int i13 = topAlertSlideSwitchButton.f16692h;
                        if (i13 != -1) {
                            if (d > 0.5d) {
                                topAlertSlideSwitchButton.j(i13, 2);
                            }
                            topAlertSlideSwitchButton.i(topAlertSlideSwitchButton.f16692h, ((Integer) argbEvaluator.evaluate(fFloatValue, Integer.valueOf(topAlertSlideSwitchButton.f16689c), Integer.valueOf(topAlertSlideSwitchButton.f16690f))).intValue());
                            topAlertSlideSwitchButton.g(topAlertSlideSwitchButton.f16692h, false);
                        }
                        topAlertSlideSwitchButton.invalidate();
                    }
                });
                this.f16694j.addListener(new a(i10));
                this.f16694j.start();
            } else {
                setEnabled(true);
                setIndex(i10);
            }
            InterfaceC3174b interfaceC3174b = this.f16702r;
            if (interfaceC3174b != null) {
                interfaceC3174b.b(((Integer) getTag()).intValue(), (String) getChildAt(i10).getTag());
            }
        }
    }

    public final void o(String str) {
        int i10;
        ArrayList arrayList = this.f16706w;
        if (str != null) {
            i10 = 0;
            while (i10 < arrayList.size()) {
                if (((b) arrayList.get(i10)).b.equals(str)) {
                    break;
                } else {
                    i10++;
                }
            }
            i10 = -1;
        } else {
            i10 = -1;
        }
        ValueAnimator valueAnimator = this.f16694j;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            if (i10 != this.f16692h) {
                setIndex(i10);
            } else {
                for (int i11 = 0; i11 < this.f16706w.size(); i11++) {
                    View childAt = getChildAt(i11);
                    if (childAt instanceof TextView) {
                        TextView textView = (TextView) childAt;
                        if (i11 == i10) {
                            n(textView, 0);
                        } else {
                            n(textView, 2);
                        }
                    }
                }
            }
        }
        p(this.f16706w);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (isEnabled()) {
            InterfaceC3174b interfaceC3174b = this.f16702r;
            if (interfaceC3174b == null || interfaceC3174b.s()) {
                int i10 = 0;
                while (true) {
                    if (i10 >= getChildCount()) {
                        i10 = 0;
                        break;
                    }
                    if (!view.getTag().equals(getChildAt(i10).getTag())) {
                        i10++;
                    } else if (i10 != this.f16692h) {
                        String str = (String) view.getTag();
                        str.getClass();
                        switch (str) {
                            case "bin":
                                G4.a.f("attr_document_mode", "bin", "click", "none");
                                break;
                            case "raw":
                                G4.a.f("attr_document_mode", "raw", "click", "none");
                                break;
                            case "color":
                                G4.a.f("attr_document_mode", "color", "click", "none");
                                break;
                        }
                    } else {
                        if (C0628t2.f402f.d) {
                            view.sendAccessibilityEvent(32768);
                            return;
                        }
                        return;
                    }
                }
                setEnabled(false);
                l(i10, true);
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f16693i == -1.0f) {
            this.f16693i = getChildAt(this.f16692h).getLeft();
        }
        if (this.f16705u == -1.0f) {
            this.f16705u = getChildAt(this.f16692h).getWidth();
        }
        float dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R.dimen.cbn);
        canvas.drawRoundRect(dimensionPixelOffset, dimensionPixelOffset, getWidth() - dimensionPixelOffset, getHeight() - dimensionPixelOffset, MiThemeCompat.getImpl().getOperationTopAlert().getParentBgCorner(getContext(), this.f16708y, getHeight()), MiThemeCompat.getImpl().getOperationTopAlert().getParentBgCorner(getContext(), this.f16708y, getHeight()), this.f16688a);
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            if (i10 == this.f16692h) {
                float dimensionPixelOffset2 = getContext().getResources().getDimensionPixelOffset(R.dimen.bft);
                canvas.drawRoundRect(this.f16693i + dimensionPixelOffset2, getChildAt(i10).getTop() + dimensionPixelOffset2, (this.f16693i + this.f16705u) - dimensionPixelOffset2, getChildAt(i10).getBottom() - dimensionPixelOffset2, MiThemeCompat.getImpl().getOperationTopAlert().getChildBgCorner(getContext(), this.f16708y, getHeight()), MiThemeCompat.getImpl().getOperationTopAlert().getChildBgCorner(getContext(), this.f16708y, getHeight()), this.b);
            }
        }
        super.onDraw(canvas);
    }

    public final void p(ArrayList arrayList) {
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            View childAt = getChildAt(i10);
            if (((b) arrayList.get(i10)).f16712f) {
                childAt.setEnabled(false);
                m(1308622847, childAt);
            } else if (this.f16692h == i10) {
                childAt.setEnabled(true);
                m(this.f16689c, childAt);
            } else {
                childAt.setEnabled(true);
                m(this.f16690f, childAt);
            }
            if (c(i10) != this.d) {
                m(this.f16690f, childAt);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        this.e = i10;
        this.f16688a.setColor(i10);
        invalidate();
    }

    public void setChildHeight(int i10) {
        this.f16698n = i10;
    }

    public void setChildWidth(int i10) {
        this.f16697m = i10;
    }

    public void setIndicatorColor(int i10) {
        this.d = i10;
        this.b.setColor(i10);
        invalidate();
    }

    public void setMaxTextWidth(int i10) {
        this.f16696l = i10;
    }

    public void setNormalColor(int i10) {
        this.f16690f = i10;
        invalidate();
    }

    public void setSelectColor(int i10) {
        this.f16689c = i10;
        invalidate();
    }

    public void setSemicircleRectStyle(boolean z4) {
        this.f16708y = z4;
    }

    public void setSlideSwitchListener(InterfaceC3174b interfaceC3174b) {
        this.f16702r = interfaceC3174b;
    }

    public void setType(int i10) {
        this.f16704t = i10;
    }

    public void setmChildMargin(int i10) {
        this.f16691g = i10;
    }
}
