package com.android.camera.fragment.softlight;

import O9.c;
import O9.e;
import O9.f;
import Xb.I;
import Z.a;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.data.data.d;
import com.android.camera.fragment.BaseViewPagerFragment;
import com.android.camera.fragment.DefaultItemAnimator;
import com.android.camera.fragment.beauty.LinearLayoutManagerWrapper;
import com.android.camera.fragment.softlight.LightingModeAdapter;
import f0.f0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentLightingMode extends BaseViewPagerFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RecyclerView f14634a;
    public LightingModeAdapter b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinearLayoutManagerWrapper f14635c;
    public int d;
    public LightingModeAdapter.LightingModeItemPadding e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public f0 f14636f;

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.edc;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentLightingMode";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f14636f = (f0) a.i().v(f0.class);
        this.f14634a = (RecyclerView) view.findViewById(R.id.mode_list);
        f0 f0Var = this.f14636f;
        f0Var.getClass();
        f0Var.b = new ArrayList();
        ArrayList arrayList = f0Var.b;
        d dVar = new d();
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "301";
        dVar.f12793c = c.softlighting_mode_candle_mm;
        dVar.d = e.softlighting_mode_candle_activity_mm;
        dVar.f12799k = f.softlight_fragment_lighting_mode_candle;
        arrayList.add(dVar);
        ArrayList arrayList2 = f0Var.b;
        d dVar2 = new d();
        dVar2.e = -1;
        dVar2.f12794f = -1;
        dVar2.f12797i = -1;
        dVar2.f12798j = -1;
        dVar2.f12814z = 0;
        dVar2.f12804p = "302";
        dVar2.f12793c = c.softlighting_mode_color_temp_mm;
        dVar2.d = e.softlighting_mode_color_temp_activity_mm;
        dVar2.f12799k = f.softlight_fragment_lighting_mode_color_temp;
        arrayList2.add(dVar2);
        ArrayList arrayList3 = f0Var.b;
        d dVar3 = new d();
        dVar3.e = -1;
        dVar3.f12794f = -1;
        dVar3.f12797i = -1;
        dVar3.f12798j = -1;
        dVar3.f12814z = 0;
        dVar3.f12804p = "303";
        dVar3.f12793c = c.softlighting_mode_brightness_mm;
        dVar3.d = e.softlighting_mode_brightness_activity_mm;
        dVar3.f12799k = f.softlight_fragment_lighting_mode_brightness;
        arrayList3.add(dVar3);
        ArrayList arrayList4 = f0Var.b;
        Context context = getContext();
        LinearLayoutManagerWrapper linearLayoutManagerWrapper = new LinearLayoutManagerWrapper(getContext(), 0, false, "light_mode_list");
        this.f14635c = linearLayoutManagerWrapper;
        linearLayoutManagerWrapper.setOrientation(0);
        int i10 = this.f14636f.f21837f;
        LinearLayoutManagerWrapper linearLayoutManagerWrapper2 = this.f14635c;
        LightingModeAdapter lightingModeAdapter = new LightingModeAdapter();
        lightingModeAdapter.b = arrayList4;
        lightingModeAdapter.f14647c = linearLayoutManagerWrapper2;
        lightingModeAdapter.d = i10;
        lightingModeAdapter.f14646a = LayoutInflater.from(context);
        lightingModeAdapter.e = (f0) a.i().v(f0.class);
        this.b = lightingModeAdapter;
        this.f14634a.setLayoutManager(this.f14635c);
        this.f14634a.setAdapter(this.b);
        if (this.e == null) {
            Context context2 = getContext();
            LightingModeAdapter.LightingModeItemPadding lightingModeItemPadding = new LightingModeAdapter.LightingModeItemPadding();
            lightingModeItemPadding.b = false;
            if (context2 != null) {
                lightingModeItemPadding.f14650a = context2.getResources().getDimensionPixelSize(R.dimen.dj2);
                lightingModeItemPadding.b = I.b(context2);
            }
            this.e = lightingModeItemPadding;
        }
        this.f14634a.addItemDecoration(this.e);
        this.d = context.getResources().getDisplayMetrics().widthPixels;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.e0y);
        if (i10 >= 0) {
            this.f14635c.scrollToPositionWithOffset(i10, (this.d / 2) - (dimensionPixelSize / 2));
        }
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.setChangeDuration(150L);
        defaultItemAnimator.setMoveDuration(150L);
        defaultItemAnimator.setAddDuration(150L);
        this.f14634a.setItemAnimator(defaultItemAnimator);
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void notifyThemeChanged(int i10, int i11) {
        LightingModeAdapter lightingModeAdapter = this.b;
        if (lightingModeAdapter != null) {
            lightingModeAdapter.notifyDataSetChanged();
        }
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment
    public final void onViewCreatedAndVisibleToUser(boolean z4) {
        LightingModeAdapter lightingModeAdapter;
        super.onViewCreatedAndVisibleToUser(z4);
        if (z4 || (lightingModeAdapter = this.b) == null || lightingModeAdapter.d < 0) {
            return;
        }
        lightingModeAdapter.f(this.f14636f.f21837f, false);
    }
}
