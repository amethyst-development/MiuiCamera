package A;

import P5.C0996g;
import android.hardware.camera2.CameraCharacteristics;
import com.android.camera.Camera;
import d6.C2215h;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A0 implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.Camera.ac(com.android.camera.module.loader.base.StartControl):void] */
    public /* synthetic */ A0(int i10) {
        this.f2a = i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    @Override // java.util.function.Supplier
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get() {
        AtomicBoolean atomicBoolean = Camera.f12073b2;
        boolean zK = Z.a.f().K();
        boolean zO = Z.a.f().O();
        int i10 = this.f2a;
        boolean zT = A3.s2.t(i10, zK, zO);
        boolean z4 = false;
        if (zT) {
            C0996g c0996gP = F3.f.T().P();
            if (c0996gP == null) {
                z4 = true;
            } else {
                if (c0996gP.f7061A5 == null) {
                    d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20998Y3;
                    if (c0996gP.B0(j10.b())) {
                        Integer num = (Integer) d6.K.g(c0996gP.d, j10, d6.K.f20871a);
                        c0996gP.f7061A5 = Boolean.valueOf(num != null && num.intValue() == 1);
                    } else {
                        c0996gP.f7061A5 = Boolean.FALSE;
                    }
                }
                if (i10 != 186 || !c0996gP.f7061A5.booleanValue()) {
                }
            }
        }
        return Boolean.valueOf(z4);
    }
}
