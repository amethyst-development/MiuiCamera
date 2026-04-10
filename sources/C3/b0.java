package C3;

import A3.C0739x;
import P5.C0998h;
import V3.c1;
import android.hardware.camera2.CaptureResult;
import com.android.camera.features.mode.portrait.PortraitModule;
import com.android.camera.module.LongExposureModule;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes2.dex */
public final class b0 extends B3.l<byte[], PortraitModule> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1429h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1430i;

    @Override // B3.d
    public final void a() {
        byte[] bArrU = u(null);
        boolean z4 = P5.L.f6802a;
        boolean z7 = false;
        if (bArrU != null && bArrU.length >= 32) {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArrU).order(ByteOrder.nativeOrder());
            byteBufferOrder.position(28);
            if (byteBufferOrder.getInt() == 1) {
                z7 = true;
            }
        }
        this.f1429h = z7;
    }

    @Override // B3.d
    public final void b() {
        if (o()) {
            this.f1430i = this.f1429h;
            c1.impl().ifPresent(new C0739x(new a0(this, 0), 3));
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
    public final String f() {
        return "PortraitNearRangeASD";
    }

    @Override // B3.d
    public final boolean g() {
        return C0998h.w2(this.b);
    }

    @Override // B3.d
    public final boolean h() {
        return true;
    }

    @Override // B3.j
    public final boolean o() {
        return this.f1429h != this.f1430i;
    }

    @Override // B3.l
    public final CaptureResult.Key<byte[]> t() {
        CaptureResult.Key<byte[]> keyA = d6.I.f20717G0.a();
        kotlin.jvm.internal.l.e(keyA, "getKey(...)");
        return keyA;
    }
}
