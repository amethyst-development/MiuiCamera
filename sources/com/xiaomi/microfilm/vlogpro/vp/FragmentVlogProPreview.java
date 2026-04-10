package com.xiaomi.microfilm.vlogpro.vp;

import A.C0589l2;
import A.C0644w3;
import A.O;
import Ib.g;
import Ib.i;
import K2.j;
import Mf.f;
import Nc.C0966a;
import Nc.b;
import Nc.c;
import V3.Y;
import V3.r1;
import Xb.I;
import Y.d;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.util.Size;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.core.math.MathUtils;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.R;
import com.android.camera.data.observeable.e;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.C1540c;
import com.android.camera.module.LongExposureModule;
import com.android.camera.ui.TextureVideoView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.google.android.material.timepicker.TimeModel;
import com.xiaomi.camera.basic.Global;
import g6.C2634a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import m.C2933e;
import m.C2938j;
import miuix.animation.Folme;
import miuix.animation.base.AnimConfig;
import miuix.animation.utils.VelocityMonitor;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes6.dex */
public class FragmentVlogProPreview extends BaseFragment implements View.OnClickListener, r1, Y {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f19039W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public int f19040Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public RequestOptions f19041Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f19042a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public c f19043a0;
    public View b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public AnimatorSet f19044b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CardView f19045c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f19046c0;
    public ImageView d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f19047d0;
    public TextureVideoView e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LottieAnimationView f19049f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public LottieAnimationView f19050g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C2938j f19051h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C2938j f19052i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public TextView f19053j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public VPItem f19054k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f19055l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f19056m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f19057n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f19058o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f19059p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f19062s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f19063t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f19064u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f19065w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f19066x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f19067y;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f19060q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f19061r = true;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f19038V = 0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final a f19048e0 = new a();

    public class a implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f19068a;
        public int b;

        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            int i10;
            int rawX = (int) motionEvent.getRawX();
            int rawY = (int) motionEvent.getRawY();
            int action = motionEvent.getAction();
            FragmentVlogProPreview fragmentVlogProPreview = FragmentVlogProPreview.this;
            if (action == 0) {
                if (fragmentVlogProPreview.f19049f.isAnimating()) {
                    return false;
                }
                c cVar = fragmentVlogProPreview.f19043a0;
                cVar.f5763n = true;
                cVar.f5771v.clear();
                this.f19068a = rawX;
                this.b = rawY;
                return true;
            }
            if (action != 1) {
                if (action == 2) {
                    if (!fragmentVlogProPreview.f19043a0.f5763n) {
                        return false;
                    }
                    int i11 = rawX - this.f19068a;
                    int i12 = rawY - this.b;
                    int translationX = (int) (view.getTranslationX() + i11);
                    int translationY = (int) (view.getTranslationY() + i12);
                    c cVar2 = fragmentVlogProPreview.f19043a0;
                    cVar2.getClass();
                    Log.d("DragHelper", "updateTranslation " + translationX + " " + translationY, new Object[0]);
                    int i13 = cVar2.f5755f;
                    int i14 = cVar2.f5753a;
                    cVar2.e = MathUtils.clamp(translationX, i13 - i14, cVar2.f5756g + i14);
                    cVar2.f5758i = MathUtils.clamp(translationY, cVar2.f5759j - i14, cVar2.f5760k + i14);
                    float f10 = cVar2.e;
                    View view2 = cVar2.f5769t;
                    view2.setTranslationX(f10);
                    view2.setTranslationY(cVar2.f5758i);
                    cVar2.f5771v.update(cVar2.e, cVar2.f5758i);
                    Folme.useValue("TARGET_X").setFlags(1L).setTo("TARGET_X_TAG", Integer.valueOf(cVar2.e));
                    Folme.useValue("TARGET_Y").setFlags(1L).setTo("TARGET_Y_TAG", Integer.valueOf(cVar2.f5758i));
                    this.f19068a = rawX;
                    this.b = rawY;
                    return true;
                }
                if (action != 3) {
                    return false;
                }
            }
            c cVar3 = fragmentVlogProPreview.f19043a0;
            if (!cVar3.f5763n) {
                return false;
            }
            cVar3.f5763n = false;
            VelocityMonitor velocityMonitor = cVar3.f5771v;
            float velocity = velocityMonitor.getVelocity(0);
            float velocity2 = velocityMonitor.getVelocity(1);
            int i15 = velocity > 2000.0f ? cVar3.f5756g : (velocity >= -2000.0f && cVar3.e >= cVar3.f5757h) ? cVar3.f5756g : cVar3.f5755f;
            int i16 = velocity2 > 2000.0f ? cVar3.f5760k : (velocity2 >= -2000.0f && cVar3.f5758i >= cVar3.f5761l) ? cVar3.f5760k : cVar3.f5759j;
            Log.d("DragHelper", O.c(j.j("moveToEdge mSpeedX: ", velocity, ", mSpeedY: ", velocity2, ", destX: "), i15, i16, ", destY: "), new Object[0]);
            cVar3.b = true;
            cVar3.f5754c = true;
            Folme.useValue("TARGET_X").setFlags(1L).setTo("TARGET_X_TAG", Integer.valueOf(cVar3.e)).to("TARGET_X_TAG", Integer.valueOf(i15), new AnimConfig().setEase(-2, 0.7f, 0.5f).addListeners(new C0966a(cVar3)));
            Folme.useValue("TARGET_Y").setFlags(1L).setTo("TARGET_Y_TAG", Integer.valueOf(cVar3.f5758i)).to("TARGET_Y_TAG", Integer.valueOf(i16), new AnimConfig().setEase(-2, 0.7f, 0.5f).addListeners(new b(cVar3)));
            Pair pair = new Pair(Boolean.valueOf(i15 > cVar3.f5757h), Boolean.valueOf(i16 < cVar3.f5761l));
            if (((Boolean) pair.first).booleanValue()) {
                i10 = ((Boolean) pair.second).booleanValue() ? 0 : 2;
            } else {
                i10 = ((Boolean) pair.second).booleanValue() ? 1 : 3;
            }
            Log.d("DragHelper", C0644w3.i("updatePointTypeByTouchAction pointType= ", i10), new Object[0]);
            fragmentVlogProPreview.f19038V = i10;
            fragmentVlogProPreview.Ac(i10, "demo_shift", null, fragmentVlogProPreview.f19058o);
            return true;
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportFeatureVlogProMode", type = 0)
    public final void Ac(int i10, String str, String str2, boolean z4) {
        String str3 = i10 == 0 ? "RIGHT_TOP" : i10 == 2 ? "RIGHT_BOTTOM" : i10 == 1 ? "LEFT_TOP" : "LEFT_BOTTOM";
        String str4 = z4 ? "shrink" : "expand";
        i iVar = new i();
        iVar.f3746a = "key_vlog2_click";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new Ob.a(str, this.f19054k.f19133a, String.valueOf(this.f19055l + 1), str4, str3, str2));
        iVar.d();
    }

    @Override // V3.r1
    public final void B9() {
        if (this.e != null) {
            Log.d(this.TAG, "onPreviewVideoSound", new Object[0]);
            this.e.f16651m.obtainMessage(6).sendToTarget();
        }
    }

    @Override // V3.r1
    public final void La(boolean z4) {
        Ac(this.f19038V, "attr_exit_save", z4 ? com.xiaomi.onetrack.util.a.f20365i : "false", this.f19058o);
    }

    @Override // V3.r1
    public final void O5(VPItem vPItem, int i10) {
        String str;
        this.f19054k = vPItem;
        if (vPItem.f19139j.size() <= i10) {
            str = null;
        } else {
            str = vPItem.baseArchivesFolder + "pv/clip" + i10 + FUMediaConstants.VIDEO_FORMAT_MP4;
        }
        this.f19056m = str;
        String str2 = this.TAG;
        StringBuilder sbG = f.g(i10, "selectClipVideo index: ", ", mVideoPath: ");
        sbG.append(this.f19056m);
        Log.d(str2, sbG.toString(), new Object[0]);
        this.f19055l = i10;
        t();
        this.e.setSoundMute(false);
        j9(true);
    }

    @Override // V3.r1
    public final void Qc() {
        Log.d(this.TAG, "updatePreviewVideoSound mSoundMute: " + this.f19061r, new Object[0]);
        i iVar = new i();
        iVar.f3746a = "key_vlog2_click";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new Ob.a(this.f19061r ? "click_sound_on" : "click_sound_off", this.f19054k.f19133a, null, null, null, null));
        iVar.d();
        if (this.f19061r) {
            B9();
            this.f19050g.setImageDrawable(this.f19051h);
            this.f19051h.f();
            this.f19050g.setContentDescription(getString(R.string.gwh));
            this.f19061r = false;
        } else {
            Xd();
            this.f19050g.setImageDrawable(this.f19052i);
            this.f19052i.f();
            this.f19050g.setContentDescription(getString(R.string.gwi));
            this.f19061r = true;
        }
        Z.a.g().f20605h = this.f19061r;
    }

    @Override // V3.r1
    public final boolean Vb() {
        return this.f19061r;
    }

    @Override // V3.r1
    public final void Xd() {
        if (this.e != null) {
            Log.d(this.TAG, "offPreviewVideoSound", new Object[0]);
            this.e.f16651m.obtainMessage(5).sendToTarget();
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return -13;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.edz;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentVlogProPreview";
    }

    @Override // V3.r1
    public final void hide() {
        if (isAdded()) {
            this.f19047d0 = true;
            t();
            animateViews(-1, false, (View) this.f19045c);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f19042a = view;
        view.setVisibility(4);
        this.b = view.findViewById(R.id.vp_preview_background);
        this.f19045c = (CardView) view.findViewById(R.id.vp_preview_card_view);
        this.d = (ImageView) view.findViewById(R.id.vv_preview_item_image);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) view.findViewById(R.id.vv_preview_item_collapsing);
        this.f19049f = lottieAnimationView;
        lottieAnimationView.setOnClickListener(this);
        LottieAnimationView lottieAnimationView2 = (LottieAnimationView) view.findViewById(R.id.vp_preview_sound_switch);
        this.f19050g = lottieAnimationView2;
        lottieAnimationView2.setOnClickListener(this);
        this.f19051h = new C2938j();
        this.f19051h.i(C2933e.d(Global.getApplication().getApplicationContext(), R.raw.vlog_pro_preview_sound_on_mm).f23988a);
        this.f19051h.u(0.3f);
        this.f19051h.t(0);
        this.f19052i = new C2938j();
        this.f19052i.i(C2933e.d(Global.getApplication().getApplicationContext(), R.raw.vlog_pro_preview_sound_off_mm).f23988a);
        this.f19052i.u(0.3f);
        boolean z4 = Z.a.g().f20605h;
        this.f19061r = z4;
        if (z4) {
            this.f19050g.setImageDrawable(this.f19051h);
            this.f19050g.setContentDescription(getString(R.string.gwi));
        } else {
            this.f19050g.setImageDrawable(this.f19052i);
            this.f19050g.setContentDescription(getString(R.string.gwh));
        }
        TextView textView = (TextView) view.findViewById(R.id.vp_preview_item_hint);
        this.f19053j = textView;
        if (Y.a.f10219f.b) {
            d.e(textView, R.style.h_z);
        } else {
            d.e(textView, R.style.h_w);
        }
        C2634a.i(this.f19053j, Typeface.create("sans-serif-medium", 0), LongExposureModule.NEXT_UPDATE_DELAY);
        this.f19053j.setClickable(true);
        boolean zB = I.b(getContext());
        this.f19046c0 = zB;
        this.f19043a0 = new c(this.f19045c, getContext(), zB);
        if (this.f19046c0) {
            this.f19053j.setGravity(5);
        } else {
            this.f19053j.setGravity(3);
        }
        TextureVideoView textureVideoView = (TextureVideoView) view.findViewById(R.id.vv_preview_texture_video);
        this.e = textureVideoView;
        textureVideoView.setVisibility(4);
        this.f19067y = getResources().getDimensionPixelOffset(R.dimen.dwg);
        this.f19063t = getResources().getDimensionPixelSize(R.dimen.dth);
        this.f19064u = getResources().getDimensionPixelSize(R.dimen.dti);
        VPItem vPItem = this.f19054k;
        if (vPItem != null) {
            w7(vPItem);
        }
        RequestOptions requestOptions = new RequestOptions();
        this.f19041Z = requestOptions;
        requestOptions.skipMemoryCache(true);
        this.f19041Z.diskCacheStrategy(DiskCacheStrategy.RESOURCE);
    }

    @Override // V3.r1
    public final boolean isShow() {
        CardView cardView = this.f19045c;
        return cardView != null && cardView.isShown();
    }

    @Override // V3.r1
    public final void j9(boolean z4) {
        Log.d(this.TAG, "startPlay mIsPlaying: " + this.f19057n + ", mPreviewHide: " + this.f19047d0 + ", mHidden: " + this.f19059p + ", mVideoPath: " + this.f19056m + ", loop: " + z4, new Object[0]);
        if (this.f19057n || this.f19056m == null || this.f19047d0 || this.f19059p) {
            return;
        }
        if (!this.f19054k.isCloudItem() || this.f19054k.getCurrentState() == 7 || this.f19054k.getCurrentState() == 5) {
            this.f19057n = true;
            this.e.setLoop(z4);
            this.e.setVideoPath(this.f19056m);
            this.e.setVisibility(0);
            this.e.i();
        }
    }

    @Override // V3.r1
    public final void k() {
        Log.d(this.TAG, "pausePlay mIsPlaying: " + this.f19057n, new Object[0]);
        TextureVideoView textureVideoView = this.e;
        if (textureVideoView == null) {
            return;
        }
        this.f19057n = false;
        textureVideoView.e();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyAfterFrameAvailable(int i10) {
        super.notifyAfterFrameAvailable(i10);
        int i11 = this.f19065w;
        if (isAdded()) {
            if (i11 == this.f19062s) {
                animateViews(1, true, this.b);
            } else {
                animateViews(-1, false, this.b);
            }
        }
    }

    @Override // V3.r1
    public final void o5(boolean z4, boolean z7) {
        if (isAdded()) {
            if (z4) {
                CardView cardView = this.f19045c;
                int i10 = this.f19062s;
                wc(cardView, i10, -1, getDegree(), false, false, i10 / cardView.getLayoutParams().height);
                if (isAdded()) {
                    if (i10 == this.f19062s) {
                        animateViews(1, true, this.b);
                    } else {
                        animateViews(-1, false, this.b);
                    }
                }
                animateViews(1, true, (View) this.f19050g);
                animateViews(1, true, (View) this.f19053j);
                this.f19045c.setOnTouchListener(null);
                return;
            }
            CardView cardView2 = this.f19045c;
            int i11 = this.f19063t;
            wc(cardView2, i11, this.f19038V, getDegree(), false, z7, i11 / cardView2.getLayoutParams().height);
            if (isAdded()) {
                if (i11 == this.f19062s) {
                    animateViews(1, true, this.b);
                } else {
                    animateViews(-1, false, this.b);
                }
            }
            animateViews(-1, false, (View) this.f19050g);
            animateViews(-1, false, (View) this.f19053j);
            this.f19045c.setOnTouchListener(this.f19048e0);
        }
    }

    @Override // V3.Y
    public final boolean onBackEvent(int i10) {
        return false;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.vp_preview_sound_switch) {
            LogU.i(this.TAG, "onClick: vp_preview_sound_switch");
            Qc();
            return;
        }
        if (id2 != R.id.vv_preview_item_collapsing) {
            if (id2 != R.id.vv_preview_item_image) {
                return;
            }
            LogU.i(this.TAG, "onClick: vlog_pro_preview_item_image");
            return;
        }
        if (this.f19049f.isAnimating()) {
            Log.d(this.TAG, "return: mCollapsing isAnimating", new Object[0]);
            return;
        }
        c cVar = this.f19043a0;
        if (cVar.b || cVar.f5754c) {
            Log.d(this.TAG, "return: still moving to edge", new Object[0]);
            return;
        }
        LogU.i(this.TAG, "onClick: vlog_pro_preview_item_collapsing, mIsCollapsing: " + this.f19058o);
        int i10 = this.f19058o ? this.f19063t : this.f19064u;
        wc(this.f19045c, i10, this.f19038V, getDegree(), true, true, i10 / r2.getLayoutParams().height);
        if (isAdded()) {
            if (i10 == this.f19062s) {
                animateViews(1, true, this.b);
            } else {
                animateViews(-1, false, this.b);
            }
        }
        boolean z4 = this.f19058o;
        Ac(this.f19038V, z4 ? "click_demo_shrink" : "click_demo_expand", null, z4);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        AnimatorSet animatorSet = this.f19044b0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.f19044b0 = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        Log.d(this.TAG, "onPause", new Object[0]);
        this.f19059p = true;
        t();
        C1540c.a();
        if (this.f19060q != -1) {
            getActivity().setVolumeControlStream(this.f19060q);
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        boolean z4 = false;
        Log.d(this.TAG, "onResume", new Object[0]);
        this.f19059p = false;
        this.f19047d0 = false;
        TextureVideoView textureVideoView = this.e;
        if (this.f19061r && this.f19065w == this.f19062s) {
            z4 = true;
        }
        textureVideoView.setSoundMute(z4);
        VPItem vPItem = (VPItem) Z.a.g().v(VPItem.class);
        com.xiaomi.microfilm.vlogpro.vp.a aVarA = (vPItem == null || vPItem.f19139j == null) ? null : ((e) Z.a.d().a(e.class)).a(X.g.d, vPItem.f15870id);
        if (aVarA == null || aVarA.e() != vPItem.f19139j.size()) {
            show();
            j9(true);
        }
        C1540c.b();
        this.f19060q = getActivity().getVolumeControlStream();
        getActivity().setVolumeControlStream(3);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        hide();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        CardView cardView = this.f19045c;
        int i11 = this.f19065w;
        wc(cardView, i11, i11 == this.f19062s ? -1 : this.f19038V, i10, false, true, i11 / cardView.getLayoutParams().height);
        if (isAdded()) {
            if (i11 == this.f19062s) {
                animateViews(1, true, this.b);
            } else {
                animateViews(-1, false, this.b);
            }
        }
    }

    @Override // V3.r1
    public final void q() {
        Log.d(this.TAG, "resumePlay mIsPlaying: " + this.f19057n, new Object[0]);
        TextureVideoView textureVideoView = this.e;
        if (textureVideoView == null) {
            return;
        }
        this.f19057n = true;
        textureVideoView.g();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        ((S3.g) fVar).a(r1.class, this);
        registerBackStack(this);
    }

    @Override // V3.r1
    public final void show() {
        if (isAdded()) {
            this.f19047d0 = false;
            animateViews(1, true, (View) this.f19045c);
        }
    }

    @Override // V3.r1
    public final void t() {
        Log.d(this.TAG, "stopPlay mIsPlaying: " + this.f19057n, new Object[0]);
        TextureVideoView textureVideoView = this.e;
        if (textureVideoView == null) {
            return;
        }
        this.f19057n = false;
        textureVideoView.j();
        this.e.setVisibility(4);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((S3.g) fVar).b(r1.class, this);
        unRegisterBackStack(this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        int iHeight;
        super.updateView(view, bundle);
        if (isAdded()) {
            Rect rectP = C3290b.p(1);
            float fWidth = rectP.width() - (getResources().getDimensionPixelSize(R.dimen.dt8) * 2);
            this.f19062s = ((int) ((fWidth / 16.0f) * 9.0f)) - 1;
            this.f19066x = (int) fWidth;
            Size size = new Size(rectP.width(), getResources().getDimensionPixelSize(R.dimen.dtj));
            c cVar = this.f19043a0;
            cVar.f5770u = size;
            cVar.f5768s = new Size(this.f19066x, this.f19062s);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f19042a.getLayoutParams();
            layoutParams.topMargin = rectP.top;
            layoutParams.setMarginStart(rectP.left);
            layoutParams.width = rectP.width();
            layoutParams.height = rectP.height();
            this.f19042a.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f19045c.getLayoutParams();
            layoutParams2.width = this.f19066x - 2;
            layoutParams2.height = this.f19062s;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
            int i10 = this.f19066x;
            marginLayoutParams.width = i10;
            marginLayoutParams.height = (i10 * 9) / 16;
            this.e.setLoop(true);
            Rect rectP2 = C3290b.p(1);
            if (C3290b.U()) {
                iHeight = getContext().getResources().getDimensionPixelSize(R.dimen.dtf);
                Size size2 = new Size(getResources().getDimensionPixelSize(R.dimen.dtu), getResources().getDimensionPixelSize(R.dimen.dtt));
                if (C3294f.f28108n) {
                    iHeight -= C3290b.E();
                }
                this.f19043a0.f5770u = size2;
            } else {
                iHeight = (int) (rectP2.height() * 0.29f);
            }
            int iWidth = (rectP2.width() - this.f19066x) / 2;
            c cVar2 = this.f19043a0;
            cVar2.getClass();
            if (cVar2.f5766q) {
                iWidth = -iWidth;
            }
            cVar2.f5762m = new Size(iWidth, iHeight);
            float f10 = this.f19043a0.f5767r;
            wc(this.f19045c, f10 == 1.0f ? this.f19062s : this.f19065w, f10 == 1.0f ? -1 : this.f19038V, getDegree(), false, false, f10);
        }
    }

    @Override // V3.r1
    public final void w7(VPItem vPItem) {
        if (isAdded()) {
            this.f19054k = vPItem;
            this.f19056m = vPItem.d;
            i iVar = new i();
            iVar.f3746a = "key_vlog2_click";
            g gVar = new g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.a(new Ob.a("click_play_template", this.f19054k.f19133a, null, null, null, null));
            iVar.d();
            View view = this.f19042a;
            if (view == null) {
                return;
            }
            animateViews(1, true, view);
            if (this.f19054k.f19139j != null) {
                Resources resources = getResources();
                VPItem vPItem2 = this.f19054k;
                this.f19053j.setText(resources.getString(R.string.gwo, vPItem2.f19133a, Integer.valueOf(vPItem2.f19139j.size()), String.format(Locale.ENGLISH, TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(Math.abs((int) Math.floor(this.f19054k.f19142m / 1000.0f))))));
            }
            this.f19053j.setVisibility(0);
            if (!TextUtils.isEmpty(vPItem.f19134c)) {
                Glide.with(getContext()).load(vPItem.f19134c).apply((BaseRequestOptions<?>) this.f19041Z).into(this.d);
            }
            t();
            j9(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void wc(CardView cardView, int i10, int i11, int i12, boolean z4, boolean z7, float f10) {
        Size size;
        Size size2;
        int i13;
        String str = this.TAG;
        StringBuilder sbB = C0589l2.b(i10, i11, "playPreviewCardAnimator , toHeight: ", ", pointType: ", "degree :");
        sbB.append(i12);
        sbB.append(", animate: ");
        sbB.append(z7);
        sbB.append(", reset: ");
        sbB.append(z4);
        Log.d(str, sbB.toString(), new Object[0]);
        this.f19065w = i10;
        float f11 = cardView.getLayoutParams().width;
        float f12 = cardView.getLayoutParams().height;
        cardView.setPivotX(f11 / 2.0f);
        cardView.setPivotY(f12 / 2.0f);
        if (z4) {
            c cVar = this.f19043a0;
            cVar.a(f10, cVar.f5764o, cVar.f5765p);
        } else {
            this.f19043a0.a(f10, i11, i12);
        }
        c cVar2 = this.f19043a0;
        cVar2.getClass();
        if (i11 == 0) {
            size = new Size(cVar2.f5756g, cVar2.f5759j);
        } else if (i11 == 1) {
            size = new Size(cVar2.f5755f, cVar2.f5759j);
        } else if (i11 == 2) {
            size = new Size(cVar2.f5756g, cVar2.f5760k);
        } else {
            if (i11 != 3) {
                int i14 = cVar2.f5765p;
                size2 = (i14 == 90 || i14 == 270) ? new Size(cVar2.f5762m.getWidth(), cVar2.f5762m.getHeight() - ((cVar2.f5768s.getWidth() - cVar2.f5768s.getHeight()) / 2)) : cVar2.f5762m;
                Log.d("DragHelper", C0644w3.i("getPointSize point: ", i11), new Object[0]);
                int width = size2.getWidth();
                int height = size2.getHeight();
                i13 = i12 - this.f19040Y;
                if (Math.abs(i13) == 270) {
                    i13 = i13 > 0 ? -90 : 90;
                }
                this.f19040Y = i12;
                int i15 = this.f19039W + i13;
                this.f19039W = i15;
                if (z7) {
                    cardView.setScaleX(f10);
                    cardView.setScaleY(f10);
                    float f13 = 1.0f / f10;
                    this.f19049f.setScaleX(f13);
                    this.f19049f.setScaleY(f13);
                    cardView.setTranslationX(width);
                    cardView.setTranslationY(height);
                    cardView.setRotation(i15);
                    cardView.setRadius(this.f19067y / f10);
                } else {
                    if (this.f19044b0 == null) {
                        this.f19044b0 = new AnimatorSet();
                    }
                    if (this.f19044b0.isRunning()) {
                        this.f19044b0.cancel();
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ObjectAnimator.ofFloat(cardView, "rotation", cardView.getRotation(), i15));
                    arrayList.add(ObjectAnimator.ofFloat(cardView, "scaleX", cardView.getScaleX(), f10));
                    arrayList.add(ObjectAnimator.ofFloat(cardView, "scaleY", cardView.getScaleY(), f10));
                    float f14 = 1.0f / f10;
                    arrayList.add(ObjectAnimator.ofFloat(this.f19049f, "scaleX", cardView.getScaleX(), f14));
                    arrayList.add(ObjectAnimator.ofFloat(this.f19049f, "scaleY", cardView.getScaleY(), f14));
                    arrayList.add(ObjectAnimator.ofFloat(cardView, "translationX", cardView.getTranslationX(), width));
                    arrayList.add(ObjectAnimator.ofFloat(cardView, "translationY", cardView.getTranslationY(), height));
                    this.f19044b0.playTogether(arrayList);
                    this.f19044b0.setDuration(300L);
                    this.f19044b0.start();
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f19045c.getRadius(), this.f19067y * f14);
                    valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                    valueAnimatorOfFloat.addUpdateListener(new Nc.d(this, 0));
                    valueAnimatorOfFloat.setDuration(300L).start();
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f19049f.getLayoutParams();
                int dimensionPixelOffset = (int) (getContext().getResources().getDimensionPixelOffset(R.dimen.dtk) / f10);
                marginLayoutParams.topMargin = dimensionPixelOffset;
                marginLayoutParams.setMarginEnd(dimensionPixelOffset);
                this.f19049f.setLayoutParams(marginLayoutParams);
                if (isAdded()) {
                    return;
                }
                if (i10 == this.f19064u) {
                    this.f19058o = true;
                    this.f19049f.setAnimation(R.raw.video_prompter_zoom_in_cv);
                    this.f19049f.playAnimation();
                    animateViews(1, z7, this.f19049f);
                    return;
                }
                if (i10 != this.f19063t) {
                    this.f19058o = false;
                    animateViews(-1, false, (View) this.f19049f);
                    return;
                } else {
                    this.f19058o = false;
                    this.f19049f.setAnimation(R.raw.video_prompter_zoom_out_cv);
                    this.f19049f.playAnimation();
                    animateViews(1, z7, this.f19049f);
                    return;
                }
            }
            size = new Size(cVar2.f5755f, cVar2.f5760k);
        }
        size2 = size;
        Log.d("DragHelper", C0644w3.i("getPointSize point: ", i11), new Object[0]);
        int width2 = size2.getWidth();
        int height2 = size2.getHeight();
        i13 = i12 - this.f19040Y;
        if (Math.abs(i13) == 270) {
        }
        this.f19040Y = i12;
        int i152 = this.f19039W + i13;
        this.f19039W = i152;
        if (z7) {
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f19049f.getLayoutParams();
        int dimensionPixelOffset2 = (int) (getContext().getResources().getDimensionPixelOffset(R.dimen.dtk) / f10);
        marginLayoutParams2.topMargin = dimensionPixelOffset2;
        marginLayoutParams2.setMarginEnd(dimensionPixelOffset2);
        this.f19049f.setLayoutParams(marginLayoutParams2);
        if (isAdded()) {
        }
    }

    @Override // V3.r1
    public final boolean x4() {
        return this.f19057n;
    }
}
