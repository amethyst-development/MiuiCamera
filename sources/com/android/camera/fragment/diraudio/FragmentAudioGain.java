package com.android.camera.fragment.diraudio;

import A.C0624s3;
import A.P0;
import A.W1;
import A3.C0680f;
import C3.C;
import Ib.i;
import S3.g;
import T.b;
import V1.C1056g;
import V3.B;
import V3.InterfaceC1093s;
import V3.c1;
import V3.j1;
import X.h;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b0.C1298g;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.fragment.BasePanelFragment;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.LogU;
import com.android.camera.ui.AbstractC1571c;
import com.android.camera.ui.J;
import com.android.camera.ui.K;
import com.android.camera.ui.ZoomViewMM;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import i2.InterfaceC2753i;
import io.reactivex.Completable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.Consumer;
import r5.c;
import s0.C3290b;
import s0.C3294f;
import s5.d;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentAudioGain extends BasePanelFragment implements InterfaceC2753i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f14045a;
    public K b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f14046c;
    public LinearLayout d;
    public J e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C1298g f14047f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f14048g = new a(Looper.getMainLooper());

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message.what == 1) {
                FragmentAudioGain.this.f14048g.removeMessages(1);
            }
        }
    }

    public static /* synthetic */ void Cf(FragmentAudioGain fragmentAudioGain, c1 c1Var) {
        fragmentAudioGain.getClass();
        c1Var.clearZoomAlertStatus();
        c1Var.alertUpdateValue(0, 0, null);
        if (fragmentAudioGain.mCurrentMode == 164) {
            c1Var.setMishotTopRightVisibility(true);
        }
    }

    public final void Eg() {
        C1298g c1298g = (C1298g) Z.a.a().v(C1298g.class);
        this.f14047f = c1298g;
        c1298g.getClass();
        J extraSliderAudioAdapter = MiThemeCompat.getImpl().getOperationSeekbar().getExtraSliderAudioAdapter(getContext(), this.f14047f.getComponentValue(this.mCurrentMode), this);
        this.e = extraSliderAudioAdapter;
        d dVar = new d();
        dVar.f28267a = null;
        dVar.b = 0;
        dVar.f28268c = null;
        dVar.d = 2;
        dVar.f28269f = null;
        dVar.e = 5;
        this.f14047f.getClass();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 <= 100; i10++) {
            arrayList.add(String.valueOf(i10 - 50));
        }
        extraSliderAudioAdapter.initDataList(dVar, arrayList, SessionDescription.SUPPORTED_SDP_VERSION);
        this.b.a(this.e, getDegree());
        this.d.setImportantForAccessibility(2);
        this.b.setContentDescription(getString(R.string.g56));
        Float.valueOf(this.f14047f.getComponentValue(this.mCurrentMode));
        this.b.d(Math.round(this.e.mapValueToPosition(r0)), false);
    }

    public void Yf(int i10) {
        if ((i10 & 256) == 256) {
            return;
        }
        onBackEvent(4);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final void configFragmentData(b bVar) {
        super.configFragmentData(bVar);
        bVar.a(4, new int[0]);
        bVar.a(6, new int[0]);
        bVar.a(2, new int[0]);
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public int getBottomMenuInfo() {
        return 3811;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public int getB() {
        return 193;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.edv;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentAudioGain";
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public final View getSeekbarView() {
        return this.f14046c;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public void initView(@NonNull View view) {
        super.initView(view);
        this.f14045a = view;
        this.d = (LinearLayout) view.findViewById(R.id.audio_gain_slider_view_parent);
        K seekbarDecoration = MiThemeCompat.getImpl().getOperationSeekbar().getSeekbarDecoration(getContext());
        this.b = seekbarDecoration;
        ZoomViewMM zoomViewMMG = seekbarDecoration.g();
        this.f14046c = zoomViewMMG;
        this.d.addView(zoomViewMMG, -1, getResources().getDimensionPixelSize(R.dimen.dhr));
        this.f14048g.removeMessages(1);
        showSlideMaskView(true);
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public boolean isOnlySlideBar() {
        return !(this instanceof FragmentDirectionAudio);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment
    public void notifyLayoutChange() {
        super.notifyLayoutChange();
        showSlideMaskView(true);
    }

    @Override // com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.f14048g.removeMessages(1);
        showSlideMaskView(false);
    }

    @Override // com.android.camera.fragment.BaseFragment
    /* JADX INFO: renamed from: onExclusionCallback */
    public final void lambda$exclusiveRequest$1(boolean z4) {
        super.lambda$exclusiveRequest$1(z4);
        if (!z4) {
            c1.impl().ifPresent(new W1(this, 6));
            B.impl().ifPresent(new P0(28));
        } else {
            if (this.mCurrentMode == 164) {
                j1.impl().filter(new C(3)).ifPresent(new C0680f(22));
                c1.impl().ifPresent(new Uc.b(3));
            }
            c1.impl().ifPresent(new Y1.d(0));
        }
    }

    @Override // i2.InterfaceC2753i
    public final void onManuallyDataChanged(String str, int i10) {
        if (!isEnableClick() || getIsInModeChanging()) {
            return;
        }
        LogU.i(this.TAG, "onManuallyDataChanged: zoomValue=" + str + ", action=" + i10);
        this.f14047f.setComponentValue(this.mCurrentMode, str);
        final float f10 = Float.parseFloat(str);
        int i11 = this.mCurrentMode;
        if (i11 == 180 || i11 == 164) {
            g.a.f8386a.d(InterfaceC1093s.class).ifPresent(new Consumer() { // from class: Y1.c
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ((InterfaceC1093s) obj).setGainValue(f10 + 50.0f);
                }
            });
        }
        i iVar = new i();
        iVar.f3746a = "key_common";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c(str, "attr_audio_gain_adjustment");
        iVar.b(new A4.a(1));
        iVar.d();
        a aVar = this.f14048g;
        aVar.removeMessages(1);
        aVar.sendEmptyMessageDelayed(1, 1000L);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void onShot(h hVar) {
        super.onShot(hVar);
        if (hVar == h.e) {
            onBackEvent(6);
        }
    }

    @Override // i2.InterfaceC2753i
    public final void onZoomItemSlideOn(int i10, boolean z4, int i11) {
        if (!isAdded() || Z3.a.h()) {
            return;
        }
        C0624s3.a().i(0.5f, 8);
        C1439d.f().b();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        Yf(i11);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        if (this.f14046c != null) {
            this.b.e(i10);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isSupportGalleryMode", type = 0)
    public final void updateLayout4GalleryMode(View view, @Nullable Bundle bundle) {
        updateView4Normal(view, bundle);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isSupportLaptopMode", type = 0)
    public void updateLayout4LaptopMode(View view, @Nullable Bundle bundle) {
        super.updateLayout4LaptopMode(view, bundle);
        c.b(this.f14045a);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14045a.getLayoutParams();
        FrameLayout.LayoutParams layoutParamsA = C1056g.a(getContext(), 8, C3294f.f28108n);
        layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.c1t) + layoutParamsA.bottomMargin + layoutParamsA.height;
        this.d.setOrientation(0);
        this.d.setGravity(1);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.d.getLayoutParams();
        layoutParams2.gravity = 81;
        layoutParams2.width = -1;
        layoutParams2.height = -2;
        layoutParams2.leftMargin = 0;
        this.b.c(AbstractC1571c.b.f16843a);
        ((LinearLayout.LayoutParams) this.f14046c.getLayoutParams()).height = getResources().getDimensionPixelSize(R.dimen.dhr);
        MiThemeCompat.getImpl().getOperationSeekbar().setSlideViewPadding(this.f14046c, getResources().getDimensionPixelSize(R.dimen.dht), 0, getResources().getDimensionPixelSize(R.dimen.dht), 0);
        Eg();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Flip(View view, @Nullable Bundle bundle, boolean z4) {
        super.updateView4Flip(view, bundle, z4);
        c.c(C3290b.z() - (z4 ? 0 : C3290b.w()), this.f14045a);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void updateView4Normal(View view, @Nullable Bundle bundle) {
        super.updateView4Normal(view, bundle);
        c.c(C3290b.z() - C3290b.w(), this.f14045a);
        this.d.setOrientation(0);
        this.d.setGravity(1);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
        layoutParams.gravity = 81;
        layoutParams.width = -1;
        layoutParams.height = -2;
        layoutParams.leftMargin = 0;
        this.b.c(AbstractC1571c.b.f16843a);
        ((LinearLayout.LayoutParams) this.f14046c.getLayoutParams()).height = getResources().getDimensionPixelSize(R.dimen.dhr);
        MiThemeCompat.getImpl().getOperationSeekbar().setSlideViewPadding(this.f14046c, getResources().getDimensionPixelSize(R.dimen.dht), 0, getResources().getDimensionPixelSize(R.dimen.dht), 0);
        Eg();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    @SuppressLint({"RtlHardcoded"})
    public void updateView4Pad(View view, @Nullable Bundle bundle) {
        super.updateView4Pad(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14045a.getLayoutParams();
        layoutParams.bottomMargin = 0;
        layoutParams.gravity = 19;
        this.d.setOrientation(1);
        this.d.setGravity(16);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.d.getLayoutParams();
        layoutParams2.gravity = 19;
        layoutParams2.width = getResources().getDimensionPixelSize(R.dimen.bcd);
        layoutParams2.height = getResources().getDimensionPixelSize(R.dimen.bcc);
        if (C3294f.f28108n) {
            layoutParams2.leftMargin = C3290b.p(4).left;
        } else {
            layoutParams2.leftMargin = C3290b.p(0).left;
        }
        this.b.c(AbstractC1571c.b.b);
        ((LinearLayout.LayoutParams) this.f14046c.getLayoutParams()).height = getResources().getDimensionPixelSize(R.dimen.bcc) - (getResources().getDimensionPixelSize(R.dimen.dih) * 2);
        MiThemeCompat.getImpl().getOperationSeekbar().setSlideViewPadding(this.f14046c, 0, getResources().getDimensionPixelSize(R.dimen.dih), 0, getResources().getDimensionPixelSize(R.dimen.dih));
        Eg();
    }
}
