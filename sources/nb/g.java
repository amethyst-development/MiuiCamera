package nb;

import A.C0644w3;
import A.N;
import A.Q3;
import Xb.C1116f;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.opengl.EGLContext;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Size;
import android.view.Surface;
import b0.U;
import com.android.camera.ActivityBase;
import com.android.camera.AutoLockManager;
import com.android.camera.effect.EffectController;
import com.android.camera.log.Log;
import com.android.camera.module.J;
import com.android.camera.module.L;
import com.android.camera2.compat.theme.custom.mm.friend.FriendModeParam;
import com.xiaomi.camera.videocast.VideoCastService;
import java.util.NoSuchElementException;
import nb.InterfaceC3030b;
import nb.InterfaceC3031c;
import ob.C3107a;
import ob.q;
import org.json.JSONObject;
import tb.C3377a;

/* JADX INFO: loaded from: classes4.dex */
public final class g {
    public final Context b;
    public a d;
    public c e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InterfaceC3030b f26747f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f26746c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26745a = C3377a.a("RemoteControl@" + hashCode());

    public static class a extends InterfaceC3031c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Bundle f26748a;
        public Q3 b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Q3 f26749c;
        public Q3 d;

        @Override // nb.InterfaceC3031c
        public final void A(int i10, Bundle bundle) {
            Q3 q32 = this.f26749c;
            if (q32 != null) {
                Bundle bundle2 = new Bundle();
                String str = h.f26751a;
                String string = bundle.getString("session_client_url");
                bundle2.putString("session_client_url", string);
                bundle2.putInt("com.xiaomi.camera.rcs.sessionState", i10);
                if (i10 == 1) {
                    Log.d("StreamingController", "streaming session error occurred", new Object[0]);
                } else if (i10 == 2) {
                    Log.d("StreamingController", "streaming session started: clientUrl = " + C3377a.d(string), new Object[0]);
                    J j10 = q32.f134j.Si().f18266i;
                    Surface surface = (Surface) bundle.getParcelable("codec_surface");
                    EGLContext eGLContext = q32.f134j.f11988k0.f27132p.f1146h;
                    Size size = new Size(bundle.getInt("video_res_x", -1), bundle.getInt("video_res_y", -1));
                    int i11 = bundle.getInt("video_frame_rate", 30);
                    if (j10 == null) {
                        Log.d("StreamingController", "onStreamingStarted: module not available", new Object[0]);
                    } else if (surface == null) {
                        Log.d("StreamingController", "onStreamingStarted: invalid codec surface", new Object[0]);
                    } else if (TextUtils.isEmpty(string)) {
                        Log.d("StreamingController", "onStreamingStarted: client url is empty", new Object[0]);
                    } else if (eGLContext == null) {
                        Log.d("StreamingController", "onStreamingStarted: EGLContext not available", new Object[0]);
                    } else if (size.getWidth() <= 0 || size.getHeight() <= 0) {
                        Log.d("StreamingController", "onStreamingStarted: illegal video size", new Object[0]);
                    } else if (i11 <= 0) {
                        Log.d("StreamingController", "onStreamingStarted: illegal video fps", new Object[0]);
                    } else {
                        int i12 = bundle.getInt("codec_surface_id", 0);
                        synchronized (q32.f128a) {
                            try {
                                q32.f133i.add(string);
                                if (q32.f130f != null) {
                                    if (i12 != q32.f131g) {
                                        Log.d("StreamingController", "startRenderThread: too many clients connected? " + q32.f133i.size() + "(" + i12 + "/" + q32.f131g + ")", new Object[0]);
                                    }
                                    Log.d("StreamingController", "startRenderThread: render thread already started", new Object[0]);
                                } else {
                                    q32.f131g = i12;
                                    Ma.b bVar = new Ma.b("StreamingSurfaceRenderThread", eGLContext, surface, size.getWidth(), size.getHeight(), false);
                                    q32.f130f = bVar;
                                    bVar.f5224x = true;
                                    bVar.h(i11);
                                    Log.d("StreamingController", "startRenderThread: surface: " + surface + ", video quality: " + size + ", fps: " + i11, new Object[0]);
                                    q32.f130f.start();
                                    q32.f130f.l();
                                    EffectController.q().a(q32);
                                }
                            } finally {
                            }
                        }
                    }
                    AutoLockManager.a().b();
                } else if (i10 != 3) {
                    Log.d("StreamingController", C0644w3.i("Unknown streaming session status: ", i10), new Object[0]);
                } else {
                    Log.d("StreamingController", "streaming session stopped: clientUrl = " + C3377a.d(string), new Object[0]);
                    synchronized (q32.f128a) {
                        try {
                            if (TextUtils.isEmpty(string)) {
                                Log.d("StreamingController", "stopRenderThread: client url is empty", new Object[0]);
                            } else {
                                q32.f133i.remove(string);
                            }
                            if (q32.f133i.size() == 0) {
                                q32.f131g = 0;
                                Ma.b bVar2 = q32.f130f;
                                if (bVar2 != null) {
                                    bVar2.f();
                                    q32.f130f = null;
                                }
                                EffectController.q().G(q32);
                                if (C1116f.k(q32.f134j.getIntent())) {
                                    Log.d("StreamingController", "finish activity because all clients are gone away", new Object[0]);
                                    q32.f134j.finish();
                                }
                            }
                        } finally {
                        }
                    }
                }
                J j11 = q32.f134j.Si().f18266i;
                if (j11 != null) {
                    j11.onRemoteControlRequest("com.xiaomi.camera.rcs.onSessionStateChanged", bundle2);
                }
            }
        }

        @Override // nb.InterfaceC3031c
        public final Bundle J() {
            return this.f26748a;
        }

        @Override // nb.InterfaceC3031c
        public final void L(Bundle bundle, String str) {
            Q3 q32 = this.d;
            if (q32 != null) {
                StringBuilder sbI = N.i("customCallback:\n\tcallbackName = ", str, "\n\tPayload = ");
                sbI.append(h.b(bundle));
                Log.d("StreamingController", sbI.toString(), new Object[0]);
                J j10 = q32.f134j.Si().f18266i;
                if (j10 != null) {
                    j10.onRemoteControlRequest(str, bundle);
                }
            }
        }

        @Override // nb.InterfaceC3031c
        public final void g(int i10, Bundle bundle) {
            Q3 q32 = this.f26749c;
            if (q32 != null) {
                if (i10 == 1) {
                    Log.d("StreamingController", "streaming server error occurred", new Object[0]);
                    return;
                }
                if (i10 != 2) {
                    if (i10 != 3) {
                        Log.d("StreamingController", C0644w3.i("Unknown streaming server status: ", i10), new Object[0]);
                        return;
                    } else {
                        Log.d("StreamingController", "streaming server stopped", new Object[0]);
                        return;
                    }
                }
                String str = h.f26751a;
                int i11 = bundle.getInt("rtsp_port", 8086);
                Log.d("StreamingController", "streaming server started: port = " + C3377a.d(Integer.valueOf(i11)), new Object[0]);
                boolean zA = dc.b.a();
                ActivityBase activityBase = q32.f134j;
                if (zA && q32.f132h != -1) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("rtsp_port", i11);
                    bundle2.putInt("device_id", q32.f132h);
                    String str2 = VideoCastService.f18592l;
                    Intent intent = new Intent(activityBase, (Class<?>) VideoCastService.class);
                    intent.setAction("com.xiaomi.camera.videocast.action.SEND_PAYLOAD");
                    intent.putExtra("args", bundle2);
                    activityBase.startForegroundService(intent);
                }
                FriendModeParam friendModeParam = new FriendModeParam(activityBase.Zh());
                friendModeParam.setSupportedRealSquare(((U) Z.a.a().v(U.class)).k());
                q qVar = q.b.f27203a;
                String strObjectToString = friendModeParam.objectToString();
                C3107a c3107a = qVar.f27197c;
                if (c3107a == null || !c3107a.a()) {
                    return;
                }
                C3107a c3107a2 = qVar.f27197c;
                c3107a2.getClass();
                JSONObject jSONObject = new JSONObject();
                C3107a.b(jSONObject, "type", 18);
                C3107a.b(jSONObject, "content", strObjectToString);
                c3107a2.e(jSONObject.toString());
            }
        }

        public final void v0(int i10) {
            Intent intent;
            Q3 q32 = this.b;
            if (q32 != null) {
                Log.d("StreamingController", C0644w3.i("connectionStatus: ", i10), new Object[0]);
                if (i10 == 0) {
                    synchronized (q32.f128a) {
                        q32.e(L.f15593a);
                        q32.d(Z.a.f().z());
                        q32.f(0);
                        try {
                        } catch (d e) {
                            Log.d("StreamingController", "connectionStatus: startStreaming failed", e);
                        }
                        if (q32.d != null) {
                            q32.f129c = true;
                            q32.d.g(new Bundle());
                        }
                    }
                    return;
                }
                if (i10 == 5) {
                    q32.h();
                    q32.c();
                    ActivityBase activityBase = q32.f134j;
                    if (activityBase == null || activityBase.isFinishing() || (intent = activityBase.getIntent()) == null || !C1116f.k(intent)) {
                        return;
                    }
                    activityBase.finish();
                }
            }
        }
    }

    public static class b extends Exception {
    }

    public class c implements ServiceConnection, IBinder.DeathRecipient {
        public c() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            String str = g.this.f26745a;
            boolean z4 = C3377a.f28533a;
            android.util.Log.println(3, str, "binderDied");
            synchronized (g.this) {
                g gVar = g.this;
                gVar.f26746c = false;
                InterfaceC3030b interfaceC3030b = gVar.f26747f;
                if (interfaceC3030b != null) {
                    try {
                        interfaceC3030b.asBinder().unlinkToDeath(this, 0);
                    } catch (NoSuchElementException unused) {
                    }
                    g.this.f26747f = null;
                }
                g gVar2 = g.this;
                if (gVar2.e != null) {
                    try {
                        android.util.Log.println(3, gVar2.f26745a, "binderDied: unbind");
                        g gVar3 = g.this;
                        gVar3.b.unbindService(gVar3.e);
                    } catch (IllegalArgumentException unused2) {
                    }
                    g.this.e = null;
                }
            }
            a aVar = g.this.d;
            if (aVar != null) {
                aVar.v0(5);
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            int iQ0;
            String str = g.this.f26745a;
            boolean z4 = C3377a.f28533a;
            android.util.Log.println(3, str, "onServiceConnected: E");
            synchronized (g.this) {
                g gVar = g.this;
                iQ0 = 4;
                InterfaceC3030b interfaceC3030b = null;
                if (gVar.f26746c) {
                    android.util.Log.println(3, gVar.f26745a, "onServiceConnected: aborting");
                    g gVar2 = g.this;
                    gVar2.f26746c = false;
                    gVar2.e = null;
                    gVar2.f26747f = null;
                    gVar2.b.unbindService(this);
                } else if (gVar.d == null) {
                    gVar.e = null;
                    gVar.f26747f = null;
                    android.util.Log.println(3, gVar.f26745a, "onServiceConnected: nullable");
                    g.this.b.unbindService(this);
                } else {
                    gVar.e = this;
                    int i10 = InterfaceC3030b.a.f26742a;
                    if (iBinder != null) {
                        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.xiaomi.camera.rcs.IRemoteControl");
                        if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC3030b)) {
                            InterfaceC3030b.a.C0362a c0362a = new InterfaceC3030b.a.C0362a();
                            c0362a.f26743a = iBinder;
                            interfaceC3030b = c0362a;
                        } else {
                            interfaceC3030b = (InterfaceC3030b) iInterfaceQueryLocalInterface;
                        }
                    }
                    gVar.f26747f = interfaceC3030b;
                    try {
                        g.this.f26747f.asBinder().linkToDeath(this, 0);
                    } catch (RemoteException unused) {
                        android.util.Log.println(3, g.this.f26745a, "onServiceConnected: failed to link to death");
                    }
                    try {
                        g gVar3 = g.this;
                        iQ0 = gVar3.f26747f.q0(gVar3.d);
                    } catch (RemoteException unused2) {
                        iQ0 = 3;
                    } catch (SecurityException unused3) {
                        iQ0 = 1;
                    } catch (Throwable unused4) {
                        iQ0 = 100;
                    }
                }
            }
            g gVar4 = g.this;
            a aVar = gVar4.d;
            android.util.Log.println(3, gVar4.f26745a, "onServiceConnected: client = " + aVar + ", result = " + iQ0);
            if (aVar != null) {
                aVar.v0(iQ0);
            }
            android.util.Log.println(3, g.this.f26745a, "onServiceConnected: X");
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            String str = g.this.f26745a;
            boolean z4 = C3377a.f28533a;
            android.util.Log.println(3, str, "onServiceDisconnected");
            synchronized (g.this) {
                g gVar = g.this;
                gVar.f26746c = false;
                gVar.e = null;
                InterfaceC3030b interfaceC3030b = gVar.f26747f;
                if (interfaceC3030b != null) {
                    try {
                        interfaceC3030b.asBinder().unlinkToDeath(this, 0);
                    } catch (NoSuchElementException unused) {
                    }
                    g.this.f26747f = null;
                }
            }
            a aVar = g.this.d;
            if (aVar != null) {
                aVar.v0(4);
            }
        }
    }

    public static class d extends b {
    }

    public g(Context context, Q3 q32, Q3 q33, Q3 q34, Bundle bundle) {
        String str = h.f26751a;
        int i10 = bundle.getInt("target_ability_level", 1);
        int iD = d(context);
        if (i10 < 1 || i10 > iD) {
            throw new IllegalArgumentException(C0644w3.i("Target ability level should be an integer between 1 and ", iD));
        }
        this.b = context;
        a aVar = new a();
        aVar.attachInterface(aVar, "com.xiaomi.camera.rcs.IRemoteControlClient");
        aVar.f26748a = new Bundle(bundle);
        this.d = aVar;
        aVar.b = q32;
        aVar.f26749c = q33;
        aVar.d = q34;
    }

    public static g c(Context context, Q3 q32, Q3 q33, Q3 q34, Bundle bundle) {
        ServiceInfo serviceInfo;
        int i10;
        g gVar = new g(context, q32, q33, q34, bundle);
        String str = gVar.f26745a;
        boolean z4 = C3377a.f28533a;
        android.util.Log.println(3, str, "bind: E");
        Intent intent = new Intent("com.xiaomi.camera.REMOTE_CONTROL_SERVICE_BIND");
        int i11 = 0;
        ResolveInfo resolveInfoResolveService = gVar.b.getPackageManager().resolveService(intent, 0);
        int i12 = 1;
        if (resolveInfoResolveService == null || (serviceInfo = resolveInfoResolveService.serviceInfo) == null || !serviceInfo.enabled || !serviceInfo.exported || serviceInfo.applicationInfo == null) {
            C3377a.b(gVar.f26745a, "Failed to resolve service");
            i11 = 3;
        } else {
            synchronized (gVar) {
                try {
                    gVar.f26746c = false;
                    if (gVar.e == null) {
                        c cVar = gVar.new c();
                        String str2 = resolveInfoResolveService.serviceInfo.applicationInfo.packageName;
                        android.util.Log.println(4, gVar.f26745a, "Binding to service found in package: " + str2);
                        intent.setPackage(str2);
                        if (gVar.b.bindService(intent, cVar, 1)) {
                            android.util.Log.println(5, gVar.f26745a, "bind service succeed");
                            i10 = 0;
                        } else {
                            C3377a.b(gVar.f26745a, "bind service failed");
                            i10 = 3;
                            i11 = 1;
                        }
                        i12 = i11;
                        i11 = i10;
                    } else {
                        android.util.Log.println(5, gVar.f26745a, "service already connected");
                    }
                } finally {
                }
            }
        }
        a aVar = gVar.d;
        android.util.Log.println(3, gVar.f26745a, "bind: client = " + aVar + ", result = " + i11);
        if (i12 != 0 && aVar != null) {
            aVar.v0(i11);
        }
        android.util.Log.println(3, gVar.f26745a, "bind: X");
        return gVar;
    }

    public static int d(Context context) {
        ServiceInfo serviceInfo;
        ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(new Intent("com.xiaomi.camera.REMOTE_CONTROL_SERVICE_BIND"), 128);
        if (resolveInfoResolveService == null || (serviceInfo = resolveInfoResolveService.serviceInfo) == null || !serviceInfo.exported || !serviceInfo.enabled) {
            return 0;
        }
        Bundle bundle = serviceInfo.metaData;
        if (bundle == null) {
            return 1;
        }
        return bundle.getInt("com.xiaomi.camera.rcs.ABILITY_LEVEL", 1);
    }

    public final synchronized void a(Bundle bundle) throws d {
        String str = this.f26745a;
        boolean z4 = C3377a.f28533a;
        android.util.Log.println(3, str, "customClientRequest");
        try {
            InterfaceC3030b interfaceC3030b = this.f26747f;
            if (interfaceC3030b == null) {
                throw new d();
            }
            a aVar = this.d;
            if (aVar == null) {
                throw new d();
            }
            interfaceC3030b.Z(aVar, "com.xiaomi.camera.rcs.setHdrExtData", bundle);
        } catch (RemoteException unused) {
            throw new d();
        }
    }

    public final synchronized Bundle b(Bundle bundle, String str) throws d {
        InterfaceC3030b interfaceC3030b;
        String str2 = this.f26745a;
        boolean z4 = C3377a.f28533a;
        android.util.Log.println(3, str2, "customRequest");
        try {
            interfaceC3030b = this.f26747f;
            if (interfaceC3030b == null) {
                throw new d();
            }
        } catch (RemoteException unused) {
            throw new d();
        }
        return interfaceC3030b.y(bundle, str);
    }

    public final synchronized boolean e() throws d {
        boolean zP;
        InterfaceC3030b interfaceC3030b;
        try {
            String str = this.f26745a;
            boolean z4 = C3377a.f28533a;
            android.util.Log.println(3, str, "isStreaming");
            try {
                interfaceC3030b = this.f26747f;
            } catch (RemoteException unused) {
                zP = false;
            }
            if (interfaceC3030b == null) {
                throw new d();
            }
            a aVar = this.d;
            if (aVar == null) {
                throw new d();
            }
            zP = interfaceC3030b.P(aVar);
            android.util.Log.println(3, this.f26745a, "isStreaming: -> " + zP);
        } catch (Throwable th2) {
            throw th2;
        }
        return zP;
    }

    public final void f() {
        String str = this.f26745a;
        boolean z4 = C3377a.f28533a;
        android.util.Log.println(3, str, "release: E");
        synchronized (this) {
            try {
                if (this.e == null) {
                    this.f26746c = true;
                    android.util.Log.println(3, this.f26745a, "release: X: service not connected yet");
                    return;
                }
                InterfaceC3030b interfaceC3030b = this.f26747f;
                if (interfaceC3030b != null) {
                    a aVar = this.d;
                    if (aVar != null) {
                        try {
                            interfaceC3030b.K(aVar);
                        } catch (RemoteException | IllegalArgumentException | IllegalStateException unused) {
                            android.util.Log.println(5, this.f26745a, "failed to unregister client");
                        }
                    }
                    try {
                        this.f26747f.asBinder().unlinkToDeath(this.e, 0);
                    } catch (NoSuchElementException unused2) {
                    }
                    this.f26747f = null;
                }
                c cVar = this.e;
                if (cVar != null) {
                    try {
                        this.b.unbindService(cVar);
                    } catch (IllegalArgumentException | IllegalStateException unused3) {
                    }
                    this.e = null;
                }
                a aVar2 = this.d;
                if (aVar2 != null) {
                    aVar2.b = null;
                    aVar2.f26749c = null;
                    aVar2.d = null;
                    aVar2.f26748a = null;
                    this.d = null;
                }
                android.util.Log.println(3, this.f26745a, "release: X");
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void finalize() throws Throwable {
        boolean z4 = C3377a.f28533a;
        String str = this.f26745a;
        android.util.Log.println(3, str, "finalize: E");
        try {
            f();
            super.finalize();
            android.util.Log.println(3, str, "finalize: X");
        } catch (Throwable th2) {
            super.finalize();
            throw th2;
        }
    }

    public final synchronized void g(Bundle bundle) throws d {
        String str = this.f26745a;
        boolean z4 = C3377a.f28533a;
        android.util.Log.println(3, str, "startStreaming");
        try {
            InterfaceC3030b interfaceC3030b = this.f26747f;
            if (interfaceC3030b == null) {
                throw new d();
            }
            a aVar = this.d;
            if (aVar == null) {
                throw new d();
            }
            interfaceC3030b.M(aVar, bundle);
        } catch (RemoteException unused) {
            throw new d();
        }
    }

    public final synchronized void h(Bundle bundle) throws d {
        String str = this.f26745a;
        boolean z4 = C3377a.f28533a;
        android.util.Log.println(3, str, "stopStreaming");
        try {
            InterfaceC3030b interfaceC3030b = this.f26747f;
            if (interfaceC3030b == null) {
                throw new d();
            }
            a aVar = this.d;
            if (aVar == null) {
                throw new d();
            }
            interfaceC3030b.e0(aVar, bundle);
        } catch (RemoteException unused) {
            throw new d();
        }
    }
}
