package com.android.camera.fragment;

import A.C0591m;
import A.C0592m0;
import A.N0;
import A.T0;
import A3.C0690h1;
import A3.C0736w;
import A3.C0739x;
import A3.C0745z;
import O1.C0968b;
import S3.g;
import V3.InterfaceC1086o;
import V3.InterfaceC1094s0;
import V3.InterfaceC1096t0;
import V3.InterfaceC1098u0;
import V3.c1;
import V3.e1;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.exifinterface.media.ExifInterface;
import b0.A0;
import b0.C1289b0;
import b0.C1311m0;
import b0.C1316p;
import b0.E0;
import b0.F0;
import b0.U0;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.android.camera.ui.AbstractC1571c;
import com.android.camera.ui.ZoomViewMM;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import i2.InterfaceC2752h;
import i2.InterfaceC2753i;
import io.reactivex.Completable;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 Q2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001QB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u000fH\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0014J\u0010\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020!H\u0014J\b\u0010\"\u001a\u00020#H\u0014J\u0010\u0010$\u001a\u00020\u00182\u0006\u0010 \u001a\u00020!H\u0014J(\u0010%\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\u001b2\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010(2\u0006\u0010*\u001a\u00020\u001bH\u0016J\u0010\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u001bH\u0016J\u0010\u0010.\u001a\u00020\u00182\u0006\u0010/\u001a\u00020,H\u0002J\u001c\u00100\u001a\u00020\u00182\b\u00101\u001a\u0004\u0018\u0001022\b\u00103\u001a\u0004\u0018\u000104H\u0014J\u0010\u00105\u001a\u00020\u00182\u0006\u00101\u001a\u000202H\u0014J \u00106\u001a\u00020\u00182\u0006\u00107\u001a\u00020\u001b2\u0006\u00108\u001a\u00020,2\u0006\u00109\u001a\u00020\u001bH\u0016J\u0010\u0010:\u001a\u00020\u00182\u0006\u0010;\u001a\u00020,H\u0014J5\u0010<\u001a\u00020\u0018\"\u0004\b\u0000\u0010=2\u0006\u0010>\u001a\u00020\u000f2\b\u0010?\u001a\u0004\u0018\u00010@2\u0006\u0010A\u001a\u00020\u001b2\u0006\u0010B\u001a\u0002H=H\u0016¢\u0006\u0002\u0010CJ%\u0010D\u001a\u00020\u0018\"\u0004\b\u0000\u0010=2\b\u0010?\u001a\u0004\u0018\u00010@2\u0006\u0010B\u001a\u0002H=H\u0002¢\u0006\u0002\u0010EJ\b\u0010F\u001a\u00020\u0018H\u0016J\u0010\u0010G\u001a\u00020\u00182\u0006\u0010H\u001a\u00020,H\u0016J8\u0010I\u001a\u00020\u00182\u0006\u0010?\u001a\u00020@2\u0006\u0010J\u001a\u00020\u000f2\u0006\u0010K\u001a\u00020\u000f2\u0006\u0010L\u001a\u00020,2\u0006\u0010M\u001a\u00020\u001b2\u0006\u0010A\u001a\u00020\u001bH\u0016J\u0012\u0010N\u001a\u00020\u00182\b\u0010O\u001a\u0004\u0018\u00010\u000fH\u0002J\u001a\u0010I\u001a\u00020\u00182\b\u0010K\u001a\u0004\u0018\u00010\u000f2\u0006\u0010P\u001a\u00020\u001bH\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001c\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006R"}, d2 = {"Lcom/android/camera/fragment/FragmentDeviceSlider;", "Lcom/android/camera/fragment/BasePanelFragment;", "Lcom/android/camera/fragment/manually/ZoomValueListener;", "Lcom/android/camera/protocol/protocols/DeviceSlider;", "Lcom/android/camera/fragment/manually/ManuallyListener;", "<init>", "()V", "mAnimator", "Landroid/animation/ObjectAnimator;", "mDeviceSlideView", "Lcom/android/camera/ui/ZoomViewMM;", "mDeviceSliderLayout", "Landroid/widget/FrameLayout;", "mViewAdapter", "Lcom/android/camera/fragment/manually/adapter/AbstractZoomSliderAdapter;", "", "mCurrentName", "mTipTextView", "Landroid/widget/TextView;", "mHandler", "Landroid/os/Handler;", "getMHandler", "()Landroid/os/Handler;", "removeSelf", "", "getLogTag", "getLayoutResourceId", "", "fragmentId", "getFragmentId", "()I", "register", "modeCoordinator", "Lcom/android/camera/protocol/ModeCoordinator;", "constructConfigItem", "Lcom/android/camera/bean/BaseConfigItem;", "unRegister", "provideAnimateElement", "newMode", "animateInElements", "", "Lio/reactivex/Completable;", "resetType", "onBackEvent", "", "callingFrom", "toAnimatorAnimator", "enter", "updateView", "v", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "initView", "onZoomItemSlideOn", "index", "largeShow", "feedback", "onExclusionCallback", "load", "onCustomizeWheelScroll", ExifInterface.GPS_DIRECTION_TRUE, "featureName", "componentData", "Lcom/android/camera/data/data/ComponentData;", "motionEvent", "value", "(Ljava/lang/String;Lcom/android/camera/data/data/ComponentData;ILjava/lang/Object;)V", "manuallyParameterAdjust", "(Lcom/android/camera/data/data/ComponentData;Ljava/lang/Object;)V", "onDestroyView", "changeViewAccessibility", "enable", "onManuallyDataChanged", "oldValue", "newValue", "isCustomValue", "currentMode", "showTips", "tips", com.xiaomi.onetrack.api.a.f19720a, "Companion", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FragmentDeviceSlider extends BasePanelFragment implements InterfaceC2753i, V3.C, InterfaceC2752h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ObjectAnimator f13333a;
    public ZoomViewMM b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public FrameLayout f13334c;
    public String d;

    public final class a implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f13335a;
        public final /* synthetic */ FragmentDeviceSlider b;

        public a(boolean z4, FragmentDeviceSlider fragmentDeviceSlider) {
            this.f13335a = z4;
            this.b = fragmentDeviceSlider;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (this.f13335a) {
                return;
            }
            this.b.unloadFragment();
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    public FragmentDeviceSlider() {
        new Handler(Looper.getMainLooper(), new v(this, 0));
    }

    @Override // V3.C
    public final void L3() {
        onBackEvent(5);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final T.a constructConfigItem() {
        return new T.a(this.ANIMATION_TYPE_NONE, 0, 0, true, true, true);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 185;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.e_t;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final String getLogTag() {
        return "FragmentDeviceSlider";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(View v2) {
        kotlin.jvm.internal.l.f(v2, "v");
        super.initView(v2);
        this.f13334c = (FrameLayout) v2.findViewById(R.id.device_adjust_slide_view_layout);
        ZoomViewMM zoomViewMM = (ZoomViewMM) v2.findViewById(R.id.device_adjust_slide_view);
        this.b = zoomViewMM;
        if (zoomViewMM != null) {
            zoomViewMM.setLayoutType(AbstractC1571c.b.f16844c);
        }
        ZoomViewMM zoomViewMM2 = this.b;
        if (zoomViewMM2 != null) {
            zoomViewMM2.setSlideForm(1);
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment, V3.Y
    public final boolean onBackEvent(int callingFrom) {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2 = this.f13333a;
        if (objectAnimator2 != null && objectAnimator2.isRunning() && (objectAnimator = this.f13333a) != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f13334c, (Property<FrameLayout, Float>) View.TRANSLATION_X, 0.0f, Global.getContext().getResources().getDimension(R.dimen.bnp));
        this.f13333a = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setInterpolator(new Ui.e());
        }
        ObjectAnimator objectAnimator3 = this.f13333a;
        if (objectAnimator3 != null) {
            objectAnimator3.setDuration(300L);
        }
        ObjectAnimator objectAnimator4 = this.f13333a;
        if (objectAnimator4 != null) {
            objectAnimator4.addListener(new a(false, this));
        }
        ObjectAnimator objectAnimator5 = this.f13333a;
        if (objectAnimator5 != null) {
            objectAnimator5.start();
        }
        return true;
    }

    @Override // com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ZoomViewMM zoomViewMM = this.b;
        if (zoomViewMM != null) {
            zoomViewMM.setVisibility(8);
        }
        ZoomViewMM zoomViewMM2 = this.b;
        if (zoomViewMM2 != null) {
            zoomViewMM2.setVisibility(8);
        }
        this.d = null;
    }

    @Override // com.android.camera.fragment.BaseFragment
    /* JADX INFO: renamed from: onExclusionCallback */
    public final void lambda$exclusiveRequest$1(boolean load) {
        if (load) {
            c1.impl().ifPresent(new C0739x(new O1.h(3), 10));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: r10v7 */
    @Override // i2.InterfaceC2752h
    public final void onManuallyDataChanged(com.android.camera.data.data.c componentData, String oldValue, String newValue, boolean z4, int i10, int i11) {
        kotlin.jvm.internal.l.f(componentData, "componentData");
        kotlin.jvm.internal.l.f(oldValue, "oldValue");
        kotlin.jvm.internal.l.f(newValue, "newValue");
        if (!isEnableClick() || i10 != this.mCurrentMode) {
            Log.d(this.TAG, "onManuallyDataChanged ignored", new Object[0]);
            return;
        }
        InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
        if (interfaceC1098u0A == null) {
            return;
        }
        if (interfaceC1098u0A.getModuleIndex() != this.mCurrentMode) {
            Log.w(this.TAG, "onManuallyDataChanged canceled receiver %d sender %d", Integer.valueOf(interfaceC1098u0A.getModuleIndex()), Integer.valueOf(this.mCurrentMode));
            return;
        }
        if (e1.a() == null) {
            return;
        }
        Log.d(this.TAG, A.N.g("onManuallyDataChanged oldValue is ", oldValue, ", newValue is ", newValue), new Object[0]);
        kotlin.jvm.internal.z zVar = new kotlin.jvm.internal.z();
        switch (componentData.getDisplayTitleString()) {
            case R.string.g5x /* 2132020073 */:
                float fRound = Math.round(Float.parseFloat(newValue) * 100.0f) / 100.0f;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(fRound);
                String string = sb2.toString();
                C1311m0 c1311m0 = (C1311m0) componentData;
                c1311m0.setComponentValue(this.mCurrentMode, string);
                c1311m0.I(i10, string);
                W3.a.impl().ifPresent(new C0745z(new x(fRound), 11));
                interfaceC1098u0A.Tb(c1311m0, oldValue, newValue, i11);
                break;
            case R.string.g_d /* 2132020335 */:
                zVar.f23421a = true;
                ((F0) componentData).h(this.mCurrentMode, newValue);
                interfaceC1098u0A.k5(i11, oldValue, newValue);
                break;
            case R.string.g_w /* 2132020370 */:
                interfaceC1098u0A.ge(i11, newValue);
                V3.H.impl().ifPresent(new C1508l(new Bg.p(1), 1));
                InterfaceC1086o.impl().ifPresent(new E3.b(new C0968b(3), 11));
                break;
            case R.string.gd6 /* 2132020638 */:
                ((U0) componentData).k(this.mCurrentMode, newValue);
                interfaceC1098u0A.e7(i11, newValue, z4);
                break;
            case R.string.geb /* 2132020734 */:
                zVar.f23421a = true;
                A0 a02 = (A0) componentData;
                a02.o(this.mCurrentMode, newValue);
                interfaceC1098u0A.Oa(a02, oldValue, newValue, i11);
                break;
            case R.string.gf7 /* 2132020789 */:
                E0 e02 = (E0) componentData;
                e02.g(this.mCurrentMode, newValue);
                interfaceC1098u0A.Jd(e02, oldValue, newValue, i11);
                break;
        }
        InterfaceC1096t0 interfaceC1096t0 = (InterfaceC1096t0) g.a.f8386a.c(InterfaceC1096t0.class);
        if (interfaceC1096t0 != null) {
            interfaceC1096t0.updateEVState(i10);
        }
        V3.B.impl().ifPresent(new T0(new O1.l(2), 10));
        if (this.mCurrentMode == 169) {
            X3.c.impl().ifPresent(new C0690h1(new u(i10, componentData, zVar), 8));
        } else {
            InterfaceC1094s0.impl().ifPresent(new N0(new C1316p(1, componentData, zVar), 18));
        }
    }

    @Override // i2.InterfaceC2753i
    public final void onZoomItemSlideOn(int index, boolean largeShow, int feedback) {
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int newMode, List<Completable> animateInElements, int resetType) {
        super.provideAnimateElement(newMode, animateInElements, resetType);
        if (resetType != 2) {
            onBackEvent(5);
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void register(S3.f modeCoordinator) {
        kotlin.jvm.internal.l.f(modeCoordinator, "modeCoordinator");
        super.register(modeCoordinator);
        ((S3.g) modeCoordinator).a(V3.C.class, this);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f modeCoordinator) {
        kotlin.jvm.internal.l.f(modeCoordinator, "modeCoordinator");
        super.unRegister(modeCoordinator);
        ((S3.g) modeCoordinator).b(V3.C.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View v2, Bundle savedInstanceState) {
        super.updateView(v2, savedInstanceState);
        if (v2 == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = v2.getLayoutParams();
        kotlin.jvm.internal.l.d(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        Rect rectI = com.android.camera.data.data.v.i();
        marginLayoutParams.height = rectI.height();
        marginLayoutParams.width = rectI.width();
        marginLayoutParams.topMargin = rectI.top;
        marginLayoutParams.setMarginStart(rectI.left);
        v2.setLayoutParams(marginLayoutParams);
    }

    @Override // i2.InterfaceC2753i
    public final void onManuallyDataChanged(String newValue, int action) {
        String str = this.d;
        if (kotlin.jvm.internal.l.a(str, "attr_slide_bokeh_ratio")) {
            InterfaceC1098u0.impl().ifPresent(new C0591m(new V2.d(newValue, 1), 13));
        } else if (kotlin.jvm.internal.l.a(str, "attr_slide_focus_position")) {
            C1289b0 c1289b0 = (C1289b0) Z.a.a().v(C1289b0.class);
            if (c1289b0 != null) {
                c1289b0.setComponentValue(this.mCurrentMode, newValue);
            }
            E0 e02 = (E0) Z.a.a().v(E0.class);
            E0 e03 = (E0) Z.a.a().v(E0.class);
            String strValueOf = String.valueOf(e03 != null ? e03.getComponentValue(this.mCurrentMode) : null);
            if (kotlin.jvm.internal.l.a(newValue, SessionDescription.SUPPORTED_SDP_VERSION)) {
                kotlin.jvm.internal.l.c(e02);
                e02.setComponentValue(this.mCurrentMode, "1000");
            } else {
                kotlin.jvm.internal.l.c(e02);
                e02.setComponentValue(this.mCurrentMode, "10");
            }
            V3.B.impl().ifPresent(new C0736w(new w(e02, newValue, strValueOf), 15));
        }
        InterfaceC1086o.impl().ifPresent(new C0592m0(new K4.q(2), 7));
    }
}
