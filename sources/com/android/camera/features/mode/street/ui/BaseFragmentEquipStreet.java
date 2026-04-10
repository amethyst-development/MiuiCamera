package com.android.camera.features.mode.street.ui;

import A.C0589l2;
import A.C0655z;
import A.M;
import A.N0;
import A.N2;
import A.O;
import A.S;
import A.W3;
import A.Z3;
import A3.C0671c2;
import A3.C0684g;
import A3.C0736w;
import A3.C0741x1;
import C3.C0774b;
import Eg.B;
import F1.C0862a;
import K4.q;
import K4.t;
import M.i;
import O1.C0967a;
import O1.C0968b;
import O1.C0969c;
import O1.d;
import O1.e;
import O1.f;
import O1.j;
import O1.k;
import O1.m;
import Ui.g;
import V3.H;
import V3.InterfaceC1065d0;
import V3.InterfaceC1088p;
import V3.InterfaceC1108z0;
import V3.Y;
import V3.Z;
import V3.j1;
import V3.n1;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;
import androidx.fragment.app.FragmentActivity;
import b0.C1329w;
import cc.C1439d;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.ActivityBase;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.data.data.h;
import com.android.camera.log.DumpTrace;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.loader.base.StartControl;
import com.android.camera.ui.CameraSnapView;
import com.android.camera.ui.j0;
import f0.d0;
import f0.u0;
import f0.v0;
import io.reactivex.Completable;
import java.util.List;
import java.util.Optional;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import miuix.animation.ITouchStyle;
import miuix.animation.listener.TransitionListener;
import o3.o;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\b&\u0018\u0000 d2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001dB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u001cH\u0014J(\u0010#\u001a\u00020!2\u0006\u0010$\u001a\u00020\u00172\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&2\u0006\u0010(\u001a\u00020\u0017H\u0017J\b\u0010)\u001a\u00020!H\u0016J \u0010*\u001a\u00020!2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0014J\b\u00101\u001a\u00020!H\u0002J\u0010\u00102\u001a\u00020!2\u0006\u00103\u001a\u00020\u0017H\u0016J\u0010\u00104\u001a\u0002002\u0006\u00105\u001a\u00020\u0017H\u0016J\u0010\u00106\u001a\u00020!2\u0006\u0010\"\u001a\u00020\u001cH\u0017J\b\u00107\u001a\u000200H\u0016J\b\u00108\u001a\u000200H\u0016J\b\u00109\u001a\u000200H\u0016J\u000f\u0010:\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0002\u0010;J\b\u0010<\u001a\u000200H\u0016J\b\u0010=\u001a\u00020!H\u0016J\b\u0010>\u001a\u00020!H\u0016J\u0010\u0010?\u001a\u00020!2\u0006\u0010@\u001a\u00020AH\u0016J\u0010\u0010B\u001a\u00020!2\u0006\u0010@\u001a\u00020AH\u0016J\b\u0010C\u001a\u00020!H\u0016J\b\u0010D\u001a\u00020!H\u0016J\b\u0010E\u001a\u00020!H\u0016J\b\u0010F\u001a\u00020!H\u0016J\u0010\u0010G\u001a\u00020!2\u0006\u0010H\u001a\u00020IH\u0014J\u0010\u0010J\u001a\u00020!2\u0006\u0010H\u001a\u00020IH\u0014J*\u0010K\u001a\u00020!2\b\u0010L\u001a\u0004\u0018\u00010M2\u0006\u0010N\u001a\u0002002\u0006\u0010O\u001a\u00020\u00172\u0006\u0010P\u001a\u000200H\u0016J\u0010\u0010Q\u001a\u00020!2\u0006\u0010R\u001a\u000200H\u0016J\u0010\u0010S\u001a\u00020!2\u0006\u0010T\u001a\u00020\u0017H\u0016J \u0010U\u001a\u00020!2\u0006\u0010V\u001a\u0002002\u0006\u0010W\u001a\u0002002\u0006\u0010T\u001a\u00020\u0017H\u0002J\u0010\u0010X\u001a\u00020!2\u0006\u0010V\u001a\u000200H\u0002J\u0018\u0010Y\u001a\u00020!2\u0006\u0010V\u001a\u0002002\u0006\u0010T\u001a\u00020\u0017H\u0002J\b\u0010Z\u001a\u00020!H\u0002J\u0018\u0010[\u001a\u00020!2\u0006\u0010V\u001a\u0002002\u0006\u0010T\u001a\u00020\u0017H\u0002J\u0010\u0010\\\u001a\u00020!2\u0006\u0010]\u001a\u000200H\u0016J\b\u0010^\u001a\u00020!H\u0016J\b\u0010_\u001a\u00020!H&J\b\u0010`\u001a\u00020!H&J\b\u0010a\u001a\u00020!H&J\u0010\u0010b\u001a\u00020!2\u0006\u0010c\u001a\u000200H\u0016R\u0014\u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006e"}, d2 = {"Lcom/android/camera/features/mode/street/ui/BaseFragmentEquipStreet;", "Lcom/android/camera/features/mode/street/ui/BaseFragmentStreetZoomRing;", "Lcom/android/camera/protocol/protocols/EquipStreetProtocol;", "Lcom/android/camera/protocol/protocols/HandleBackTrace;", "Lcom/android/camera/ui/SnapListener;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "mMenuBt", "Landroid/widget/TextView;", "mCloseBt", "Landroid/widget/ImageView;", "mShutterButton", "Lcom/android/camera/ui/CameraSnapView;", "mEquipStreetBgView", "Lcom/android/camera/ui/IEquipStreetBgView;", "mThumbnailImage", "mComponentConfigCvType", "Lcom/android/camera/data/data/config/ComponentConfigCvType;", "mFilterHint", "mAnimatorSet", "Landroid/animation/AnimatorSet;", "mAnimatorState", "", "mCurrentState", "mLottieAnimationView", "Lcom/airbnb/lottie/LottieAnimationView;", "mAnimatorLayout", "Landroid/view/View;", "mEquipStreetLayout", "getLogTag", "", "initView", "", "v", "provideAnimateElement", "newMode", "animateInElements", "", "Lio/reactivex/Completable;", "resetType", "onResume", "addExtraExclusionRequest", "ui", "Lcom/android/camera/protocol/protocols/IFeatureUI;", "requests", "Lcom/android/camera/load/FeatureUIRequests;", "load", "", "initThumbLayout", "notifyAfterFrameAvailable", "arrivedType", "onBackEvent", "callingFrom", "onClick", "canSnap", "blockSnap", "isFeatureEnable", "canMultiCaptureByStableCondition", "()Ljava/lang/Boolean;", "canMultiCaptureByRunningCondition", "onSnapPrepare", "onSnapClick", "onTrackSnapTaken", "time", "", "onTrackSnapMissTaken", "onSnapLongPress", "onSnapDragging", "onSnapLongPressCancelOut", "onSnapLongPressCancelIn", "register", "modeCoordinator", "Lcom/android/camera/protocol/ModeCoordinator;", "unRegister", "updateThumbnail", "thumbnail", "Lcom/android/camera/Thumbnail;", "animation", "abInThumbnailHashCode", "needUpdateViewIfNull", "showEnterAnimater", "needAlphaIn", "showExitAnimater", "mode", "toAnimater", "isEnter", "needAlpha", "onAllAnimateEnd", "onAlphaInEnd", "toAlphaOutAnimater", "changeMode", "changeViewAccessibility", "enable", "updateEquipStreetUI", "updateFocusButton", "updateEVButton", "updateFilterButton", "updateFilterHint", "show", "Companion", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BaseFragmentEquipStreet extends BaseFragmentStreetZoomRing implements H, Y, j0, View.OnClickListener {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public View f13212V;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public TextView f13213m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ImageView f13214n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public CameraSnapView f13215o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public com.android.camera.ui.H f13216p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ImageView f13217q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public C1329w f13218r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ImageView f13219s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public AnimatorSet f13220t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f13221u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f13222w = -1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public LottieAnimationView f13223x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public View f13224y;

    public static final class a extends TransitionListener {
        @Override // miuix.animation.listener.TransitionListener
        public final void onBegin(Object toTag) {
            l.f(toTag, "toTag");
            if ((toTag instanceof ITouchStyle.TouchType) && toTag == ITouchStyle.TouchType.DOWN) {
                C1439d.f().k();
            }
        }
    }

    public static final void We(BaseFragmentEquipStreet baseFragmentEquipStreet, boolean z4, int i10) {
        Camera camera;
        if (baseFragmentEquipStreet.isAdded()) {
            Log.d(baseFragmentEquipStreet.TAG, O.b("onAlphaInEnd  isEnter is ", z4), new Object[0]);
            if (z4) {
                LottieAnimationView lottieAnimationView = baseFragmentEquipStreet.f13223x;
                l.c(lottieAnimationView);
                lottieAnimationView.playAnimation();
                View view = baseFragmentEquipStreet.f13212V;
                l.c(view);
                view.setVisibility(0);
            } else {
                View view2 = baseFragmentEquipStreet.f13212V;
                l.c(view2);
                view2.setVisibility(8);
            }
            if (z4) {
                Z.a.f().Y(229);
                FragmentActivity activity = baseFragmentEquipStreet.getActivity();
                camera = activity instanceof Camera ? (Camera) activity : null;
                l.c(camera);
                camera.ac(StartControl.create(229).setResetType(8).setNeedBlurAnimation(true).setViewConfigType(2));
                return;
            }
            if (i10 == 160) {
                i10 = 225;
            }
            Z.a.f().Y(i10);
            FragmentActivity activity2 = baseFragmentEquipStreet.getActivity();
            camera = activity2 instanceof Camera ? (Camera) activity2 : null;
            l.c(camera);
            camera.ac(StartControl.create(i10).setResetType(8).setNeedBlurAnimation(true).setViewConfigType(2));
        }
    }

    public static final void ke(BaseFragmentEquipStreet baseFragmentEquipStreet, boolean z4) {
        if (baseFragmentEquipStreet.isAdded()) {
            Log.d(baseFragmentEquipStreet.TAG, "onAllAnimateEnd  isEnter is " + z4 + "  " + DumpTrace.getCallers(6), new Object[0]);
            if (z4) {
                View view = baseFragmentEquipStreet.f13224y;
                l.c(view);
                view.setVisibility(8);
            }
        }
    }

    @Override // V3.H
    public final void Y5(int i10) {
        if (this.f13224y == null) {
            return;
        }
        mf(i10, false, false);
    }

    @Override // com.android.camera.fragment.BaseFragment
    public final void addExtraExclusionRequest(InterfaceC1065d0 ui2, o requests, boolean z4) {
        l.f(ui2, "ui");
        l.f(requests, "requests");
        super.addExtraExclusionRequest(ui2, requests, z4);
        if (!z4) {
            requests.c(-1, -1, 24);
            return;
        }
        int iY5 = ui2.y5(8);
        requests.c(11, ui2.y5(11) + iY5, 24);
        requests.c(7, ui2.y5(7) + iY5, 24);
    }

    @Override // com.android.camera.ui.j0
    public final boolean blockSnap() {
        return false;
    }

    @Override // com.android.camera.ui.j0
    public final boolean canMultiCaptureByRunningCondition() {
        return false;
    }

    @Override // com.android.camera.ui.j0
    public final Boolean canMultiCaptureByStableCondition() {
        return null;
    }

    @Override // V3.H
    public final void db() {
        if (this.f13224y == null) {
            return;
        }
        mf(160, true, true);
    }

    @Override // V3.H
    public final void fi() {
        if (this.mCurrentMode != 229) {
            return;
        }
        boolean z4 = this.f13222w == 1 && ((Boolean) InterfaceC1065d0.impl().map(new d(new C0774b(1), 0)).orElse(Boolean.FALSE)).booleanValue();
        rf(z4);
        n1.impl().ifPresent(new N0(new j(z4), 9));
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public String getLogTag() {
        return "FragmentEquipStreet";
    }

    @Override // com.android.camera.features.mode.street.ui.BaseFragmentStreetZoomRing, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public void initView(View v2) {
        l.f(v2, "v");
        super.initView(v2);
        this.f13212V = v2.findViewById(R.id.equip_street_container);
        this.f13224y = v2.findViewById(R.id.layout_enter_or_exit_animation);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) v2.findViewById(R.id.equipstreet_hint_view);
        this.f13223x = lottieAnimationView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setScale(0.3f);
        }
        LottieAnimationView lottieAnimationView2 = this.f13223x;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setAnimation(R.raw.equipstreet_animate);
        }
        this.f13220t = new AnimatorSet();
        this.f13218r = (C1329w) Z.a.a().v(C1329w.class);
        View viewFindViewById = v2.findViewById(R.id.equip_street_top_menu);
        l.d(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        this.f13213m = (TextView) viewFindViewById;
        View viewFindViewById2 = v2.findViewById(R.id.equip_street_top_close);
        l.d(viewFindViewById2, "null cannot be cast to non-null type android.widget.ImageView");
        this.f13214n = (ImageView) viewFindViewById2;
        this.f13217q = (ImageView) v2.findViewById(R.id.equip_street_thumbnail_image);
        this.f13219s = (ImageView) v2.findViewById(R.id.equip_street_filter_hint);
        ImageView imageView = this.f13217q;
        if (imageView != null) {
            imageView.setOnClickListener(this);
        }
        TextView textView = this.f13213m;
        l.c(textView);
        textView.setOnClickListener(this);
        ImageView imageView2 = this.f13214n;
        l.c(imageView2);
        imageView2.setOnClickListener(this);
        this.f13216p = (com.android.camera.ui.H) v2.findViewById(R.id.equip_street_bg_view);
        this.f13215o = (CameraSnapView) v2.findViewById(R.id.equip_street_bottom_shutter_button);
        i.k(new a(), this.f13213m, this.f13214n);
        CameraSnapView cameraSnapView = this.f13215o;
        if (cameraSnapView != null) {
            cameraSnapView.setRotation(90.0f);
        }
        CameraSnapView cameraSnapView2 = this.f13215o;
        if (cameraSnapView2 != null) {
            v0 v0VarB = v0.b(229);
            v0VarB.e = C0671c2.l(229, -1);
            v0VarB.d = false;
            v0VarB.f21979c = false;
            cameraSnapView2.setParameters(v0VarB);
        }
        ImageView imageView3 = this.f13219s;
        if (imageView3 != null) {
            imageView3.setColorFilter(Y.a.e(com.android.camera.data.data.o.x(), false));
        }
        CameraSnapView cameraSnapView3 = this.f13215o;
        if (cameraSnapView3 != null) {
            cameraSnapView3.setSnapListener(this);
        }
    }

    @Override // com.android.camera.ui.j0
    public final boolean isFeatureEnable() {
        return true;
    }

    public final void mf(int i10, boolean z4, boolean z7) {
        Log.d(this.TAG, M.f("toAnimater  isEnter is ", ",needAlpha is ", z4, z7), new Object[0]);
        if (z4) {
            View view = this.f13212V;
            l.c(view);
            view.setVisibility(8);
        }
        View view2 = this.f13224y;
        l.c(view2);
        view2.setVisibility(0);
        AnimatorSet animatorSet = this.f13220t;
        l.c(animatorSet);
        animatorSet.cancel();
        AnimatorSet animatorSet2 = this.f13220t;
        l.c(animatorSet2);
        animatorSet2.removeAllListeners();
        View view3 = this.f13224y;
        Property property = View.ALPHA;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration((!z4 || z7) ? 200 : 0);
        objectAnimatorOfFloat.setInterpolator(new g());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f13224y, (Property<View, Float>) property, 1.0f, 0.0f);
        objectAnimatorOfFloat2.setDuration(200L);
        objectAnimatorOfFloat2.setInterpolator(new g());
        if (z4) {
            objectAnimatorOfFloat2.setStartDelay(830L);
            AnimatorSet animatorSet3 = this.f13220t;
            l.c(animatorSet3);
            animatorSet3.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        } else {
            AnimatorSet animatorSet4 = this.f13220t;
            l.c(animatorSet4);
            animatorSet4.playSequentially(objectAnimatorOfFloat);
        }
        objectAnimatorOfFloat.addListener(new com.android.camera.features.mode.street.ui.a(this, z4, i10));
        AnimatorSet animatorSet5 = this.f13220t;
        l.c(animatorSet5);
        animatorSet5.addListener(new b(this, z4));
        AnimatorSet animatorSet6 = this.f13220t;
        l.c(animatorSet6);
        animatorSet6.start();
    }

    @Override // com.android.camera.features.mode.street.ui.BaseFragmentStreetZoomRing, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyAfterFrameAvailable(int arrivedType) {
        int i10 = 0;
        super.notifyAfterFrameAvailable(arrivedType);
        if (this.mCurrentMode == 229) {
            this.f13222w = 1;
            fi();
            return;
        }
        onBackEvent(5);
        View view = this.f13212V;
        l.c(view);
        view.setVisibility(8);
        View view2 = this.f13224y;
        l.c(view2);
        view2.setVisibility(0);
        View view3 = this.f13224y;
        l.c(view3);
        float alpha = view3.getAlpha();
        Log.d(this.TAG, S.e(alpha, "toAlphaOutAnimater alpha is "), new Object[0]);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f13224y, (Property<View, Float>) View.ALPHA, alpha, 0.0f);
        objectAnimatorOfFloat.setDuration((long) (200 * alpha));
        objectAnimatorOfFloat.setInterpolator(new g());
        objectAnimatorOfFloat.addListener(new m(this, i10));
        objectAnimatorOfFloat.start();
    }

    @Override // V3.Y
    public final boolean onBackEvent(int callingFrom) {
        if (callingFrom == 5) {
            AnimatorSet animatorSet = this.f13220t;
            if (animatorSet != null && animatorSet.isRunning()) {
                AnimatorSet animatorSet2 = this.f13220t;
                l.c(animatorSet2);
                animatorSet2.cancel();
            }
            InterfaceC1065d0.impl().ifPresent(new C0741x1(new C0967a(this, 0), 4));
            return false;
        }
        Optional<U> map = InterfaceC1065d0.impl().map(new C0969c(new B(1), 0));
        Boolean bool = Boolean.FALSE;
        if (((Boolean) map.orElse(bool)).booleanValue()) {
            j1.impl().filter(new e(new C0862a(1), 0)).ifPresent(new C0736w(new f(0), 5));
            return true;
        }
        if (!((Boolean) InterfaceC1065d0.impl().map(new O1.g(new q(1), 0)).orElse(bool)).booleanValue()) {
            return false;
        }
        InterfaceC1065d0.impl().ifPresent(new E3.b(new C0968b(0), 3));
        return false;
    }

    @Override // com.android.camera.features.mode.street.ui.BaseFragmentStreetZoomRing, android.view.View.OnClickListener
    @SuppressLint({"NonConstantResourceId"})
    public void onClick(View v2) {
        l.f(v2, "v");
        if (isEnableClick()) {
            switch (v2.getId()) {
                case R.id.equip_street_thumbnail_image /* 2131428039 */:
                    InterfaceC1088p.impl().ifPresent(new E3.b(new C0968b(1), 4));
                    L3.l.g().c("shot_thumbnail_gap");
                    break;
                case R.id.equip_street_top_close /* 2131428040 */:
                    V3.B.impl().ifPresent(new C0655z(new Bg.o(3), 9));
                    G4.a.f("attr_street_style", "normal", "click", "top_bar");
                    break;
                case R.id.equip_street_top_menu /* 2131428043 */:
                    j1 j1VarA = j1.a();
                    if (j1VarA != null && j1VarA.isShowing()) {
                        j1VarA.dismiss(2, 6);
                    } else {
                        InterfaceC1065d0.impl().ifPresent(new N0(new O1.l(0), 8));
                        InterfaceC1065d0.impl().ifPresent(new C0684g(27));
                        G4.a.f("menu_more", null, "click", "none");
                    }
                    break;
                case R.id.eme /* 2131429368 */:
                    super.onClick(v2);
                    break;
            }
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        Context context = getContext();
        ActivityBase activityBase = context instanceof ActivityBase ? (ActivityBase) context : null;
        l.c(activityBase);
        if (activityBase.nj()) {
            Log.d(this.TAG, "initThumbLayout return cause shouldClearThumbnail", new Object[0]);
            activityBase.Vi().g(null, true, false, true);
        } else {
            if (!N3.d.d() || activityBase.f12004s0) {
                return;
            }
            Log.d(this.TAG, "initThumbLayout return cause isNotNewCTAShowing", new Object[0]);
            activityBase.Vi().c();
        }
    }

    @Override // com.android.camera.ui.j0
    public final void onSnapClick() {
        if (isEnableClick()) {
            Optional<InterfaceC1088p> optionalImpl = InterfaceC1088p.impl();
            if (!optionalImpl.isPresent()) {
                Log.w(this.TAG, "onSnapClick: no camera action", new Object[0]);
                return;
            }
            InterfaceC1108z0 interfaceC1108z0A = InterfaceC1108z0.a();
            if (interfaceC1108z0A != null && interfaceC1108z0A.S2()) {
                Log.d(this.TAG, "onSnapClick: mode changing.", new Object[0]);
                return;
            }
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.a6()) {
                if (Z3.a.c()) {
                    Log.w(this.TAG, "onSnapClick: down capturing", new Object[0]);
                } else if (Z3.a.a()) {
                    Log.w(this.TAG, "onSnapClick: down block snap", new Object[0]);
                    return;
                }
            } else if (Z3.a.a()) {
                Log.w(this.TAG, "onSnapClick: block snap", new Object[0]);
                return;
            }
            LogU.i(this.TAG, "onSnapClick");
            e0.q qVarF = Z.a.f();
            Boolean boolValueOf = Boolean.valueOf(h.A0(qVarF.B(qVarF.f21573r)));
            e0.q qVarF2 = Z.a.f();
            N9.f.i(16, boolValueOf, Integer.valueOf(qVarF2.B(qVarF2.f21573r)), Integer.valueOf(F3.f.T().f2680a.f2662a), Long.valueOf(System.currentTimeMillis()));
            optionalImpl.get().onShutterButtonClick(10);
        }
    }

    @Override // com.android.camera.ui.j0
    public final void onSnapDragging() {
    }

    @Override // com.android.camera.ui.j0
    public final void onSnapLongPress() {
    }

    @Override // com.android.camera.ui.j0
    public final void onSnapLongPressCancelIn() {
        if (isEnableClick()) {
            Optional<InterfaceC1088p> optionalImpl = InterfaceC1088p.impl();
            if (optionalImpl.isPresent()) {
                Log.d(this.TAG, "onSnapLongPressCancelIn", new Object[0]);
                optionalImpl.get().onShutterButtonLongClickCancel(true);
                if (this.mCurrentMode == 229) {
                    onSnapClick();
                }
            }
        }
    }

    @Override // com.android.camera.ui.j0
    public final void onSnapLongPressCancelOut() {
    }

    @Override // com.android.camera.ui.j0
    public final void onSnapPrepare() {
    }

    @Override // com.android.camera.ui.j0
    public final void onTrackSnapMissTaken(long time) {
    }

    @Override // com.android.camera.ui.j0
    public final void onTrackSnapTaken(long time) {
    }

    @Override // com.android.camera.features.mode.street.ui.BaseFragmentStreetZoomRing, com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    @SuppressLint({"ClickableViewAccessibility"})
    public final void provideAnimateElement(int newMode, List<Completable> animateInElements, int resetType) {
        super.provideAnimateElement(newMode, animateInElements, resetType);
        String str = this.TAG;
        StringBuilder sbB = C0589l2.b(resetType, newMode, "provideAnimateElement  resetType is ", ", oldMode is ", ", newMode is ");
        sbB.append(newMode);
        Log.d(str, sbB.toString(), new Object[0]);
        if (resetType == 4 && newMode != 229) {
            onBackEvent(5);
            return;
        }
        if (this.f13221u != 1 && newMode == 229 && newMode == 229) {
            AnimatorSet animatorSet = this.f13220t;
            if (animatorSet != null && animatorSet.isRunning()) {
                AnimatorSet animatorSet2 = this.f13220t;
                l.c(animatorSet2);
                animatorSet2.cancel();
            }
            View view = this.f13224y;
            l.c(view);
            view.setVisibility(8);
            View view2 = this.f13212V;
            l.c(view2);
            view2.setVisibility(0);
        }
        onBackEvent(4);
        String str2 = (String) Z.impl().map(new t(new Bg.o(4), 1)).orElse(null);
        Log.d(this.TAG, N2.g("handleColor = ", str2), new Object[0]);
        if (str2 == null) {
            str2 = "1B";
        }
        com.android.camera.ui.H h10 = this.f13216p;
        l.c(h10);
        h10.setTheme(str2);
        Object objV = Z.a.i().v(u0.class);
        l.c(objV);
        v0 v0Var = ((u0) objV).b;
        if (v0Var != null && this.mCurrentMode == 229) {
            Rect rectD = v0Var.d();
            com.android.camera.ui.H h11 = this.f13216p;
            l.c(h11);
            l.c(rectD);
            h11.a(C3294f.f28100f, rectD);
            Object obj = this.f13216p;
            l.c(obj);
            ((View) obj).setOnTouchListener(new k(rectD, 0));
            ImageView imageView = this.f13219s;
            l.c(imageView);
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            l.d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = rectD.bottom - getResources().getDimensionPixelSize(R.dimen.bf6);
            layoutParams2.leftMargin = rectD.right - getResources().getDimensionPixelSize(R.dimen.bf6);
            ImageView imageView2 = this.f13219s;
            l.c(imageView2);
            imageView2.setLayoutParams(layoutParams2);
        }
        this.f13222w = -1;
        fi();
    }

    @Override // V3.H
    public void q0(W3 w32, boolean z4, int i10, boolean z7) {
        if (isAdded()) {
            Context context = getContext();
            ActivityBase activityBase = context instanceof ActivityBase ? (ActivityBase) context : null;
            if (Z.a.f().f21572q) {
                if (i10 != (activityBase != null ? activityBase.hashCode() : 0)) {
                    return;
                }
            }
            l.c(activityBase);
            Z3 z3Vi = activityBase.Vi();
            l.e(z3Vi, "getThumbnailUpdater(...)");
            if (z3Vi.f224a != w32) {
                z3Vi.g(w32, false, false, true);
                Log.d(this.TAG, "inconsistent thumbnail", new Object[0]);
            }
            if (w32 == null) {
                if (z7) {
                    Log.d(this.TAG, "updateThumbnail: remove image", new Object[0]);
                    ImageView imageView = this.f13217q;
                    l.c(imageView);
                    imageView.setImageDrawable(null);
                    return;
                }
                return;
            }
            w32.n();
            Log.d(this.TAG, "updateThumbnail: update image: " + w32, new Object[0]);
            ImageView imageView2 = this.f13217q;
            l.c(imageView2);
            imageView2.setImageBitmap(w32.b);
            if (z4) {
                ImageView imageView3 = this.f13217q;
                l.c(imageView3);
                imageView3.setAlpha(0.3f);
                ImageView imageView4 = this.f13217q;
                l.c(imageView4);
                imageView4.setScaleX(1.3f);
                ImageView imageView5 = this.f13217q;
                l.c(imageView5);
                imageView5.setScaleY(1.3f);
                ImageView imageView6 = this.f13217q;
                l.c(imageView6);
                ViewCompat.animate(imageView6).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setListener(new ViewPropertyAnimatorListenerAdapter() { // from class: com.android.camera.features.mode.street.ui.BaseFragmentEquipStreet$updateThumbnail$1
                    @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                    public final void onAnimationCancel(View view) {
                        l.f(view, "view");
                        super.onAnimationCancel(view);
                        BaseFragmentEquipStreet baseFragmentEquipStreet = this.f13225a;
                        ImageView imageView7 = baseFragmentEquipStreet.f13217q;
                        l.c(imageView7);
                        imageView7.setAlpha(1.0f);
                        ImageView imageView8 = baseFragmentEquipStreet.f13217q;
                        l.c(imageView8);
                        imageView8.setScaleX(1.0f);
                        ImageView imageView9 = baseFragmentEquipStreet.f13217q;
                        l.c(imageView9);
                        imageView9.setScaleY(1.0f);
                    }
                }).setDuration(80L).start();
            }
        }
    }

    @Override // com.android.camera.features.mode.street.ui.BaseFragmentStreetZoomRing, com.android.camera.fragment.AbstractFragment
    public final void register(S3.f modeCoordinator) {
        l.f(modeCoordinator, "modeCoordinator");
        super.register(modeCoordinator);
        ((S3.g) modeCoordinator).a(H.class, this);
        registerBackStack(this);
    }

    public void rf(boolean z4) {
        boolean zI;
        if (z4) {
            Object objV = Z.a.i().v(d0.class);
            l.c(objV);
            zI = ((d0) objV).i(229);
        } else {
            zI = false;
        }
        ImageView imageView = this.f13219s;
        l.c(imageView);
        imageView.setVisibility(zI ? 0 : 4);
    }

    @Override // com.android.camera.features.mode.street.ui.BaseFragmentStreetZoomRing, com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f modeCoordinator) {
        l.f(modeCoordinator, "modeCoordinator");
        super.unRegister(modeCoordinator);
        ((S3.g) modeCoordinator).b(H.class, this);
        unRegisterBackStack(this);
    }
}
