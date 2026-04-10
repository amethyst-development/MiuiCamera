package Xb;

import A.C0589l2;
import android.os.SystemClock;
import com.android.camera.log.Log;

/* JADX INFO: renamed from: Xb.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C1120j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f10125a;

    public final boolean a() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j10 = this.f10125a;
        StringBuilder sbC = C0589l2.c(jElapsedRealtime, "shouldIntercept: curTime=", ", lastClickTime=");
        sbC.append(j10);
        Log.d("ClickEventsBackpressure", sbC.toString(), new Object[0]);
        if (jElapsedRealtime - this.f10125a < 200) {
            return true;
        }
        this.f10125a = jElapsedRealtime;
        return false;
    }
}
