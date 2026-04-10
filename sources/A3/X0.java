package A3;

import A.X3;
import android.os.CountDownTimer;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class X0 extends CountDownTimer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ V3.c1 f618a;
    public final /* synthetic */ Y0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X0(Y0 y02, V3.c1 c1Var) {
        super(10700L, 1000L);
        this.b = y02;
        this.f618a = c1Var;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        Log.d("FilmTimeBackflowImpl", "count down onFinish~", new Object[0]);
        this.b.f626i.post(new X3(this, 1));
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j10) {
        this.f618a.updateRecordingTime(Ti.b.e(j10));
    }
}
