package com.android.camera.fragment.beauty;

import A3.C0734v0;
import Xb.C1116f;
import android.annotation.SuppressLint;
import android.content.Context;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.widget.TextView;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.beauty.MakeupSingleCheckAdapterMM;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import s0.C3294f;
import v4.C3483a;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ToastUsage"})
public class TsBeautyParamsFragment extends BeautyJsonParamsFragment {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final String[] f13685d0 = {"pref_beautify_whiten_ratio_key", "pref_beautify_solid_ratio_key", "pref_beautify_makeup_ratio_key"};

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public K5.a f13686c0;

    @Override // com.android.camera.fragment.beauty.BeautyJsonParamsFragment
    @JacocoForceIgnore
    public String Bi() {
        return "5";
    }

    @Override // com.android.camera.fragment.beauty.BeautyJsonParamsFragment
    public final void Di() {
        List<com.android.camera.data.data.w> list = this.f13608o;
        this.f13615w = (list == null || list.isEmpty() || !"pref_beautify_skin_smooth_ratio_key".equals(this.f13608o.get(0).f12825c)) ? -1 : 3;
        this.f13616x = 1;
    }

    @Override // com.android.camera.fragment.beauty.BeautyJsonParamsFragment, com.android.camera.fragment.beauty.InterfaceC1498q
    @JacocoForceIgnore
    public final String G3() {
        return "5";
    }

    @Override // com.android.camera.fragment.beauty.BeautyJsonParamsFragment
    public final void Ii() {
        int i10;
        if (Arrays.asList(B.f13531p).contains(((b0.P) Z.a.a().v(b0.P.class)).getComponentValue(this.mCurrentMode))) {
            Context context = getContext();
            if (Qi()) {
                C3483a.c(this.mCurrentMode, "attr_portrait_star_close_show", null);
                i10 = R.string.g55;
            } else {
                C3483a.c(this.mCurrentMode, "attr_makeup_close_show", null);
                i10 = R.string.f3b;
            }
            String string = context.getString(i10);
            K5.a aVar = this.f13686c0;
            if (aVar != null) {
                aVar.show();
                return;
            }
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.bc3);
            if (C3294f.v()) {
                dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.bc2);
            }
            final Spanned spannedFromHtml = Html.fromHtml(string);
            URLSpan[] uRLSpanArr = (URLSpan[]) spannedFromHtml.getSpans(0, string.length(), URLSpan.class);
            K5.a aVar2 = new K5.a(getContext(), getActivity() != null ? C1116f.n(getActivity().getIntent()) : false);
            this.f13686c0 = aVar2;
            aVar2.setDuration(1);
            this.f13686c0.setText(spannedFromHtml);
            TextView textView = this.f13686c0.b;
            final SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannedFromHtml);
            final AtomicInteger atomicInteger = new AtomicInteger();
            final AtomicInteger atomicInteger2 = new AtomicInteger();
            Arrays.stream(uRLSpanArr).forEach(new Consumer() { // from class: com.android.camera.fragment.beauty.N
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    URLSpan uRLSpan = (URLSpan) obj;
                    spannableStringBuilder.removeSpan(uRLSpan);
                    Spanned spanned = spannedFromHtml;
                    atomicInteger.set(spanned.getSpanStart(uRLSpan));
                    atomicInteger2.set(spanned.getSpanEnd(uRLSpan));
                }
            });
            spannableStringBuilder.setSpan(new O(this), atomicInteger.get(), atomicInteger2.get(), 33);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            textView.setText(spannableStringBuilder);
            this.f13686c0.setGravity(80, 0, dimensionPixelSize);
            this.f13686c0.show();
        }
    }

    @Override // com.android.camera.fragment.beauty.BeautyJsonParamsFragment, com.android.camera.fragment.beauty.InterfaceC1498q
    @JacocoIgnore(ignore = false, key = "isSupportMakeups2", type = 2)
    public final boolean L2() {
        return false;
    }

    public final boolean Qi() {
        return !TextUtils.equals(SessionDescription.SUPPORTED_SDP_VERSION, ((b0.P) Z.a.a().v(b0.P.class)).getComponentValue(this.mCurrentMode));
    }

    @Override // com.android.camera.fragment.beauty.BeautyJsonParamsFragment, com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.BasePanelFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        K5.a aVar = this.f13686c0;
        if (aVar != null) {
            aVar.cancel();
            this.f13686c0 = null;
        }
    }

    @Override // com.android.camera.fragment.beauty.BeautyJsonParamsFragment, com.android.camera.fragment.beauty.InterfaceC1498q
    @JacocoIgnore(ignore = false, key = "isSupportMakeups2", type = 2)
    public final void v4(int i10, boolean z4) {
        List<com.android.camera.data.data.w> list = this.f13608o;
        if (list == null || list.size() <= 0) {
            Log.e("TsBeautyParamsFragmentMM", "handleMutex fail, item is not available!", new Object[0]);
            return;
        }
        list.stream().forEach(new C0734v0(z4, 4));
        if (Arrays.asList(f13685d0).contains(list.get(this.f13610q).f12825c)) {
            int i11 = this.f13612s;
            this.f13611r = i11;
            this.f13610q = 0;
            this.f13606m.setSelectedPosition(i11);
            this.f13601Y.scrollToPosition(this.f13611r);
        }
        MakeupSingleCheckAdapterMM makeupSingleCheckAdapterMM = this.f13606m;
        if (makeupSingleCheckAdapterMM != null) {
            makeupSingleCheckAdapterMM.notifyDataSetChanged();
        }
    }

    @Override // com.android.camera.fragment.beauty.BeautyJsonParamsFragment, com.android.camera.fragment.beauty.InterfaceC1498q
    @JacocoIgnore(ignore = false, key = "isSupportMakeups2", type = 2)
    public final String[] x2() {
        return new String[]{"FrontMakeupsCapture"};
    }
}
