package com.android.camera.data.data.compat.common;

import O9.c;
import O9.f;
import com.android.camera.data.data.d;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/android/camera/data/data/compat/common/ComponentThemeFlare;", "Lcom/android/camera/data/data/compat/common/IComponentThemeFlare;", "<init>", "()V", "initItems", "", "Lcom/android/camera/data/data/ComponentDataItem;", "currentMode", "", "component_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ComponentThemeFlare implements IComponentThemeFlare {
    @Override // com.android.camera.data.data.compat.common.IComponentThemeFlare
    public List<d> initItems(int currentMode) {
        ArrayList arrayList = new ArrayList();
        if (currentMode == 180) {
            d dVar = new d();
            dVar.f12793c = -1;
            dVar.d = -1;
            dVar.e = -1;
            dVar.f12794f = -1;
            dVar.f12797i = -1;
            dVar.f12798j = -1;
            dVar.f12799k = -1;
            dVar.f12814z = 0;
            dVar.f12804p = "-1";
            int i10 = c.ic_effect_off;
            dVar.f12793c = i10;
            dVar.f12794f = i10;
            dVar.f12799k = f.lighting_pattern_null;
            arrayList.add(dVar);
        }
        d dVar2 = new d();
        dVar2.f12793c = -1;
        dVar2.d = -1;
        dVar2.e = -1;
        dVar2.f12794f = -1;
        dVar2.f12797i = -1;
        dVar2.f12798j = -1;
        dVar2.f12799k = -1;
        dVar2.f12814z = 0;
        dVar2.f12804p = SessionDescription.SUPPORTED_SDP_VERSION;
        int i11 = c.ic_cv_lens_four_none;
        dVar2.f12793c = i11;
        dVar2.f12794f = i11;
        dVar2.f12799k = f.cinematic_flare_circle;
        d dVar3 = new d();
        dVar3.f12793c = -1;
        dVar3.d = -1;
        dVar3.e = -1;
        dVar3.f12794f = -1;
        dVar3.f12797i = -1;
        dVar3.f12798j = -1;
        dVar3.f12799k = -1;
        dVar3.f12814z = 0;
        dVar3.f12804p = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
        int i12 = c.ic_cv_lens_wide_screen;
        dVar3.f12793c = i12;
        dVar3.f12794f = i12;
        dVar3.f12799k = f.cinematic_flare_oval;
        arrayList.add(dVar2);
        arrayList.add(dVar3);
        return arrayList;
    }
}
