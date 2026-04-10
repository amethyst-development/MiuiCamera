package ui;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.ViewCompat;
import miuix.popupwidget.internal.widget.ArrowPopupContentWrapper;
import miuix.popupwidget.internal.widget.ArrowPopupView;
import ti.C3399a;
import ti.C3400b;

/* JADX INFO: renamed from: ui.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public class C3433a extends PopupWindow {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrowPopupView f28843a;
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28844c;
    public boolean d;
    public int e;

    public C3433a(Context context) {
        super(context, (AttributeSet) null, 0, 0);
        this.e = 2;
        this.b = context;
        this.d = true;
        this.f28844c = context.getResources().getDimensionPixelOffset(qi.c.miuix_appcompat_arrow_popup_window_list_max_height);
        ArrowPopupView arrowPopupView = (ArrowPopupView) LayoutInflater.from(context).inflate(qi.f.miuix_appcompat_arrow_popup_view, (ViewGroup) null, false);
        this.f28843a = arrowPopupView;
        super.setContentView(arrowPopupView);
        super.setWidth(-1);
        super.setHeight(-1);
        setSoftInputMode(3);
        this.f28843a.setArrowPopupWindow(this);
        super.setTouchInterceptor(this.f28843a);
        ArrowPopupView arrowPopupView2 = this.f28843a;
        AppCompatImageView appCompatImageView = arrowPopupView2.b;
        appCompatImageView.setOutlineProvider(new C3399a(arrowPopupView2));
        appCompatImageView.setElevation(arrowPopupView2.f26142i0);
        ArrowPopupContentWrapper arrowPopupContentWrapper = arrowPopupView2.d;
        arrowPopupContentWrapper.setOutlineProvider(new C3400b(arrowPopupView2));
        arrowPopupContentWrapper.setElevation(arrowPopupView2.f26142i0);
        C3435c c3435c = (C3435c) this;
        c3435c.f28847g = 5000;
        c3435c.setFocusable(true);
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(c3435c.b).inflate(qi.f.miuix_appcompat_guide_popup_content_view, (ViewGroup) null, false);
        c3435c.f28846f = linearLayout;
        c3435c.setContentView(linearLayout);
        c3435c.f28843a.getClass();
        c3435c.f28846f.setImportantForAccessibility(1);
        c3435c.f28846f.setFocusableInTouchMode(true);
        ViewCompat.setAccessibilityDelegate(c3435c.f28846f, new C3434b(c3435c));
        update();
        this.f28843a.setLayoutRtlMode(this.e);
    }

    public final void a() {
        ArrowPopupView arrowPopupView = this.f28843a;
        arrowPopupView.getClass();
        AnimationSet animationSet = arrowPopupView.f26130b0;
        if (animationSet != null) {
            animationSet.cancel();
        }
        arrowPopupView.f26130b0 = new AnimationSet(true);
        float[] fArr = new float[2];
        arrowPopupView.b(fArr);
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.6f, 1.0f, 0.6f, 0, fArr[0], 0, fArr[1]);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        scaleAnimation.setDuration(150L);
        alphaAnimation.setDuration(150L);
        arrowPopupView.f26130b0.addAnimation(scaleAnimation);
        if (arrowPopupView.f26160r0) {
            arrowPopupView.f26130b0.addAnimation(alphaAnimation);
        }
        arrowPopupView.f26130b0.setAnimationListener(arrowPopupView.f26148l0);
        arrowPopupView.f26130b0.setInterpolator(new AccelerateInterpolator(2.0f));
        arrowPopupView.startAnimation(arrowPopupView.f26130b0);
    }

    public final void b(int i10) {
        this.f28843a.setArrowMode(i10);
    }

    public final void c(int i10) {
        int i11;
        if (i10 == 0) {
            i10 -= this.f28843a.getContentFrameWrapperTopPadding() + this.f28843a.getContentFrameWrapperBottomPadding();
        }
        if (!TextUtils.isEmpty(this.f28843a.f26135f.getText())) {
            i10 -= this.f28843a.getTitleHeight();
        }
        View contentView = this.f28843a.getContentView();
        if ((contentView instanceof ListView) && i10 > (i11 = this.f28844c)) {
            i10 = i11;
        }
        if (contentView != null) {
            ViewGroup.LayoutParams layoutParams = contentView.getLayoutParams();
            layoutParams.height = i10;
            contentView.setLayoutParams(layoutParams);
        }
    }

    public void d(int i10, View view, int i11) {
        throw null;
    }

    @Override // android.widget.PopupWindow
    public final View getContentView() {
        return this.f28843a.getContentView();
    }

    @Override // android.widget.PopupWindow
    public final int getHeight() {
        View contentView = this.f28843a.getContentView();
        if (contentView != null) {
            return contentView.getHeight();
        }
        return 0;
    }

    @Override // android.widget.PopupWindow
    public final int getWidth() {
        View contentView = this.f28843a.getContentView();
        if (contentView != null) {
            return contentView.getWidth();
        }
        return 0;
    }

    @Override // android.widget.PopupWindow
    public final void setContentView(View view) {
        this.f28843a.setContentView(view);
    }

    @Override // android.widget.PopupWindow
    public final void setHeight(int i10) {
        c(i10);
    }

    @Override // android.widget.PopupWindow
    public final void setTouchInterceptor(View.OnTouchListener onTouchListener) {
        this.f28843a.setTouchInterceptor(onTouchListener);
    }

    @Override // android.widget.PopupWindow
    public final void setWidth(int i10) {
        View contentView = this.f28843a.getContentView();
        if (contentView != null) {
            ViewGroup.LayoutParams layoutParams = contentView.getLayoutParams();
            layoutParams.width = i10;
            contentView.setLayoutParams(layoutParams);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.PopupWindow
    public final void showAsDropDown(View view, int i10, int i11) {
        d(i10, view, i11);
    }

    @Override // android.widget.PopupWindow
    public final void update(int i10, int i11, int i12, int i13, boolean z4) {
        super.update(0, 0, -2, -2, z4);
        c(i13);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.widget.PopupWindow
    public final void showAsDropDown(View view, int i10, int i11, int i12) {
        d(i10, view, i11);
    }
}
