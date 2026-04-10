package com.xiaomi.mimoji.gif;

import A.C0569h2;
import A.H1;
import A.N2;
import A.RunnableC0640w;
import A.X0;
import A.b4;
import E2.q;
import M.i;
import P9.c;
import S3.f;
import S3.g;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1088p;
import V3.InterfaceC1106y0;
import V3.O0;
import Xb.t;
import ab.C1175c;
import android.content.Context;
import android.graphics.Bitmap;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.ActivityBase;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.xiaomi.MediaRecord.SystemUtil;
import com.xiaomi.Video2GifEditer.EffectMediaPlayer;
import com.xiaomi.Video2GifEditer.MediaEffect;
import com.xiaomi.Video2GifEditer.MediaEffectGraph;
import com.xiaomi.Video2GifEditer.MediaProcess;
import com.xiaomi.Video2GifEditer.PreViewStatus;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.mimoji.common.mvp.base.BaseFragmentMimoji;
import d3.e;
import ed.C2268b;
import gd.C2644c;
import gd.g;
import gd.j;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.l;
import l4.C2878e;
import miuix.appcompat.app.AlertDialog;
import q3.b;
import q4.C3179c;
import r9.d;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
public class FragmentGifEdit extends BaseFragmentMimoji implements InterfaceC1106y0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f19457c;
    public j d;
    public g e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Bitmap f19458f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextureView f19459g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f19460h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ProgressBar f19461i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public GifEditLayout f19462j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Context f19463k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f19464l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f19465m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f19466n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f19467o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f19468p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public C3179c f19469q;
    public final a b = new a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CompositeDisposable f19470r = new CompositeDisposable();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            FragmentGifEdit fragmentGifEdit = FragmentGifEdit.this;
            View view = fragmentGifEdit.f19457c;
            if (view != null) {
                view.removeCallbacks(fragmentGifEdit.b);
            }
            Hg.g.F(fragmentGifEdit.f19457c, false, false);
            InterfaceC1065d0.impl().ifPresent(new e(this, 1));
            g gVar = fragmentGifEdit.e;
            if (gVar != null) {
                gVar.k(false);
            }
        }
    }

    public static /* synthetic */ void Ac(FragmentGifEdit fragmentGifEdit) {
        fragmentGifEdit.getClass();
        t.b(Tc.t.f8595k);
        Optional<InterfaceC1088p> optionalImpl = InterfaceC1088p.impl();
        if (optionalImpl.isPresent()) {
            optionalImpl.get().onReviewCancelClicked();
        } else {
            Log.d(fragmentGifEdit.TAG, "onCombineError[] cameraAction null", new Object[0]);
            Optional<O0> optionalImpl2 = O0.impl();
            if (optionalImpl2.isPresent()) {
                optionalImpl2.get().onFinish();
            } else {
                Log.d(fragmentGifEdit.TAG, "onCombineError[] recordState null", new Object[0]);
            }
        }
        fragmentGifEdit.f19457c.postDelayed(fragmentGifEdit.b, 200L);
    }

    public static void Zc(FragmentGifEdit fragmentGifEdit, Boolean bool) {
        LogU.i(fragmentGifEdit.TAG, "onClick: iv_gif_confirm");
        if (!fragmentGifEdit.e.f() || fragmentGifEdit.e.f22259s) {
            Log.e(fragmentGifEdit.TAG, "mGifMediaPlayer is unEnable or isComposing ", new Object[0]);
            return;
        }
        if (bool.booleanValue()) {
            b4.e(Global.getApplication(), fragmentGifEdit.getString(R.string.fed), false);
            return;
        }
        fragmentGifEdit.f19462j.a(false);
        fragmentGifEdit.f19466n = false;
        Log.d(fragmentGifEdit.TAG, "saveContent: ", new Object[0]);
        if (fragmentGifEdit.f19469q == null || fragmentGifEdit.e.e()) {
            fragmentGifEdit.e.l();
        } else {
            fragmentGifEdit.ie(fragmentGifEdit.f19469q);
        }
    }

    public static void ud(FragmentGifEdit fragmentGifEdit, Boolean bool) {
        C3179c c3179c;
        LogU.i(fragmentGifEdit.TAG, "onClick: ll_gif_share");
        if (fragmentGifEdit.f19466n || !fragmentGifEdit.e.f()) {
            Log.e(fragmentGifEdit.TAG, "mGifMediaPlayer is unEnable: ", new Object[0]);
            return;
        }
        if (bool.booleanValue()) {
            b4.e(Global.getApplication(), fragmentGifEdit.getString(R.string.fed), false);
            return;
        }
        fragmentGifEdit.f19462j.a(false);
        fragmentGifEdit.f19466n = true;
        if (fragmentGifEdit.e.e() || (c3179c = fragmentGifEdit.f19469q) == null) {
            fragmentGifEdit.e.l();
        } else {
            fragmentGifEdit.ke(c3179c);
        }
    }

    @Override // V3.InterfaceC1106y0
    public final void H6(long j10, String str) {
        Log.d(this.TAG, N2.g("combineVideoAudio: savePath ", str), new Object[0]);
        this.f19464l = str;
        this.f19465m = j10;
        g gVar = this.e;
        if (gVar == null) {
            Log.e(this.TAG, "combineVideoAudio[savePath] mGifMediaPlayer null", new Object[0]);
            this.f19467o = true;
        } else {
            if (gVar.f22249i != null) {
                this.f19467o = false;
                gVar.i(j10, str);
                return;
            }
            Log.e(this.TAG, "combineVideoAudio: gifMediaPlayer surface is null ", new Object[0]);
            g gVar2 = this.e;
            String str2 = this.f19464l;
            gVar2.f22263x = this.f19465m;
            gVar2.f22262w = str2;
        }
    }

    public final void Td() {
        if (this.f19468p) {
            Log.e(this.TAG, "Repeat entry backToPreview: ", new Object[0]);
            return;
        }
        this.f19468p = true;
        if (getActivity() != null) {
            getActivity().runOnUiThread(new H1(this, 19));
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 65524;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoForceIgnore
    public final int getLayoutResourceId() {
        return R.layout.eay;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "MIMOJI_FragmentGifEdit";
    }

    public final void ie(C3179c c3179c) {
        Log.d(this.TAG, "coverGifSuccess saveGif: ", new Object[0]);
        InterfaceC1064d interfaceC1064dA = InterfaceC1064d.a();
        if (interfaceC1064dA != null) {
            interfaceC1064dA.announceForAccessibility(R.string.eqg);
        }
        Location locationC = b.j().f27599a.c();
        if (locationC == null) {
            locationC = b.j().f27599a.e();
        }
        int iB = d.b();
        String strG = t.g(new File(c3179c.b));
        long jCurrentTimeMillis = System.currentTimeMillis() - 1;
        C2878e.a aVar = new C2878e.a();
        aVar.f23553r = c3179c.b;
        aVar.f23554s = jCurrentTimeMillis;
        aVar.f23555t = strG;
        aVar.f23512g = 300;
        aVar.f23513h = 300;
        aVar.f23514i = 90;
        aVar.f23509a = c3179c.f27616c;
        aVar.f23517l = locationC;
        aVar.f23556u = iB;
        ((Camera) ((ActivityBase) getActivity())).f12112g1.b(aVar.a(), c3179c.b);
        Td();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        int i10 = 2;
        int i11 = 5;
        int i12 = 1;
        int i13 = 4;
        super.initView(view);
        if (view == null) {
            Log.e(this.TAG, " rootview null", new Object[0]);
            return;
        }
        this.f19457c = view;
        this.f19463k = getContext();
        registerProtocol();
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.ll_operate_gif_words);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams();
        marginLayoutParams.height = C3290b.p(4).right;
        marginLayoutParams.width = C3290b.p(4).right;
        marginLayoutParams.topMargin = C3290b.p(4).top;
        frameLayout.setLayoutParams(marginLayoutParams);
        this.f19466n = false;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.findViewById(R.id.rv_bottom_navigation_layout).getLayoutParams();
        if (layoutParams != null) {
            layoutParams.bottomMargin = C3294f.v() ? 0 : getResources().getDimensionPixelOffset(R.dimen.bnw);
        }
        Context context = getContext();
        j jVar = new j();
        jVar.d = context;
        this.d = jVar;
        View view2 = this.f19457c;
        jVar.e = (RelativeLayout) view2.findViewById(R.id.rl_operate_gif_bottom_panel);
        ((RelativeLayout) view2.findViewById(R.id.rl_gif_full_screen_consume_click)).setVisibility(0);
        jVar.f22272f = (LinearLayout) view2.findViewById(R.id.ll_fuc_opera);
        jVar.f22273g = (LinearLayout) view2.findViewById(R.id.ll_fuc_opera2);
        LinearLayout linearLayout = (LinearLayout) view2.findViewById(R.id.ll_clear_bg);
        jVar.f22274h = linearLayout;
        linearLayout.setOnClickListener(jVar);
        LinearLayout linearLayout2 = (LinearLayout) view2.findViewById(R.id.ll_accelerate);
        jVar.f22275i = linearLayout2;
        linearLayout2.setOnClickListener(jVar);
        LinearLayout linearLayout3 = (LinearLayout) view2.findViewById(R.id.ll_accelerate2);
        jVar.f22277k = linearLayout3;
        linearLayout3.setOnClickListener(jVar);
        LinearLayout linearLayout4 = (LinearLayout) view2.findViewById(R.id.ll_reverse);
        jVar.f22276j = linearLayout4;
        linearLayout4.setOnClickListener(jVar);
        LinearLayout linearLayout5 = (LinearLayout) view2.findViewById(R.id.ll_reverse2);
        jVar.f22278l = linearLayout5;
        linearLayout5.setOnClickListener(jVar);
        i.j(0.98f, jVar.f22274h, jVar.f22275i, jVar.f22277k, jVar.f22276j, jVar.f22278l);
        jVar.a();
        LinearLayout linearLayout6 = (LinearLayout) view.findViewById(R.id.ll_gif_share);
        l.f(linearLayout6, "<this>");
        bc.i iVar = new bc.i(linearLayout6);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        Observable map = iVar.throttleFirst(500L, timeUnit).map(new X0(this, i13)).observeOn(Schedulers.io()).map(new C1175c(linearLayout6, i12));
        Scheduler scheduler = CameraSchedulers.sMainThreadScheduler;
        this.f19470r.add(map.observeOn(scheduler).subscribe(new C0569h2(this, 6)));
        TextureView textureView = (TextureView) view.findViewById(R.id.gif_texture_view);
        this.f19459g = textureView;
        textureView.setOnClickListener(this);
        this.f19460h = (ImageView) view.findViewById(R.id.image_mimoji_cover);
        this.f19461i = (ProgressBar) view.findViewById(R.id.concat_mimoji_progress);
        this.f19462j = (GifEditLayout) view.findViewById(R.id.fl_edit_gif);
        ((ImageView) view.findViewById(R.id.iv_gif_back)).setOnClickListener(this);
        ImageView imageView = (ImageView) view.findViewById(R.id.iv_gif_confirm);
        l.f(imageView, "<this>");
        this.f19470r.add(new bc.i(imageView).throttleFirst(500L, timeUnit).map(new Function() { // from class: gd.a
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return this.f22233a.f19462j.getResult().trim();
            }
        }).observeOn(Schedulers.io()).map(new H2.b(imageView, i10)).observeOn(scheduler).subscribe(new q(this, i11)));
        Yc.d dVarA = Yc.d.a();
        if (dVarA != null) {
            this.f19458f = dVarA.O4();
        }
        Bitmap bitmap = this.f19458f;
        if (bitmap == null || bitmap.isRecycled()) {
            Hg.g.F(this.f19460h, false, false);
        } else {
            this.f19460h.setImageBitmap(this.f19458f);
            Hg.g.F(this.f19460h, true, false);
        }
        Hg.g.F(this.f19461i, true, false);
        if (this.e == null) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.e.getClass();
            this.e = new g(this.f19463k);
            this.f19469q = null;
        }
        j jVar2 = this.d;
        g gVar = this.e;
        jVar2.f22279m = gVar;
        TextureView textureView2 = this.f19459g;
        gVar.e = textureView2;
        textureView2.setSurfaceTextureListener(gVar);
        g gVar2 = this.e;
        gVar2.f22246f = this.f19460h;
        gVar2.f22247g = this.f19461i;
        gVar2.f22248h = this.f19462j;
        if (this.f19467o) {
            this.f19467o = false;
            H6(this.f19465m, this.f19464l);
        }
    }

    public final void ke(C3179c c3179c) {
        Uri uri;
        Log.d(this.TAG, "coverGifSuccess shareGif: ", new Object[0]);
        if (!isAdded()) {
            g gVar = this.e;
            if (gVar != null) {
                gVar.k(false);
                return;
            }
            return;
        }
        Location locationC = b.j().f27599a.c();
        if (locationC == null) {
            locationC = b.j().f27599a.e();
        }
        int iB = d.b();
        String strG = t.g(new File(c3179c.b));
        long jCurrentTimeMillis = System.currentTimeMillis() - 1;
        C2878e.a aVar = new C2878e.a();
        aVar.f23553r = c3179c.b;
        aVar.f23554s = jCurrentTimeMillis;
        aVar.f23555t = strG;
        aVar.f23512g = 300;
        aVar.f23513h = 300;
        aVar.f23514i = 90;
        aVar.f23509a = c3179c.f27616c;
        aVar.f23517l = locationC;
        aVar.f23556u = iB;
        C2878e c2878eA = aVar.a();
        l4.j jVar = ((Camera) ((ActivityBase) requireActivity())).f12112g1;
        synchronized (jVar) {
            try {
                if (2 == jVar.e) {
                    Log.v("ImageSaver", "addVideo: host is being destroyed.");
                }
                c2878eA.f23492a = Global.getApplication();
                c2878eA.b = jVar;
                c2878eA.d();
                uri = c2878eA.f23493c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        requireActivity().runOnUiThread(new RunnableC0640w(10, this, uri));
    }

    @Override // V3.Y
    public final boolean onBackEvent(int i10) {
        g gVar = this.e;
        if (gVar != null && gVar.f22259s) {
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        if (!TextUtils.isEmpty(this.f19464l) && this.e != null) {
            wc(new C2644c(this));
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        g gVar = this.e;
        if (gVar == null || gVar.f22259s) {
            Log.e(this.TAG, "onClick reject: mGifMediaPlayer " + this.e, new Object[0]);
            return;
        }
        int id2 = view.getId();
        if (id2 == R.id.gif_texture_view) {
            LogU.i(this.TAG, "onClick: gif_texture_view");
            this.f19462j.a(true);
        } else if (id2 == R.id.iv_gif_back) {
            LogU.i(this.TAG, "onClick: iv_gif_back");
            wc(new C2644c(this));
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.eay, viewGroup, false);
        initView(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        AlertDialog alertDialog = this.f19442a;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.f19442a = null;
        }
        super.onDestroy();
        CompositeDisposable compositeDisposable = this.f19470r;
        if (compositeDisposable == null || compositeDisposable.isDisposed()) {
            return;
        }
        this.f19470r.clear();
        this.f19470r = null;
    }

    @Override // com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        g gVar;
        Handler handler;
        if (!this.f19466n && this.f19468p && (gVar = this.e) != null) {
            Log.d("MIMOJI_GifMediaPlayer", "releaseMedia: begin", new Object[0]);
            if (gVar.f22239V != null && (handler = gVar.f22240W) != null) {
                handler.removeCallbacksAndMessages(null);
                gVar.f22239V.quit();
                gVar.f22239V = null;
                gVar.f22240W = null;
            }
            if (Tc.t.a(gVar.f22262w) && gVar.f22259s) {
                MediaProcess.CancelGifConvert(gVar.f22262w);
            }
            EffectMediaPlayer effectMediaPlayer = gVar.f22251k;
            if (effectMediaPlayer != null) {
                effectMediaPlayer.StopPreView();
                gVar.f22251k.DestructMediaPlayer();
                gVar.f22251k.SetViewSurface(null);
                gVar.f22251k = null;
            }
            TextureView textureView = gVar.e;
            if (textureView != null) {
                textureView.setSurfaceTextureListener(null);
                gVar.e.setVisibility(8);
            }
            synchronized (gVar) {
                MediaEffectGraph mediaEffectGraph = gVar.f22250j;
                if (mediaEffectGraph != null) {
                    mediaEffectGraph.DestructMediaEffectGraph();
                    gVar.f22250j = null;
                }
            }
            c.b().i(gVar.f22244a0);
            gVar.k(false);
            long j10 = gVar.f22253m;
            if (j10 != 0) {
                MediaEffect.DestoryEffect(j10);
                gVar.f22253m = 0L;
            }
            Surface surface = gVar.f22249i;
            if (surface != null) {
                surface.release();
                gVar.f22249i = null;
            }
            if (g.f22238b0) {
                SystemUtil.UnInit();
                g.f22238b0 = false;
            }
            Log.d("MIMOJI_GifMediaPlayer", "releaseMedia: end", new Object[0]);
            this.e = null;
        }
        super.onDestroyView();
        Log.i(this.TAG, "onDestroy", new Object[0]);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        g gVar = this.e;
        if (gVar != null && !this.f19467o && gVar.f22251k != null && gVar.f22250j != null && gVar.g()) {
            gVar.f22251k.StopPreView();
        }
        GifEditLayout gifEditLayout = this.f19462j;
        if (gifEditLayout != null) {
            gifEditLayout.a(true);
        }
        this.f19460h.setImageBitmap(null);
        Bitmap bitmap = this.f19458f;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.f19458f.recycle();
        this.f19458f = null;
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f19468p = false;
        this.f19466n = false;
        if (this.f19467o) {
            initView(getView());
            return;
        }
        g gVar = this.e;
        if (gVar != null) {
            if (!gVar.f()) {
                Log.e("MIMOJI_GifMediaPlayer", " resumePlay unEnable", new Object[0]);
                return;
            }
            if (!Tc.t.a(gVar.f22262w) || gVar.f22251k == null) {
                gVar.h();
                return;
            }
            if (gVar.g()) {
                return;
            }
            EffectMediaPlayer effectMediaPlayer = gVar.f22251k;
            if (effectMediaPlayer == null || effectMediaPlayer.GetPreViewStatus() != PreViewStatus.PreViewPaused) {
                gVar.f22251k.StartPreView();
            } else {
                gVar.f22251k.ResumePreView();
            }
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        Log.d(this.TAG, "provideAnimateElement, animateInElements" + list + "resetType = " + i11, new Object[0]);
        if (Hg.g.r(this.f19457c) && i11 == 4) {
            AlertDialog alertDialog = this.f19442a;
            if (alertDialog != null) {
                alertDialog.dismiss();
                this.f19442a = null;
            }
            Td();
            InterfaceC1065d0.impl().ifPresent(new com.android.camera.features.mode.capture.i(24));
        }
    }

    @Override // V3.InterfaceC1106y0
    public final void re(C3179c c3179c) {
        this.f19469q = c3179c;
        C2268b.c().a(1, 1);
        if (this.f19466n) {
            ke(c3179c);
        } else {
            ie(c3179c);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(f fVar) {
        super.register(fVar);
        registerBackStack(this);
        g.a.f8386a.a(InterfaceC1106y0.class, this);
    }

    @Override // V3.InterfaceC1106y0
    @JacocoForceIgnore
    public final void ta() {
        Td();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(f fVar) {
        super.unRegister(fVar);
        unRegisterBackStack(this);
        g.a.f8386a.b(InterfaceC1106y0.class, this);
    }
}
