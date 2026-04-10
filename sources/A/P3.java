package A;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public final class P3 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Q3 f122a;

    public P3(Q3 q32) {
        this.f122a = q32;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("com.xiaomi.camera.videocast.action.DISMISS_ACTIVITIES".equals(intent == null ? null : intent.getAction())) {
            Q3 q32 = this.f122a;
            if (q32.f134j.isFinishing()) {
                return;
            }
            q32.f134j.finish();
        }
    }
}
