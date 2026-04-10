package Te;

import com.android.camera.log.Log;
import com.xiaomi.milab.videosdk.XmsContext;
import com.xiaomi.milab.videosdk.XmsTimeline;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8628a = "XmsContextSingleton@" + hashCode();
    public final AtomicInteger b = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<XmsTimeline, Boolean> f8629c = new HashMap<>();
    public XmsTimeline d;
    public XmsTimeline e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public XmsContext f8630f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8631g;

    /* JADX INFO: renamed from: Te.a$a, reason: collision with other inner class name */
    public static class C0103a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f8632a = new a();
    }

    public final synchronized void a() {
        Log.d(this.f8628a, "createRecordTimeLine", new Object[0]);
        XmsContext xmsContext = this.f8630f;
        if (xmsContext != null && !xmsContext.isNULL()) {
            this.d = this.f8630f.createTimeline();
        }
    }

    public final synchronized String b() {
        String sdkVersion;
        XmsContext xmsContext = XmsContext.getInstance();
        this.f8630f = xmsContext;
        xmsContext.initLister();
        sdkVersion = XmsContext.getInstance().getSdkVersion();
        int iIncrementAndGet = this.b.incrementAndGet();
        Log.d(this.f8628a, "init held obj: " + iIncrementAndGet, new Object[0]);
        return sdkVersion;
    }

    public final boolean c(XmsTimeline xmsTimeline) {
        return Boolean.TRUE.equals(this.f8629c.getOrDefault(xmsTimeline, Boolean.FALSE));
    }

    public final synchronized void d() {
        try {
            int iDecrementAndGet = this.b.decrementAndGet();
            Log.d(this.f8628a, "release heldLibObj: " + iDecrementAndGet, new Object[0]);
            if (iDecrementAndGet <= 0) {
                XmsContext.getInstance().unRegisterMessageHandler();
                XmsContext.getInstance().release();
            }
            this.f8630f = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void e() {
        if (this.e != null) {
            Log.d(this.f8628a, "removeTimeLine: playTimeline", new Object[0]);
            XmsContext.getInstance().removeTimeline(this.e);
            this.f8629c.remove(this.e);
            this.e = null;
        }
    }

    public final void f() {
        if (this.d != null) {
            Log.d(this.f8628a, "removeTimeLine: recordTimeline", new Object[0]);
            XmsContext.getInstance().removeTimeline(this.d);
            this.f8629c.remove(this.d);
            this.d = null;
        }
    }
}
