package P5;

import A.C0644w3;
import P5.a1;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import android.util.Pair;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import d6.C2215h;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.IntPredicate;
import s3.InterfaceC3314j;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class c1 {
    public static a1 a(int i10, a1.a aVar, CaptureResult captureResult, boolean z4) {
        ArrayList arrayList;
        a1 a1Var = new a1(aVar);
        a1Var.f6993h = 1;
        boolean z7 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.y0()) {
            int i11 = 0;
            if (z4) {
                a1Var.f6990c = false;
            } else {
                a1Var.f6990c = ((i10 != 163 && !com.android.camera.module.L.m(i10)) || a1Var.b().f6999F || a1Var.b().f6997D || aVar.f7002I || (aVar.f7017a && !aVar.f7033t)) ? false : true;
            }
            if (Z.a.f().f21576u != null) {
                a1.a aVar2 = a1Var.f6992g;
                e6.x xVar = Z.a.f().f21576u;
                xVar.getClass();
                if (captureResult == null) {
                    Log.i("UiRelatedMeta", "getMetaValue: the source CaptureResult  is null and return", new Object[0]);
                    arrayList = null;
                } else {
                    Log.d("UiRelatedMeta", "getMetaValue: from frameNumber " + captureResult.getFrameNumber(), new Object[0]);
                    ArrayList arrayList2 = new ArrayList();
                    while (true) {
                        ArrayList arrayList3 = xVar.b;
                        if (i11 >= arrayList3.size()) {
                            break;
                        }
                        Pair pair = (Pair) arrayList3.get(i11);
                        arrayList2.add(Pair.create((d6.J) pair.first, (byte[]) d6.K.j(captureResult, (d6.J) pair.second, 47806)));
                        i11++;
                    }
                    arrayList = arrayList2;
                }
                aVar2.f7016X = arrayList;
            }
        }
        return a1Var;
    }

    public static void b(a1.a aVar) {
        v9.d dVar;
        if (!((aVar == null || (dVar = aVar.f7019f) == null || (dVar.d() != 2 && aVar.f7019f.d() != 3)) ? false : true)) {
            int iE = Wb.f.e("camera.sr.framecount", com.android.camera.data.data.o.s());
            aVar.f7018c = iE;
            aVar.d = iE;
            Log.d("SnapParamCreater", "fillSRParam: captureNum=" + aVar.f7018c, new Object[0]);
            return;
        }
        if (aVar.f7019f.a() == 3) {
            int iC = aVar.f7019f.c() + aVar.f7019f.b();
            aVar.f7018c = iC;
            aVar.d = iC;
            Log.d("SnapParamCreater", "prepareFusion: captureNum = " + aVar.f7018c, new Object[0]);
            return;
        }
        if (aVar.f7019f.a() != 1) {
            Log.d("SnapParamCreater", "prepareFusion: unknown type: " + aVar.f7019f, new Object[0]);
        } else {
            int iB = aVar.f7019f.b();
            aVar.f7018c = iB;
            aVar.d = iB;
            Log.d("SnapParamCreater", "prepareFusion: captureNum = " + aVar.f7018c, new Object[0]);
        }
    }

    public static int[] c() {
        if (Z.a.f().K()) {
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (c3593b.e.R() != null) {
                return c3593b.e.R();
            }
        }
        boolean z7 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.G();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int d(InterfaceC3314j interfaceC3314j, final a1.a aVar, CaptureResult captureResult, H h10) {
        byte bByteValue;
        int i10;
        boolean z4;
        byte[] bArr;
        Integer num;
        if (h10 == null) {
            Log.e("SnapParamCreater", "handleHdrType: null config", new Object[0]);
            return 0;
        }
        aVar.f7027n = h10.f6668d1 || h10.f6672e1;
        boolean z7 = h10.f6680g0 != 0;
        boolean z10 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        boolean z11 = c3593b.e.g() && z7;
        if (!Wb.g.k(interfaceC3314j.r(), C0998h.e0(interfaceC3314j.r().p()), interfaceC3314j.r().s().f6658b0) || M.h(captureResult) != 1) {
            List<String> list = M.f6804a;
            if (captureResult == null) {
                Log.w("CaptureResultUtil", "getHdrSrDetectedScene, capture result is null", new Object[0]);
            } else {
                Byte b = (Byte) d6.K.j(captureResult, d6.I.f20747R, 57005);
                if (b != null) {
                    bByteValue = b.byteValue();
                }
                i10 = bByteValue != 1 ? 1 : 0;
            }
            bByteValue = 0;
            if (bByteValue != 1) {
            }
        }
        Log.d("SnapParamCreater", C0644w3.i("handleHdrType: hdrSrStatus = ", i10), new Object[0]);
        if (h10.f6593K0.b() && i10 == 1) {
            C0996g c0996gP = interfaceC3314j.r().p();
            Log.d("SnapParamCreater", "handleHdrType: HdrSR", new Object[0]);
            aVar.f7028o = !z11;
            if (c0996gP == null) {
                z4 = false;
            } else {
                if (c0996gP.f7197S3 == null) {
                    d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20926J2;
                    if (c0996gP.B0(j10.b())) {
                        num = (Integer) d6.K.g(c0996gP.d, j10, d6.K.f20871a);
                        Log.d("CameraCapabilities", A.W.e("isHdsrZSLSupported : ", num), new Object[0]);
                    } else {
                        num = null;
                    }
                    c0996gP.f7197S3 = Boolean.valueOf(num != null && num.intValue() == 1);
                }
                if (c0996gP.f7197S3.booleanValue()) {
                    z4 = true;
                }
            }
            aVar.f7029p = z4;
            if (aVar.f7028o) {
                int[] iArrD = M.d(captureResult);
                Log.d("SnapParamCreater", V1.A.g(new StringBuilder("fillHDRSRParam: hdr settings = "), iArrD), new Object[0]);
                byte[] bArrG = M.g(captureResult);
                if (captureResult == null) {
                    Log.w("CaptureResultUtil", "getHdrSrRequestExpandRules, capture result is null", new Object[0]);
                    bArr = new byte[0];
                } else {
                    bArr = (byte[]) d6.K.j(captureResult, d6.I.f20753T, 57005);
                }
                if (bArr != null) {
                    Log.d("SnapParamCreater", "fillHDRSRParam: evExpandRules =" + Arrays.toString(bArr), new Object[0]);
                } else {
                    Log.d("SnapParamCreater", "fillHDRSRParam: no evExpandRules", new Object[0]);
                }
                e6.h hVar = new e6.h(c(), bArrG, true, bArr);
                Log.d("SnapParamCreater", "fillHDRSRParam: hdr ev values = " + hVar, new Object[0]);
                aVar.f7018c = hVar.b;
                int[] iArr = hVar.f21619c;
                aVar.f7030q = iArr;
                if (iArrD == null || iArrD.length < iArr.length) {
                    Log.d("SnapParamCreater", "fillHDRSRParam: illegal hdr settings", new Object[0]);
                    aVar.f7034u = null;
                } else {
                    aVar.f7034u = iArrD;
                }
                int[] iArr2 = aVar.f7030q;
                if (iArr2 != null && iArr2.length > 0) {
                    aVar.f7035v = iArr2[0];
                    aVar.f7036w = (int) Arrays.stream(iArr2).filter(new IntPredicate() { // from class: P5.b1
                        @Override // java.util.function.IntPredicate
                        public final boolean test(int i11) {
                            return i11 != aVar.f7035v;
                        }
                    }).count();
                }
                aVar.d = aVar.f7036w + 1;
            } else {
                b(aVar);
            }
            return 3;
        }
        c3593b.q1();
        c3593b.H1();
        C0996g c0996gP2 = interfaceC3314j.r().p();
        aVar.f7037x = interfaceC3314j.r().u1(c0996gP2);
        boolean z12 = h10.f6680g0 != 0;
        if ((c3593b.e.g() && z12) || (c3593b.e.p1() > 0 && interfaceC3314j.r().f6960n)) {
            Log.d("SnapParamCreater", "fillHDRParam: user mfnr capture since ev changed or support HdrDegradeMFNR! ", new Object[0]);
            aVar.f7037x = true;
        }
        Log.d("SnapParamCreater", "fillHDRParam: singleFrameHDR = " + aVar.f7037x, new Object[0]);
        aVar.f7033t = M.o(captureResult);
        Log.d("SnapParamCreater", "fillHDRParam: isZslHdrEnable = " + aVar.f7033t, new Object[0]);
        int[] iArrD2 = M.d(captureResult);
        Log.d("SnapParamCreater", V1.A.g(new StringBuilder("fillHDRParam: requestSettings = "), iArrD2), new Object[0]);
        if (aVar.f7037x) {
            aVar.f7034u = null;
            aVar.f7018c = 1;
            aVar.d = 1;
            if (c3593b.e.g() && z12) {
                aVar.f7030q = new int[]{h10.f6680g0};
            } else {
                aVar.f7030q = new int[]{0};
            }
        } else {
            e6.h hVar2 = new e6.h(M.g(captureResult), c());
            aVar.f7038y = hVar2.f21618a;
            int i11 = hVar2.b;
            aVar.f7018c = i11;
            aVar.d = i11;
            int[] iArr3 = hVar2.f21619c;
            aVar.f7030q = iArr3;
            if (iArrD2 == null || iArrD2.length < iArr3.length) {
                Log.d("SnapParamCreater", "fillHDRParam: illegal hdr settings", new Object[0]);
                aVar.f7034u = null;
            } else {
                aVar.f7034u = iArrD2;
            }
        }
        aVar.f7031r = M.f(captureResult);
        aVar.f7032s = M.e(captureResult);
        StringBuilder sb2 = new StringBuilder("prepareHdr: scene = ");
        sb2.append(aVar.f7031r);
        sb2.append(",adrc = ");
        sb2.append(aVar.f7032s);
        sb2.append(",EvValue = ");
        int[] iArr4 = aVar.f7030q;
        sb2.append(iArr4 != null ? Arrays.toString(iArr4) : null);
        Log.d("SnapParamCreater", sb2.toString(), new Object[0]);
        if (C0998h.N2(c0996gP2)) {
            aVar.f6994A = L.e(c0996gP2, captureResult);
        }
        aVar.f6995B = L.g(c0996gP2, captureResult);
        return 1;
    }

    @JacocoForceIgnore
    public static e6.t e(a1 a1Var, CaptureResult captureResult) {
        byte[] bArrI = a1Var.f6992g.f7003J;
        if (bArrI == null) {
            bArrI = M.i(captureResult);
        }
        String strA = Wb.f.a("camera.debug.superlowlight");
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        return e6.t.a(bArrI, strA, c3593b.e.P0(Z.a.f().K()));
    }
}
