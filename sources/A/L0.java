package A;

import S3.g;
import android.hardware.input.InputManager;
import android.util.SparseArray;
import android.view.InputDevice;
import com.android.camera.Camera;
import com.android.camera.log.Log;
import g3.C2627c;
import h3.AbstractC2681a;
import o3.C3078a;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class L0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f94a;
    public final /* synthetic */ Camera b;

    public /* synthetic */ L0(Camera camera, int i10) {
        this.f94a = i10;
        this.b = camera;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f94a) {
            case 0:
                Camera camera = this.b;
                C3078a c3078a = camera.f12121q1;
                boolean zB = camera.f12119o1.b();
                c3078a.getClass();
                Log.d("AsyncUILoadOnSubscribe", "onBasicUILoaded", new Object[0]);
                c3078a.a(zB);
                break;
            case 1:
                this.b.G3();
                break;
            default:
                C2627c c2627c = this.b.f12126w1;
                SparseArray<AbstractC2681a> sparseArray = c2627c.d;
                if (sparseArray != null && sparseArray.size() == 0) {
                    Log.d("InputDeviceManager", "addCustomInputDevices: E", new Object[0]);
                    try {
                        for (Class<?> cls : c2627c.f22205a) {
                            AbstractC2681a abstractC2681a = (AbstractC2681a) cls.newInstance();
                            sparseArray.put((abstractC2681a.e() << 16) | abstractC2681a.d(), abstractC2681a);
                        }
                    } catch (IllegalAccessException | InstantiationException unused) {
                        Log.w("InputDeviceManager", "addCustomInputDevices error", new Object[0]);
                    }
                    Log.d("InputDeviceManager", "addCustomInputDevices: X", new Object[0]);
                }
                g.a.f8386a.d(V3.D.class).ifPresent(new a2.d(25));
                Log.d("InputDeviceManager", "updateConnStatus: E.", new Object[0]);
                long jCurrentTimeMillis = System.currentTimeMillis();
                InputManager inputManager = c2627c.e;
                for (int i10 : inputManager.getInputDeviceIds()) {
                    InputDevice inputDevice = inputManager.getInputDevice(i10);
                    if (inputDevice != null && inputDevice.isExternal()) {
                        c2627c.m(inputDevice);
                    }
                }
                c2627c.n();
                Log.d("InputDeviceManager", C0594m2.d(jCurrentTimeMillis, new StringBuilder("updateConnStatus: X. cost: ")), new Object[0]);
                break;
        }
    }
}
