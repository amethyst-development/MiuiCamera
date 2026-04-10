package com.android.camera.fragment.beauty;

import A3.C0680f;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.annotation.NonNull;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera2.compat.theme.custom.mm.beauty.MakeupSingleCheckAdapterMM;
import java.util.ArrayList;
import v4.C3483a;

/* JADX INFO: loaded from: classes2.dex */
public final class O extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TsBeautyParamsFragment f13657a;

    public O(TsBeautyParamsFragment tsBeautyParamsFragment) {
        this.f13657a = tsBeautyParamsFragment;
    }

    @Override // android.text.style.ClickableSpan
    @JacocoIgnore(ignore = false, key = "isSupportMakeups2", type = 2)
    public final void onClick(@NonNull View view) {
        TsBeautyParamsFragment tsBeautyParamsFragment = this.f13657a;
        K5.a aVar = tsBeautyParamsFragment.f13686c0;
        if (aVar != null) {
            aVar.cancel();
        }
        ArrayList arrayList = tsBeautyParamsFragment.f13609p;
        if (arrayList != null && arrayList.size() > 0) {
            arrayList.stream().forEach(new C0680f(29));
            tsBeautyParamsFragment.f13606m.setSelectedPosition(tsBeautyParamsFragment.f13611r);
            MakeupSingleCheckAdapterMM makeupSingleCheckAdapterMM = tsBeautyParamsFragment.f13606m;
            if (makeupSingleCheckAdapterMM != null) {
                makeupSingleCheckAdapterMM.notifyDataSetChanged();
            }
        }
        X3.e eVarA = X3.e.a();
        if (eVarA != null) {
            if (tsBeautyParamsFragment.Qi()) {
                C3483a.c(((BaseFragment) tsBeautyParamsFragment).mCurrentMode, "attr_portrait_star_close_confirm", "beauty_tab");
                eVarA.cb("19");
            } else {
                C3483a.c(((BaseFragment) tsBeautyParamsFragment).mCurrentMode, "attr_makeup_close_confirm", "beauty_tab");
                eVarA.cb("FrontMakeupsCapture");
            }
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    @JacocoIgnore(ignore = false, key = "isSupportMakeups2", type = 2)
    public final void updateDrawState(@NonNull TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
    }
}
