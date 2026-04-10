package C3;

import A.C0589l2;
import A.C0630u;
import A.C0644w3;
import A.C0654y3;
import A.InterfaceC0545c3;
import A.N2;
import A3.C0713o;
import P5.C0998h;
import V3.InterfaceC1087o0;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import androidx.annotation.NonNull;
import b0.D0;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.module.BaseModule;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import e6.C2257a;
import e6.C2258b;
import e6.C2259c;
import e6.i;
import e6.k;
import f0.C2308j;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class c0 extends B3.j<BaseModule> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public InterfaceC0545c3 f1435g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1436h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1437i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1438j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Rect f1439k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList f1440l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public MeteringRectangle[] f1441m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f1442n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float[] f1443o;

    @Override // B3.d
    public final void a() {
    }

    @Override // B3.d
    public final void b() {
        com.android.camera.module.K moduleCallback = this.f1067a.getModuleCallback();
        if (moduleCallback == null) {
            return;
        }
        if ((!this.f1067a.isDoingAction() || this.f1067a.getModuleIndex() == 162) && this.f1067a.getModuleIndex() != 166 && IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.debug.afRegion_view"))) {
            InterfaceC1087o0.impl().ifPresent(new C0713o(this, 3));
        }
        moduleCallback.x2(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.debug.debugInfo_view")) ? this.f1442n : "");
        moduleCallback.Ma(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.debug.ois.info")) ? this.f1443o : null);
    }

    @Override // B3.d
    public final boolean c() {
        return true;
    }

    @Override // B3.d
    public final int d() {
        return 30;
    }

    @Override // B3.d
    @NonNull
    @JacocoForceIgnore
    public final String f() {
        return "PreviewDebugInfo";
    }

    @Override // B3.d
    public final boolean g() {
        if (!IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.enable.log"))) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        this.f1440l = arrayList;
        arrayList.add(new B3.h("camera.preview.debug.xp_content"));
        this.f1440l.add(new B3.h("camera.feature.trackFocus.debug"));
        this.f1440l.add(new B3.h("camera.feature.cinematicFocus.debug"));
        this.f1435g = (InterfaceC0545c3) Optional.ofNullable(this.f1067a.getModuleCallback()).map(new C0630u(7)).orElse(null);
        this.f1436h = C0998h.J3(this.b);
        this.f1437i = C0998h.j(this.b);
        this.f1438j = C0998h.k(this.b);
        this.f1439k = C0998h.d(this.b);
        return true;
    }

    @Override // B3.d
    public final boolean h() {
        return true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0b44  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0ba9  */
    /* JADX WARN: Type inference failed for: r4v113, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v91 */
    /* JADX WARN: Type inference failed for: r8v92 */
    /* JADX WARN: Type inference failed for: r8v93 */
    @Override // B3.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(CaptureResult captureResult) {
        String str;
        String str2;
        String string;
        C2258b c2258b;
        boolean z4;
        char c6;
        float[] fArr;
        int i10;
        k.a aVarA;
        String str3;
        int[] iArrG;
        Byte b;
        byte[] bArr;
        C2259c c2259cB;
        C2259c c2259cB2;
        C2259c c2259cB3;
        int i11;
        e6.m mVar;
        Float f10;
        float f11;
        float f12;
        MeteringRectangle[] meteringRectangleArr;
        e6.n nVar;
        Rect rect;
        BaseModule baseModule = this.f1067a;
        B3.h hVar = (B3.h) this.f1440l.get(0);
        String debugInfo = baseModule.getDebugInfo();
        hVar.getClass();
        if (debugInfo == null) {
            debugInfo = "";
        }
        hVar.b = debugInfo;
        if (this.f1435g != null) {
            int iL = baseModule.getCameraManager().l();
            Rect rect2 = this.f1439k;
            int iB = this.f1435g.b();
            int iA = this.f1435g.a();
            boolean z7 = P5.L.f6802a;
            Rect rect3 = new Rect();
            RectF rectF = new RectF();
            Matrix matrix = new Matrix();
            Matrix matrix2 = new Matrix();
            Rect rect4 = (Rect) d6.K.j(captureResult, d5.l.f20675a, 47806);
            int[] iArr = (int[]) d6.K.j(captureResult, d5.l.f20681j, 47806);
            Integer num = (Integer) d6.K.j(captureResult, d5.l.e, 47806);
            if (rect4 != null) {
                rect3.set(rect4);
            } else {
                if (iArr != null) {
                    int i12 = iArr[0];
                    str = "";
                    int i13 = iArr[1];
                    rect3.set(i12, i13, i12 + iArr[2], iArr[3] + i13);
                }
                if (rect3.isEmpty()) {
                    Integer num2 = (Integer) d6.K.j(captureResult, d5.l.b, 57005);
                    Hg.g.E(matrix, rect2, (num2 == null || num2.intValue() != 1) ? Wb.g.h(rect2, captureResult) : Xb.H.e(rect2, (Rect) captureResult.getRequest().get(CaptureRequest.SCALER_CROP_REGION)));
                    rect = rect3;
                    Hg.g.C(matrix2, iL, iB, iA, iB / 2, iA / 2, rect2.width(), rect2.height());
                    rectF.set(rect);
                    matrix.mapRect(rectF);
                    matrix2.mapRect(rectF);
                    rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                } else {
                    rect = rect3;
                }
                str2 = "type: " + num + " | size: " + rect.width() + " x " + rect.height() + "\n\t | rect: " + rect.flattenToString();
            }
            str = "";
            if (rect3.isEmpty()) {
            }
            str2 = "type: " + num + " | size: " + rect.width() + " x " + rect.height() + "\n\t | rect: " + rect.flattenToString();
        } else {
            str = "";
            str2 = null;
        }
        B3.h hVar2 = (B3.h) this.f1440l.get(1);
        hVar2.getClass();
        if (str2 == null) {
            str2 = str;
        }
        hVar2.b = str2;
        if (this.f1435g != null) {
            int iL2 = baseModule.getCameraManager().l();
            Rect rect5 = this.f1439k;
            int iB2 = this.f1435g.b();
            int iA2 = this.f1435g.a();
            boolean z10 = P5.L.f6802a;
            Float[] fArr2 = (Float[]) d6.K.j(captureResult, d5.l.f20678g, 47806);
            if (fArr2 == null) {
                string = "null";
            } else {
                Rect rect6 = new Rect(Math.round(fArr2[0].floatValue()), Math.round(fArr2[1].floatValue()), Math.round(fArr2[2].floatValue() + fArr2[0].floatValue()), Math.round(fArr2[3].floatValue() + fArr2[1].floatValue()));
                RectF rectF2 = new RectF();
                Matrix matrix3 = new Matrix();
                Matrix matrix4 = new Matrix();
                Integer num3 = (Integer) d6.K.j(captureResult, d5.l.b, 57005);
                Hg.g.E(matrix3, rect5, (num3 == null || num3.intValue() != 1) ? Wb.g.h(rect5, captureResult) : Xb.H.e(rect5, (Rect) captureResult.getRequest().get(CaptureRequest.SCALER_CROP_REGION)));
                Hg.g.C(matrix4, iL2, iB2, iA2, iB2 / 2, iA2 / 2, rect5.width(), rect5.height());
                rectF2.set(rect6);
                matrix3.mapRect(rectF2);
                matrix4.mapRect(rectF2);
                rect6.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                int i14 = rect6.bottom - rect6.top;
                if (i14 <= 0) {
                    i14 = 0;
                }
                int i15 = rect6.right - rect6.left;
                if (i15 <= 0) {
                    i15 = 0;
                }
                StringBuilder sbB = C0589l2.b(i15, i14, " rect: width = ", "  height = ", "\n   type: ");
                sbB.append(Math.round(fArr2[6].floatValue()));
                string = sbB.toString();
            }
        } else {
            string = null;
        }
        B3.h hVar3 = (B3.h) this.f1440l.get(2);
        hVar3.getClass();
        if (string == null) {
            string = str;
        }
        hVar3.b = string;
        ArrayList<B3.h> arrayList = this.f1440l;
        int i16 = this.f1437i;
        int i17 = this.f1438j;
        P5.H h10 = this.f1067a.getCameraManager().N().f6521a;
        StringBuilder sb2 = new StringBuilder();
        C2257a c2257aA = P5.M.a(captureResult, i16, i17);
        byte[] bArr2 = (byte[]) d6.K.j(captureResult, d6.I.f20762W, 47806);
        if (C3594c.f29865k) {
            if (bArr2 == null) {
                c2258b = null;
            } else {
                ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr2).order(ByteOrder.nativeOrder());
                c2258b = new C2258b(byteBufferOrder.getInt(), byteBufferOrder.getInt(), new C2258b.a());
            }
        } else if (bArr2 == null || bArr2.length < 920) {
            Locale locale = Locale.ENGLISH;
            Log.d("AFFrameControl", C0644w3.i("Expected size should be 920, but got: ", bArr2 == null ? 0 : bArr2.length), new Object[0]);
            c2258b = null;
        } else {
            ByteBuffer byteBufferOrder2 = ByteBuffer.wrap(bArr2).order(ByteOrder.nativeOrder());
            C2258b.a aVar = new C2258b.a();
            for (int i18 = 0; i18 < 4; i18++) {
                byteBufferOrder2.getInt();
            }
            int i19 = byteBufferOrder2.getInt();
            int i20 = byteBufferOrder2.getInt();
            for (int i21 = 0; i21 < 47; i21++) {
                byteBufferOrder2.getInt();
            }
            for (int i22 = 0; i22 < 24; i22++) {
                byteBufferOrder2.getShort();
            }
            byteBufferOrder2.getInt();
            byteBufferOrder2.getFloat();
            aVar.f21605a = byteBufferOrder2.getInt();
            for (int i23 = 0; i23 < 32; i23++) {
                aVar.b[i23] = byteBufferOrder2.getFloat();
            }
            for (int i24 = 0; i24 < 32; i24++) {
                aVar.f21606c[i24] = byteBufferOrder2.getFloat();
            }
            for (int i25 = 0; i25 < 32; i25++) {
                aVar.d[i25] = byteBufferOrder2.getFloat();
            }
            byteBufferOrder2.getLong();
            for (int i26 = 0; i26 < 32; i26++) {
                aVar.e[i26] = byteBufferOrder2.getLong();
            }
            c2258b = new C2258b(i19, i20, aVar);
        }
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.debug.show_SFE"))) {
            ?? sb3 = new StringBuilder("sfe : ");
            List<String> list = P5.M.f6804a;
            byte[] bArr3 = (byte[]) d6.K.j(captureResult, d6.I.f20780b2, 47806);
            if (bArr3 == null || bArr3.length < 36) {
                Locale locale2 = Locale.ENGLISH;
                Log.d("SFEParameter", C0644w3.i("Expected size should be 36, but got: ", bArr3 == null ? 0 : bArr3.length), new Object[0]);
                nVar = null;
            } else {
                ByteBuffer byteBufferOrder3 = ByteBuffer.wrap(bArr3).order(ByteOrder.nativeOrder());
                nVar = new e6.n(byteBufferOrder3.getInt(), byteBufferOrder3.getFloat(), new float[]{byteBufferOrder3.getFloat(), byteBufferOrder3.getFloat()}, new float[]{byteBufferOrder3.getFloat(), byteBufferOrder3.getFloat()}, byteBufferOrder3.getLong(), byteBufferOrder3.getFloat());
            }
            sb3.append(nVar);
            C0654y3.a(sb3.toString(), sb2);
        }
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.debug.show_shortGain")) && c2257aA != null) {
            C0654y3.a("short gain : " + c2257aA.f21600a[0].b, sb2);
        }
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.debug.show_adrcGain"))) {
            if (c2257aA != null) {
                C2257a.C0295a[] c0295aArr = c2257aA.f21600a;
                float f13 = c2257aA.b;
                if (f13 != 0.0f) {
                    C0654y3.a("adrc gain : " + f13, sb2);
                } else {
                    C0654y3.a("adrc gain : " + (c0295aArr[2].f21602c / c0295aArr[0].f21602c), sb2);
                }
            }
            C0654y3.a("framenumber : " + captureResult.getFrameNumber(), sb2);
        }
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.debug.show_afRegion")) && (meteringRectangleArr = (MeteringRectangle[]) captureResult.get(CaptureResult.CONTROL_AF_REGIONS)) != null) {
            C0654y3.a("af region : " + meteringRectangleArr[0].getRect().toString(), sb2);
        }
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.debug.show_exposureTime")) && c2257aA != null) {
            C0654y3.a("exposure time : " + (c2257aA.f21600a[0].f21601a / 1.0E9f) + "s", sb2);
        }
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.debug.show_frameLuma"))) {
            List<String> list2 = P5.M.f6804a;
            Float f14 = (Float) d6.K.j(captureResult, d6.I.f20752S1, 47806);
            float fFloatValue = f14 == null ? 0.0f : f14.floatValue();
            byte[] bArr4 = (byte[]) d6.K.j(captureResult, d6.I.f20758U1, 47806);
            if (bArr4 == null) {
                f11 = 0.0f;
            } else {
                ByteBuffer byteBufferOrder4 = ByteBuffer.allocateDirect(bArr4.length).order(ByteOrder.LITTLE_ENDIAN);
                byteBufferOrder4.put(bArr4, 0, 4);
                byteBufferOrder4.rewind();
                f11 = byteBufferOrder4.getFloat();
            }
            byte[] bArr5 = (byte[]) d6.K.j(captureResult, d6.I.f20764W1, 47806);
            if (bArr5 == null) {
                f12 = 0.0f;
            } else {
                ByteBuffer byteBufferOrder5 = ByteBuffer.allocateDirect(bArr5.length).order(ByteOrder.LITTLE_ENDIAN);
                byteBufferOrder5.put(bArr5, 0, 4);
                byteBufferOrder5.rewind();
                f12 = byteBufferOrder5.getFloat();
            }
            C0654y3.a("frameLuma value : " + fFloatValue, sb2);
            C0654y3.a("faceConfidence value : " + f11, sb2);
            C0654y3.a("faceLuma value : " + f12, sb2);
        }
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.debug.show_iso"))) {
            Integer num4 = (Integer) captureResult.get(CaptureResult.SENSOR_SENSITIVITY);
            Integer num5 = (Integer) captureResult.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST);
            if (num4 != null && num5 != null) {
                C0654y3.a("iso : " + Integer.valueOf((num5.intValue() / 100) * num4.intValue()), sb2);
            }
        }
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.debug.show_afMode"))) {
            C0654y3.a("af mode : " + captureResult.get(CaptureResult.CONTROL_AF_MODE), sb2);
        }
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.debug.show_afStatus"))) {
            C0654y3.a("af state : " + captureResult.get(CaptureResult.CONTROL_AF_STATE), sb2);
        }
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.debug.show_afLensPosition")) && c2258b != null) {
            C0654y3.a("af lens position : " + (c2258b.b == 0 ? String.valueOf(c2258b.f21603a) : str), sb2);
        }
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.debug.show_distance")) && (f10 = (Float) captureResult.get(CaptureResult.LENS_FOCUS_DISTANCE)) != null) {
            C0654y3.a("distance : " + f10, sb2);
            C0654y3.a("distance(m) : " + (1.0f / f10.floatValue()), sb2);
        }
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.debug.show_gyro")) && c2258b != null) {
            int i27 = 0;
            while (true) {
                C2258b.a aVar2 = c2258b.f21604c;
                if (i27 >= aVar2.f21605a) {
                    break;
                }
                C0654y3.a("gyro : x: " + aVar2.b[i27] + ", y: " + aVar2.f21606c[i27] + ", z: " + aVar2.d[i27], sb2);
                i27++;
            }
        }
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.debug.asd_info"))) {
            List<String> list3 = P5.M.f6804a;
            byte[] bArr6 = (byte[]) d6.K.j(captureResult, d6.I.f20723I0, 47806);
            if (bArr6 != null) {
                C0654y3.a(new String(bArr6), sb2);
            }
        }
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.debug.sunset_info"))) {
            C0654y3.a("sunrise:" + new SimpleDateFormat("yyyy/MM/dd HH:mm:ss.SSS", Locale.getDefault()).format(new Date(Long.parseLong(String.valueOf(h10.f6587I2 * 1000)))) + "\nsunset:" + new SimpleDateFormat("yyyy/MM/dd HH:mm:ss.SSS", Locale.getDefault()).format(new Date(Long.parseLong(String.valueOf(h10.f6591J2 * 1000)))), sb2);
        }
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.debug.sat_info"))) {
            List<String> list4 = P5.M.f6804a;
            byte[] bArr7 = (byte[]) d6.K.j(captureResult, d6.I.f20720H0, 47806);
            if (bArr7 != null) {
                C0654y3.a(new String(bArr7), sb2);
            }
        }
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.debug.af_info"))) {
            List<String> list5 = P5.M.f6804a;
            byte[] bArr8 = (byte[]) d6.K.j(captureResult, d6.I.f20725J0, 47806);
            if (bArr8 != null) {
                C0654y3.a(new String(bArr8), sb2);
            }
        }
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.debug.motionVelocity"))) {
            List<String> list6 = P5.M.f6804a;
            byte[] bArr9 = (byte[]) d6.K.j(captureResult, d6.I.f20849u1, 57005);
            if (bArr9 == null || bArr9.length < 24) {
                Locale locale3 = Locale.ENGLISH;
                i11 = 0;
                Log.w("MiMotionVelocity", C0644w3.i("Expected size should be 24, but got: ", bArr9 == null ? 0 : bArr9.length), new Object[0]);
                mVar = null;
            } else {
                ByteBuffer byteBufferOrder6 = ByteBuffer.wrap(bArr9).order(ByteOrder.nativeOrder());
                float f15 = byteBufferOrder6.getFloat();
                float f16 = byteBufferOrder6.getFloat();
                float f17 = byteBufferOrder6.getFloat();
                float f18 = byteBufferOrder6.getFloat();
                float f19 = byteBufferOrder6.getFloat();
                float f20 = byteBufferOrder6.getFloat();
                mVar = new e6.m();
                mVar.f21629a = f15;
                mVar.b = f16;
                mVar.f21630c = f17;
                mVar.d = f18;
                mVar.e = f19;
                mVar.f21631f = f20;
                i11 = 0;
            }
            Log.d("CaptureResultUtil", "getMiMotionVelocity: " + mVar, new Object[i11]);
            if (mVar != null) {
                Log.d("PreviewDebugInfoUtils", mVar.toString(), new Object[i11]);
                C0654y3.a("velocity: " + mVar, sb2);
                C0654y3.a("exp: " + captureResult.get(CaptureResult.SENSOR_EXPOSURE_TIME), sb2);
            }
        }
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.debug.awb_cct")) && (c2259cB3 = P5.M.b(captureResult)) != null) {
            StringBuilder sb4 = new StringBuilder("awb_cct:");
            int i28 = c2259cB3.d;
            sb4.append(i28);
            Log.d("PreviewDebugInfoUtils", sb4.toString(), new Object[0]);
            C0654y3.a("awb cct : " + i28, sb2);
        }
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.debug.awb_gain")) && (c2259cB2 = P5.M.b(captureResult)) != null) {
            C0654y3.a("awb RGain: " + c2259cB2.f21607a + " GGain: " + c2259cB2.b + " BGain: " + c2259cB2.f21608c, sb2);
        }
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.debug.awb_flicker")) && (c2259cB = P5.M.b(captureResult)) != null) {
            StringBuilder sb5 = new StringBuilder("awb_flicker:");
            float f21 = c2259cB.e;
            sb5.append(f21);
            Log.d("PreviewDebugInfoUtils", sb5.toString(), new Object[0]);
            C0654y3.a("awb flicker: " + f21, sb2);
        }
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.debug.aec_lux"))) {
            List<String> list7 = P5.M.f6804a;
            Float f22 = (Float) d6.K.j(captureResult, d6.I.L, 47806);
            float fFloatValue2 = f22 == null ? 0.0f : f22.floatValue();
            Log.d("PreviewDebugInfoUtils", A.S.e(fFloatValue2, "aec lux:"), new Object[0]);
            C0654y3.a("aec lux : " + fFloatValue2, sb2);
        }
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.debug.bv"))) {
            List<String> list8 = P5.M.f6804a;
            float fIntValue = ((Integer) d6.K.j(captureResult, d6.I.f20732M, 47806)) != null ? r3.intValue() : 0.0f;
            Log.d("PreviewDebugInfoUtils", A.S.e(fIntValue, "bv:"), new Object[0]);
            C0654y3.a("bv : " + fIntValue, sb2);
        }
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.debug.aperture"))) {
            Float f23 = (Float) captureResult.get(CaptureResult.LENS_APERTURE);
            if (f23 != null) {
                Log.d("PreviewDebugInfoUtils", "aperture apertureFnum:" + f23, new Object[0]);
                C0654y3.a("aperture apertureFnum : " + f23, sb2);
            }
            if (((C2308j) Z.a.i().v(C2308j.class)).f21857d0) {
                List<String> list9 = P5.M.f6804a;
                Byte b4 = (Byte) d6.K.j(captureResult, d6.I.g2, 47806);
                byte bByteValue = b4 == null ? (byte) 0 : b4.byteValue();
                Log.d("PreviewDebugInfoUtils", C0644w3.i("aperture mode:", bByteValue), new Object[0]);
                C0654y3.a("aperture mode : " + ((int) bByteValue), sb2);
                Byte b10 = (Byte) d6.K.j(captureResult, d6.I.f20800h2, 47806);
                byte bByteValue2 = b10 == null ? (byte) 0 : b10.byteValue();
                Log.d("PreviewDebugInfoUtils", C0644w3.i("aperture apertureLock:", bByteValue2), new Object[0]);
                C0654y3.a("aperture apertureLock : " + ((int) bByteValue2), sb2);
                Byte b11 = (Byte) d6.K.j(captureResult, d6.I.f20808j2, 47806);
                byte bByteValue3 = b11 == null ? (byte) 0 : b11.byteValue();
                Log.d("PreviewDebugInfoUtils", C0644w3.i("continual ApertureMode:", bByteValue3), new Object[0]);
                C0654y3.a("continualApertureMode : " + ((int) bByteValue3), sb2);
            }
            if (((D0) Z.a.a().v(D0.class)).f11192h) {
                List<String> list10 = P5.M.f6804a;
                Byte b12 = (Byte) d6.K.j(captureResult, d6.I.f20804i2, 47806);
                byte bByteValue4 = b12 == null ? (byte) 0 : b12.byteValue();
                Log.d("PreviewDebugInfoUtils", C0644w3.i("exposure mode:", bByteValue4), new Object[0]);
                C0654y3.a("exposure mode : " + ((int) bByteValue4), sb2);
            }
        }
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.debug.laser_dist"))) {
            List<String> list11 = P5.M.f6804a;
            if (captureResult == null) {
                LogC.v("CaptureResultUtil", "getLaserDist, capture result is null", new Object[0]);
                bArr = null;
            } else {
                bArr = (byte[]) d6.K.j(captureResult, d6.I.f20695A1, 57005);
            }
            if (bArr != null) {
                StringBuilder sbJ = A.N.j("PreviewDebugInfoUtils", "laser dist:" + Arrays.toString(bArr), new Object[0], "laser dist:");
                sbJ.append(Arrays.toString(bArr));
                C0654y3.a(sbJ.toString(), sb2);
            }
        }
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.debug.show_miAiTof"))) {
            List<String> list12 = P5.M.f6804a;
            if (captureResult == null) {
                LogC.v("CaptureResultUtil", "getLaserDist, capture result is null", new Object[0]);
                b = null;
            } else {
                b = (Byte) d6.K.j(captureResult, d6.I.f20699B1, 57005);
            }
            if (b != null) {
                Log.d("PreviewDebugInfoUtils", "miAiTof :" + b, new Object[0]);
                C0654y3.a("miAiTof :" + b, sb2);
            }
        }
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.debug.show_timestamp"))) {
            String str4 = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss.SSS", Locale.CHINESE).format(new Date());
            Log.d("PreviewDebugInfoUtils", N2.g("timeStamp :", str4), new Object[0]);
            C0654y3.a("timeStamp :" + str4, sb2);
        }
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.debug.show_hdrTrigger"))) {
            int iH = P5.M.h(captureResult);
            byte[] bArrG = P5.M.g(captureResult);
            if (Z.a.f().K()) {
                boolean z11 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                if (c3593b.e.R() != null) {
                    iArrG = c3593b.e.R();
                } else {
                    boolean z12 = C3593b.f29847h;
                    iArrG = C3593b.C0436b.f29857a.e.G();
                }
                C0654y3.a("HDR:" + iH + ", EV:" + new e6.h(bArrG, iArrG), sb2);
            }
        }
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.debug.show_nightTrigger"))) {
            i.a[] aVarArrA = e6.i.a(captureResult);
            if (aVarArrA != null) {
                for (i.a aVar3 : aVarArrA) {
                    if (aVar3.f21620a == 3) {
                        int i29 = aVar3.b >> 8;
                        z4 = true;
                        if (i29 == 1) {
                            str3 = "SE";
                            c6 = 2;
                        } else {
                            c6 = 2;
                            str3 = i29 == 2 ? "ELL" : "off";
                        }
                        if ("off".equals(str3) && P5.M.j(captureResult)) {
                            str3 = "LLS";
                        }
                        C0654y3.a("night-mode:".concat(str3), sb2);
                    }
                }
                z4 = true;
                c6 = 2;
                if ("off".equals(str3)) {
                    str3 = "LLS";
                }
                C0654y3.a("night-mode:".concat(str3), sb2);
            } else {
                z4 = true;
                c6 = 2;
                if ("off".equals(str3)) {
                }
                C0654y3.a("night-mode:".concat(str3), sb2);
            }
        } else {
            z4 = true;
            c6 = 2;
        }
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.debug.AsdAFResult")) && (aVarA = e6.k.a((byte[]) d6.K.j(captureResult, d6.I.f20862y0, 47806))) != null) {
            C0654y3.a("AsdAFResult:" + aVarA, sb2);
        }
        for (B3.h hVar4 : arrayList) {
            String str5 = hVar4.f1069a;
            String str6 = hVar4.b;
            if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a(str5))) {
                ?? r82 = -1;
                r82 = -1;
                r82 = -1;
                r82 = -1;
                switch (str5.hashCode()) {
                    case -1824208365:
                        if (str5.equals("camera.feature.trackFocus.debug")) {
                            r82 = 0;
                        }
                        break;
                    case -227269727:
                        if (str5.equals("camera.feature.cinematicFocus.debug")) {
                            r82 = z4;
                        }
                        break;
                    case 596727996:
                        if (str5.equals("camera.preview.debug.xp_content")) {
                            r82 = c6;
                        }
                        break;
                }
                switch (r82) {
                    case 0:
                        C0654y3.a("track focus info: ".concat(str6), sb2);
                        continue;
                    case 1:
                        C0654y3.a("cinematic focus info: ".concat(str6), sb2);
                        continue;
                    case 2:
                        List<String> list13 = P5.M.f6804a;
                        byte[] bArr10 = (byte[]) d6.K.j(captureResult, d6.I.f20802i0, 57005);
                        if (bArr10 == null) {
                            bArr10 = (byte[]) d6.K.j(captureResult, d6.I.f20798h0, 57005);
                        }
                        if (bArr10 == null || bArr10.length <= 0) {
                            i10 = 0;
                        } else {
                            String str7 = new String(bArr10);
                            i10 = 0;
                            Log.i("PreviewDebugInfoUtils", "exifString:".concat(str7), new Object[0]);
                            C0654y3.a(str7, sb2);
                        }
                        Log.i("PreviewDebugInfoUtils", "exifInfoString:".concat(str6), new Object[i10]);
                        C0654y3.a(str6, sb2);
                        continue;
                }
            }
        }
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("persist.vendor.camera.EnableShowCatchlogInfo"))) {
            List<String> list14 = P5.M.f6804a;
            byte[] bArr11 = (byte[]) d6.K.j(captureResult, d6.I.f20704C2, 47806);
            if (bArr11 != null) {
                C0654y3.a(new String(bArr11), sb2);
            }
        }
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.debug.screen.info"))) {
            List<String> list15 = P5.M.f6804a;
            String str8 = (String) d6.K.j(captureResult, d6.I.f20708D2, 47806);
            Log.d("PreviewDebugInfoUtils", N2.g("debug info: ", str8), new Object[0]);
            C0654y3.a("debug info : " + str8, sb2);
        }
        this.f1442n = sb2.toString();
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.debug.ois.info"))) {
            fArr = (float[]) captureResult.get(CaptureResult.LENS_INTRINSIC_CALIBRATION);
            Log.d("PreviewDebugInfoUtils", A.O.d(new StringBuilder("ois info: "), fArr), new Object[0]);
        } else {
            fArr = null;
        }
        this.f1443o = fArr;
    }

    @Override // B3.j
    public final void q() {
        n(CaptureResult.CONTROL_AF_REGIONS);
    }

    @Override // B3.j
    public final void s() {
        this.f1441m = (MeteringRectangle[]) r(0, null);
    }
}
