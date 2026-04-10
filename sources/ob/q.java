package ob;

import A.A1;
import A.C0548d1;
import A.H1;
import A.O;
import A.RunnableC0549d2;
import A.RunnableC0578j1;
import A3.B2;
import A3.RunnableC0674d1;
import android.os.Handler;
import android.os.Looper;
import com.android.camera.log.Log;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import ob.C3107a;
import org.json.JSONObject;
import tb.C3377a;

/* JADX INFO: loaded from: classes4.dex */
public final class q implements k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C3107a f27197c;
    public C3107a d;
    public C3107a e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f27199g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicInteger f27196a = new AtomicInteger(0);
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Handler f27200h = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f27201i = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f27198f = new j();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            q qVar = q.this;
            if (qVar.f27196a.addAndGet(1) > 3) {
                qVar.onServerTimeOut();
                return;
            }
            C3107a c3107a = qVar.f27197c;
            if (c3107a != null && c3107a.a() && !qVar.f27199g) {
                C3107a c3107a2 = qVar.f27197c;
                c3107a2.getClass();
                JSONObject jSONObject = new JSONObject();
                C3107a.b(jSONObject, "type", 23);
                c3107a2.e(jSONObject.toString());
            }
            qVar.f27200h.postDelayed(qVar.f27201i, 5000L);
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final q f27203a = new q();
    }

    public final void a(k kVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.b;
        if (copyOnWriteArrayList.contains(kVar)) {
            return;
        }
        Log.d("SocketManager", "addEventListener: " + kVar.hashCode(), new Object[0]);
        copyOnWriteArrayList.add(kVar);
    }

    public final void b() {
        Log.d("SocketManager", "connectByServer: ", new Object[0]);
        C3107a c3107a = new C3107a(this);
        this.d = c3107a;
        c3107a.d = C3107a.EnumC0371a.f27163a;
        c3107a.e = true;
        c3107a.f27160a.execute(new gd.h(c3107a, 4));
        C3107a c3107a2 = this.f27197c;
        if (c3107a2 == null || !c3107a2.a()) {
            this.e = this.d;
        }
    }

    public final void c() {
        Log.d("SocketManager", "disconnectServer: ", new Object[0]);
        C3107a c3107a = this.d;
        if (c3107a != null) {
            c3107a.f27160a.execute(new gd.i(c3107a, 5));
            this.d = null;
        }
        j jVar = this.f27198f;
        if (jVar.b != null) {
            Log.d("FileChannelSession", "stopServer: ", new Object[0]);
            f fVar = jVar.b;
            ExecutorService executorService = fVar.b;
            if (executorService != null && !executorService.isShutdown() && !executorService.isTerminated()) {
                executorService.execute(new B2(fVar, 25));
            }
            jVar.b = null;
        }
    }

    public final boolean d() {
        C3107a c3107a = this.f27197c;
        return c3107a != null && c3107a.a();
    }

    public final boolean e() {
        C3107a c3107a = this.d;
        return c3107a != null && c3107a.a();
    }

    public final void f(k kVar) {
        if (kVar == null) {
            return;
        }
        Log.d("SocketManager", "removeEventListener: " + kVar.hashCode(), new Object[0]);
        this.b.remove(kVar);
    }

    public final void g() {
        C3107a c3107a = this.d;
        if (c3107a == null || !c3107a.a()) {
            return;
        }
        C3107a c3107a2 = this.d;
        c3107a2.getClass();
        JSONObject jSONObject = new JSONObject();
        C3107a.b(jSONObject, "type", 1);
        c3107a2.e(jSONObject.toString());
    }

    public final void h(int i10, String str) {
        C3107a c3107a = this.e;
        if (c3107a != null) {
            boolean z4 = c3107a.e;
            boolean zA = c3107a.a();
            boolean z7 = this.e.f27162f;
            Log.d("SocketManager", "sendExtendMsg: connected = " + zA + ",friendReady = " + z7 + ",isServer = " + z4, new Object[0]);
            if (zA && z7) {
                C3107a c3107a2 = this.e;
                c3107a2.getClass();
                JSONObject jSONObject = new JSONObject();
                C3107a.b(jSONObject, "type", Integer.valueOf(i10));
                C3107a.b(jSONObject, "content", str);
                c3107a2.e(jSONObject.toString());
            }
        }
    }

    public final void i(boolean z4) {
        C3107a c3107a = this.f27197c;
        if (c3107a == null || !c3107a.a()) {
            return;
        }
        C3107a c3107a2 = this.f27197c;
        c3107a2.getClass();
        JSONObject jSONObject = new JSONObject();
        C3107a.b(jSONObject, "type", 22);
        C3107a.b(jSONObject, "content", Boolean.valueOf(z4));
        c3107a2.e(jSONObject.toString());
    }

    public final void j() {
        Log.d("SocketManager", "stopHeartbeat: ", new Object[0]);
        this.f27200h.removeCallbacks(this.f27201i);
    }

    @Override // ob.k
    public final void onChannelClose(boolean z4) {
        Log.d("SocketManager", O.b("onChannelClose: isServer = ", z4), new Object[0]);
        if (!z4) {
            j();
        }
        this.f27200h.post(new RunnableC0674d1(this, z4, 2));
    }

    @Override // ob.k
    public final void onChannelError(final n nVar, final boolean z4, final String str) {
        if (!z4) {
            j();
        }
        this.f27200h.post(new Runnable() { // from class: ob.o
            @Override // java.lang.Runnable
            public final void run() {
                Iterator it = this.f27193a.b.iterator();
                while (it.hasNext()) {
                    ((k) it.next()).onChannelError(nVar, z4, str);
                }
            }
        });
    }

    @Override // ob.k
    public final void onClientCancel(String str) {
        this.f27200h.post(new Dd.c(12, this, str));
    }

    @Override // ob.k
    public final void onClientConnected(String str) {
        Log.d("SocketManager", "onClientConnected: " + C3377a.d(str), new Object[0]);
        this.f27200h.post(new RunnableC0578j1(10, this, str));
    }

    @Override // ob.k
    public final void onClientHeartbeat() {
        this.f27200h.post(new i1.f(this, 4));
    }

    @Override // ob.k
    public final void onClientInvite(String str) {
        Log.d("SocketManager", "onClientInvite: " + C3377a.d(str), new Object[0]);
        this.f27200h.post(new RunnableC0549d2(9, this, str));
    }

    @Override // ob.k
    public final void onClientLeave(String str) {
        Log.d("SocketManager", "onClientLeave: " + C3377a.d(str), new Object[0]);
        this.f27200h.post(new Fc.k(10, this, str));
    }

    @Override // ob.k
    public final void onClientRejectAck(String str) {
        this.f27200h.post(new M3.a(8, this, str));
    }

    @Override // ob.k
    public final void onClientStreamState(final boolean z4) {
        this.f27200h.post(new Runnable() { // from class: ob.p
            @Override // java.lang.Runnable
            public final void run() {
                boolean z7;
                q qVar = this.f27195a;
                Iterator it = qVar.b.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    z7 = z4;
                    if (!zHasNext) {
                        break;
                    } else {
                        ((k) it.next()).onClientStreamState(z7);
                    }
                }
                if (qVar.e == qVar.d) {
                    S3.d.impl().ifPresent(new C0548d1(z7, 9));
                }
            }
        });
    }

    @Override // ob.k
    public final void onConnected(boolean z4) {
        Log.d("SocketManager", O.b("onConnected: isServer = ", z4), new Object[0]);
        this.f27200h.post(new com.xiaomi.microfilm.dualcam.mode.h(this, z4, 2));
    }

    @Override // ob.k
    public final void onExtendMsg(String str, String str2) {
        this.f27200h.post(new j1.f(this, str, str2, 1));
    }

    @Override // ob.k
    public final void onFriendReady(String str) {
        Log.d("SocketManager", "startHeartbeat: ", new Object[0]);
        this.f27196a.set(0);
        j();
        Handler handler = this.f27200h;
        handler.postDelayed(this.f27201i, 5000L);
        handler.post(new Fc.h(9, this, str));
    }

    @Override // ob.k
    public final void onServerAcceptInvite(String str) {
        this.f27200h.post(new A1(13, this, str));
    }

    @Override // ob.k
    public final void onServerHeartBeatAck() {
        this.f27196a.set(0);
        this.f27200h.post(new com.google.android.material.search.k(this, 16));
    }

    @Override // ob.k
    public final void onServerRejectInvite(String str) {
        this.f27200h.post(new C3.r(8, this, str));
    }

    @Override // ob.k
    public final void onServerTimeOut() {
        Log.d("SocketManager", "onServerTimeOut", new Object[0]);
        this.f27200h.post(new H1(this, 23));
    }

    @Override // ob.k
    public final void onStreamStart(String str, String str2) {
        this.f27200h.post(new com.android.camera.module.video.o(2, this, str, str2));
    }
}
