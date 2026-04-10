package com.android.camera.fragment;

import A.C0535a3;
import A.C0542c0;
import A.C0602o0;
import A.C0628t2;
import A.E0;
import A.E1;
import A.H0;
import A.J2;
import A.RunnableC0532a0;
import A.W2;
import A.Z;
import A3.C0682f1;
import Eg.V;
import P5.C0998h;
import S3.g;
import V3.InterfaceC1072h;
import V3.InterfaceC1087o0;
import V3.InterfaceC1103x;
import V3.L0;
import V3.X;
import V3.Y;
import V3.c1;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.camera2.params.MeteringRectangle;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Pair;
import android.util.Size;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.ActivityBase;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.cinematicfocus.CinematicFocusView;
import com.android.camera.effect.EffectController;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.module.BaseModule;
import com.android.camera.ui.AfRegionsView;
import com.android.camera.ui.AutoFocusGridView;
import com.android.camera.ui.C1572c0;
import com.android.camera.ui.FaceView;
import com.android.camera.ui.FocusView;
import com.android.camera.ui.InterfaceC1593y;
import com.android.camera.ui.ShapeBackGroundView;
import com.android.camera.ui.StrokeAdaptiveTextView;
import com.android.camera.ui.V6EffectCropView;
import com.android.camera.ui.drawable.focus.trackfocus.TrackFocusView;
import com.android.camera.ui.v0;
import com.android.camera.ui.z0;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import f0.u0;
import g6.C2634a;
import i5.C2757b;
import i5.C2758c;
import i5.C2759d;
import io.reactivex.Completable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import s0.C3290b;
import s0.C3294f;
import s0.C3299k;
import w7.C3593b;
import w7.C3594c;
import x3.C3615a;
import x3.C3616b;
import x3.C3619e;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentMainContent extends BaseFragment implements InterfaceC1087o0, Y {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public StrokeAdaptiveTextView f13363V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public C1572c0 f13364W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f13366a;
    public ShapeBackGroundView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ShapeBackGroundView f13367c;
    public ShapeBackGroundView d;
    public ShapeBackGroundView e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public FaceView f13368f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public FocusView f13369g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TrackFocusView f13370h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CinematicFocusView f13371i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public AfRegionsView f13372j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public AutoFocusGridView f13373k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C3616b f13374l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public V6EffectCropView f13375m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ViewGroup f13376n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public C0602o0 f13378p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f13379q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f13381s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ImageView f13382t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f13383u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f13384w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f13385x;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Handler f13377o = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f13380r = -1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final RectF f13386y = new RectF();

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public int f13365Y = 2;

    public class a implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f13387a;

        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            Integer num;
            InterfaceC1072h interfaceC1072hA;
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1 && System.currentTimeMillis() - this.f13387a <= 800 && (interfaceC1072hA = InterfaceC1072h.a()) != null) {
                    return interfaceC1072hA.handleBackStackFromTapDown((int) motionEvent.getX(), (int) motionEvent.getY());
                }
                return false;
            }
            FragmentMainContent fragmentMainContent = FragmentMainContent.this;
            if (!fragmentMainContent.isEnableClick() || (num = (Integer) fragmentMainContent.e.getTag()) == null) {
                return false;
            }
            int i10 = C3290b.i();
            int y10 = (int) motionEvent.getY();
            int i11 = C3294f.f28100f;
            if (y10 > i11 - i10 || y10 < i11 - num.intValue()) {
                return false;
            }
            this.f13387a = System.currentTimeMillis();
            return true;
        }
    }

    public static void ud(InterfaceC1593y interfaceC1593y, int i10, int i11) {
        if (i10 == 1) {
            interfaceC1593y.d(i11);
            return;
        }
        if (i10 == 2) {
            interfaceC1593y.b();
        } else if (i10 == 3) {
            interfaceC1593y.c();
        } else {
            if (i10 != 4) {
                return;
            }
            interfaceC1593y.a();
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportFacePossEnable", type = 2)
    public final void Ac() {
        if (Z.a.f().J()) {
            return;
        }
        ViewStub viewStub = (ViewStub) this.f13376n.findViewById(R.id.face_anim_stub);
        if (viewStub != null) {
            viewStub.inflate();
        }
        if (C0998h.O0(F3.f.T().P())) {
            this.f13374l = new C3616b((LottieAnimationView) this.f13376n.findViewById(R.id.face_beauty_animation_view));
        }
    }

    @Override // V3.InterfaceC1087o0
    public final void De(boolean z4) {
        FaceView faceView = this.f13368f;
        if (faceView != null) {
            int i10 = this.mCurrentMode;
            faceView.setSkipDraw(i10 == 227 || i10 == 183 || i10 == 190 || z4);
        }
    }

    @Override // V3.InterfaceC1087o0
    @JacocoForceIgnore
    public final void E3() {
        V6EffectCropView v6EffectCropView = this.f13375m;
        if (v6EffectCropView != null) {
            if (EffectController.q().D(EffectController.q().k()) || com.android.camera.data.data.v.e0()) {
                v6EffectCropView.d();
            } else {
                v6EffectCropView.c();
            }
        }
    }

    @Override // V3.InterfaceC1087o0
    public final boolean E7() {
        V6EffectCropView v6EffectCropView = this.f13375m;
        return v6EffectCropView != null && v6EffectCropView.f16741j;
    }

    @Override // V3.InterfaceC1087o0
    @JacocoForceIgnore
    public final boolean F9() {
        return this.f13368f.d;
    }

    @Override // V3.InterfaceC1087o0
    public final void Fg() {
        wc();
    }

    public final void Gd() {
        if (com.android.camera.data.data.v.Y()) {
            C0602o0 c0602o0 = this.f13378p;
            if (c0602o0 == null) {
                this.f13378p = new C0602o0(C3294f.z() ? C3294f.f28108n : isLandScape());
                return;
            } else {
                c0602o0.c(C3294f.z() ? C3294f.f28108n : isLandScape());
                return;
            }
        }
        C0602o0 c0602o02 = this.f13378p;
        if (c0602o02 != null) {
            Disposable disposable = c0602o02.d;
            if (disposable != null && !disposable.isDisposed()) {
                c0602o02.d.dispose();
                c0602o02.d = null;
            }
            this.f13378p = null;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // V3.InterfaceC1087o0
    public final boolean Hb(P5.J[] jArr, C3619e c3619e, Rect rect, Rect rect2) {
        int i10;
        boolean z4;
        if (this.f13368f == null) {
            return false;
        }
        if (this.f13374l != null) {
            if (jArr != null && jArr.length > 0 && c3619e != null && ((this.mCurrentMode == 163 || com.android.camera.data.data.j.A()) && ((Z.a.f().K() || C3290b.Z()) && !Z.a.f().J()))) {
                J2 j2B = ((ActivityBase) getContext()).B();
                j2B.getClass();
                Size size = new Size(j2B.f77s, j2B.f78t);
                C3616b c3616b = this.f13374l;
                FaceView faceView = this.f13368f;
                P5.J j10 = jArr[0];
                faceView.getClass();
                RectF rectF = new RectF();
                Matrix matrix = faceView.f16147h;
                matrix.reset();
                Matrix matrix2 = faceView.f16145g;
                matrix2.reset();
                Xb.H.d(matrix, rect, rect2);
                C0535a3.z(matrix2, faceView.f16139c, faceView.f16136a, size.getWidth(), size.getHeight(), faceView.getWidth() / 2, faceView.getHeight() / 2, rect.width(), rect.height());
                rectF.set(j10.f6777a);
                matrix.mapRect(rectF);
                matrix2.mapRect(rectF);
                c3616b.d = size;
                c3616b.b = rectF;
                Matrix matrix3 = new Matrix();
                matrix3.reset();
                matrix3.mapRect(c3616b.b);
                matrix3.postScale(1.8f, 1.8f, c3616b.b.centerX(), c3616b.b.centerY());
                RectF rectF2 = c3616b.f29995c;
                rectF2.set(c3616b.b);
                matrix3.mapRect(rectF2);
                LottieAnimationView lottieAnimationView = c3616b.f29994a;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) lottieAnimationView.getLayoutParams();
                layoutParams.leftMargin = (int) rectF2.left;
                layoutParams.topMargin = (int) rectF2.top;
                layoutParams.width = (int) rectF2.width();
                layoutParams.height = (int) rectF2.height();
                lottieAnimationView.setLayoutParams(layoutParams);
                int i11 = -c3619e.f30000a;
                int i12 = i11 + 90;
                if (C3290b.Z() && !C3290b.X()) {
                    i12 = i11 - 90;
                }
                lottieAnimationView.setRotation(i12);
                if (!lottieAnimationView.isAnimating()) {
                    if ((c3616b.b.width() * c3616b.b.height()) / (c3616b.d.getHeight() * c3616b.d.getWidth()) > 0.5f) {
                        z4 = true;
                    } else {
                        RectF rectF3 = new RectF();
                        rectF3.set(com.android.camera.data.data.v.h());
                        RectF rectF4 = new RectF();
                        rectF4.set(c3616b.b);
                        rectF4.offset(rectF3.left, rectF3.top);
                        rectF4.inset(-10.0f, -10.0f);
                        z4 = !rectF3.contains(rectF4);
                    }
                    if (!z4 && c3616b.e && C3616b.a()) {
                        lottieAnimationView.setVisibility(0);
                        lottieAnimationView.setAnimation(R.raw.face_beauty_animation);
                        lottieAnimationView.playAnimation();
                    }
                }
            } else if (this.f13374l.f29994a.getVisibility() == 0) {
                this.f13374l.f29994a.setVisibility(8);
            }
        }
        if (this.mCurrentMode == 166 || Z.a.f().N()) {
            Log.d(this.TAG, "panorama mode or isIntentIDPhoto, return false", new Object[0]);
            return false;
        }
        boolean zNc = Nc();
        RectF rectF5 = this.f13386y;
        if (zNc) {
            rectF5.set(0.0f, 0.0f, 0.0f, 0.0f);
            return false;
        }
        this.f13368f.r(jArr, rect, rect2, this.mCurrentMode != 224);
        rectF5.set(this.f13368f.getFaceViewRect());
        C0602o0 c0602o0 = this.f13378p;
        if (c0602o0 != null) {
            int i13 = this.mCurrentMode;
            if (!com.android.camera.data.data.v.L(i13)) {
                if (jArr == null || jArr.length <= 0) {
                    i10 = 0;
                } else {
                    int i14 = c0602o0.f348c;
                    float f10 = i14 < 0 ? c0602o0.b[c0602o0.b(com.android.camera.data.data.h.J(i13))] : c0602o0.b[i14];
                    float f11 = 0.12962963f * f10;
                    float f12 = f10 < 1.0f ? 0.013f : 0.0f;
                    int iHeight = rect.height();
                    i10 = 0;
                    for (P5.J j11 : jArr) {
                        if (j11.f6777a != null) {
                            float fMin = Math.min(r11.width(), r10.f6777a.height()) / iHeight;
                            if (!c0602o0.f353j || fMin >= f11 - f12) {
                                i10++;
                            }
                        }
                    }
                }
                if (i10 != c0602o0.f349f || c0602o0.f350g) {
                    c0602o0.f350g = false;
                    c0602o0.a(i13, i10, false);
                }
            }
        }
        return true;
    }

    @Override // V3.InterfaceC1087o0
    public final void I3(boolean z4) {
        FocusView focusView = this.f13369g;
        if (focusView != null) {
            focusView.x(z4, z4);
        }
    }

    @Override // V3.InterfaceC1087o0
    public final boolean If(boolean z4) {
        FocusView focusView = this.f13369g;
        if (focusView == null) {
            return false;
        }
        if (!z4) {
            return focusView.f16258n0;
        }
        if (focusView.isShown() && focusView.f16267s) {
            return focusView.f16258n0 || !Jg.i.t(System.currentTimeMillis(), focusView.f16260o0, 1500L);
        }
        return false;
    }

    @Override // V3.InterfaceC1087o0
    public final void Kb() {
        boolean zZ0 = com.android.camera.data.data.h.Z0();
        FaceView faceView = this.f13368f;
        if (faceView != null) {
            faceView.setIsTrackEyeOn(zZ0);
        }
    }

    @Override // V3.InterfaceC1087o0
    public final void L8() {
        Looper looper;
        V6EffectCropView v6EffectCropView = this.f13375m;
        if (v6EffectCropView != null) {
            if (v6EffectCropView.f16742j0 == null) {
                v6EffectCropView.f16742j0 = new v0(v6EffectCropView, Looper.getMainLooper());
            }
            if (v6EffectCropView.f16740i0 == null) {
                L3.i iVarE = L3.l.g().e("animateThread");
                if (iVarE == null || (looper = iVarE.b) == null) {
                    HandlerThread handlerThread = new HandlerThread("animateThread");
                    v6EffectCropView.f16738h0 = handlerThread;
                    handlerThread.start();
                    looper = v6EffectCropView.f16738h0.getLooper();
                } else {
                    v6EffectCropView.f16738h0 = iVarE.f4726a;
                }
                v6EffectCropView.f16740i0 = new P5.Y(v6EffectCropView, looper, 2);
            }
        }
    }

    @Override // V3.InterfaceC1087o0
    public final int M3() {
        return this.f13369g.getFocusX();
    }

    @Override // V3.InterfaceC1087o0
    public final boolean Nc() {
        FocusView focusView = this.f13369g;
        return focusView != null && focusView.f16263q;
    }

    @Override // V3.InterfaceC1087o0
    public final boolean Ne() {
        P5.J[] jArr;
        FaceView faceView = this.f13368f;
        return (faceView == null || (jArr = faceView.f16153m) == null || jArr.length <= 0) ? false : true;
    }

    @Override // V3.InterfaceC1087o0
    public final boolean O8(boolean z4, @NonNull Point point) {
        ShapeBackGroundView shapeBackGroundView = this.d;
        if (shapeBackGroundView != null && this.e != null) {
            int currentMaskHeight = shapeBackGroundView.getCurrentMaskHeight() != 0 ? this.d.getCurrentMaskHeight() : this.d.getCurrentHeight();
            int currentMaskHeight2 = this.e.getCurrentMaskHeight() != 0 ? this.e.getCurrentMaskHeight() : this.e.getCurrentHeight();
            if (this.d.getTag() != null) {
                if (z4) {
                    point.x = ((Integer) this.d.getTag()).intValue();
                    point.y = ((Integer) this.e.getTag()).intValue();
                    return true;
                }
                point.x = currentMaskHeight;
                point.y = currentMaskHeight2;
                return true;
            }
            point.x = currentMaskHeight;
            point.y = currentMaskHeight2;
        }
        return false;
    }

    @Override // V3.InterfaceC1087o0
    public final void O9(ArrayList arrayList, boolean z4, boolean z7) {
        CinematicFocusView cinematicFocusView = this.f13371i;
        if (cinematicFocusView.f12778c) {
            if (arrayList.size() <= 0 || ((V.g) arrayList.get(0)).d.height() == 0 || ((V.g) arrayList.get(0)).d.width() == 0) {
                cinematicFocusView.setVisibility(8);
            } else {
                cinematicFocusView.setVisibility(0);
            }
            cinematicFocusView.b = arrayList;
            cinematicFocusView.invalidate();
        }
        Optional<c1> optionalImpl = c1.impl();
        Optional optionalD = g.a.f8386a.d(InterfaceC1103x.class);
        if (optionalD.isPresent() && ((InterfaceC1103x) optionalD.get()).needLockTip() && z4) {
            if (optionalImpl.isPresent()) {
                optionalImpl.get().alertRecommendDescTip("cinematic_desc", 0, R.string.f_h);
            }
            ((InterfaceC1103x) optionalD.get()).setNeedLockTip(false);
        }
        if (optionalD.isPresent() && ((InterfaceC1103x) optionalD.get()).needUnlockTip() && z7) {
            if (optionalImpl.isPresent()) {
                optionalImpl.get().alertRecommendDescTip("cinematic_desc", 0, R.string.f_t);
            }
            ((InterfaceC1103x) optionalD.get()).setNeedUnlockTip(false);
        }
    }

    @Override // V3.InterfaceC1087o0
    @JacocoIgnore(ignore = false, key = "supportCosmeticMirrorMode", type = 0)
    public final void P9(int i10) {
        this.f13368f.setFaceFeaturesDisplay(i10);
    }

    @Override // V3.InterfaceC1087o0
    public final void Q() {
        L0 l0A;
        StrokeAdaptiveTextView strokeAdaptiveTextView = this.f13363V;
        if (strokeAdaptiveTextView != null && strokeAdaptiveTextView.getVisibility() != 8) {
            this.f13363V.setVisibility(8);
        }
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.e.f4() || (l0A = L0.a()) == null) {
            return;
        }
        l0A.Q();
    }

    @Override // V3.InterfaceC1087o0
    public final void Rc(boolean z4) {
        V6EffectCropView v6EffectCropView = this.f13375m;
        if (v6EffectCropView != null) {
            if (!z4) {
                v6EffectCropView.c();
                return;
            }
            if (EffectController.q().D(EffectController.q().k()) || com.android.camera.data.data.v.e0()) {
                v6EffectCropView.d();
            }
        }
    }

    @Override // V3.InterfaceC1087o0
    public final void Rh() {
        FaceView faceView = this.f13368f;
        if (faceView == null || faceView.f16140c0 == 1) {
            return;
        }
        faceView.setRectState(1);
        FaceView.a aVar = faceView.f16148h0;
        aVar.removeMessages(1);
        aVar.sendEmptyMessage(3);
    }

    @Override // V3.InterfaceC1087o0
    public final void S9(boolean z4, boolean z7) {
        if (isAdded() && Xb.G.c()) {
            int iA = ((u0) Z.a.i().v(u0.class)).a(false);
            int i10 = this.mCurrentMode;
            boolean z10 = i10 == 254;
            boolean z11 = i10 == 226;
            boolean z12 = i10 == 229;
            boolean z13 = i10 == 227;
            boolean z14 = iA != 3;
            Rect rectP = null;
            if (z10 || z12 || z11 || z7 || (!(z13 || z14) || C3290b.b0() || C3290b.Z())) {
                C1572c0 c1572c0 = this.f13364W;
                if (c1572c0 != null) {
                    c1572c0.f16846c = null;
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        c1572c0.setVisibility(8);
                        return;
                    } else {
                        c1572c0.postInvalidate();
                        return;
                    }
                }
                return;
            }
            if (this.f13364W == null) {
                Context context = getContext();
                C1572c0 c1572c02 = new C1572c0(context);
                c1572c02.f16848g = false;
                c1572c02.e = context.getResources().getDimension(R.dimen.bhx);
                c1572c02.f16847f = context.getResources().getDimension(R.dimen.bhy);
                Paint paint = new Paint();
                c1572c02.f16845a = paint;
                paint.setColor(context.getColor(R.color.friend_display_disconncet_alert_bg));
                Paint paint2 = c1572c02.f16845a;
                Paint.Style style = Paint.Style.STROKE;
                paint2.setStyle(style);
                c1572c02.f16845a.setStrokeWidth(4.0f);
                Paint paint3 = new Paint();
                c1572c02.b = paint3;
                paint3.setColor(Y.d.f10231c.a(R.color.recording_time_denominator, c1572c02.f16848g));
                c1572c02.b.setStyle(style);
                c1572c02.b.setStrokeWidth(4.0f);
                c1572c02.f16850i = new Path();
                c1572c02.f16851j = new Path();
                this.f13364W = c1572c02;
                c1572c02.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                this.f13364W.setChangeColor(Y.a.f10219f.h());
                MiThemeCompat.getImpl().getOperationPreview().updatePreviewIndicatorView(getContext(), this.f13364W);
                if (getView() instanceof ViewGroup) {
                    ((ViewGroup) getView()).addView(this.f13364W);
                }
            }
            int iB = ((u0) Z.a.i().v(u0.class)).b();
            if (this.mCurrentMode == 180 && iB == 5) {
                rectP = C3290b.p(5);
            }
            C1572c0 c1572c03 = this.f13364W;
            c1572c03.d = z4;
            c1572c03.f16846c = C3294f.h(iA);
            c1572c03.f16850i.reset();
            Path path = c1572c03.f16850i;
            RectF rectF = new RectF(c1572c03.f16846c);
            Path.Direction direction = Path.Direction.CW;
            path.addRect(rectF, direction);
            c1572c03.f16851j.reset();
            Path path2 = c1572c03.f16851j;
            RectF rectF2 = new RectF(c1572c03.f16846c);
            float f10 = c1572c03.f16849h;
            path2.addRoundRect(rectF2, f10, f10, direction);
            if (rectP != null) {
                Rect rect = c1572c03.f16846c;
                rect.top = rectP.top;
                rect.bottom = rectP.bottom;
            }
            if (c1572c03.d) {
                Rect rect2 = c1572c03.f16846c;
                float f11 = rect2.top;
                float f12 = c1572c03.f16847f;
                rect2.top = (int) (f11 + f12);
                float f13 = f12 / 2.0f;
                rect2.bottom = (int) (rect2.bottom - f13);
                rect2.left = (int) (rect2.left + f12);
                rect2.right = (int) (rect2.right - f13);
            }
            c1572c03.invalidate();
            this.f13364W.setVisibility(0);
        }
    }

    @Override // V3.InterfaceC1087o0
    public final void T0(int i10) {
        FocusView focusView = this.f13369g;
        if (focusView != null) {
            focusView.f16270t0 = i10;
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportDynamicSurfaceView", type = 0)
    public final void Td() {
        Y.a.f10219f.getClass();
        if (Y.a.g()) {
            return;
        }
        ShapeBackGroundView shapeBackGroundView = this.b;
        if (shapeBackGroundView != null) {
            shapeBackGroundView.setVisibility(4);
        }
        ShapeBackGroundView shapeBackGroundView2 = this.f13367c;
        if (shapeBackGroundView2 != null) {
            shapeBackGroundView2.setVisibility(4);
        }
        ShapeBackGroundView shapeBackGroundView3 = this.d;
        if (shapeBackGroundView3 != null) {
            shapeBackGroundView3.setVisibility(4);
        }
        ShapeBackGroundView shapeBackGroundView4 = this.e;
        if (shapeBackGroundView4 != null) {
            shapeBackGroundView4.setVisibility(4);
        }
    }

    @Override // V3.InterfaceC1087o0
    public final void U4() {
        CinematicFocusView cinematicFocusView = this.f13371i;
        if (cinematicFocusView != null) {
            cinematicFocusView.a();
        }
    }

    @Override // V3.InterfaceC1087o0
    public final void V9(Rect rect) {
        this.f13369g.setTrackFocusResult(rect);
    }

    @Override // V3.InterfaceC1087o0
    public final void Vf(int i10) {
        L0 l0A;
        StrokeAdaptiveTextView strokeAdaptiveTextView = this.f13363V;
        if (strokeAdaptiveTextView == null) {
            return;
        }
        if (strokeAdaptiveTextView.getVisibility() != 0) {
            ie();
            Completable.create(new O.a(this.f13363V)).subscribe();
        }
        C2634a.i(this.f13363V, null, 400);
        this.f13363V.setText(String.valueOf(i10));
        if (!C3593b.C0436b.f29857a.e.f4() || (l0A = L0.a()) == null) {
            return;
        }
        l0A.Lh(i10, false);
    }

    @Override // V3.InterfaceC1087o0
    public final void Wd() {
        FaceView faceView = this.f13368f;
        if (faceView == null || faceView.f16140c0 == 2) {
            return;
        }
        faceView.setRectState(3);
        FaceView.a aVar = faceView.f16148h0;
        aVar.removeMessages(1);
        aVar.sendEmptyMessageDelayed(1, 300L);
    }

    @Override // V3.InterfaceC1087o0
    @JacocoIgnore(ignore = false, key = "isSupportAfGridResults", type = 2)
    public final void X2(boolean z4) {
        AutoFocusGridView autoFocusGridView = this.f13373k;
        if (autoFocusGridView != null) {
            autoFocusGridView.setSkipDraw(z4);
            if (z4) {
                AutoFocusGridView autoFocusGridView2 = this.f13373k;
                autoFocusGridView2.f15914k = null;
                autoFocusGridView2.postInvalidate();
            }
        }
    }

    @Override // V3.InterfaceC1087o0
    public final void Yc(int i10, int i11, int i12) {
        if (isAdded()) {
            if (i10 == 1) {
                ud(this.f13368f, i11, -1);
            } else {
                if (i10 != 2) {
                    return;
                }
                ud(this.f13369g, i11, i12);
            }
        }
    }

    @Override // V3.InterfaceC1087o0
    public final RectF[] Z8(Size size) {
        RectF[] rectFArr = new RectF[0];
        FaceView faceView = this.f13368f;
        return faceView != null ? faceView.m(size, faceView.f16154n) : rectFArr;
    }

    public final boolean Zc() {
        return this.f13381s && this.mCurrentMode == 227;
    }

    @Override // V3.InterfaceC1087o0
    public final void Ze(int i10) {
        FragmentActivity activity;
        if (!isAdded() || isDetached() || (activity = getActivity()) == null) {
            return;
        }
        activity.runOnUiThread(new N9.b(this, i10, 1));
    }

    @Override // V3.InterfaceC1087o0
    @JacocoForceIgnore
    public final RectF ag(int i10) {
        if (i10 == 1) {
            FaceView faceView = this.f13368f;
            return faceView != null ? faceView.getFocusRect() : new RectF();
        }
        Log.w(this.TAG, getFragmentTag() + ": unexpected type " + i10, new Object[0]);
        return new RectF();
    }

    @Override // V3.InterfaceC1087o0
    public final void b() {
        if (this.f13381s) {
            return;
        }
        this.f13381s = true;
        this.f13369g.f16272u0 = true;
    }

    @Override // V3.InterfaceC1087o0
    public final void b8(int i10, int i11, int i12) {
        this.f13369g.y(i10, i11, i12);
        this.f13368f.l();
        this.f13370h.setSkipDraw(true);
        this.f13373k.setSkipDraw(true);
    }

    @Override // V3.InterfaceC1087o0
    public final void c() {
        this.f13369g.f16272u0 = false;
        this.f13381s = false;
    }

    @Override // V3.InterfaceC1087o0
    public final void ca(P5.J[] jArr) {
        FaceView faceView = this.f13368f;
        if (faceView == null) {
            return;
        }
        faceView.setFaceStatistics(jArr);
    }

    @Override // V3.InterfaceC1062c
    public final void changeViewAccessibility(boolean z4) {
        ViewGroup viewGroup;
        if (isAdded() && (viewGroup = this.f13376n) != null) {
            viewGroup.setImportantForAccessibility(z4 ? 1 : 4);
        }
    }

    @Override // V3.InterfaceC1087o0
    public final void e2(d5.m mVar) {
        TrackFocusView trackFocusView = this.f13370h;
        if (trackFocusView != null) {
            trackFocusView.setTrackResult(mVar);
        }
    }

    @Override // V3.InterfaceC1087o0
    public final void e8(int i10) {
        this.f13365Y = i10;
    }

    @Override // V3.InterfaceC1087o0
    public final boolean ec() {
        V6EffectCropView v6EffectCropView = this.f13375m;
        return (v6EffectCropView == null || v6EffectCropView.f16724V || v6EffectCropView.f16739i == 0) ? false : true;
    }

    @Override // V3.InterfaceC1087o0
    public final void f3() {
        FocusView focusView = this.f13369g;
        if (focusView == null) {
            return;
        }
        focusView.u(7);
    }

    /* JADX WARN: Code restructure failed: missing block: B:176:0x034f, code lost:
    
        if (r9 != 5) goto L177;
     */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0651  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ad  */
    @Override // V3.InterfaceC1087o0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean ff(MotionEvent motionEvent, int i10) {
        boolean z4;
        v0 v0Var;
        v0 v0Var2;
        v0 v0Var3;
        V3.I iA;
        float f10;
        float f11;
        int i11;
        BaseModule baseModule;
        MotionEvent motionEvent2 = null;
        boolean z7 = true;
        if (i10 == this.f13369g.getId()) {
            FocusView focusView = this.f13369g;
            if (focusView.f16250j0 == null || !focusView.f16267s) {
                return false;
            }
            focusView.f16248i0.onTouchEvent(motionEvent);
            boolean z10 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.e.I1() && focusView.f16234a != 2) {
                if (!((focusView.f16267s && (baseModule = focusView.f16264q0) != null) ? baseModule.isMeteringAreaOnly() : false)) {
                    return false;
                }
            }
            boolean z11 = focusView.f16246h0;
            if (motionEvent.getActionMasked() == 5 && focusView.f16246h0) {
                focusView.f16246h0 = false;
            }
            if (focusView.r()) {
                Rect rectH = com.android.camera.data.data.v.h();
                float x2 = motionEvent.getX() - focusView.f16247i.left;
                float y10 = motionEvent.getY() - focusView.f16247i.top;
                float dimensionPixelSize = focusView.getContext().getResources().getDimensionPixelSize(R.dimen.bwp);
                if (motionEvent.getActionMasked() == 0) {
                    focusView.v();
                    focusView.f16231L0 = false;
                    int i12 = focusView.e;
                    if (i12 == 1) {
                        float f12 = focusView.f16259o;
                        float f13 = focusView.f16261p;
                        if (new RectF(f12 - dimensionPixelSize, f13 - dimensionPixelSize, f12 + dimensionPixelSize, f13 + dimensionPixelSize).contains(x2, y10) && focusView.f16234a == 2) {
                            focusView.f16241f = 3;
                        }
                    } else if (i12 == 2) {
                        if (FocusView.p(x2, y10, focusView.f16269t, focusView.f16271u, dimensionPixelSize)) {
                            focusView.f16241f = 2;
                            focusView.f16233W = false;
                            focusView.f16231L0 = true;
                        } else if (FocusView.p(x2, y10, focusView.f16274w, focusView.f16276x, dimensionPixelSize)) {
                            focusView.f16241f = 3;
                            focusView.f16231L0 = true;
                        } else {
                            focusView.f16241f = 0;
                        }
                    }
                    int i13 = focusView.f16241f;
                    if (i13 == 2) {
                        focusView.f16278y = x2 - focusView.f16269t;
                        focusView.f16232V = y10 - focusView.f16271u;
                    } else if (i13 == 3) {
                        focusView.f16278y = x2 - focusView.f16274w;
                        focusView.f16232V = y10 - focusView.f16276x;
                    }
                } else {
                    int actionMasked = motionEvent.getActionMasked();
                    i5.y yVar = focusView.f16277x0;
                    if (actionMasked == 2) {
                        float f14 = x2 - focusView.f16278y;
                        float f15 = y10 - focusView.f16232V;
                        if (focusView.f16235a0) {
                            focusView.v();
                            focusView.f16230K0.sendEmptyMessageDelayed(8, 2000L);
                            if (focusView.e == 1) {
                                focusView.e = 2;
                                G4.a.d(focusView.f16220A0 == 167 ? "M_manual_" : "M_proVideo_", "metering_focus_split", Boolean.TRUE);
                            }
                            Rect rect = focusView.f16247i;
                            int i14 = rect.right;
                            int i15 = focusView.f16229J0;
                            float f16 = (i14 - i15) - rect.left;
                            float f17 = i15;
                            float fMin = Math.min(f16, Math.max(f17, f14));
                            float fMin2 = Math.min((rectH.bottom - i15) - focusView.f16247i.top, Math.max(f17, f15));
                            int i16 = focusView.f16241f;
                            if (i16 != 2) {
                                if (i16 == 3 && ((yVar.f22695r != 1 || yVar.f22615k != 5) && focusView.f16234a == 2)) {
                                    focusView.f16235a0 = true;
                                    focusView.f16274w = (int) fMin;
                                    focusView.f16276x = (int) fMin2;
                                    yVar.p();
                                    float f18 = focusView.f16274w;
                                    float f19 = focusView.f16276x;
                                    yVar.f22697t.g(f18, f19, yVar.f22692V);
                                    yVar.f22699w.g(f18, f19, i5.y.f22691W);
                                    yVar.invalidateSelf();
                                    V3.I iA2 = V3.I.a();
                                    if (iA2 != null) {
                                        iA2.onMeteringAreaChanged(focusView.f16274w, focusView.f16276x);
                                    }
                                }
                                focusView.A();
                            } else {
                                if (!(yVar.f22695r == 1 && yVar.f22615k == 5) && focusView.f16234a == 2) {
                                    focusView.f16235a0 = true;
                                    int i17 = (int) fMin;
                                    focusView.f16259o = i17;
                                    focusView.f16269t = i17;
                                    int i18 = (int) fMin2;
                                    focusView.f16261p = i18;
                                    focusView.f16271u = i18;
                                    if (!focusView.f16233W) {
                                        focusView.f16233W = true;
                                    }
                                    yVar.p();
                                    yVar.o(focusView.f16269t, focusView.f16271u);
                                }
                                focusView.A();
                            }
                        } else {
                            int i19 = focusView.f16241f;
                            if (i19 == 2) {
                                float f20 = focusView.f16269t - f14;
                                f11 = f20 * f20;
                                i11 = focusView.f16271u;
                            } else if (i19 == 3) {
                                float f21 = focusView.f16274w - f14;
                                f11 = f21 * f21;
                                i11 = focusView.f16276x;
                            } else {
                                f10 = 0.0f;
                                if (f10 >= focusView.f16243g) {
                                }
                            }
                            float f22 = i11 - f15;
                            f10 = f11 + (f22 * f22);
                            if (f10 >= focusView.f16243g) {
                            }
                        }
                    } else if (motionEvent.getActionMasked() == 1) {
                        if (focusView.f16241f == 2) {
                            if (!(yVar.f22695r == 1 && yVar.f22615k == 5)) {
                                Log.d("FocusView", "updateFocusArea", new Object[0]);
                                if (focusView.f16270t0 != 0 && (iA = V3.I.a()) != null) {
                                    iA.onFocusAreaChanged(focusView.f16269t, focusView.f16271u);
                                }
                            }
                        }
                        focusView.f16241f = 0;
                        focusView.f16235a0 = false;
                        focusView.f16231L0 = false;
                    }
                }
            }
            if (1 == motionEvent.getAction() || 3 == motionEvent.getAction()) {
                if (focusView.f16258n0) {
                    if (focusView.f16236b0 == 2) {
                        G4.a.f("focus_position", V.d(focusView.f16256m0 - 40), null, "none");
                    } else {
                        G4.a.f("ev_adjusted", Float.valueOf(focusView.f16251k), null, "none");
                    }
                    focusView.z();
                    focusView.f16260o0 = System.currentTimeMillis();
                    focusView.f16230K0.removeMessages(6);
                    focusView.f16230K0.sendEmptyMessageDelayed(6, 1000L);
                }
                focusView.f16236b0 = -1;
                if (focusView.f16263q) {
                    focusView.f16246h0 = false;
                }
            }
            if (!z11 && !focusView.f16246h0) {
                z7 = false;
            }
        } else {
            if (i10 != this.f13375m.getId()) {
                return false;
            }
            V6EffectCropView v6EffectCropView = this.f13375m;
            if (v6EffectCropView.f16741j) {
                int action = motionEvent.getAction() & 255;
                if (action == 3 || action == 1) {
                    motionEvent2 = motionEvent;
                    if (motionEvent2 == null) {
                        if (v6EffectCropView.isEnabled()) {
                            if (v6EffectCropView.f16752o0 == null) {
                                v6EffectCropView.f16752o0 = new PointF();
                            }
                            v6EffectCropView.f16752o0.set(motionEvent2.getX(), motionEvent2.getY());
                            RectF rectF = v6EffectCropView.e;
                            int i20 = v6EffectCropView.f16750n0;
                            PointF pointF = v6EffectCropView.f16752o0;
                            int i21 = C3299k.f28124a;
                            float fWidth = rectF.width();
                            float fHeight = rectF.height();
                            float f23 = pointF.x;
                            float f24 = pointF.y;
                            if (i20 == 90) {
                                float f25 = fWidth - f24;
                                f24 = f23;
                                f23 = f25;
                            } else if (i20 == 180) {
                                f23 = fWidth - f23;
                                f24 = fHeight - f24;
                            } else if (i20 == 270) {
                                f24 = fHeight - f23;
                                f23 = f24;
                            }
                            pointF.set(f23, f24);
                            PointF pointF2 = v6EffectCropView.f16752o0;
                            float f26 = pointF2.x;
                            float f27 = pointF2.y;
                            int action2 = motionEvent2.getAction() & 255;
                            Point point = v6EffectCropView.f16751o;
                            Point point2 = v6EffectCropView.f16747m;
                            Point point3 = v6EffectCropView.f16749n;
                            RectF rectF2 = v6EffectCropView.b;
                            if (action2 == 0) {
                                v6EffectCropView.f16739i = 0;
                                if (v6EffectCropView.f16743k) {
                                    float f28 = rectF2.bottom;
                                    float f29 = V6EffectCropView.f16720s0;
                                    if (f27 <= f28 + f29 && rectF2.top - f29 <= f27) {
                                        float fAbs = Math.abs(f26 - rectF2.left);
                                        float fAbs2 = Math.abs(f26 - rectF2.right);
                                        if (fAbs <= f29 && fAbs < fAbs2) {
                                            v6EffectCropView.f16739i |= 1;
                                        } else if (fAbs2 <= f29) {
                                            v6EffectCropView.f16739i |= 4;
                                        }
                                    }
                                    if (f26 <= rectF2.right + f29 && rectF2.left - f29 <= f26) {
                                        float fAbs3 = Math.abs(f27 - rectF2.top);
                                        float fAbs4 = Math.abs(f27 - rectF2.bottom);
                                        if ((fAbs3 <= f29) && (fAbs3 < fAbs4)) {
                                            v6EffectCropView.f16739i |= 2;
                                        } else if (fAbs4 <= f29) {
                                            v6EffectCropView.f16739i |= 8;
                                        }
                                    }
                                    if (rectF2.contains(f26, f27) && v6EffectCropView.f16739i == 0) {
                                        v6EffectCropView.f16739i = 16;
                                    }
                                } else if (v6EffectCropView.f16745l) {
                                    if (V6EffectCropView.f(f26, f27) && (v0Var2 = v6EffectCropView.f16742j0) != null) {
                                        v0Var2.sendEmptyMessage(1);
                                    }
                                    float fCenterX = rectF2.centerX();
                                    float fCenterY = rectF2.centerY();
                                    float fHeight2 = (rectF2.height() + rectF2.width()) / 4.0f;
                                    float f30 = fHeight2 * fHeight2;
                                    float f31 = fHeight2 + V6EffectCropView.f16721t0;
                                    float f32 = f31 * f31;
                                    float f33 = f26 - fCenterX;
                                    float f34 = f27 - fCenterY;
                                    float f35 = (f34 * f34) + (f33 * f33);
                                    if (f35 > f30 && f35 <= f32) {
                                        v6EffectCropView.f16739i = 32;
                                    }
                                    if (rectF2.contains(f26, f27) && v6EffectCropView.f16739i == 0) {
                                        v6EffectCropView.f16739i = 16;
                                    }
                                } else {
                                    if (V6EffectCropView.f(f26, f27) && (v0Var = v6EffectCropView.f16742j0) != null) {
                                        v0Var.sendEmptyMessage(1);
                                    }
                                    Point point4 = new Point((int) f26, (int) f27);
                                    point.set((point2.x + point3.x) / 2, (point2.y + point3.y) / 2);
                                    float f36 = v6EffectCropView.f16755r;
                                    float f37 = V6EffectCropView.f16719r0;
                                    if (f37 < f36 && V6EffectCropView.h(point4, point2) < v6EffectCropView.f16755r / 16) {
                                        v6EffectCropView.f16739i = 257;
                                    } else if (f37 >= v6EffectCropView.f16755r || V6EffectCropView.h(point4, point3) >= v6EffectCropView.f16755r / 16) {
                                        float fB = V6EffectCropView.b(new PointF(point2), f26, new PointF(point3), f27);
                                        int i22 = v6EffectCropView.f16758u;
                                        if (fB < (i22 * i22) / 9.0f) {
                                            v6EffectCropView.f16739i = 16;
                                        } else {
                                            v6EffectCropView.f16756s = Math.sqrt(fB);
                                            v6EffectCropView.f16739i = ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B5G5R5T;
                                        }
                                    } else {
                                        v6EffectCropView.f16739i = 258;
                                    }
                                }
                                z4 = true;
                                v6EffectCropView.f16724V = true;
                                v6EffectCropView.f16735g = f26;
                                v6EffectCropView.f16737h = f27;
                            } else if (action2 == 1) {
                                v6EffectCropView.f16739i = 0;
                                v0Var3 = v6EffectCropView.f16742j0;
                                if (v0Var3 != null) {
                                    v0Var3.sendEmptyMessage(2);
                                }
                                v6EffectCropView.invalidate();
                                z4 = true;
                            } else if (action2 != 2) {
                                if (action2 != 3) {
                                }
                                v6EffectCropView.f16739i = 0;
                                v0Var3 = v6EffectCropView.f16742j0;
                                if (v0Var3 != null) {
                                }
                                v6EffectCropView.invalidate();
                                z4 = true;
                            } else {
                                float f38 = f26 - v6EffectCropView.f16735g;
                                float f39 = f27 - v6EffectCropView.f16737h;
                                if (v6EffectCropView.f16724V) {
                                    if (v6EffectCropView.f16761y < (f39 * f39) + (f38 * f38)) {
                                        v6EffectCropView.f16724V = false;
                                    }
                                }
                                if (!v6EffectCropView.f16724V) {
                                    int i23 = v6EffectCropView.f16739i;
                                    if (i23 != 0) {
                                        boolean z12 = v6EffectCropView.f16743k;
                                        int i24 = V6EffectCropView.f16717p0;
                                        if (z12) {
                                            if (i23 == 16) {
                                                rectF2.offset(f38 > 0.0f ? Math.min(rectF.right - rectF2.right, f38) : Math.max(rectF.left - rectF2.left, f38), f39 > 0.0f ? Math.min(rectF.bottom - rectF2.bottom, f39) : Math.max(rectF.top - rectF2.top, f39));
                                            } else {
                                                float f40 = i24;
                                                if ((i23 & 1) != 0) {
                                                    rectF2.left = Math.min(rectF2.left + f38, rectF2.right - f40);
                                                }
                                                if ((v6EffectCropView.f16739i & 2) != 0) {
                                                    rectF2.top = Math.min(rectF2.top + f39, rectF2.bottom - f40);
                                                }
                                                if ((v6EffectCropView.f16739i & 4) != 0) {
                                                    rectF2.right = Math.max(rectF2.right + f38, rectF2.left + f40);
                                                }
                                                if ((v6EffectCropView.f16739i & 8) != 0) {
                                                    rectF2.bottom = Math.max(rectF2.bottom + f39, rectF2.top + f40);
                                                }
                                                rectF2.intersect(rectF);
                                            }
                                            v6EffectCropView.g();
                                        } else if (v6EffectCropView.f16745l) {
                                            if (i23 == 16) {
                                                rectF2.offset(f38 > 0.0f ? Math.min(rectF.right - rectF2.right, f38) : Math.max(rectF.left - rectF2.left, f38), f39 > 0.0f ? Math.min(rectF.bottom - rectF2.bottom, f39) : Math.max(rectF.top - rectF2.top, f39));
                                            } else {
                                                float fMin3 = Math.min(rectF.width(), rectF.height()) / 2.0f;
                                                float fCenterX2 = rectF2.centerX();
                                                float fCenterY2 = rectF2.centerY();
                                                float f41 = f26 - fCenterX2;
                                                float f42 = f27 - fCenterY2;
                                                float fMin4 = Math.min(fMin3, Math.max(i24 / 2, (float) Math.sqrt((f42 * f42) + (f41 * f41))));
                                                rectF2.set(fCenterX2 - fMin4, fCenterY2 - fMin4, fCenterX2 + fMin4, fCenterY2 + fMin4);
                                            }
                                            v6EffectCropView.g();
                                        } else {
                                            if (i23 == 260) {
                                                double dSqrt = Math.sqrt(V6EffectCropView.b(new PointF(point2), f26, new PointF(point3), f27));
                                                v6EffectCropView.f16758u = MathUtils.clamp(v6EffectCropView.f16758u + ((int) (dSqrt - v6EffectCropView.f16756s)), V6EffectCropView.f16722u0, v6EffectCropView.f16736g0);
                                                v6EffectCropView.f16756s = dSqrt;
                                            } else if (i23 == 257 || i23 == 258) {
                                                v6EffectCropView.a(point, new Point((int) f26, (int) f27));
                                            } else if (i23 == 16) {
                                                int i25 = (int) f38;
                                                int i26 = (int) f39;
                                                v6EffectCropView.a(new Point(point2.x + i25, point2.y + i26), new Point(point3.x + i25, point3.y + i26));
                                            }
                                            v6EffectCropView.g();
                                        }
                                    }
                                    v6EffectCropView.f16735g = f26;
                                    v6EffectCropView.f16737h = f27;
                                }
                                z4 = true;
                            }
                            if (motionEvent2 != motionEvent) {
                            }
                            z7 = z4;
                        } else {
                            z4 = true;
                            if (motionEvent2 != motionEvent) {
                                motionEvent2.recycle();
                            }
                            z7 = z4;
                        }
                    }
                } else {
                    boolean z13 = C3593b.f29847h;
                    if (C3593b.C0436b.f29857a.o0()) {
                        if (com.android.camera.data.data.v.h().contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                            motionEventObtain.setLocation(motionEvent.getX() - r2.left, motionEvent.getY() - r2.top);
                            motionEvent2 = motionEventObtain;
                        }
                    }
                    if (motionEvent2 == null) {
                    }
                }
            }
        }
        return z7;
    }

    @Override // V3.InterfaceC1087o0
    @JacocoForceIgnore
    public final boolean g3(int i10) {
        FaceView faceView = this.f13368f;
        if (faceView == null) {
            return false;
        }
        return i10 != 1 ? i10 == 2 && this.f13369g.getVisibility() == 0 : faceView.getVisibility() == 0;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 243;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ebk;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentMainContent";
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getPADLayoutResourceId() {
        return R.layout.ebl;
    }

    @Override // V3.InterfaceC1087o0
    public final void h6(boolean z4) {
        FaceView faceView = this.f13368f;
        if (faceView != null) {
            faceView.setPinFace(z4);
        }
    }

    @Override // V3.InterfaceC1087o0
    public final void ha(float f10) {
        FocusView focusView = this.f13369g;
        if (focusView != null) {
            focusView.setEvMappingValue(f10);
        }
    }

    @Override // V3.InterfaceC1087o0
    public final boolean i3() {
        int i10;
        FocusView focusView = this.f13369g;
        return focusView.e == 2 && ((i10 = focusView.f16241f) == 3 || i10 == 2);
    }

    public final void ie() {
        if (this.f13363V == null) {
            return;
        }
        Rect rectI = com.android.camera.data.data.v.i();
        int iG = C3290b.V() ? ((s4.e) Z.a.g().v(s4.e.class)).b() ? C3290b.G() : C3290b.H() : (C3290b.Q() || C3290b.Z()) ? ((s4.e) Z.a.g().v(s4.e.class)).b() ? C3290b.G() : C3290b.D(this.f13363V.getContext()) : C3290b.U() ? C3290b.G() : C3290b.R() ? C3290b.D(this.f13363V.getContext()) : C3290b.W() ? C3290b.t(5).top : C3290b.p(0).top;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.bfm);
        int iRound = Math.round(dimensionPixelSize * 1.327f);
        int i10 = iRound - dimensionPixelSize;
        int iRound2 = (iG + ((int) (C3290b.Q() ? Math.round(((double) C3290b.p(0).width()) * 0.0889d) : (C3290b.U() && this.mCurrentMode == 182) ? Math.round(((double) rectI.width()) * 0.0148d) : Math.round(((double) rectI.width()) * 0.0889d)))) - i10;
        String str = this.TAG;
        StringBuilder sbG = Mf.f.g(iRound2, "updateCaptureDelayNumberPosition: topMargin = ", ", topHeight = ");
        sbG.append(C3290b.G());
        sbG.append(", fontHeight = ");
        sbG.append(dimensionPixelSize);
        sbG.append(", viewHeight = ");
        sbG.append(iRound);
        Log.d(str, A.M.g(sbG, ", offset = ", i10), new Object[0]);
        ((ViewGroup.MarginLayoutParams) this.f13363V.getLayoutParams()).topMargin = iRound2;
        ViewParent parent = this.f13363V.getParent();
        if (parent instanceof FrameLayout) {
            FrameLayout frameLayout = (FrameLayout) parent;
            if (frameLayout.getId() == R.id.capture_delay_number_container) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                layoutParams.width = rectI.width();
                layoutParams.leftMargin = rectI.left;
            }
        }
        if (getDegree() > 0) {
            this.f13363V.setRotation(getDegree());
        }
    }

    @Override // V3.InterfaceC1087o0
    public final void ig(boolean z4) {
        this.f13377o.post(new B(this, Z.a.f().N() && z4, 0));
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.b = (ShapeBackGroundView) view.findViewById(R.id.left_cover_layout);
        this.f13367c = (ShapeBackGroundView) view.findViewById(R.id.right_cover_layout);
        this.d = (ShapeBackGroundView) view.findViewById(R.id.top_cover_layout);
        this.e = (ShapeBackGroundView) view.findViewById(R.id.bottom_cover_layout);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3594c.f29859c) {
            this.b.setDebugEnable(true);
            this.f13367c.setDebugEnable(true);
            this.d.setDebugEnable(true);
            this.e.setDebugEnable(true);
        }
        Y.a.f10219f.getClass();
        if (Y.a.g() && com.android.camera.data.data.m.q()) {
            this.b.setChangeColor(false);
            this.f13367c.setChangeColor(false);
            this.e.setChangeColor(false);
        }
        this.f13366a = getActivity().findViewById(R.id.more_mode_mask);
        this.f13376n = (ViewGroup) view.findViewById(R.id.v6_frame_layout);
        this.f13385x = Z.a.f().K();
        this.f13375m = (V6EffectCropView) view.findViewById(R.id.v6_effect_crop_view);
        FaceView faceView = (FaceView) view.findViewById(R.id.v6_face_view);
        this.f13368f = faceView;
        faceView.setMirror(this.f13385x);
        int i10 = this.f13384w;
        if (i10 > 0) {
            this.f13368f.setCameraDisplayOrientation(i10);
        }
        this.f13369g = (FocusView) view.findViewById(R.id.v6_focus_view);
        this.f13371i = (CinematicFocusView) view.findViewById(R.id.cinematic_focus_view);
        this.f13382t = (ImageView) view.findViewById(R.id.v6_id_photo_box);
        this.f13370h = (TrackFocusView) view.findViewById(R.id.track_focus_view);
        this.f13372j = (AfRegionsView) view.findViewById(R.id.afregions_view);
        this.f13373k = (AutoFocusGridView) view.findViewById(R.id.af_grid_view);
        StrokeAdaptiveTextView strokeAdaptiveTextView = (StrokeAdaptiveTextView) view.findViewById(R.id.v6_capture_delay_number);
        this.f13363V = strokeAdaptiveTextView;
        C2634a.d(strokeAdaptiveTextView, MiThemeCompat.getImpl().getOperationCommon().getCustomFont());
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.debug.debugPreviewArea"))) {
            AfRegionsView afRegionsView = this.f13372j;
            afRegionsView.f15898k = true;
            afRegionsView.setVisibility(0);
        }
        Ac();
        if (C3290b.f()) {
            this.e.setOnTouchListener(new a());
        }
        provideAnimateElement(this.mCurrentMode, null, 2);
    }

    @Override // V3.InterfaceC1087o0
    public final void j2() {
        getBaseModule().ifPresent(new H0(this, 12));
    }

    @Override // V3.InterfaceC1087o0
    public final void j4(boolean z4) {
        TrackFocusView trackFocusView = this.f13370h;
        if (trackFocusView != null) {
            trackFocusView.setSkipDraw(z4);
        }
        FragmentActivity activity = getActivity();
        if (!isAdded() || isDetached() || activity == null) {
            return;
        }
        activity.runOnUiThread(new Z(this, 15));
    }

    @Override // V3.InterfaceC1087o0
    public final void k0(boolean z4) {
        FocusView focusView = this.f13369g;
        if (focusView != null && z4) {
            focusView.u(7);
        }
        CinematicFocusView cinematicFocusView = this.f13371i;
        if (cinematicFocusView != null) {
            cinematicFocusView.setSkipDraw(z4);
        }
        getBaseModule().ifPresent(new C0682f1(this, z4, 2));
        j4(z4);
        X2(!z4);
    }

    @Override // V3.InterfaceC1087o0
    @JacocoIgnore(ignore = false, key = "supportCosmeticMirrorMode", type = 0)
    public final Pair<Integer, Rect> ki(int i10, int i11, boolean z4) {
        return this.f13368f.o(i10, i11, z4);
    }

    @Override // V3.InterfaceC1087o0
    public final int l3() {
        return this.f13369g.getFocusY();
    }

    @Override // V3.InterfaceC1087o0
    @JacocoForceIgnore
    public final void l7(int i10) {
        if (i10 == 1) {
            this.f13368f.g();
        } else if (i10 == 2) {
            throw new RuntimeException("not allowed call in this method");
        }
    }

    @Override // V3.InterfaceC1087o0
    @JacocoIgnore(ignore = false, key = "isSupportAfGridResults", type = 2)
    public final void md(Rect rect, Rect rect2, float f10, boolean z4) {
        AutoFocusGridView autoFocusGridView = this.f13373k;
        if (autoFocusGridView != null) {
            if (autoFocusGridView.f15914k == null && rect == null) {
                return;
            }
            autoFocusGridView.f15914k = rect;
            autoFocusGridView.setVisibility(0);
            LogC.v("AutoFocusGridView", "setFocusRegionRect: " + rect, new Object[0]);
            autoFocusGridView.f15912i = rect2;
            autoFocusGridView.f15911h = f10;
            Matrix matrix = autoFocusGridView.f15917n;
            matrix.reset();
            Matrix matrix2 = autoFocusGridView.f15916m;
            matrix2.reset();
            autoFocusGridView.f15918o.reset();
            Hg.g.E(matrix, autoFocusGridView.f15912i, autoFocusGridView.f15911h);
            J2 j22 = autoFocusGridView.f15913j;
            int i10 = j22.f78t;
            int i11 = j22.f77s;
            C0535a3.z(matrix2, z4, autoFocusGridView.f15907a, i11, i10, i11 / 2, i10 / 2, autoFocusGridView.f15912i.width(), autoFocusGridView.f15912i.height());
            autoFocusGridView.postInvalidate();
        }
    }

    @Override // V3.InterfaceC1087o0
    public final void mg(BaseModule baseModule) {
        FocusView focusView = this.f13369g;
        if (focusView != null) {
            if (baseModule == null) {
                focusView.f16264q0 = null;
                return;
            }
            focusView.m();
            focusView.f16264q0 = baseModule;
            focusView.u(8);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    @JacocoForceIgnore
    public final boolean needViewClear() {
        return true;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyAfterFrameAvailable(int i10) {
        View view;
        super.notifyAfterFrameAvailable(i10);
        S9(Zc(), false);
        getBaseModule().ifPresent(new H0(this, 12));
        if (isAdded() && C0628t2.f402f.d) {
            if (this.f13380r == 1) {
                this.f13376n.setContentDescription(getString(R.string.es8));
                this.f13376n.announceForAccessibility(getString(R.string.es8));
            } else {
                this.f13376n.setContentDescription(getString(R.string.eq6));
                this.f13376n.announceForAccessibility(getString(R.string.eq6));
            }
        }
        if (this.mCurrentMode != 254 && (view = this.f13366a) != null && view.getVisibility() == 0) {
            O.b.d(this.f13366a);
        }
        this.f13369g.t();
        TrackFocusView trackFocusView = this.f13370h;
        if (trackFocusView != null) {
            trackFocusView.a();
        }
        int i11 = this.mCurrentMode;
        if (i11 == 185 || i11 == 210 || i11 == 213 || i11 == 220) {
            this.f13369g.x(false, false);
        }
        V6EffectCropView v6EffectCropView = this.f13375m;
        if (v6EffectCropView != null) {
            if (EffectController.q().D(EffectController.q().k()) || com.android.camera.data.data.v.e0()) {
                v6EffectCropView.d();
            } else {
                v6EffectCropView.c();
            }
        }
        if (this.mCurrentMode != 204) {
            wd();
        }
        FaceView faceView = this.f13368f;
        if (faceView == null) {
            Log.w(this.TAG, "notifyAfterFrameAvailable: FaceView reset failed!", new Object[0]);
            return;
        }
        faceView.g();
        this.f13368f.setIsOCREnabled(com.android.camera.data.data.o.S());
        this.f13368f.setIsTrackEyeOn(com.android.camera.data.data.h.Z0());
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyDataChanged(int i10, int i11) {
        super.notifyDataChanged(i10, i11);
        if (Z.a.f().z() != this.f13380r) {
            this.f13380r = Z.a.f().z();
        }
        if (this.mCurrentMode == 204) {
            ViewCompat.setImportantForAccessibility(this.f13376n, 2);
        } else {
            ViewCompat.setImportantForAccessibility(this.f13376n, 1);
        }
        if (i10 == 2) {
            wc();
        } else {
            if (i10 != 3) {
                return;
            }
            wc();
            C0535a3.F();
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment
    public final void notifyLayoutChange() {
        super.notifyLayoutChange();
        Td();
        Gd();
    }

    @Override // com.android.camera.fragment.AbstractFragment, k3.j
    public final void notifyPreviewRectChange(k3.g gVar, Rect rect, float f10, k3.o oVar) {
        super.notifyPreviewRectChange(gVar, rect, f10, oVar);
        if (oVar == k3.o.f23227a) {
            S9(Zc(), true);
            com.android.camera.data.data.v.B();
        } else if (oVar == k3.o.f23228c) {
            S9(Zc(), false);
            com.android.camera.data.data.v.B();
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    public final void notifyThemeChanged(int i10, int i11) {
        super.notifyThemeChanged(i10, i11);
        this.d.i(-1, 1);
        this.f13367c.i(-1, 1);
        this.b.i(-1, 1);
        this.e.i(-1, 1);
        boolean zH = Y.a.f10219f.h();
        C1572c0 c1572c0 = this.f13364W;
        if (c1572c0 != null) {
            c1572c0.setChangeColor(zH);
        }
        StrokeAdaptiveTextView strokeAdaptiveTextView = this.f13363V;
        if (strokeAdaptiveTextView != null) {
            strokeAdaptiveTextView.setEnableStroke(!zH);
            this.f13363V.setTextColor(Y.d.f10231c.a(R.color.top_config_color_mm, zH));
        }
    }

    @Override // V3.Y
    public final boolean onBackEvent(int i10) {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        HandlerThread handlerThread;
        super.onDestroy();
        V6EffectCropView v6EffectCropView = this.f13375m;
        if (v6EffectCropView == null || (handlerThread = v6EffectCropView.f16738h0) == null) {
            return;
        }
        handlerThread.quit();
        v6EffectCropView.f16738h0 = null;
        v6EffectCropView.f16740i0 = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.f13368f.setVisibility(8);
        this.f13369g.u(7);
        this.f13377o.removeCallbacksAndMessages(null);
        this.f13381s = false;
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    @SuppressLint({"ClickableViewAccessibility"})
    public final void onResume() {
        super.onResume();
        k0(false);
        this.f13368f.setVisibility(0);
        this.f13376n.setOnTouchListener(new A(this, 0));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        this.f13368f.l();
    }

    @Override // V3.InterfaceC1087o0
    public final void onUserInteraction() {
        C3616b c3616b = this.f13374l;
        if (c3616b != null && C3616b.a() && c3616b.e) {
            LottieAnimationView lottieAnimationView = c3616b.f29994a;
            lottieAnimationView.setProgress(0.95f);
            lottieAnimationView.cancelAnimation();
            lottieAnimationView.setVisibility(8);
            c3616b.e = false;
            V3.M.impl().ifPresent(new C3615a(0));
        }
    }

    @Override // V3.InterfaceC1087o0
    @JacocoForceIgnore
    public final void pa(MeteringRectangle[] meteringRectangleArr, Rect rect, float f10, boolean z4) {
        if (this.f13372j.getVisibility() != 0) {
            this.f13377o.post(new RunnableC0532a0(this, 16));
        }
        AfRegionsView afRegionsView = this.f13372j;
        afRegionsView.getClass();
        if (meteringRectangleArr != null) {
            afRegionsView.f15891a = meteringRectangleArr[0];
            LogC.v("AfRegionsView", "setAfRegionRect: " + afRegionsView.f15891a, new Object[0]);
            afRegionsView.f15892c = rect;
            afRegionsView.d = f10;
            Matrix matrix = afRegionsView.f15893f;
            matrix.reset();
            Matrix matrix2 = afRegionsView.e;
            matrix2.reset();
            afRegionsView.f15894g.reset();
            Xb.H.c(matrix, afRegionsView.f15892c, afRegionsView.d);
            J2 j22 = afRegionsView.f15895h;
            C0535a3.z(matrix2, z4, afRegionsView.f15896i, j22.f77s, j22.f78t, afRegionsView.getWidth() / 2, afRegionsView.getHeight() / 2, afRegionsView.f15892c.width(), afRegionsView.f15892c.height());
            afRegionsView.postInvalidate();
        }
    }

    @Override // V3.InterfaceC1087o0
    @JacocoIgnore(ignore = false, key = "isSupportFacePossEnable", type = 2)
    public final void pb() {
        if (this.f13374l == null) {
            Bg.l.u(CameraSchedulers.sMainThreadScheduler, new E1(this, 15));
        } else {
            Bg.l.u(CameraSchedulers.sMainThreadScheduler, new W2(this, 14));
        }
    }

    @Override // V3.InterfaceC1087o0
    public final void pc(MotionEvent motionEvent) {
        FocusView focusView = this.f13369g;
        if (focusView != null) {
            if (!focusView.r()) {
                focusView.f16231L0 = false;
                return;
            }
            Rect rectF = V.f(focusView.f16249j, !focusView.f16272u0);
            if (focusView.f16272u0) {
                rectF.bottom = focusView.f16247i.bottom - (C3290b.f() ? 0 : focusView.f16265r.getResources().getDimensionPixelSize(R.dimen.bex));
            }
            if (!rectF.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                focusView.f16231L0 = false;
                return;
            }
            float x2 = motionEvent.getX() - focusView.f16247i.left;
            float y10 = motionEvent.getY() - focusView.f16247i.top;
            float dimensionPixelSize = focusView.getContext().getResources().getDimensionPixelSize(R.dimen.bwp);
            if (motionEvent.getActionMasked() != 0) {
                if (motionEvent.getActionMasked() == 1) {
                    focusView.f16231L0 = false;
                }
            } else if (focusView.e == 2) {
                if (FocusView.p(x2, y10, focusView.f16269t, focusView.f16271u, dimensionPixelSize) || FocusView.p(x2, y10, focusView.f16274w, focusView.f16276x, dimensionPixelSize)) {
                    focusView.f16231L0 = true;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00dc  */
    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        boolean z4;
        int i12 = this.mCurrentMode;
        super.provideAnimateElement(i10, list, i11);
        if (i11 == 4 || i11 == 2) {
            this.d.i(-1, i11);
            this.f13367c.i(-1, i11);
            this.b.i(-1, i11);
            this.e.i(-1, i11);
        }
        animateViews(i10 == 254 ? 1 : -1, list, this.f13366a);
        ig(true);
        Gd();
        S9(Zc(), true);
        Q();
        Log.d(this.TAG, "showCoverView: mCurrentMode = " + this.mCurrentMode, new Object[0]);
        int i13 = this.mCurrentMode;
        if (i13 == 189 || i13 == 212 || i13 == 213) {
            ShapeBackGroundView shapeBackGroundView = this.b;
            if (shapeBackGroundView != null) {
                shapeBackGroundView.setVisibility(0);
            }
            ShapeBackGroundView shapeBackGroundView2 = this.f13367c;
            if (shapeBackGroundView2 != null) {
                shapeBackGroundView2.setVisibility(0);
            }
        } else {
            Td();
        }
        this.f13368f.g();
        this.f13369g.u(7);
        AfRegionsView afRegionsView = this.f13372j;
        afRegionsView.f15891a = null;
        afRegionsView.postInvalidate();
        AutoFocusGridView autoFocusGridView = this.f13373k;
        autoFocusGridView.f15914k = null;
        autoFocusGridView.postInvalidate();
        this.f13370h.a();
        this.f13371i.a();
        mg(null);
        this.f13370h.setSkipDraw(false);
        this.f13373k.setSkipDraw(false);
        getBaseModule().ifPresent(new E0(this, 8));
        u0 u0Var = (u0) Z.a.i().v(u0.class);
        f0.v0 v0Var = u0Var.b;
        if (i10 != 254) {
            z4 = false;
        } else {
            f0.v0 v0Var2 = u0Var.f21976a;
            if ((v0Var2 == null ? 0 : v0Var2.e) != 4 || !C0998h.v3(F3.f.T().P())) {
                z4 = true;
            }
        }
        boolean z7 = (i11 & 256) == 256;
        int i14 = v0Var.d().left;
        Integer num = (Integer) this.b.getTag();
        if (num == null || num.intValue() != i14) {
            this.b.setTag(Integer.valueOf(i14));
            if (i14 > this.b.getCurrentWidth() || z4 || z7) {
                this.b.g(i14, list, list != null);
            }
        }
        int i15 = C3294f.f28101g - v0Var.d().right;
        Integer num2 = (Integer) this.f13367c.getTag();
        if (num2 == null || num2.intValue() != i15) {
            this.f13367c.setTag(Integer.valueOf(i15));
            if (i15 > this.f13367c.getCurrentWidth() || z4 || z7) {
                this.f13367c.g(i15, list, list != null);
            }
        }
        int i16 = v0Var.d().top;
        Integer num3 = (Integer) this.d.getTag();
        if (num3 == null || num3.intValue() != i16) {
            this.d.setTag(Integer.valueOf(i16));
            if (i16 > this.d.getCurrentMaskHeight() || z4 || z7) {
                this.d.f(i16, list, list != null);
            }
        }
        int i17 = C3294f.f28100f - v0Var.d().bottom;
        Integer num4 = (Integer) this.e.getTag();
        if (num4 == null || num4.intValue() != i17) {
            this.e.setTag(Integer.valueOf(i17));
            if (i10 == 204 && i12 == 204) {
                com.android.camera.data.data.v.g().getClass();
                this.e.f(i17, list, false);
            } else if (i17 > this.e.getCurrentMaskHeight() || z4 || z7) {
                this.e.f(i17, list, list != null);
                X.impl().ifPresent(new Vc.a(9));
            }
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        FaceView faceView = this.f13368f;
        faceView.b = (360 - i10) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
        P5.J[] jArr = faceView.f16153m;
        if (jArr != null && jArr.length > 0 && !faceView.e) {
            faceView.invalidate();
        }
        C0602o0 c0602o0 = this.f13378p;
        if (c0602o0 != null) {
            int i11 = this.mCurrentMode;
            c0602o0.d(isLandScape());
            c0602o0.a(i11, c0602o0.f349f, c0602o0.f354k == 1);
        }
        this.f13372j.invalidate();
        TrackFocusView trackFocusView = this.f13370h;
        if (trackFocusView != null) {
            trackFocusView.invalidate();
        }
        this.f13373k.invalidate();
        FocusView focusView = this.f13369g;
        if (focusView.f16268s0 != i10) {
            focusView.f16268s0 = i10;
            C2758c c2758c = focusView.f16275w0;
            i5.r rVar = c2758c.d;
            rVar.f22654Q = i10;
            if (rVar.e == 0) {
                rVar.e = 8;
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 255);
                valueAnimatorOfInt.addListener(new C2757b(c2758c));
                valueAnimatorOfInt.addUpdateListener(new com.android.camera.ui.A(c2758c, 2));
                valueAnimatorOfInt.setStartDelay(300L);
                valueAnimatorOfInt.start();
            }
            focusView.f16277x0.getClass();
            i5.e eVar = focusView.f16279y0;
            i5.r rVar2 = eVar.d;
            rVar2.f22654Q = i10;
            i5.v vVar = eVar.f22611g;
            vVar.f22680P = i10;
            if (rVar2.e == 0 && vVar.e == 0) {
                rVar2.e = 8;
                vVar.e = 8;
                ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0, 255);
                valueAnimatorOfInt2.addListener(new C2759d(eVar));
                valueAnimatorOfInt2.addUpdateListener(new z0(eVar, 1));
                valueAnimatorOfInt2.setStartDelay(300L);
                valueAnimatorOfInt2.start();
            }
            focusView.setRotation(i10);
            if (focusView.f16263q) {
                focusView.A();
            }
        }
        list.add(this.f13369g);
        list.add(this.f13363V);
        ViewGroup viewGroup = this.f13376n;
        if (viewGroup == null) {
            return;
        }
        if (i10 != 0) {
            if (i10 != 90) {
                if (i10 != 180) {
                    if (i10 != 270) {
                        return;
                    }
                }
            }
            viewGroup.announceForAccessibility(Global.getContext().getString(R.string.et9));
            return;
        }
        viewGroup.announceForAccessibility(Global.getContext().getString(R.string.et_));
    }

    @Override // V3.InterfaceC1087o0
    @JacocoForceIgnore
    public final P5.J[] ra() {
        return this.f13368f.getFaces();
    }

    @Override // V3.InterfaceC1087o0
    public final void rc() {
        this.f13376n.performHapticFeedback(0);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        ((S3.g) fVar).a(InterfaceC1087o0.class, this);
        registerBackStack(this);
    }

    @Override // V3.InterfaceC1087o0
    public final void u1(boolean z4) {
        FocusView focusView = this.f13369g;
        if (focusView == null || !focusView.f16222C0 || focusView.f16223D0 == z4) {
            return;
        }
        focusView.f16223D0 = z4;
        focusView.l();
    }

    @Override // V3.InterfaceC1087o0
    public final void u3() {
        FocusView focusView = this.f13369g;
        if (focusView != null) {
            focusView.setEVVisible(false);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((S3.g) fVar).b(InterfaceC1087o0.class, this);
        unRegisterBackStack(this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        Camera camera = (Camera) getContext();
        if (camera != null) {
            camera.uj();
        }
        wc();
        if (this.f13363V != null) {
            ie();
            boolean zH = Y.a.f10219f.h();
            this.f13363V.setEnableStroke(!zH);
            this.f13363V.setTextColor(Y.d.f10231c.a(R.color.top_config_color_mm, zH));
        }
        if (C3294f.f28108n) {
            this.b.setCurrentWidth(0);
            this.f13367c.setCurrentWidth(0);
        }
        this.b.e(C3294f.f28101g, C3294f.f28100f);
        this.b.setGravity(3);
        this.f13367c.e(C3294f.f28101g, C3294f.f28100f);
        this.f13367c.setGravity(5);
        this.d.e(C3294f.f28101g, C3294f.f28100f);
        this.d.setGravity(48);
        this.e.e(C3294f.f28101g, C3294f.f28100f);
        this.e.setGravity(80);
        Td();
    }

    @Override // V3.InterfaceC1087o0
    public final RectF[] v8(Size size) {
        RectF[] rectFArr = new RectF[0];
        FaceView faceView = this.f13368f;
        return faceView != null ? faceView.m(size, faceView.f16153m) : rectFArr;
    }

    @Override // V3.InterfaceC1087o0
    public final void w9(boolean z4) {
        FocusView focusView = this.f13369g;
        if (focusView != null) {
            focusView.setFocusType(z4);
        }
    }

    public final void wc() {
        ViewGroup viewGroup;
        if (getContext() == null || (viewGroup = this.f13376n) == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams();
        Rect rectI = com.android.camera.data.data.v.i();
        if (marginLayoutParams.height == rectI.height() && marginLayoutParams.width == rectI.width() && rectI.top == this.f13379q && rectI.left == this.f13383u) {
            return;
        }
        this.f13379q = rectI.top;
        this.f13383u = rectI.left;
        marginLayoutParams.height = rectI.height();
        marginLayoutParams.width = rectI.width();
        marginLayoutParams.topMargin = rectI.top;
        marginLayoutParams.setMarginStart(rectI.left);
        this.f13376n.setLayoutParams(marginLayoutParams);
    }

    @Override // V3.InterfaceC1087o0
    public final void wd() {
        if (isAdded()) {
            final int iIntValue = ((Integer) this.b.getTag()).intValue();
            if (iIntValue != this.b.getCurrentWidth()) {
                final int iM = C3290b.m(false);
                ShapeBackGroundView shapeBackGroundView = this.b;
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.camera.fragment.z
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        X xA;
                        FragmentMainContent fragmentMainContent = this.f15361a;
                        int currentWidth = fragmentMainContent.b.getCurrentWidth();
                        fragmentMainContent.b.setCurrentWidth((int) (((iIntValue - currentWidth) * ((Float) valueAnimator.getAnimatedValue()).floatValue()) + currentWidth));
                        fragmentMainContent.b.invalidate();
                        if (currentWidth != iM || (xA = X.a()) == null) {
                            return;
                        }
                        xA.P8();
                    }
                };
                shapeBackGroundView.a();
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                shapeBackGroundView.f16580p = valueAnimatorOfFloat;
                valueAnimatorOfFloat.setDuration(300L);
                C0542c0.p(shapeBackGroundView.f16580p);
                shapeBackGroundView.f16580p.addUpdateListener(animatorUpdateListener);
                shapeBackGroundView.f16580p.start();
            }
            if (((Integer) this.f13367c.getTag()).intValue() != this.f13367c.getCurrentWidth()) {
                ShapeBackGroundView shapeBackGroundView2 = this.f13367c;
                shapeBackGroundView2.g(((Integer) shapeBackGroundView2.getTag()).intValue(), null, true);
            }
            if (((Integer) this.d.getTag()).intValue() != this.d.getCurrentMaskHeight()) {
                ShapeBackGroundView shapeBackGroundView3 = this.d;
                shapeBackGroundView3.f(((Integer) shapeBackGroundView3.getTag()).intValue(), null, true);
            }
            if (((Integer) this.e.getTag()).intValue() != this.e.getCurrentMaskHeight()) {
                ShapeBackGroundView shapeBackGroundView4 = this.e;
                shapeBackGroundView4.f(((Integer) shapeBackGroundView4.getTag()).intValue(), null, true);
            }
        }
    }

    @Override // V3.InterfaceC1087o0
    public final void wh() {
        v0 v0Var;
        V6EffectCropView v6EffectCropView = this.f13375m;
        if (v6EffectCropView == null || (v0Var = v6EffectCropView.f16742j0) == null) {
            return;
        }
        v0Var.removeMessages(1);
        v6EffectCropView.f16742j0.removeMessages(2);
    }

    @Override // V3.InterfaceC1087o0
    public final RectF xf() {
        return this.f13386y;
    }

    @Override // V3.InterfaceC1087o0
    public final void y4(int i10, boolean z4, boolean z7, boolean z10, boolean z11) {
        this.f13384w = i10;
        this.f13385x = z10;
        FaceView faceView = this.f13368f;
        if (faceView == null) {
            Log.d(this.TAG, "updateFaceView: mFaceView is null", new Object[0]);
            return;
        }
        if (z7) {
            faceView.g();
        }
        this.f13368f.setVisibility(z4 ? 0 : 8);
        if (i10 > 0) {
            this.f13368f.setCameraDisplayOrientation(i10);
        }
        this.f13368f.setMirror(z10);
        if (z11) {
            FaceView faceView2 = this.f13368f;
            faceView2.getClass();
            faceView2.f16159s = Z.a.f().g("pref_camera_facedetection_auto_hidden_key", true) & (!faceView2.f16143f);
        }
    }

    @Override // V3.InterfaceC1087o0
    public final int y9() {
        return this.f13365Y;
    }

    @Override // V3.InterfaceC1087o0
    public final boolean z2() {
        FocusView focusView = this.f13369g;
        return focusView != null && focusView.f16231L0;
    }
}
