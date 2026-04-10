package b0;

import P5.C0998h;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: b0.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1287a0 extends com.android.camera.data.data.c implements com.android.camera.data.data.k {
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(com.android.camera.data.data.t tVar) {
        if (tVar.f12822c == null) {
            return;
        }
        if (this.mItems == null) {
            this.mItems = new ArrayList();
        } else {
            this.mItems.clear();
        }
        String strValueOf = String.valueOf(0);
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12814z = 0;
        dVar.f12804p = strValueOf;
        dVar.f12793c = O9.c.ic_softlight_warm;
        dVar.f12799k = O9.f.sorftlight_style_warm;
        dVar.f12800l = O9.f.sorftlight_style_warm_alert;
        dVar.f12801m = O9.f.description_sorftlight_style_warm;
        String strValueOf2 = String.valueOf(1);
        com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
        dVar2.d = -1;
        dVar2.e = -1;
        dVar2.f12794f = -1;
        dVar2.f12797i = -1;
        dVar2.f12798j = -1;
        dVar2.f12814z = 0;
        dVar2.f12804p = strValueOf2;
        dVar2.f12793c = O9.c.ic_softlight_nature;
        dVar2.f12799k = O9.f.sorftlight_style_nature;
        dVar2.f12800l = O9.f.sorftlight_style_nature_alert;
        dVar2.f12801m = O9.f.description_sorftlight_style_nature;
        String strValueOf3 = String.valueOf(2);
        com.android.camera.data.data.d dVar3 = new com.android.camera.data.data.d();
        dVar3.d = -1;
        dVar3.e = -1;
        dVar3.f12794f = -1;
        dVar3.f12797i = -1;
        dVar3.f12798j = -1;
        dVar3.f12814z = 0;
        dVar3.f12804p = strValueOf3;
        dVar3.f12793c = O9.c.ic_softlight_cold;
        dVar3.f12799k = O9.f.sorftlight_style_cold;
        dVar3.f12800l = O9.f.sorftlight_style_cold_alert;
        dVar3.f12801m = O9.f.description_sorftlight_style_cold;
        this.mItems.addAll(Arrays.asList(dVar, dVar2, dVar3));
    }

    @Override // com.android.camera.data.data.c
    public final boolean checkValueValid(int i10, String str) {
        return isContain(str, this.mItems, false);
    }

    @Override // com.android.camera.data.data.c
    public final String getDefaultValue(int i10) {
        return IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_camera_capture_flashmode_softlight_style_key";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningSoftlightStyleValue";
    }

    @Override // com.android.camera.data.data.c
    public final int getValueDisplaySecondString(int i10) {
        if (i10 != 224 || C0998h.T1()) {
            return -1;
        }
        return super.getValueDisplaySecondString(i10);
    }

    @Override // com.android.camera.data.data.c
    public final void resetComponentValue(int i10) {
        super.resetComponentValue(i10);
        setComponentValue(i10, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
    }
}
