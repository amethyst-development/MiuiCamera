package com.xiaomi.onetrack.c;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public class ae extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f20043a = "UploadTimer";
    private static final int b = 5000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f20044c = 15000;
    private static final int d = 1200000;
    private final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f20045f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f20046g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f20047h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AtomicBoolean f20048i;

    public ae(Looper looper) {
        super(looper);
        this.e = 1000;
        this.f20045f = 10000;
        this.f20046g = d;
        this.f20047h = 10000;
        this.f20048i = new AtomicBoolean(false);
    }

    private void b() {
        if (ah.a().a(2)) {
            this.f20047h = 10000;
            com.xiaomi.onetrack.util.r.a(f20043a, "retry success");
            return;
        }
        removeMessages(1000);
        int i10 = this.f20047h * 2;
        this.f20047h = i10;
        if (i10 > d) {
            this.f20047h = d;
        }
        com.xiaomi.onetrack.util.r.a(f20043a, "will restart retry msg after " + this.f20047h);
        sendEmptyMessageDelayed(1000, (long) this.f20047h);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        super.handleMessage(message);
        int i10 = message.what;
        if (i10 == 1000) {
            b();
            return;
        }
        boolean zA = ah.a().a(i10);
        com.xiaomi.onetrack.util.r.a(f20043a, "handleCheckUpload ret=" + zA + ", prio=" + i10);
        if (zA) {
            return;
        }
        com.xiaomi.onetrack.util.r.a(f20043a, "handleCheckUpload failed, will check if need to send retry msg");
        if (hasMessages(1000)) {
            return;
        }
        sendEmptyMessageDelayed(1000, this.f20047h);
        com.xiaomi.onetrack.util.r.a(f20043a, "fire retry timer after " + this.f20047h);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void a(int i10, boolean z4) {
        if (hasMessages(1000)) {
            com.xiaomi.onetrack.util.r.a(f20043a, "in retry mode, return, prio=" + i10);
            return;
        }
        if (z4) {
            removeMessages(i10);
        }
        if (hasMessages(i10)) {
            return;
        }
        long jA = z4 ? 0L : com.xiaomi.onetrack.b.m.a(i10);
        com.xiaomi.onetrack.util.r.a(f20043a, "will check prio=" + i10 + ", delay=" + jA);
        a(i10, jA);
    }

    private void a(int i10, long j10) {
        removeMessages(i10);
        com.xiaomi.onetrack.util.r.a(f20043a, "will post msg, prio=" + i10 + ", delay=" + j10);
        sendEmptyMessageDelayed(i10, j10);
    }

    public void a(boolean z4) {
        a.a(new af(this, z4));
    }

    public void a() {
        com.xiaomi.onetrack.util.j.a(new ag(this));
    }
}
