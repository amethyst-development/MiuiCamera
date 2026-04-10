package g3;

import A.C0589l2;
import A.C0644w3;
import A3.C0740x0;
import A3.H2;
import A3.U;
import S3.g;
import V3.D;
import V3.J;
import Wb.g;
import android.hardware.input.InputManager;
import android.util.Range;
import android.util.SparseArray;
import android.view.InputDevice;
import android.view.InputEvent;
import android.view.KeyEvent;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import androidx.annotation.NonNull;
import com.android.camera.Camera;
import com.android.camera.data.data.h;
import com.android.camera.fragment.s;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import defpackage.C0482;
import defpackage.C0486;
import defpackage.C0492;
import defpackage.C0495;
import defpackage.C0511;
import defpackage.C0514;
import defpackage.C0525;
import h3.AbstractC2681a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.l;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: renamed from: g3.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2627c implements InputManager.InputDeviceListener, J {
    public final C2628d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Camera f22206c;
    public final SparseArray<AbstractC2681a> d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<?>[] f22205a = {C0514.class, C0511.class, C0482.class, C0495.class, C0525.class, C0486.class, C0492.class};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f22207f = 0;
    public final InputManager e = (InputManager) Global.getApplication().getSystemService("input");

    public C2627c(@NonNull Camera camera) {
        C2628d c2628d = new C2628d();
        c2628d.f22208a = new ArrayList();
        this.b = c2628d;
        this.f22206c = camera;
        this.d = new SparseArray<>();
    }

    @Override // V3.J
    public final int C2(float f10, boolean z4, boolean z7) {
        int i10;
        int size;
        C2628d c2628d = this.b;
        ArrayList arrayList = c2628d.f22208a;
        if (arrayList == null || arrayList.isEmpty()) {
            Log.d("InputDeviceManager", "queryTargetZoomSegment: query invalid, zoom segment empty", new Object[0]);
            return -1;
        }
        if (!z4) {
            if (f10 > ((Float) H2.f(1, c2628d.f22208a)).floatValue()) {
                size = c2628d.f22208a.size();
            } else {
                int iBinarySearch = Collections.binarySearch(c2628d.f22208a, Float.valueOf(f10));
                if (iBinarySearch < 0) {
                    size = -(iBinarySearch + 1);
                } else if (iBinarySearch == 0) {
                    if (z7) {
                        size = c2628d.f22208a.size();
                    }
                } else {
                    i10 = iBinarySearch - 1;
                }
            }
            i10 = size - 1;
        } else if (f10 > ((Float) H2.f(1, c2628d.f22208a)).floatValue()) {
            if (!z7) {
                Log.d("InputDeviceManager", "queryTargetZoomSegment: query invalid, current value is bigger than max value.", new Object[0]);
            }
        } else {
            int iBinarySearch2 = Collections.binarySearch(c2628d.f22208a, Float.valueOf(f10));
            i10 = iBinarySearch2 < 0 ? -(iBinarySearch2 + 1) : iBinarySearch2 == c2628d.f22208a.size() - 1 ? z7 ? 0 : -1 : iBinarySearch2 + 1;
        }
        if (i10 >= c2628d.f22208a.size() || i10 < 0) {
            Log.d("InputDeviceManager", C0644w3.i("queryTargetZoomSegment: query invalid. targetIndex: ", i10), new Object[0]);
            return -1;
        }
        Log.d("InputDeviceManager", "queryTargetZoomSegment: targetIndex: " + i10 + ", currentZoomRatio: " + f10 + ", segment: " + c2628d.f22208a, new Object[0]);
        return i10;
    }

    @Override // V3.J
    public final boolean G1(float f10) {
        return Collections.binarySearch(this.b.f22208a, Float.valueOf(f10)) >= 0;
    }

    @Override // V3.J
    public final boolean Lb(KeyEvent keyEvent) {
        AbstractC2681a abstractC2681a = this.d.get(Ae.b.j(keyEvent.getDevice()));
        return abstractC2681a == null || abstractC2681a.g();
    }

    @Override // V3.J
    public final boolean P1(InputEvent inputEvent) {
        return this.d.get(Ae.b.j(inputEvent.getDevice())) instanceof C0492;
    }

    @Override // V3.J
    public final void Te(int i10, int i11, boolean z4) {
        C2628d c2628d = this.b;
        c2628d.getClass();
        if (Z.a.f().K()) {
            return;
        }
        c2628d.f22208a.clear();
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.C();
        if (!z4 || !h.b(i10)) {
            c2628d.a(i10);
            return;
        }
        ArrayList arrayList = c2628d.f22208a;
        Range range = (Range) a4.c.impl().map(new U(8)).orElse(L5.b.f4757a);
        Float f10 = (Float) range.getUpper();
        float fFloatValue = f10.floatValue();
        Float f11 = (Float) range.getLower();
        f11.getClass();
        ArrayList<Float> arrayList2 = new ArrayList();
        float f12 = g.f9889a;
        boolean zF0 = F3.f.f0(i11);
        Float fValueOf = Float.valueOf(1.0f);
        if (zF0) {
            arrayList.add(f11);
            arrayList.add(fValueOf);
            if (fFloatValue > 1.0f) {
                arrayList.add(f10);
            }
        } else if (F3.f.c0(i11)) {
            arrayList.add(f11);
            arrayList.add(Float.valueOf(2.0f));
            arrayList.add(Float.valueOf(3.0f));
            if (!arrayList.contains(f10)) {
                arrayList.add(f10);
            }
        } else if (F3.f.Z(i11)) {
            arrayList.add(f11);
            if (fFloatValue > 6.0f) {
                arrayList.add(Float.valueOf(6.0f));
            }
            arrayList.add(f10);
        } else if (F3.f.e0(i11)) {
            arrayList.add(f11);
            arrayList.add(Float.valueOf(10.0f));
            if (fFloatValue > 10.0f) {
                arrayList.add(f10);
            }
        } else if (F3.f.d0(i11)) {
            arrayList.add(f11);
            arrayList.add(f10);
        } else if (F3.f.T().b0(i11)) {
            arrayList.add(f11);
            arrayList.add(fValueOf);
            arrayList.add(f10);
        } else {
            if (!C3594c.d) {
                throw new IllegalStateException(C0644w3.i("initZoomIndex(): Unknown camera id: ", i11));
            }
            arrayList.add(f11);
            arrayList.add(f10);
            Log.e("ZoomUtil", "initZoomIndex(): Unknown camera id: " + i11, new Object[0]);
        }
        for (Float f13 : arrayList2) {
            int i12 = 0;
            while (true) {
                if (i12 >= arrayList.size()) {
                    break;
                }
                if (f13.floatValue() < ((Float) arrayList.get(i12)).floatValue()) {
                    arrayList.add(i12, f13);
                    break;
                }
                i12++;
            }
        }
    }

    @Override // V3.J
    public final boolean V1(InputEvent inputEvent) {
        AbstractC2681a abstractC2681a = this.d.get(Ae.b.j(inputEvent.getDevice()));
        return (abstractC2681a instanceof C0482) || (abstractC2681a instanceof C0495) || (abstractC2681a instanceof C0525);
    }

    @Override // V3.J
    public final float ci(int i10) {
        C2628d c2628d = this.b;
        ArrayList arrayList = c2628d.f22208a;
        if (arrayList == null || arrayList.isEmpty() || i10 < 0 || i10 >= c2628d.f22208a.size()) {
            return -1.0f;
        }
        return ((Float) c2628d.f22208a.get(i10)).floatValue();
    }

    @Override // V3.J
    public final int df(KeyEvent keyEvent) {
        AbstractC2681a abstractC2681a = this.d.get(Ae.b.j(keyEvent.getDevice()));
        if (abstractC2681a == null) {
            return 0;
        }
        return abstractC2681a.c();
    }

    @Override // V3.J
    public final boolean e9(KeyEvent keyEvent) {
        AbstractC2681a abstractC2681a = this.d.get(Ae.b.j(keyEvent.getDevice()));
        return abstractC2681a != null && abstractC2681a.f();
    }

    @Override // V3.J
    public final boolean ef(KeyEvent keyEvent) {
        AbstractC2681a abstractC2681a = this.d.get(Ae.b.j(keyEvent.getDevice()));
        return abstractC2681a != null && abstractC2681a.h();
    }

    @Override // V3.J
    @JacocoIgnore(ignore = false, key = "supportStabilizerTrack", type = 0)
    public final void hd() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
    }

    @Override // V3.J
    public final boolean k4(KeyEvent keyEvent) {
        AbstractC2681a abstractC2681a = this.d.get(Ae.b.j(keyEvent.getDevice()));
        return abstractC2681a != null && abstractC2681a.a();
    }

    public final void m(InputDevice inputDevice) {
        AbstractC2681a abstractC2681a = this.d.get(Ae.b.j(inputDevice));
        if (abstractC2681a == null) {
            Log.d("InputDeviceManager", "adaptForExternalVendors: " + inputDevice.getName(), new Object[0]);
            if (inputDevice.getName().startsWith("OM")) {
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                g.a.f8386a.d(D.class).ifPresent(new C0740x0(inputDevice, 28));
                return;
            }
            return;
        }
        if (abstractC2681a.f22319a > 0) {
            return;
        }
        abstractC2681a.f22319a = inputDevice.getId();
        int id2 = inputDevice.getId();
        int vendorId = inputDevice.getVendorId();
        int productId = inputDevice.getProductId();
        StringBuilder sbB = C0589l2.b(id2, vendorId, "onCustomDeviceStatusAdded: ", ", vendor id: ", ", product id ");
        sbB.append(productId);
        Log.d("InputDeviceManager", sbB.toString(), new Object[0]);
    }

    public final void n() {
        int i10 = 0;
        final int iB = 0;
        while (true) {
            SparseArray<AbstractC2681a> sparseArray = this.d;
            if (i10 >= sparseArray.size()) {
                break;
            }
            AbstractC2681a abstractC2681aValueAt = sparseArray.valueAt(i10);
            if (abstractC2681aValueAt.f22319a > 0) {
                iB |= abstractC2681aValueAt.b();
            }
            i10++;
        }
        if (this.f22207f != iB) {
            this.f22207f = iB;
            final Camera camera = this.f22206c;
            camera.f12015y0.post(new Runnable() { // from class: A.Z1
                @Override // java.lang.Runnable
                public final void run() {
                    Camera camera2 = camera;
                    int i11 = iB;
                    AtomicBoolean atomicBoolean = Camera.f12073b2;
                    WindowInsetsController windowInsetsController = camera2.getWindow().getDecorView().getWindowInsetsController();
                    if (windowInsetsController != null) {
                        if ((i11 & 1) > 0) {
                            windowInsetsController.hide(WindowInsets.Type.navigationBars());
                        } else {
                            windowInsetsController.show(WindowInsets.Type.navigationBars());
                        }
                    }
                    Optional.ofNullable(camera2.Si().f18266i).map(new C0581k(0)).ifPresent(new O0(i11, 0));
                }
            });
        }
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public final void onInputDeviceAdded(int i10) {
        InputDevice inputDevice = this.e.getInputDevice(i10);
        if (inputDevice == null) {
            return;
        }
        m(inputDevice);
        n();
        Log.d("InputDeviceManager", "DeviceAdded: vendorId: " + inputDevice.getVendorId() + ", productId: " + inputDevice.getProductId(), new Object[0]);
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public final void onInputDeviceChanged(int i10) {
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public final void onInputDeviceRemoved(int i10) {
        int i11 = 0;
        while (true) {
            SparseArray<AbstractC2681a> sparseArray = this.d;
            if (i11 >= sparseArray.size()) {
                g.a.f8386a.d(D.class).ifPresent(new s(i10));
                break;
            }
            AbstractC2681a customDevice = sparseArray.valueAt(i11);
            l.f(customDevice, "customDevice");
            if (i10 == customDevice.f22319a) {
                customDevice.f22319a = 0;
                break;
            }
            i11++;
        }
        n();
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.a(J.class, this);
        this.e.registerInputDeviceListener(this, null);
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        S3.g gVar = g.a.f8386a;
        gVar.b(J.class, this);
        this.e.unregisterInputDeviceListener(this);
        gVar.d(D.class).ifPresent(new a2.d(25));
        int i10 = 0;
        while (true) {
            SparseArray<AbstractC2681a> sparseArray = this.d;
            if (i10 >= sparseArray.size()) {
                this.f22207f = 0;
                return;
            } else {
                sparseArray.valueAt(i10).f22319a = 0;
                i10++;
            }
        }
    }
}
