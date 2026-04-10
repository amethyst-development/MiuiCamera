package Hc;

import A.RunnableC0556f;
import Hc.c;
import android.os.CountDownTimer;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends CountDownTimer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c.a f3461a;
    public final /* synthetic */ g b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, long j10, long j11, c.a aVar) {
        super(j10, j11);
        this.b = gVar;
        this.f3461a = aVar;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        g gVar = this.b;
        if (gVar.f3483p != null) {
            Log.d(gVar.f3471a, "OnNeedStopRecording", new Object[0]);
            gVar.f3483p.post(new RunnableC0556f(this, 6));
        }
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j10) {
        c.a aVar = this.f3461a;
        if (aVar != null) {
            aVar.a(j10, this.b.f3479l);
        }
    }
}
