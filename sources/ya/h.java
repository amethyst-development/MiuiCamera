package ya;

import A.C0591m;
import A.N2;
import A.P1;
import F1.C0862a;
import V3.InterfaceC1086o;
import V3.c1;
import com.android.camera.log.Log;
import com.xiaomi.camera.rx.CameraSchedulers;
import io.reactivex.Scheduler;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends f {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final String f30357y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f30358z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(ba.f decoderParams) {
        super(decoderParams);
        l.f(decoderParams, "decoderParams");
        this.f30357y = "QRCodeDecoderV2";
        this.f30358z = -1;
    }

    @Override // ya.f, ba.AbstractC1364a
    public final int b() {
        return this.f30358z;
    }

    @Override // ya.f, ba.AbstractC1364a
    public final String e() {
        return this.f30357y;
    }

    @Override // ya.f
    public final void p(String str) {
        Log.v(this.f30357y, N2.g("showOrHideQrCode: result=", str));
        if (str == null || str.length() == 0) {
            return;
        }
        c1.impl().ifPresent(new C0591m(new C0862a(3), 28));
        InterfaceC1086o.impl().ifPresent(new P1(new X2.g(2, this, str), 27));
        Scheduler sMainThreadScheduler = CameraSchedulers.sMainThreadScheduler;
        l.e(sMainThreadScheduler, "sMainThreadScheduler");
        this.f30342j.c(this.f30343k, sMainThreadScheduler, 5000L);
    }
}
