package com.android.camera.fragment;

import A.B2;
import A.C0559f2;
import A.C0589l2;
import A.C0628t2;
import A.D1;
import A.J2;
import A.RunnableC0567h0;
import V1.C1056g;
import V3.H0;
import V3.InterfaceC1086o;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import c5.C1426a;
import com.android.camera.ActivityBase;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.panorama.MorphoPanoramaGP3;
import com.android.camera.panorama.constant.CaptureDirection;
import com.android.camera.ui.GLTextureView;
import com.android.camera.ui.PanoMovingIndicatorView;
import com.android.camera.ui.drawable.PanoramaArrowAnimateDrawable;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.google.android.exoplayer2.audio.AacUtil;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import f6.C2341f;
import f6.InterfaceC2342g;
import io.reactivex.Completable;
import java.util.List;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import o5.C3090f;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentPanorama extends BaseFragment implements H0, Be.n, View.OnClickListener {
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13418f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13419g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f13420h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f13421i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View f13422j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ViewGroup f13423k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ImageView f13424l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public TextView f13425m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public PanoMovingIndicatorView f13426n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f13427o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public View f13428p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ImageView f13429q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public GLTextureView f13430r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f13431s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f13416a = new Handler(Looper.getMainLooper());
    public final Ui.f b = new Ui.f();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f13417c = false;
    public int d = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public CaptureDirection f13432t = CaptureDirection.HORIZONTAL;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public PanoramaArrowAnimateDrawable f13433u = new PanoramaArrowAnimateDrawable();

    public class a implements GLSurfaceView.Renderer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Q0.e f13434a = new Q0.e(0);
        public final float[] b = new float[16];

        public a() {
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
            Context context = FragmentPanorama.this.getContext();
            if (context == null) {
                Log.w(((BaseFragmentV2) FragmentPanorama.this).TAG, "onDrawFrame: context null", new Object[0]);
                return;
            }
            ActivityBase activityBase = (ActivityBase) context;
            C3090f c3090f = activityBase.f11988k0;
            if (c3090f == null) {
                Log.w(((BaseFragmentV2) FragmentPanorama.this).TAG, "onDrawFrame: renderEngine null", new Object[0]);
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
                    int width = FragmentPanorama.this.f13430r.getWidth();
                    int height = FragmentPanorama.this.f13430r.getHeight();
                    if (width >= 0 && height >= 0) {
                        dVar.g(width, height);
                        activityBase.getSurfaceTexture().b(this.b);
                        Q0.e eVar = this.f13434a;
                        float[] fArr = this.b;
                        FragmentPanorama fragmentPanorama = FragmentPanorama.this;
                        int i12 = fragmentPanorama.f13418f;
                        int i13 = fragmentPanorama.f13419g;
                        eVar.b.set(i12, i13, fragmentPanorama.f13420h + i12, fragmentPanorama.f13421i + i13);
                        eVar.d = c2341fH;
                        eVar.f7955c = fArr;
                        dVar.b(eVar);
                        dVar.g(i10, i11);
                        dVar.f21996c.c();
                        dVar.f();
                        if (FragmentPanorama.this.f13417c) {
                            FragmentPanorama.this.f13417c = false;
                            FragmentPanorama.this.f13416a.post(new D1(this, 15));
                            return;
                        }
                        return;
                    }
                    Log.w(((BaseFragmentV2) FragmentPanorama.this).TAG, "onDrawFrame: size is less than 0! width = " + width + " height = " + height, new Object[0]);
                    return;
                }
                Log.w(((BaseFragmentV2) FragmentPanorama.this).TAG, "onDrawFrame: texture or canvas null", new Object[0]);
            }
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onSurfaceChanged(GL10 gl10, int i10, int i11) {
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        }
    }

    @Override // V3.H0
    public final void D1(int i10) {
        this.f13428p.setVisibility(4);
        this.f13425m.setText(R.string.g2r);
        this.f13426n.setVisibility(0);
        PanoMovingIndicatorView panoMovingIndicatorView = this.f13426n;
        if (i10 == 3) {
            panoMovingIndicatorView.f16484g = 0;
        } else if (i10 == 4) {
            panoMovingIndicatorView.f16484g = 1;
        } else if (i10 == 5) {
            panoMovingIndicatorView.f16484g = 2;
        } else if (i10 == 6) {
            panoMovingIndicatorView.f16484g = 3;
        }
        panoMovingIndicatorView.getClass();
        panoMovingIndicatorView.f16487j = MorphoPanoramaGP3.FAST_SPEED_THRESHOLD;
        panoMovingIndicatorView.b.set(Integer.MIN_VALUE, Integer.MIN_VALUE);
        panoMovingIndicatorView.f16486i = -1.0f;
    }

    @Override // V3.H0
    public final void Ec(Bitmap bitmap) {
        if (bitmap == null) {
            this.f13429q.setImageDrawable(null);
        } else {
            this.f13429q.setImageBitmap(bitmap);
        }
    }

    @Override // V3.H0
    public final void G7(boolean z4) {
        Log.d(this.TAG, "showSmallPreview mMoveDirection " + this.d, new Object[0]);
        this.f13426n.setVisibility(8);
        sf();
        this.f13430r.requestLayout();
        this.f13428p.setVisibility(0);
        this.f13430r.c();
        this.f13430r.d();
        this.f13417c = true;
        animateViews(1, z4, this.f13422j);
    }

    @Override // V3.H0
    public final void Oc() {
        Log.d(this.TAG, "toggleCaptureDirection E", new Object[0]);
        CaptureDirection captureDirection = this.f13432t;
        CaptureDirection captureDirection2 = CaptureDirection.HORIZONTAL;
        CaptureDirection captureDirection3 = captureDirection == captureDirection2 ? CaptureDirection.VERTICAL : captureDirection2;
        this.f13432t = captureDirection3;
        if (captureDirection3 == captureDirection2) {
            this.d = Xb.I.b(getContext()) ? 4 : 3;
        } else {
            this.d = 5;
        }
        Z.a.i().o(this.d, "pref_panorana_move_direction_key");
        ke(this.f13422j);
        rf(false);
        mf(this.f13432t);
        ie();
        rf(true);
        sf();
        G4.a.d("M_panorama_", "panorama_toggle_v_h", this.f13432t == CaptureDirection.VERTICAL ? "panorama_toggle_vertical" : "panorama_toggle_horizontal");
        Log.d(this.TAG, "toggleCaptureDirection X", new Object[0]);
    }

    @Override // V3.H0
    public final void Q9(int i10, boolean z4) {
        PanoMovingIndicatorView panoMovingIndicatorView = this.f13426n;
        panoMovingIndicatorView.getClass();
        Log.i("PanoMovingIndicatorView", "setTooFast moveSpeed=" + i10 + " fastFlag:" + z4, new Object[0]);
        panoMovingIndicatorView.f16488k = Math.min(i10, AacUtil.AAC_HE_V2_MAX_RATE_BYTES_PER_SECOND);
        if (PanoMovingIndicatorView.a(r3) != panoMovingIndicatorView.f16486i) {
            Handler handler = panoMovingIndicatorView.f16483f;
            RunnableC0567h0 runnableC0567h0 = panoMovingIndicatorView.f16489l;
            if (handler.hasCallbacks(runnableC0567h0)) {
                return;
            }
            handler.post(runnableC0567h0);
        }
    }

    @Override // V3.H0
    public final void Sd() {
        int i10;
        if (this.f13428p.getVisibility() != 0) {
            PanoMovingIndicatorView panoMovingIndicatorView = this.f13426n;
            if (panoMovingIndicatorView.f16486i > 0.0f) {
                this.f13425m.setText(R.string.g2t);
                return;
            }
            Point point = panoMovingIndicatorView.b;
            int i11 = point.y;
            if (i11 != Integer.MIN_VALUE && (i10 = panoMovingIndicatorView.f16485h) != 0) {
                int i12 = panoMovingIndicatorView.f16484g;
                if (i12 != 0 && i12 != 1) {
                    i11 = point.x;
                }
                if (Math.abs(i11 - i10) >= panoMovingIndicatorView.f16485h * 0.25f) {
                    StringBuilder sbG = Mf.f.g(i11, "too far current is ", " refy is ");
                    sbG.append(panoMovingIndicatorView.f16485h);
                    Log.e("PanoMovingIndicatorView", sbG.toString(), new Object[0]);
                    this.f13425m.setText(R.string.g2s);
                    return;
                }
            }
            this.f13425m.setText(R.string.g2r);
        }
    }

    public final <T extends View> T Td(int i10) {
        if (i10 == -1) {
            return null;
        }
        return (T) this.f13422j.findViewById(i10);
    }

    @Override // V3.H0
    public final Size Tf() {
        ViewGroup viewGroup = this.f13423k;
        if (viewGroup == null) {
            Log.d(this.TAG, "get panorama thumbnail preview size, mHintFrame is null.", new Object[0]);
            return null;
        }
        int width = viewGroup.getWidth();
        int height = this.f13423k.getHeight();
        Log.d(this.TAG, B2.e(width, width, "get panorama thumbnail preview size, w: ", ", h: "), new Object[0]);
        if (width == 0 || height == 0) {
            return null;
        }
        return new Size(width, height);
    }

    public final void We(GLTextureView gLTextureView) {
        if (gLTextureView.getRenderer() == null) {
            a aVar = new a();
            gLTextureView.setEGLContextClientVersion(3);
            gLTextureView.setEGLShareContextGetter(new C0559f2(this, 2));
            gLTextureView.setRenderer(aVar);
            gLTextureView.setRenderMode(0);
        }
    }

    @Override // V3.H0
    public final void Y2(Point point, int i10) {
        PanoMovingIndicatorView panoMovingIndicatorView = this.f13426n;
        panoMovingIndicatorView.b.set(point.x, point.y);
        panoMovingIndicatorView.f16485h = i10;
        panoMovingIndicatorView.invalidate();
    }

    @Override // V3.H0
    public final int Yb() {
        return this.d;
    }

    @Override // V3.H0
    public final void f5() {
        Log.d(this.TAG, "setShootUI", new Object[0]);
        setClickEnable(false);
        this.f13426n.setVisibility(8);
        this.f13428p.setVisibility(0);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 4080;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.el9;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentPanorama";
    }

    public final void ie() {
        int dimensionPixelSize;
        int i10;
        Size sizeL = getCameraMainViewModel().f18266i.getCameraManager().L();
        int width = sizeL.getWidth();
        int height = sizeL.getHeight();
        J2 j2B = ((Camera) getContext()).B();
        int iMin = Math.min(j2B.f62a, j2B.b);
        int iMax = Math.max(j2B.f62a, j2B.b);
        CaptureDirection captureDirection = com.android.camera.data.data.v.J(getContext()) ? CaptureDirection.VERTICAL : CaptureDirection.HORIZONTAL;
        int iL = com.android.camera.data.data.v.l(getContext());
        if (captureDirection != this.f13432t) {
            Log.d(this.TAG, "initPreviewLayout direction changed", new Object[0]);
            Oc();
        } else if (iL != this.d) {
            this.d = iL;
            Z.a.i().o(iL, "pref_panorana_move_direction_key");
            sf();
        }
        CaptureDirection captureDirection2 = this.f13432t;
        CaptureDirection captureDirection3 = CaptureDirection.VERTICAL;
        if (captureDirection2 == captureDirection3) {
            dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.d6u);
            i10 = (int) (((dimensionPixelSize / 0.9f) * iMax) / iMin);
            View viewTd = Td(R.id.pano_preview_hint_frame);
            if (viewTd != null) {
                viewTd.setVisibility(8);
            }
        } else {
            int dimensionPixelSize2 = getContext().getResources().getDimensionPixelSize(R.dimen.d6r);
            dimensionPixelSize = (iMin * dimensionPixelSize2) / ((int) (iMax * 0.8f));
            i10 = dimensionPixelSize2;
        }
        Log.d(this.TAG, A.O.c(C0589l2.b(dimensionPixelSize, i10, "initPreviewLayout ", "x", ", "), width, height, "x"), new Object[0]);
        ViewGroup.LayoutParams layoutParams = this.f13430r.getLayoutParams();
        layoutParams.width = dimensionPixelSize;
        layoutParams.height = i10;
        if (this.f13432t == captureDirection3) {
            int i11 = (int) (dimensionPixelSize / 0.9f);
            this.f13420h = i11;
            this.f13421i = i10;
            this.f13418f = (-(i11 - dimensionPixelSize)) / 2;
            this.f13419g = 0;
        } else {
            this.f13420h = dimensionPixelSize;
            int i12 = (dimensionPixelSize * width) / height;
            this.f13421i = i12;
            this.f13418f = 0;
            this.f13419g = (-(i12 - i10)) / 2;
        }
        this.f13430r.requestLayout();
        this.f13425m.setText(R.string.g2p);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f13422j = view;
        Resources resources = getResources();
        this.f13431s = (resources.getDimensionPixelOffset(R.dimen.d6n) - resources.getDimensionPixelOffset(R.dimen.d6p)) / 2;
        int iL = com.android.camera.data.data.v.l(getContext());
        this.d = iL;
        if (iL == 3 || iL == 4) {
            this.f13432t = CaptureDirection.HORIZONTAL;
        } else {
            this.f13432t = CaptureDirection.VERTICAL;
        }
    }

    public final void ke(View view) {
        Rect rectP = C3290b.p(1);
        Rect rectG = C3290b.g(5);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.width = rectP.width();
        int i10 = rectP.top - rectG.top;
        int iE = C3290b.L() ? 0 : C3290b.E() + C3290b.H();
        if (i10 < iE && !C3290b.P()) {
            marginLayoutParams.topMargin = iE;
            marginLayoutParams.height = rectP.height() - iE;
        } else if (this.f13432t == CaptureDirection.VERTICAL && C3290b.P()) {
            marginLayoutParams.topMargin = i10 - ((rectP.width() - rectP.height()) / 2);
            marginLayoutParams.height = rectP.width();
        } else {
            marginLayoutParams.topMargin = i10;
            marginLayoutParams.height = rectP.height();
        }
        marginLayoutParams.setMarginStart(rectP.left - rectG.left);
        marginLayoutParams.setMarginEnd(rectG.right - rectP.right);
        view.setLayoutParams(marginLayoutParams);
    }

    @Override // V3.H0
    public final void m0() {
        Log.d(this.TAG, "resetShootUI", new Object[0]);
        setClickEnable(true);
        this.f13428p.setVisibility(4);
        this.f13426n.setVisibility(8);
        this.f13425m.setText(R.string.g2p);
    }

    public final void mf(CaptureDirection captureDirection) {
        Log.d(this.TAG, "initViewByCaptureDirection isVertical " + captureDirection, new Object[0]);
        boolean z4 = captureDirection == CaptureDirection.VERTICAL;
        boolean z7 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.b4()) {
            TextView textView = (TextView) Td(R.id.pano_use_hint_vertical);
            this.f13425m = textView;
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) textView.getLayoutParams();
            layoutParams.topMargin = getResources().getDimensionPixelOffset(R.dimen.d6x);
            if (C3290b.Q()) {
                layoutParams.topMargin = C3290b.D(getContext()) + layoutParams.topMargin;
            } else if (z4 && C3290b.P()) {
                Rect rectP = C3290b.p(1);
                layoutParams.topMargin = ((rectP.width() - rectP.height()) / 2) + layoutParams.topMargin;
            }
            Td(R.id.pano_use_hint).setVisibility(8);
        } else {
            this.f13425m = (TextView) Td(R.id.pano_use_hint);
        }
        MiThemeCompat.getImpl().getOperationTips().setPanoramaTipBackground(getContext(), this.f13425m);
        ImageView imageView = (ImageView) Td(z4 ? R.id.pano_arrow_vertical : R.id.pano_arrow);
        this.f13424l = imageView;
        PanoramaArrowAnimateDrawable panoramaArrowAnimateDrawable = (PanoramaArrowAnimateDrawable) imageView.getDrawable();
        this.f13433u = panoramaArrowAnimateDrawable;
        if (panoramaArrowAnimateDrawable == null) {
            PanoramaArrowAnimateDrawable panoramaArrowAnimateDrawable2 = new PanoramaArrowAnimateDrawable();
            this.f13433u = panoramaArrowAnimateDrawable2;
            this.f13424l.setImageDrawable(panoramaArrowAnimateDrawable2);
        }
        this.e = getResources().getDimensionPixelSize(R.dimen.d6o);
        this.f13429q = (ImageView) Td(z4 ? R.id.panorama_image_preview_vertical : R.id.panorama_image_preview);
        this.f13430r = (GLTextureView) Td(z4 ? R.id.panorama_still_preview_vertical : R.id.panorama_still_preview);
        this.f13426n = (PanoMovingIndicatorView) Td(z4 ? R.id.pano_move_direction_view_vertical : R.id.pano_move_direction_view);
        this.f13427o = Td(z4 ? R.id.pano_move_reference_line_vertical : R.id.pano_move_reference_line);
        this.f13428p = Td(z4 ? R.id.pano_still_preview_hint_area_vertical : R.id.pano_still_preview_hint_area);
        ViewGroup viewGroup = (ViewGroup) Td(z4 ? R.id.pano_preview_hint_frame_vertical : R.id.pano_preview_hint_frame);
        this.f13423k = viewGroup;
        viewGroup.setContentDescription(getString(z4 ? R.string.etd : R.string.etc));
        this.f13423k.setVisibility(0);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f13423k.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f13422j.getLayoutParams();
        if (z4) {
            if (C3290b.Q()) {
                int iD = (marginLayoutParams.height - C3290b.D(getContext())) - (getResources().getDimensionPixelOffset(R.dimen.d6x) * 3);
                layoutParams2.height = iD;
                layoutParams2.topMargin = marginLayoutParams.height - iD;
            } else if (C3290b.V()) {
                layoutParams2.height = marginLayoutParams.height - C3290b.i();
                layoutParams2.topMargin = 0;
            } else {
                int iMin = Math.min(marginLayoutParams.height, C3290b.U() ? getResources().getDimensionPixelSize(R.dimen.d5m) : getResources().getDimensionPixelSize(R.dimen.d6v));
                layoutParams2.height = iMin;
                if (C3294f.f28108n) {
                    layoutParams2.topMargin = (marginLayoutParams.height - iMin) / 2;
                } else {
                    layoutParams2.topMargin = ((marginLayoutParams.height - C1056g.a(getContext(), 1, false).height) - layoutParams2.height) / 2;
                }
            }
        } else if (C3294f.f28108n) {
            int i10 = marginLayoutParams.height;
            layoutParams2.width = i10;
            layoutParams2.topMargin = (i10 - layoutParams2.height) / 2;
            layoutParams2.setMarginStart((marginLayoutParams.width - i10) / 2);
        } else {
            if (C3290b.U()) {
                layoutParams2.topMargin = ((marginLayoutParams.height - marginLayoutParams.topMargin) - getResources().getDimensionPixelSize(R.dimen.d6r)) / 2;
            } else {
                layoutParams2.topMargin = Math.round(C3290b.p(1).height() * 0.35f);
            }
            layoutParams2.width = this.f13422j.getLayoutParams().width;
            layoutParams2.setMarginStart(0);
        }
        this.f13423k.setLayoutParams(layoutParams2);
        this.f13423k.setRotation((360 - C3294f.f(getActivity())) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY);
        this.f13423k.setOnClickListener(this);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyAfterFrameAvailable(int i10) {
        super.notifyAfterFrameAvailable(i10);
        G7(true);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyDataChanged(int i10, int i11) {
        super.notifyDataChanged(i10, i11);
        ie();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isSupportSplitInner", type = 0)
    public final void notifyLayoutChange() {
        super.notifyLayoutChange();
        InterfaceC1086o.impl().ifPresent(new Vc.a(10));
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00f6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        int i10;
        int i11;
        ObjectAnimator objectAnimatorOfFloat;
        int id2 = view.getId();
        if ((id2 != R.id.pano_preview_hint_frame && id2 != R.id.pano_preview_hint_frame_vertical) || !isEnableClick()) {
            return;
        }
        int i12 = this.d;
        if (i12 == 4) {
            this.f13423k.setContentDescription(getString(R.string.etc));
            i10 = 3;
        } else if (i12 == 3) {
            this.f13423k.setContentDescription(getString(R.string.etb));
            i10 = 4;
        } else if (i12 == 5) {
            this.f13423k.setContentDescription(getString(R.string.eta));
            i10 = 6;
        } else if (i12 != 6) {
            Log.w(this.TAG, "pano_preview_hint_frame direction not changed due to error mMoveDirection", new Object[0]);
            return;
        } else {
            this.f13423k.setContentDescription(getString(R.string.etd));
            i10 = 5;
        }
        LogU.i(this.TAG, "pano_preview_hint_frame direction from " + this.d + " to " + i10);
        G4.a.d("M_panorama_", "panorama_direction", C1426a.k(this.d));
        this.d = i10;
        float translationX = this.f13424l.getTranslationX();
        float translationY = this.f13424l.getTranslationY();
        float transformationRatio = this.f13433u.getTransformationRatio();
        int i13 = this.d;
        if (i13 != 3) {
            if (i13 == 4) {
                translationX = ((this.f13423k.getLayoutParams().width - this.f13420h) - this.e) - this.f13424l.getLayoutParams().width;
            } else {
                if (i13 != 5) {
                    if (i13 == 6) {
                        translationY = -((((this.f13423k.getLayoutParams().height - this.f13421i) - this.e) - this.f13424l.getLayoutParams().width) - this.f13431s);
                    }
                    i11 = this.d;
                    if (i11 == 3 || i11 == 4) {
                        ImageView imageView = this.f13424l;
                        objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "translationX", imageView.getTranslationX(), translationX);
                    } else {
                        ImageView imageView2 = this.f13424l;
                        objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView2, "translationY", imageView2.getTranslationY(), translationY);
                    }
                    objectAnimatorOfFloat.setDuration(500L);
                    PanoramaArrowAnimateDrawable panoramaArrowAnimateDrawable = this.f13433u;
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(panoramaArrowAnimateDrawable, "transformationRatio", panoramaArrowAnimateDrawable.getTransformationRatio(), transformationRatio);
                    objectAnimatorOfFloat2.setDuration(200L);
                    GLTextureView gLTextureView = this.f13430r;
                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(gLTextureView, "alpha", gLTextureView.getAlpha(), 0.0f);
                    objectAnimatorOfFloat3.setDuration(250L);
                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.f13430r, "alpha", 0.0f, 1.0f);
                    objectAnimatorOfFloat4.setDuration(250L);
                    objectAnimatorOfFloat4.addListener(new H(this));
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playSequentially(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    Ui.f fVar = this.b;
                    objectAnimatorOfFloat.setInterpolator(fVar);
                    animatorSet.setInterpolator(fVar);
                    objectAnimatorOfFloat2.setInterpolator(new G());
                    animatorSet2.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, animatorSet);
                    animatorSet2.start();
                    Z.a.i().o(i10, "pref_panorana_move_direction_key");
                    if (C0628t2.f402f.d && isAdded()) {
                        this.f13423k.sendAccessibilityEvent(8);
                        return;
                    }
                    return;
                }
                translationY = -((this.f13421i + this.e) - this.f13431s);
            }
            transformationRatio = 0.0f;
            i11 = this.d;
            if (i11 == 3) {
                ImageView imageView3 = this.f13424l;
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView3, "translationX", imageView3.getTranslationX(), translationX);
            }
            objectAnimatorOfFloat.setDuration(500L);
            PanoramaArrowAnimateDrawable panoramaArrowAnimateDrawable2 = this.f13433u;
            ObjectAnimator objectAnimatorOfFloat22 = ObjectAnimator.ofFloat(panoramaArrowAnimateDrawable2, "transformationRatio", panoramaArrowAnimateDrawable2.getTransformationRatio(), transformationRatio);
            objectAnimatorOfFloat22.setDuration(200L);
            GLTextureView gLTextureView2 = this.f13430r;
            ObjectAnimator objectAnimatorOfFloat32 = ObjectAnimator.ofFloat(gLTextureView2, "alpha", gLTextureView2.getAlpha(), 0.0f);
            objectAnimatorOfFloat32.setDuration(250L);
            ObjectAnimator objectAnimatorOfFloat42 = ObjectAnimator.ofFloat(this.f13430r, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat42.setDuration(250L);
            objectAnimatorOfFloat42.addListener(new H(this));
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playSequentially(objectAnimatorOfFloat32, objectAnimatorOfFloat42);
            AnimatorSet animatorSet22 = new AnimatorSet();
            Ui.f fVar2 = this.b;
            objectAnimatorOfFloat.setInterpolator(fVar2);
            animatorSet3.setInterpolator(fVar2);
            objectAnimatorOfFloat22.setInterpolator(new G());
            animatorSet22.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat22, animatorSet3);
            animatorSet22.start();
            Z.a.i().o(i10, "pref_panorana_move_direction_key");
            if (C0628t2.f402f.d) {
                return;
            } else {
                return;
            }
        }
        translationX = this.f13420h + this.e;
        transformationRatio = 2.0f;
        i11 = this.d;
        if (i11 == 3) {
        }
        objectAnimatorOfFloat.setDuration(500L);
        PanoramaArrowAnimateDrawable panoramaArrowAnimateDrawable22 = this.f13433u;
        ObjectAnimator objectAnimatorOfFloat222 = ObjectAnimator.ofFloat(panoramaArrowAnimateDrawable22, "transformationRatio", panoramaArrowAnimateDrawable22.getTransformationRatio(), transformationRatio);
        objectAnimatorOfFloat222.setDuration(200L);
        GLTextureView gLTextureView22 = this.f13430r;
        ObjectAnimator objectAnimatorOfFloat322 = ObjectAnimator.ofFloat(gLTextureView22, "alpha", gLTextureView22.getAlpha(), 0.0f);
        objectAnimatorOfFloat322.setDuration(250L);
        ObjectAnimator objectAnimatorOfFloat422 = ObjectAnimator.ofFloat(this.f13430r, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat422.setDuration(250L);
        objectAnimatorOfFloat422.addListener(new H(this));
        AnimatorSet animatorSet32 = new AnimatorSet();
        animatorSet32.playSequentially(objectAnimatorOfFloat322, objectAnimatorOfFloat422);
        AnimatorSet animatorSet222 = new AnimatorSet();
        Ui.f fVar22 = this.b;
        objectAnimatorOfFloat.setInterpolator(fVar22);
        animatorSet32.setInterpolator(fVar22);
        objectAnimatorOfFloat222.setInterpolator(new G());
        animatorSet222.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat222, animatorSet32);
        animatorSet222.start();
        Z.a.i().o(i10, "pref_panorana_move_direction_key");
        if (C0628t2.f402f.d) {
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        Log.d(this.TAG, "onStart: ", new Object[0]);
        this.f13430r.c();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        Log.d(this.TAG, "onStop: ", new Object[0]);
        this.f13430r.b();
        this.f13429q.setImageDrawable(null);
        animateViews(-1, false, this.f13422j);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if ((i11 & 256) != 0) {
            InterfaceC1086o.impl().ifPresent(new Vc.a(10));
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        ((S3.g) fVar).a(H0.class, this);
    }

    public final void rf(boolean z4) {
        if (z4) {
            this.f13425m.setVisibility(0);
            this.f13424l.setVisibility(0);
            this.f13423k.setVisibility(0);
            this.f13428p.setVisibility(0);
            this.f13430r.c();
            return;
        }
        this.f13425m.setVisibility(8);
        this.f13424l.setVisibility(8);
        this.f13423k.setVisibility(8);
        this.f13428p.setVisibility(4);
        this.f13430r.b();
    }

    public final void sf() {
        Log.d(this.TAG, "updateIndicatorLayoutParams " + this.d, new Object[0]);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f13430r.getLayoutParams();
        int i10 = this.d;
        if (i10 == 4) {
            layoutParams.removeRule(9);
            layoutParams.addRule(11);
            this.f13424l.setTranslationX(((this.f13423k.getLayoutParams().width - this.f13420h) - this.e) - this.f13424l.getLayoutParams().width);
            this.f13424l.setTranslationY(0.0f);
            this.f13433u.setTransformationRatio(0.0f);
            return;
        }
        if (i10 == 3) {
            layoutParams.removeRule(11);
            layoutParams.addRule(9);
            this.f13424l.setTranslationX(this.f13420h + this.e);
            this.f13424l.setTranslationY(0.0f);
            this.f13433u.setTransformationRatio(2.0f);
            return;
        }
        if (i10 == 5) {
            layoutParams.removeRule(10);
            layoutParams.addRule(12);
            this.f13424l.setTranslationY(-((this.f13421i + this.e) - this.f13431s));
            this.f13424l.setTranslationX(0.0f);
            this.f13433u.setTransformationRatio(2.0f);
            return;
        }
        if (i10 == 6) {
            layoutParams.removeRule(12);
            layoutParams.addRule(10);
            this.f13424l.setTranslationY(-((((this.f13423k.getLayoutParams().height - this.f13421i) - this.e) - this.f13424l.getLayoutParams().width) - this.f13431s));
            this.f13424l.setTranslationX(0.0f);
            this.f13433u.setTransformationRatio(0.0f);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((S3.g) fVar).b(H0.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        ke(view);
        mf(this.f13432t);
        We((GLTextureView) Td(R.id.panorama_still_preview));
        We((GLTextureView) Td(R.id.panorama_still_preview_vertical));
        rf(false);
        rf(true);
        sf();
    }

    @Override // V3.H0, Be.n
    public final void z() {
        View view = this.f13428p;
        if (view == null || !view.isShown()) {
            return;
        }
        this.f13430r.d();
    }

    @Override // V3.H0
    public final ViewGroup zc() {
        return this.f13423k;
    }
}
