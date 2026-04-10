package com.xiaomi.camera.videocast;

import A.N;
import A.b4;
import Wb.e;
import android.app.Activity;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.provider.Settings;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import com.xiaomi.mi_connect_sdk.api.ResultCode;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import nb.C3029a;
import tb.C3377a;

/* JADX INFO: loaded from: classes5.dex */
public class VideoCastService extends Service {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f18592l = C3377a.a("VideoCastService");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Object f18593m = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static e f18594n;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f18596c;
    public qb.c d;
    public Handler e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h f18597f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f18598g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ConnectivityManager f18599h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b f18600i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C3029a f18601j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedList<g> f18595a = new LinkedList<>();
    public f b = f.f18607a;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d f18602k = new d();

    public class a extends C3029a.b.C0361a {
        @Override // nb.C3029a.b
        public final void a() {
            Log.println(3, VideoCastService.f18592l, "Bluetooth is turned OFF");
        }
    }

    public class b extends ConnectivityManager.NetworkCallback {
        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onLost(@NonNull Network network) {
            Log.println(3, VideoCastService.f18592l, "WiFi connection lost: " + network);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        @JacocoForceIgnore
        public final void onUnavailable() {
            Log.println(3, VideoCastService.f18592l, "WiFi connection unavailable");
        }
    }

    public class c extends qb.b {
        public c() {
        }

        @Override // qb.b, com.xiaomi.mi_connect_sdk.api.MiAppCallback
        public final void onAdvertingResult(int i10, int i11) {
            VideoCastService videoCastService = VideoCastService.this;
            videoCastService.e.removeCallbacks(videoCastService.f18602k);
            i iVarC = VideoCastService.c(videoCastService);
            if (ResultCode.START_ADVERTISING_SUCCESS.getCode() == i11) {
                if (iVarC == i.b) {
                    VideoCastService.e(videoCastService, i.f18612c);
                    VideoCastTileService.c();
                }
                videoCastService.sendBroadcast(new Intent("com.xiaomi.camera.videocast.action.SERVICE_STATE_CHANGED"));
                videoCastService.startForeground(1, videoCastService.b());
                return;
            }
            int code = ResultCode.STOP_ADVERTISING_SUCCESS.getCode();
            i iVar = i.f18611a;
            if (code == i11) {
                if (iVarC == i.d) {
                    VideoCastService.e(videoCastService, iVar);
                    VideoCastTileService.c();
                }
                videoCastService.sendBroadcast(new Intent("com.xiaomi.camera.videocast.action.SERVICE_STATE_CHANGED"));
                videoCastService.stopForeground(1);
                return;
            }
            b4.c(videoCastService, R.string.gur, false);
            VideoCastService.e(videoCastService, iVar);
            VideoCastTileService.c();
            videoCastService.sendBroadcast(new Intent("com.xiaomi.camera.videocast.action.SERVICE_STATE_CHANGED"));
            videoCastService.stopForeground(1);
        }

        @Override // qb.b, com.xiaomi.mi_connect_sdk.api.MiAppCallback
        public final void onConnectionInitiated(int i10, int i11, String str, byte[] bArr, byte[] bArr2) {
            VideoCastService videoCastService = VideoCastService.this;
            videoCastService.f18598g = false;
            String strB = I0.c.b(str);
            Log.println(3, VideoCastService.f18592l, "onConnectionInitiated: " + strB);
            videoCastService.f18597f.obtainMessage(0, i10, i11, strB).sendToTarget();
        }

        @Override // qb.b, com.xiaomi.mi_connect_sdk.api.MiAppCallback
        public final void onConnectionResult(int i10, int i11, String str, int i12) {
            int code = ResultCode.GENERAL_SUCCESS.getCode();
            VideoCastService videoCastService = VideoCastService.this;
            if (i12 != code || videoCastService.f18598g) {
                videoCastService.sendBroadcast(new Intent("com.xiaomi.camera.videocast.action.DISMISS_ACTIVITIES"));
                return;
            }
            Intent intent = new Intent();
            intent.setAction("com.xiaomi.camera.action.VIDEO_CAST");
            intent.setPackage(videoCastService.getPackageName());
            intent.addFlags(268435456);
            intent.addFlags(32768);
            intent.addFlags(8388608);
            intent.addFlags(1073741824);
            intent.putExtra("ShowCameraWhenLocked", true);
            intent.putExtra("StartActivityWhenLocked", true);
            intent.putExtra("device_id", i11);
            videoCastService.startActivity(intent);
        }

        @Override // qb.b, com.xiaomi.mi_connect_sdk.api.MiAppCallback
        public final void onDisconnection(int i10, int i11) {
            String str = VideoCastService.f18592l;
            VideoCastService videoCastService = VideoCastService.this;
            videoCastService.getClass();
            WeakReference<Activity> weakReferenceB = u9.a.b();
            if ((weakReferenceB == null || weakReferenceB.get() == null) ? false : "com.xiaomi.camera.action.VIDEO_CAST".equals(weakReferenceB.get().getIntent().getAction())) {
                b4.c(videoCastService, R.string.gut, false);
            } else if (!videoCastService.f18598g) {
                b4.c(videoCastService, R.string.g25, false);
            }
            videoCastService.sendBroadcast(new Intent("com.xiaomi.camera.videocast.action.DISMISS_ACTIVITIES"));
        }

        @Override // qb.b, com.xiaomi.mi_connect_sdk.api.MiAppCallback
        @JacocoForceIgnore
        public final void onServiceError(int i10) {
            Log.println(3, VideoCastService.f18592l, "onServiceError: " + ResultCode.fromInt(i10));
            i iVar = i.f18611a;
            VideoCastService videoCastService = VideoCastService.this;
            VideoCastService.e(videoCastService, iVar);
            VideoCastTileService.c();
            videoCastService.sendBroadcast(new Intent("com.xiaomi.camera.videocast.action.SERVICE_STATE_CHANGED"));
            videoCastService.stopForeground(1);
        }

        @Override // qb.b, com.xiaomi.mi_connect_sdk.api.MiAppCallback
        public final void onServiceUnbind() {
            Log.println(3, VideoCastService.f18592l, "onServiceUnbind");
            i iVar = i.f18611a;
            VideoCastService videoCastService = VideoCastService.this;
            VideoCastService.e(videoCastService, iVar);
            VideoCastTileService.c();
            videoCastService.sendBroadcast(new Intent("com.xiaomi.camera.videocast.action.SERVICE_STATE_CHANGED"));
            videoCastService.stopForeground(1);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Log.println(3, VideoCastService.f18592l, "stopAdvertising due to no response");
            VideoCastService videoCastService = VideoCastService.this;
            videoCastService.getClass();
            b4.c(videoCastService, R.string.gur, false);
            videoCastService.f();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f18605a;
        public static final e b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final e f18606c;
        public static final /* synthetic */ e[] d;

        static {
            e eVar = new e("UNKNOWN", 0);
            f18605a = eVar;
            e eVar2 = new e("REJECTED", 1);
            b = eVar2;
            e eVar3 = new e("APPROVED", 2);
            f18606c = eVar3;
            d = new e[]{eVar, eVar2, eVar3};
        }

        public e() {
            throw null;
        }

        public static e valueOf(String str) {
            return (e) Enum.valueOf(e.class, str);
        }

        public static e[] values() {
            return (e[]) d.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f18607a;
        public static final f b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ f[] f18608c;

        static {
            f fVar = new f("IDLE", 0);
            f18607a = fVar;
            f fVar2 = new f("ACTIVE", 1);
            b = fVar2;
            f18608c = new f[]{fVar, fVar2};
        }

        public f() {
            throw null;
        }

        public static f valueOf(String str) {
            return (f) Enum.valueOf(f.class, str);
        }

        public static f[] values() {
            return (f[]) f18608c.clone();
        }
    }

    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Intent f18609a;
        public e b = e.f18605a;

        public g(Intent intent) {
            this.f18609a = intent;
        }
    }

    public final class h extends Handler {
        public h(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message.what == 0) {
                synchronized (VideoCastService.f18593m) {
                    try {
                        e eVarA = VideoCastService.a(VideoCastService.this, (String) message.obj);
                        e eVar = e.f18606c;
                        if (eVarA != eVar && eVarA != e.b) {
                            throw new SecurityException("Not authorised for video cast");
                        }
                        Log.println(3, VideoCastService.f18592l, "authorise result: " + eVarA);
                        if (eVarA == eVar) {
                            VideoCastService.this.d.f(ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_R4G4B4, message.arg2);
                        } else {
                            VideoCastService.this.d.f(264, message.arg2);
                        }
                    } finally {
                    }
                }
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f18611a;
        public static final i b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final i f18612c;
        public static final i d;
        public static final /* synthetic */ i[] e;

        static {
            i iVar = new i("IDLE", 0);
            f18611a = iVar;
            i iVar2 = new i("STARTING", 1);
            b = iVar2;
            i iVar3 = new i("ADVERTISING", 2);
            f18612c = iVar3;
            i iVar4 = new i("STOPPING", 3);
            d = iVar4;
            e = new i[]{iVar, iVar2, iVar3, iVar4};
        }

        public i() {
            throw null;
        }

        public static i valueOf(String str) {
            return (i) Enum.valueOf(i.class, str);
        }

        public static i[] values() {
            return (i[]) e.clone();
        }
    }

    public static e a(VideoCastService videoCastService, String str) {
        videoCastService.getClass();
        String str2 = f18592l;
        Log.println(3, str2, "authorisation requested from \"" + str + "\"");
        Intent intent = new Intent();
        intent.setClass(videoCastService, AuthoriseActivity.class);
        intent.putExtra("device_name", str);
        intent.addFlags(268435456);
        intent.addFlags(32768);
        intent.addFlags(8388608);
        intent.addFlags(1073741824);
        g gVar = new g(intent);
        LinkedList<g> linkedList = videoCastService.f18595a;
        linkedList.add(gVar);
        f fVar = videoCastService.b;
        f fVar2 = f.f18607a;
        Object obj = f18593m;
        e eVar = e.f18605a;
        if (fVar == fVar2) {
            Log.println(3, str2, "authorisation state idle - displaying immediately - queue contains " + linkedList.size());
            do {
                g gVarPoll = linkedList.poll();
                Log.println(3, str2, "displaying an authorisation from the queue - now contains " + linkedList.size());
                videoCastService.b = f.b;
                f18594n = eVar;
                Log.println(3, str2, "going to start authorisation activity: E");
                if (gVarPoll != null) {
                    videoCastService.startActivity(gVarPoll.f18609a);
                }
                Log.println(3, str2, "going to start authorisation activity: X");
                while (f18594n == eVar) {
                    try {
                        obj.wait();
                    } catch (InterruptedException unused) {
                    }
                }
                gVarPoll.b = f18594n;
                obj.notifyAll();
            } while (!linkedList.isEmpty());
            videoCastService.b = fVar2;
        } else {
            Log.println(3, str2, "authorisation already active - not displaying - queue contains " + linkedList.size());
            while (gVar.b == eVar) {
                try {
                    obj.wait();
                } catch (InterruptedException unused2) {
                }
            }
        }
        StringBuilder sbI = N.i("authorisation result now known for \"", str, "\": ");
        sbI.append(gVar.b.toString());
        Log.println(3, str2, sbI.toString());
        return gVar.b;
    }

    public static synchronized i c(@NonNull Context context) {
        String string = Settings.Secure.getString(context.getContentResolver(), "video_cast_service_state");
        String str = Process.myUid() + "_" + Process.myPid();
        i iVar = i.b;
        if ((str + "_STARTING").equals(string)) {
            return iVar;
        }
        i iVar2 = i.f18612c;
        if ((str + "_ADVERTISING").equals(string)) {
            return iVar2;
        }
        return i.f18611a;
    }

    @JacocoForceIgnore
    public static synchronized boolean d(Context context) {
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        if (iMyUid != -1 && iMyPid != -1) {
            String string = Settings.Secure.getString(context.getContentResolver(), "video_cast_service_state");
            String str = iMyUid + "_" + iMyPid;
            if ((str + "_STARTING").equals(string)) {
                return true;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append("_ADVERTISING");
            return sb2.toString().equals(string);
        }
        return false;
    }

    public static synchronized void e(@NonNull Context context, @NonNull i iVar) {
        String strName;
        try {
            String str = Process.myUid() + "_" + Process.myPid();
            if (iVar == i.b) {
                strName = str + "_" + iVar.name();
            } else if (iVar == i.f18612c) {
                strName = str + "_" + iVar.name();
            } else {
                strName = iVar.name();
            }
            Settings.Secure.putString(context.getContentResolver(), "video_cast_service_state", strName);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final Notification b() {
        return new NotificationCompat.Builder(this, "video_cast_notification").setSmallIcon(R.drawable.ic_remote_camera_control).setContentTitle(getString(R.string.guq)).setTicker(getString(R.string.guq)).setContentText(getString(R.string.gup)).setContentIntent(PendingIntent.getForegroundService(this, 0, new Intent("com.xiaomi.camera.videocast.action.STOP_ADVERTISING", null, this, VideoCastService.class), getApplicationInfo().targetSdkVersion >= 31 ? 67108864 : 0)).setShowWhen(false).setOngoing(true).setLocalOnly(true).build();
    }

    @JacocoForceIgnore
    public final void f() {
        String str = f18592l;
        Log.println(3, str, "stopAdvertising");
        e(this, i.d);
        VideoCastTileService.c();
        ((NotificationManager) getSystemService(NotificationManager.class)).cancel(1);
        stopForeground(1);
        if (this.d != null) {
            Log.println(3, str, "sending CMD_STOP_SERVICE");
            this.d.e(57005);
        }
    }

    @Override // android.app.Service
    @Nullable
    @JacocoForceIgnore
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        Log.println(3, f18592l, "onCreate");
        this.f18598g = false;
        this.e = new Handler(Looper.getMainLooper());
        HandlerThread handlerThread = new HandlerThread("VideoCastService");
        handlerThread.start();
        this.f18597f = new h(handlerThread.getLooper());
        NotificationChannel notificationChannel = new NotificationChannel("video_cast_notification", getString(R.string.guq), 4);
        notificationChannel.setBypassDnd(true);
        notificationChannel.setSound(null, null);
        ((NotificationManager) getSystemService(NotificationManager.class)).createNotificationChannel(notificationChannel);
        C3029a c3029a = new C3029a(this, new a());
        this.f18601j = c3029a;
        c3029a.a();
        ConnectivityManager connectivityManager = (ConnectivityManager) getApplicationContext().getSystemService("connectivity");
        this.f18599h = connectivityManager;
        if (connectivityManager != null) {
            this.f18600i = new b();
            this.f18599h.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), this.f18600i);
        }
        this.f18596c = new c();
        qb.c cVarQ = qb.c.q(this, 1);
        this.d = cVarQ;
        cVarQ.o(this.f18596c);
        this.d.i();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        Log.println(3, f18592l, "onDestroy");
        stopForeground(1);
        this.f18597f.getLooper().quit();
        this.f18597f = null;
        e(this, i.f18611a);
        VideoCastTileService.c();
        sendBroadcast(new Intent("com.xiaomi.camera.videocast.action.SERVICE_STATE_CHANGED"));
        C3029a c3029a = this.f18601j;
        C3029a.C0360a c0360a = c3029a.f26740c;
        if (c0360a != null) {
            c3029a.f26739a.unregisterReceiver(c0360a);
            c3029a.f26740c = null;
        }
        ConnectivityManager connectivityManager = this.f18599h;
        if (connectivityManager != null) {
            connectivityManager.unregisterNetworkCallback(this.f18600i);
        }
        qb.c cVar = this.d;
        c cVar2 = this.f18596c;
        synchronized (cVar.f27684l) {
            cVar.f27684l.remove(cVar2);
        }
        this.d.e(57005);
        this.d.u();
        this.d = null;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i10, int i11) {
        String str = f18592l;
        Log.println(3, str, "onStartCommand: intent = " + intent + ", flags = " + i10 + ", startId = " + i11);
        startForeground(1, b());
        if (intent != null) {
            Bundle bundleExtra = intent.getBundleExtra("args");
            if ("com.xiaomi.camera.videocast.action.START_ADVERTISING".equals(intent.getAction())) {
                Log.println(3, str, "startAdvertising");
                e(this, i.b);
                VideoCastTileService.c();
                Handler handler = this.e;
                d dVar = this.f18602k;
                handler.removeCallbacks(dVar);
                this.e.postDelayed(dVar, 5000L);
                if (this.d != null) {
                    Log.println(3, str, "sending CMD_START_SERVICE");
                    this.d.e(47806);
                }
            } else if ("com.xiaomi.camera.videocast.action.STOP_ADVERTISING".equals(intent.getAction())) {
                f();
            } else {
                if ("com.xiaomi.camera.videocast.action.SEND_PAYLOAD".equals(intent.getAction())) {
                    Log.println(3, str, "sendPayload");
                    if (this.d != null && bundleExtra != null) {
                        Log.println(3, str, "sending CMD_SEND_PAYLOAD");
                        Message messageObtain = Message.obtain(this.d.b, ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_R5G5B5);
                        messageObtain.arg1 = bundleExtra.getInt("device_id", 0);
                        messageObtain.obj = nb.h.b(bundleExtra);
                        e.c cVar = this.d.b;
                        if (cVar != null) {
                            cVar.sendMessage(messageObtain);
                        }
                    }
                } else if ("com.xiaomi.camera.videocast.action.DISCONNET".equals(intent.getAction())) {
                    Log.println(3, str, "disconnect");
                    if (this.d != null) {
                        Log.println(3, str, "sending CMD_DISCONNECT");
                        Message messageObtain2 = Message.obtain(this.d.b, ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_R5G6B5);
                        messageObtain2.arg1 = bundleExtra != null ? bundleExtra.getInt("device_id", 0) : 0;
                        e.c cVar2 = this.d.b;
                        if (cVar2 != null) {
                            cVar2.sendMessage(messageObtain2);
                        }
                    }
                } else if ("com.xiaomi.camera.videocast.action.FORCE_DISCONNECT".equals(intent.getAction())) {
                    Log.println(3, str, "forceDisconnect");
                    this.f18598g = true;
                }
            }
        }
        return super.onStartCommand(intent, i10, i11);
    }
}
