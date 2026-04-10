package com.android.camera.fragment;

import a8.C1166a;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.android.camera.ui.AdaptiveTextView;
import j6.C2797b;
import java.util.List;
import java.util.Locale;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public final class r implements O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AdaptiveTextView f14548a;

    @Override // com.android.camera.fragment.O
    public final AdaptiveTextView a() {
        return this.f14548a;
    }

    @Override // com.android.camera.fragment.O
    public final void b(List list, boolean z4) throws C1166a {
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            Log.w("EffectNameTextStyle", "updateName fail, data list is null", new Object[0]);
            return;
        }
        AdaptiveTextView adaptiveTextView = this.f14548a;
        if (adaptiveTextView == null) {
            Log.w("EffectNameTextStyle", "updateName fail, text view is null", new Object[0]);
            return;
        }
        if (!z4) {
            f((com.android.camera.data.data.d) list.get(0));
            return;
        }
        com.android.camera.data.data.b bVar = ((com.android.camera.data.data.d) list.get(0)).f12792a;
        kotlin.jvm.internal.l.d(bVar, "null cannot be cast to non-null type com.android.camera.data.data.CloudDataItem");
        a8.e eVarA = Z7.a.a(adaptiveTextView);
        String mStringResUrl = bVar.b;
        kotlin.jvm.internal.l.e(mStringResUrl, "mStringResUrl");
        a8.d dVarA = eVarA.a(mStringResUrl);
        String mDisplayNameId = bVar.d;
        kotlin.jvm.internal.l.e(mDisplayNameId, "mDisplayNameId");
        dVarA.e = mDisplayNameId;
        String mDisplayNameStr = bVar.f12785g;
        kotlin.jvm.internal.l.e(mDisplayNameStr, "mDisplayNameStr");
        dVarA.d = mDisplayNameStr;
        Locale locale = Locale.getDefault();
        kotlin.jvm.internal.l.e(locale, "getDefault(...)");
        dVarA.f10776c = locale;
        dVarA.a(adaptiveTextView);
    }

    @Override // com.android.camera.fragment.O
    public final void c(int i10, boolean z4, boolean z7) {
        if (this.f14548a == null) {
            return;
        }
        d(i10, z4);
        e(z7);
    }

    @Override // com.android.camera.fragment.O
    public final void d(int i10, boolean z4) {
        AdaptiveTextView adaptiveTextView = this.f14548a;
        if (adaptiveTextView == null) {
            return;
        }
        if (C3290b.Y()) {
            adaptiveTextView.setVisibility(8);
        } else if (C2797b.d("bo")) {
            adaptiveTextView.setLineSpacing(1.0f, 1.2f);
            adaptiveTextView.setTextSize(0, adaptiveTextView.getResources().getDimensionPixelSize(R.dimen.ddn));
        }
        adaptiveTextView.setTextColor(i10);
        if (z4) {
            adaptiveTextView.setShadowLayer(0.0f, 0.0f, 0.0f, ContextCompat.getColor(adaptiveTextView.getContext(), R.color.alpha24_black));
        } else {
            adaptiveTextView.setShadowLayer(adaptiveTextView.getResources().getFloat(R.dimen.ddx), 0.0f, 0.0f, ContextCompat.getColor(adaptiveTextView.getContext(), R.color.alpha70_black));
        }
    }

    @Override // com.android.camera.fragment.O
    public final void e(boolean z4) {
        AdaptiveTextView adaptiveTextView = this.f14548a;
        if (adaptiveTextView != null) {
            if (adaptiveTextView.getTag() != null) {
                Object tag = adaptiveTextView.getTag();
                kotlin.jvm.internal.l.d(tag, "null cannot be cast to non-null type kotlin.Boolean");
                if (!(((Boolean) tag).booleanValue() ^ z4)) {
                    return;
                }
            }
            adaptiveTextView.setTag(Boolean.valueOf(z4));
            adaptiveTextView.setEllipsize(z4 ? TextUtils.TruncateAt.MARQUEE : TextUtils.TruncateAt.END);
        }
    }

    @Override // com.android.camera.fragment.O
    public final void f(com.android.camera.data.data.d data) {
        kotlin.jvm.internal.l.f(data, "data");
        AdaptiveTextView adaptiveTextView = this.f14548a;
        if (adaptiveTextView != null) {
            if (data.f12799k == -1) {
                adaptiveTextView.setCustomText("");
            } else if (C2797b.d("bo")) {
                adaptiveTextView.setCustomText(adaptiveTextView.getResources().getString(data.f12799k));
            } else {
                adaptiveTextView.setText(adaptiveTextView.getResources().getString(data.f12799k));
            }
        }
    }
}
