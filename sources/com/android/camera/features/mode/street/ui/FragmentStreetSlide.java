package com.android.camera.features.mode.street.ui;

import A.C0558f1;
import A.C0563g1;
import A.Q;
import S3.f;
import S3.g;
import V3.B;
import V3.C;
import V3.H;
import V3.W0;
import V3.c1;
import V3.j1;
import X.h;
import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import b0.C1289b0;
import b0.E0;
import com.android.camera.R;
import com.android.camera.data.data.c;
import com.android.camera.data.data.o;
import com.android.camera.fragment.BasePanelFragment;
import com.android.camera.module.L;
import com.android.camera.ui.AbstractC1571c;
import com.android.camera.ui.CombineSlideView;
import com.android.camera.ui.J;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import f0.u0;
import i2.InterfaceC2753i;
import io.reactivex.Completable;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import s0.C3290b;
import s0.C3294f;
import s5.C3316a;
import s5.d;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentStreetSlide extends BasePanelFragment implements W0, AbstractC1571c.e, InterfaceC2753i, View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CombineSlideView f13248a;
    public J b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f13249c;
    public String d = String.valueOf(1000);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Cf(final String str, boolean z4) {
        String str2;
        this.f13249c.setComponentValue(this.mCurrentMode, str);
        final E0 e02 = (E0) Z.a.a().v(E0.class);
        int iHashCode = str.hashCode();
        if (iHashCode == 53) {
            str2 = "5";
        } else {
            if (iHashCode != 47608) {
                switch (iHashCode) {
                    case 48:
                        if (!str.equals(SessionDescription.SUPPORTED_SDP_VERSION)) {
                            this.f13248a.setContentDescription(getString(R.string.gee));
                            e02.setComponentValue(this.mCurrentMode, String.valueOf(10));
                            if (z4) {
                                this.f13248a.k(this.b.mapValueToPosition(this.f13249c.getComponentValue(this.mCurrentMode)), false);
                            }
                            this.f13248a.h(1, false);
                        } else {
                            this.f13248a.setContentDescription(getString(R.string.gec));
                            e02.setComponentValue(this.mCurrentMode, String.valueOf(1000));
                            if (z4) {
                                this.f13248a.k(-2.0f, false);
                            }
                            this.f13248a.h(1, true);
                        }
                        break;
                    case 49:
                        str2 = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
                        break;
                    case 50:
                        str2 = ExifInterface.GPS_MEASUREMENT_2D;
                        break;
                    case 51:
                        str2 = ExifInterface.GPS_MEASUREMENT_3D;
                        break;
                }
                B.impl().ifPresent(new Consumer() { // from class: O1.y
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        String str3 = this.f5963a.d;
                        ((V3.B) obj).Qf(e02, str, str3);
                    }
                });
                this.d = e02.getComponentValue(this.mCurrentMode);
            }
            str2 = "0.6";
        }
        str.equals(str2);
        this.f13248a.setContentDescription(getString(R.string.gee));
        e02.setComponentValue(this.mCurrentMode, String.valueOf(10));
        if (z4) {
        }
        this.f13248a.h(1, false);
        B.impl().ifPresent(new Consumer() { // from class: O1.y
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                String str3 = this.f5963a.d;
                ((V3.B) obj).Qf(e02, str, str3);
            }
        });
        this.d = e02.getComponentValue(this.mCurrentMode);
    }

    @Override // V3.W0
    public final void Jf(String str, boolean z4) {
        c1.impl().isPresent();
    }

    @Override // V3.W0
    public final void Ng(boolean z4) {
        String componentValue = this.f13249c.getComponentValue(this.mCurrentMode);
        boolean zEquals = componentValue.equals(SessionDescription.SUPPORTED_SDP_VERSION);
        this.f13248a.h(1, zEquals);
        this.f13248a.setContentDescription(zEquals ? getString(R.string.gec) : getString(R.string.gee));
        this.f13248a.k(zEquals ? -2.0f : this.b.mapValueToPosition(componentValue), false);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final void configFragmentData(T.b bVar) {
        super.configFragmentData(bVar);
        bVar.a(2, new int[0]);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 208;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ede;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentStreetSlide";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f13249c = (c) Z.a.a().v(C1289b0.class);
        this.f13248a = (CombineSlideView) view.findViewById(R.id.street_slide_view);
        J depthSeekbarAdapter = MiThemeCompat.getImpl().getOperationSeekbar().getDepthSeekbarAdapter(requireContext(), (C1289b0) Z.a.a().v(C1289b0.class), this.mCurrentMode, this);
        this.b = depthSeekbarAdapter;
        d dVar = new d();
        dVar.f28267a = null;
        dVar.b = R.string.glw;
        dVar.f28268c = null;
        dVar.d = -1;
        dVar.f28269f = null;
        dVar.e = 0;
        depthSeekbarAdapter.initDataList(dVar, null, null);
        int i10 = this.mCurrentMode != 229 ? R.drawable.bg_street_ring_item_selected : R.drawable.bg_equip_street_auto;
        CombineSlideView combineSlideView = this.f13248a;
        J j10 = this.b;
        C3316a.C0399a c0399a = new C3316a.C0399a(1);
        c0399a.e = true;
        c0399a.f28250f = true;
        c0399a.f28249c = R.string.g9l;
        c0399a.f28251g = true;
        c0399a.f28256l = i10;
        o.x();
        c0399a.f28253i = MiThemeCompat.getImpl().getOperationSeekbar().getSeekbarAutoButtonGravity();
        c0399a.f28259o = getResources().getDimensionPixelSize(R.dimen.dk1);
        c0399a.f28255k = MiThemeCompat.getImpl().getOperationSeekbar().getSeekbarAutoSelectButtonId();
        c0399a.f28254j = MiThemeCompat.getImpl().getOperationSeekbar().getSeekbarButtonId(1);
        c0399a.f28252h = this.mCurrentMode != 229 ? getDegree() : 0;
        c0399a.f28248a = this;
        c0399a.f28258n = new Q(2);
        combineSlideView.b(j10, -2.0f, new C3316a(c0399a));
        this.f13248a.setListener(this);
    }

    @Override // V3.W0
    public final void og() {
        this.f13248a.h(1, true);
        this.f13248a.k(-2.0f, false);
        Cf(SessionDescription.SUPPORTED_SDP_VERSION, false);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str = !((C3316a) view.getTag()).f28238f ? SessionDescription.SUPPORTED_SDP_VERSION : this.f13249c.getItems().get(this.b.getRealCount() / 2).f12804p;
        G4.a.e("attr_focus_distance", str.equals(SessionDescription.SUPPORTED_SDP_VERSION) ? TtmlNode.TEXT_EMPHASIS_AUTO : str, "click", "none");
        this.f13249c.setComponentValue(this.mCurrentMode, str);
        Ng(true);
        Cf(str, false);
    }

    @Override // V3.W0
    public final void onCustomWheelScroll(c cVar, boolean z4) {
        J drawAdapter;
        CombineSlideView combineSlideView = this.f13248a;
        if (combineSlideView == null || (drawAdapter = combineSlideView.getDrawAdapter()) == null) {
            return;
        }
        drawAdapter.onCustomWheelScroll(z4);
        Ng(true);
    }

    @Override // com.android.camera.fragment.BaseFragment
    /* JADX INFO: renamed from: onExclusionCallback */
    public final void lambda$exclusiveRequest$1(boolean z4) {
        H.impl().ifPresent(new C0558f1(25));
        if (z4) {
            C.impl().ifPresent(new C0563g1(23));
        }
    }

    @Override // i2.InterfaceC2753i
    public final void onManuallyDataChanged(String str, int i10) {
        Cf(str, false);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void onShot(h hVar) {
        super.onShot(hVar);
        Objects.requireNonNull(hVar);
        if (hVar == h.f9972a) {
            unloadFragment();
        }
    }

    @Override // com.android.camera.ui.AbstractC1571c.e
    public final void onTouchUpState(int i10) {
        G4.a.e("attr_focus_distance", this.f13249c.getComponentValue(this.mCurrentMode), "slide", "none");
    }

    @Override // i2.InterfaceC2753i
    public final void onZoomItemSlideOn(int i10, boolean z4, int i11) {
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, @Nullable List<Completable> list, int i11) {
        int i12 = this.mCurrentMode;
        super.provideAnimateElement(i10, list, i11);
        if (L.m(this.mCurrentMode) && i12 == this.mCurrentMode) {
            this.d = ((E0) Z.a.a().v(E0.class)).getComponentValue(this.mCurrentMode);
        } else {
            onBackEvent(5);
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        CombineSlideView combineSlideView;
        super.provideRotateItem(list, i10);
        if (this.mCurrentMode == 229 || (combineSlideView = this.f13248a) == null || combineSlideView.a(i10).size() <= 0) {
            return;
        }
        list.addAll(this.f13248a.a(i10));
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void register(f fVar) {
        super.register(fVar);
        ((g) fVar).a(W0.class, this);
    }

    @Override // V3.W0
    public final void th() {
        this.f13249c.reset(this.mCurrentMode);
        this.f13248a.h(1, true);
        this.f13248a.k(-2.0f, false);
        Cf(this.f13249c.getComponentValue(this.mCurrentMode), true);
    }

    @Override // V3.W0
    public final void u4(String str) {
        Cf(str, true);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void unRegister(f fVar) {
        super.unRegister(fVar);
        ((g) fVar).b(W0.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @SuppressLint({"RtlHardcoded"})
    public final void updateView(View view, @Nullable Bundle bundle) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        if (this.mCurrentMode == 229) {
            view.setLayoutDirection(0);
            layoutParams.height = getResources().getDimensionPixelSize(R.dimen.dhr);
            Rect rectD = ((u0) Z.a.i().v(u0.class)).b.d();
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.bs1) + (layoutParams.height / 2) + rectD.left;
            int iHeight = rectD.height();
            layoutParams.width = iHeight;
            layoutParams.leftMargin = dimensionPixelSize - (iHeight / 2);
            layoutParams.bottomMargin = (C3294f.f28100f - rectD.centerY()) - (layoutParams.height / 2);
            layoutParams.gravity = 83;
            view.setLayoutParams(layoutParams);
            view.setRotation(90.0f);
        } else {
            layoutParams.height = getResources().getDimensionPixelSize(R.dimen.dhr);
            layoutParams.bottomMargin = C3290b.i() - layoutParams.height;
            layoutParams.width = C3290b.l();
            view.setLayoutParams(layoutParams);
        }
        this.f13248a.setLayoutType(AbstractC1571c.b.f16843a);
        Optional<j1> optionalImpl = j1.impl();
        if (optionalImpl.isPresent() && optionalImpl.get().isShowing()) {
            return;
        }
        Ng(true);
    }
}
