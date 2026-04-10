package Fc;

import Fc.l;
import android.os.CountDownTimer;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends CountDownTimer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l.a f2904a;
    public final /* synthetic */ m b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(m mVar, long j10, long j11, l.a aVar) {
        super(j10, j11);
        this.b = mVar;
        this.f2904a = aVar;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        Log.d(this.b.f2873a, "count down onFinish~", new Object[0]);
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j10) {
        l.a aVar = this.f2904a;
        if (aVar != null) {
            aVar.a(j10, this.b.f2883n);
        }
    }
}
