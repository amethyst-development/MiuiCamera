package b0;

import androidx.annotation.NonNull;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import java.util.ArrayList;
import java.util.List;
import n9.C3012E;
import w7.C3593b;

/* JADX INFO: renamed from: b0.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1307k0 extends com.android.camera.data.data.c implements com.android.camera.data.data.k {
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(com.android.camera.data.data.t tVar) {
        this.mCurrentMode = tVar.f12821a;
        this.mItems = new ArrayList();
        List<com.android.camera.data.data.d> list = this.mItems;
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "watermark_off";
        int i10 = O9.c.ic_watermark_top_icon_none_simple;
        dVar.f12793c = i10;
        dVar.f12794f = i10;
        dVar.f12795g = i10;
        dVar.f12799k = O9.f.pref_n_s_o_m;
        list.add(dVar);
        if (!com.android.camera.data.data.v.R()) {
            List<com.android.camera.data.data.d> list2 = this.mItems;
            com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
            dVar2.d = -1;
            dVar2.e = -1;
            dVar2.f12797i = -1;
            dVar2.f12798j = -1;
            dVar2.f12814z = 0;
            dVar2.f12804p = "watermark_regular";
            int i11 = O9.c.ic_watermark_top_icon_regular_simple;
            dVar2.f12793c = i11;
            dVar2.f12794f = i11;
            dVar2.f12795g = i11;
            dVar2.f12799k = O9.f.pref_camera_watermark_standard;
            list2.add(dVar2);
        }
        D5.b.a().getClass();
        if (D5.b.f()) {
            List<com.android.camera.data.data.d> list3 = this.mItems;
            com.android.camera.data.data.d dVar3 = new com.android.camera.data.data.d();
            dVar3.d = -1;
            dVar3.e = -1;
            dVar3.f12797i = -1;
            dVar3.f12798j = -1;
            dVar3.f12814z = 0;
            dVar3.f12804p = "watermark_leica";
            int i12 = O9.c.ic_watermark_top_icon_leica_simple;
            dVar3.f12793c = i12;
            dVar3.f12794f = i12;
            dVar3.f12795g = i12;
            dVar3.f12799k = O9.f.pref_camera_watermark_leica;
            list3.add(dVar3);
        }
    }

    @Override // com.android.camera.data.data.c
    public final String getComponentValue(int i10) {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        C3012E c3012e = C3012E.f26691a;
        return !C3012E.f() ? "watermark_off" : C3012E.d().equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) ? "watermark_leica" : C3012E.d().equals("6") ? "watermark_regular" : C3012E.d();
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        D5.b.a().getClass();
        if (D5.b.f()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
        }
        return Z.a.f().l("pref_camera_watermark_type_key", "watermark_regular");
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.pref_watermark_display_title;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return null;
    }

    @Override // com.android.camera.data.data.c
    public final String getPersistValue(int i10) {
        return super.getComponentValue(i10);
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigCvType";
    }
}
