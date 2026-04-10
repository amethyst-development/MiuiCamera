package f0;

import P5.C0996g;
import android.hardware.camera2.CameraCharacteristics;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.exifinterface.media.ExifInterface;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import d6.C2215h;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends com.android.camera.data.data.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile ArrayList f21835a;
    public volatile ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f21836c;
    public boolean d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f21837f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f21838g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f21839h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @StringRes
    public final int[] f21840i;

    public f0(s0 s0Var) {
        int[] iArr;
        super(s0Var);
        this.d = true;
        this.e = true;
        this.f21835a = new ArrayList(1);
        ArrayList arrayList = this.f21835a;
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12814z = 0;
        dVar.f12804p = SessionDescription.SUPPORTED_SDP_VERSION;
        dVar.f12799k = O9.f.softlight_fragment_tab_name;
        arrayList.add(dVar);
        C0996g c0996gP = F3.f.T().P();
        if (c0996gP == null) {
            iArr = new int[0];
        } else {
            if (c0996gP.f7383s4 == null) {
                d6.J<CameraCharacteristics.Key<int[]>> j10 = C2215h.f20928K;
                if (c0996gP.B0(j10.b())) {
                    int[] iArr2 = (int[]) d6.K.g(c0996gP.d, j10, 47806);
                    c0996gP.f7383s4 = iArr2 == null ? new int[0] : iArr2;
                } else {
                    c0996gP.f7383s4 = new int[0];
                }
            }
            iArr = c0996gP.f7383s4;
        }
        this.f21836c = iArr;
        if (iArr != null && iArr.length > 0) {
            this.f21838g = iArr[0] / 2;
            this.f21839h = 3;
        }
        this.f21840i = new int[]{O9.f.sorftlight_style_candle, O9.f.sorftlight_style_warm, O9.f.sorftlight_style_warm_white, O9.f.sorftlight_style_nature, O9.f.sorftlight_style_cole_white};
    }

    public final boolean g() {
        if (this.mItems == null) {
            getItems();
        }
        if (this.mItems.isEmpty()) {
            return false;
        }
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        if (!"107".equals(((b0.D) Z.a.a().v(b0.D.class)).getComponentValue(iB))) {
            return false;
        }
        float fJ = com.android.camera.data.data.h.J(iB);
        float fA = Wb.g.a();
        boolean z4 = this.e;
        this.e = ((double) fJ) >= ((double) fA) - 1.0E-4d;
        Log.d(this.TAG, "checkZoomingSate: " + this.e, new Object[0]);
        return z4 != this.e && IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(getComponentValue(160));
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        if (this.mItems == null) {
            getItems();
        }
        return this.mItems.get(0).f12804p;
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        this.mItems = new ArrayList(3);
        int[] iArr = this.f21836c;
        if (iArr != null && iArr.length > 0) {
            e0.q qVarF = Z.a.f();
            int iB = qVarF.B(qVarF.f21573r);
            if (this.f21836c[0] > 0) {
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
                dVar.f12804p = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
                dVar.f12799k = O9.f.softlight_fragment_tab_name_brightness;
                list.add(dVar);
            }
            if (this.f21836c[1] > 0) {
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
                dVar2.f12804p = ExifInterface.GPS_MEASUREMENT_2D;
                dVar2.f12799k = O9.f.softlight_fragment_tab_name_color_temp;
                list2.add(dVar2);
            }
            if ((iB == 162 || iB == 163) && this.f21836c[2] > 0) {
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
                dVar3.f12804p = ExifInterface.GPS_MEASUREMENT_3D;
                dVar3.f12799k = O9.f.softlight_fragment_tab_name_lighting_mode;
                list3.add(dVar3);
            }
        }
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return null;
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningSoftlight";
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Integer h() {
        byte b;
        String componentValue = getComponentValue(160);
        int i10 = -1;
        switch (componentValue.hashCode()) {
            case 49:
                b = !componentValue.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) ? (byte) -1 : (byte) 1;
                break;
            case 50:
                b = !componentValue.equals(ExifInterface.GPS_MEASUREMENT_2D) ? (byte) -1 : (byte) 2;
                break;
            case 51:
                b = !componentValue.equals(ExifInterface.GPS_MEASUREMENT_3D) ? (byte) -1 : (byte) 3;
                break;
            default:
                b = -1;
                break;
        }
        if (b == 2) {
            i10 = this.f21839h;
        } else if (b == 3) {
            i10 = this.f21837f;
        } else if (!i()) {
            i10 = this.f21838g;
        }
        return Integer.valueOf(i10);
    }

    public final boolean i() {
        return this.e && this.d;
    }
}
