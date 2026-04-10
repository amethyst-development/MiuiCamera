package miuix.popupwidget.internal.widget;

import A3.H2;
import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import dc.RunnableC2236a;
import qi.C3197a;
import qi.C3198b;
import qi.g;
import qi.h;
import ui.C3433a;

/* JADX INFO: loaded from: classes6.dex */
public class ArrowPopupView extends FrameLayout implements View.OnTouchListener {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final /* synthetic */ int f26125s0 = 0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public C3433a f26126V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public View.OnTouchListener f26127W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f26128a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final Rect f26129a0;
    public AppCompatImageView b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public AnimationSet f26130b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public FrameLayout f26131c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f26132c0;
    public ArrowPopupContentWrapper d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final int f26133d0;
    public LinearLayout e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f26134e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AppCompatTextView f26135f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f26136f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AppCompatButton f26137g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f26138g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AppCompatButton f26139h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f26140h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f26141i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final int f26142i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f26143j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final int f26144j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f26145k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final a f26146k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Drawable f26147l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final b f26148l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Drawable f26149m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f26150m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Drawable f26151n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f26152n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Drawable f26153o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final RunnableC2236a f26154o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Drawable f26155p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final c f26156p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Drawable f26157q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f26158q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Drawable f26159r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public boolean f26160r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Drawable f26161s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Drawable f26162t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Drawable f26163u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Drawable f26164w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Drawable f26165x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Drawable f26166y;

    public class a implements Animation.AnimationListener {
        public a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            ArrowPopupView.this.f26130b0 = null;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
        }
    }

    public class b implements Animation.AnimationListener {
        public b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            ArrowPopupView arrowPopupView = ArrowPopupView.this;
            arrowPopupView.getClass();
            arrowPopupView.f26130b0 = null;
            arrowPopupView.f26126V.dismiss();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
        }
    }

    public class c implements View.OnLayoutChangeListener {
        public c() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            ArrowPopupView arrowPopupView = ArrowPopupView.this;
            if (!arrowPopupView.f26152n0 || view == null) {
                return;
            }
            view.post(arrowPopupView.f26154o0);
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f26170a;

        public d(View view) {
            this.f26170a = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            View view = this.f26170a;
            view.requestLayout();
            view.invalidate();
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ArrowPopupView.this.f26126V.a();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ArrowPopupView(Context context, AttributeSet attributeSet) {
        int i10 = C3197a.arrowPopupViewStyle;
        super(context, attributeSet, i10);
        this.f26129a0 = new Rect();
        new RectF();
        this.f26132c0 = 2;
        this.f26146k0 = new a();
        this.f26148l0 = new b();
        this.f26150m0 = true;
        this.f26152n0 = false;
        this.f26154o0 = new RunnableC2236a(this, 7);
        this.f26156p0 = new c();
        this.f26158q0 = 0;
        this.f26160r0 = true;
        setForceDarkAllowed(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.ArrowPopupView, i10, g.Widget_ArrowPopupView_DayNight);
        this.f26144j0 = typedArrayObtainStyledAttributes.getColor(h.ArrowPopupView_arrowBackgroundColor, getResources().getColor(C3198b.miuix_appcompat_arrow_popup_background_color));
        this.f26147l = typedArrayObtainStyledAttributes.getDrawable(h.ArrowPopupView_contentBackground);
        this.f26149m = typedArrayObtainStyledAttributes.getDrawable(h.ArrowPopupView_backgroundLeft);
        this.f26151n = typedArrayObtainStyledAttributes.getDrawable(h.ArrowPopupView_backgroundRight);
        this.f26153o = typedArrayObtainStyledAttributes.getDrawable(h.ArrowPopupView_titleBackground);
        this.f26155p = typedArrayObtainStyledAttributes.getDrawable(h.ArrowPopupView_topArrow);
        this.f26157q = typedArrayObtainStyledAttributes.getDrawable(h.ArrowPopupView_topArrowWithTitle);
        this.f26159r = typedArrayObtainStyledAttributes.getDrawable(h.ArrowPopupView_bottomArrow);
        this.f26161s = typedArrayObtainStyledAttributes.getDrawable(h.ArrowPopupView_rightArrow);
        this.f26162t = typedArrayObtainStyledAttributes.getDrawable(h.ArrowPopupView_leftArrow);
        this.f26163u = typedArrayObtainStyledAttributes.getDrawable(h.ArrowPopupView_topLeftArrow);
        this.f26164w = typedArrayObtainStyledAttributes.getDrawable(h.ArrowPopupView_topRightArrow);
        this.f26166y = typedArrayObtainStyledAttributes.getDrawable(h.ArrowPopupView_bottomRightArrow);
        this.f26165x = typedArrayObtainStyledAttributes.getDrawable(h.ArrowPopupView_bottomLeftArrow);
        this.f26142i0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(h.ArrowPopupView_android_elevation, getResources().getDimensionPixelSize(qi.c.miuix_appcompat_arrow_popup_window_elevation));
        typedArrayObtainStyledAttributes.recycle();
        this.f26133d0 = context.getResources().getDimensionPixelOffset(qi.c.miuix_appcompat_arrow_popup_window_min_border);
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0354  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14 = this.f26132c0;
        int i15 = (i14 == 1 || (i14 == 2 && getLayoutDirection() == 1)) ? -this.f26143j : this.f26143j;
        if (e(8) || e(16)) {
            int width = this.f26128a.getWidth();
            int height = this.f26128a.getHeight();
            int width2 = getWidth();
            int height2 = getHeight();
            int iMax = Math.max(this.d.getMeasuredWidth(), this.d.getMinimumWidth());
            int iMax2 = Math.max(this.d.getMeasuredHeight(), this.d.getMinimumHeight());
            float f10 = getResources().getDisplayMetrics().density;
            int iD = d(this.f26158q0);
            int iC = c();
            int[] iArr = new int[2];
            this.f26128a.getLocationOnScreen(iArr);
            int i16 = iArr[0];
            int i17 = iArr[1];
            getLocationOnScreen(iArr);
            this.f26138g0 = (((width - iD) / 2) + i16) - iArr[0];
            this.f26136f0 = getTop() + this.f26145k;
            if (e(16)) {
                this.f26136f0 = (this.d.getPaddingBottom() - iC) + ((i17 - iArr[1]) - iMax2) + this.f26136f0;
            } else if (e(8)) {
                this.f26136f0 = (((i17 + height) - iArr[1]) - this.d.getPaddingTop()) + iC + this.f26136f0;
            }
            int i18 = iMax / 2;
            int i19 = iMax - i18;
            int i20 = this.f26132c0;
            boolean z4 = i20 == 1 || (i20 == 2 && getLayoutDirection() == 1);
            boolean z7 = (!z4 && this.f26158q0 == 9) || (!z4 && this.f26158q0 == 18) || ((z4 && this.f26158q0 == 10) || (z4 && this.f26158q0 == 17));
            if ((z4 || this.f26158q0 != 10) && ((z4 || this.f26158q0 != 17) && !((z4 && this.f26158q0 == 9) || (z4 && this.f26158q0 == 18)))) {
                if (z7) {
                    int iMax3 = (int) Math.max(((((width / 2) + i16) - (f10 * 28.0f)) - this.d.getPaddingStart()) - iArr[0], 0.0f);
                    this.f26134e0 = iMax3;
                    int i21 = iMax3 + iMax;
                    if (i21 > width2) {
                        this.f26134e0 = (width2 - i21) + iMax3;
                    }
                    this.f26134e0 = Math.max(this.f26134e0, 0);
                    i10 = 0;
                } else {
                    int i22 = ((width / 2) + i16) - iArr[0];
                    this.f26134e0 = i22;
                    int i23 = width2 - i22;
                    if (i22 >= i18 && i23 >= i19) {
                        this.f26134e0 = i22 - i18;
                    } else if (i23 < i19) {
                        this.f26134e0 = width2 - iMax;
                    } else if (i22 < i18) {
                        i10 = 0;
                        this.f26134e0 = 0;
                    }
                }
                i11 = this.f26134e0 + i15;
                this.f26134e0 = i11;
                i12 = this.f26138g0 + i15;
                this.f26138g0 = i12;
                if (i12 >= 0) {
                    this.f26138g0 = i10;
                } else {
                    int i24 = i12 + iD;
                    if (i24 > width2) {
                        this.f26138g0 = i12 - (i24 - width2);
                    }
                }
                if (i11 + iMax > width2) {
                    this.f26134e0 = width2 - iMax;
                }
                this.d.setArrowMode(this.f26158q0);
                this.d.setRtlMode(this.f26132c0);
                i13 = this.f26158q0;
                if (i13 != 8 || i13 == 16) {
                    this.d.setArrowHorizonOffset((((iD / 2.0f) + this.f26138g0) - this.f26134e0) - (iMax / 2.0f));
                }
                this.d.layout(Math.max(this.f26134e0, 0), Math.max(this.f26136f0, 0), Math.min(this.f26134e0 + iMax, width2), Math.min(Math.max(this.f26136f0, 0) + iMax2, height2));
            } else {
                this.f26134e0 = (int) Math.max((((f10 * 28.0f) + (((width / 2) + i16) - iMax)) + this.d.getPaddingEnd()) - iArr[0], 0.0f);
            }
            i10 = 0;
            i11 = this.f26134e0 + i15;
            this.f26134e0 = i11;
            i12 = this.f26138g0 + i15;
            this.f26138g0 = i12;
            if (i12 >= 0) {
            }
            if (i11 + iMax > width2) {
            }
            this.d.setArrowMode(this.f26158q0);
            this.d.setRtlMode(this.f26132c0);
            i13 = this.f26158q0;
            if (i13 != 8) {
                this.d.setArrowHorizonOffset((((iD / 2.0f) + this.f26138g0) - this.f26134e0) - (iMax / 2.0f));
                this.d.layout(Math.max(this.f26134e0, 0), Math.max(this.f26136f0, 0), Math.min(this.f26134e0 + iMax, width2), Math.min(Math.max(this.f26136f0, 0) + iMax2, height2));
            }
        } else {
            int[] iArr2 = new int[2];
            this.f26128a.getLocationOnScreen(iArr2);
            int i25 = iArr2[0];
            int i26 = iArr2[1];
            getLocationOnScreen(iArr2);
            int width3 = this.f26128a.getWidth();
            int height3 = this.f26128a.getHeight();
            int width4 = getWidth();
            int height4 = getHeight();
            int iMax4 = Math.max(this.d.getMeasuredWidth(), this.d.getMinimumWidth());
            int iMax5 = Math.max(this.d.getMeasuredHeight(), this.d.getMinimumHeight());
            int iD2 = d(this.f26158q0);
            int iC2 = c();
            int i27 = iArr2[1];
            int i28 = ((height3 / 2) + i26) - i27;
            this.f26136f0 = i28;
            int i29 = height4 - i28;
            this.f26140h0 = ((this.d.getPaddingTop() - this.d.getPaddingBottom()) / 2) + ((((height3 - iC2) / 2) + i26) - i27);
            int i30 = iMax5 / 2;
            int i31 = iMax5 - i30;
            this.f26134e0 = getLeft() + i15;
            if (e(64)) {
                int i32 = this.f26132c0;
                if (i32 == 1 || (i32 == 2 && getLayoutDirection() == 1)) {
                    this.f26134e0 = ((((i25 + width3) - this.d.getPaddingLeft()) + iD2) - iArr2[0]) + this.f26134e0;
                    this.d.getPaddingLeft();
                } else {
                    this.f26134e0 = (((this.d.getPaddingRight() + (i25 - iMax4)) - iD2) - iArr2[0]) + this.f26134e0;
                }
            } else if (e(32)) {
                int i33 = this.f26132c0;
                if (i33 == 1 || (i33 == 2 && getLayoutDirection() == 1)) {
                    this.f26134e0 = (((this.d.getPaddingRight() + (i25 - iMax4)) - iD2) - iArr2[0]) + 1 + this.f26134e0;
                } else {
                    this.f26134e0 = ((((i25 + width3) - this.d.getPaddingLeft()) + iD2) - iArr2[0]) + this.f26134e0;
                    this.d.getPaddingLeft();
                }
            }
            int i34 = this.f26136f0;
            if (i34 >= i30 && i29 >= i31) {
                this.f26136f0 = (i34 - i30) + this.f26145k;
            } else if (i29 < i31) {
                this.f26136f0 = (height4 - iMax5) + this.f26145k;
            } else if (i34 < i30) {
                this.f26136f0 = this.f26145k;
            }
            int i35 = this.f26140h0 + this.f26145k;
            this.f26140h0 = i35;
            if (i35 < 0) {
                this.f26140h0 = 0;
            } else {
                int i36 = i35 + iC2;
                if (i36 > height4) {
                    this.f26140h0 = i35 - (i36 - height4);
                }
            }
            this.d.setArrowMode(this.f26158q0);
            this.d.setRtlMode(this.f26132c0);
            int i37 = this.f26158q0;
            if (i37 == 32 || i37 == 64) {
                this.d.setArrowVerticalOffset((((iC2 / 2.0f) + this.f26140h0) - this.f26136f0) - (iMax5 / 2.0f));
            }
            this.d.layout(Math.max(this.f26134e0, 0), Math.max(this.f26136f0, 0), Math.min(this.f26134e0 + iMax4, width4), Math.min(this.f26136f0 + iMax5, height4));
        }
        View contentView = getContentView();
        if (contentView != null) {
            ViewGroup.LayoutParams layoutParams = contentView.getLayoutParams();
            if (contentView.getMeasuredHeight() > this.d.getHeight() - this.e.getHeight()) {
                layoutParams.height = this.d.getHeight() - this.e.getHeight();
                contentView.setLayoutParams(layoutParams);
            } else if (contentView.getMeasuredWidth() > this.d.getWidth()) {
                layoutParams.width = this.d.getWidth();
                contentView.setLayoutParams(layoutParams);
            }
            if (layoutParams.height <= 0 || layoutParams.width <= 0) {
                Log.w("ArrowPopupView", "Invalid LayoutPrams of content view, please check the anchor view");
            }
        }
    }

    public final void b(float[] fArr) {
        float right;
        float bottom;
        int height;
        float f10;
        float f11;
        float f12;
        int top;
        int top2 = this.b.getTop();
        int bottom2 = this.b.getBottom();
        int left = this.b.getLeft();
        int right2 = this.b.getRight();
        int i10 = this.f26132c0;
        boolean z4 = i10 == 1 || (i10 == 2 && getLayoutDirection() == 1);
        int i11 = this.f26158q0;
        if (i11 == 32) {
            ArrowPopupContentWrapper arrowPopupContentWrapper = this.d;
            right = z4 ? arrowPopupContentWrapper.getRight() : arrowPopupContentWrapper.getLeft();
            bottom = this.d.getBottom();
            height = this.d.getHeight();
        } else {
            if (i11 != 64) {
                switch (i11) {
                    case 8:
                        right = this.d.getRight() - (this.d.getWidth() / 2.0f);
                        top = this.d.getTop();
                        f10 = top;
                        float f13 = right;
                        f11 = f10;
                        f12 = f13;
                        break;
                    case 9:
                        ArrowPopupContentWrapper arrowPopupContentWrapper2 = this.d;
                        right = z4 ? arrowPopupContentWrapper2.getRight() : arrowPopupContentWrapper2.getLeft();
                        top = this.d.getTop();
                        f10 = top;
                        float f132 = right;
                        f11 = f10;
                        f12 = f132;
                        break;
                    case 10:
                        ArrowPopupContentWrapper arrowPopupContentWrapper3 = this.d;
                        right = z4 ? arrowPopupContentWrapper3.getLeft() : arrowPopupContentWrapper3.getRight();
                        top = this.d.getTop();
                        f10 = top;
                        float f1322 = right;
                        f11 = f10;
                        f12 = f1322;
                        break;
                    default:
                        switch (i11) {
                            case 16:
                                right = this.d.getRight() - (this.d.getWidth() / 2.0f);
                                top = this.d.getBottom();
                                f10 = top;
                                float f13222 = right;
                                f11 = f10;
                                f12 = f13222;
                                break;
                            case 17:
                                ArrowPopupContentWrapper arrowPopupContentWrapper4 = this.d;
                                right = z4 ? arrowPopupContentWrapper4.getLeft() : arrowPopupContentWrapper4.getRight();
                                top = this.d.getBottom();
                                f10 = top;
                                float f132222 = right;
                                f11 = f10;
                                f12 = f132222;
                                break;
                            case 18:
                                ArrowPopupContentWrapper arrowPopupContentWrapper5 = this.d;
                                right = z4 ? arrowPopupContentWrapper5.getRight() : arrowPopupContentWrapper5.getLeft();
                                top = this.d.getBottom();
                                f10 = top;
                                float f1322222 = right;
                                f11 = f10;
                                f12 = f1322222;
                                break;
                            default:
                                f12 = (right2 + left) / 2;
                                f11 = (bottom2 + top2) / 2;
                                break;
                        }
                        break;
                }
                fArr[0] = f12;
                fArr[1] = f11;
            }
            ArrowPopupContentWrapper arrowPopupContentWrapper6 = this.d;
            right = z4 ? arrowPopupContentWrapper6.getLeft() : arrowPopupContentWrapper6.getRight();
            bottom = this.d.getBottom();
            height = this.d.getHeight();
        }
        f10 = bottom - (height / 2.0f);
        float f13222222 = right;
        f11 = f10;
        f12 = f13222222;
        fArr[0] = f12;
        fArr[1] = f11;
    }

    public final int c() {
        int i10 = this.f26158q0;
        if (i10 == 32 || i10 == 64) {
            return getResources().getDimensionPixelOffset(qi.c.miuix_appcompat_arrow_popup_arrow_height_horizontal);
        }
        switch (i10) {
            case 8:
            case 9:
            case 10:
                break;
            default:
                switch (i10) {
                    case 16:
                    case 17:
                    case 18:
                        break;
                    default:
                        return 0;
                }
                break;
        }
        return getResources().getDimensionPixelOffset(qi.c.miuix_appcompat_arrow_popup_arrow_height_vertical);
    }

    public final int d(int i10) {
        if (i10 == 32 || i10 == 64) {
            return getResources().getDimensionPixelOffset(qi.c.miuix_appcompat_arrow_popup_arrow_width_horizontal);
        }
        switch (i10) {
            case 8:
            case 9:
            case 10:
                break;
            default:
                switch (i10) {
                    case 16:
                    case 17:
                    case 18:
                        break;
                    default:
                        return 0;
                }
                break;
        }
        return getResources().getDimensionPixelOffset(qi.c.miuix_appcompat_arrow_popup_arrow_width_vertical);
    }

    public final boolean e(int i10) {
        return (this.f26158q0 & i10) == i10;
    }

    public final void f(int i10) {
        int i11 = this.f26132c0;
        boolean z4 = true;
        if (i11 != 1 && (i11 != 2 || getLayoutDirection() != 1)) {
            z4 = false;
        }
        Drawable drawable = this.f26161s;
        Drawable drawable2 = this.f26162t;
        if (i10 == 32) {
            AppCompatImageView appCompatImageView = this.b;
            if (!z4) {
                drawable = drawable2;
            }
            appCompatImageView.setImageDrawable(drawable);
        }
        if (i10 == 64) {
            AppCompatImageView appCompatImageView2 = this.b;
            if (z4) {
                drawable = drawable2;
            }
            appCompatImageView2.setImageDrawable(drawable);
            return;
        }
        Drawable drawable3 = this.f26164w;
        Drawable drawable4 = this.f26163u;
        switch (i10) {
            case 8:
                this.b.setImageDrawable(this.e.getVisibility() == 0 ? this.f26157q : this.f26155p);
                break;
            case 9:
                AppCompatImageView appCompatImageView3 = this.b;
                if (!z4) {
                    drawable3 = drawable4;
                }
                appCompatImageView3.setImageDrawable(drawable3);
                break;
            case 10:
                AppCompatImageView appCompatImageView4 = this.b;
                if (z4) {
                    drawable3 = drawable4;
                }
                appCompatImageView4.setImageDrawable(drawable3);
                break;
            default:
                Drawable drawable5 = this.f26165x;
                Drawable drawable6 = this.f26166y;
                switch (i10) {
                    case 16:
                        this.b.setImageDrawable(this.f26159r);
                        break;
                    case 17:
                        AppCompatImageView appCompatImageView5 = this.b;
                        if (!z4) {
                            drawable5 = drawable6;
                        }
                        appCompatImageView5.setImageDrawable(drawable5);
                        break;
                    case 18:
                        AppCompatImageView appCompatImageView6 = this.b;
                        if (z4) {
                            drawable5 = drawable6;
                        }
                        appCompatImageView6.setImageDrawable(drawable5);
                        break;
                }
                break;
        }
    }

    public int getArrowMode() {
        return this.f26158q0;
    }

    public int getContentFrameWrapperBottomPadding() {
        return this.d.getPaddingBottom();
    }

    public int getContentFrameWrapperTopPadding() {
        return this.d.getPaddingTop();
    }

    public View getContentView() {
        if (this.f26131c.getChildCount() > 0) {
            return this.f26131c.getChildAt(0);
        }
        return null;
    }

    public AppCompatButton getNegativeButton() {
        return this.f26139h;
    }

    public int getPopupElevation() {
        return this.f26142i0;
    }

    public AppCompatButton getPositiveButton() {
        return this.f26137g;
    }

    @Deprecated
    public float getRollingPercent() {
        return 1.0f;
    }

    public int getTitleHeight() {
        if (this.e.getVisibility() != 8) {
            return this.e.getMeasuredHeight();
        }
        return 0;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        View contentView = getContentView();
        if (contentView != null) {
            contentView.post(new d(contentView));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        View view = this.f26128a;
        if (view != null) {
            view.removeOnLayoutChangeListener(this.f26156p0);
            this.f26128a.removeCallbacks(this.f26154o0);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int right;
        int right2;
        float f10;
        if (this.f26147l != null) {
            return;
        }
        int width = (this.d.getWidth() / 2) + this.f26134e0;
        int height = (this.d.getHeight() / 2) + this.f26136f0;
        int i10 = this.f26158q0;
        if (i10 == 8) {
            int measuredWidth = (this.b.getMeasuredWidth() / 2) + this.f26138g0;
            right = measuredWidth - this.f26134e0;
            right2 = this.d.getRight() - measuredWidth;
            f10 = 0.0f;
        } else if (i10 == 16) {
            int measuredWidth2 = (this.b.getMeasuredWidth() / 2) + this.f26138g0;
            right = this.d.getRight() - measuredWidth2;
            right2 = measuredWidth2 - this.f26134e0;
            f10 = 180.0f;
        } else if (i10 == 32) {
            int measuredHeight = (this.b.getMeasuredHeight() / 2) + this.f26140h0;
            right = this.d.getBottom() - measuredHeight;
            right2 = measuredHeight - this.f26136f0;
            f10 = -90.0f;
        } else if (i10 != 64) {
            f10 = 0.0f;
            right = 0;
            right2 = 0;
        } else {
            int measuredHeight2 = (this.b.getMeasuredHeight() / 2) + this.f26140h0;
            right = measuredHeight2 - this.f26136f0;
            right2 = this.d.getBottom() - measuredHeight2;
            f10 = 90.0f;
        }
        int iSave = canvas.save();
        canvas.rotate(f10, width, height);
        int i11 = this.f26158q0;
        Drawable drawable = this.f26151n;
        Drawable drawable2 = this.f26149m;
        if (i11 == 8 || i11 == 16) {
            canvas.translate(this.f26134e0, this.f26136f0);
            drawable2.setBounds(0, 0, right, this.d.getHeight());
            canvas.translate(0.0f, e(8) ? 0 : -0);
            drawable2.draw(canvas);
            canvas.translate(right, 0.0f);
            drawable.setBounds(0, 0, right2, this.d.getHeight());
            drawable.draw(canvas);
        } else if (i11 == 32 || i11 == 64) {
            canvas.translate(width - (this.d.getHeight() / 2), height - (this.d.getWidth() / 2));
            drawable2.setBounds(0, 0, right, this.d.getWidth());
            canvas.translate(0.0f, e(32) ? 0 : -0);
            drawable2.draw(canvas);
            canvas.translate(right, 0.0f);
            drawable.setBounds(0, 0, right2, this.d.getWidth());
            drawable.draw(canvas);
        }
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.b = (AppCompatImageView) findViewById(qi.e.popup_arrow);
        this.f26131c = (FrameLayout) findViewById(R.id.content);
        ArrowPopupContentWrapper arrowPopupContentWrapper = (ArrowPopupContentWrapper) findViewById(qi.e.content_wrapper);
        this.d = arrowPopupContentWrapper;
        arrowPopupContentWrapper.setArrowBackgroundPaintColor(this.f26144j0);
        this.d.setMinimumHeight(getContext().getResources().getDimensionPixelOffset(qi.c.miuix_appcompat_arrow_popup_view_min_height));
        Drawable drawable = this.f26149m;
        if (drawable != null && this.f26151n != null) {
            Rect rect = new Rect();
            drawable.getPadding(rect);
            ArrowPopupContentWrapper arrowPopupContentWrapper2 = this.d;
            int i10 = rect.top;
            arrowPopupContentWrapper2.setPadding(i10, i10, i10, i10);
        }
        LinearLayout linearLayout = (LinearLayout) findViewById(qi.e.title_layout);
        this.e = linearLayout;
        linearLayout.setBackground(this.f26153o);
        this.f26135f = (AppCompatTextView) findViewById(R.id.title);
        this.f26137g = (AppCompatButton) findViewById(R.id.button2);
        this.f26139h = (AppCompatButton) findViewById(R.id.button1);
        e eVar = new e();
        this.f26141i = new e();
        this.f26137g.setOnClickListener(eVar);
        this.f26139h.setOnClickListener(this.f26141i);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        if (!this.f26128a.isAttachedToWindow()) {
            if (this.f26126V.isShowing()) {
                this.f26126V.dismiss();
                return;
            }
            return;
        }
        if (this.f26158q0 == 0) {
            int[] iArr = new int[2];
            this.f26128a.getLocationInWindow(iArr);
            int width = getWidth();
            int height = getHeight();
            int measuredWidth = this.d.getMeasuredWidth();
            int measuredHeight = this.d.getMeasuredHeight();
            int height2 = this.f26128a.getHeight();
            int width2 = this.f26128a.getWidth();
            SparseIntArray sparseIntArray = new SparseIntArray(4);
            int i14 = 16;
            sparseIntArray.put(16, iArr[1] - measuredHeight);
            sparseIntArray.put(8, H2.a(height, iArr[1], height2, measuredHeight));
            int i15 = 0;
            sparseIntArray.put(64, iArr[0] - measuredWidth);
            sparseIntArray.put(32, H2.a(width, iArr[0], width2, measuredWidth));
            int i16 = Integer.MIN_VALUE;
            while (true) {
                if (i15 >= sparseIntArray.size()) {
                    break;
                }
                int iKeyAt = sparseIntArray.keyAt(i15);
                if (sparseIntArray.get(iKeyAt) >= this.f26133d0) {
                    i14 = iKeyAt;
                    break;
                }
                if (sparseIntArray.get(iKeyAt) > i16) {
                    i16 = sparseIntArray.get(iKeyAt);
                    i14 = iKeyAt;
                }
                i15++;
            }
            setArrowMode(i14);
        }
        f(this.f26158q0);
        a();
        this.f26152n0 = true;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int x2 = (int) motionEvent.getX();
        int y10 = (int) motionEvent.getY();
        ArrowPopupContentWrapper arrowPopupContentWrapper = this.d;
        Rect rect = this.f26129a0;
        arrowPopupContentWrapper.getHitRect(rect);
        if (motionEvent.getAction() != 0 || rect.contains(x2, y10)) {
            View.OnTouchListener onTouchListener = this.f26127W;
            return onTouchListener != null && onTouchListener.onTouch(view, motionEvent);
        }
        this.f26126V.a();
        return true;
    }

    public void setAlphaAnimation(boolean z4) {
        this.f26160r0 = z4;
    }

    public void setAnchor(View view) {
        View view2 = this.f26128a;
        c cVar = this.f26156p0;
        if (view2 != null) {
            view2.removeOnLayoutChangeListener(cVar);
        }
        this.f26128a = view;
        this.f26152n0 = false;
        if (!this.f26150m0 || view == null) {
            return;
        }
        view.addOnLayoutChangeListener(cVar);
    }

    public void setArrowMode(int i10) {
        this.f26158q0 = i10;
        f(i10);
    }

    public void setArrowPopupWindow(C3433a c3433a) {
        this.f26126V = c3433a;
    }

    public void setAutoDismiss(boolean z4) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setContentView(View view) {
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -2);
        this.f26131c.removeAllViews();
        if (view != null) {
            this.f26131c.addView(view, layoutParams);
        }
    }

    public void setEnableTrackAnchor(boolean z4) {
        this.f26150m0 = z4;
    }

    public void setLayoutRtlMode(int i10) {
        if (i10 > 2 || i10 < 0) {
            this.f26132c0 = 2;
        } else {
            this.f26132c0 = i10;
        }
    }

    @Deprecated
    public void setRollingPercent(float f10) {
    }

    public void setTitle(CharSequence charSequence) {
        this.e.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
        this.f26135f.setText(charSequence);
    }

    public void setTouchInterceptor(View.OnTouchListener onTouchListener) {
        this.f26127W = onTouchListener;
    }

    public void setContentView(int i10) {
        setContentView(LayoutInflater.from(getContext()).inflate(i10, (ViewGroup) null));
    }
}
