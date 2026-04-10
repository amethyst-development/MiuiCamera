package f0;

import b0.C1324t0;
import b0.C1334y0;
import b0.H0;
import b0.J0;
import b0.N0;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends com.android.camera.data.data.c {
    public static com.android.camera.data.data.d g(int i10, int i11, String str) {
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12814z = 0;
        dVar.f12804p = str;
        dVar.f12793c = i10;
        dVar.f12794f = i10;
        dVar.f12799k = i11;
        return dVar;
    }

    @Override // com.android.camera.data.data.c
    public final String getDefaultValue(int i10) {
        return IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.street_camera_portrait_style_title;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        if (this.mItems == null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(g(O9.c.ic_vector_portraitstyle_back, O9.f.street_portraitstyle_custom_back, "-1"));
            arrayList.add(g(O9.c.ic_vector_beauty_reset, O9.f.beauty_reset, SessionDescription.SUPPORTED_SDP_VERSION));
            arrayList.add(g(O9.c.ic_manual_portraitstyle_compare, O9.f.street_portraitstyle_custom_compare, "7"));
            arrayList.add(g(O9.c.ic_manual_portraitstyle_temperature, O9.f.street_portraitstyle_custom_temperature, "8"));
            arrayList.add(g(O9.c.ic_manual_picturestyle_texture, O9.f.street_portraitstyle_custom_texture, "9"));
            arrayList.add(g(O9.c.ic_manual_portraitstyle_noise, O9.f.street_portraitstyle_custom_noise, "10"));
            arrayList.add(g(O9.c.ic_manual_portraitstyle_dark, O9.f.street_portraitstyle_custom_dark, "11"));
            this.mItems = Collections.unmodifiableList(arrayList);
            this.mItems = this.mItems;
        }
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "portrait_style_custom";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningPortraitStyleMM";
    }

    @Override // com.android.camera.data.data.c
    public final void reset(int i10) {
        ((C1324t0) Z.a.a().v(C1324t0.class)).reset(this.mCurrentMode);
        ((N0) Z.a.a().v(N0.class)).reset(this.mCurrentMode);
        ((J0) Z.a.a().v(J0.class)).reset(this.mCurrentMode);
        ((H0) Z.a.a().v(H0.class)).reset(this.mCurrentMode);
        ((C1334y0) Z.a.a().v(C1334y0.class)).reset(this.mCurrentMode);
    }
}
