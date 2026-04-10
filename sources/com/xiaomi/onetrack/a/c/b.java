package com.xiaomi.onetrack.a.c;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.xiaomi.onetrack.b.m;
import com.xiaomi.onetrack.util.r;

/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f19716a = "AdMonitorUploadTimer";
    private static volatile b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f19717c;

    public static final class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            r.a(b.f19716a, "AdMonitorUploadTimer.handleMessage, msg.what=" + message.what);
            c.a();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public void a(int i10) {
            if (hasMessages(i10)) {
                r.a(b.f19716a, "has message\u3000prio=" + i10);
                return;
            }
            long jA = m.a(i10);
            r.a(b.f19716a, "will check prio=" + i10 + ", delay=" + jA);
            a(i10, jA);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(int i10, long j10) {
            removeMessages(i10);
            r.a(b.f19716a, "will post msg, prio=" + i10 + ", delay=" + j10);
            sendEmptyMessageDelayed(i10, j10);
        }
    }

    private b() {
        HandlerThread handlerThread = new HandlerThread("onetrack_ad_monitor_uploader");
        handlerThread.start();
        this.f19717c = new a(handlerThread.getLooper());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static b a() {
        if (b == null) {
            synchronized (b.class) {
                try {
                    if (b == null) {
                        b = new b();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public void b() {
        this.f19717c.a(0);
    }

    public void a(boolean z4) {
        a aVar;
        if (!z4 || (aVar = this.f19717c) == null) {
            return;
        }
        aVar.a(0, 1000L);
    }
}
