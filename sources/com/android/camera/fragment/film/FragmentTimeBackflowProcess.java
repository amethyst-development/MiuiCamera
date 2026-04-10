package com.android.camera.fragment.film;

import A.C0628t2;
import A.C0644w3;
import A.D1;
import A.E1;
import A.O1;
import A.P;
import A.U3;
import A.X3;
import A.Z2;
import A3.C0671c2;
import A3.C0728t0;
import Ib.g;
import Ib.i;
import K2.h;
import O.a;
import S3.f;
import S3.g;
import V3.InterfaceC1083m0;
import V3.InterfaceC1088p;
import V3.S;
import V3.Y;
import V3.c1;
import Xb.C1111a;
import Xb.u;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.GravityCompat;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.RecyclerView;
import c2.c;
import c2.k;
import c2.l;
import c2.m;
import c2.n;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.data.observeable.b;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.C1504h;
import com.android.camera.fragment.dialog.RotatableDialogFragment;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.J;
import com.android.camera.module.video.FilmTimeBackflowModule;
import com.android.camera.ui.CameraSnapView;
import com.android.camera.ui.TextureVideoView;
import com.android.camera.ui.j0;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.microfilm.vlog.vv.VVShareAdapter;
import com.xiaomi.microfilm.vlog.vv.page.PageIndicatorView;
import com.xiaomi.microfilm.vlog.vv.page.PagerGridLayoutManager;
import com.xiaomi.microfilm.vlog.vv.page.PagerGridSnapHelper;
import f0.v0;
import io.reactivex.Completable;
import java.util.LinkedHashMap;
import java.util.List;
import l5.C2882b;
import p4.C3134a;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentTimeBackflowProcess extends BaseFragment implements View.OnClickListener, Y, S, j0 {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f14236V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public TextureVideoView f14237W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public b f14238Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public View f14239Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FrameLayout f14240a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public RecyclerView f14241a0;
    public FrameLayout b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public PagerGridSnapHelper f14242b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public FrameLayout f14243c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public PageIndicatorView f14244c0;
    public FrameLayout d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public VVShareAdapter f14245d0;
    public FrameLayout e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f14246e0 = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ImageView f14247f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ImageView f14248g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CameraSnapView f14249h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ImageView f14250i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public LottieAnimationView f14251j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ImageView f14252k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ImageView f14253l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ImageView f14254m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public LottieAnimationView f14255n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f14256o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ProgressBar f14257p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ProgressBar f14258q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f14259r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f14260s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Uri f14261t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Uri f14262u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f14263w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ContentValues f14264x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f14265y;

    public static /* synthetic */ void Ac(FragmentTimeBackflowProcess fragmentTimeBackflowProcess) {
        LogU.i(fragmentTimeBackflowProcess.TAG, "showShareSheet onClick negative");
        sf("value_film_timebackflow_click_play_share_cancel_timebackflow");
        fragmentTimeBackflowProcess.ud();
    }

    public static void Zc(View view) {
        if (view.getVisibility() != 0) {
            Completable.create(new a(view)).subscribe();
        }
    }

    public static void sf(@NonNull String str) {
        i iVar = new i();
        iVar.f3746a = "key_film_timebackflow";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c(str, "attr_operate_state");
        iVar.d();
    }

    public final void Gd() {
        Z2.b(getDegree(), 0, getActivity());
        this.f14255n.setVisibility(8);
        this.f14238Y.updateState(2);
        this.f14237W.setRotateDegrees(C3294f.z() ? 0 : this.f14259r);
        this.f14237W.setVideoPath(this.f14265y);
        this.f14237W.i();
        this.f14238Y.updateState(5);
    }

    @Override // V3.S
    public final void K(int i10) {
        if (Math.abs(i10) == 90) {
            this.f14259r = -i10;
        } else {
            this.f14259r = i10;
        }
    }

    @Override // V3.S
    public final void Lc(Uri uri) {
        this.f14262u = uri;
    }

    public final void Td(int i10) {
        Log.d(this.TAG, C0644w3.i("newState: ", i10), new Object[0]);
        if (i10 == 2) {
            this.f14243c.setVisibility(0);
            O.b.e(this.f14254m);
            Zc(this.f14252k);
            Zc(this.f14253l);
            a.d(this.f14251j);
            this.f14249h.setVisibility(8);
            if (this.f14247f.getVisibility() != 0) {
                this.f14251j.setScale(0.38f);
                C1504h.b(this.f14249h, this.f14251j);
                this.f14251j.setImageResource(R.drawable.ic_vv_save_transparent);
                C1504h.a(this.f14251j);
                this.f14251j.setVisibility(0);
            } else {
                this.f14247f.setVisibility(8);
            }
            this.f14237W.setVisibility(0);
            if (this.f14250i.getVisibility() == 0) {
                this.f14250i.setVisibility(8);
                this.f14250i.clearAnimation();
                return;
            }
            return;
        }
        if (i10 == 3 || i10 == 4) {
            this.f14247f.setVisibility(0);
            this.f14257p.setVisibility(8);
            return;
        }
        if (i10 == 5) {
            this.f14247f.setVisibility(8);
            this.f14248g.setVisibility(8);
            this.f14257p.setVisibility(8);
            return;
        }
        if (i10 != 6) {
            if (i10 != 9) {
                if (i10 != 10) {
                    return;
                }
                this.f14238Y.getClass();
                throw null;
            }
            this.f14248g.setVisibility(0);
            this.f14247f.setVisibility(0);
            this.f14257p.setVisibility(8);
            if (this.f14260s) {
                this.f14260s = false;
                this.f14253l.setVisibility(0);
                this.f14258q.setVisibility(8);
                return;
            }
            return;
        }
        this.f14243c.setVisibility(0);
        if (this.f14260s) {
            this.f14253l.setVisibility(8);
            this.f14258q.setVisibility(0);
            return;
        }
        this.f14247f.setVisibility(8);
        this.f14251j.setVisibility(8);
        Drawable drawableC = C1504h.c(this.f14249h, this.f14250i);
        if (drawableC != null) {
            this.f14250i.setImageDrawable(drawableC);
        }
        this.f14249h.setVisibility(8);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(getResources().getInteger(R.integer.e56));
        rotateAnimation.setInterpolator(new LinearInterpolator());
        rotateAnimation.setRepeatMode(1);
        rotateAnimation.setRepeatCount(-1);
        this.f14250i.setAnimation(rotateAnimation);
        this.f14250i.setVisibility(0);
    }

    public final void We(boolean z4) {
        this.f14255n.setScale(0.38f);
        if (Y.a.f10219f.b) {
            this.f14255n.setAnimation(z4 ? R.raw.switch_pause_play_cv_light : R.raw.switch_play_pause_cv_light);
        } else {
            this.f14255n.setAnimation(z4 ? R.raw.switch_pause_play_cv : R.raw.switch_play_pause_cv);
        }
        this.f14255n.setProgress(1.0f);
    }

    @Override // V3.S
    public final void b() {
        U1.b bVarB = U1.b.b(this.mCurrentMode, false, true, false, false);
        bVarB.a();
        this.f14249h.t(bVarB);
        if (C0628t2.f402f.d) {
            this.f14249h.setContentDescription(getString(R.string.eu_));
        }
    }

    @Override // com.android.camera.ui.j0
    public final boolean blockSnap() {
        return false;
    }

    @Override // V3.S
    public final void c() {
        if (C0628t2.f402f.d) {
            this.f14249h.setContentDescription(getString(R.string.eu4));
        }
    }

    @Override // com.android.camera.ui.j0
    public final boolean canMultiCaptureByRunningCondition() {
        return false;
    }

    @Override // com.android.camera.ui.j0
    public final Boolean canMultiCaptureByStableCondition() {
        return Boolean.FALSE;
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.ui.j0
    public final boolean canSnap() {
        return true;
    }

    @Override // V3.S
    public final void d() {
        U1.b bVarB = U1.b.b(this.mCurrentMode, false, true, false, false);
        bVarB.a();
        this.f14255n.setVisibility(0);
        this.f14249h.l(bVarB);
    }

    @Override // V3.S
    public final void f() {
        this.f14255n.setImageResource(R.drawable.ic_vector_play);
        this.f14256o = true;
        We(true);
        this.f14255n.playAnimation();
        C2882b c2882b = this.f14249h.d;
        ValueAnimator valueAnimator = c2882b.f23653V;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        c2882b.f23653V.pause();
    }

    @Override // V3.S
    public final void g(Uri uri, String str) {
        this.f14261t = uri;
        this.f14265y = str;
        if (this.f14260s) {
            this.f14253l.setVisibility(0);
            this.f14258q.setVisibility(8);
            mf();
        }
        Gd();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 268435444;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.eao;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentTimeBackflowProcess";
    }

    @Override // V3.S
    public final void h() {
        this.f14255n.setImageResource(R.drawable.ic_vector_recording_pause);
        this.f14256o = false;
        We(false);
        this.f14255n.playAnimation();
        C2882b c2882b = this.f14249h.d;
        c2882b.getClass();
        InterfaceC1083m0 interfaceC1083m0 = (InterfaceC1083m0) g.a.f8386a.c(InterfaceC1083m0.class);
        if (interfaceC1083m0 != null) {
            c2882b.f23675x = interfaceC1083m0.getRecordSpeed();
            c2882b.f23676y = interfaceC1083m0.getTotalRecordingTime();
            c2882b.f23674w = interfaceC1083m0.getStartRecordingTime();
        }
        ValueAnimator valueAnimator = c2882b.f23653V;
        if (valueAnimator != null && valueAnimator.isPaused()) {
            c2882b.f23653V.resume();
        }
        if (C0628t2.f402f.d) {
            this.f14255n.setContentDescription(getString(R.string.eu9));
        }
    }

    public final void ie() {
        if (this.f14238Y.getCurrentState() != 5) {
            return;
        }
        this.f14238Y.updateState(4);
        this.f14237W.e();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    @SuppressLint({"WrongConstant"})
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f14243c = (FrameLayout) view.findViewById(R.id.film_timebackflow_preview_top);
        this.d = (FrameLayout) view.findViewById(R.id.film_timebackflow_preview_layout);
        this.e = (FrameLayout) view.findViewById(R.id.film_timebackflow_process_video_cover);
        this.f14257p = (ProgressBar) view.findViewById(R.id.film_timebackflow_concat_progress);
        this.f14258q = (ProgressBar) view.findViewById(R.id.film_timebackflow_share_progress);
        CameraSnapView cameraSnapView = (CameraSnapView) view.findViewById(R.id.film_timebackflow_preview_save_circle);
        this.f14249h = cameraSnapView;
        cameraSnapView.setSnapListener(this);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) view.findViewById(R.id.v9_recording_pause);
        this.f14255n = lottieAnimationView;
        lottieAnimationView.setImageResource(R.drawable.ic_vector_recording_pause);
        this.f14255n.setRotation(90.0f);
        this.f14255n.setVisibility(8);
        this.f14255n.setOnClickListener(this);
        this.f14250i = (ImageView) view.findViewById(R.id.film_timebackflow_preview_operation_image);
        this.f14251j = (LottieAnimationView) view.findViewById(R.id.film_timebackflow_preview_save);
        ImageView imageView = (ImageView) view.findViewById(R.id.film_timebackflow_preview_back);
        this.f14252k = imageView;
        imageView.setImageDrawable(getContext().getDrawable(R.drawable.ic_vector_close_cv));
        ImageView imageView2 = (ImageView) view.findViewById(R.id.film_timebackflow_preview_share);
        this.f14253l = imageView2;
        imageView2.setImageDrawable(getContext().getDrawable(R.drawable.ic_vector_share_cv));
        ImageView imageView3 = (ImageView) view.findViewById(R.id.film_timebackflow_preview_play);
        this.f14247f = imageView3;
        imageView3.setImageDrawable(C1504h.d(R.drawable.ic_vector_play_cv, getContext(), R.drawable.ic_vector_play_cv_bg));
        this.f14248g = (ImageView) view.findViewById(R.id.film_timebackflow_preview_thumb);
        this.f14254m = (ImageView) view.findViewById(R.id.film_timebackflow_preview_next);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.efk, (ViewGroup) null);
        this.f14239Z = viewInflate;
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.share_recyclerview);
        this.f14241a0 = recyclerView;
        recyclerView.setFocusable(false);
        this.f14244c0 = (PageIndicatorView) this.f14239Z.findViewById(R.id.share_recyclerview_indicator);
        this.f14249h.setOnClickListener(this);
        this.f14251j.setOnClickListener(this);
        this.f14252k.setOnClickListener(this);
        this.f14253l.setOnClickListener(this);
        this.f14247f.setOnClickListener(this);
        this.f14254m.setOnClickListener(this);
        this.f14243c.setOnClickListener(this);
        M.i.j(0.98f, this.f14252k, this.f14253l, this.f14247f, this.f14254m, this.f14255n);
        M.i.j(0.98f, this.f14251j);
        this.f14240a = (FrameLayout) view.findViewById(R.id.vv_preview_bottom_action);
        this.b = (FrameLayout) view.findViewById(R.id.vv_preview_bottom_parent);
        b bVar = (b) Z.a.d().a(b.class);
        this.f14238Y = bVar;
        bVar.f12837a.a(this).subscribe(new h(this, 2));
    }

    @Override // com.android.camera.ui.j0
    public final boolean isFeatureEnable() {
        return true;
    }

    public final void ke(boolean z4) {
        if (this.f14257p.getVisibility() == 0) {
            this.f14257p.setVisibility(8);
        }
        if (this.f14250i.getVisibility() == 0) {
            this.f14250i.setVisibility(8);
            this.f14250i.clearAnimation();
        }
        if (this.f14258q.getVisibility() == 0) {
            this.f14258q.setVisibility(8);
        }
        InterfaceC1088p.impl().ifPresent(new C0728t0(z4, 3));
    }

    public final void mf() {
        this.f14260s = false;
        if (this.f14236V) {
            return;
        }
        ie();
        Intent intentA = C1111a.a(this.f14261t, true);
        PackageManager packageManager = getContext().getPackageManager();
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intentA, 65536);
        if (listQueryIntentActivities == null || listQueryIntentActivities.isEmpty()) {
            Log.d(this.TAG, "no IntentActivities", new Object[0]);
            return;
        }
        int i10 = this.f14241a0.getLayoutParams().width / 4;
        VVShareAdapter vVShareAdapter = this.f14245d0;
        if (vVShareAdapter == null || vVShareAdapter.f18963a.size() != listQueryIntentActivities.size()) {
            this.f14245d0 = new VVShareAdapter(getContext(), packageManager, listQueryIntentActivities, this, i10);
            PagerGridLayoutManager pagerGridLayoutManager = new PagerGridLayoutManager();
            pagerGridLayoutManager.f19016s = new n(this);
            int iCeil = (int) Math.ceil(listQueryIntentActivities.size() / 8.0f);
            this.f14244c0.a(iCeil);
            if (iCeil <= 1) {
                this.f14244c0.setVisibility(8);
            } else {
                this.f14244c0.setVisibility(0);
            }
            if (this.f14242b0 == null) {
                this.f14242b0 = new PagerGridSnapHelper();
                this.f14241a0.setLayoutManager(pagerGridLayoutManager);
                this.f14242b0.attachToRecyclerView(this.f14241a0);
            }
            this.f14241a0.setAdapter(this.f14245d0);
        } else {
            VVShareAdapter vVShareAdapter2 = this.f14245d0;
            vVShareAdapter2.f18963a = listQueryIntentActivities;
            vVShareAdapter2.notifyDataSetChanged();
        }
        int i11 = C3294f.f28108n ? 0 : 90;
        RotatableDialogFragment rotatableDialogFragment = new RotatableDialogFragment(getContext(), this.f14239Z, null, new O1(this, 16), new U3(this, 10));
        rotatableDialogFragment.hb(i11, -1, -1, -1, R.string.gm_);
        rotatableDialogFragment.setDismissCallback(new c(1, this, rotatableDialogFragment));
        u.a(getParentFragmentManager(), rotatableDialogFragment, "tag_dialog_fragment_share");
        this.f14246e0 = true;
        this.f14247f.setVisibility(8);
    }

    @Override // V3.S
    public final void o() {
        if (this.f14238Y.getCurrentState() == 0) {
            sf("value_film_timebackflow_exit_preview_timebackflow");
            ke(false);
            return;
        }
        int i10 = C3294f.f28108n ? 0 : 90;
        int i11 = 14;
        RotatableDialogFragment rotatableDialogFragment = new RotatableDialogFragment(getContext(), null, new X3(this, 12), new D1(this, i11), new E1(this, i11));
        rotatableDialogFragment.hb(i10, R.string.fp4, -1, R.string.fp3, R.string.gm_);
        rotatableDialogFragment.setDismissCallback(new k(this, rotatableDialogFragment));
        u.a(getParentFragmentManager(), rotatableDialogFragment, "tag_dialog_fragment_exit");
        this.f14246e0 = true;
    }

    @Override // V3.Y
    public final boolean onBackEvent(int i10) {
        ie();
        Log.d(this.TAG, "hideExitDialog", new Object[0]);
        DialogFragment dialogFragment = (DialogFragment) getParentFragmentManager().findFragmentByTag("tag_dialog_fragment_exit");
        if (dialogFragment == null) {
            return ud();
        }
        dialogFragment.dismissAllowingStateLoss();
        this.f14246e0 = false;
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.f14257p.getVisibility() == 0 || this.f14250i.getVisibility() == 0 || this.f14258q.getVisibility() == 0 || this.f14246e0) {
        }
        switch (view.getId()) {
            case R.id.film_timebackflow_preview_back /* 2131428171 */:
                LogU.i(this.TAG, "onClick: film_timebackflow_preview_back");
                o();
                break;
            case R.id.film_timebackflow_preview_play /* 2131428175 */:
                LogU.i(this.TAG, "onClick: film_timebackflow_preview_play");
                if (!this.f14236V) {
                    if (this.f14238Y.getCurrentState() == 4) {
                        this.f14238Y.updateState(5);
                        this.f14237W.g();
                    } else {
                        Gd();
                    }
                    break;
                }
                break;
            case R.id.film_timebackflow_preview_save /* 2131428176 */:
                LogU.i(this.TAG, "onClick: film_timebackflow_preview_save");
                sf("value_film_timebackflow_click_play_save_timebackflow");
                if (this.f14261t == null) {
                    rf();
                } else {
                    ke(true);
                }
                break;
            case R.id.film_timebackflow_preview_share /* 2131428178 */:
                LogU.i(this.TAG, "onClick: film_timebackflow_preview_share");
                sf("value_film_timebackflow_click_play_share_timebackflow");
                if (this.f14261t == null) {
                    this.f14260s = true;
                    rf();
                } else {
                    mf();
                }
                break;
            case R.id.live_share_item /* 2131428511 */:
                LogU.i(this.TAG, "onClick: live_share_item");
                ud();
                C1111a.d(getContext(), this.f14261t, true);
                break;
            case R.id.v9_recording_pause /* 2131429676 */:
                LogU.i(this.TAG, "onClick: v9_recording_pause");
                ((FilmTimeBackflowModule) ((Camera) getContext()).Si().f18266i).onPauseButtonClick();
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f14250i.clearAnimation();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.f14236V = true;
        ie();
        Log.d(this.TAG, "hideExitDialog", new Object[0]);
        DialogFragment dialogFragment = (DialogFragment) getParentFragmentManager().findFragmentByTag("tag_dialog_fragment_exit");
        if (dialogFragment != null) {
            dialogFragment.dismissAllowingStateLoss();
            this.f14246e0 = false;
        }
        ud();
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        c1 c1VarA;
        super.onResume();
        this.f14236V = false;
        if (this.f14256o && (c1VarA = c1.a()) != null) {
            c1VarA.setRecordingTimeState(3);
        }
        b bVar = this.f14238Y;
        if (bVar != null) {
            Td(bVar.getCurrentState());
        }
    }

    @Override // com.android.camera.ui.j0
    public final void onSnapClick() {
        if (this.f14257p.getVisibility() == 0 || this.f14250i.getVisibility() == 0 || this.f14258q.getVisibility() == 0) {
            return;
        }
        if (this.f14254m.getVisibility() == 0) {
            this.f14254m.performClick();
            return;
        }
        if (this.f14251j.getVisibility() == 0) {
            this.f14251j.performClick();
            return;
        }
        Camera camera = (Camera) getContext();
        if (camera == null) {
            return;
        }
        J j10 = camera.Si().f18266i;
        if (j10 == null || !j10.getUserEventMgr().isIgnoreTouchEvent() || j10.getCameraManager().i0()) {
            InterfaceC1088p.impl().ifPresent(new Wc.a(5));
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
    }

    @Override // com.android.camera.ui.j0
    public final void onSnapLongPressCancelOut() {
    }

    @Override // com.android.camera.ui.j0
    public final void onSnapPrepare() {
    }

    @Override // com.android.camera.ui.j0
    public final void onTrackSnapMissTaken(long j10) {
    }

    @Override // com.android.camera.ui.j0
    public final void onTrackSnapTaken(long j10) {
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        ContentValues contentValues;
        super.provideAnimateElement(i10, list, i11);
        if (this.f14262u == null || (contentValues = this.f14264x) == null) {
            return;
        }
        String asString = contentValues.getAsString("title");
        String strI = C3134a.i(Global.getApplication().getContentResolver(), this.f14262u);
        Log.d(this.TAG, P.f(new StringBuilder("newUri: "), this.f14263w, " | ", asString), new Object[0]);
        if (asString.equals(this.f14263w)) {
            g(this.f14262u, strI);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(f fVar) {
        super.register(fVar);
        ((S3.g) fVar).a(S.class, this);
        registerBackStack(this);
    }

    public final void rf() {
        Log.d(this.TAG, "startSave", new Object[0]);
        int currentState = this.f14238Y.getCurrentState();
        if (currentState == 6 || currentState == 7 || currentState == 8) {
            return;
        }
        Log.d(this.TAG, "mSaveContentValues is NULL, will not save", new Object[0]);
    }

    @Override // V3.S
    public final void setTitle(String str) {
        this.f14263w = str;
    }

    public final boolean ud() {
        boolean z4;
        DialogFragment dialogFragment = (DialogFragment) getParentFragmentManager().findFragmentByTag("tag_dialog_fragment_share");
        if (dialogFragment != null) {
            dialogFragment.dismissAllowingStateLoss();
            this.f14246e0 = false;
            z4 = true;
        } else {
            z4 = false;
        }
        if (!z4) {
            return false;
        }
        this.f14247f.setVisibility(0);
        this.f14248g.setVisibility(0);
        return true;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(f fVar) {
        super.unRegister(fVar);
        ((S3.g) fVar).b(S.class, this);
        unRegisterBackStack(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x009f  */
    @Override // com.android.camera.fragment.AbstractFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateView(View view, @Nullable Bundle bundle) {
        C3290b.p(1);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f14243c.getLayoutParams();
        marginLayoutParams.topMargin = C3290b.H();
        if (C3290b.b()) {
            marginLayoutParams.height = 0;
        } else {
            marginLayoutParams.height = C3290b.E();
        }
        this.f14243c.setLayoutParams(marginLayoutParams);
        boolean z4 = C3294f.f28108n;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14240a.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
        if (C3294f.z()) {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.T()) {
                layoutParams.gravity = GravityCompat.END;
                layoutParams.width = C3290b.C();
                layoutParams.setMarginEnd(C3290b.B());
                layoutParams.setMarginStart(C3294f.f28102h - layoutParams.width);
                int fatAlignHorizontal = getFatAlignHorizontal();
                alignSnapBottom(fatAlignHorizontal, this.f14252k);
                alignSnapTop(fatAlignHorizontal, this.f14253l, this.f14258q);
                boolean z10 = !C3294f.f28108n;
                ImageView imageView = this.f14252k;
                ImageView imageView2 = this.f14253l;
                ProgressBar progressBar = this.f14258q;
                C1504h.f(z10, imageView, imageView2, progressBar, progressBar, this.f14247f);
            } else {
                layoutParams.gravity = 80;
                layoutParams.height = C3290b.i();
                marginLayoutParams2.height = Math.round(C3290b.h() * 0.7f);
                marginLayoutParams2.bottomMargin = C3290b.j();
                marginLayoutParams2.topMargin = Math.round(C3290b.h() * 0.3f);
                if (C3290b.f()) {
                    boolean z11 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.k0();
                }
                r5.c.d(getContext(), this.f14252k);
                r5.c.e(getContext(), this.f14253l, this.f14258q);
                ImageView imageView3 = this.f14252k;
                ImageView imageView4 = this.f14253l;
                ProgressBar progressBar2 = this.f14258q;
                C1504h.f(false, imageView3, imageView4, progressBar2, progressBar2, this.f14247f);
            }
        }
        this.mCurrentMode = 217;
        this.f14249h.setVisibility(0);
        CameraSnapView cameraSnapView = this.f14249h;
        v0 v0VarB = v0.b(this.mCurrentMode);
        v0VarB.e = C0671c2.l(this.mCurrentMode, -1);
        v0VarB.d = C0671c2.o(this.mCurrentMode);
        C0671c2.q(this.mCurrentMode);
        cameraSnapView.setParameters(v0VarB);
        CameraSnapView cameraSnapView2 = this.f14249h;
        C2882b c2882b = cameraSnapView2.d;
        if (c2882b != null) {
            c2882b.f23657c.e = 0;
            c2882b.invalidateSelf();
            C2882b c2882b2 = cameraSnapView2.d;
            c2882b2.d.e = 0;
            c2882b2.invalidateSelf();
        }
        this.f14257p.setVisibility(8);
        this.f14250i.setVisibility(8);
        this.f14258q.setVisibility(8);
        this.f14251j.setVisibility(8);
        this.f14252k.setVisibility(8);
        this.f14253l.setVisibility(8);
        this.f14247f.setVisibility(8);
        this.f14248g.setVisibility(8);
        this.f14254m.setVisibility(8);
        this.f14237W = new TextureVideoView(getContext());
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        Rect rectP = C3290b.p(1);
        layoutParams2.topMargin = rectP.top;
        layoutParams2.setMarginStart(rectP.left);
        layoutParams2.width = rectP.width();
        layoutParams2.height = rectP.height();
        this.d.removeAllViews();
        this.d.setBackground(null);
        this.d.addView(this.f14237W, layoutParams2);
        this.e.setLayoutParams(layoutParams2);
        this.f14237W.setLoop(true);
        this.f14237W.setClearSurface(true);
        this.f14237W.setScaleType(6);
        this.f14237W.setRotateDegrees(C3294f.z() ? 0 : 90);
        this.f14237W.setVisibility(4);
        this.f14237W.setMediaPlayerCallback(new l(this));
        this.f14237W.setOnClickListener(new m(this));
        provideAnimateElement(this.mCurrentMode, null, 2);
        float f10 = z4 ? 0 : 90;
        this.f14247f.setRotation(f10);
        this.f14249h.setRotation(f10);
        this.f14251j.setRotation(f10);
        this.f14252k.setRotation(f10);
        this.f14253l.setRotation(f10);
        this.f14254m.setRotation(f10);
    }

    @Override // V3.S
    public final void xh(ContentValues contentValues) {
        this.f14264x = contentValues;
    }
}
