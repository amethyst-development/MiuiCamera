package com.android.camera.fragment.fastmotion;

import A.C0563g1;
import A.M;
import A.P;
import A.W;
import A.r;
import V3.C;
import V3.InterfaceC1084n;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b0.A0;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.data.data.c;
import com.android.camera.features.mode.capture.A;
import com.android.camera.fragment.BaseViewPagerFragment;
import com.android.camera.fragment.fastmotion.FragmentFastMotion;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.ui.AbstractC1571c;
import com.android.camera.ui.CombineSlideView;
import com.android.camera.ui.J;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import f0.C2295H;
import f0.C2297J;
import i2.InterfaceC2752h;
import j6.C2797b;
import java.util.List;
import s0.C3290b;
import s0.C3294f;
import s5.C3316a;
import s5.d;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentFastMotionExtra extends BaseViewPagerFragment implements InterfaceC2752h, View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f14154a;
    public FragmentFastMotion b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CombineSlideView f14155c;

    public interface a {
    }

    public final String Cf(String str) {
        str.getClass();
        switch (str) {
            case "120":
            case "300":
            case "500":
            case "1000":
                return getResources().getString(R.string.g8v);
            case "2000":
            case "3000":
                return getResources().getString(R.string.g8x);
            case "4000":
            case "5000":
                return getResources().getString(R.string.g8t);
            case "10000":
            case "15000":
            case "20000":
                return getResources().getString(R.string.g8w);
            case "30000":
            case "60000":
                return getResources().getString(R.string.g8u);
            default:
                return "";
        }
    }

    public final void Eg(c cVar, int i10, FragmentFastMotion fragmentFastMotion) {
        this.f14154a = cVar;
        this.mCurrentMode = i10;
        this.b = fragmentFastMotion;
    }

    public final String Yf() {
        String componentValue = ((C2297J) Z.a.i().v(C2297J.class)).getComponentValue(169);
        String componentValue2 = ((C2295H) Z.a.i().v(C2295H.class)).getComponentValue(169);
        if (SessionDescription.SUPPORTED_SDP_VERSION.equals(componentValue2)) {
            return getString(R.string.fks);
        }
        double d = (((Double.parseDouble(componentValue2) * 60.0d) / (Double.parseDouble(componentValue) / 1000.0d)) / 30.0d) / 60.0d;
        int i10 = (int) d;
        int i11 = (int) ((((d - ((double) i10)) * 60.0d) * 10.0d) / 10.0d);
        return d >= 1.0d ? i11 == 0 ? getString(R.string.fku, getResources().getQuantityString(R.plurals.ep0, i10, Integer.valueOf(i10))) : getString(R.string.fkt, getResources().getQuantityString(R.plurals.ep0, i10, Integer.valueOf(i10)), getResources().getQuantityString(R.plurals.ep1, i11, Integer.valueOf(i11))) : i11 <= 0 ? getString(R.string.fku, getResources().getQuantityString(R.plurals.ep1, 1, 1)) : getString(R.string.fku, getResources().getQuantityString(R.plurals.ep1, i11, Integer.valueOf(i11)));
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.eak;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentFastMotionExtra";
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public final View getSeekbarView() {
        return this.f14155c;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f14155c = (CombineSlideView) view.findViewById(R.id.manually_extra_combineslideview);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        if (isEnableClick()) {
            C3316a c3316a = (C3316a) view.getTag();
            String componentValue = this.f14154a.getComponentValue(this.mCurrentMode);
            J drawAdapter = this.f14155c.getDrawAdapter();
            if (c3316a.f28238f) {
                str = (String) drawAdapter.mapPositionToValue(drawAdapter.getRealCount() / 2);
                this.f14155c.k(drawAdapter.mapValueToPosition(str), true);
            } else {
                this.f14155c.k(-2.0f, true);
                str = SessionDescription.SUPPORTED_SDP_VERSION;
            }
            String str2 = str;
            this.f14154a.setComponentValue(this.mCurrentMode, str2);
            onManuallyDataChanged(this.f14154a, componentValue, str2, false, this.mCurrentMode, 1);
        }
    }

    @Override // com.android.camera.fragment.BaseFragment
    /* JADX INFO: renamed from: onExclusionCallback */
    public final void lambda$exclusiveRequest$1(boolean z4) {
        if (z4) {
            C.impl().ifPresent(new C0563g1(23));
        }
    }

    @Override // i2.InterfaceC2752h
    public final void onManuallyDataChanged(c cVar, String str, String str2, boolean z4, int i10, int i11) {
        int i12 = 27;
        if (isEnableClick() && i10 == this.mCurrentMode) {
            boolean zB = C2797b.b();
            int displayTitleString = cVar.getDisplayTitleString();
            if (displayTitleString > 0) {
                LogU.i(this.TAG, Global.getApplication().getString(displayTitleString) + " onManuallyDataChanged: newValue=" + str2 + ", isCustomValue=" + z4);
            }
            if (displayTitleString != R.string.g8o) {
                boolean z7 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                if (c3593b.q0() || c3593b.r0()) {
                    boolean z10 = C2797b.b() && ("4000".equals(str2) || "5000".equals(str2));
                    String valueDisplayStringNotFromResource = cVar.getValueDisplayStringNotFromResource(this.mCurrentMode);
                    String strCf = Cf(str2);
                    String strYf = Yf();
                    FragmentFastMotion fragmentFastMotion = this.b;
                    if (fragmentFastMotion != null) {
                        InterfaceC1084n.impl().ifPresent(new r(i12));
                        fragmentFastMotion.b.setVisibility(0);
                        FragmentFastMotion.a aVar = fragmentFastMotion.f14152m;
                        aVar.removeMessages(1);
                        aVar.sendEmptyMessageDelayed(1, 1000L);
                        fragmentFastMotion.yh();
                        fragmentFastMotion.f14143a = P.f(new StringBuilder(), valueDisplayStringNotFromResource, strCf, strYf);
                        if (zB) {
                            fragmentFastMotion.d.setVisibility(0);
                            fragmentFastMotion.d.a(strCf, "", strYf, z10, false);
                            fragmentFastMotion.e.setVisibility(8);
                            fragmentFastMotion.f14145f.setVisibility(8);
                        } else if (TextUtils.isEmpty(strYf)) {
                            fragmentFastMotion.f14143a = androidx.concurrent.futures.a.g(valueDisplayStringNotFromResource, strCf);
                            fragmentFastMotion.d.setVisibility(8);
                            fragmentFastMotion.e.setVisibility(0);
                            fragmentFastMotion.f14145f.setVisibility(8);
                            fragmentFastMotion.e.setText(strCf);
                        } else {
                            fragmentFastMotion.d.setVisibility(8);
                            fragmentFastMotion.e.setVisibility(0);
                            fragmentFastMotion.f14145f.setVisibility(0);
                            fragmentFastMotion.e.setText(strCf);
                            fragmentFastMotion.f14145f.setText(strYf);
                        }
                        aVar.removeMessages(2);
                        aVar.sendEmptyMessageDelayed(2, 500L);
                    }
                } else {
                    String valueDisplayStringNotFromResource2 = cVar.getValueDisplayStringNotFromResource(this.mCurrentMode);
                    String strCf2 = Cf(str2);
                    FragmentFastMotion fragmentFastMotion2 = this.b;
                    if (fragmentFastMotion2 != null) {
                        InterfaceC1084n.impl().ifPresent(new r(i12));
                        fragmentFastMotion2.b.setVisibility(0);
                        FragmentFastMotion.a aVar2 = fragmentFastMotion2.f14152m;
                        aVar2.removeMessages(1);
                        aVar2.sendEmptyMessageDelayed(1, 1000L);
                        fragmentFastMotion2.yh();
                        fragmentFastMotion2.f14143a = P.f(new StringBuilder(), valueDisplayStringNotFromResource2, strCf2, null);
                        if (TextUtils.isEmpty(null)) {
                            fragmentFastMotion2.f14143a = androidx.concurrent.futures.a.g(valueDisplayStringNotFromResource2, strCf2);
                            fragmentFastMotion2.d.setVisibility(8);
                            fragmentFastMotion2.e.setVisibility(0);
                            fragmentFastMotion2.f14145f.setVisibility(8);
                            fragmentFastMotion2.e.setText(strCf2);
                        } else {
                            fragmentFastMotion2.d.setVisibility(8);
                            fragmentFastMotion2.e.setVisibility(0);
                            fragmentFastMotion2.f14145f.setVisibility(0);
                            fragmentFastMotion2.e.setText(strCf2);
                            fragmentFastMotion2.f14145f.setText((CharSequence) null);
                        }
                        aVar2.removeMessages(2);
                        aVar2.sendEmptyMessageDelayed(2, 500L);
                    }
                }
                if (c3593b.r0()) {
                    A0 a02 = (A0) Z.a.a().v(A0.class);
                    double d = (Long.parseLong(a02.getComponentValue(169)) / 1000) / 1000.0d;
                    double d10 = Double.parseDouble(str2);
                    if (d10 < d) {
                        a02.reset(169);
                        ((Camera) getActivity()).Si().f18266i.getUserEventMgr().updatePreferenceInWorkThread(16);
                        Log.d(this.TAG, "speedValue " + d10 + " etValue " + d, new Object[0]);
                    }
                }
                ((Camera) getActivity()).Si().f18266i.getUserEventMgr().updatePreferenceInWorkThread(103);
                return;
            }
            this.f14155c.h(6, SessionDescription.SUPPORTED_SDP_VERSION.equals(str2));
            String componentValue = ((C2297J) Z.a.i().v(C2297J.class)).getComponentValue(169);
            boolean z11 = C3593b.f29847h;
            C3593b c3593b2 = C3593b.C0436b.f29857a;
            if (c3593b2.q0() || c3593b2.r0()) {
                boolean z12 = C2797b.b() && ("4000".equals(componentValue) || "5000".equals(componentValue));
                String string = SessionDescription.SUPPORTED_SDP_VERSION.equals(str2) ? getString(R.string.g8q) : getResources().getQuantityString(R.plurals.ep7, Integer.parseInt(str2), str2);
                String strCf3 = Cf(componentValue);
                String strYf2 = Yf();
                FragmentFastMotion fragmentFastMotion3 = this.b;
                if (fragmentFastMotion3 != null) {
                    InterfaceC1084n.impl().ifPresent(new r(i12));
                    fragmentFastMotion3.b.setVisibility(0);
                    FragmentFastMotion.a aVar3 = fragmentFastMotion3.f14152m;
                    aVar3.removeMessages(1);
                    aVar3.sendEmptyMessageDelayed(1, 1000L);
                    fragmentFastMotion3.yh();
                    fragmentFastMotion3.f14143a = P.f(new StringBuilder(), string, strCf3, strYf2);
                    if (zB) {
                        fragmentFastMotion3.d.setVisibility(0);
                        fragmentFastMotion3.d.a(strCf3, "", strYf2, z12, false);
                        fragmentFastMotion3.e.setVisibility(8);
                        fragmentFastMotion3.f14145f.setVisibility(8);
                    } else if (TextUtils.isEmpty(strYf2)) {
                        fragmentFastMotion3.f14143a = androidx.concurrent.futures.a.g(string, strCf3);
                        fragmentFastMotion3.d.setVisibility(8);
                        fragmentFastMotion3.e.setVisibility(0);
                        fragmentFastMotion3.f14145f.setVisibility(8);
                        fragmentFastMotion3.e.setText(strCf3);
                    } else {
                        fragmentFastMotion3.d.setVisibility(8);
                        fragmentFastMotion3.e.setVisibility(0);
                        fragmentFastMotion3.f14145f.setVisibility(0);
                        fragmentFastMotion3.e.setText(strCf3);
                        fragmentFastMotion3.f14145f.setText(strYf2);
                    }
                    aVar3.removeMessages(2);
                    aVar3.sendEmptyMessageDelayed(2, 500L);
                    return;
                }
                return;
            }
            if (C2797b.b() || SessionDescription.SUPPORTED_SDP_VERSION.equals(str2)) {
                String string2 = SessionDescription.SUPPORTED_SDP_VERSION.equals(str2) ? getString(R.string.g8q) : getResources().getQuantityString(R.plurals.ep7, Integer.parseInt(str2), str2);
                FragmentFastMotion fragmentFastMotion4 = this.b;
                if (fragmentFastMotion4 != null) {
                    InterfaceC1084n.impl().ifPresent(new r(i12));
                    fragmentFastMotion4.b.setVisibility(0);
                    FragmentFastMotion.a aVar4 = fragmentFastMotion4.f14152m;
                    aVar4.removeMessages(1);
                    aVar4.sendEmptyMessageDelayed(1, 1000L);
                    fragmentFastMotion4.yh();
                    fragmentFastMotion4.f14143a = W.h(new StringBuilder(), string2, "null");
                    if (TextUtils.isEmpty(null)) {
                        fragmentFastMotion4.f14143a = androidx.concurrent.futures.a.g(string2, "");
                        fragmentFastMotion4.d.setVisibility(8);
                        fragmentFastMotion4.e.setVisibility(0);
                        fragmentFastMotion4.f14145f.setVisibility(8);
                        fragmentFastMotion4.e.setText("");
                    } else {
                        fragmentFastMotion4.d.setVisibility(8);
                        fragmentFastMotion4.e.setVisibility(0);
                        fragmentFastMotion4.f14145f.setVisibility(0);
                        fragmentFastMotion4.e.setText("");
                        fragmentFastMotion4.f14145f.setText((CharSequence) null);
                    }
                    aVar4.removeMessages(2);
                    aVar4.sendEmptyMessageDelayed(2, 500L);
                    return;
                }
                return;
            }
            String quantityString = getResources().getQuantityString(R.plurals.ep7, 10, "");
            FragmentFastMotion fragmentFastMotion5 = this.b;
            if (fragmentFastMotion5 != null) {
                InterfaceC1084n.impl().ifPresent(new r(i12));
                fragmentFastMotion5.b.setVisibility(0);
                FragmentFastMotion.a aVar5 = fragmentFastMotion5.f14152m;
                aVar5.removeMessages(1);
                aVar5.sendEmptyMessageDelayed(1, 1000L);
                fragmentFastMotion5.yh();
                fragmentFastMotion5.f14143a = P.f(new StringBuilder(), str2, quantityString, null);
                if (TextUtils.isEmpty(null)) {
                    fragmentFastMotion5.f14143a = androidx.concurrent.futures.a.g(str2, quantityString);
                    fragmentFastMotion5.d.setVisibility(8);
                    fragmentFastMotion5.e.setVisibility(0);
                    fragmentFastMotion5.f14145f.setVisibility(8);
                    fragmentFastMotion5.e.setText(quantityString);
                } else {
                    fragmentFastMotion5.d.setVisibility(8);
                    fragmentFastMotion5.e.setVisibility(0);
                    fragmentFastMotion5.f14145f.setVisibility(0);
                    fragmentFastMotion5.e.setText(quantityString);
                    fragmentFastMotion5.f14145f.setText((CharSequence) null);
                }
                aVar5.removeMessages(2);
                aVar5.sendEmptyMessageDelayed(2, 500L);
            }
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        CombineSlideView combineSlideView = this.f14155c;
        if (combineSlideView != null) {
            list.addAll(combineSlideView.a(i10));
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        c cVar = this.f14154a;
        if (cVar != null) {
            this.f14155c.setContentDescription(getString(cVar.getContentDescriptionString()));
            J extraHorizontalSeekbarAdapter = MiThemeCompat.getImpl().getOperationSeekbar().getExtraHorizontalSeekbarAdapter(requireContext(), cVar, this.mCurrentMode, this);
            if (cVar.getDisplayTitleString() == R.string.g8s) {
                this.f14155c.b(extraHorizontalSeekbarAdapter, extraHorizontalSeekbarAdapter.mapValueToPosition(cVar.getComponentValue(this.mCurrentMode)), new C3316a[0]);
                return;
            }
            d dVar = new d();
            dVar.f28267a = null;
            dVar.b = R.string.glv;
            dVar.f28268c = null;
            dVar.d = -1;
            dVar.f28269f = null;
            dVar.e = 0;
            extraHorizontalSeekbarAdapter.initDataList(dVar, null, null);
            boolean z4 = cVar.getComponentValue(this.mCurrentMode) == SessionDescription.SUPPORTED_SDP_VERSION;
            CombineSlideView combineSlideView = this.f14155c;
            float fMapValueToPosition = z4 ? -2.0f : extraHorizontalSeekbarAdapter.mapValueToPosition(cVar.getComponentValue(this.mCurrentMode));
            C3316a.C0399a c0399a = new C3316a.C0399a(6);
            c0399a.f28250f = z4;
            c0399a.e = true;
            c0399a.f28256l = A.a();
            c0399a.f28251g = true;
            c0399a.f28259o = getResources().getDimensionPixelSize(R.dimen.dk1);
            c0399a.f28253i = 1;
            c0399a.f28254j = MiThemeCompat.getImpl().getOperationSeekbar().getSeekbarButtonId(6);
            c0399a.f28249c = R.string.g8r;
            c0399a.f28252h = getDegree();
            c0399a.f28248a = this;
            c0399a.f28258n = new M(6);
            combineSlideView.b(extraHorizontalSeekbarAdapter, fMapValueToPosition, new C3316a(c0399a));
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Pad(View view, @Nullable Bundle bundle) {
        this.f14155c.setLayoutType(AbstractC1571c.b.b);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14155c.getLayoutParams();
        layoutParams.height = C3294f.f28100f / 2;
        if (C3294f.f28108n) {
            layoutParams.leftMargin = C3290b.p(0).top - getResources().getDimensionPixelSize(R.dimen.d4c);
        } else {
            layoutParams.leftMargin = C3290b.p(0).left - getResources().getDimensionPixelSize(R.dimen.d4c);
        }
    }
}
