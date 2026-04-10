package com.android.camera.fragment;

import A.C0559f2;
import A.J2;
import A.X3;
import V3.w1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.annotation.UiThread;
import androidx.core.view.ViewCompat;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.ActivityBase;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.ui.GLTextureView;
import com.android.camera.wideselfie.DrawImageView;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import f6.C2341f;
import f6.C2343h;
import f6.InterfaceC2342g;
import io.reactivex.Completable;
import java.util.List;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import o5.C3090f;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentWideSelfie extends BaseFragment implements w1 {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f13457V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public b f13458W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public DrawImageView f13459a;
    public RelativeLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public GLTextureView f13460c;
    public TextView d;
    public TextView e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f13461f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ViewGroup f13462g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public LottieAnimationView f13463h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View f13464i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile boolean f13465j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f13466k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f13467l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f13468m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f13469n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f13470o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f13471p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f13472q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f13473r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f13474s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f13475t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f13476u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f13477w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f13478x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f13479y;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            super.onAnimationCancel(animator);
            FragmentWideSelfie.this.f13463h.setVisibility(8);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            FragmentWideSelfie.this.f13463h.setVisibility(8);
        }
    }

    public class b implements GLSurfaceView.Renderer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Q0.e f13481a = new Q0.e(0);
        public final float[] b = new float[16];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Q0.l f13482c = new Q0.l();
        public final C2343h d = new C2343h(6.0f, com.android.camera.data.data.o.x());
        public final Handler e = new Handler(Looper.getMainLooper());

        public b() {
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
        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onDrawFrame(GL10 gl10) {
            Context context = FragmentWideSelfie.this.getContext();
            if (context == null) {
                Log.w(((BaseFragmentV2) FragmentWideSelfie.this).TAG, "onDrawFrame: context null", new Object[0]);
                return;
            }
            ActivityBase activityBase = (ActivityBase) context;
            C3090f c3090f = activityBase.f11988k0;
            if (c3090f == null) {
                Log.w(((BaseFragmentV2) FragmentWideSelfie.this).TAG, "onDrawFrame: renderEngine null", new Object[0]);
                return;
            }
            synchronized (c3090f.f27132p.f1154p) {
                C2341f c2341fH = c3090f.h();
                O5.d dVar = c3090f.f27131o;
                if (!activityBase.getSurfaceTexture().e() && dVar != null) {
                    InterfaceC2342g.a();
                    int i10 = dVar.f22000i;
                    int i11 = dVar.f22001j;
                    dVar.f21996c.d();
                    int width = FragmentWideSelfie.this.f13460c.getWidth();
                    int height = FragmentWideSelfie.this.f13460c.getHeight();
                    dVar.g(width, height);
                    activityBase.getSurfaceTexture().b(this.b);
                    if (FragmentWideSelfie.this.f13457V) {
                        float[] fArr = this.b;
                        Matrix.translateM(fArr, 0, 0.5f, 0.5f, 0.0f);
                        Matrix.rotateM(this.b, 0, C3294f.k(C3294f.f(r1.getActivity())), 0.0f, 0.0f, 1.0f);
                        Matrix.translateM(fArr, 0, -0.5f, -0.5f, 0.0f);
                    }
                    Q0.e eVar = this.f13481a;
                    eVar.a(c2341fH, this.b, new Rect(0, 0, width, height));
                    dVar.b(eVar);
                    Q0.l lVar = this.f13482c;
                    float f10 = width;
                    float f11 = height;
                    C2343h c2343h = this.d;
                    lVar.b = 0.0f;
                    lVar.f7966c = 0.0f;
                    lVar.d = f10;
                    lVar.e = f11;
                    lVar.f7967f = c2343h;
                    lVar.f7951a = 1;
                    dVar.b(lVar);
                    dVar.g(i10, i11);
                    dVar.f21996c.c();
                    dVar.f();
                    if (FragmentWideSelfie.this.f13465j) {
                        FragmentWideSelfie.this.f13465j = false;
                        this.e.post(new X3(this, 14));
                        return;
                    }
                    return;
                }
                Log.w(((BaseFragmentV2) FragmentWideSelfie.this).TAG, "onDrawFrame: texture or canvas null", new Object[0]);
            }
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onSurfaceChanged(GL10 gl10, int i10, int i11) {
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        }
    }

    @JacocoForceIgnore
    public static void Gd(View view) {
        if (view.getVisibility() == 0) {
            return;
        }
        O.a.d(view);
    }

    @Override // V3.w1
    @UiThread
    public final void Bh(@Nullable Bitmap bitmap, Rect rect, Rect rect2) {
        if (bitmap != null && this.f13466k && this.b.getVisibility() == 0) {
            this.b.setVisibility(8);
            Log.d(this.TAG, "updatePreviewBitmap: set stillPreviewLayout gone", new Object[0]);
        }
        this.f13459a.a(bitmap, rect, rect2);
    }

    @Override // V3.w1
    @JacocoForceIgnore
    public final void S5(int i10, boolean z4, boolean z7) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f13462g.getLayoutParams();
        if (z4) {
            layoutParams.height -= i10;
            if (z7) {
                layoutParams.topMargin += i10;
            }
        } else {
            int i11 = layoutParams.width;
            layoutParams.width = i11 - i10;
            if (z7) {
                layoutParams.setMarginStart(((C3290b.g(5).width() - i11) / 2) + i10);
            } else {
                layoutParams.setMarginStart((C3290b.g(5).width() - i11) / 2);
            }
            layoutParams.removeRule(14);
        }
        this.f13462g.requestLayout();
    }

    public final void Td(boolean z4) {
        DrawImageView drawImageView = this.f13459a;
        if (drawImageView == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) drawImageView.getLayoutParams();
        if (z4) {
            if (this.f13457V) {
                layoutParams.width = this.f13478x;
                layoutParams.height = this.f13477w;
            } else {
                layoutParams.width = this.f13477w;
                layoutParams.height = this.f13478x;
            }
            layoutParams.topMargin = this.f13479y;
        } else {
            layoutParams.width = this.f13474s;
            layoutParams.height = this.f13475t;
            layoutParams.topMargin = this.f13476u;
        }
        if (C3290b.U()) {
            layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.e0k) + layoutParams.topMargin;
        }
        this.f13459a.requestLayout();
    }

    public final void We() {
        O.b.e(this.d);
        O.b.e(this.e);
        O.b.e(this.f13461f);
        if (this.f13457V) {
            boolean z4 = C3294f.f28108n;
            this.f13459a.b(z4);
            Gd(this.d);
            ke(z4);
            Td(z4);
            ie(z4);
            return;
        }
        if (!isLandScape()) {
            Log.d(this.TAG, "updateUiLayout Portrait", new Object[0]);
            this.f13459a.b(false);
            Gd(this.d);
            ke(false);
            Td(false);
            ie(false);
            return;
        }
        Log.d(this.TAG, "updateUiLayout LandScape", new Object[0]);
        this.f13459a.b(true);
        if (isLeftLandScape()) {
            Gd(this.e);
        } else if (isRightLandScape()) {
            Gd(this.f13461f);
        }
        ke(true);
        Td(true);
        ie(true);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 4094;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.eoa;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentWideSelfie";
    }

    public final void ie(boolean z4) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.b.getLayoutParams();
        if (this.f13457V) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f13460c.getLayoutParams();
            if (z4) {
                layoutParams2.width = this.f13468m;
                layoutParams2.height = this.f13467l;
            } else {
                layoutParams2.width = this.f13467l;
                layoutParams2.height = this.f13468m;
            }
            layoutParams.topMargin = this.f13471p + 2;
            if (C3290b.U()) {
                layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.e0k) + layoutParams.topMargin;
            }
            this.f13460c.requestLayout();
        } else if (z4) {
            layoutParams.topMargin = androidx.appcompat.widget.a.b(this.f13473r - 2, this.f13468m, 2, this.f13471p + 1);
        } else {
            layoutParams.topMargin = this.f13471p + 1;
        }
        this.b.requestLayout();
    }

    @Override // V3.w1
    public final void initPreviewLayout() {
        J2 j2B = ((Camera) getContext()).B();
        int iMin = Math.min(j2B.f62a, j2B.b);
        int iMax = Math.max(j2B.f62a, j2B.b);
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.e0j);
        int i10 = (iMin * dimensionPixelSize) / iMax;
        ViewGroup.LayoutParams layoutParams = this.f13460c.getLayoutParams();
        layoutParams.width = i10;
        layoutParams.height = dimensionPixelSize;
        this.f13460c.requestLayout();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        Log.d(this.TAG, "initView", new Object[0]);
        this.f13464i = view;
        animateViews(-1, false, view);
        this.d = (TextView) this.f13464i.findViewById(R.id.wideselfie_use_hint_text);
        this.e = (TextView) this.f13464i.findViewById(R.id.wideselfie_use_hint_text_left);
        this.f13461f = (TextView) this.f13464i.findViewById(R.id.wideselfie_use_hint_text_right);
        this.e.setSelected(true);
        this.f13461f.setSelected(true);
        this.f13463h = (LottieAnimationView) this.f13464i.findViewById(R.id.wideselfie_guide_image);
        ViewCompat.setRotation(this.e, 90.0f);
        ViewCompat.setRotation(this.f13461f, -90.0f);
        this.f13459a = (DrawImageView) this.f13464i.findViewById(R.id.wideselfie_progress_image);
        this.f13460c = (GLTextureView) this.f13464i.findViewById(R.id.wideselfie_still_preview);
        this.b = (RelativeLayout) this.f13464i.findViewById(R.id.wideselfie_still_preview_layout);
        this.f13462g = (ViewGroup) this.f13464i.findViewById(R.id.wideselfie_thumbnail_layout);
        DrawImageView drawImageView = this.f13459a;
        int i10 = this.f13467l;
        int i11 = this.f13468m;
        int i12 = this.f13469n;
        int i13 = this.f13473r;
        drawImageView.f17244i = i10;
        drawImageView.f17245j = i11;
        drawImageView.f17246k = i12;
        drawImageView.f17247l = i13;
        if (this.f13460c.getRenderer() == null) {
            this.f13458W = new b();
            this.f13460c.setEGLContextClientVersion(3);
            this.f13460c.setEGLShareContextGetter(new C0559f2(this, 3));
            this.f13460c.setRenderer(this.f13458W);
            this.f13460c.setRenderMode(0);
        }
        ke(false);
        Td(false);
    }

    public final void ke(boolean z4) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f13462g.getLayoutParams();
        if (!z4) {
            layoutParams.width = this.f13469n;
            layoutParams.height = this.f13470o;
        } else if (this.f13457V) {
            layoutParams.width = this.f13473r;
            layoutParams.height = this.f13472q + 1;
        } else {
            layoutParams.width = this.f13472q;
            layoutParams.height = this.f13473r;
        }
        layoutParams.setMarginStart(0);
        layoutParams.setMarginEnd(0);
        layoutParams.topMargin = this.f13471p;
        if (C3290b.U()) {
            layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.e0k) + layoutParams.topMargin;
        }
        layoutParams.addRule(14);
        this.f13462g.requestLayout();
    }

    @Override // V3.w1
    public final void m0() {
        Log.d(this.TAG, "resetShootUI", new Object[0]);
        this.f13466k = false;
        setClickEnable(true);
        this.f13459a.setVisibility(8);
        this.b.setVisibility(0);
        We();
        this.f13460c.c();
        this.d.setText(R.string.gx_);
        this.e.setText(R.string.gx_);
        this.f13461f.setText(R.string.gx_);
        if (this.f13463h.getVisibility() == 0) {
            this.f13463h.cancelAnimation();
            this.f13463h.setVisibility(8);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyAfterFrameAvailable(int i10) {
        super.notifyAfterFrameAvailable(i10);
        if (this.mCurrentMode == 176) {
            Log.d(this.TAG, "showSmallPreview", new Object[0]);
            this.f13459a.setBorderColor(-1);
            this.f13458W.d.b = -1;
            this.f13460c.requestLayout();
            this.f13460c.c();
            this.f13460c.d();
            this.b.setVisibility(0);
            this.f13465j = true;
            animateViews(1, true, this.f13464i);
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyDataChanged(int i10, int i11) {
        super.notifyDataChanged(i10, i11);
        if (this.f13460c.getLayoutParams().width == 0 || this.f13460c.getLayoutParams().height == 0) {
            initPreviewLayout();
        }
    }

    @Override // V3.w1
    public final void od(@StringRes int i10) {
        this.d.setText(i10);
        int i11 = R.string.gxf;
        if (i10 != R.string.gxe) {
            i11 = i10 == R.string.gxf ? R.string.gxe : i10;
        }
        CharSequence text = getResources().getText(i11);
        if (!TextUtils.equals(text, this.f13461f.getText())) {
            this.f13461f.setText(text);
            this.f13461f.setSelected(true);
        }
        if (i10 == R.string.gxd) {
            i10 = R.string.gxc;
        } else if (i10 == R.string.gxc) {
            i10 = R.string.gxd;
        }
        CharSequence text2 = getResources().getText(i10);
        if (TextUtils.equals(text2, this.e.getText())) {
            return;
        }
        this.e.setText(text2);
        this.e.setSelected(true);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        J5.b bVarA = J5.b.a(getContext());
        bVarA.b(getContext());
        this.f13467l = bVarA.f3867a;
        this.f13468m = bVarA.b;
        this.f13469n = bVarA.f3868c;
        this.f13470o = bVarA.d;
        this.f13471p = bVarA.e;
        this.f13472q = bVarA.f3869f;
        this.f13473r = bVarA.f3870g;
        this.f13474s = bVarA.f3871h;
        this.f13475t = bVarA.f3872i;
        this.f13476u = bVarA.f3873j;
        this.f13477w = bVarA.f3874k;
        this.f13478x = bVarA.f3875l;
        this.f13479y = bVarA.f3876m;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        this.f13460c.c();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f13460c.b();
        animateViews(-1, false, this.f13464i);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if (i10 != 176) {
            animateViews(-1, list, this.f13464i);
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        if (isLandScape()) {
            this.f13463h.cancelAnimation();
            this.f13463h.setVisibility(8);
        }
        if (this.f13466k) {
            return;
        }
        We();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        ((S3.g) fVar).a(w1.class, this);
    }

    @Override // V3.w1
    public final void requestRender() {
        RelativeLayout relativeLayout = this.b;
        if (relativeLayout == null || !relativeLayout.isShown()) {
            return;
        }
        this.f13460c.d();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((S3.g) fVar).b(w1.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        this.f13457V = C3290b.U() || C3290b.N() || C3290b.P();
        J5.b bVarA = J5.b.a(getContext());
        bVarA.c(getContext());
        this.f13471p = bVarA.e;
        this.f13476u = bVarA.f3873j;
        this.f13479y = bVarA.f3876m;
        We();
    }

    @Override // V3.w1
    public final void xb() {
        Log.d(this.TAG, "setShootingUI", new Object[0]);
        this.f13466k = true;
        setClickEnable(false);
        this.f13459a.a(null, null, null);
        DrawImageView drawImageView = this.f13459a;
        boolean z4 = this.f13457V;
        int iF = C3294f.f(getActivity());
        drawImageView.b = z4;
        drawImageView.f17240c = iF;
        Log.d("DrawImageView", "setIfInPadMode: isPadMode=" + z4 + ", degree=" + iF, new Object[0]);
        this.f13459a.setVisibility(0);
        if (isLandScape()) {
            return;
        }
        this.f13463h.setVisibility(0);
        this.f13463h.playAnimation();
        this.f13463h.addAnimatorListener(new a());
    }
}
