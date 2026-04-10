package miuix.appcompat.internal.view.menu.action;

import Ih.f;
import Ih.k;
import Ui.g;
import Zh.h;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import ii.C2781b;
import java.lang.reflect.Method;
import miuix.appcompat.internal.app.widget.ActionBarOverlayLayout;
import miuix.appcompat.internal.app.widget.ActionBarOverlayLayout.c;
import miuix.appcompat.internal.view.menu.action.b;
import oh.C3113a;
import zh.C3794a;

/* JADX INFO: loaded from: classes6.dex */
public class PhoneActionMenuView extends miuix.appcompat.internal.view.menu.action.b {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final int[] f25305W = {R.attr.background, C3113a.c.expandBackground, C3113a.c.splitActionBarOverlayHeight};

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f25306V;
    public final Context e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C3794a f25307f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f25308g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C3794a f25309h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b f25310i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a f25311j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Drawable f25312k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f25313l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f25314m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f25315n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Rect f25316o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f25317p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f25318q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f25319r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f25320s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f25321t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f25322u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f25323w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f25324x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f25325y;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f25326a;
        public static final a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f25327c;
        public static final a d;
        public static final /* synthetic */ a[] e;

        static {
            a aVar = new a("Collapsed", 0);
            f25326a = aVar;
            a aVar2 = new a("Expanding", 1);
            b = aVar2;
            a aVar3 = new a("Expanded", 2);
            f25327c = aVar3;
            a aVar4 = new a("Collapsing", 3);
            d = aVar4;
            e = new a[]{aVar, aVar2, aVar3, aVar4};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) e.clone();
        }
    }

    public class b implements Animator.AnimatorListener, View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public AnimatorSet f25328a;
        public AnimatorSet b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ActionBarOverlayLayout f25329c;

        public b() {
        }

        public final void a(ActionBarOverlayLayout actionBarOverlayLayout) {
            this.f25329c = actionBarOverlayLayout;
            if (this.f25328a == null) {
                AnimatorSet animatorSet = new AnimatorSet();
                PhoneActionMenuView phoneActionMenuView = PhoneActionMenuView.this;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(phoneActionMenuView, "Value", 1.0f, 0.0f);
                actionBarOverlayLayout.getClass();
                animatorSet.playTogether(objectAnimatorOfFloat, actionBarOverlayLayout.new c(this).f24992a);
                animatorSet.setDuration(phoneActionMenuView.getResources().getInteger(R.integer.config_shortAnimTime));
                animatorSet.setInterpolator(new g());
                animatorSet.addListener(this);
                this.f25328a = animatorSet;
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(ObjectAnimator.ofFloat(phoneActionMenuView, "Value", 0.0f, 1.0f), actionBarOverlayLayout.new c(null).b);
                animatorSet2.setDuration(phoneActionMenuView.getResources().getInteger(R.integer.config_shortAnimTime));
                animatorSet2.setInterpolator(new g());
                animatorSet2.addListener(this);
                this.b = animatorSet2;
            }
        }

        public final void b() {
            try {
                Method declaredMethod = Class.forName("android.animation.AnimatorSet").getDeclaredMethod("reverse", null);
                if (this.f25328a.isRunning()) {
                    declaredMethod.invoke(this.f25328a, null);
                }
                if (this.b.isRunning()) {
                    declaredMethod.invoke(this.b, null);
                }
            } catch (Exception e) {
                Log.e("PhoneActionMenuView", "reverse: ", e);
            }
        }

        public final void c(boolean z4) {
            if (z4) {
                this.f25329c.getContentView().setImportantForAccessibility(0);
            } else {
                this.f25329c.getContentView().setImportantForAccessibility(4);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            PhoneActionMenuView phoneActionMenuView = PhoneActionMenuView.this;
            a aVar = phoneActionMenuView.f25311j;
            if (aVar == a.b || aVar == a.f25327c) {
                phoneActionMenuView.setValue(0.0f);
                c(false);
            } else if (aVar == a.d || aVar == a.f25326a) {
                phoneActionMenuView.setValue(1.0f);
                c(true);
            }
            phoneActionMenuView.postInvalidateOnAnimation();
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            PhoneActionMenuView phoneActionMenuView = PhoneActionMenuView.this;
            C3794a c3794a = phoneActionMenuView.f25307f;
            if (c3794a != null) {
                if (c3794a.getTranslationY() == 0.0f) {
                    phoneActionMenuView.f25311j = a.f25327c;
                    c(false);
                } else if (phoneActionMenuView.f25307f.getTranslationY() == phoneActionMenuView.getMeasuredHeight()) {
                    phoneActionMenuView.f25311j = a.f25326a;
                    c(true);
                    phoneActionMenuView.f25308g.setBackground(phoneActionMenuView.f25313l);
                }
            }
            phoneActionMenuView.postInvalidateOnAnimation();
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PhoneActionMenuView phoneActionMenuView = PhoneActionMenuView.this;
            if (phoneActionMenuView.f25311j == a.f25327c) {
                phoneActionMenuView.getPresenter().n(true);
            }
        }
    }

    public PhoneActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25311j = a.f25326a;
        this.f25318q = 0;
        this.f25319r = 0;
        this.f25320s = 0;
        this.f25321t = 0;
        this.f25322u = 0;
        this.f25323w = 0;
        this.f25324x = 0;
        this.f25306V = 0;
        super.setBackground(null);
        this.e = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f25305W);
        this.f25313l = typedArrayObtainStyledAttributes.getDrawable(0);
        this.f25312k = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f25317p = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        typedArrayObtainStyledAttributes.recycle();
        o();
        View view = new View(context);
        this.f25308g = view;
        addView(view);
        setChildrenDrawingOrderEnabled(true);
        this.f25325y = C2781b.a();
        s(context);
    }

    private int getActionMenuItemCount() {
        int childCount = getChildCount();
        if (indexOfChild(this.f25307f) != -1) {
            childCount--;
        }
        return indexOfChild(this.f25308g) != -1 ? childCount - 1 : childCount;
    }

    private b getOverflowMenuViewAnimator() {
        if (this.f25310i == null) {
            this.f25310i = new b();
        }
        return this.f25310i;
    }

    @Override // miuix.appcompat.internal.view.menu.action.b, miuix.appcompat.internal.view.menu.i
    public final boolean b(int i10) {
        b.a aVar;
        View childAt = getChildAt(i10);
        if (q(childAt) || ((aVar = (b.a) childAt.getLayoutParams()) != null && aVar.f25390a)) {
            return false;
        }
        super.b(i10);
        return true;
    }

    @Override // miuix.appcompat.internal.view.menu.action.b, miuix.appcompat.internal.view.menu.i
    public final boolean d() {
        View childAt = getChildAt(0);
        View view = this.f25308g;
        return childAt == view || getChildAt(1) == view;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i10, int i11) {
        int iIndexOfChild = indexOfChild(this.f25307f);
        int iIndexOfChild2 = indexOfChild(this.f25308g);
        if (i11 == 0) {
            if (iIndexOfChild != -1) {
                return iIndexOfChild;
            }
            if (iIndexOfChild2 != -1) {
                return iIndexOfChild2;
            }
        } else if (i11 == 1 && iIndexOfChild != -1 && iIndexOfChild2 != -1) {
            return iIndexOfChild2;
        }
        int i12 = 0;
        while (i12 < i10) {
            if (i12 != iIndexOfChild && i12 != iIndexOfChild2) {
                int i13 = i12 < iIndexOfChild ? i12 + 1 : i12;
                if (i12 < iIndexOfChild2) {
                    i13++;
                }
                if (i13 == i11) {
                    return i12;
                }
            }
            i12++;
        }
        return super.getChildDrawingOrder(i10, i11);
    }

    @Override // miuix.appcompat.internal.view.menu.action.b
    public int getCollapsedHeight() {
        int i10 = this.f25315n;
        if (i10 == 0) {
            return 0;
        }
        return (i10 + this.f25316o.top) - this.f25317p;
    }

    @Override // miuix.appcompat.internal.view.menu.action.b
    @Nullable
    public /* bridge */ /* synthetic */ f getCurrentMaterial() {
        return null;
    }

    @Override // miuix.appcompat.internal.view.menu.action.b
    @Nullable
    public /* bridge */ /* synthetic */ Ih.g getMaterial() {
        return null;
    }

    @Override // miuix.view.b
    public final void i(boolean z4) {
    }

    @Override // miuix.appcompat.internal.view.menu.action.b
    public final void l(int i10, float f10, boolean z4, boolean z7) {
        setAlpha(miuix.appcompat.internal.view.menu.action.b.f(f10, z4, z7));
        float fG = g(f10, z4, z7);
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (!q(childAt)) {
                childAt.setTranslationY(fG);
            }
        }
    }

    public final void o() {
        if (this.f25316o == null) {
            this.f25316o = new Rect();
        }
        Drawable drawable = this.f25307f == null ? this.f25313l : this.f25312k;
        if (drawable == null) {
            this.f25316o.setEmpty();
        } else {
            drawable.getPadding(this.f25316o);
        }
    }

    @Override // miuix.appcompat.internal.view.menu.action.b, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        s(this.e);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        int i14;
        int i15 = i12 - i10;
        int i16 = i13 - i11;
        C3794a c3794a = this.f25307f;
        if (c3794a != null) {
            int measuredHeight = c3794a.getMeasuredHeight();
            h.e(this, this.f25307f, 0, 0, i15, measuredHeight);
            i14 = measuredHeight - this.f25316o.top;
        } else {
            i14 = 0;
        }
        h.e(this, this.f25308g, 0, i14, i15, i16);
        int childCount = getChildCount();
        int measuredWidth = (i15 - this.f25314m) >> 1;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (!q(childAt)) {
                h.e(this, childAt, measuredWidth, i14, childAt.getMeasuredWidth() + measuredWidth, i16);
                measuredWidth = childAt.getMeasuredWidth() + this.f25324x + measuredWidth;
            }
        }
    }

    @Override // miuix.appcompat.internal.view.menu.action.b, android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        int childCount = getChildCount();
        int actionMenuItemCount = getActionMenuItemCount();
        this.f25306V = actionMenuItemCount;
        if (childCount == 0 || actionMenuItemCount == 0) {
            this.f25315n = 0;
            setMeasuredDimension(0, 0);
            return;
        }
        int size = View.MeasureSpec.getSize(i10);
        this.f25318q = Math.min(size / this.f25306V, this.f25318q);
        Context context = getContext();
        int i12 = this.f25325y;
        if (i12 == 3) {
            this.f25324x = this.f25320s;
        } else if (i12 == 2) {
            int i13 = (int) ((size * 1.0f) / context.getResources().getDisplayMetrics().density);
            if (i13 >= 700 && i13 < 740) {
                this.f25324x = this.f25321t;
            } else if (i13 >= 740 && i13 < 1000) {
                this.f25324x = this.f25322u;
            } else if (i13 >= 1000) {
                this.f25324x = this.f25323w;
            } else {
                this.f25324x = this.f25320s;
            }
        } else {
            this.f25324x = this.f25319r;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f25318q, Integer.MIN_VALUE);
        int iMin = 0;
        int measuredHeight = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (!q(childAt)) {
                measureChildWithMargins(childAt, iMakeMeasureSpec, 0, i11, 0);
                iMin += Math.min(childAt.getMeasuredWidth(), this.f25318q);
                measuredHeight = Math.max(measuredHeight, childAt.getMeasuredHeight());
            }
        }
        int i15 = this.f25324x;
        int i16 = this.f25306V - 1;
        if ((i15 * i16) + iMin > size) {
            this.f25324x = 0;
        }
        int i17 = (i16 * this.f25324x) + iMin;
        this.f25314m = i17;
        this.f25315n = measuredHeight;
        C3794a c3794a = this.f25307f;
        a aVar = a.f25326a;
        if (c3794a != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) c3794a.getLayoutParams();
            marginLayoutParams.topMargin = k.g(this.e);
            marginLayoutParams.bottomMargin = this.f25315n;
            measureChildWithMargins(this.f25307f, i10, 0, i11, 0);
            Math.max(i17, this.f25307f.getMeasuredWidth());
            measuredHeight += this.f25307f.getMeasuredHeight();
            a aVar2 = this.f25311j;
            if (aVar2 == a.f25327c) {
                this.f25307f.setTranslationY(0.0f);
            } else if (aVar2 == aVar) {
                this.f25307f.setTranslationY(measuredHeight);
            }
        }
        if (this.f25307f == null) {
            measuredHeight += this.f25316o.top;
        }
        this.f25308g.setBackground(this.f25311j == aVar ? this.f25313l : this.f25312k);
        setMeasuredDimension(size, measuredHeight);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float y10 = motionEvent.getY();
        C3794a c3794a = this.f25307f;
        return y10 > (c3794a == null ? 0.0f : c3794a.getTranslationY()) || super.onTouchEvent(motionEvent);
    }

    public final void p(ActionBarOverlayLayout actionBarOverlayLayout) {
        a aVar = this.f25311j;
        a aVar2 = a.d;
        if (aVar == aVar2 || aVar == a.f25326a) {
            return;
        }
        b overflowMenuViewAnimator = getOverflowMenuViewAnimator();
        if (aVar != a.f25327c) {
            if (aVar == a.b) {
                overflowMenuViewAnimator.b();
            }
        } else {
            this.f25311j = aVar2;
            overflowMenuViewAnimator.a(actionBarOverlayLayout);
            overflowMenuViewAnimator.b.cancel();
            overflowMenuViewAnimator.f25328a.cancel();
            overflowMenuViewAnimator.b.start();
        }
    }

    public final boolean q(View view) {
        return view == this.f25307f || view == this.f25308g;
    }

    public final boolean r(ActionBarOverlayLayout actionBarOverlayLayout) {
        a aVar = this.f25311j;
        a aVar2 = a.b;
        if (aVar == aVar2 || aVar == a.f25327c || this.f25307f == null) {
            return false;
        }
        this.f25308g.setBackground(this.f25312k);
        b overflowMenuViewAnimator = getOverflowMenuViewAnimator();
        if (aVar == a.f25326a) {
            this.f25311j = aVar2;
            overflowMenuViewAnimator.a(actionBarOverlayLayout);
            overflowMenuViewAnimator.b.cancel();
            overflowMenuViewAnimator.f25328a.cancel();
            overflowMenuViewAnimator.f25328a.start();
        } else if (aVar == a.d) {
            overflowMenuViewAnimator.b();
        }
        postInvalidateOnAnimation();
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
        return true;
    }

    public final void s(Context context) {
        this.f25318q = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_action_button_max_width);
        this.f25319r = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_action_button_gap);
        if (this.f25325y != 1) {
            this.f25320s = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_action_button_gap_tiny_wide);
            this.f25321t = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_action_button_gap_small_wide);
            this.f25322u = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_action_button_gap_normal_wide);
            this.f25323w = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_action_button_gap_big_wide);
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (this.f25313l != drawable) {
            this.f25313l = drawable;
            o();
        }
    }

    @Override // miuix.appcompat.internal.view.menu.action.b
    public void setEnableBlur(boolean z4) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // miuix.appcompat.internal.view.menu.action.b
    public /* bridge */ /* synthetic */ void setMaterial(@Nullable f fVar) {
    }

    public void setOverflowMenuView(View view) {
        C3794a c3794a = this.f25309h;
        if (((c3794a == null || c3794a.getChildCount() <= 1) ? null : this.f25309h.getChildAt(1)) != view) {
            C3794a c3794a2 = this.f25307f;
            if (c3794a2 != null) {
                if (c3794a2.getAnimation() != null) {
                    this.f25307f.clearAnimation();
                }
                C3794a c3794a3 = this.f25309h;
                if (c3794a3 != null) {
                    c3794a3.removeAllViews();
                    removeView(this.f25309h);
                    this.f25309h = null;
                }
            }
            if (view != null) {
                if (this.f25309h == null) {
                    this.f25309h = new C3794a(this.e, null);
                }
                this.f25309h.addView(view);
                addView(this.f25309h);
            }
            this.f25307f = this.f25309h;
            o();
        }
    }

    @Override // miuix.appcompat.internal.view.menu.action.b
    public void setSupportBlur(boolean z4) {
    }

    public void setValue(float f10) {
        C3794a c3794a = this.f25307f;
        if (c3794a == null) {
            return;
        }
        c3794a.setTranslationY(f10 * getMeasuredHeight());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // miuix.appcompat.internal.view.menu.action.b
    public /* bridge */ /* synthetic */ void setMaterial(@Nullable Ih.g gVar) {
    }
}
