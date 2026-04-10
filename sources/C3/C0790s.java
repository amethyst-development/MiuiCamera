package C3;

import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import com.android.camera.module.LongExposureModule;
import com.xiaomi.camera.rx.CameraSchedulers;

/* JADX INFO: renamed from: C3.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0790s extends B3.l<Integer, B3.i> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile Boolean f1588i = Boolean.FALSE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f1589h = new Object();

    @Override // B3.d
    public final void a() {
        Integer numU;
        if (!L3.b.c() || (numU = u(0)) == null || numU.intValue() == 0) {
            return;
        }
        synchronized (this.f1589h) {
            try {
                if (!f1588i.booleanValue()) {
                    f1588i = Boolean.TRUE;
                    Bg.l.u(CameraSchedulers.sMainThreadScheduler, new r(0, this, numU));
                }
            } finally {
            }
        }
    }

    @Override // B3.d
    public final void b() {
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
        return "BugHunterASD";
    }

    @Override // B3.d
    public final boolean g() {
        return L3.b.c();
    }

    @Override // B3.d
    public final boolean h() {
        return true;
    }

    @Override // B3.l
    @NonNull
    public final CaptureResult.Key<Integer> t() {
        return d6.I.f20864y2.a();
    }
}
