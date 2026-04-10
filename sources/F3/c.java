package F3;

import A.N;
import A.W;
import P5.C0996g;
import V1.A;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.util.SparseArray;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile int[] f2666h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2667i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2668j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2669k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2670l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2671m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2672n;

    @Override // F3.a
    public final synchronized int A() {
        if (isInitialized()) {
            return this.f2667i;
        }
        Log.d("Camera2CompatAdapterCommon", "Warning: getUltraWideCameraId(): #init() failed.", new Object[0]);
        return -1;
    }

    @Override // F3.a
    public final int C(int i10) {
        return -1;
    }

    @Override // F3.a
    public final synchronized int D() {
        if (isInitialized()) {
            return this.f2671m;
        }
        Log.d("Camera2CompatAdapterCommon", "Warning: getMacro2XCameraId(): #init() failed.", new Object[0]);
        return -1;
    }

    @Override // F3.a
    public final synchronized int E(int i10) {
        return i10;
    }

    @Override // F3.a
    public final synchronized int F() {
        if (!isInitialized()) {
            Log.d("Camera2CompatAdapterCommon", "Warning: getSATCameraId(): #init() failed.", new Object[0]);
            return -1;
        }
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        int i10 = C3593b.f29850k;
        if ((i10 == 4) && c3593b.a1() && f.T().M() && V(180)) {
            return 180;
        }
        c3593b.getClass();
        if ((i10 == 3) && c3593b.a1() && f.T().M() && V(120)) {
            return 120;
        }
        return this.f2666h[2];
    }

    @Override // F3.a
    public final boolean G() {
        return s() != -1;
    }

    @Override // F3.a
    public final synchronized boolean H() {
        return false;
    }

    @Override // F3.a
    public final boolean I() {
        return (j() == -1 && s() == -1) ? false : true;
    }

    @Override // F3.a
    public final synchronized int J() {
        if (isInitialized()) {
            return this.f2666h[(this.f2666h.length / 2) + 2];
        }
        Log.d("Camera2CompatAdapterCommon", "Warning: getSATFrontCameraId(): #init() failed.", new Object[0]);
        return -1;
    }

    @Override // F3.a
    public final boolean K() {
        return A() != -1;
    }

    @Override // F3.a
    public final synchronized int[] L() {
        return null;
    }

    @Override // F3.a
    public final synchronized boolean M() {
        if (isInitialized()) {
            return this.f2666h[2] != -1;
        }
        Log.d("Camera2CompatAdapterCommon", "Warning: hasSATCamera(): #init() failed.", new Object[0]);
        return false;
    }

    @Override // F3.a
    public final int N() {
        return -1;
    }

    public final void U() {
        int[] iArr = new int[6];
        int[] iArr2 = new int[6];
        for (int i10 = 0; i10 < 6; i10++) {
            iArr[i10] = this.f2666h[i10];
            iArr2[i10] = this.f2666h[(this.f2666h.length / 2) + i10];
        }
        Log.d("Camera2CompatAdapterCommon", A.g(N.j("Camera2CompatAdapterCommon", A.g(N.j("Camera2CompatAdapterCommon", "====================================================================", new Object[0], " BACK: [main, aux, sat, bokeh, virtual, infrared] = "), iArr), new Object[0], "FRONT: [main, aux, sat, bokeh, virtual, infrared] = "), iArr2), new Object[0]);
        Log.d("Camera2CompatAdapterCommon", "====================================================================", new Object[0]);
    }

    public final synchronized boolean V(int i10) {
        for (int i11 : this.f2666h) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    @Override // F3.a
    public final boolean a() {
        return p() != -1;
    }

    @Override // F3.a
    public final int c() {
        return -1;
    }

    @Override // F3.a
    public final synchronized int d() {
        return -1;
    }

    @Override // F3.a
    public final boolean e() {
        return false;
    }

    @Override // F3.a
    public final synchronized int f() {
        if (isInitialized()) {
            return this.f2666h[(this.f2666h.length / 2) + 3];
        }
        Log.d("Camera2CompatAdapterCommon", "Warning: getBokehFrontCameraId(): #init() failed.", new Object[0]);
        return -1;
    }

    @Override // F3.a
    public final synchronized int g() {
        if (isInitialized()) {
            return 65;
        }
        Log.d("Camera2CompatAdapterCommon", "Warning: getStreetCameraId(): #init() failed.", new Object[0]);
        return -1;
    }

    @Override // F3.a
    public final synchronized int h() {
        if (isInitialized()) {
            return this.f2669k;
        }
        Log.d("Camera2CompatAdapterCommon", "Warning: getStandaloneMacroCameraId(): #init() failed.", new Object[0]);
        return -1;
    }

    @Override // F3.a
    public final synchronized int i() {
        return -1;
    }

    @Override // F3.a
    public final boolean isInitialized() {
        return (this.b == null || this.b.size() <= 0 || this.f2666h == null) ? false : true;
    }

    @Override // F3.a
    public final synchronized int j() {
        if (isInitialized()) {
            return this.f2666h[1];
        }
        Log.d("Camera2CompatAdapterCommon", "Warning: getAuxCameraId(): #init() failed.", new Object[0]);
        return -1;
    }

    @Override // F3.a
    public final int k() {
        return -1;
    }

    @Override // F3.a
    public final synchronized int l() {
        if (!isInitialized()) {
            Log.d("Camera2CompatAdapterCommon", "Warning: getBokehCameraId(): #init() failed.", new Object[0]);
            return -1;
        }
        if (this.f2666h[3] != -1) {
            return this.f2666h[3];
        }
        return this.f2666h[2];
    }

    @Override // F3.a
    public final synchronized int m() {
        if (isInitialized()) {
            return this.f2666h[this.f2666h.length / 2];
        }
        Log.d("Camera2CompatAdapterCommon", "Warning: getFrontCameraId(): #init() failed.", new Object[0]);
        return -1;
    }

    @Override // F3.a
    public final boolean n(int i10) {
        return false;
    }

    @Override // F3.a
    public final synchronized int o() {
        return -1;
    }

    @Override // F3.a
    public final synchronized int p() {
        if (isInitialized()) {
            return this.f2666h[(this.f2666h.length / 2) + 1];
        }
        Log.d("Camera2CompatAdapterCommon", "Warning: getAuxFrontCameraId(): #init() failed.", new Object[0]);
        return -1;
    }

    @Override // F3.a
    public final synchronized boolean q() {
        if (isInitialized()) {
            return this.f2666h[3] != -1;
        }
        Log.d("Camera2CompatAdapterCommon", "Warning: hasBokehCamera(): #init() failed.", new Object[0]);
        return false;
    }

    @Override // F3.a
    public final List<Integer> r(int i10) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(i10));
        return arrayList;
    }

    @Override // F3.a
    public final synchronized void reset() {
        Log.d("Camera2CompatAdapterCommon", "E: reset()", new Object[0]);
        this.f2662a = -1;
        this.b = null;
        this.f2663c = null;
        this.f2666h = null;
        Log.d("Camera2CompatAdapterCommon", "X: reset()", new Object[0]);
    }

    @Override // F3.a
    public final synchronized int s() {
        if (isInitialized()) {
            return this.f2672n;
        }
        Log.d("Camera2CompatAdapterCommon", "Warning: getUltraWideCameraId(): #init() failed.", new Object[0]);
        return -1;
    }

    @Override // F3.a
    public final synchronized int t() {
        if (isInitialized()) {
            return this.f2670l;
        }
        Log.d("Camera2CompatAdapterCommon", "Warning: getMacroUWCameraId(): #init() failed.", new Object[0]);
        return -1;
    }

    @Override // F3.a
    public final int u() {
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0086 A[Catch: Exception -> 0x007c, TryCatch #1 {Exception -> 0x007c, blocks: (B:3:0x000d, B:5:0x0054, B:6:0x0056, B:7:0x005a, B:11:0x0078, B:32:0x00eb, B:16:0x0083, B:17:0x0086, B:21:0x0092, B:22:0x0095, B:24:0x00a2, B:25:0x00b9, B:27:0x00bf, B:28:0x00c7, B:30:0x00cd, B:31:0x00d5, B:33:0x00ee), top: B:40:0x000d, inners: #0 }] */
    @Override // F3.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(boolean z4) {
        Log.d("Camera2CompatAdapterCommon", "E: init()", new Object[0]);
        try {
            reset();
            CameraManager cameraManager = (CameraManager) Global.getApplication().getSystemService("camera");
            String[] strArrO = O(cameraManager, z4);
            Log.d("Camera2CompatAdapterCommon", "All available camera ids: " + Arrays.deepToString(strArrO), new Object[0]);
            int iMax = Math.max(6, strArrO.length);
            this.f2666h = new int[iMax * 2];
            Arrays.fill(this.f2666h, -1);
            this.b = new SparseArray<>(strArrO.length);
            int i10 = 0;
            for (String str : strArrO) {
                try {
                    int i11 = Integer.parseInt(str);
                    CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
                    this.b.put(i11, new C0996g(cameraCharacteristics, i11));
                    boolean z7 = C3593b.f29847h;
                    C3593b c3593b = C3593b.C0436b.f29857a;
                    if (c3593b.e.F4()) {
                        if (21 == i11) {
                            this.f2667i = i11;
                        } else if (63 == i11) {
                            this.f2668j = i11;
                        }
                    } else if (c3593b.e.M3() && 22 == i11) {
                        this.f2669k = i11;
                    } else {
                        c3593b.U0();
                        Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
                        if (num == null) {
                            Log.d("Camera2CompatAdapterCommon", "Unknown facing direction of camera " + i11, new Object[0]);
                        } else if (num.intValue() == 1) {
                            this.f2666h[i10] = i11;
                            i10++;
                        } else if (num.intValue() == 0) {
                            this.f2666h[iMax] = i11;
                            iMax++;
                        }
                    }
                } catch (NumberFormatException unused) {
                    Log.e("Camera2CompatAdapterCommon", "non-integer camera id: " + str, new Object[0]);
                }
            }
            U();
        } catch (Exception e) {
            Log.e("Camera2CompatAdapterCommon", W.d(e, "Failed to init Camera2DataContainer: "), new Object[0]);
            reset();
        }
        Log.d("Camera2CompatAdapterCommon", "X: init()", new Object[0]);
    }

    @Override // F3.a
    public final synchronized int w() {
        if (isInitialized()) {
            return this.f2668j;
        }
        Log.d("Camera2CompatAdapterCommon", "Warning: getUltraWideBokehCameraId(): #init() failed.", new Object[0]);
        return -1;
    }

    @Override // F3.a
    public final synchronized int x() {
        if (isInitialized()) {
            return this.f2666h[0];
        }
        Log.d("Camera2CompatAdapterCommon", "Warning: getMainBackCameraId(): #init() failed.", new Object[0]);
        return -1;
    }

    @Override // F3.a
    public final boolean y() {
        return j() != -1;
    }

    @Override // F3.a
    public final boolean z() {
        return (t() == -1 && D() == -1) ? false : true;
    }
}
