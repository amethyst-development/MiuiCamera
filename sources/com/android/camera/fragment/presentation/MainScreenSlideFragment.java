package com.android.camera.fragment.presentation;

import O5.j;
import S3.f;
import S3.g;
import V3.InterfaceC1091q0;
import X.h;
import Z.a;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.R;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.guide.DualScreenManager;
import com.android.camera.log.Log;
import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import com.xiaomi.camera.basic.Global;
import j5.C2794b;
import kotlin.jvm.internal.l;
import m.C2933e;
import m.C2938j;
import t2.e;

/* JADX INFO: loaded from: classes2.dex */
public class MainScreenSlideFragment extends BaseFragment implements InterfaceC1091q0, View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LottieAnimationView f14540a;
    public LinearLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f14541c;
    public boolean d;
    public ValueAnimator e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14542f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f14543g = 1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public LinearGradientSlideView f14544h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f14545i;

    public final boolean Ac(MotionEvent motionEvent) {
        Rect rect = new Rect();
        this.b.getLocalVisibleRect(rect);
        return motionEvent.getX() >= ((float) rect.left) && motionEvent.getX() <= ((float) rect.right);
    }

    public final void Zc(int i10) {
        if (i10 > 0) {
            this.f14541c.setAlpha(0.7f);
            this.f14543g = 0.7f;
        } else if (i10 >= 0) {
            this.f14541c.setAlpha(this.f14543g);
        } else {
            this.f14541c.setAlpha(1.0f);
            this.f14543g = 1.0f;
        }
    }

    @Override // V3.InterfaceC1091q0
    public final boolean g8() {
        return this.d;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_MONO_UYVY;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ebn;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "MainScreenSlideFragment";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        C2938j c2938j = new C2938j();
        c2938j.i(C2933e.d(Global.getApplication().getApplicationContext(), R.raw.flip_arrow).f23988a);
        TextView textView = (TextView) view.findViewById(R.id.slide_text);
        this.f14541c = textView;
        textView.setText(getString(R.string.g2h));
        this.f14544h = (LinearGradientSlideView) view.findViewById(R.id.slide_mask);
        this.b = (LinearLayout) view.findViewById(R.id.arrow_root);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) view.findViewById(R.id.arrow);
        this.f14540a = lottieAnimationView;
        lottieAnimationView.setImageDrawable(c2938j);
        this.f14545i = getResources().getDimensionPixelSize(R.dimen.bw_);
        this.f14540a.setImageAlpha(255);
        this.f14541c.setAlpha(1.0f);
        if (getActivity() != null) {
            DualScreenManager.e.a();
            if (!DualScreenManager.d(getActivity())) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = new FrameLayout.LayoutParams(-2, -2);
                }
                layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.dfx);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f14544h.getLayoutParams();
                if (layoutParams2 == null) {
                    layoutParams2 = new LinearLayout.LayoutParams(-1, -1);
                }
                layoutParams2.rightMargin = getResources().getDimensionPixelSize(R.dimen.dft);
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.f14541c.getLayoutParams();
                if (layoutParams3 == null) {
                    layoutParams3 = new LinearLayout.LayoutParams(-1, -1);
                }
                layoutParams3.rightMargin = getResources().getDimensionPixelSize(R.dimen.dfu);
                this.f14541c.setMaxWidth(getResources().getDimensionPixelSize(R.dimen.dfv));
                this.f14541c.setTextSize(0, getResources().getDimensionPixelSize(R.dimen.dfw));
                this.f14541c.setText(getResources().getString(R.string.glg));
            }
        }
        view.setOnTouchListener(this);
        view.setVisibility(a.i().g("pref_video_record_state", false) ? 8 : 0);
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void onShot(@NonNull h hVar) {
        super.onShot(hVar);
        switch (hVar.ordinal()) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 5:
            case 10:
                if (getView() != null) {
                    getView().setVisibility(8);
                }
                break;
            case 4:
            case 6:
            case 7:
            case 8:
            case 9:
            case 11:
                if (getView() != null) {
                    getView().setVisibility(0);
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x013a  */
    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i10 = 1;
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return false;
        }
        LinearGradientSlideView linearGradientSlideView = this.f14544h;
        LinearLayout linearLayout = this.b;
        int x2 = (int) motionEvent.getX();
        int y10 = (int) motionEvent.getY();
        l.f(linearLayout, "<this>");
        Rect rect = new Rect();
        linearLayout.getLocalVisibleRect(rect);
        linearGradientSlideView.a(motionEvent, rect.contains(x2, y10), Ac(motionEvent), this.d);
        int x6 = (int) motionEvent.getX();
        int action = motionEvent.getAction();
        if (action == 0) {
            LinearLayout linearLayout2 = this.b;
            int x10 = (int) motionEvent.getX();
            int y11 = (int) motionEvent.getY();
            l.f(linearLayout2, "<this>");
            Rect rect2 = new Rect();
            linearLayout2.getLocalVisibleRect(rect2);
            if (!rect2.contains(x10, y11)) {
                return false;
            }
            this.d = true;
            this.f14542f = x6;
        } else if (action == 1) {
            this.d = false;
            if (this.f14540a.getRight() < this.f14541c.getRight()) {
                Log.d(this.TAG, "hideArrowAnimator", new Object[0]);
                if (this.e == null) {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.e = valueAnimatorOfFloat;
                    valueAnimatorOfFloat.setDuration(300L).addUpdateListener(new C2794b(this, 1));
                    this.e.addListener(new j(this, i10));
                }
                this.e.start();
                return false;
            }
            int left = this.f14540a.getLeft();
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat2.setDuration(200L);
            valueAnimatorOfFloat2.setInterpolator(new e(this, left));
            valueAnimatorOfFloat2.start();
            this.f14544h.b();
            Zc(-1);
        } else if (action != 2) {
            if (action != 3) {
                return false;
            }
            this.d = false;
            if (this.f14540a.getRight() < this.f14541c.getRight()) {
            }
        } else {
            if (!this.d || !Ac(motionEvent)) {
                this.f14542f = x6;
                return false;
            }
            int i11 = x6 - this.f14542f;
            int left2 = this.f14540a.getLeft() + i11;
            int i12 = this.f14545i;
            if (left2 <= i12) {
                int left3 = i12 - this.f14540a.getLeft();
                LottieAnimationView lottieAnimationView = this.f14540a;
                lottieAnimationView.layout(lottieAnimationView.getLeft() + left3, this.f14540a.getTop(), this.f14540a.getRight() + left3, this.f14540a.getBottom());
                this.f14542f = x6;
                return false;
            }
            if (this.f14540a.getLeft() + i11 >= this.f14541c.getRight()) {
                int right = this.f14541c.getRight() - this.f14540a.getLeft();
                LottieAnimationView lottieAnimationView2 = this.f14540a;
                lottieAnimationView2.layout(lottieAnimationView2.getLeft() + right, this.f14540a.getTop(), this.f14540a.getRight() + right, this.f14540a.getBottom());
                this.f14542f = x6;
                LinearGradientSlideView linearGradientSlideView2 = this.f14544h;
                linearGradientSlideView2.f14523i = linearGradientSlideView2.b;
                return false;
            }
            LottieAnimationView lottieAnimationView3 = this.f14540a;
            lottieAnimationView3.layout(lottieAnimationView3.getLeft() + i11, this.f14540a.getTop(), this.f14540a.getRight() + i11, this.f14540a.getBottom());
            this.f14542f = x6;
            Zc(i11);
        }
        return true;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(f fVar) {
        super.register(fVar);
        ((g) fVar).a(InterfaceC1091q0.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(f fVar) {
        super.unRegister(fVar);
        ((g) fVar).b(InterfaceC1091q0.class, this);
    }
}
