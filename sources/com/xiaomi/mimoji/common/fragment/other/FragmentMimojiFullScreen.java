package com.xiaomi.mimoji.common.fragment.other;

import A.C0563g1;
import A.C0622s1;
import A.D1;
import A.G0;
import A.N2;
import A.RunnableC0556f;
import A.X3;
import A.Z2;
import A3.B2;
import A3.C0671c2;
import A3.C0680f;
import A3.C0742y;
import Hg.g;
import M.i;
import S3.f;
import S3.g;
import Tc.l;
import Tc.t;
import Tc.v;
import V3.InterfaceC1065d0;
import V3.InterfaceC1106y0;
import V3.c1;
import V3.i1;
import Xb.C1111a;
import Y.a;
import Yc.b;
import Yc.d;
import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import bd.C1369a;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.ActivityBase;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.features.mode.capture.A;
import com.android.camera.fragment.C1504h;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.video.D;
import com.android.camera.ui.CameraSnapView;
import com.android.camera.ui.ColorImageView;
import com.android.camera.ui.TextureVideoView;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.mimoji.common.bean.AvatarItem;
import com.xiaomi.mimoji.common.fragment.other.FragmentMimojiFullScreen;
import com.xiaomi.mimoji.common.mvp.base.BaseFragmentMimoji;
import ed.C2268b;
import f0.u0;
import f0.v0;
import io.reactivex.Completable;
import io.reactivex.disposables.CompositeDisposable;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import l4.C;
import l4.E;
import miuix.appcompat.app.AlertDialog;
import miuix.appcompat.app.ProgressDialog;
import r5.c;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
public class FragmentMimojiFullScreen extends BaseFragmentMimoji implements d {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public Uri f19407Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f19408Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f19409a0;
    public ViewStub b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public v f19410b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f19411c;
    public ViewGroup d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f19413d0;
    public FrameLayout e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextureVideoView f19414f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorImageView f19415g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f19416h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CameraSnapView f19417i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public LottieAnimationView f19418j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ImageView f19419k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ImageView f19420l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ImageView f19421m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public TextView f19422n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ProgressBar f19423o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ImageView f19424p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ProgressBar f19425q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ProgressBar f19426r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public TextView f19427s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public FrameLayout f19428t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ViewGroup f19429u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f19430w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f19431x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Bitmap f19432y;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final Handler f19405V = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final RunnableC0556f f19406W = new RunnableC0556f(this, 10);

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f19412c0 = false;

    public static /* synthetic */ void Ac(FragmentMimojiFullScreen fragmentMimojiFullScreen) {
        Log.d(fragmentMimojiFullScreen.TAG, "[WTP]startCombine: E", new Object[0]);
        if (t.a(fragmentMimojiFullScreen.f19431x)) {
            try {
                if (fragmentMimojiFullScreen.f19431x.contains("mimoji_normal") || fragmentMimojiFullScreen.f19431x.contains("mimoji_deal")) {
                    String strB = t.b("MIMOJI", "mp4");
                    String str = C.f23452f + File.separator + strB;
                    fragmentMimojiFullScreen.f19407Y = q4.d.a(fragmentMimojiFullScreen.f19431x, str, strB, fragmentMimojiFullScreen.getContext(), 1);
                    fragmentMimojiFullScreen.f19431x = str;
                }
                fragmentMimojiFullScreen.Y4(new String[0]);
            } catch (Exception unused) {
                fragmentMimojiFullScreen.fg();
            }
        } else {
            fragmentMimojiFullScreen.fg();
        }
        Log.d(fragmentMimojiFullScreen.TAG, "[WTP]startCombine: X", new Object[0]);
    }

    @Override // Yc.d
    @JacocoForceIgnore
    public final void Ag() {
        this.f19417i.performClick();
    }

    @Override // Yc.d
    public final void Fe(int i10, int i11, long j10) {
        if (this.f19422n == null) {
            return;
        }
        Handler handler = this.f19405V;
        RunnableC0556f runnableC0556f = this.f19406W;
        handler.removeCallbacks(runnableC0556f);
        if (i10 != 0) {
            this.f19422n.setText("");
            this.f19422n.setVisibility(8);
            return;
        }
        this.f19422n.setText(i11);
        this.f19422n.setBackgroundColor(getResources().getColor(R.color.white));
        this.f19422n.setVisibility(0);
        if (j10 > 0) {
            handler.postDelayed(runnableC0556f, j10);
        }
    }

    public final void Gd() {
        v vVar = this.f19410b0;
        if (vVar.f8606g == 4) {
            vVar.h(0);
        }
        this.f19430w = false;
        this.f19432y = null;
        rb(false);
        g.F(this.f19423o, false, false);
        g.F(this.f19424p, false, false);
        g.F(this.f19425q, false, false);
        g.F(this.f19411c, false, false);
        View view = this.f19411c;
        if (view != null) {
            view.setBackgroundColor(0);
        }
        Td();
        Yc.g gVarA = Yc.g.a();
        if (gVarA != null) {
            gVarA.Jg();
        }
    }

    @Override // Yc.d
    public final void N0(final int i10, final String str) {
        Log.d(this.TAG, "mimoji void concatResult[]", new Object[0]);
        if (getActivity() == null) {
            return;
        }
        getActivity().runOnUiThread(new Runnable() { // from class: Vc.c
            @Override // java.lang.Runnable
            public final void run() {
                FragmentMimojiFullScreen fragmentMimojiFullScreen = this.f9041a;
                if (!fragmentMimojiFullScreen.canProvide() || fragmentMimojiFullScreen.e == null || i10 != 0 || fragmentMimojiFullScreen.f19410b0.g()) {
                    fragmentMimojiFullScreen.fg();
                    return;
                }
                Rect rectH = com.android.camera.data.data.v.h();
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fragmentMimojiFullScreen.e.getLayoutParams();
                layoutParams.topMargin = rectH.top;
                layoutParams.height = rectH.height();
                fragmentMimojiFullScreen.e.setLayoutParams(layoutParams);
                g.F(fragmentMimojiFullScreen.e, true, false);
                g.F(fragmentMimojiFullScreen.d, true, false);
                g.F(fragmentMimojiFullScreen.f19414f, true, false);
                g.F(fragmentMimojiFullScreen.f19415g, fragmentMimojiFullScreen.f19410b0.f8605f != 3, true);
                if (fragmentMimojiFullScreen.f19415g != null) {
                    boolean z4 = fragmentMimojiFullScreen.f19410b0.a(3) != null;
                    ColorImageView colorImageView = fragmentMimojiFullScreen.f19415g;
                    A.g(colorImageView, z4);
                    A.e(colorImageView);
                }
                Yc.g gVarA = Yc.g.a();
                if (gVarA != null) {
                    TextureVideoView textureVideoView = fragmentMimojiFullScreen.f19414f;
                    String str2 = str;
                    gVarA.jf(textureVideoView, str2);
                    fragmentMimojiFullScreen.f19431x = str2;
                    g.F(fragmentMimojiFullScreen.f19423o, false, false);
                    g.F(fragmentMimojiFullScreen.f19416h, false, false);
                    Yc.g gVarA2 = Yc.g.a();
                    if (gVarA2 != null) {
                        gVarA2.a2();
                    }
                } else {
                    fragmentMimojiFullScreen.fg();
                }
                Z2.b(fragmentMimojiFullScreen.getDegree(), 0, fragmentMimojiFullScreen.getActivity());
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x020a  */
    @Override // Yc.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N4() {
        int iA;
        int dimensionPixelOffset;
        boolean z4;
        this.f19431x = null;
        this.f19408Z = false;
        if (this.f19411c == null) {
            View viewInflate = this.b.inflate();
            this.f19411c = viewInflate;
            this.e = (FrameLayout) viewInflate.findViewById(R.id.live_preview_layout);
            this.d = (ViewGroup) viewInflate.findViewById(R.id.fl_mimoji_change_timbre);
            this.f19414f = (TextureVideoView) viewInflate.findViewById(R.id.tvv_mimoji_preview);
            ColorImageView colorImageView = (ColorImageView) viewInflate.findViewById(R.id.btn_mimoji_change_timbre);
            this.f19415g = colorImageView;
            colorImageView.setImageResource(R.drawable.ic_vector_mimoji_change_timbre_cv);
            A.e(this.f19415g);
            this.f19421m = (ImageView) viewInflate.findViewById(R.id.image_mimoji_cover);
            this.f19422n = (TextView) viewInflate.findViewById(R.id.tv_mimoji_top_tips);
            this.f19423o = (ProgressBar) viewInflate.findViewById(R.id.live_concat_progress);
            this.f19424p = (ImageView) viewInflate.findViewById(R.id.live_save_progress);
            this.f19425q = (ProgressBar) viewInflate.findViewById(R.id.live_share_progress);
            this.f19426r = (ProgressBar) viewInflate.findViewById(R.id.live_back_progress);
            this.f19427s = (TextView) viewInflate.findViewById(R.id.live_preview_recording_time_view);
            CameraSnapView cameraSnapView = (CameraSnapView) viewInflate.findViewById(R.id.live_preview_save_circle);
            this.f19417i = cameraSnapView;
            v0 v0VarB = v0.b(this.mCurrentMode);
            v0VarB.e = C0671c2.l(this.mCurrentMode, -1);
            v0VarB.d = C0671c2.o(this.mCurrentMode);
            C0671c2.q(this.mCurrentMode);
            cameraSnapView.setParameters(v0VarB);
            this.f19417i.b();
            this.f19417i.c();
            this.f19417i.setSnapClickEnable(false);
            this.f19418j = (LottieAnimationView) viewInflate.findViewById(R.id.live_preview_save);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.live_preview_back);
            this.f19419k = imageView;
            imageView.setImageDrawable(getContext().getDrawable(R.drawable.ic_vector_close_cv));
            ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.live_preview_share);
            this.f19420l = imageView2;
            imageView2.setImageDrawable(getContext().getDrawable(R.drawable.ic_vector_share_cv));
            this.f19416h = (ImageView) viewInflate.findViewById(R.id.live_preview_play);
            Zc();
            ViewGroup viewGroup = (ViewGroup) viewInflate.findViewById(R.id.live_share_layout);
            this.f19429u = viewGroup;
            ((RecyclerView) viewGroup.findViewById(R.id.live_share_list)).setFocusable(false);
            this.f19429u.findViewById(R.id.live_share_cancel).setOnClickListener(this);
            this.e.setOnClickListener(this);
            this.f19417i.setOnClickListener(this);
            this.f19418j.setOnClickListener(this);
            this.f19419k.setOnClickListener(this);
            this.f19420l.setOnClickListener(this);
            this.f19416h.setOnClickListener(this);
            this.f19415g.setOnClickListener(this);
            i.m(this.f19415g);
            FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(R.id.live_preview_top);
            this.f19428t = frameLayout;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams();
            marginLayoutParams.topMargin = C3290b.H();
            marginLayoutParams.height = C3290b.E();
            this.f19428t.setLayoutParams(marginLayoutParams);
            i.j(0.98f, this.f19419k, this.f19420l, this.f19416h);
            i.j(0.98f, this.f19418j);
            Rect rectP = C3290b.p(1);
            FrameLayout frameLayout2 = (FrameLayout) viewInflate.findViewById(R.id.vv_preview_bottom_action);
            FrameLayout frameLayout3 = (FrameLayout) viewInflate.findViewById(R.id.vv_preview_bottom_parent);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) frameLayout2.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) frameLayout3.getLayoutParams();
            if (C3290b.b()) {
                C3593b.C0436b.f29857a.getClass();
                if (C3593b.T()) {
                    marginLayoutParams2.height = C3294f.f28101g - rectP.right;
                    marginLayoutParams2.bottomMargin = C3290b.B();
                    int fatAlignHorizontal = getFatAlignHorizontal();
                    alignSnapLeft(fatAlignHorizontal, this.f19419k, this.f19426r);
                    alignSnapRight(fatAlignHorizontal, this.f19420l, this.f19425q);
                } else {
                    marginLayoutParams2.height = C3290b.i();
                    marginLayoutParams3.height = Math.round(C3290b.h() * 0.7f);
                    marginLayoutParams3.bottomMargin = C3290b.j();
                    marginLayoutParams3.topMargin = Math.round(C3290b.h() * 0.3f);
                    if (C3290b.f()) {
                        C3593b.C0436b.f29857a.k0();
                    }
                    c.d(getContext(), this.f19419k, this.f19426r);
                    ((FrameLayout.LayoutParams) this.f19415g.getLayoutParams()).gravity = 8388691;
                    c.e(getContext(), this.f19420l, this.f19425q);
                    C1504h.f(false, this.f19419k, this.f19426r, this.f19420l, this.f19425q);
                }
                frameLayout2.setOnClickListener(this);
                frameLayout2.setBackgroundResource(R.color.fullscreen_background);
            }
        }
        Y.d.f10231c.c(this.f19416h, R.drawable.bg_thumbnail_background_full, R.color.fullscreen_prime, a.f10219f.h());
        g.F(this.e, false, false);
        g.F(this.f19424p, false, false);
        g.F(this.f19425q, false, false);
        g.F(this.f19426r, false, false);
        g.F(this.f19429u, false, false);
        g.F(this.f19411c, true, false);
        rb(true);
        int iB = ((u0) Z.a.i().v(u0.class)).b();
        if (iB == 1) {
            iA = Y.d.f10231c.a(R.color.foreground_normal, true);
            dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.b8y);
            z4 = false;
        } else if (iB == 3 || iB == 5) {
            dimensionPixelOffset = C3290b.E() + getResources().getDimensionPixelOffset(R.dimen.b8y) + C3290b.H();
            iA = 0;
            z4 = false;
        } else {
            iA = Y.d.f10231c.a(R.color.foreground_normal, true);
            dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.b8y);
            z4 = true;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) this.f19422n.getLayoutParams();
        marginLayoutParams4.topMargin = dimensionPixelOffset;
        this.f19422n.setLayoutParams(marginLayoutParams4);
        this.f19428t.setBackgroundColor(iA);
        C1504h.f(z4, this.f19419k, this.f19420l);
        Zc();
        if (this.f19410b0.f8605f == 3) {
            g.F(this.d, true, false);
            g.F(this.f19415g, false, false);
        } else {
            g.F(this.d, false, false);
            g.F(this.f19415g, true, false);
        }
        ViewCompat.setRotation(this.f19416h, getDegree());
        ViewCompat.setRotation(this.f19417i, getDegree());
        ViewCompat.setRotation(this.f19418j, getDegree());
        ViewCompat.setRotation(this.f19419k, getDegree());
        ViewCompat.setRotation(this.f19420l, getDegree());
        ViewCompat.setRotation(this.f19415g, getDegree());
        Completable.create(new O.a(this.f19417i)).subscribe();
        Completable.create(new O.a(this.f19418j)).subscribe();
        Completable.create(new O.a(this.f19419k)).subscribe();
        Completable.create(new O.a(this.f19416h)).subscribe();
        this.f19418j.setScale(0.38f);
        C1504h.b(this.f19417i, this.f19418j);
        this.f19418j.setImageResource(R.drawable.ic_vv_save_transparent);
        C1504h.a(this.f19418j);
        this.f19418j.setVisibility(0);
        Completable.create(new O.a(this.f19420l)).subscribe();
        if (b.a() != null) {
            this.f19427s.setText(Ti.b.e(MathUtils.clamp(this.f19409a0, 1000L, com.google.android.exoplayer2.C.DEFAULT_SEEK_FORWARD_INCREMENT_MS)));
            this.f19427s.setTextColor(Y.d.f10231c.a(R.color.menu_text_normal, true));
            this.f19427s.setVisibility(0);
        }
        g.F(this.f19416h, false, false);
        g.F(this.f19423o, true, false);
    }

    @Override // Yc.d
    public final Bitmap O4() {
        return this.f19432y;
    }

    public final void Td() {
        this.f19410b0.f8605f = 0;
        InterfaceC1065d0.impl().ifPresent(new Vc.a(0));
    }

    @Override // Yc.d
    public final String Xh() {
        return this.f19431x;
    }

    @Override // Yc.d
    public final void Y4(String... strArr) {
        if (this.mCurrentMode != 203 || this.f19410b0.c()) {
            return;
        }
        Log.d(this.TAG, "onCombineSuccess() : " + strArr, new Object[0]);
        if (strArr.length > 0) {
            this.f19431x = strArr[0];
        }
        if (getActivity() != null) {
            getActivity().runOnUiThread(new D1(this, 7));
        }
    }

    @Override // Yc.d
    public final void Z1(long j10) {
        this.f19409a0 = j10;
    }

    @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
    public final void Zc() {
        boolean z4 = this.f19410b0.a(3) != null;
        ImageView imageView = this.f19419k;
        ImageView imageView2 = this.f19420l;
        ColorImageView colorImageView = this.f19415g;
        Context context = getContext();
        boolean zH = a.f10219f.h();
        int iA = Y.d.f10231c.a(R.color.vector_picker_cv, true);
        if (!zH) {
            imageView.clearColorFilter();
            imageView2.clearColorFilter();
            colorImageView.clearColorFilter();
        }
        imageView.setImageDrawable(context.getDrawable(R.drawable.ic_vector_close_cv));
        imageView2.setImageDrawable(context.getDrawable(R.drawable.ic_vector_share_cv));
        colorImageView.setImageResource(R.drawable.ic_vector_mimoji_change_timbre_cv);
        if (zH) {
            imageView.setColorFilter(iA);
            imageView2.setColorFilter(iA);
            colorImageView.setColorFilter(iA);
        }
        if (z4) {
            colorImageView.setColor(o.x());
        } else {
            colorImageView.setColor(0);
        }
    }

    @Override // Yc.d
    public final boolean d6() {
        return g.r(this.f19411c);
    }

    @Override // Yc.d
    public final Uri eb() {
        return this.f19407Y;
    }

    @Override // Yc.d
    public final void fg() {
        if (this.mCurrentMode != 203 || getActivity() == null || this.f19410b0.c()) {
            return;
        }
        getActivity().runOnUiThread(new B2(this, 7));
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 65523;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.eca;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "MIMOJI_FragmentMimojiFullScreen";
    }

    public final void ie(String str) {
        AvatarItem avatarItem = (AvatarItem) this.f19410b0.a(1);
        String str2 = avatarItem != null ? avatarItem.f19358j : null;
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_mimoji_click";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new C1369a(str, null, "null", str2));
        iVar.d();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    @SuppressLint({"ClickableViewAccessibility"})
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.b = (ViewStub) view.findViewById(R.id.mimoji_record_preview);
        v vVar = (v) Z.a.d().a(v.class);
        this.f19410b0 = vVar;
        vVar.f8605f = 0;
    }

    @Override // com.android.camera.fragment.AbstractFragment, k3.j
    public final void notifyPreviewRectChange(k3.g gVar, Rect rect, float f10, k3.o oVar) {
        super.notifyPreviewRectChange(gVar, rect, f10, oVar);
        this.f19413d0 = oVar == k3.o.f23227a || oVar == k3.o.b;
    }

    @Override // V3.Y
    @JacocoForceIgnore
    public final boolean onBackEvent(int i10) {
        if (i10 != 1 || !g.r(this.f19411c)) {
            return false;
        }
        if (g.r(this.f19429u)) {
            Log.d(this.TAG, "mShareLayout visible: ", new Object[0]);
        } else {
            this.f19419k.setVisibility(0);
            this.f19426r.setVisibility(8);
            wc(new Vc.d(this));
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Yc.g gVarA = Yc.g.a();
        if (this.f19423o.getVisibility() != 0) {
            if ((gVarA != null && !gVarA.A7()) || this.f19424p.getVisibility() == 0 || this.f19425q.getVisibility() == 0 || this.f19426r.getVisibility() == 0) {
                return;
            }
            switch (view.getId()) {
                case R.id.btn_mimoji_change_timbre /* 2131427604 */:
                    LogU.i(this.TAG, "onClick: btn_mimoji_change_timbre");
                    this.f19410b0.f8605f = 3;
                    InterfaceC1065d0.impl().ifPresent(new C0680f(21));
                    g.F(this.f19415g, false, false);
                    break;
                case R.id.live_preview_back /* 2131428489 */:
                    LogU.i(this.TAG, "onClick: live_preview_back");
                    this.f19419k.setVisibility(0);
                    this.f19426r.setVisibility(8);
                    wc(new Vc.d(this));
                    break;
                case R.id.live_preview_layout /* 2131428492 */:
                    LogU.i(this.TAG, "onClick: live_preview_layout");
                    Td();
                    if (!g.r(this.f19415g)) {
                        Zc();
                        g.F(this.f19415g, true, false);
                    }
                    break;
                case R.id.live_preview_play /* 2131428494 */:
                    LogU.i(this.TAG, "onClick: live_preview_play");
                    g.F(this.f19423o, false, false);
                    g.F(this.f19416h, false, false);
                    Yc.g gVarA2 = Yc.g.a();
                    if (gVarA2 != null) {
                        gVarA2.a2();
                    }
                    break;
                case R.id.live_preview_save /* 2131428497 */:
                case R.id.live_preview_save_circle /* 2131428498 */:
                    s6();
                    break;
                case R.id.live_preview_share /* 2131428499 */:
                    LogU.i(this.TAG, "onClick: mimoji_preview_share");
                    if (this.f19423o.getVisibility() == 0 || this.f19412c0) {
                        Log.d(this.TAG, "concat not finished or isShareShow, skip share~", new Object[0]);
                    } else {
                        ie("mimoji_play_share");
                        this.f19430w = true;
                        this.f19412c0 = true;
                        try {
                            if (t.a(this.f19431x) && (t.f8592h.equals(this.f19431x) || t.f8593i.equals(this.f19431x))) {
                                g.a.f8386a.d(Yc.g.class).ifPresent(new Uc.b(2));
                                String strB = t.b("MIMOJI", "mp4");
                                String str = C.f23452f + File.separator + strB;
                                this.f19407Y = q4.d.a(this.f19431x, str, strB, getContext(), 1);
                                this.f19431x = str;
                                ContentValues contentValuesG = D.g(str);
                                Location locationC = q3.b.j().f27599a.c();
                                if (locationC == null) {
                                    locationC = q3.b.j().f27599a.e();
                                }
                                int iB = r9.d.b();
                                E.a aVar = new E.a();
                                aVar.f23509a = this.f19407Y;
                                aVar.f23474r = this.f19431x;
                                aVar.f23476t = contentValuesG;
                                aVar.f23477u = false;
                                aVar.f23478v = false;
                                aVar.f23517l = locationC;
                                aVar.f23479w = iB;
                                aVar.f23475s = null;
                                aVar.f23480x = null;
                                ((Camera) ((ActivityBase) getActivity())).f12112g1.g(aVar.a());
                                this.f19408Z = true;
                            }
                            C1111a.d(getContext(), this.f19407Y, true);
                            Hg.g.F(this.f19415g, true, false);
                            g.a.f8386a.d(Yc.g.class).ifPresent(new C0563g1(29));
                        } catch (Exception unused) {
                            Log.d(this.TAG, "uri null", new Object[0]);
                            fg();
                            return;
                        }
                    }
                    break;
                case R.id.vv_preview_bottom_action /* 2131429819 */:
                    LogU.i(this.TAG, "onClick: live_preview_bottom_action");
                    break;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        AlertDialog alertDialog = this.f19442a;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.f19442a = null;
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        ud();
        Bitmap bitmap = this.f19432y;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        ImageView imageView = this.f19421m;
        if (imageView != null) {
            imageView.setImageBitmap(null);
        }
        this.f19432y.recycle();
        this.f19432y = null;
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (((InterfaceC1106y0) g.a.f8386a.c(InterfaceC1106y0.class)) == null) {
            if (this.f19430w) {
                this.f19430w = false;
            }
            if (this.f19410b0.f8606g == 4) {
                Log.d(this.TAG, "mimoji void resumePlay[]", new Object[0]);
                Yc.g gVarA = Yc.g.a();
                if (gVarA != null) {
                    gVarA.uf();
                    Log.e(this.TAG, "mimoji void resumePlay fail", new Object[0]);
                }
            }
        }
        this.f19412c0 = false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        if (this.f19408Z) {
            Xb.t.b(t.f8591g, t.f8595k, t.f8597m, t.f8594j);
            this.f19408Z = false;
        }
        super.onStop();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if (i11 == 4) {
            Z.a.g().f20615r = true;
            Z.a.f().f21571p = true;
            AlertDialog alertDialog = this.f19442a;
            if (alertDialog != null) {
                alertDialog.dismiss();
                this.f19442a = null;
            }
            v vVar = this.f19410b0;
            ProgressDialog progressDialog = vVar.f8613n;
            l lVar = vVar.f8614o;
            if (progressDialog.isShowing()) {
                progressDialog.hide();
            }
            if (lVar != null && this.f19410b0.f8611l) {
                lVar.a();
            }
            c1.impl().ifPresent(new C0742y(25));
            fg();
        }
        if (Hg.g.r(this.f19411c)) {
            Gd();
            InterfaceC1065d0.impl().ifPresent(new C0622s1(24));
        }
    }

    @Override // com.android.camera.fragment.BaseFragment
    public final Animation provideEnterAnimation(int i10) {
        return null;
    }

    @Override // com.android.camera.fragment.BaseFragment
    public final Animation provideExitAnimation(int i10) {
        return null;
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        View view = this.f19411c;
        if (view == null || view.getVisibility() != 0) {
            return;
        }
        list.add(this.f19416h);
        list.add(this.f19417i);
        list.add(this.f19418j);
        list.add(this.f19419k);
        list.add(this.f19420l);
        ColorImageView colorImageView = this.f19415g;
        if (colorImageView != null) {
            list.add(colorImageView);
        }
        ColorImageView colorImageView2 = this.f19415g;
        if (colorImageView2 != null) {
            list.add(colorImageView2);
        }
    }

    @Override // Yc.d
    public final void rb(boolean z4) {
        Bitmap bitmap;
        ImageView imageView;
        if (z4 && (bitmap = this.f19432y) != null && !bitmap.isRecycled() && (imageView = this.f19421m) != null) {
            imageView.setImageBitmap(this.f19432y);
            Hg.g.F(this.f19421m, true, false);
        } else {
            Hg.g.F(this.f19421m, false, false);
            if (this.f19411c != null) {
                this.f19411c.setBackgroundColor(Y.d.f10231c.a(R.color.foreground_normal, a.f10219f.h()));
            }
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(f fVar) {
        super.register(fVar);
        ((S3.g) fVar).a(d.class, this);
        registerBackStack(this);
        if (this.f19410b0 == null) {
            this.f19410b0 = (v) Z.a.d().a(v.class);
        }
        if (this.f19410b0.f8611l) {
            CompositeDisposable compositeDisposable = l.f8549o;
            l.b.f8562a.a();
        }
    }

    @Override // Yc.d
    public final void requestRender() {
        if (this.f19413d0 || getActivity() == null) {
            return;
        }
        ((ActivityBase) getActivity()).f11988k0.requestRender();
    }

    @Override // Yc.d
    public final void s6() {
        Yc.g gVarA = Yc.g.a();
        if (this.f19423o.getVisibility() != 0) {
            if ((gVarA != null && !gVarA.A7()) || this.f19424p.getVisibility() == 0 || this.f19425q.getVisibility() == 0 || this.f19426r.getVisibility() == 0) {
                return;
            }
            LogU.i(this.TAG, "onClick: mimoji_preview_save");
            C2268b.c().a(0, 0);
            ie("mimoji_play_save");
            ud();
            this.f19416h.setVisibility(8);
            this.f19418j.setVisibility(8);
            Drawable drawableC = C1504h.c(this.f19417i, this.f19424p);
            if (drawableC != null) {
                this.f19424p.setImageDrawable(drawableC);
            }
            Hg.g.F(this.f19424p, true, false);
            g.a.f8386a.d(Yc.g.class).ifPresent(new G0(24));
            Bg.l.u(CameraSchedulers.sCameraWorkScheduler, new X3(this, 8));
        }
    }

    public final void ud() {
        Log.d(this.TAG, "mimoji void resumePlay[]", new Object[0]);
        Yc.g gVarA = Yc.g.a();
        if (gVarA == null) {
            return;
        }
        gVarA.k();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(f fVar) {
        super.unRegister(fVar);
        ((S3.g) fVar).b(d.class, this);
        Td();
        unRegisterBackStack(this);
        b bVarA = b.a();
        if (bVarA == null) {
            this.f19410b0.reset();
            InterfaceC1065d0.impl().ifPresent(new V1.v(1));
        } else {
            int i10 = this.mCurrentMode;
            if (i10 != 184 && i10 != 203) {
                bVarA.qf();
                this.f19410b0.reset();
            }
        }
        c1.impl().ifPresent(new i1(1));
    }

    @Override // Yc.d
    public final void w0(Bitmap bitmap) {
        this.f19432y = bitmap;
    }

    @Override // Yc.d
    public final void x1(Uri uri) {
        Log.d(this.TAG, N2.d(uri, "MIMOJI onMimojiSaveToLocalFinished"), new Object[0]);
    }
}
