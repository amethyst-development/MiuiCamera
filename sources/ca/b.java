package ca;

import A.M;
import A.N;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import com.android.camera.log.Log;
import da.AbstractC2233c;
import da.C2232b;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Handler.Callback {
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        Object obj = message.obj;
        if (!(obj instanceof AbstractC2233c)) {
            return true;
        }
        AbstractC2233c abstractC2233c = (AbstractC2233c) obj;
        StringBuilder sb2 = new StringBuilder("E: cid: ");
        String str = abstractC2233c.f21509c;
        sb2.append(str);
        String str2 = abstractC2233c.f21508a;
        Log.d(str2, sb2.toString(), new Object[0]);
        abstractC2233c.b = SystemClock.elapsedRealtime();
        C2232b c2232bA = abstractC2233c.a();
        Log.d(str2, M.e(SystemClock.elapsedRealtime() - abstractC2233c.b, ")", N.i("X: cid: ", str, " (dur: ")), new Object[0]);
        abstractC2233c.d(new G2.d(4, abstractC2233c, c2232bA));
        return true;
    }
}
