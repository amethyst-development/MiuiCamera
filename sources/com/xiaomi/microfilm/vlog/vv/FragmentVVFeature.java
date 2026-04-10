package com.xiaomi.microfilm.vlog.vv;

import A.C0644w3;
import A.O1;
import A.b4;
import A3.H2;
import S3.g;
import V3.E0;
import V3.Y;
import Xb.C1116f;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.data.observeable.VMFeature;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.LongExposureModule;
import com.android.camera.module.loader.base.StartControl;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import g6.C2634a;
import io.reactivex.Completable;
import java.text.NumberFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import miuix.appcompat.app.AlertDialog;
import r.C3203e;
import s0.C3290b;

/* JADX INFO: loaded from: classes6.dex */
public class FragmentVVFeature extends BaseFragment implements View.OnClickListener, Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinearLayout f18860a;
    public TextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LottieAnimationView f18861c;
    public String d;
    public VMFeature e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f18862f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AlertDialog f18863g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AlertDialog f18864h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f18865i;

    public class a implements DialogInterface.OnDismissListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        @JacocoForceIgnore
        public final void onDismiss(DialogInterface dialogInterface) {
            FragmentVVFeature.this.f18863g = null;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            FragmentVVFeature fragmentVVFeature = FragmentVVFeature.this;
            LogU.i(((BaseFragmentV2) fragmentVVFeature).TAG, "onClick showDownloadCancelDialog cancel");
            fragmentVVFeature.f18862f = null;
        }
    }

    public class c implements DialogInterface.OnDismissListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            FragmentVVFeature.this.f18864h = null;
        }
    }

    public static void wc(FragmentVVFeature fragmentVVFeature) {
        LogU.i(fragmentVVFeature.TAG, "onClick onDownloadAndInstallStart");
        String str = fragmentVVFeature.d;
        Log.d(fragmentVVFeature.TAG, "onDownloadStart", new Object[0]);
        fragmentVVFeature.f18862f = str;
    }

    public final void Gd() {
        if (this.f18864h != null) {
            return;
        }
        AlertDialog alertDialogG0 = E0.a().G0(this.f18862f, true, getActivity(), false, new b());
        this.f18864h = alertDialogG0;
        if (alertDialogG0 != null) {
            alertDialogG0.setOnDismissListener(new c());
        }
    }

    public final void Td() {
        this.f18861c.clearAnimation();
        this.f18861c.setAnimation(R.raw.resource_anim_loading_max_cv);
        this.f18861c.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.f18861c.loop(true);
        this.f18861c.addValueCallback(new C3203e("**"), m.p.f23986y, new H2(16));
        this.f18861c.playAnimation();
    }

    public final void Zc() {
        this.f18862f = null;
        Log.d(this.TAG, "initFeatureLayout: " + this.d, new Object[0]);
        this.b.setText(getString(R.string.gu6, ((e0.p) Z.a.f().v(e0.p.class)).k(VMFeature.getLocalModeByFeatureName(this.d), false)));
        this.f18861c.cancelAnimation();
        this.f18861c.clearAnimation();
        this.f18861c.setImageResource(R.drawable.ic_vector_download_max_cv_yellow);
        this.f18861c.setColorFilter(Y.a.d(com.android.camera.data.data.o.x(), true, new float[]{1.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f}));
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 16777208;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ee5;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentVVFeature";
    }

    public final void ie(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.gravity = 81;
        if (C3290b.P()) {
            layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.c25) + C3290b.i();
        } else if (C3290b.U()) {
            layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.d5j);
        } else {
            layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.dx_) + C3290b.i();
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        if (TextUtils.isEmpty(this.d)) {
            String featureNameByLocalMode = VMFeature.getFeatureNameByLocalMode(this.mCurrentMode);
            this.d = featureNameByLocalMode;
            if (TextUtils.isEmpty(featureNameByLocalMode)) {
                return;
            } else {
                this.f18865i = C3290b.i();
            }
        }
        register(g.a.f8386a);
        ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin = getResources().getDimensionPixelSize(R.dimen.dve) + this.f18865i;
        TextView textView = (TextView) view.findViewById(R.id.vv_feature_text);
        this.b = textView;
        C2634a.i(textView, textView.getTypeface(), LongExposureModule.NEXT_UPDATE_DELAY);
        this.b.setMaxWidth(getResources().getDimensionPixelSize(R.dimen.dvo));
        this.b.setSelected(true);
        this.b.setTextColor(getResources().getColor(R.color.zoom_button_text_color_cv));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
        marginLayoutParams.setMarginStart(getResources().getDimensionPixelSize(R.dimen.dvm));
        marginLayoutParams.setMarginEnd(getResources().getDimensionPixelSize(R.dimen.dvl));
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) ((FrameLayout) view.findViewById(R.id.vv_feature_image)).getLayoutParams();
        marginLayoutParams2.height = getResources().getDimensionPixelSize(R.dimen.dvj);
        marginLayoutParams2.width = getResources().getDimensionPixelSize(R.dimen.dvj);
        marginLayoutParams2.setMarginEnd(0);
        this.f18861c = (LottieAnimationView) view.findViewById(R.id.vv_feature_loading);
        ImageView imageView = (ImageView) view.findViewById(R.id.vv_feature_image_bg);
        ((ViewGroup.MarginLayoutParams) imageView.getLayoutParams()).setMargins(0, 0, 0, 0);
        Y.d dVar = Y.d.f10231c;
        Drawable drawable = getContext().getDrawable(R.drawable.bg_vv_feature_load);
        int iX = com.android.camera.data.data.o.x();
        dVar.getClass();
        imageView.setBackground(Y.d.b(drawable, iX));
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) this.f18861c.getLayoutParams();
        marginLayoutParams3.height = getResources().getDimensionPixelSize(R.dimen.dvj);
        marginLayoutParams3.width = getResources().getDimensionPixelSize(R.dimen.dvj);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.vv_feature_layout);
        this.f18860a = linearLayout;
        ie(linearLayout);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dvf);
        this.f18860a.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        this.f18860a.setBackgroundResource(R.drawable.bg_vv_feature_cv);
        this.f18860a.setOnClickListener(this);
        M.i.m(this.f18860a);
        if (this.e == null) {
            VMFeature vMFeature = (VMFeature) Z.a.d().a(VMFeature.class);
            this.e = vMFeature;
            vMFeature.startObservable(this, new G1.f(this, 3));
        }
    }

    @Override // V3.Y
    public final boolean onBackEvent(int i10) {
        if (i10 != 1 || TextUtils.isEmpty(this.f18862f)) {
            return false;
        }
        Gd();
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.getId() != R.id.vv_feature_layout) {
            return;
        }
        if (!TextUtils.isEmpty(this.f18862f)) {
            Gd();
            return;
        }
        E0 e0A = E0.a();
        if (this.e.getState().get(this.d) != null && 18 == this.e.getState().get(this.d).intValue()) {
            e0A.G0(this.d, false, getContext(), false, null);
            return;
        }
        LogU.i(this.TAG, "confirmDownload : " + this.d);
        AlertDialog alertDialogQe = e0A.Qe(this.d, getContext(), false, new O1(this, 29));
        this.f18863g = alertDialogQe;
        if (alertDialogQe != null) {
            alertDialogQe.setOnDismissListener(new a());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        LottieAnimationView lottieAnimationView = this.f18861c;
        if (lottieAnimationView != null) {
            lottieAnimationView.clearAnimation();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        AlertDialog alertDialog = this.f18863g;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.f18863g = null;
        }
        AlertDialog alertDialog2 = this.f18864h;
        if (alertDialog2 != null) {
            alertDialog2.dismiss();
            this.f18864h = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        if (C1116f.n(((C1116f) getCameraMainViewModel().f18262c.getValue()).f10117a)) {
            this.e.getState().clear();
        }
        unRegister(g.a.f8386a);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        String featureNameByLocalMode = VMFeature.getFeatureNameByLocalMode(this.mCurrentMode);
        animateViews(featureNameByLocalMode == null ? -1 : 1, list, this.f18860a);
        if (featureNameByLocalMode == null || featureNameByLocalMode.equals(this.d)) {
            return;
        }
        E0 e0A = E0.a();
        if (e0A == null || !e0A.e1(featureNameByLocalMode)) {
            this.f18862f = null;
            this.d = featureNameByLocalMode;
            ud(this.e.getState());
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        registerBackStack(this);
    }

    public final void ud(HashMap<String, Integer> map) {
        if (isAdded()) {
            if (this.f18862f == null) {
                Zc();
                Integer num = map.get(this.d);
                if (num != null) {
                    int scope = VMFeature.getScope(num.intValue());
                    if (scope == 16) {
                        if (num.intValue() != 18) {
                            return;
                        }
                        this.b.setText(R.string.fhd);
                        return;
                    } else {
                        if (scope != 4096) {
                            return;
                        }
                        String str = this.d;
                        Log.d(this.TAG, "onDownloadStart", new Object[0]);
                        this.f18862f = str;
                        int downloadingProgress = VMFeature.getDownloadingProgress(num.intValue());
                        Td();
                        this.b.setText(String.format(getString(R.string.gu4), NumberFormat.getPercentInstance().format(downloadingProgress / 100.0f)));
                        return;
                    }
                }
                return;
            }
            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key.equals(this.d)) {
                    int iIntValue = entry.getValue().intValue();
                    int scope2 = VMFeature.getScope(iIntValue);
                    if (scope2 == 16) {
                        Log.d(this.TAG, C0644w3.i("onStateChange: ", iIntValue), new Object[0]);
                        if (iIntValue == 18) {
                            Zc();
                            this.b.setText(R.string.fhd);
                        } else if (iIntValue == 19) {
                            Zc();
                        } else if (iIntValue == 22) {
                            this.b.setText(String.format(getString(R.string.gu4), NumberFormat.getPercentInstance().format(1L)));
                            this.b.postDelayed(new com.xiaomi.microfilm.vlog.vv.a(this), 800L);
                            this.f18861c.clearAnimation();
                            this.f18861c.setAnimation(R.raw.resource_anim_finish_max_cv);
                            this.f18861c.setScaleType(ImageView.ScaleType.CENTER_CROP);
                            this.f18861c.setProgress(1.0f);
                            this.f18861c.loop(false);
                            this.f18861c.addValueCallback(new C3203e("**"), m.p.f23986y, new H2(16));
                            this.f18861c.playAnimation();
                        } else if (iIntValue == 23) {
                            this.f18862f = null;
                            AlertDialog alertDialog = this.f18864h;
                            if (alertDialog != null) {
                                alertDialog.dismiss();
                                this.f18864h = null;
                            }
                            View view = getView();
                            if (getView() != null) {
                                view.setVisibility(8);
                            }
                            ((Camera) getContext()).ac(StartControl.create(this.mCurrentMode).setViewConfigType(2).setNeedBlurAnimation(true));
                        }
                    } else if (scope2 == 256) {
                        Log.d(this.TAG, C0644w3.i("onStateError: ", iIntValue), new Object[0]);
                        this.f18862f = null;
                        AlertDialog alertDialog2 = this.f18864h;
                        if (alertDialog2 != null) {
                            alertDialog2.dismiss();
                            this.f18864h = null;
                        }
                        b4.c(getContext(), R.string.fqc, false);
                        Zc();
                    } else if (scope2 == 4096) {
                        if (VMFeature.getDownloadingProgress(iIntValue) == 0 || this.f18862f == null) {
                            Log.d(this.TAG, "onDownloadStart", new Object[0]);
                            this.f18862f = key;
                            Td();
                        }
                        this.b.setText(String.format(getString(R.string.gu4), NumberFormat.getPercentInstance().format(r0 / 100.0f)));
                    }
                }
            }
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        unRegisterBackStack(this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        ie(view.findViewById(R.id.vv_feature_layout));
    }
}
