package F3;

import A.B2;
import P5.C0996g;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.impl.CameraMetadataNative;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile int f2662a = -1;
    public volatile SparseArray<C0996g> b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile SparseArray<CameraCharacteristics> f2663c = null;

    @NonNull
    public volatile SparseArray<CameraCharacteristics> d = new SparseArray<>();
    public CameraManager e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f2664f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2665g = 0;

    @Override // F3.a
    public boolean B() {
        return M();
    }

    @NonNull
    public final String[] O(CameraManager cameraManager, boolean z4) {
        String[] cameraIdList = null;
        if (z4) {
            Log.d("Camera2CompatAdapter", "getCameraIdList: no lazy way", new Object[0]);
            try {
                cameraIdList = (String[]) Ci.a.f(CameraManager.class, cameraManager, "getCameraIdListNoLazy", null, new Object[0]);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                Log.w("Camera2CompatAdapter", "getCameraIdList: no lazy way failed", e);
                try {
                    Log.d("Camera2CompatAdapter", "getCameraIdList: standard way", new Object[0]);
                    cameraIdList = cameraManager.getCameraIdList();
                } catch (CameraAccessException e2) {
                    Log.w("Camera2CompatAdapter", "getCameraIdList: standard way failed", e2);
                }
            }
        } else {
            Log.d("Camera2CompatAdapter", "getCameraIdList: standard way", new Object[0]);
            cameraIdList = cameraManager.getCameraIdList();
        }
        int iE = Wb.f.e("persist.vendor.cameraid.totalnum", -1);
        Log.d("Camera2CompatAdapter", "getCameraIdList: cameraIdList=" + Arrays.toString(cameraIdList) + ", usableCameraIdNum=" + iE, new Object[0]);
        if (cameraIdList != null && (iE == -1 || iE == cameraIdList.length || this.f2665g >= 5)) {
            return cameraIdList;
        }
        this.f2665g++;
        Log.d("Camera2CompatAdapter", "getCameraIdList: Some camera may be lost, try again ! " + this.f2665g, new Object[0]);
        return new String[0];
    }

    @Nullable
    public final synchronized C0996g P(int i10) {
        if (!isInitialized()) {
            Log.d("Camera2CompatAdapter", "Warning: getCapabilities(): #init() failed.", new Object[0]);
            return null;
        }
        C0996g c0996gS = this.b.get(i10);
        if (c0996gS == null) {
            if (this.e == null) {
                this.e = (CameraManager) Global.getApplication().getSystemService("camera");
            }
            c0996gS = S(i10, this.e);
        }
        if (c0996gS == null) {
            Log.d("Camera2CompatAdapter", "Warning: getCapabilities(): return null for camera: " + i10, new Object[0]);
        }
        return c0996gS;
    }

    @JacocoForceIgnore
    public SparseArray<C0996g> Q() {
        return this.b;
    }

    public final synchronized C0996g R() {
        if (this.f2662a == -1) {
            Log.d("Camera2CompatAdapter", "Warning: getCurrentCameraCapabilities(): mCurrentOpenedCameraId is invalid.", new Object[0]);
            return null;
        }
        return P(this.f2662a);
    }

    public final C0996g S(int i10, CameraManager cameraManager) {
        CameraCharacteristics cameraCharacteristics;
        if (i10 < 0) {
            return null;
        }
        try {
            Log.d("Camera2CompatAdapter", "E: initCameraCapabilitiesByCameraId(): " + i10, new Object[0]);
            synchronized (this) {
                cameraCharacteristics = this.d.get(i10);
            }
            if (cameraCharacteristics == null) {
                cameraCharacteristics = cameraManager.getCameraCharacteristics(Integer.toString(i10));
            }
            C0996g c0996g = new C0996g(cameraCharacteristics, i10);
            if (c0996g.f7301i) {
                synchronized (this) {
                    this.d.clear();
                }
                Log.d("Camera2CompatAdapter", "E: vendor tag recovery starting", new Object[0]);
                if (Ec.a.o()) {
                    CameraMetadataNative.setupGlobalVendorTagDescriptor();
                }
                cameraCharacteristics = cameraManager.getCameraCharacteristics(Integer.toString(i10));
                c0996g = new C0996g(cameraCharacteristics, i10);
                Log.d("Camera2CompatAdapter", "X: vendor tag recovery succeed? ".concat(c0996g.f7301i ? "NO" : "YES"), new Object[0]);
                if (c0996g.f7301i) {
                    throw new IllegalStateException("Incomplete vendor tag set");
                }
            }
            synchronized (this) {
                this.b.put(i10, c0996g);
                this.f2663c.put(i10, cameraCharacteristics);
                this.d.put(i10, cameraCharacteristics);
            }
            Log.d("Camera2CompatAdapter", "X: initCameraCapabilitiesByCameraId(): " + i10, new Object[0]);
            return c0996g;
        } catch (Exception e) {
            Log.w("Camera2CompatAdapter", "Failed to init cameraId:" + i10 + " CameraCapabilities: " + e, new Object[0]);
            return null;
        }
    }

    public void T(B2 b22) {
    }
}
