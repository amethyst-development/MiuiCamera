package C3;

import P5.C0998h;
import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import com.android.camera.features.mode.pro.photo.ProModule;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.android.camera.module.LongExposureModule;
import com.android.camera.module.VideoBase;
import java.lang.ref.WeakReference;
import w7.C3593b;

/* JADX INFO: renamed from: C3.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0795x extends B3.l<Integer, BaseModule> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1628h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1629i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public WeakReference<VideoBase> f1630j;

    @Override // B3.d
    public final void a() {
        this.f1628h = u(0).intValue();
    }

    @Override // B3.d
    public final void b() {
        if (o()) {
            WeakReference<VideoBase> weakReference = this.f1630j;
            if (weakReference != null && weakReference.get() != null) {
                Log.d("CameraTripodModeASD", "TripodMode changed to " + this.f1628h, new Object[0]);
                this.f1629i = this.f1628h;
                this.f1630j.get().updateTripodState(this.f1628h);
                return;
            }
            BaseModule baseModule = this.f1067a;
            if (!(baseModule instanceof ProModule) || baseModule.isBlockSnap()) {
                return;
            }
            Log.d("CameraTripodModeASD", "TripodMode changed to " + this.f1628h, new Object[0]);
            int i10 = this.f1628h;
            this.f1629i = i10;
            ((ProModule) this.f1067a).updateTripodState(i10 != 0);
        }
    }

    @Override // B3.d
    public final boolean c() {
        return true;
    }

    @Override // B3.d
    public final int d() {
        return LongExposureModule.NEXT_UPDATE_DELAY;
    }

    @Override // B3.d
    @NonNull
    public final String f() {
        return "CameraTripodModeASD";
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    @Override // B3.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g() {
        boolean zK1;
        boolean zS2 = C0998h.S2(this.b);
        boolean z4 = (this.f1067a instanceof ProModule) && C0998h.a(this.b);
        if (zS2) {
            if (z4) {
                return true;
            }
            BaseModule baseModule = this.f1067a;
            int moduleIndex = baseModule.getModuleIndex();
            boolean z7 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (!c3593b.e.u1() ? !com.android.camera.data.data.h.f0(moduleIndex) : com.android.camera.data.data.h.g0(moduleIndex)) {
                if (baseModule instanceof VideoBase) {
                    WeakReference<VideoBase> weakReference = new WeakReference<>((VideoBase) baseModule);
                    this.f1630j = weakReference;
                    if (weakReference.get() != null) {
                        zK1 = c3593b.K1(this.f1630j.get().mUserRecordSetting.b, this.f1630j.get().mUserRecordSetting.f15722z);
                    }
                    if (zK1) {
                    }
                } else {
                    zK1 = false;
                    if (zK1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // B3.d
    public final boolean h() {
        return true;
    }

    @Override // B3.j
    public final boolean o() {
        return this.f1628h != this.f1629i;
    }

    @Override // B3.l
    @NonNull
    public final CaptureResult.Key<Integer> t() {
        return d6.I.f20859x0.a();
    }
}
