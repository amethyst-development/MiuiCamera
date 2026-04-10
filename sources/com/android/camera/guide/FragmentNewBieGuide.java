package com.android.camera.guide;

import A.B2;
import A.C0594m2;
import A.C0611q;
import A.C0630u;
import A.C0644w3;
import A.E;
import A3.C0697j0;
import Ih.i;
import Mf.f;
import N3.d;
import S3.g;
import V1.x;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1086o;
import V3.Y;
import V3.e1;
import a2.e;
import android.annotation.SuppressLint;
import android.content.res.AssetFileDescriptor;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Size;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.DisplayCutoutCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.data.data.h;
import com.android.camera.data.data.o;
import com.android.camera.data.data.v;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.N;
import com.android.camera.fragment.s;
import com.android.camera.fragment.top.C1527n;
import com.android.camera.fragment.top.C1528o;
import com.android.camera.guide.FragmentNewBieGuide;
import com.android.camera.log.Log;
import com.android.camera.ui.DragLayout;
import com.android.camera.ui.TextureVideoView;
import com.android.camera2.compat.theme.custom.mm.top.M;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import com.xiaomi.camera.cta.requester.c;
import d3.k;
import d3.l;
import d3.m;
import e0.p;
import e0.q;
import g5.InterfaceC2632a;
import g6.C2634a;
import io.reactivex.Completable;
import j6.C2797b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentNewBieGuide extends BaseFragment implements m, DragLayout.c, N, Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f15416a;
    public Banner b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RelativeLayout f15417c;
    public LottieAnimationView d;
    public TextureVideoView e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f15418f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Rect f15419g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Rect f15420h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Rect f15421i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public BaseIndicator f15422j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Camera.d f15423k;

    public class a implements OnApplyWindowInsetsListener {
        public a() {
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        @NonNull
        public final WindowInsetsCompat onApplyWindowInsets(@NonNull View view, @NonNull WindowInsetsCompat windowInsetsCompat) {
            if (C3290b.Z()) {
                FragmentNewBieGuide fragmentNewBieGuide = FragmentNewBieGuide.this;
                if (fragmentNewBieGuide.b != null) {
                    DisplayCutoutCompat displayCutout = windowInsetsCompat.getDisplayCutout();
                    if (displayCutout == null) {
                        return WindowInsetsCompat.CONSUMED;
                    }
                    int safeInsetLeft = displayCutout.getSafeInsetLeft();
                    int safeInsetRight = displayCutout.getSafeInsetRight();
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fragmentNewBieGuide.b.getLayoutParams();
                    if (safeInsetLeft > 0) {
                        marginLayoutParams.leftMargin = fragmentNewBieGuide.getResources().getDimensionPixelSize(R.dimen.bzo);
                    } else if (safeInsetRight > 0) {
                        marginLayoutParams.leftMargin = -fragmentNewBieGuide.getResources().getDimensionPixelSize(R.dimen.bzo);
                    }
                    fragmentNewBieGuide.b.setLayoutParams(marginLayoutParams);
                }
            }
            return WindowInsetsCompat.CONSUMED;
        }
    }

    public class b extends TextureVideoView.c {
        public b() {
        }

        @Override // com.android.camera.ui.TextureVideoView.c, com.android.camera.ui.TextureVideoView.d
        public final void a(int i10, int i11) {
            FragmentNewBieGuide fragmentNewBieGuide = FragmentNewBieGuide.this;
            if (fragmentNewBieGuide.f15418f == 1 || i10 != 3 || !FragmentNewBieGuide.We()) {
                fragmentNewBieGuide.f15418f = 1;
                k.e();
            } else {
                Log.d(((BaseFragmentV2) fragmentNewBieGuide).TAG, "onInfo: video pause", new Object[0]);
                fragmentNewBieGuide.e.e();
                fragmentNewBieGuide.f15418f = 2;
            }
        }

        @Override // com.android.camera.ui.TextureVideoView.c, com.android.camera.ui.TextureVideoView.d
        public final void g() {
            FragmentNewBieGuide fragmentNewBieGuide = FragmentNewBieGuide.this;
            fragmentNewBieGuide.rf();
            Log.d(((BaseFragmentV2) fragmentNewBieGuide).TAG, "onCompletion: video finish and banner play", new Object[0]);
        }

        @Override // com.android.camera.ui.TextureVideoView.c, com.android.camera.ui.TextureVideoView.d
        public final void h() {
            FragmentNewBieGuide fragmentNewBieGuide = FragmentNewBieGuide.this;
            if (fragmentNewBieGuide.e.getVisibility() != 0) {
                Completable.create(new O.a(fragmentNewBieGuide.e)).subscribe();
            }
        }

        @Override // com.android.camera.ui.TextureVideoView.c, com.android.camera.ui.TextureVideoView.d
        public final void onError(int i10, int i11) {
            FragmentNewBieGuide fragmentNewBieGuide = FragmentNewBieGuide.this;
            Log.w(((BaseFragmentV2) fragmentNewBieGuide).TAG, B2.e(i10, i11, "onError: what = ", ", extra = "), new Object[0]);
            k.e();
            fragmentNewBieGuide.rf();
        }
    }

    public static boolean We() {
        if ((!o.c0(false) || d.c()) && c.c()) {
            G0.a aVar = G0.b.b.a().f2975a;
            if (!(aVar != null ? aVar.f2973a : false)) {
                return false;
            }
        }
        return true;
    }

    public final void Af(int i10, int i11, int i12) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.d.getLayoutParams();
        layoutParams.addRule(2, i10);
        layoutParams.addRule(3, i11);
        if (i10 == 0) {
            layoutParams.topMargin = i12;
            layoutParams.bottomMargin = 0;
        } else {
            layoutParams.bottomMargin = i12;
        }
        this.d.setLayoutParams(layoutParams);
    }

    public final void Cf() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f15417c.getLayoutParams();
        if (C3290b.V()) {
            layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.dbz) + C3290b.i();
        } else {
            layoutParams.bottomMargin = (C3290b.i() - C3290b.w()) - getResources().getDimensionPixelSize(R.dimen.c06);
        }
        this.f15417c.setLayoutParams(layoutParams);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public void Eg() {
        Banner banner = this.b;
        if (banner == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) banner.getLayoutParams();
        if (C3290b.Z()) {
            InterfaceC1065d0.impl().ifPresent(new e(29));
            Rect rectF = v.f();
            marginLayoutParams.topMargin = rectF.top;
            marginLayoutParams.rightMargin = 0;
            marginLayoutParams.leftMargin = C3290b.T() ? getResources().getDimensionPixelSize(R.dimen.bzo) : -getResources().getDimensionPixelSize(R.dimen.bzo);
            marginLayoutParams.height = rectF.height();
            marginLayoutParams.width = rectF.width();
        } else if (C3290b.V()) {
            Rect rectF2 = v.f();
            marginLayoutParams.topMargin = rectF2.top - getResources().getDimensionPixelSize(R.dimen.bzn);
            marginLayoutParams.height = rectF2.height();
            marginLayoutParams.width = rectF2.width();
        } else if (C3294f.f28108n) {
            Rect rectP = C3290b.p(1);
            marginLayoutParams.topMargin = rectP.top;
            marginLayoutParams.height = (int) (rectP.width() * 0.5625f);
            marginLayoutParams.width = rectP.width() / 2;
            marginLayoutParams.leftMargin = rectP.width() / 4;
        } else {
            Rect rectP2 = C3290b.p(0);
            marginLayoutParams.topMargin = rectP2.top;
            marginLayoutParams.height = (int) (rectP2.width() / 0.75f);
            marginLayoutParams.width = rectP2.width();
            marginLayoutParams.leftMargin = 0;
        }
        this.b.setLayoutParams(marginLayoutParams);
        if (this.b.getAdapter() != null) {
            this.b.getAdapter().notifyDataSetChanged();
        }
    }

    public final void Gd() {
        this.f15417c = (RelativeLayout) this.f15416a.findViewById(R.id.hint_layout);
        Cf();
        LottieAnimationView lottieAnimationView = (LottieAnimationView) this.f15416a.findViewById(R.id.hint_anim);
        this.d = lottieAnimationView;
        lottieAnimationView.setAnimation(R.raw.new_bie_guide);
        this.d.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.d.setRepeatCount(-1);
        TextView textView = (TextView) this.f15416a.findViewById(R.id.hint_text);
        TextView textView2 = (TextView) this.f15416a.findViewById(R.id.hint_skip);
        textView.setShadowLayer(getContext().getResources().getFloat(R.dimen.ddx), 0.0f, 0.0f, getContext().getColor(R.color.alpha24_black));
        textView2.setShadowLayer(getContext().getResources().getFloat(R.dimen.ddx), 0.0f, 0.0f, getContext().getColor(R.color.alpha24_black));
        C2634a.g(textView);
        C2634a.g(textView2);
        if (C3290b.V()) {
            Af(this.f15416a.findViewById(R.id.hint_skip).getId(), 0, getResources().getDimensionPixelSize(R.dimen.bz3));
        } else if (C3290b.Q()) {
            Af(0, this.f15416a.findViewById(R.id.hint_skip).getId(), getResources().getDimensionPixelSize(R.dimen.bz2));
        }
        textView2.setVisibility(4);
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final void L6(boolean z4) {
        if (i.c(getContext())) {
            InterfaceC1065d0.impl().ifPresent(new C1528o(13));
        }
        if (this.f15418f == 3 && ie()) {
            this.f15416a.setBackground(null);
            this.b.b();
            mf();
        }
    }

    public final void Td() {
        this.f15416a.setFocusable(true);
        this.f15416a.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        TextureVideoView textureVideoView = (TextureVideoView) this.f15416a.findViewById(R.id.video_view);
        this.e = textureVideoView;
        textureVideoView.setVisibility(0);
        if (C2797b.f22994j) {
            this.e.setContentDescription(getResources().getString(R.string.fnr));
        }
        this.e.setImportantForAccessibility(2);
        this.e.setLoop(false);
        boolean zD = C2797b.d("zh");
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        AssetFileDescriptor assetFileDescriptorOpenFd = null;
        if (!TextUtils.isEmpty(null)) {
            try {
                assetFileDescriptorOpenFd = getResources().getAssets().openFd(null);
            } catch (IOException e) {
                Log.e(this.TAG, "open asset fail: " + e, new Object[0]);
            }
        }
        if (assetFileDescriptorOpenFd == null) {
            assetFileDescriptorOpenFd = zD ? getResources().openRawResourceFd(R.raw.open_camera_guide_anim_cn) : getResources().openRawResourceFd(R.raw.open_camera_guide_anim_en);
        }
        this.e.setVideoFileDescriptor(assetFileDescriptorOpenFd);
        this.e.setMediaPlayerCallback(new b());
        ah();
    }

    public void Yf() {
        if (isAdded()) {
            ke();
            if (this.b == null) {
                ud();
            }
            this.f15416a.setBackgroundColor(getResources().getColor(R.color.alpha90_black, null));
            this.b.e();
        }
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final void Z(int i10, boolean z4) {
    }

    public final void ah() {
        if (this.e == null) {
            return;
        }
        if (C3290b.Z()) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
            marginLayoutParams.rightMargin = 0;
            marginLayoutParams.leftMargin = C3290b.T() ? getResources().getDimensionPixelSize(R.dimen.bzo) : -getResources().getDimensionPixelSize(R.dimen.bzo);
            int dimensionPixelSize = C3294f.f28101g - getResources().getDimensionPixelSize(R.dimen.c01);
            marginLayoutParams.width = dimensionPixelSize;
            marginLayoutParams.height = dimensionPixelSize;
            this.e.setLayoutParams(marginLayoutParams);
        }
        if (C3290b.K()) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
            int i10 = C3294f.f28101g / 2;
            marginLayoutParams2.width = i10;
            marginLayoutParams2.height = i10;
            this.e.setLayoutParams(marginLayoutParams2);
        }
    }

    @Override // d3.m
    public final void bh() {
        if (this.f15418f != 2 || this.e == null) {
            return;
        }
        Log.d(this.TAG, "notifyOpenAnim: resume", new Object[0]);
        if (We()) {
            return;
        }
        this.f15418f = 1;
        k.e();
        this.e.g();
    }

    @Override // d3.m
    public final void fh(Camera.d dVar) {
        Log.d(this.TAG, "setGuideListener() called with: guideListener = [" + dVar + "]", new Object[0]);
        this.f15423k = dVar;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 179;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ecl;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public String getLogTag() {
        return "FragmentNewBieGuide";
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final void h7(boolean z4) {
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final boolean i8(int i10, int i11) {
        return false;
    }

    public final boolean ie() {
        Banner banner = this.b;
        return banner != null && banner.getVisibility() == 0;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    @SuppressLint({"ClickableViewAccessibility"})
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f15416a = view;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.bzz);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.c00);
        this.f15419g = new Rect(dimensionPixelSize, dimensionPixelSize2, C3294f.f28101g - dimensionPixelSize, C3294f.f28100f - dimensionPixelSize2);
        ViewCompat.setOnApplyWindowInsetsListener(this.f15416a, new a());
        this.f15416a.setOnTouchListener(new View.OnTouchListener() { // from class: d3.g
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                Rect rect;
                FragmentNewBieGuide fragmentNewBieGuide = this.f20651a;
                fragmentNewBieGuide.getClass();
                if (motionEvent.getAction() != 0 || !fragmentNewBieGuide.f15419g.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                    return false;
                }
                if (fragmentNewBieGuide.f15418f == 3 && fragmentNewBieGuide.ie()) {
                    fragmentNewBieGuide.onBackEvent(6);
                    return false;
                }
                RelativeLayout relativeLayout = fragmentNewBieGuide.f15417c;
                if (relativeLayout == null || relativeLayout.getVisibility() != 0 || C3290b.U()) {
                    return false;
                }
                fragmentNewBieGuide.yh();
                if (fragmentNewBieGuide.f15420h.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY()) || (rect = fragmentNewBieGuide.f15421i) == null) {
                    return false;
                }
                rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                return false;
            }
        });
        this.f15416a.setOnHoverListener(new View.OnHoverListener() { // from class: d3.h
            @Override // android.view.View.OnHoverListener
            public final boolean onHover(View view2, MotionEvent motionEvent) {
                return this.f20652a.f15418f == 1;
            }
        });
        int iB = k.b();
        Log.d(this.TAG, C0644w3.i("initView: guideState: ", iB), new Object[0]);
        if (iB < 0) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.v1()) {
                this.f15418f = -1;
                Td();
                return;
            }
        }
        if (iB < 1) {
            ud();
        } else if (iB < 2) {
            Gd();
        }
        this.f15418f = 3;
    }

    public void ke() {
        InterfaceC1065d0.impl().ifPresent(new s(20, (byte) 0));
    }

    @Override // d3.m
    public final boolean l9() {
        return this.f15418f == 1;
    }

    public void mf() {
        int i10 = 0;
        int i11 = k.f20656a;
        q qVarF = Z.a.f();
        qVarF.f();
        qVarF.o(1, "pref_camera_global_guide_shown_key");
        qVarF.b();
        if (h.B0() || C3290b.U()) {
            sf();
        } else {
            z4(false);
        }
        getBaseModule().ifPresent(new d3.i(i10));
        InterfaceC1086o.impl().ifPresent(new a2.i(27));
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyAfterFrameAvailable(int i10) {
        super.notifyAfterFrameAvailable(i10);
        int i11 = k.f20656a;
        if (Z.a.f().i("pref_camera_global_guide_shown_key", -1) < 0 || this.f15418f == 1) {
            getBaseModule().ifPresent(new C1527n(20));
        }
    }

    @Override // d3.m, V3.Y
    public final boolean onBackEvent(int i10) {
        if (i10 == 2) {
            return false;
        }
        if (i10 == 1 && Z3.a.i()) {
            return false;
        }
        TextureVideoView textureVideoView = this.e;
        if (textureVideoView != null && textureVideoView.c()) {
            this.e.j();
            rf();
            return true;
        }
        if (ie()) {
            this.f15416a.setBackground(null);
            this.b.b();
            mf();
        } else if (i10 == 1) {
            z4(true);
        }
        return true;
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        int iB = k.b();
        String str = this.TAG;
        StringBuilder sbG = f.g(iB, "onResume: guideState = ", ", videoState = ");
        sbG.append(this.f15418f);
        Log.d(str, sbG.toString(), new Object[0]);
        if (iB < 0) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.v1()) {
                InterfaceC1065d0.impl().ifPresent(new e(29));
                if (this.e == null) {
                    Td();
                }
                if (this.f15418f != 2) {
                    this.e.i();
                } else if (!We()) {
                    this.f15418f = 1;
                    k.e();
                    this.e.g();
                }
                getBaseModule().ifPresent(new com.xiaomi.microfilm.dualcam.mode.m(5));
                changeCaptureViewViewAccessibility(false);
                return;
            }
        }
        if (iB == 0 && this.f15418f == 3) {
            Yf();
            if (C3290b.Z()) {
                InterfaceC1065d0.impl().ifPresent(new e(29));
                return;
            }
            return;
        }
        if (iB == 1) {
            if (h.B0() || C3290b.U()) {
                sf();
            } else {
                z4(false);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        if (this.f15418f == 1) {
            this.e.j();
            this.f15418f = 3;
            this.f15416a.setBackground(null);
            this.e.setVisibility(8);
        }
        if (ie()) {
            this.b.f();
        }
        RelativeLayout relativeLayout = this.f15417c;
        if (relativeLayout == null || relativeLayout.getVisibility() != 0) {
            return;
        }
        this.f15417c.setVisibility(8);
        if (this.d.isAnimating()) {
            this.d.cancelAnimation();
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, @Nullable List<Completable> list, int i11) {
        TextureVideoView textureVideoView;
        super.provideAnimateElement(i10, list, i11);
        if (i11 == 8) {
            onBackEvent(6);
        }
        if (i10 == 167) {
            int i12 = C3294f.f28100f - C3290b.i();
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.bp_);
            this.f15421i = new Rect(0, i12 - dimensionPixelSize, C3294f.f28101g, i12);
            yh();
            this.f15420h.offset(0, -dimensionPixelSize);
        }
        if (i11 == 256 && this.f15418f == 1 && (textureVideoView = this.e) != null) {
            textureVideoView.e();
            this.e.setVisibility(4);
            TextureVideoView textureVideoView2 = this.e;
            textureVideoView2.h(textureVideoView2.getHeight(), this.e.getWidth());
            this.e.f16651m.obtainMessage(1, "fromResume").sendToTarget();
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        ((g) fVar).a(m.class, this);
        registerBackStack(this);
        InterfaceC2632a.P3(this.TAG, this);
    }

    public final void rf() {
        this.f15416a.setFocusable(false);
        this.f15418f = 3;
        this.f15416a.setBackground(null);
        this.e.setVisibility(8);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        Camera.d dVar = this.f15423k;
        if (dVar != null) {
            dVar.a();
        }
        e1.impl().ifPresent(new M(5));
        changeCaptureViewViewAccessibility(true);
        Yf();
    }

    public final void sf() {
        int iIntValue = ((Integer) getCameraMainViewModel().c().map(new C0611q(0)).orElse(160)).intValue();
        if (iIntValue == 160 || iIntValue == p.s(iIntValue)) {
            if (getContainerType() != 2) {
                InterfaceC1065d0.impl().ifPresent(new com.android.camera.features.mode.capture.i(23));
            }
            if (this.f15417c == null) {
                Gd();
            }
            yh();
            if (this.f15416a.getBackground() != null) {
                this.f15416a.setBackground(null);
            }
            RelativeLayout relativeLayout = this.f15417c;
            if (relativeLayout == null || relativeLayout.getVisibility() != 0) {
                this.f15417c.setVisibility(0);
            }
            this.d.playAnimation();
        }
    }

    public void ud() {
        this.b = (Banner) this.f15416a.findViewById(R.id.banner);
        Eg();
        ArrayList arrayListA = k.a();
        Log.d(this.TAG, C0594m2.i(arrayListA, new StringBuilder("initBanner: count = ")), new Object[0]);
        if (arrayListA.size() > 1) {
            CircleIndicator circleIndicator = new CircleIndicator(getContext());
            this.f15422j = circleIndicator;
            int color = getResources().getColor(R.color.white_alpha_40, null);
            l lVar = circleIndicator.f15406a;
            lVar.f20659f = color;
            lVar.f20660g = -1;
            circleIndicator.f15406a.f20658c = arrayListA.size();
        }
        this.b.getBannerConfig().f20646c = true;
        Banner banner = this.b;
        banner.c(new BannerAdapter(arrayListA));
        banner.d(this.f15422j);
        this.b.setVisibility(4);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((g) fVar).b(m.class, this);
        unRegisterBackStack(this);
        InterfaceC2632a.cg(this.TAG, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Flip(View view, @Nullable Bundle bundle, boolean z4) {
        super.updateView4Flip(view, bundle, z4);
        InterfaceC1065d0.impl().ifPresent(new C0697j0(z4, 4));
        if (k.b() == 1) {
            Cf();
            if (z4) {
                Af(this.f15416a.findViewById(R.id.hint_skip).getId(), 0, getResources().getDimensionPixelSize(R.dimen.bz3));
            } else {
                Af(0, this.f15416a.findViewById(R.id.hint_skip).getId(), getResources().getDimensionPixelSize(R.dimen.bz2));
            }
        }
        Eg();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Normal(View view, @Nullable Bundle bundle) {
        if (k.b() == 1) {
            Cf();
            Af(0, this.f15416a.findViewById(R.id.hint_skip).getId(), getResources().getDimensionPixelSize(R.dimen.bz4));
        }
        Eg();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Simple(View view, @Nullable Bundle bundle, boolean z4) {
        super.updateView4Simple(view, bundle, z4);
        ah();
    }

    public final void yh() {
        Rect rect = this.f15420h;
        if (rect == null || rect.isEmpty()) {
            Size size = (Size) a4.d.impl().map(new C0630u(25)).orElse(new Size(getResources().getDimensionPixelSize(R.dimen.e17), getResources().getDimensionPixelSize(R.dimen.e16)));
            int width = (C3294f.f28101g - size.getWidth()) / 2;
            int i10 = C3294f.f28100f - C3290b.i();
            this.f15420h = new Rect(width, i10 - (size.getHeight() * 2), size.getWidth() + width, i10);
        }
    }

    @Override // d3.m
    public final void z4(boolean z4) {
        if (!z4) {
            int i10 = k.f20656a;
            q qVarF = Z.a.f();
            qVarF.f();
            qVarF.o(2, "pref_camera_global_guide_shown_key");
            qVarF.b();
            if (this.f15423k != null) {
                InterfaceC1064d.impl().ifPresent(new E(1));
            }
        }
        int i11 = k.f20656a;
        q qVarF2 = Z.a.f();
        qVarF2.f();
        qVarF2.m("pref_camera_global_guide_hidden", z4);
        qVarF2.b();
        a4.d.impl().ifPresent(new x(29));
        InterfaceC1065d0.impl().ifPresent(new com.xiaomi.microfilm.dualcam.mode.c(this, 3));
    }
}
