package f0;

import A.B2;
import A.C0630u;
import A.C0644w3;
import P5.C0996g;
import P5.C0998h;
import android.hardware.camera2.CameraCharacteristics;
import androidx.annotation.NonNull;
import androidx.core.math.MathUtils;
import androidx.exifinterface.media.ExifInterface;
import b0.C1309l0;
import b0.C1326u0;
import b0.X0;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import d6.C2215h;
import f0.w0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.xmlbeans.XmlOptions;
import s0.C3290b;
import w7.C3593b;
import w9.C3596a;

/* JADX INFO: renamed from: f0.E, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2292E extends com.android.camera.data.data.c implements w0, com.android.camera.data.data.r<String, String> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String[] f21752j = {"1.0", "1.1", "1.2", XmlOptions.GENERATE_JAVA_14, "1.6", "1.8", "2.0", "2.2", "2.5", "2.8", "3.2", "3.5", "4.0", "4.5", "5.0", "5.6", "6.3", "7.1", "8.0", "9.0", "10", "11", "13", "14", "16"};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String[] f21753k = {"1.0", XmlOptions.GENERATE_JAVA_14, "2.0", "2.8", "4.0", "5.6", "8.0", "11", "16", "22", "32"};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String[] f21754l = {XmlOptions.GENERATE_JAVA_14, "2.0", "2.8", "4.0", "5.6", "8.0", "11.0", "16.0", "22.0", "32.0"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap<Integer, Float> f21755a;
    public String[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f21756c;
    public float d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f21757f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f21758g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f21759h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f21760i;

    @Override // com.android.camera.data.data.r
    public final boolean a() {
        return this.f21760i;
    }

    @Override // com.android.camera.data.data.r
    public final String b(int i10) {
        return "";
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x033c  */
    @Override // com.android.camera.data.data.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(w0.a aVar) {
        boolean z4;
        Map mapEmptyMap;
        byte[] bArr;
        X0 x02;
        Float value;
        String strA;
        char c6 = 4;
        w0.a aVar2 = aVar;
        this.mCurrentMode = aVar2.f12821a;
        C0996g c0996g = aVar2.f12822c;
        this.mCapabilities = c0996g;
        HashMap<Integer, Float> mapG = c0996g.G();
        C0996g c0996g2 = this.mCapabilities;
        HashMap map = (HashMap) (c0996g2 == null ? Collections.emptyMap() : c0996g2.G());
        if (com.android.camera.data.data.m.g() && C0998h.w1(c0996g2)) {
            C3596a c3596a = ((b0) Z.a.i().v(b0.class)).f21786a;
            this.d = c3596a == null ? 1.0f : c3596a.f29874g;
        } else if (C0998h.v2(c0996g2)) {
            this.d = C0998h.l(c0996g2);
        } else {
            this.d = ((Float) map.getOrDefault(1, Float.valueOf(0.0f))).floatValue();
        }
        if (this.d < 1.0f) {
            if (C0998h.w1(c0996g2)) {
                C3596a c3596a2 = ((b0) Z.a.i().v(b0.class)).f21786a;
                this.d = c3596a2 == null ? 1.0f : c3596a2.f29874g;
            } else {
                this.d = C0998h.L(c0996g2);
            }
        }
        C0996g c0996g3 = this.mCapabilities;
        if (c0996g3 == null) {
            mapEmptyMap = Collections.emptyMap();
            z4 = false;
        } else {
            if (c0996g3.f7277e6 == null) {
                HashMap<Integer, X0> map2 = new HashMap<>();
                if (c0996g3.f7272d6 == null) {
                    d6.J<CameraCharacteristics.Key<byte[]>> j10 = C2215h.f21133x1;
                    if (c0996g3.B0(j10.b())) {
                        bArr = (byte[]) d6.K.g(c0996g3.d, j10, 57005);
                    } else {
                        Log.d("CameraCapabilities", "portraitBokehApertureAbilityMap：PORTRAIT_BOKEH_APERTURE_ABILITY_MAP is not define.", new Object[0]);
                        bArr = null;
                    }
                    if (bArr == null) {
                        bArr = new byte[0];
                    }
                    c0996g3.f7272d6 = bArr;
                }
                byte[] bArr2 = c0996g3.f7272d6;
                if (bArr2 == null || bArr2.length == 0) {
                    z4 = false;
                    Log.d("CameraCapabilities", "portraitBokehApertureAbilityValue is null", new Object[0]);
                } else {
                    float[] fArr = new float[bArr2.length / 132];
                    int length = bArr2.length / 132;
                    int[] iArr = new int[length];
                    int[] iArr2 = new int[bArr2.length / 132];
                    int i10 = 0;
                    int i11 = 0;
                    while (i10 < bArr2.length) {
                        iArr[i11] = bArr2[i10];
                        i10 += 132;
                        i11++;
                    }
                    int i12 = 4;
                    int i13 = 0;
                    while (i12 < bArr2.length) {
                        iArr2[i13] = bArr2[i12];
                        i12 += 132;
                        i13++;
                    }
                    int i14 = 8;
                    int i15 = 0;
                    while (i14 < bArr2.length) {
                        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(bArr2.length).order(ByteOrder.LITTLE_ENDIAN);
                        byteBufferOrder.put(bArr2, i14, 4);
                        byteBufferOrder.rewind();
                        fArr[i15] = byteBufferOrder.getFloat();
                        i14 += 132;
                        i15++;
                    }
                    HashMap<Integer, X0> map3 = new HashMap<>();
                    int i16 = 0;
                    while (i16 < length) {
                        ArrayList arrayList = new ArrayList();
                        int i17 = 0;
                        while (i17 < iArr2[i16]) {
                            ByteBuffer byteBufferOrder2 = ByteBuffer.allocateDirect(bArr2.length).order(ByteOrder.LITTLE_ENDIAN);
                            byteBufferOrder2.put(bArr2, (i17 * 4) + (i16 * 132) + 12, 4);
                            byteBufferOrder2.rewind();
                            arrayList.add(Float.valueOf(byteBufferOrder2.getFloat()));
                            i17++;
                            c6 = 4;
                            length = length;
                        }
                        map3.put(Integer.valueOf(iArr[i16]), new X0(fArr[i16], arrayList));
                        i16++;
                        c6 = c6;
                        length = length;
                    }
                    map2 = map3;
                    z4 = false;
                }
                c0996g3.f7277e6 = map2;
            } else {
                z4 = false;
            }
            mapEmptyMap = c0996g3.f7277e6;
        }
        HashMap map4 = (HashMap) mapEmptyMap;
        this.e = z4;
        this.f21757f = z4;
        this.f21758g = z4;
        this.f21759h = "";
        this.f21760i = z4;
        int i18 = this.mCurrentMode;
        String[] strArr = f21752j;
        int i19 = aVar2.b;
        if (i18 == 171 && C0998h.w1(this.mCapabilities)) {
            l(this.mCurrentMode, i19);
            if (com.android.camera.data.data.v.c0()) {
                this.e = true;
            }
        } else if (i19 == 1) {
            this.f21756c = X0.a(Float.parseFloat(C3593b.C0436b.f29857a.e.S()));
            this.b = strArr;
            if (((C2310l) Z.a.i().v(C2310l.class)).b == 2) {
                this.e = true;
            }
        } else if (com.android.camera.data.data.v.D() && !C0998h.w1(this.mCapabilities)) {
            X0 x03 = (X0) map4.get(Integer.valueOf(Integer.parseInt(com.android.camera.data.data.v.e()) + 1));
            if (x03 != null) {
                strA = x03.f11246a;
            } else {
                boolean z7 = C3593b.f29847h;
                strA = X0.a(Float.parseFloat(C3593b.C0436b.f29857a.e.B()));
            }
            this.f21756c = strA;
            X0 x04 = (X0) map4.get(Integer.valueOf(Integer.parseInt(com.android.camera.data.data.v.e()) + 1));
            this.b = x04 != null ? x04.b : strArr;
        } else if (this.mCurrentMode != 171 || map4.isEmpty()) {
            String strA2 = X0.a(Float.parseFloat(C3593b.C0436b.f29857a.e.B()));
            if (this.d > 0.0f && this.mCurrentMode != 162) {
                if (Z.a.a().g("pref_ultra_wide_bokeh_enabled", false)) {
                    strA2 = XmlOptions.GENERATE_JAVA_14;
                } else {
                    float f10 = this.d;
                    if (f10 != 1.0f) {
                        if (f10 == 2.0f) {
                            strA2 = "2.0";
                        } else if (f10 == 3.0f || f10 == 3.2f) {
                            strA2 = "2.8";
                        }
                    }
                }
            }
            this.f21756c = strA2;
            this.b = strArr;
        } else {
            if (C0998h.v2(this.mCapabilities)) {
                float fJ = com.android.camera.data.data.h.J(this.mCurrentMode);
                C1309l0 c1309l0 = (C1309l0) Z.a.a().v(C1309l0.class);
                if (c1309l0.l(c1309l0.getKey(this.mCurrentMode))) {
                    this.d = fJ;
                }
                float fP = ((b0) Z.a.i().v(b0.class)).p(this.d, Z.a.f().K());
                this.d = fP;
                if (mapG != null) {
                    int iIntValue = 6;
                    for (Map.Entry<Integer, Float> entry : mapG.entrySet()) {
                        Integer key = entry.getKey();
                        if (key.intValue() >= 6 && (value = entry.getValue()) != null && value.floatValue() == fP) {
                            iIntValue = key.intValue();
                        }
                    }
                    x02 = (X0) map4.get(Integer.valueOf(iIntValue));
                } else {
                    x02 = null;
                }
            } else {
                x02 = Z.a.a().g("pref_ultra_wide_bokeh_enabled", false) ? (X0) map4.get(0) : (X0) map4.get(1);
            }
            if (x02 != null) {
                this.f21756c = x02.f11246a;
            } else {
                Log.w(this.TAG, "fNumberParam is null! Can not get default FNumber!", new Object[0]);
            }
            this.b = strArr;
        }
        int i20 = this.mCurrentMode;
        if (i20 == 162 || i20 == 227) {
            C0996g c0996gO = F3.f.T().O(F3.f.T().l());
            if (C0998h.w1(c0996gO)) {
                this.b = (String[]) (c0996gO == null ? null : c0996gO.o()).f29875h.get(0).f29890h.stream().map(new C0630u(27)).toArray(new C1326u0(1));
            } else {
                this.b = strArr;
            }
        }
    }

    @Override // com.android.camera.data.data.r
    public final String e(int i10) {
        return "";
    }

    public final C0996g g() {
        return this.mCapabilities;
    }

    @Override // com.android.camera.data.data.c
    public final String getComponentNextValue(int i10, boolean z4) {
        String componentValue = getComponentValue(i10);
        int i11 = 0;
        while (true) {
            String[] strArr = this.b;
            if (i11 >= strArr.length) {
                return null;
            }
            String str = strArr[i11];
            int iClamp = MathUtils.clamp(z4 ? i11 + 1 : i11 - 1, 0, strArr.length - 1);
            if (str.equals(componentValue)) {
                return this.b[iClamp];
            }
            i11++;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0048  */
    @Override // com.android.camera.data.data.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String getComponentValue(int i10) {
        byte b;
        if (!com.android.camera.data.data.v.u()) {
            return super.getComponentValue(i10);
        }
        String strC = com.android.camera.data.data.v.c();
        switch (strC.hashCode()) {
            case 48:
                b = !strC.equals(SessionDescription.SUPPORTED_SDP_VERSION) ? (byte) -1 : (byte) 3;
                break;
            case 49:
                if (strC.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
                    b = 4;
                    break;
                }
                break;
            case 50:
                if (strC.equals(ExifInterface.GPS_MEASUREMENT_2D)) {
                    b = 2;
                    break;
                }
                break;
            case 51:
                if (strC.equals(ExifInterface.GPS_MEASUREMENT_3D)) {
                    b = 5;
                    break;
                }
                break;
            case 52:
                if (strC.equals("4")) {
                    b = 1;
                    break;
                }
                break;
        }
        return (b == 2 || b == 3) ? "1.2" : (b == 4 || b == 5) ? XmlOptions.GENERATE_JAVA_14 : super.getComponentValue(i10);
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return this.f21756c;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final List<com.android.camera.data.data.d> getItems() {
        return null;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        if (i10 == 171) {
            if (Z.a.a().g("pref_ultra_wide_bokeh_enabled", false)) {
                return "pref_f_number_ultrawide";
            }
            if (com.android.camera.data.data.v.D() && com.android.camera.data.data.m.a() <= 3) {
                return "pref_select_fnumber_by_user_key_" + com.android.camera.data.data.v.e();
            }
            if (this.e) {
                return (!com.android.camera.data.data.v.U() || com.android.camera.data.data.v.t()) ? "pref_f_number_by_beauty_lens_type" : "pref_f_number_beauty_lens_close";
            }
            if (com.android.camera.data.data.m.g() && "1000".equals(com.android.camera.data.data.v.e())) {
                return "pref_f_number_cv_lens_close";
            }
        }
        return C0644w3.i("pref_f_number_", i10);
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningFNumber";
    }

    public final int h() {
        String componentValue = getComponentValue(160);
        List listAsList = Arrays.asList(this.b);
        int iClamp = MathUtils.clamp(((listAsList.contains(componentValue) ? listAsList.indexOf(componentValue) : 0) * 100) / this.b.length, 0, 100);
        int i10 = this.mParentDataItem.i("pref_f_number_progress", iClamp);
        return ((float) Math.abs(i10 - iClamp)) > 100.0f / ((float) this.b.length) ? iClamp : i10;
    }

    public final boolean i(int i10) {
        return Float.parseFloat(getComponentValue(i10)) < 0.0f;
    }

    public final boolean j() {
        if (this.mParentDataItem.g("pref_f_ai_aperture", true) && this.f21758g) {
            if (Z.a.f().g("pref_ai_aperture_key", C0998h.o1(F3.f.T().P()))) {
                return true;
            }
        }
        return false;
    }

    public final String k(int i10) {
        this.mParentDataItem.o(i10, "pref_f_number_progress");
        return this.b[MathUtils.clamp(Math.round((i10 * this.b.length) / 100.0f), 0, this.b.length - 1)];
    }

    @JacocoIgnore(ignore = false, key = "isSupportAvailableBokehNewTag", type = 2)
    public final void l(int i10, int i11) {
        if (i10 == 171 && C0998h.w1(this.mCapabilities)) {
            this.f21757f = true;
            this.f21758g = (i11 == 1 || C3290b.Y()) && this.mCurrentMode == 171 && C0998h.o1(this.mCapabilities);
            ArrayList<w9.b> arrayList = ((b0) Z.a.i().v(b0.class)).f21786a.f29875h;
            float fJ = com.android.camera.data.data.h.J(i10);
            C1309l0 c1309l0 = (C1309l0) Z.a.a().v(C1309l0.class);
            if (!c1309l0.l(c1309l0.getKey(i10))) {
                fJ = this.d;
            }
            int size = arrayList.size();
            int i12 = 0;
            while (true) {
                if (i12 >= size) {
                    i12 = 0;
                    break;
                }
                w9.b bVar = arrayList.get(i12);
                float f10 = bVar.f29886a;
                float f11 = bVar.b;
                if (f10 != f11) {
                    if (fJ >= f10 && fJ <= f11) {
                        break;
                    } else {
                        i12++;
                    }
                } else if (((b0) Z.a.i().v(b0.class)).o(fJ) == f10) {
                    break;
                } else {
                    i12++;
                }
            }
            w9.b bVar2 = arrayList.get(i12);
            this.f21755a = bVar2.f29891i;
            int i13 = Integer.parseInt((i11 == 1 && com.android.camera.data.data.v.c0()) ? com.android.camera.data.data.v.c() : com.android.camera.data.data.v.e());
            Float f12 = this.f21755a.get(Integer.valueOf(i13));
            if (f12 != null) {
                this.f21756c = f12.toString();
            } else {
                this.f21756c = XmlOptions.GENERATE_JAVA_14;
                Log.w(this.TAG, "reInitDataForPortraitBokehNewTag: default fNumber init failed", new Object[0]);
            }
            ArrayList<Float> arrayList2 = bVar2.f29890h;
            this.b = new String[arrayList2.size()];
            for (int i14 = 0; i14 < arrayList2.size(); i14++) {
                this.b[i14] = arrayList2.get(i14) + "";
            }
            if (Wb.f.c("camera.feature.NewPortraitBokehTag", false)) {
                LogC.v(this.TAG, B2.e(i11, i13, "  cameraId = ", "  lenIndex = "), new Object[0]);
                LogC.v(this.TAG, "  mDefaultFNumbersList" + Arrays.toString(this.b), new Object[0]);
                LogC.v(this.TAG, "  mDefaultFNumber " + this.f21756c, new Object[0]);
            }
        }
    }

    public final void m(int i10, String str) {
        if (str != null) {
            this.f21760i = str.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        } else if (str == null) {
            this.f21760i = false;
            this.mParentDataItem.m("pref_f_ai_aperture", false);
            this.f21759h = this.f21756c;
        }
    }
}
