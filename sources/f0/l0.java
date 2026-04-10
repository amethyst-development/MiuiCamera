package f0;

import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import f0.w0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class l0 extends com.android.camera.data.data.c implements w0, com.android.camera.data.data.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f21898a;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(w0.a aVar) {
        this.f21898a = aVar.f12821a == 226;
        if (this.mItems == null) {
            this.mItems = new ArrayList();
        } else {
            this.mItems.clear();
        }
        List<com.android.camera.data.data.d> list = this.mItems;
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = SessionDescription.SUPPORTED_SDP_VERSION;
        c4.j jVar = c4.i.f11670a;
        dVar.f12793c = jVar.T(SessionDescription.SUPPORTED_SDP_VERSION);
        dVar.f12794f = jVar.T(SessionDescription.SUPPORTED_SDP_VERSION);
        dVar.f12799k = O9.f.pref_camera_delay_capture_title;
        dVar.f12801m = O9.f.accessibility_delay_capture_close_button;
        dVar.f12805q = false;
        dVar.f12806r = 654311423;
        dVar.f12795g = jVar.T(SessionDescription.SUPPORTED_SDP_VERSION);
        list.add(dVar);
        List<com.android.camera.data.data.d> list2 = this.mItems;
        com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
        dVar2.f12793c = -1;
        dVar2.d = -1;
        dVar2.e = -1;
        dVar2.f12794f = -1;
        dVar2.f12797i = -1;
        dVar2.f12798j = -1;
        dVar2.f12799k = -1;
        dVar2.f12814z = 0;
        dVar2.f12804p = ExifInterface.GPS_MEASUREMENT_3D;
        dVar2.f12793c = jVar.T(ExifInterface.GPS_MEASUREMENT_3D);
        dVar2.f12794f = jVar.T(ExifInterface.GPS_MEASUREMENT_3D);
        int i10 = O9.d.number_unit_seconds_split;
        dVar2.f12803o = i10;
        dVar2.f12809u = true;
        dVar2.f12801m = O9.f.accessibility_delay_capture_3s_button;
        dVar2.f12795g = jVar.T(ExifInterface.GPS_MEASUREMENT_3D);
        dVar2.f12805q = true;
        list2.add(dVar2);
        List<com.android.camera.data.data.d> list3 = this.mItems;
        com.android.camera.data.data.d dVar3 = new com.android.camera.data.data.d();
        dVar3.f12793c = -1;
        dVar3.d = -1;
        dVar3.e = -1;
        dVar3.f12794f = -1;
        dVar3.f12797i = -1;
        dVar3.f12798j = -1;
        dVar3.f12799k = -1;
        dVar3.f12814z = 0;
        dVar3.f12804p = "5";
        dVar3.f12793c = jVar.T("5");
        dVar3.f12794f = jVar.T("5");
        dVar3.f12803o = i10;
        dVar3.f12809u = true;
        dVar3.f12801m = O9.f.accessibility_delay_capture_5s_button;
        dVar3.f12795g = jVar.T("5");
        dVar3.f12805q = true;
        list3.add(dVar3);
        List<com.android.camera.data.data.d> list4 = this.mItems;
        com.android.camera.data.data.d dVar4 = new com.android.camera.data.data.d();
        dVar4.f12793c = -1;
        dVar4.d = -1;
        dVar4.e = -1;
        dVar4.f12794f = -1;
        dVar4.f12797i = -1;
        dVar4.f12798j = -1;
        dVar4.f12799k = -1;
        dVar4.f12814z = 0;
        dVar4.f12804p = "10";
        dVar4.f12793c = jVar.T("10");
        dVar4.f12794f = jVar.T("10");
        dVar4.f12803o = i10;
        dVar4.f12809u = true;
        dVar4.f12801m = O9.f.accessibility_delay_capture_10s_button;
        dVar4.f12795g = jVar.T("10");
        dVar4.f12805q = true;
        list4.add(dVar4);
    }

    public final String g(int i10) {
        String defaultValue = getDefaultValue(i10);
        if (isEmpty()) {
            return defaultValue;
        }
        String componentValue = super.getComponentValue(i10);
        if (this.mItems.size() < 2) {
            return componentValue;
        }
        ArrayList arrayList = new ArrayList();
        for (com.android.camera.data.data.d dVar : this.mItems) {
            if (!dVar.f12807s) {
                arrayList.add(dVar);
            }
        }
        int i11 = 0;
        while (i11 < arrayList.size()) {
            String str = ((com.android.camera.data.data.d) arrayList.get(i11)).f12804p;
            int i12 = i11 + 1;
            int i13 = i11 == arrayList.size() + (-1) ? 0 : i12;
            if (str.equals(componentValue)) {
                defaultValue = ((com.android.camera.data.data.d) arrayList.get(i13)).f12804p;
            }
            i11 = i12;
        }
        return defaultValue;
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return i10 == 226 ? ExifInterface.GPS_MEASUREMENT_3D : SessionDescription.SUPPORTED_SDP_VERSION;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return O9.f.pref_camera_delay_capture_title;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_delay_capture_mode";
    }

    @Override // com.android.camera.data.data.q
    public final int getSize() {
        if (this.mItems != null) {
            return this.mItems.size();
        }
        return 0;
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningTimer";
    }

    @Override // com.android.camera.data.data.c
    public final int getValueContentDescription(int i10) {
        String componentValue = super.getComponentValue(i10);
        componentValue.getClass();
        switch (componentValue) {
            case "3":
                return O9.f.accessibility_delay_capture_3s_button;
            case "5":
                return O9.f.accessibility_delay_capture_5s_button;
            case "10":
                return O9.f.accessibility_delay_capture_10s_button;
            default:
                return O9.f.tip_timer_off;
        }
    }

    public final int h() {
        return Integer.parseInt(super.getComponentValue(160));
    }

    @JacocoForceIgnore
    public final boolean i() {
        return !super.getComponentValue(160).equals(SessionDescription.SUPPORTED_SDP_VERSION);
    }

    @Override // com.android.camera.data.data.c
    public final boolean isShowText() {
        return false;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        return i10 == 163 || i10 == 167 || i10 == 171 || i10 == 175 || i10 == 191 || i10 == 205 || i10 == 226 || i10 == 228 || i10 == 187 || i10 == 188;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSwitchOn(int i10) {
        return !super.getComponentValue(i10).equals(SessionDescription.SUPPORTED_SDP_VERSION);
    }
}
