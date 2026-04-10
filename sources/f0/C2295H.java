package f0;

import android.text.TextUtils;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import f0.w0;
import java.util.ArrayList;
import java.util.List;
import w7.C3593b;

/* JADX INFO: renamed from: f0.H, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@JacocoIgnore(ignore = false, key = "isSupportFastMotionMode", type = 0)
public final class C2295H extends com.android.camera.data.data.c implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.android.camera.data.data.d[] f21764a;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(w0.a aVar) {
        int i10 = aVar.f12821a;
        if (this.mItems == null) {
            this.mItems = new ArrayList();
        } else {
            this.mItems.clear();
        }
        if (i10 != 169) {
            if (i10 != 162) {
                com.android.camera.data.data.o.R(i10);
                return;
            } else {
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.h1();
                return;
            }
        }
        for (com.android.camera.data.data.d dVar : h()) {
            this.mItems.add(dVar);
        }
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final boolean checkValueValid(int i10, String str) {
        if (!TextUtils.isEmpty(str)) {
            for (com.android.camera.data.data.d dVar : h()) {
                if (dVar.f12804p.equals(str)) {
                    return true;
                }
            }
        }
        Log.d(this.TAG, "checkValueValid: invalid value!", new Object[0]);
        return false;
    }

    public final int g() {
        int i10 = Integer.MAX_VALUE;
        int i11 = 1;
        while (true) {
            com.android.camera.data.data.d[] dVarArr = this.f21764a;
            if (i11 >= dVarArr.length) {
                return i10;
            }
            if (dVarArr[i11].f12804p.equals(getComponentValue(169))) {
                i10 = i11;
            }
            i11++;
        }
    }

    @Override // com.android.camera.data.data.c
    public final int getContentDescriptionString() {
        return O9.f.pref_camera_fastmotion_duration;
    }

    @Override // com.android.camera.data.data.c
    public final String getDefaultValue(int i10) {
        return SessionDescription.SUPPORTED_SDP_VERSION;
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.pref_camera_fastmotion_duration;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_new_video_time_lapse_duration_key";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningFastMotionDuration";
    }

    public final com.android.camera.data.data.d[] h() {
        com.android.camera.data.data.d[] dVarArr = this.f21764a;
        if (dVarArr != null) {
            return dVarArr;
        }
        this.mIsDisplayStringFromResourceId = false;
        this.mIsKeepValueWhenDisabled = true;
        ArrayList arrayList = new ArrayList();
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
        dVar.f12802n = SessionDescription.SUPPORTED_SDP_VERSION;
        com.android.camera.data.data.d dVarB = A.P.b(arrayList, dVar);
        dVarB.f12793c = -1;
        dVarB.d = -1;
        dVarB.e = -1;
        dVarB.f12794f = -1;
        dVarB.f12797i = -1;
        dVarB.f12798j = -1;
        dVarB.f12799k = -1;
        dVarB.f12814z = 0;
        dVarB.f12804p = "10";
        dVarB.f12802n = "10";
        com.android.camera.data.data.d dVarB2 = A.P.b(arrayList, dVarB);
        dVarB2.f12793c = -1;
        dVarB2.d = -1;
        dVarB2.e = -1;
        dVarB2.f12794f = -1;
        dVarB2.f12797i = -1;
        dVarB2.f12798j = -1;
        dVarB2.f12799k = -1;
        dVarB2.f12814z = 0;
        dVarB2.f12804p = "20";
        dVarB2.f12802n = "20";
        com.android.camera.data.data.d dVarB3 = A.P.b(arrayList, dVarB2);
        dVarB3.f12793c = -1;
        dVarB3.d = -1;
        dVarB3.e = -1;
        dVarB3.f12794f = -1;
        dVarB3.f12797i = -1;
        dVarB3.f12798j = -1;
        dVarB3.f12799k = -1;
        dVarB3.f12814z = 0;
        dVarB3.f12804p = "30";
        dVarB3.f12802n = "30";
        com.android.camera.data.data.d dVarB4 = A.P.b(arrayList, dVarB3);
        dVarB4.f12793c = -1;
        dVarB4.d = -1;
        dVarB4.e = -1;
        dVarB4.f12794f = -1;
        dVarB4.f12797i = -1;
        dVarB4.f12798j = -1;
        dVarB4.f12799k = -1;
        dVarB4.f12814z = 0;
        dVarB4.f12804p = "40";
        dVarB4.f12802n = "40";
        com.android.camera.data.data.d dVarB5 = A.P.b(arrayList, dVarB4);
        dVarB5.f12793c = -1;
        dVarB5.d = -1;
        dVarB5.e = -1;
        dVarB5.f12794f = -1;
        dVarB5.f12797i = -1;
        dVarB5.f12798j = -1;
        dVarB5.f12799k = -1;
        dVarB5.f12814z = 0;
        dVarB5.f12804p = "50";
        dVarB5.f12802n = "50";
        com.android.camera.data.data.d dVarB6 = A.P.b(arrayList, dVarB5);
        dVarB6.f12793c = -1;
        dVarB6.d = -1;
        dVarB6.e = -1;
        dVarB6.f12794f = -1;
        dVarB6.f12797i = -1;
        dVarB6.f12798j = -1;
        dVarB6.f12799k = -1;
        dVarB6.f12814z = 0;
        dVarB6.f12804p = "60";
        dVarB6.f12802n = "60";
        com.android.camera.data.data.d dVarB7 = A.P.b(arrayList, dVarB6);
        dVarB7.f12793c = -1;
        dVarB7.d = -1;
        dVarB7.e = -1;
        dVarB7.f12794f = -1;
        dVarB7.f12797i = -1;
        dVarB7.f12798j = -1;
        dVarB7.f12799k = -1;
        dVarB7.f12814z = 0;
        dVarB7.f12804p = "80";
        dVarB7.f12802n = "80";
        com.android.camera.data.data.d dVarB8 = A.P.b(arrayList, dVarB7);
        dVarB8.f12793c = -1;
        dVarB8.d = -1;
        dVarB8.e = -1;
        dVarB8.f12794f = -1;
        dVarB8.f12797i = -1;
        dVarB8.f12798j = -1;
        dVarB8.f12799k = -1;
        dVarB8.f12814z = 0;
        dVarB8.f12804p = "100";
        dVarB8.f12802n = "100";
        com.android.camera.data.data.d dVarB9 = A.P.b(arrayList, dVarB8);
        dVarB9.f12793c = -1;
        dVarB9.d = -1;
        dVarB9.e = -1;
        dVarB9.f12794f = -1;
        dVarB9.f12797i = -1;
        dVarB9.f12798j = -1;
        dVarB9.f12799k = -1;
        dVarB9.f12814z = 0;
        dVarB9.f12804p = "120";
        dVarB9.f12802n = "120";
        com.android.camera.data.data.d dVarB10 = A.P.b(arrayList, dVarB9);
        dVarB10.f12793c = -1;
        dVarB10.d = -1;
        dVarB10.e = -1;
        dVarB10.f12794f = -1;
        dVarB10.f12797i = -1;
        dVarB10.f12798j = -1;
        dVarB10.f12799k = -1;
        dVarB10.f12814z = 0;
        dVarB10.f12804p = "160";
        dVarB10.f12802n = "160";
        com.android.camera.data.data.d dVarB11 = A.P.b(arrayList, dVarB10);
        dVarB11.f12793c = -1;
        dVarB11.d = -1;
        dVarB11.e = -1;
        dVarB11.f12794f = -1;
        dVarB11.f12797i = -1;
        dVarB11.f12798j = -1;
        dVarB11.f12799k = -1;
        dVarB11.f12814z = 0;
        dVarB11.f12804p = "200";
        dVarB11.f12802n = "200";
        com.android.camera.data.data.d dVarB12 = A.P.b(arrayList, dVarB11);
        dVarB12.f12793c = -1;
        dVarB12.d = -1;
        dVarB12.e = -1;
        dVarB12.f12794f = -1;
        dVarB12.f12797i = -1;
        dVarB12.f12798j = -1;
        dVarB12.f12799k = -1;
        dVarB12.f12814z = 0;
        dVarB12.f12804p = "240";
        dVarB12.f12802n = "240";
        arrayList.add(dVarB12);
        com.android.camera.data.data.d[] dVarArr2 = (com.android.camera.data.data.d[]) arrayList.toArray(new com.android.camera.data.data.d[arrayList.size()]);
        this.f21764a = dVarArr2;
        return dVarArr2;
    }

    public final com.android.camera.data.data.d i(int i10) {
        com.android.camera.data.data.d[] dVarArr = this.f21764a;
        return (i10 >= dVarArr.length || i10 < 0) ? dVarArr[0] : dVarArr[i10];
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final void resetComponentValue(int i10) {
        super.resetComponentValue(i10);
        setComponentValue(i10, SessionDescription.SUPPORTED_SDP_VERSION);
    }
}
