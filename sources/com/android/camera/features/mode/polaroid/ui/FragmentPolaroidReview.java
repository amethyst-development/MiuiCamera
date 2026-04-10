package com.android.camera.features.mode.polaroid.ui;

import A.C0628t2;
import A.C0630u;
import A.C0635v;
import A.G;
import A.H0;
import A.N2;
import A.O;
import A.O1;
import A.b4;
import A3.C0690h1;
import A3.C0739x;
import A3.H;
import Eg.C0833f;
import Eg.E0;
import Eg.J;
import F1.A;
import F1.C;
import F1.C0868g;
import F1.E;
import F1.q;
import F1.s;
import F1.t;
import F1.u;
import F1.x;
import G1.b;
import G1.f;
import G1.g;
import G1.k;
import G1.l;
import G1.m;
import Ib.i;
import V3.B;
import V3.J0;
import V3.Y;
import Xb.D;
import Y.e;
import Z.a;
import a1.C1156a;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import cc.C1439d;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.R;
import com.android.camera.data.data.h;
import com.android.camera.data.data.j;
import com.android.camera.features.mode.polaroid.ImagePrinterManger;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.N;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import e0.p;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.io.FileOutputStream;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import s0.C3294f;
import ve.C3508a;
import ve.c;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentPolaroidReview extends BaseFragment implements J0, N, Y, View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ImageView f13186a;
    public ImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f13187c;
    public ImageView d;
    public View e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13188f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f13189g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public A f13190h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f13192j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f13193k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public FragmentPolaroidEdit f13194l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public u f13195m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public E f13196n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public CompletableFuture<Bitmap> f13197o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public C0868g f13198p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f13191i = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Handler f13199q = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final O1 f13200r = new O1(this, 4);

    public static void wc(FragmentPolaroidReview fragmentPolaroidReview, FragmentActivity fragmentActivity) {
        View view = fragmentPolaroidReview.getView();
        if (view != null && view.getVisibility() != 4) {
            view.setVisibility(4);
            fragmentPolaroidReview.mf();
            if (fragmentPolaroidReview.f13188f && !j.I()) {
                B.impl().ifPresent(new C0739x(fragmentPolaroidReview, 4));
            }
        }
        Log.d(fragmentPolaroidReview.TAG, "hide resetStatus", new Object[0]);
        x xVar = fragmentPolaroidReview.f13190h.f2537c;
        Log.d("InstantPhotoUtil", "reset", new Object[0]);
        xVar.f2640a = 0;
        xVar.b = null;
        xVar.f2641c = null;
        xVar.d = false;
        xVar.e = false;
        xVar.f2642f = false;
        t tVar = fragmentPolaroidReview.f13190h.f2545m;
        Log.d("InstantPhotoUtil", "reset PictureEdit data", new Object[0]);
        tVar.b = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
        tVar.d = false;
        tVar.e = false;
        tVar.f2633f = false;
        A a10 = fragmentPolaroidReview.f13190h;
        a10.getClass();
        t tVar2 = a10.f2546n;
        tVar2.getClass();
        tVar2.f2631a = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
        fragmentPolaroidReview.f13190h.b = false;
        fragmentPolaroidReview.Zc(false);
        ImagePrinterManger imagePrinterManger = ImagePrinterManger.f13154a;
        if (!ImagePrinterManger.b) {
            imagePrinterManger.getClass();
            ImagePrinterManger.e().e();
        }
        imagePrinterManger.getClass();
        Log.d("ImagePrinterManger", "stopLoopStatus", new Object[0]);
        a.f().V();
        fragmentActivity.finish();
        fragmentActivity.overridePendingTransition(0, R.anim.aq);
    }

    public final Pair<Integer, Float> Ac(int i10) {
        if (C3294f.t()) {
            i10 = 2;
        }
        return i10 == 1 ? new Pair<>(Integer.valueOf(getResources().getDimensionPixelSize(R.dimen.d_2)), Float.valueOf(0.51f)) : i10 == 2 ? new Pair<>(Integer.valueOf(getResources().getDimensionPixelSize(R.dimen.d_1)), Float.valueOf(0.7f)) : new Pair<>(Integer.valueOf(getResources().getDimensionPixelSize(R.dimen.d_1)), Float.valueOf(1.0f));
    }

    public final void Gd() {
        Log.d(this.TAG, "onPrinterErrorFixed ", new Object[0]);
        A a10 = this.f13190h;
        a10.e.e = true;
        a10.f2544l = false;
        We();
    }

    public final void Td(String str) {
        if (TextUtils.equals(str, this.f13193k)) {
        }
        if (this.f13190h.f2544l) {
            Log.d(this.TAG, "onPrinterPrinting fix error return.".concat(str), new Object[0]);
            return;
        }
        this.f13193k = str;
        E e = this.f13196n;
        if (e == null || !e.f2558B || e.f2582y == null) {
            return;
        }
        Log.d("PrintingAnimationManager", "startAnimByPrintState: ".concat(str), new Object[0]);
        switch (str) {
            case "finished":
                e.f2582y.sendEmptyMessage(106);
                break;
            case "load_paper":
                e.f2582y.sendEmptyMessage(101);
                break;
            case "printing_C":
                e.f2582y.sendEmptyMessage(104);
                break;
            case "printing_M":
                e.f2582y.sendEmptyMessage(103);
                break;
            case "printing_Y":
                e.f2582y.sendEmptyMessage(102);
                break;
            case "printing_OC":
                e.f2582y.sendEmptyMessage(105);
                break;
        }
    }

    public final void We() {
        if (isAdded()) {
            Log.d(this.TAG, "startPrintScanAnim ", new Object[0]);
            mf();
            Zc(true);
            this.b.setVisibility(8);
            this.f13186a.setVisibility(8);
            this.f13196n.f2559C = Ac(this.f13191i);
            E e = this.f13196n;
            ImageView imageView = this.d;
            e.f2560D = new l(this, 0);
            View rootView = imageView.getRootView();
            e.f2561a = (TextView) rootView.findViewById(R.id.printing_anim_tips);
            if (!e.f2557A) {
                ViewStub viewStub = (ViewStub) rootView.findViewById(R.id.mask_anim_layout);
                ViewStub viewStub2 = (ViewStub) rootView.findViewById(R.id.printing_point_anim_group);
                e.d = viewStub.inflate();
                e.f2574q = viewStub2.inflate();
                e.f2557A = true;
            }
            e.f2573p = (CenterGradientView) rootView.findViewById(R.id.scan_view);
            e.e = (ImageView) e.d.findViewById(R.id.printing_overlay_final);
            e.f2563f = (ImageView) e.d.findViewById(R.id.printing_mask_white);
            e.f2564g = (ImageView) e.d.findViewById(R.id.printing_mask_yellow);
            e.f2565h = (ImageView) e.d.findViewById(R.id.printing_mask_red);
            e.f2566i = (ImageView) e.d.findViewById(R.id.printing_mask_blue);
            e.f2575r = (ViewGroup) e.f2574q.findViewById(R.id.color_point_group);
            e.f2576s = (LottieAnimationView) e.f2574q.findViewById(R.id.print_start_white_point);
            e.f2577t = (LottieAnimationView) e.f2574q.findViewById(R.id.print_yellow_point);
            e.f2578u = (LottieAnimationView) e.f2574q.findViewById(R.id.print_red_point);
            e.f2579v = (LottieAnimationView) e.f2574q.findViewById(R.id.print_blue_point);
            e.f2580w = (LottieAnimationView) e.f2574q.findViewById(R.id.print_end_white_point);
            e.f2581x = (LottieAnimationView) e.f2574q.findViewById(R.id.print_done_point);
            e.i(false);
            Bitmap bitmap = ((BitmapDrawable) imageView.getDrawable()).getBitmap();
            if (bitmap != null) {
                e.f2582y = new C(e, Looper.getMainLooper());
                int dimensionPixelSize = e.d.getResources().getDimensionPixelSize(R.dimen.d9g);
                int dimensionPixelSize2 = e.d.getResources().getDimensionPixelSize(R.dimen.d9c);
                int dimensionPixelSize3 = e.d.getResources().getDimensionPixelSize(R.dimen.d9b);
                int dimensionPixelSize4 = e.f2573p.getResources().getDimensionPixelSize(R.dimen.d9u);
                e.f2573p.setPictureWidth((int) (((Float) e.f2559C.second).floatValue() * r8.getResources().getDimensionPixelSize(R.dimen.d9k)));
                A a10 = (A) a.d().a(A.class);
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) e.f2573p.getLayoutParams();
                ((ViewGroup.MarginLayoutParams) layoutParams).width = (int) (((Float) e.f2559C.second).floatValue() * dimensionPixelSize4);
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) (((Float) e.f2559C.second).floatValue() * (imageView.getHeight() - e.f2573p.getResources().getDimensionPixelSize(R.dimen.d9t)));
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) e.d.getLayoutParams();
                if (TextUtils.equals(a10.f2547o.b, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) || TextUtils.equals(a10.f2547o.b, ExifInterface.GPS_MEASUREMENT_2D)) {
                    bitmap = b.c(a10.f2545m.f2635h, dimensionPixelSize2, dimensionPixelSize3);
                    ((ViewGroup.MarginLayoutParams) layoutParams2).width = (int) (((Float) e.f2559C.second).floatValue() * dimensionPixelSize2);
                    ((ViewGroup.MarginLayoutParams) layoutParams2).height = (int) (((Float) e.f2559C.second).floatValue() * dimensionPixelSize3);
                    ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = (int) (((Float) e.f2559C.second).floatValue() * dimensionPixelSize);
                    ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) (((Float) e.f2559C.second).floatValue() * ((dimensionPixelSize + dimensionPixelSize3) - e.f2573p.getResources().getDimensionPixelSize(R.dimen.d9t)));
                } else {
                    ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) imageView.getLayoutParams();
                    ((ViewGroup.MarginLayoutParams) layoutParams2).width = ((ViewGroup.MarginLayoutParams) layoutParams3).width;
                    ((ViewGroup.MarginLayoutParams) layoutParams2).height = ((ViewGroup.MarginLayoutParams) layoutParams3).height;
                    ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin;
                }
                e.f2571n = b.b(125, bitmap);
                e.f2568k = b.a(bitmap, b.a.f2977a);
                e.f2569l = b.a(bitmap, b.a.b);
                e.f2570m = b.a(bitmap, b.a.f2978c);
                e.f2564g.setImageDrawable(new ClipDrawable(new BitmapDrawable(e.f2564g.getResources(), e.f2568k), 8388693, 2));
                e.f2565h.setImageDrawable(new ClipDrawable(new BitmapDrawable(e.f2565h.getResources(), e.f2569l), 8388693, 2));
                e.f2566i.setImageDrawable(new ClipDrawable(new BitmapDrawable(e.f2566i.getResources(), e.f2570m), 8388693, 2));
                e.f2563f.setImageBitmap(e.f2571n);
                e.e.setImageDrawable(new ClipDrawable(new BitmapDrawable(e.e.getResources(), bitmap), 8388693, 2));
                if (C3294f.t()) {
                    ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) e.f2574q.getLayoutParams();
                    ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = e.f2574q.getResources().getDimensionPixelSize(R.dimen.d9y);
                    e.f2574q.setLayoutParams(layoutParams4);
                    ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) e.f2561a.getLayoutParams())).bottomMargin = e.f2561a.getResources().getDimensionPixelSize(R.dimen.d9z);
                }
            }
            e.d.setVisibility(0);
            e.f2563f.setVisibility(0);
            ViewGroup viewGroup = (ViewGroup) imageView.getParent();
            F1.B b = new F1.B(e, imageView, viewGroup);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "alpha", 1.0f, 0.5f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewGroup, "scaleX", 1.0f, 0.8f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewGroup, "scaleY", 1.0f, 0.8f);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroup, "alpha", 0.5f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(viewGroup, "scaleX", 0.8f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(viewGroup, "scaleY", 0.8f, 1.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            e.b = animatorSet;
            animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
            e.b.play(objectAnimatorOfFloat4).with(objectAnimatorOfFloat5).with(objectAnimatorOfFloat6).after(objectAnimatorOfFloat);
            e.b.setDuration(1500L);
            e.b.start();
            e.b.addListener(b);
        }
    }

    public final void Zc(boolean z4) {
        Log.d(this.TAG, O.b("interceptBackEvent: ", z4), new Object[0]);
        this.f13189g = z4;
    }

    @Override // com.android.camera.fragment.BaseFragment
    public final Optional<BaseModule> getBaseModule() {
        return Optional.empty();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 176;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ed2;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentPolaroidReview";
    }

    @Override // V3.InterfaceC1069f0
    public final void hide() {
        Log.d(this.TAG, "hide", new Object[0]);
        Optional.ofNullable(getActivity()).filter(new g(this, 0)).ifPresent(new H0(this, 3));
    }

    @Override // V3.InterfaceC1069f0
    public final void i0(Bitmap bitmap) {
        throw new UnsupportedOperationException("#setResultBitmap(Bitmap) not supported");
    }

    public final void ie() {
        rf();
        boolean z4 = p.f21552j;
        ImagePrinterManger.f13154a.getClass();
        O1 printRunnable = this.f13200r;
        kotlin.jvm.internal.l.f(printRunnable, "printRunnable");
        A aE = ImagePrinterManger.e();
        String str = aE.f2540h.f2641c;
        x xVar = aE.f2538f;
        if (str == null || !Xb.t.i(str)) {
            xVar.f2642f = true;
        } else {
            if (aE.e.e) {
                return;
            }
            xVar.f2642f = false;
            String str2 = aE.f2540h.f2641c;
            kotlin.jvm.internal.l.c(str2);
            C0833f.b(ImagePrinterManger.f13157g, ImagePrinterManger.f13158h, new q(printRunnable, str2, null), 2);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f13187c = view.findViewById(R.id.btn_back);
        this.d = (ImageView) view.findViewById(R.id.result_image);
        this.e = view.findViewById(R.id.result_image_bg);
        this.b = (ImageView) view.findViewById(R.id.print_edit);
        ImageView imageView = (ImageView) view.findViewById(R.id.print_btn);
        this.f13186a = imageView;
        imageView.setOnClickListener(this);
        this.f13187c.setOnClickListener(this);
        this.b.setOnClickListener(this);
        A a10 = (A) a.d().a(A.class);
        this.f13190h = a10;
        a10.f2548p.f2632c = h.K();
        Context context = getContext();
        A a11 = this.f13190h;
        u uVar = new u();
        uVar.f2638f = context;
        uVar.f2639g = a11;
        uVar.d = context.getResources().getDimensionPixelSize(R.dimen.d9k);
        uVar.e = context.getResources().getDimensionPixelSize(R.dimen.d9j);
        uVar.f2636a = context.getResources().getDimensionPixelSize(R.dimen.d9l);
        uVar.b = context.getResources().getDimensionPixelSize(R.dimen.d9h);
        uVar.f2637c = context.getResources().getDimensionPixelSize(R.dimen.d9g);
        this.f13195m = uVar;
        this.f13196n = new E();
        A a12 = this.f13190h;
        C0868g c0868g = new C0868g();
        c0868g.f2605a = a12;
        c0868g.b = uVar;
        this.f13198p = c0868g;
        view.setClickable(true);
        e.b(R.drawable.polaroid_print_btn, this.f13186a);
    }

    @Override // androidx.fragment.app.Fragment, V3.InterfaceC1069f0
    public final boolean isShowing() {
        View view = getView();
        return (view == null || view.getVisibility() == 4) ? false : true;
    }

    @UiThread
    public final void ke(Bitmap bitmap) {
        if (!isAdded() || bitmap == null) {
            return;
        }
        Log.d(this.TAG, "setResultBitmap: final false", new Object[0]);
        if (TextUtils.equals(this.f13190h.f2547o.b, SessionDescription.SUPPORTED_SDP_VERSION)) {
            this.d.setImageBitmap(bitmap);
            this.e.setBackground(null);
        } else {
            if (this.f13190h.f2549q.d) {
                Log.d(this.TAG, "setResultBitmap: for black bg .", new Object[0]);
                this.e.setBackground(AppCompatResources.getDrawable(getContext(), R.drawable.bg_polaroid_review_black_view_background));
            }
            Glide.with(this).load(bitmap).apply((BaseRequestOptions<?>) new RequestOptions().transform(new RoundedCorners(getResources().getDimensionPixelSize(R.dimen.d8o)))).placeholder(new BitmapDrawable(getResources(), bitmap)).dontAnimate().thumbnail(0.1f).into(this.d);
        }
        this.d.setVisibility(0);
        this.d.setClickable(true);
        this.d.setAccessibilityDelegate(new k());
    }

    public final void mf() {
        E e = this.f13196n;
        if (e != null) {
            AnimatorSet animatorSet = e.b;
            if (animatorSet != null && animatorSet.isRunning()) {
                e.b.cancel();
                e.b.end();
            }
            if (e.f2574q != null) {
                e.h();
                e.e();
                e.i(false);
            }
            if (e.f2582y != null) {
                e.d(101);
                e.d(105);
                e.d(106);
                e.d(102);
                e.d(103);
                e.d(104);
                e.f2582y.removeCallbacks(null);
            }
            l lVar = e.f2560D;
            if (lVar != null) {
                lVar.j();
            }
        }
    }

    @Override // V3.Y
    public final boolean onBackEvent(int i10) {
        if (!canProvide() || !isShowing() || isHidden()) {
            return false;
        }
        FragmentPolaroidEdit fragmentPolaroidEdit = this.f13194l;
        if (fragmentPolaroidEdit != null && fragmentPolaroidEdit.isVisible()) {
            FragmentPolaroidEdit fragmentPolaroidEdit2 = this.f13194l;
            if (i10 == 1) {
                fragmentPolaroidEdit2.zh();
            } else {
                fragmentPolaroidEdit2.getClass();
            }
            return true;
        }
        if (this.f13189g || this.f13190h.f2538f.f2642f) {
            String str = s.f2630a;
            Application application = Global.getApplication();
            b4.b(application, application.getResources().getDimensionPixelSize(R.dimen.c17), application.getResources().getString(R.string.grh));
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        hide();
        Y.a aVar = Y.a.f10219f;
        int i11 = this.mCurrentMode;
        aVar.getClass();
        Y.a.n(i11, false, false, false, false);
        Log.d(this.TAG, "onBackEvent: ", new Object[0]);
        return true;
    }

    @Override // android.view.View.OnClickListener
    @SuppressLint({"NonConstantResourceId"})
    public final void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_back) {
            onBackEvent(1);
            i iVar = new i();
            iVar.f3746a = "key_common";
            Ib.g gVar = new Ib.g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.c("attr_close", "attr_value");
            iVar.d();
            return;
        }
        if (id2 == R.id.print_btn) {
            AnimatorSet animatorSet = this.f13196n.b;
            if (animatorSet == null || !animatorSet.isRunning()) {
                C1439d.f().v();
                ie();
                G4.a.a("attr_preview", "click", "print");
                return;
            }
            return;
        }
        if (id2 != R.id.print_edit) {
            throw new IllegalStateException("Unexpected value: " + view.getId());
        }
        if (C3294f.t()) {
            b4.f(getContext(), getString(R.string.g4h), false, 0, 0, true);
            return;
        }
        AnimatorSet animatorSet2 = this.f13196n.b;
        if (animatorSet2 == null || !animatorSet2.isRunning()) {
            this.f13186a.setVisibility(8);
            this.b.setVisibility(8);
            this.f13187c.setVisibility(8);
            if (this.f13194l == null) {
                this.f13194l = new FragmentPolaroidEdit();
            }
            FragmentPolaroidEdit fragmentPolaroidEdit = this.f13194l;
            fragmentPolaroidEdit.d = new m(this, 0);
            if (!fragmentPolaroidEdit.isAdded()) {
                FragmentManager childFragmentManager = getChildFragmentManager();
                FragmentPolaroidEdit fragmentPolaroidEdit2 = this.f13194l;
                Xb.u.b(childFragmentManager, R.id.polaroid_edit_root, fragmentPolaroidEdit2, fragmentPolaroidEdit2.getFragmentTag());
            }
            G4.a.a("attr_preview", "click", "edit");
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        ImagePrinterManger.f13154a.getClass();
        ImagePrinterManger.f13161k = this;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f13190h.f2539g.d = false;
        ImagePrinterManger.f13154a.getClass();
        ImagePrinterManger.f13161k = null;
        hide();
        Log.d("ImagePrinterManger", "stopLoopStatus", new Object[0]);
        CompletableFuture<Bitmap> completableFuture = this.f13197o;
        if (completableFuture != null && !completableFuture.isCancelled()) {
            this.f13197o.cancel(true);
        }
        E e = this.f13196n;
        if (e != null) {
            e.f2560D = null;
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        ImagePrinterManger.f13154a.getClass();
        FragmentPolaroidReview fragmentPolaroidReview = ImagePrinterManger.f13161k;
        if (fragmentPolaroidReview != null) {
            fragmentPolaroidReview.f13192j = false;
        }
        A a10 = this.f13190h;
        a10.b = false;
        a10.f2552t.a(this).observeOn(AndroidSchedulers.mainThread()).subscribe(new f(this, 0));
        this.d.getViewTreeObserver().addOnGlobalLayoutListener(new G1.i(this));
        this.f13186a.getViewTreeObserver().addOnGlobalLayoutListener(new G1.j(this));
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        ((S3.g) fVar).a(J0.class, this);
        registerBackStack(this);
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public final void rf() {
        C0868g c0868g = this.f13198p;
        A a10 = this.f13190h;
        u uVar = this.f13195m;
        c0868g.getClass();
        Bitmap targetBitmap = C0868g.b(a10, uVar, true);
        String str = s.f2630a;
        kotlin.jvm.internal.l.f(targetBitmap, "targetBitmap");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Log.d("InstantPhotoUtil", "cacheTargetBitmap: save bitmap E", new Object[0]);
        String str2 = s.f2630a;
        if (!Xb.t.h(str2)) {
            Xb.t.j(str2);
        }
        String str3 = str2 + System.currentTimeMillis() + FUMediaConstants.IMAGE_FORMAT_JPG;
        Log.d("InstantPhotoUtil", "cacheTargetBitmap: " + str3 + "、 bitmap size：" + targetBitmap.getWidth(), new Object[0]);
        ve.e eVar = new ve.e(0);
        Size size = s.b;
        ve.e eVar2 = (ve.e) C3508a.l(eVar, size.getWidth(), size.getHeight(), 0, 0, 0, 28);
        eVar2.o(C3508a.l(new c(targetBitmap, 0, "", 1.0f), -2, -2, 48, 0, 0, 24));
        Bitmap bitmapJ = C3508a.j(eVar2, null, ColorSpace.get(ColorSpace.Named.DISPLAY_P3), 0, 0, 29);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(str3);
            try {
                double dJ = Ti.b.j(bitmapJ.getByteCount(), D.b);
                int i10 = 98;
                for (int i11 = 3; i11 > 0; i11--) {
                    bitmapJ.compress(Bitmap.CompressFormat.JPEG, i10, fileOutputStream);
                    Log.d("InstantPhotoUtil", "cacheTargetBitmap: bitmap size: " + bitmapJ.getByteCount(), new Object[0]);
                    Log.d("InstantPhotoUtil", "cacheTargetBitmap: file size: " + s.b(str3) + "KB", new Object[0]);
                    if (s.b(str3) < 900.0d) {
                        break;
                    }
                    i10 -= 2;
                }
                Log.d("InstantPhotoUtil", String.format("cacheTargetBitmap file info: { size: %sKB, bitmap size: %sMB, path: %s", Arrays.copyOf(new Object[]{Double.valueOf(s.b(str3)), Double.valueOf(dJ), str3}, 3)), new Object[0]);
                fileOutputStream.flush();
                bitmapJ.recycle();
                We.s sVar = We.s.f9920a;
                J.b(fileOutputStream, null);
            } finally {
            }
        } catch (Exception e) {
            Log.e("InstantPhotoUtil", N2.g("cacheTargetBitmap: save bitmap failed", e.getMessage()), new Object[0]);
        }
        Log.d("InstantPhotoUtil", V1.A.c(System.currentTimeMillis() - jCurrentTimeMillis, "cacheTargetBitmap: save bitmap X. cost: "), new Object[0]);
        this.f13190h.f2540h.f2641c = str3;
    }

    public final void sf(float f10, int i10) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.e.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.d.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = (int) (getResources().getDimensionPixelSize(R.dimen.d9f) * f10);
        ((ViewGroup.MarginLayoutParams) layoutParams).height = (int) (getResources().getDimensionPixelSize(R.dimen.d9d) * f10);
        ((ViewGroup.MarginLayoutParams) layoutParams2).width = (int) (getResources().getDimensionPixelSize(R.dimen.d9k) * f10);
        ((ViewGroup.MarginLayoutParams) layoutParams2).height = (int) (getResources().getDimensionPixelSize(R.dimen.d9j) * f10);
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = i10;
        this.e.setLayoutParams(layoutParams);
        this.d.setLayoutParams(layoutParams2);
    }

    @Override // V3.InterfaceC1069f0
    public final void show() {
        Log.d(this.TAG, "show", new Object[0]);
        if (C0628t2.f402f.d) {
            changeCaptureViewViewAccessibility(false);
            this.d.sendAccessibilityEvent(128);
        }
        View view = getView();
        if (view == null || view.getVisibility() == 0) {
            return;
        }
        view.setVisibility(0);
        if (j.I()) {
            B.impl().ifPresent(new C0690h1(this, 1));
        }
        Optional.empty().ifPresent(new G(19));
    }

    public final void ud() {
        if (this.f13190h.f2538f.f2642f && isShowing()) {
            ie();
        }
        this.f13186a.setEnabled(true);
        this.b.setEnabled(true);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((S3.g) fVar).b(J0.class, this);
        unRegisterBackStack(this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(final View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        k3.k kVarM = E0.m(getActivity(), C1156a.c(228).getModeUI(), -1);
        Log.d(this.TAG, "updateView: " + kVarM, new Object[0]);
        switch (kVarM.ordinal()) {
            case 8:
            case 9:
                break;
            case 10:
            case 11:
                final boolean z4 = kVarM == k3.k.f23211l;
                this.f13191i = 2;
                final int iIntValue = ((Integer) Optional.ofNullable(getActivity()).map(new H(4)).map(new C0630u(2)).map(new C0635v(1)).orElse(0)).intValue();
                Optional.ofNullable(getActivity()).ifPresent(new Consumer() { // from class: G1.h
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        boolean z7 = z4;
                        View view2 = view;
                        int i10 = iIntValue;
                        if (z7) {
                            view2.setPadding(0, 0, i10, 0);
                        } else {
                            view2.setPadding(i10, 0, 0, 0);
                        }
                    }
                });
                sf(0.7f, (int) getResources().getDimension(R.dimen.d_3));
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.f13186a.getLayoutParams();
                ((ViewGroup.MarginLayoutParams) layoutParams).width = (int) getResources().getDimension(R.dimen.d9s);
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = (int) getResources().getDimension(R.dimen.d9m);
                ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = ((int) getResources().getDimension(R.dimen.d9p)) - iIntValue;
                this.f13186a.setLayoutParams(layoutParams);
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.b.getLayoutParams();
                ((ViewGroup.MarginLayoutParams) layoutParams2).width = (int) getResources().getDimension(R.dimen.d8j);
                ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = (int) getResources().getDimension(R.dimen.d9m);
                ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = ((int) getResources().getDimension(R.dimen.d8n)) - iIntValue;
                this.b.setLayoutParams(layoutParams2);
                this.f13187c.setVisibility(8);
                break;
            default:
                this.f13191i = 0;
                Pair<Integer, Float> pairAc = Ac(0);
                sf(((Float) pairAc.second).floatValue(), ((Integer) pairAc.first).intValue());
                break;
        }
    }
}
