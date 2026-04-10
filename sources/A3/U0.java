package A3;

import android.os.CountDownTimer;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class U0 extends CountDownTimer {
    @Override // android.os.CountDownTimer
    @JacocoForceIgnore
    public final void onFinish() {
        Log.d("FilmDreamImpl", "count down onFinish~", new Object[0]);
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j10) {
        V3.c1.impl().ifPresent(new T0(Ti.b.e(j10), 0));
    }
}
