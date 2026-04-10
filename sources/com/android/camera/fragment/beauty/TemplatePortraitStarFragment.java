package com.android.camera.fragment.beauty;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.android.camera.R;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import f0.d0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class TemplatePortraitStarFragment extends BaseTemplateFragment {
    @Override // com.android.camera.fragment.beauty.BaseTemplateFragment
    public final BaseImageTextAdapter.a Bi() {
        return new H1.d(this, 9);
    }

    @Override // com.android.camera.fragment.beauty.BaseBeautyFragment
    public final void Eg() {
        this.mCombineSlideView.i(1, false);
    }

    @Override // com.android.camera.fragment.beauty.BaseTemplateFragment
    public final void Ei(int i10) {
        this.f13586x = SessionDescription.SUPPORTED_SDP_VERSION;
        ((b0.P) Z.a.a().v(b0.P.class)).setComponentValue(i10, SessionDescription.SUPPORTED_SDP_VERSION);
    }

    @Override // com.android.camera.fragment.beauty.BaseTemplateFragment, com.android.camera.fragment.beauty.InterfaceC1498q
    public final String G3() {
        return "19";
    }

    @Override // com.android.camera.fragment.beauty.BaseTemplateFragment, com.android.camera.fragment.beauty.InterfaceC1498q
    public final void H4(int i10) {
        d0 d0Var = (d0) Z.a.i().v(d0.class);
        B b = new B("19", d0Var.f21800f0, d0Var, false);
        if (TextUtils.equals(SessionDescription.SUPPORTED_SDP_VERSION, ((b0.P) Z.a.a().v(b0.P.class)).getComponentValue(i10))) {
            return;
        }
        if (b.f13534h == null) {
            b.q();
        }
        b.r(b.f13534h);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "TemplatePortraitStarFragment";
    }

    @Override // com.android.camera.fragment.beauty.BaseTemplateFragment, com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.BaseViewPagerFragment
    public final void onViewCreatedAndVisibleToUser(boolean z4) {
        r rVar;
        super.onViewCreatedAndVisibleToUser(z4);
        if (isAdded()) {
            if (vi().isEmpty()) {
                Log.d(this.TAG, "updateBeautySubEffectLayout: subEffectUIs is NULL OR subEffectUIs isEmpty()", new Object[0]);
                return;
            }
            String str = this.f13586x;
            if (str == null) {
                str = SessionDescription.SUPPORTED_SDP_VERSION;
            }
            if (TextUtils.equals(str, "pref_beautify_makeups_none") || TextUtils.equals(str, SessionDescription.SUPPORTED_SDP_VERSION)) {
                Log.d(this.TAG, "updateBeautySubEffectLayout: beautyType is NONE", new Object[0]);
                return;
            }
            this.mCombineSlideView.i(1, true);
            if (z4 || (rVar = this.d) == null) {
                return;
            }
            rVar.l();
        }
    }

    @Override // com.android.camera.fragment.beauty.BaseTemplateFragment
    public final String ui() {
        return ((b0.P) Z.a.a().v(b0.P.class)).getComponentValue(this.mCurrentMode);
    }

    @Override // com.android.camera.fragment.beauty.BaseTemplateFragment
    public final ArrayList vi() {
        ArrayList arrayListVi = super.vi();
        H h10 = new H();
        h10.f13637a = "sub_filter";
        h10.b = R.drawable.ic_filter_input_mm;
        String str = this.f13586x;
        h10.f13638c = str != null ? TextUtils.equals(str, "sub_filter") : false;
        h10.d = R.string.f2x;
        arrayListVi.add(h10);
        return arrayListVi;
    }

    @Override // com.android.camera.fragment.beauty.BaseTemplateFragment
    public final String wi() {
        return SessionDescription.SUPPORTED_SDP_VERSION;
    }

    @Override // com.android.camera.fragment.beauty.BaseTemplateFragment, com.android.camera.fragment.beauty.InterfaceC1498q
    public final String[] x2() {
        return new String[]{"5", "FrontTextureCapture", "FrontClassicalCapture", "15", "7"};
    }

    @Override // com.android.camera.fragment.beauty.BaseTemplateFragment
    public final String yi() {
        return "19";
    }

    @Override // com.android.camera.fragment.beauty.BaseTemplateFragment
    public final String zi() {
        String str = this.f13587y;
        return str == null ? "sub_makeup" : str;
    }
}
