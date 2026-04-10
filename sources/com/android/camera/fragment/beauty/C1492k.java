package com.android.camera.fragment.beauty;

import A.N0;
import V3.InterfaceC1092r0;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.annotation.NonNull;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera2.compat.theme.custom.mm.beauty.MakeupSingleCheckAdapterMM;
import java.util.ArrayList;
import v4.C3483a;

/* JADX INFO: renamed from: com.android.camera.fragment.beauty.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1492k extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13699a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BeautyJsonParamsFragment f13700c;

    public C1492k(BeautyJsonParamsFragment beautyJsonParamsFragment, int i10, View view) {
        this.f13700c = beautyJsonParamsFragment;
        this.f13699a = i10;
        this.b = view;
    }

    @Override // android.text.style.ClickableSpan
    @JacocoIgnore(ignore = false, key = "isSupportMakeups2", type = 2)
    public final void onClick(@NonNull View view) {
        BeautyJsonParamsFragment beautyJsonParamsFragment = this.f13700c;
        K5.a aVar = beautyJsonParamsFragment.f13605l;
        if (aVar != null) {
            aVar.cancel();
        }
        int i10 = beautyJsonParamsFragment.f13611r;
        int i11 = this.f13699a;
        if (i10 != i11) {
            beautyJsonParamsFragment.f13614u = i10;
            beautyJsonParamsFragment.f13610q = i11 - beautyJsonParamsFragment.f13612s;
            beautyJsonParamsFragment.f13611r = i11;
        }
        ArrayList arrayList = beautyJsonParamsFragment.f13609p;
        if (arrayList != null && arrayList.size() > 0) {
            arrayList.stream().forEach(new N0(beautyJsonParamsFragment, 20));
            beautyJsonParamsFragment.f13606m.setSelectedPosition(beautyJsonParamsFragment.f13611r);
            MakeupSingleCheckAdapterMM makeupSingleCheckAdapterMM = beautyJsonParamsFragment.f13606m;
            if (makeupSingleCheckAdapterMM != null) {
                makeupSingleCheckAdapterMM.notifyDataSetChanged();
            }
        }
        View view2 = this.b;
        if (view2 != null) {
            beautyJsonParamsFragment.f13600W.onScrollToCenter(view2);
        }
        String str = beautyJsonParamsFragment.f13608o.get(beautyJsonParamsFragment.f13610q).f12825c;
        InterfaceC1092r0 interfaceC1092r0A = InterfaceC1092r0.a();
        if (interfaceC1092r0A != null) {
            interfaceC1092r0A.z1(beautyJsonParamsFragment.f13608o.get(beautyJsonParamsFragment.f13610q).b, beautyJsonParamsFragment.Bi(), str, true);
            C3483a.a(beautyJsonParamsFragment.Bi(), str);
        }
        X3.e eVarA = X3.e.a();
        if (eVarA != null) {
            if (beautyJsonParamsFragment.Gi()) {
                C3483a.c(((BaseFragment) beautyJsonParamsFragment).mCurrentMode, "attr_portrait_star_close_confirm", "beauty_tab");
                eVarA.cb("19");
            } else {
                C3483a.c(((BaseFragment) beautyJsonParamsFragment).mCurrentMode, "attr_makeup_close_confirm", "beauty_tab");
                eVarA.cb("FrontMakeupsCapture");
            }
            if (interfaceC1092r0A != null) {
                interfaceC1092r0A.o6();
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
