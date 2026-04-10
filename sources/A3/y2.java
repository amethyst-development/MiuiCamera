package A3;

import Eb.a;
import S3.g;
import com.android.camera.log.Log;
import com.xiaomi.asr.engine.MultiWakeupEngine;

/* JADX INFO: loaded from: classes2.dex */
public final class y2 implements V3.U0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f845a;

    public static class a {
    }

    @Override // V3.U0
    public final void Ia(boolean z4) {
        Log.d("SpeechShutterImpl", A.O.b("processingSpeechShutter ", z4), new Object[0]);
        if (!z4) {
            if (this.f845a) {
                boolean z7 = Eb.a.f2220a;
                MultiWakeupEngine.stop(0);
                Log.d("SpeechShutterWrap", "stop...", new Object[0]);
                return;
            }
            return;
        }
        if (this.f845a) {
            boolean z10 = Eb.a.f2220a;
            MultiWakeupEngine.restart();
            Log.d("SpeechShutterWrap", "restart...", new Object[0]);
            return;
        }
        boolean z11 = Eb.a.f2220a;
        Log.d("SpeechShutterWrap", "init...", new Object[0]);
        MultiWakeupEngine.setListener(new a.C0030a());
        if (Eb.a.f2220a) {
            MultiWakeupEngine.openLog(true);
            MultiWakeupEngine.saveRecord(true, "");
        }
        MultiWakeupEngine.init();
        MultiWakeupEngine.start();
        Log.d("SpeechShutterWrap", "init: end...", new Object[0]);
        this.f845a = true;
    }

    @Override // V3.U0
    public final void onDestroy() {
        if (this.f845a) {
            boolean z4 = Eb.a.f2220a;
            MultiWakeupEngine.release();
            Log.d("SpeechShutterWrap", "release...", new Object[0]);
            this.f845a = false;
        }
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.a(V3.U0.class, this);
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        g.a.f8386a.b(V3.U0.class, this);
    }
}
