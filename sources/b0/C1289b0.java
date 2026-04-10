package b0;

import A.N2;
import P5.C0996g;
import android.app.Application;
import android.hardware.camera2.CameraCharacteristics;
import android.util.Range;
import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import d6.C2215h;
import f0.C2308j;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.apache.xmlbeans.impl.common.NameUtil;
import w7.C3593b;

/* JADX INFO: renamed from: b0.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1289b0 extends com.android.camera.data.data.c implements com.android.camera.data.data.k {
    public static final ArrayList e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11255a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f11256c;
    public HashMap d;

    static {
        Object[] objArr = {"0.2", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, ExifInterface.GPS_MEASUREMENT_2D, ExifInterface.GPS_MEASUREMENT_3D, "5", "35"};
        ArrayList arrayList = new ArrayList(6);
        for (int i10 = 0; i10 < 6; i10++) {
            Object obj = objArr[i10];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        e = new ArrayList(Collections.unmodifiableList(arrayList));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Range<Float> g(float f10) {
        float fU;
        float f11;
        float f12;
        float fFloatValue;
        float fFloatValue2;
        float[] fArr;
        C1289b0 c1289b0 = (C1289b0) Z.a.a().v(C1289b0.class);
        C2308j c2308j = (C2308j) Z.a.i().v(C2308j.class);
        if (c2308j.f21857d0) {
            fU = 0.0f;
        } else {
            C0996g c0996gO = F3.f.T().O(c1289b0.b);
            if (c0996gO == null) {
                fArr = new float[0];
            } else {
                if (c0996gO.f7206T5 == null) {
                    float[] fArr2 = (float[]) c0996gO.d.get(CameraCharacteristics.LENS_INFO_AVAILABLE_APERTURES);
                    if (fArr2 == null || fArr2.length <= 0) {
                        c0996gO.f7206T5 = new float[0];
                    } else {
                        c0996gO.f7206T5 = fArr2;
                    }
                }
                fArr = c0996gO.f7206T5;
            }
            if (fArr != null && fArr.length > 0) {
                fU = fArr[0];
            }
        }
        if (fU == 0.0f) {
            fU = c2308j.u(225);
            if (fU < 0.0f) {
                fU = c2308j.s().floatValue();
            }
        }
        float[] fArr3 = c1289b0.f11256c;
        if (fArr3 == null || fArr3.length == 0 || c1289b0.d == null) {
            c1289b0.i();
        }
        float[] fArr4 = c1289b0.f11256c;
        HashMap map = (fArr4 == null || fArr4.length == 0 || fArr4[0] == 0.0f) ? null : c1289b0.d;
        if (map == null || map.get(Float.valueOf(f10)) == null) {
            float[] fArr5 = c1289b0.f11256c;
            if (fArr5 == null || fArr5.length == 0) {
                c1289b0.i();
            }
            float[] fArr6 = c1289b0.f11256c;
            if (fArr6.length == 3) {
                f11 = fArr6[1];
                f12 = fArr6[2];
            } else {
                f11 = 6.68f;
                f12 = 4.8f;
            }
            float f13 = f11 * f11;
            float f14 = f13 * f10;
            float f15 = f10 * f12 * fU;
            fFloatValue = f14 / (f13 + f15);
            fFloatValue2 = f14 / (f13 - f15);
            if (fFloatValue2 < 0.0f) {
                fFloatValue2 = 3500.0f;
            }
        } else {
            Range range = (Range) map.get(Float.valueOf(f10));
            fFloatValue = ((Float) range.getLower()).floatValue();
            fFloatValue2 = ((Float) range.getUpper()).floatValue();
        }
        BigDecimal bigDecimal = new BigDecimal(String.valueOf(fFloatValue));
        BigDecimal bigDecimal2 = new BigDecimal(String.valueOf(fFloatValue2));
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        float fFloatValue3 = bigDecimal.setScale(2, roundingMode).floatValue();
        float fFloatValue4 = bigDecimal2.setScale(2, roundingMode).floatValue();
        if (Float.compare(fFloatValue3, fFloatValue4) == 0) {
            fFloatValue3 = bigDecimal.setScale(3, roundingMode).floatValue();
            fFloatValue4 = bigDecimal2.setScale(3, roundingMode).floatValue();
        }
        return new Range<>(Float.valueOf(fFloatValue3), Float.valueOf(fFloatValue4));
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(com.android.camera.data.data.t tVar) {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.W();
    }

    @Override // com.android.camera.data.data.c
    public final boolean checkValueValid(int i10, String str) {
        if (isContain(str, this.mItems, true)) {
            return true;
        }
        Log.d(this.TAG, N2.g("checkValueValid: invalid value: ", str), new Object[0]);
        return false;
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return SessionDescription.SUPPORTED_SDP_VERSION;
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        float f10;
        if (this.b == -1) {
            this.b = F3.f.T().x();
        }
        Application application = Global.getApplication();
        ArrayList arrayList = new ArrayList();
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.ENGLISH);
        decimalFormatSymbols.setDecimalSeparator(NameUtil.PERIOD);
        DecimalFormat decimalFormat = new DecimalFormat("#.#", decimalFormatSymbols);
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12814z = 0;
        dVar.f12804p = SessionDescription.SUPPORTED_SDP_VERSION;
        int i10 = O9.f.street_auto_desc;
        dVar.f12799k = i10;
        dVar.f12801m = i10;
        arrayList.add(dVar);
        float fFloatValue = ((Float) P5.O.f6823r.d()).floatValue();
        float fFloatValue2 = Float.valueOf("0.2").floatValue();
        if (fFloatValue == 0.0f || fFloatValue <= Float.valueOf("0.2").floatValue()) {
            fFloatValue = fFloatValue2;
            f10 = 0.2f;
        } else {
            f10 = 0.1f;
        }
        while (fFloatValue < Float.valueOf(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE).floatValue()) {
            double d = fFloatValue;
            String str = decimalFormat.format(d);
            com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
            dVar2.f12793c = -1;
            dVar2.d = -1;
            dVar2.e = -1;
            dVar2.f12794f = -1;
            dVar2.f12797i = -1;
            dVar2.f12798j = -1;
            dVar2.f12799k = -1;
            dVar2.f12814z = 0;
            dVar2.f12804p = str;
            dVar2.f12810v = application.getString(O9.f.street_near_desc, decimalFormat.format(d));
            arrayList.add(dVar2);
            fFloatValue = Float.valueOf(decimalFormat.format(d)).floatValue() + f10;
        }
        float fFloatValue3 = Float.valueOf(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE).floatValue();
        while (fFloatValue3 < Float.valueOf(ExifInterface.GPS_MEASUREMENT_3D).floatValue()) {
            double d10 = fFloatValue3;
            String str2 = decimalFormat.format(d10);
            com.android.camera.data.data.d dVar3 = new com.android.camera.data.data.d();
            dVar3.f12793c = -1;
            dVar3.d = -1;
            dVar3.e = -1;
            dVar3.f12794f = -1;
            dVar3.f12797i = -1;
            dVar3.f12798j = -1;
            dVar3.f12799k = -1;
            dVar3.f12814z = 0;
            dVar3.f12804p = str2;
            dVar3.f12810v = application.getString(O9.f.street_middle_desc, decimalFormat.format(d10));
            arrayList.add(dVar3);
            fFloatValue3 = Float.valueOf(decimalFormat.format(d10)).floatValue() + 0.1f;
        }
        float fFloatValue4 = Float.valueOf(ExifInterface.GPS_MEASUREMENT_3D).floatValue();
        while (fFloatValue4 < Float.valueOf("5").floatValue()) {
            double d11 = fFloatValue4;
            String str3 = decimalFormat.format(d11);
            com.android.camera.data.data.d dVar4 = new com.android.camera.data.data.d();
            dVar4.f12793c = -1;
            dVar4.d = -1;
            dVar4.e = -1;
            dVar4.f12794f = -1;
            dVar4.f12797i = -1;
            dVar4.f12798j = -1;
            dVar4.f12799k = -1;
            dVar4.f12814z = 0;
            dVar4.f12804p = str3;
            dVar4.f12810v = application.getString(O9.f.street_far_desc, decimalFormat.format(d11));
            arrayList.add(dVar4);
            fFloatValue4 = Float.valueOf(decimalFormat.format(d11)).floatValue() + 0.2f;
        }
        float fFloatValue5 = Float.valueOf("5").floatValue();
        while (fFloatValue5 <= Float.valueOf("35").floatValue()) {
            double d12 = fFloatValue5;
            String str4 = decimalFormat.format(d12);
            com.android.camera.data.data.d dVar5 = new com.android.camera.data.data.d();
            dVar5.f12793c = -1;
            dVar5.d = -1;
            dVar5.e = -1;
            dVar5.f12794f = -1;
            dVar5.f12797i = -1;
            dVar5.f12798j = -1;
            dVar5.f12799k = -1;
            dVar5.f12814z = 0;
            dVar5.f12804p = str4;
            dVar5.f12810v = application.getString(O9.f.street_far_desc, decimalFormat.format(d12));
            arrayList.add(dVar5);
            fFloatValue5 = Float.valueOf(decimalFormat.format(d12)).floatValue() + 3.0f;
        }
        this.mItems = Collections.unmodifiableList(arrayList);
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_street_mode_key";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigStreet";
    }

    public final boolean h() {
        return getComponentValue(this.mCurrentMode).equals(SessionDescription.SUPPORTED_SDP_VERSION);
    }

    public final void i() {
        float[] fArr;
        if (this.b == -1) {
            this.b = F3.f.T().x();
        }
        C0996g c0996gO = F3.f.T().O(this.b);
        if (c0996gO == null) {
            fArr = new float[0];
        } else {
            if (c0996gO.f7199S5 == null) {
                float[] fArr2 = (float[]) d6.K.g(c0996gO.d, C2215h.f20965R3, 47806);
                if (fArr2 == null || fArr2.length <= 1) {
                    Log.d("CameraCapabilities", "com.xiaomi.sensor.info.depthOfField invalid ,used default value ", new Object[0]);
                    c0996gO.f7199S5 = new float[0];
                } else {
                    float f10 = fArr2[0];
                    if (f10 == 0.0f && fArr2.length >= 3) {
                        fArr2 = new float[]{f10, fArr2[1], fArr2[2]};
                    } else if (f10 == 0.0f || fArr2.length <= 3 || fArr2.length % 3 != 0) {
                        Log.d("CameraCapabilities", "com.xiaomi.sensor.info.depthOfField invalid ,used default value ", new Object[0]);
                        fArr2 = new float[0];
                    }
                    c0996gO.f7199S5 = fArr2;
                }
            }
            fArr = c0996gO.f7199S5;
        }
        if (fArr == null || fArr.length == 0 || fArr.length > 3) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.e.getClass();
            this.f11256c = null;
            return;
        }
        this.f11256c = fArr;
        if (fArr.length > 3) {
            HashMap map = this.d;
            if (map == null || map.isEmpty()) {
                this.d = new HashMap();
                for (int i10 = 0; i10 < fArr.length / 3; i10++) {
                    int i11 = i10 * 3;
                    this.d.put(Float.valueOf(fArr[i11]), new Range(Float.valueOf(fArr[i11 + 1]), Float.valueOf(fArr[i11 + 2])));
                }
            }
        }
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        return i10 == 225 || i10 == 229;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSwitchOn(int i10) {
        return getComponentValue(i10).equals(SessionDescription.SUPPORTED_SDP_VERSION);
    }

    @Override // com.android.camera.data.data.c
    public final void resetComponentValue(int i10) {
        setComponentValue(i10, SessionDescription.SUPPORTED_SDP_VERSION);
    }
}
