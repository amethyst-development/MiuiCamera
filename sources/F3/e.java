package F3;

import A.B2;
import A.W;
import P5.C0996g;
import android.annotation.SuppressLint;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.impl.CameraMetadataNative;
import android.os.SystemClock;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.log.LogK;
import com.google.android.exoplayer2.C;
import com.xiaomi.camera.basic.Global;
import d6.C2215h;
import d6.K;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"MissingPermission"})
public final class e extends b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile SparseIntArray f2676i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile ArrayList f2677j;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<Integer> f2675h = Arrays.asList(108, 109);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final g f2678k = new g(this);

    @Override // F3.a
    public final synchronized int A() {
        if (!isInitialized()) {
            Log.w("Camera2CompatAdapterRole", "Warning: getUltraWideCameraId(): #init() failed.", new Object[0]);
            return -1;
        }
        int i10 = this.f2676i.get(21, -1);
        if (i10 == -1) {
            LogC.v("Camera2CompatAdapterRole", "Warning: getUltraWideCameraId(): #init() failed, roleId=21", new Object[0]);
        }
        return i10;
    }

    @Override // F3.b, F3.a
    public final boolean B() {
        return q();
    }

    @Override // F3.a
    public final int C(int i10) {
        return this.f2676i.get(i10, -1);
    }

    @Override // F3.a
    public final synchronized int D() {
        if (!isInitialized()) {
            Log.w("Camera2CompatAdapterRole", "Warning: getMacro2XCameraId(): #init() failed.", new Object[0]);
            return -1;
        }
        int i10 = this.f2676i.get(24, -1);
        if (i10 == -1) {
            LogC.v("Camera2CompatAdapterRole", "Warning: getMacro2XCameraId: #init() failed, roleId=24", new Object[0]);
        }
        return i10;
    }

    @Override // F3.a
    @Deprecated
    public final synchronized int E(int i10) {
        if (!isInitialized()) {
            Log.d("Camera2CompatAdapterRole", "Warning: getRoleIdByActualId(): #init() failed.", new Object[0]);
            return -1;
        }
        int iIndexOfValue = this.f2676i.indexOfValue(i10);
        if (iIndexOfValue < 0) {
            return -1;
        }
        return this.f2676i.keyAt(iIndexOfValue);
    }

    @Override // F3.a
    public final synchronized int F() {
        if (!isInitialized()) {
            Log.w("Camera2CompatAdapterRole", "Warning: getSATCameraId(): #init() failed.", new Object[0]);
            return -1;
        }
        int i10 = this.f2676i.get(60, -1);
        if (i10 == -1) {
            LogC.v("Camera2CompatAdapterRole", "Warning: getSATCameraId(): #init() failed, roleId=60", new Object[0]);
        }
        return i10;
    }

    @Override // F3.a
    public final boolean G() {
        return s() != -1;
    }

    @Override // F3.a
    public final synchronized boolean H() {
        if (isInitialized()) {
            return this.f2676i.indexOfKey(41) >= 0;
        }
        Log.d("Camera2CompatAdapterRole", "Warning: hasFrontCoverCamera(): #init() failed.", new Object[0]);
        return false;
    }

    @Override // F3.a
    public final boolean I() {
        return (j() == -1 && s() == -1) ? false : true;
    }

    @Override // F3.a
    public final synchronized int J() {
        if (!isInitialized()) {
            Log.w("Camera2CompatAdapterRole", "Warning: getSATFrontCameraId(): #init() failed.", new Object[0]);
            return -1;
        }
        int i10 = this.f2676i.get(80, -1);
        if (i10 == -1) {
            LogC.v("Camera2CompatAdapterRole", "Warning: getSATFrontCameraId(): #init() failed, roleId=80", new Object[0]);
        }
        return i10;
    }

    @Override // F3.a
    public final boolean K() {
        return A() != -1;
    }

    @Override // F3.a
    public final synchronized int[] L() {
        if (isInitialized()) {
            return new int[]{this.f2676i.get(62, -1), this.f2676i.get(66, -1), this.f2676i.get(67, -1), this.f2676i.get(80, -1)};
        }
        Log.w("Camera2CompatAdapterRole", "Warning: getVideoMultiSATCameraIds(): #init() failed.", new Object[0]);
        return null;
    }

    @Override // F3.a
    public final synchronized boolean M() {
        if (isInitialized()) {
            return this.f2676i.indexOfKey(60) >= 0;
        }
        Log.d("Camera2CompatAdapterRole", "Warning: hasSATCamera(): #init() failed.", new Object[0]);
        return false;
    }

    @Override // F3.a
    public final synchronized int N() {
        if (!isInitialized()) {
            Log.w("Camera2CompatAdapterRole", "Warning: getVirtualBackCameraId(): #init() failed.", new Object[0]);
            return -1;
        }
        int i10 = this.f2676i.get(100, -1);
        if (i10 == -1) {
            LogC.v("Camera2CompatAdapterRole", "Warning: getVirtualBackCameraId(): #init() failed, roleId=100", new Object[0]);
        }
        return i10;
    }

    @Override // F3.b
    public final synchronized SparseArray<C0996g> Q() {
        Log.d("Camera2CompatAdapterRole", "getCapabilities(): Ready to get this lock.", new Object[0]);
        while (!this.f2664f && isInitialized()) {
            try {
                wait();
            } catch (InterruptedException e) {
                Log.e("Camera2CompatAdapterRole", "Failed to getCapabilities(): " + e, new Object[0]);
            }
        }
        Log.d("Camera2CompatAdapterRole", "getCapabilities(): unlock this lock.", new Object[0]);
        return this.b;
    }

    @Override // F3.b
    public final void T(B2 b22) {
        g gVar = this.f2678k;
        synchronized (gVar.f2681a) {
            try {
                gVar.f2682c = b22;
                Log.d("Camera2InitStrategy", "set InitListener, camera ids initialized: " + gVar.d, new Object[0]);
                if (gVar.d) {
                    gVar.f2682c.k(String.valueOf(gVar.b.N()), String.valueOf(gVar.b.k()), String.valueOf(gVar.b.c()), String.valueOf(gVar.b.u()), gVar.b.f2677j, gVar.b.f2663c);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // F3.a
    public final boolean a() {
        return p() != -1;
    }

    @Override // F3.a
    public final boolean b() {
        return this.f2664f && isInitialized();
    }

    @Override // F3.a
    public final int c() {
        if (!isInitialized()) {
            Log.w("Camera2CompatAdapterRole", "Warning: getOfflineBackCameraId(): #init() failed.", new Object[0]);
            return -1;
        }
        int i10 = this.f2676i.get(300, -1);
        if (i10 == -1) {
            LogC.v("Camera2CompatAdapterRole", "Warning: getOfflineBackCameraId(): #init() failed, roleId=300", new Object[0]);
        }
        return i10;
    }

    @Override // F3.a
    public final synchronized int d() {
        if (!isInitialized()) {
            Log.w("Camera2CompatAdapterRole", "Warning: getVideoSATCameraId(): #init() failed.", new Object[0]);
            return -1;
        }
        int i10 = this.f2676i.get(62, -1);
        if (i10 == -1) {
            LogC.v("Camera2CompatAdapterRole", "Warning: getVideoSATCameraId(): #init() failed, roleId=62", new Object[0]);
        }
        return i10;
    }

    @Override // F3.a
    public final boolean e() {
        boolean z4;
        synchronized (this) {
            if (isInitialized()) {
                z4 = this.f2676i.indexOfKey(63) >= 0;
            } else {
                Log.d("Camera2CompatAdapterRole", "Warning: hasBokehCamera(): #init() failed.", new Object[0]);
            }
        }
        return z4;
    }

    @Override // F3.a
    public final synchronized int f() {
        if (!isInitialized()) {
            Log.w("Camera2CompatAdapterRole", "Warning: getBokehFrontCameraId(): #init() failed.", new Object[0]);
            return -1;
        }
        int i10 = this.f2676i.get(81, -1);
        if (i10 == -1) {
            LogC.v("Camera2CompatAdapterRole", "Warning: getBokehFrontCameraId(): #init() failed, roleId=81", new Object[0]);
        }
        return i10;
    }

    @Override // F3.a
    public final synchronized int g() {
        if (!isInitialized()) {
            Log.w("Camera2CompatAdapterRole", "Warning: getAuxCameraId(): #init() failed.", new Object[0]);
            return -1;
        }
        int i10 = this.f2676i.get(65, -1);
        if (i10 == -1) {
            LogC.v("Camera2CompatAdapterRole", "Warning: getAuxCameraId(): #init() failed, roleId=20", new Object[0]);
        }
        return i10;
    }

    @Override // F3.a
    public final synchronized int h() {
        if (!isInitialized()) {
            Log.w("Camera2CompatAdapterRole", "Warning: getStandaloneMacroCameraId(): #init() failed.", new Object[0]);
            return -1;
        }
        int i10 = this.f2676i.get(22, -1);
        if (i10 == -1) {
            int i11 = this.f2676i.get(24, -1);
            if (i11 == -1) {
                LogC.v("Camera2CompatAdapterRole", "Warning: getStandaloneMacroCameraId(): #init() failed, roleId=22, and role2XId=24", new Object[0]);
            } else {
                i10 = i11;
            }
        }
        return i10;
    }

    @Override // F3.a
    public final synchronized int i() {
        if (!isInitialized()) {
            Log.w("Camera2CompatAdapterRole", "Warning: getVideo3SATCameraId(): #init() failed.", new Object[0]);
            return -1;
        }
        int i10 = this.f2676i.get(66, -1);
        if (i10 == -1) {
            LogC.v("Camera2CompatAdapterRole", "Warning: getVideo3SATCameraId(): #init() failed, roleId=66", new Object[0]);
        }
        return i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0011  */
    @Override // F3.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean isInitialized() {
        boolean z4;
        if (this.f2676i != null) {
            z4 = this.f2676i.size() > 0;
        }
        return z4;
    }

    @Override // F3.a
    public final synchronized int j() {
        if (!isInitialized()) {
            Log.w("Camera2CompatAdapterRole", "Warning: getAuxCameraId(): #init() failed.", new Object[0]);
            return -1;
        }
        int i10 = this.f2676i.get(20, -1);
        if (i10 == -1) {
            LogC.v("Camera2CompatAdapterRole", "Warning: getAuxCameraId(): #init() failed, roleId=20", new Object[0]);
        }
        return i10;
    }

    @Override // F3.a
    public final synchronized int k() {
        if (!isInitialized()) {
            Log.w("Camera2CompatAdapterRole", "Warning: getVirtualFrontCameraId(): #init() failed.", new Object[0]);
            return -1;
        }
        int i10 = this.f2676i.get(101, -1);
        if (i10 == -1) {
            LogC.v("Camera2CompatAdapterRole", "Warning: getVirtualFrontCameraId(): #init() failed, roleId=101", new Object[0]);
        }
        return i10;
    }

    @Override // F3.a
    public final synchronized int l() {
        if (!isInitialized()) {
            Log.w("Camera2CompatAdapterRole", "Warning: getBokehCameraId(): #init() failed.", new Object[0]);
            return -1;
        }
        int i10 = this.f2676i.get(61, -1);
        if (i10 == -1) {
            LogC.v("Camera2CompatAdapterRole", "Warning: getBokehCameraId(): #init() failed, roleId=61", new Object[0]);
        }
        return i10;
    }

    @Override // F3.a
    public final synchronized int m() {
        if (!isInitialized()) {
            Log.w("Camera2CompatAdapterRole", "Warning: getFrontCameraId(): #init() failed.", new Object[0]);
            return -1;
        }
        int i10 = this.f2676i.get(1, -1);
        if (i10 == -1) {
            LogC.v("Camera2CompatAdapterRole", "Warning: getFrontCameraId(): #init() failed, roleId=1", new Object[0]);
        }
        return i10;
    }

    @Override // F3.a
    public final synchronized boolean n(int i10) {
        if (!isInitialized()) {
            Log.w("Camera2CompatAdapterRole", "Warning: isAnySatCameraId(): #init() failed.", new Object[0]);
            return false;
        }
        int[] iArr = X5.a.f10043a;
        for (int i11 = 0; i11 < 6; i11++) {
            if (i10 == this.f2676i.get(iArr[i11], -1)) {
                return true;
            }
        }
        return false;
    }

    @Override // F3.a
    public final synchronized int o() {
        if (!isInitialized()) {
            Log.w("Camera2CompatAdapterRole", "Warning: getVideo2SATCameraId(): #init() failed.", new Object[0]);
            return -1;
        }
        int i10 = this.f2676i.get(67, -1);
        if (i10 == -1) {
            LogC.v("Camera2CompatAdapterRole", "Warning: getVideo2SATCameraId(): #init() failed, roleId=67", new Object[0]);
        }
        return i10;
    }

    @Override // F3.a
    public final synchronized int p() {
        if (!isInitialized()) {
            Log.w("Camera2CompatAdapterRole", "Warning: getAuxFrontCameraId(): #init() failed.", new Object[0]);
            return -1;
        }
        int i10 = this.f2676i.get(40, -1);
        if (i10 == -1) {
            LogC.v("Camera2CompatAdapterRole", "Warning: getAuxFrontCameraId(): #init() failed, roleId=40", new Object[0]);
        }
        return i10;
    }

    @Override // F3.a
    public final synchronized boolean q() {
        if (isInitialized()) {
            return this.f2676i.indexOfKey(61) >= 0;
        }
        Log.d("Camera2CompatAdapterRole", "Warning: hasBokehCamera(): #init() failed.", new Object[0]);
        return false;
    }

    @Override // F3.a
    public final synchronized List<Integer> r(int i10) {
        if (!isInitialized()) {
            Log.d("Camera2CompatAdapterRole", "Warning: getRoleIdsByActualId(): #init() failed.", new Object[0]);
            return null;
        }
        ArrayList arrayList = new ArrayList(4);
        for (int i11 = 0; i11 < this.f2676i.size(); i11++) {
            if (this.f2676i.valueAt(i11) == i10) {
                arrayList.add(Integer.valueOf(this.f2676i.keyAt(i11)));
            }
        }
        return arrayList;
    }

    @Override // F3.a
    public final synchronized void reset() {
        Log.d("Camera2CompatAdapterRole", "E: reset()", new Object[0]);
        this.f2662a = -1;
        this.f2676i = null;
        this.b = null;
        this.f2663c = null;
        this.d.clear();
        this.f2664f = false;
        Log.d("Camera2CompatAdapterRole", "X: reset()", new Object[0]);
    }

    @Override // F3.a
    public final synchronized int s() {
        if (!isInitialized()) {
            Log.w("Camera2CompatAdapterRole", "Warning: getUltraTeleCameraId(): #init() failed.", new Object[0]);
            return -1;
        }
        int i10 = this.f2676i.get(23, -1);
        if (i10 == -1) {
            LogC.v("Camera2CompatAdapterRole", "Warning: getUltraTeleCameraId(): #init() failed, roleId=23", new Object[0]);
        }
        return i10;
    }

    @Override // F3.a
    public final synchronized int t() {
        if (!isInitialized()) {
            Log.w("Camera2CompatAdapterRole", "Warning: getMacroUWCameraId(): #init() failed.", new Object[0]);
            return -1;
        }
        int i10 = this.f2676i.get(22, -1);
        if (i10 == -1) {
            LogC.v("Camera2CompatAdapterRole", "Warning: getMacroUWCameraId: #init() failed, roleId=22", new Object[0]);
        }
        return i10;
    }

    @Override // F3.a
    public final int u() {
        if (!isInitialized()) {
            Log.w("Camera2CompatAdapterRole", "Warning: getOfflineFrontCameraId(): #init() failed.", new Object[0]);
            return -1;
        }
        int i10 = this.f2676i.get(301, -1);
        if (i10 == -1) {
            LogC.v("Camera2CompatAdapterRole", "Warning: getOfflineFrontCameraId(): #init() failed, roleId=101", new Object[0]);
        }
        return i10;
    }

    @Override // F3.a
    public final void v(boolean z4) {
        int i10 = 0;
        Log.d("Camera2CompatAdapterRole", "E: init()", new Object[0]);
        try {
            reset();
            L3.d dVar = new L3.d("CameraServerWatchDog");
            L3.e eVar = new L3.e();
            dVar.f4718g = eVar;
            dVar.b = eVar;
            dVar.a(5000);
            CameraManager cameraManager = (CameraManager) Global.getApplication().getSystemService("camera");
            String[] strArrO = O(cameraManager, z4);
            LogK.i("Camera2CompatAdapterRole", "All available camera ids: " + Arrays.deepToString(strArrO));
            if (strArrO.length == 0) {
                L3.l lVar = L3.l.f4730q;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j10 = L3.l.f4735v;
                if (j10 == 0) {
                    L3.l.f4735v = jElapsedRealtime;
                } else if (jElapsedRealtime - j10 > C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) {
                    L3.l.f4735v = 0L;
                    L3.l.g().a(L3.a.f4657N0, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS, new String[0]);
                }
                dVar.b();
                dVar.c();
                return;
            }
            L3.l.f4735v = 0L;
            this.f2677j = new ArrayList();
            if (Ec.a.o()) {
                CameraMetadataNative.setupGlobalVendorTagDescriptor();
            }
            dVar.b();
            dVar.c();
            synchronized (this) {
                try {
                    this.b = new SparseArray<>(strArrO.length);
                    this.f2676i = new SparseIntArray(strArrO.length);
                    this.f2663c = new SparseArray<>(strArrO.length);
                    for (String str : strArrO) {
                        try {
                            int i11 = Integer.parseInt(str);
                            CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
                            this.d.put(i11, cameraCharacteristics);
                            int[] iArr = (int[]) K.g(cameraCharacteristics, C2215h.f20880A0, 47806);
                            if (iArr != null) {
                                for (int i12 : iArr) {
                                    this.f2676i.put(i12, i11);
                                    if (i12 != -1 && this.f2675h.contains(Integer.valueOf(i12))) {
                                        this.f2677j.add(str);
                                    }
                                }
                            } else {
                                Object objG = K.g(cameraCharacteristics, C2215h.f21137y0, 47806);
                                int iIntValue = objG == null ? -1 : ((Integer) objG).intValue();
                                this.f2676i.put(iIntValue, i11);
                                if (iIntValue != -1 && this.f2675h.contains(Integer.valueOf(iIntValue))) {
                                    this.f2677j.add(str);
                                }
                            }
                        } catch (NumberFormatException unused) {
                            Log.e("Camera2CompatAdapterRole", "non-integer camera id: " + str, new Object[0]);
                        }
                    }
                } finally {
                }
            }
            Bg.l.u(Schedulers.io(), new d(i10, this, cameraManager, strArrO));
        } catch (Exception e) {
            Log.e("Camera2CompatAdapterRole", W.d(e, "Failed to init Camera2RoleContainer: "), new Object[0]);
            reset();
        }
        Log.d("Camera2CompatAdapterRole", "X: init()", new Object[0]);
    }

    @Override // F3.a
    public final synchronized int w() {
        if (!isInitialized()) {
            Log.w("Camera2CompatAdapterRole", "Warning: getUltraWideBokehCameraId(): #init() failed.", new Object[0]);
            return -1;
        }
        int i10 = this.f2676i.get(63, -1);
        if (i10 == -1) {
            LogC.v("Camera2CompatAdapterRole", "Warning: getUltraWideBokehCameraId(): #init() failed, roleId=63", new Object[0]);
        }
        return i10;
    }

    @Override // F3.a
    public final synchronized int x() {
        if (!isInitialized()) {
            Log.w("Camera2CompatAdapterRole", "Warning: getMainBackCameraId(): #init() failed.", new Object[0]);
            return -1;
        }
        int i10 = this.f2676i.get(0, -1);
        if (i10 == -1) {
            LogC.v("Camera2CompatAdapterRole", "Warning: getMainBackCameraId(): #init() failed, roleId=0", new Object[0]);
        }
        return i10;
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
