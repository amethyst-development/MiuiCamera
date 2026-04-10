package v3;

import V3.L0;
import V3.c1;
import android.os.CountDownTimer;
import w7.C3593b;

/* JADX INFO: renamed from: v3.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class CountDownTimerC3469m extends CountDownTimer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3468l f28977a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountDownTimerC3469m(C3468l c3468l, long j10) {
        super(j10, 1000L);
        this.f28977a = c3468l;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        this.f28977a.e();
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j10) {
        L0 l0A;
        String strE = Ti.b.e(j10 + 500);
        c1 c1VarA = c1.a();
        if (c1VarA != null) {
            c1VarA.updateRecordingTime(strE);
        }
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.e.f4() || (l0A = L0.a()) == null) {
            return;
        }
        l0A.tg(strE, null);
    }
}
