package com.android.camera.fragment.beauty;

import A3.C0731u0;
import Xb.C1116f;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.android.camera.R;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import s0.C3294f;
import v4.C3483a;

/* JADX INFO: loaded from: classes2.dex */
public class TemplateMakeups2Fragment extends BaseTemplateFragment {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public K5.a f13673W;

    public static void Hi(TemplateMakeups2Fragment templateMakeups2Fragment, View view) {
        templateMakeups2Fragment.getClass();
        if ((view.getTag() instanceof com.android.camera.data.data.w) && ((com.android.camera.data.data.w) view.getTag()).f12827g) {
            String string = templateMakeups2Fragment.getContext().getString(R.string.g55);
            K5.a aVar = templateMakeups2Fragment.f13673W;
            if (aVar != null) {
                aVar.show();
                return;
            }
            int dimensionPixelSize = templateMakeups2Fragment.getResources().getDimensionPixelSize(R.dimen.bc3);
            if (C3294f.v()) {
                dimensionPixelSize = templateMakeups2Fragment.getResources().getDimensionPixelSize(R.dimen.bc2);
            }
            final Spanned spannedFromHtml = Html.fromHtml(string);
            URLSpan[] uRLSpanArr = (URLSpan[]) spannedFromHtml.getSpans(0, string.length(), URLSpan.class);
            K5.a aVar2 = new K5.a(templateMakeups2Fragment.getContext(), templateMakeups2Fragment.getActivity() != null ? C1116f.n(templateMakeups2Fragment.getActivity().getIntent()) : false);
            templateMakeups2Fragment.f13673W = aVar2;
            aVar2.setDuration(1);
            templateMakeups2Fragment.f13673W.setText(spannedFromHtml);
            TextView textView = templateMakeups2Fragment.f13673W.b;
            final SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannedFromHtml);
            final AtomicInteger atomicInteger = new AtomicInteger();
            final AtomicInteger atomicInteger2 = new AtomicInteger();
            Arrays.stream(uRLSpanArr).forEach(new Consumer() { // from class: com.android.camera.fragment.beauty.I
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    URLSpan uRLSpan = (URLSpan) obj;
                    spannableStringBuilder.removeSpan(uRLSpan);
                    Spanned spanned = spannedFromHtml;
                    atomicInteger.set(spanned.getSpanStart(uRLSpan));
                    atomicInteger2.set(spanned.getSpanEnd(uRLSpan));
                }
            });
            spannableStringBuilder.setSpan(new J(templateMakeups2Fragment), atomicInteger.get(), atomicInteger2.get(), 33);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            textView.setText(spannableStringBuilder);
            templateMakeups2Fragment.f13673W.setGravity(80, 0, dimensionPixelSize);
            templateMakeups2Fragment.f13673W.show();
            C3483a.c(templateMakeups2Fragment.mCurrentMode, "attr_portrait_star_close_show", null);
        }
    }

    public static /* synthetic */ void Ii(TemplateMakeups2Fragment templateMakeups2Fragment, com.android.camera.data.data.w wVar) {
        Log.d(templateMakeups2Fragment.TAG, "restoreBeautyMutexItem:" + wVar.f12825c, new Object[0]);
        wVar.f12827g = false;
    }

    @Override // com.android.camera.fragment.beauty.BaseTemplateFragment
    public final BaseImageTextAdapter.a Bi() {
        return new I2.q(this);
    }

    @Override // com.android.camera.fragment.beauty.BaseTemplateFragment
    public final void Ei(int i10) {
        this.f13586x = "pref_beautify_makeups_none";
        com.android.camera.data.data.j.m0(i10, "pref_beautify_makeups_none");
    }

    @Override // com.android.camera.fragment.beauty.BaseTemplateFragment, com.android.camera.fragment.beauty.InterfaceC1498q
    public final String G3() {
        return "FrontMakeupsCapture";
    }

    @Override // com.android.camera.fragment.beauty.BaseTemplateFragment, com.android.camera.fragment.beauty.InterfaceC1498q
    public final void H4(int i10) {
        Fi(i10);
        F.b(false);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "TemplateMakeups2Fragment";
    }

    @Override // com.android.camera.fragment.beauty.BaseSlideViewPagerFragment, com.android.camera.fragment.BasePanelFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        K5.a aVar = this.f13673W;
        if (aVar != null) {
            aVar.cancel();
            this.f13673W = null;
        }
    }

    @Override // com.android.camera.fragment.beauty.BaseTemplateFragment
    @JacocoIgnore(ignore = false, key = "isSupportPortraitStar", type = 2)
    public final void ti() {
        boolean z4 = !TextUtils.equals(SessionDescription.SUPPORTED_SDP_VERSION, ((b0.P) Z.a.a().v(b0.P.class)).getComponentValue(this.mCurrentMode));
        List<com.android.camera.data.data.w> list = this.f13582s;
        if (list != null) {
            list.forEach(new C0731u0(z4, 3));
        }
    }

    @Override // com.android.camera.fragment.beauty.BaseTemplateFragment
    public final String ui() {
        return com.android.camera.data.data.j.p(this.mCurrentMode);
    }

    @Override // com.android.camera.fragment.beauty.BaseTemplateFragment
    public final String wi() {
        return "pref_beautify_makeups_none";
    }

    @Override // com.android.camera.fragment.beauty.BaseTemplateFragment, com.android.camera.fragment.beauty.InterfaceC1498q
    public final String[] x2() {
        return new String[]{"5", "FrontTextureCapture", "FrontClassicalCapture", "FrontCapture", "FrontPortrait", "15", "7", "19"};
    }

    @Override // com.android.camera.fragment.beauty.BaseTemplateFragment
    public final String yi() {
        return "FrontMakeupsCapture";
    }

    @Override // com.android.camera.fragment.beauty.BaseTemplateFragment
    public final String zi() {
        String str = this.f13587y;
        return str == null ? "sub_makeup" : str;
    }
}
