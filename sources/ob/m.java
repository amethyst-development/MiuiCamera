package ob;

import A.O;
import A.W;
import V3.InterfaceC1065d0;
import V3.U;
import android.net.ConnectivityManager;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.android.camera.module.J;
import com.android.camera.module.K;
import com.android.camera2.compat.theme.custom.mm.top.C1638v;
import com.xiaomi.camera.rx.CameraSchedulers;
import f0.u0;
import g1.C2621b;
import java.lang.ref.WeakReference;
import ob.q;
import w7.C3593b;

/* JADX INFO: loaded from: classes4.dex */
public final class m implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f27190a = q.b.f27203a;
    public ConnectivityManager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l f27191c;
    public final WeakReference<J> d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f27192f;

    public m(BaseModule baseModule) {
        this.d = new WeakReference<>(baseModule);
    }

    public final void a() {
        Log.d("SocketController", "onCreate: ", new Object[0]);
        boolean zIsCaptureIntent = this.d.get().isCaptureIntent();
        this.f27192f = zIsCaptureIntent;
        if (zIsCaptureIntent) {
            Log.d("SocketController", "onCreate: captureIntent return", new Object[0]);
            return;
        }
        q qVar = this.f27190a;
        qVar.getClass();
        Log.d("SocketManager", "setBlockHeartbeat: false", new Object[0]);
        qVar.f27199g = false;
        C3107a c3107a = q.b.f27203a.e;
        if (c3107a != null) {
            this.e = c3107a.e;
            Log.d("SocketController", "onCreate: isServer = " + this.e, new Object[0]);
        }
    }

    public final void b() {
        K moduleCallback;
        Log.d("SocketController", "onDestroy: ", new Object[0]);
        if (this.f27192f) {
            Log.d("SocketController", "onDestroy: captureIntent return", new Object[0]);
            return;
        }
        f();
        J j10 = this.d.get();
        if (j10 == null || (moduleCallback = j10.getModuleCallback()) == null) {
            return;
        }
        boolean zE6 = moduleCallback.E6();
        if (moduleCallback.h8() || zE6 || !moduleCallback.isActivityPaused()) {
            return;
        }
        q qVar = this.f27190a;
        qVar.getClass();
        Log.d("SocketManager", "setBlockHeartbeat: true", new Object[0]);
        qVar.f27199g = true;
    }

    public final void c() {
        Log.d("SocketController", "onPause: ", new Object[0]);
        if (this.f27192f) {
            Log.d("SocketController", "onPause: captureIntent return", new Object[0]);
            return;
        }
        q qVar = this.f27190a;
        qVar.f(this);
        Bg.l.u(CameraSchedulers.sSDKScheduler, new miuix.appcompat.internal.app.widget.g(this, 1));
        if (qVar.d()) {
            qVar.i(true);
            J j10 = this.d.get();
            if (j10 == null || j10.getModuleIndex() == 163 || j10.getModuleIndex() == 171) {
                return;
            }
            Log.d("SocketController", "handleSendModeChange: mode index =  " + j10.getModuleIndex(), new Object[0]);
            int iB = ((u0) Z.a.i().v(u0.class)).b();
            qVar.h(167, iB != 1 ? iB != 4 ? iB != 5 ? "4x3" : "2.39x1" : "1x1" : "16x9");
        }
    }

    public final void d() {
        Log.d("SocketController", "onResume: ", new Object[0]);
        if (this.f27192f) {
            Log.d("SocketController", "onResume: captureIntent return", new Object[0]);
            return;
        }
        Bg.l.u(CameraSchedulers.sSDKScheduler, new i1.f(this, 3));
        q qVar = this.f27190a;
        qVar.a(this);
        J j10 = this.d.get();
        if (j10 == null) {
            return;
        }
        boolean zD = qVar.d();
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        int moduleIndex = j10.getModuleIndex();
        c3593b.e.getClass();
        if (moduleIndex == 163 && zD) {
            Log.d("SocketController", "addFragmentHost: ", new Object[0]);
            if (!U.impl().isPresent()) {
                InterfaceC1065d0.impl().ifPresent(new i1.b(4));
            }
            qVar.i(false);
        }
        if (j10.getModuleIndex() != 226 || qVar.e()) {
            return;
        }
        S3.d.impl().ifPresent(new C2621b(8));
    }

    public final void e() {
        if (this.f27192f) {
            Log.d("SocketController", "onUserInteraction: captureIntent return", new Object[0]);
        } else if (this.f27190a.d()) {
            WeakReference<J> weakReference = this.d;
            if (weakReference.get() != null) {
                weakReference.get().keepScreenOn();
            }
        }
    }

    public final void f() {
        ConnectivityManager connectivityManager = this.b;
        if (connectivityManager != null) {
            try {
                connectivityManager.unregisterNetworkCallback(this.f27191c);
            } catch (Exception e) {
                Log.d("SocketController", W.d(e, "unRegisterWifiState: "), new Object[0]);
            }
        }
    }

    @Override // ob.k
    public final void onChannelClose(boolean z4) {
        Log.d("SocketController", O.b("onChannelClose:   isServer = ", z4), new Object[0]);
        if (z4) {
            S3.d.impl().ifPresent(new C2621b(8));
            return;
        }
        WeakReference<J> weakReference = this.d;
        if (weakReference.get() != null) {
            weakReference.get().keepScreenOnAwhile();
        }
    }

    @Override // ob.k
    public final void onChannelError(n nVar, boolean z4, String str) {
    }

    @Override // ob.k
    public final void onClientCancel(String str) {
    }

    @Override // ob.k
    public final void onClientConnected(String str) {
    }

    @Override // ob.k
    public final void onClientHeartbeat() {
        if (this.e) {
            S3.d.impl().ifPresent(new C1638v(8));
        }
    }

    @Override // ob.k
    public final void onClientInvite(String str) {
    }

    @Override // ob.k
    public final void onClientLeave(String str) {
    }

    @Override // ob.k
    public final void onClientRejectAck(String str) {
    }

    @Override // ob.k
    public final void onClientStreamState(boolean z4) {
    }

    @Override // ob.k
    public final void onConnected(boolean z4) {
        this.e = z4;
    }

    @Override // ob.k
    public final void onExtendMsg(String str, String str2) {
        Log.d("SocketController", "onExtendMsg: ", new Object[0]);
    }

    @Override // ob.k
    public final void onFriendReady(String str) {
    }

    @Override // ob.k
    public final void onServerAcceptInvite(String str) {
        WeakReference<J> weakReference = this.d;
        if (weakReference.get() != null) {
            weakReference.get().keepScreenOn();
        }
    }

    @Override // ob.k
    public final void onServerHeartBeatAck() {
    }

    @Override // ob.k
    public final void onServerRejectInvite(String str) {
    }

    @Override // ob.k
    public final void onServerTimeOut() {
        Log.d("SocketController", "onServerTimeOut", new Object[0]);
    }

    @Override // ob.k
    public final void onStreamStart(String str, String str2) {
    }
}
