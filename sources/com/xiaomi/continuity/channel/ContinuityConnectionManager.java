package com.xiaomi.continuity.channel;

import A.C0644w3;
import A.W2;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.xiaomi.continuity.ServiceName;
import com.xiaomi.continuity.netbus.LinkAddress;
import com.xiaomi.onetrack.api.al;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import jc.InterfaceC2815b;
import jc.i;
import mc.C2974a;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public class ContinuityConnectionManager {
    private static final String TAG = "ContinuityConnection.Manager";
    private static ContinuityConnectionManager sInstance;
    private final Context mContext;
    private final String mPackageName;
    private jc.f mService;
    private String mApiFeature = null;
    private final HashMap<ServiceName, com.xiaomi.continuity.channel.a> mServerChannelListener = new HashMap<>();

    public class a implements InterfaceC2815b {
        public a() {
        }

        @Override // jc.InterfaceC2815b
        public final void onBinderDied() {
            C2974a.c(ContinuityConnectionManager.TAG, "onBinderDied.", new Object[0]);
            synchronized (ContinuityConnectionManager.this) {
                ContinuityConnectionManager.this.mService = null;
                ContinuityConnectionManager.this.mApiFeature = null;
            }
            synchronized (ContinuityConnectionManager.this.mServerChannelListener) {
                ContinuityConnectionManager.this.mServerChannelListener.clear();
            }
        }

        @Override // jc.InterfaceC2815b
        public final void onDisconnected() {
            synchronized (ContinuityConnectionManager.this) {
                ContinuityConnectionManager.this.mService = null;
                ContinuityConnectionManager.this.mApiFeature = null;
            }
            synchronized (ContinuityConnectionManager.this.mServerChannelListener) {
                ContinuityConnectionManager.this.mServerChannelListener.clear();
            }
        }
    }

    public class b extends com.xiaomi.continuity.channel.a {
        public b(int i10, ChannelInnerListener channelInnerListener) {
            super(channelInnerListener);
        }

        @Override // com.xiaomi.continuity.channel.a, jc.InterfaceC2815b
        public final void onBinderDied() {
            super.onBinderDied();
            ContinuityConnectionManager.this.removeServiceListener(this);
        }

        @Override // com.xiaomi.continuity.channel.a, com.xiaomi.continuity.channel.c
        public final void onChannelCreateFailed(String str, ServiceName serviceName, int i10, int i11) {
            super.onChannelCreateFailed(str, serviceName, i10, i11);
            ContinuityConnectionManager.this.removeServiceListener(this);
        }

        @Override // com.xiaomi.continuity.channel.a, com.xiaomi.continuity.channel.c
        public final void onChannelRelease(int i10, int i11) {
            super.onChannelRelease(i10, i11);
            ContinuityConnectionManager.this.removeServiceListener(this);
        }
    }

    public class c extends com.xiaomi.continuity.channel.a {
        public c(int i10, ChannelInnerListener channelInnerListener) {
            super(channelInnerListener);
        }

        @Override // com.xiaomi.continuity.channel.a, jc.InterfaceC2815b
        public final void onBinderDied() {
            super.onBinderDied();
            ContinuityConnectionManager.this.removeServiceListener(this);
        }

        @Override // com.xiaomi.continuity.channel.a, com.xiaomi.continuity.channel.c
        public final void onChannelCreateFailed(String str, ServiceName serviceName, int i10, int i11) {
            super.onChannelCreateFailed(str, serviceName, i10, i11);
            ContinuityConnectionManager.this.removeServiceListener(this);
        }

        @Override // com.xiaomi.continuity.channel.a, com.xiaomi.continuity.channel.c
        public final void onChannelRelease(int i10, int i11) {
            super.onChannelRelease(i10, i11);
            ContinuityConnectionManager.this.removeServiceListener(this);
        }
    }

    private ContinuityConnectionManager(jc.f fVar, Context context) {
        this.mService = fVar;
        this.mContext = context;
        this.mPackageName = context.getPackageName();
        getApiFeature();
        addServiceListener(new a());
    }

    private boolean checkApiFeatureStatusChanged() {
        return i.b(getApiFeature(), "channel.NOTIFY_QOS_STATUS_CHANGED");
    }

    private boolean checkApiFeatureSupportSdkNegotiation() {
        return i.b(getApiFeature(), "channel.SDK_SUPPORT_NEGOTIATION");
    }

    private boolean checkApiFeatureUserData() {
        return i.b(getApiFeature(), "channel.CONFIRM_WITH_USER_DATA");
    }

    public static synchronized ContinuityConnectionManager getInstance(Context context) {
        try {
            if (sInstance == null) {
                sInstance = new ContinuityConnectionManager(getSystemService(context), context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return sInstance;
    }

    private RuntimeException getRuntimeException(RemoteException remoteException) {
        return Build.VERSION.SDK_INT >= 30 ? remoteException.rethrowFromSystemServer() : new RuntimeException(remoteException);
    }

    private synchronized jc.f getService() {
        try {
            jc.f fVar = this.mService;
            if (fVar == null || !fVar.asBinder().isBinderAlive() || !this.mService.asBinder().pingBinder()) {
                this.mService = getSystemService(this.mContext);
            }
            if (this.mService == null) {
                C2974a.b(TAG, null, "get Service binder fail", new Object[0]);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.mService;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0047, code lost:
    
        if (r4 == null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0049, code lost:
    
        r9 = jc.f.a.f23065a;
        r9 = r4.queryLocalInterface("com.xiaomi.continuity.IContinuityConnectionManager");
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0051, code lost:
    
        if (r9 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0055, code lost:
    
        if ((r9 instanceof jc.f) == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005a, code lost:
    
        r9 = new jc.f.a.C0317a();
        r9.f23066a = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0061, code lost:
    
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0062, code lost:
    
        mc.C2974a.b(com.xiaomi.continuity.channel.ContinuityConnectionManager.TAG, null, "getSystemService fail", new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006b, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:?, code lost:
    
        return (jc.f) r9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static jc.f getSystemService(Context context) {
        jc.d dVarA = jc.d.a(context);
        dVarA.getClass();
        int i10 = 0;
        IBinder iBinder = null;
        while (true) {
            if (i10 >= 3) {
                break;
            }
            try {
                iBinder = (IBinder) dVarA.b.g(new jc.c()).get(1L, TimeUnit.SECONDS);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            if (iBinder != null) {
                synchronized (dVarA.d) {
                    try {
                        if (!dVarA.d.contains("continuity_connection")) {
                            dVarA.d.add("continuity_connection");
                        }
                    } finally {
                    }
                }
            } else {
                i10++;
            }
        }
    }

    public void addServiceListener(InterfaceC2815b interfaceC2815b) {
        jc.d dVarA = jc.d.a(this.mContext);
        dVarA.getClass();
        Objects.requireNonNull(interfaceC2815b);
        dVarA.f23062c.add(interfaceC2815b);
    }

    public int confirmChannel(int i10, int i11, ChannelConfirmOptions channelConfirmOptions) {
        jc.f service = getService();
        try {
            if (service == null) {
                C2974a.b(TAG, null, "Cannot confirm channel because service not bind.", new Object[0]);
                return 1101000;
            }
            if (checkApiFeatureSupportSdkNegotiation()) {
                service.i0(i10, i11, channelConfirmOptions);
            } else if (checkApiFeatureUserData()) {
                service.U(i10, i11, channelConfirmOptions.getUserData());
            } else {
                service.Q(i10, i11);
            }
            return 0;
        } catch (RemoteException e) {
            C2974a.b(TAG, e, "confirmChannel:", new Object[0]);
            return 1101000;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:13:0x0056) to fix multi-entry loop: BACK_EDGE: B:13:0x0056 -> B:14:0x0057 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0057, code lost:
    
        r8 = -3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int createChannel(LinkAddress linkAddress, ServiceName serviceName, ClientChannelOptionsV2 clientChannelOptionsV2, ChannelInnerListener channelInnerListener, Executor executor) {
        jc.f service;
        Objects.requireNonNull(linkAddress, "deviceId must not be null");
        Objects.requireNonNull(serviceName, "serviceName must not be null");
        Objects.requireNonNull(clientChannelOptionsV2, "options must not be null");
        Objects.requireNonNull(channelInnerListener, "listener must not be null");
        Objects.requireNonNull(executor, "executor must not be null");
        c cVar = new c(clientChannelOptionsV2.getTrustLevel(), channelInnerListener);
        try {
            addServiceListener(cVar);
            service = getService();
        } catch (RemoteException e) {
            C2974a.b(TAG, e, "createChannel:", new Object[0]);
        }
        int iU = service != null ? checkApiFeatureUserData() ? service.u(this.mPackageName, linkAddress, serviceName, clientChannelOptionsV2, cVar) : service.z(this.mPackageName, linkAddress, serviceName, clientChannelOptionsV2.toClientChannelOptions(), cVar) : -3;
        if (iU < 0) {
            removeServiceListener(cVar);
        }
        return iU;
    }

    public int destroyChannel(int i10) {
        jc.f service = getService();
        try {
            if (service != null) {
                service.D(i10);
                return 0;
            }
            C2974a.b(TAG, null, "Cannot destroy channel because service not bind.", new Object[0]);
            return 1101000;
        } catch (RemoteException e) {
            C2974a.b(TAG, e, "destroyChannel:", new Object[0]);
            return 1101000;
        }
    }

    public String getApiFeature() {
        jc.f service;
        if (this.mApiFeature == null && (service = getService()) != null) {
            try {
                this.mApiFeature = service.i();
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        return this.mApiFeature;
    }

    public Bundle getChannelInfoExt(int i10, int i11) {
        jc.f service = getService();
        if (service != null) {
            try {
                return service.f0(i10, i11);
            } catch (RemoteException e) {
                C2974a.b(TAG, e, "getChannelInfoExt:", new Object[0]);
            }
        }
        Bundle bundle = new Bundle();
        bundle.putInt(al.f19774N, 1101000);
        return bundle;
    }

    public void notifyChannelServerConnected(ServiceName serviceName, int i10) {
        jc.f service = getService();
        try {
            if (service == null) {
                C2974a.b(TAG, null, "Cannot notify channel connected success because service not bind.", new Object[0]);
            } else if (i.b(getApiFeature(), "channel.NOTIFY_SERVER_CONNECTED")) {
                service.k(serviceName, i10);
            }
        } catch (RemoteException e) {
            C2974a.b(TAG, e, "notifyChannelServerConnected:", new Object[0]);
        }
    }

    public void notifyChannelServerCreateFailed(int i10) {
        jc.f service = getService();
        try {
            if (service != null) {
                service.b0(i10, 0);
            } else {
                C2974a.b(TAG, null, "Cannot notify channel created failed because service not bind.", new Object[0]);
            }
        } catch (RemoteException e) {
            C2974a.b(TAG, e, "notifyChannelServerCreateFailed:", new Object[0]);
        }
    }

    public void notifyChannelServerCreated(int i10, int i11) {
        if (i11 <= 0 || i11 > 65535) {
            C2974a.b(TAG, null, C0644w3.i("invalid port = ", i11), new Object[0]);
            notifyChannelServerCreateFailed(i10);
            return;
        }
        jc.f service = getService();
        try {
            if (service != null) {
                service.b0(i10, i11);
            } else {
                C2974a.b(TAG, null, "Cannot notify channel created success because service not bind.", new Object[0]);
            }
        } catch (RemoteException e) {
            C2974a.b(TAG, e, "notifyChannelServerCreated:", new Object[0]);
        }
    }

    public int registerChannelListener(ServiceName serviceName, ServerChannelOptions serverChannelOptions, ChannelInnerListener channelInnerListener, Executor executor) {
        Objects.requireNonNull(serviceName, "serviceName must not be null");
        Objects.requireNonNull(serverChannelOptions, "options must not be null");
        Objects.requireNonNull(channelInnerListener, "listener must not be null");
        Objects.requireNonNull(executor, "executor must not be null");
        try {
            synchronized (this.mServerChannelListener) {
                try {
                    jc.f service = getService();
                    if (service == null) {
                        return 1101000;
                    }
                    if (this.mServerChannelListener.get(serviceName) != null) {
                        throw new RuntimeException("already register");
                    }
                    serverChannelOptions.getTrustLevel();
                    com.xiaomi.continuity.channel.a aVar = new com.xiaomi.continuity.channel.a(channelInnerListener);
                    addServiceListener(aVar);
                    this.mServerChannelListener.put(serviceName, aVar);
                    int iN = service.N(this.mPackageName, serviceName, serverChannelOptions, aVar);
                    if (iN != 0) {
                        this.mServerChannelListener.remove(serviceName);
                        removeServiceListener(aVar);
                    }
                    return iN;
                } finally {
                }
            }
        } catch (RemoteException e) {
            C2974a.b(TAG, e, "RemoteException registerChannelListener:", new Object[0]);
            return 1101000;
        }
    }

    public void removeServiceListener(InterfaceC2815b interfaceC2815b) {
        jc.d.a(this.mContext).f23062c.remove(interfaceC2815b);
    }

    public int send(int i10, byte[] bArr, Bundle bundle, SendResultCallback sendResultCallback, Executor executor) {
        Objects.requireNonNull(bArr, "data must not be null");
        Objects.requireNonNull(sendResultCallback);
        Objects.requireNonNull(executor);
        jc.f service = getService();
        try {
            if (service != null) {
                return service.w(i10, bArr, bundle, new f(sendResultCallback, executor));
            }
            C2974a.b(TAG, null, "Cannot send data because service not bind.", new Object[0]);
            return 3;
        } catch (RemoteException e) {
            C2974a.b(TAG, e, "send:", new Object[0]);
            return 3;
        }
    }

    public void unbindService() {
        if (this.mService != null) {
            C2974a.c(TAG, "unbind Connection Service", new Object[0]);
            jc.d dVarA = jc.d.a(this.mContext);
            synchronized (dVarA.d) {
                try {
                    if (dVarA.d.contains("continuity_connection")) {
                        dVarA.d.remove("continuity_connection");
                    }
                    if (dVarA.d.isEmpty() || (dVarA.d.size() == 1 && dVarA.d.contains("universal_feature_manager_service"))) {
                        dVarA.d.clear();
                        jc.e eVar = dVarA.b;
                        eVar.f23315m = true;
                        eVar.f23310h.post(new W2(eVar, 26));
                    }
                } finally {
                }
            }
            synchronized (this) {
                this.mService = null;
            }
        }
    }

    public int unregisterChannelListener(ServiceName serviceName) {
        Objects.requireNonNull(serviceName, "serviceName must not be null");
        try {
            synchronized (this.mServerChannelListener) {
                try {
                    com.xiaomi.continuity.channel.a aVarRemove = this.mServerChannelListener.remove(serviceName);
                    if (aVarRemove == null) {
                        C2974a.b(TAG, null, "Cannot unregister channel listener because it is never registered.", new Object[0]);
                        return 1103000;
                    }
                    removeServiceListener(aVarRemove);
                    jc.f service = getService();
                    if (service != null) {
                        return service.n0(serviceName);
                    }
                    C2974a.b(TAG, null, "Cannot unregister channel listener because service not bind.", new Object[0]);
                    return 1101000;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (RemoteException e) {
            C2974a.b(TAG, e, "unregisterChannelListener:", new Object[0]);
            return 1101000;
        }
    }

    /* JADX DEBUG: Duplicate block (B:13:0x0056) to fix multi-entry loop: BACK_EDGE: B:13:0x0056 -> B:14:0x0057 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0057, code lost:
    
        r8 = -3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int createChannel(String str, ServiceName serviceName, ClientChannelOptionsV2 clientChannelOptionsV2, ChannelInnerListener channelInnerListener, Executor executor) {
        jc.f service;
        Objects.requireNonNull(str, "deviceId must not be null");
        Objects.requireNonNull(serviceName, "serviceName must not be null");
        Objects.requireNonNull(clientChannelOptionsV2, "options must not be null");
        Objects.requireNonNull(channelInnerListener, "listener must not be null");
        Objects.requireNonNull(executor, "executor must not be null");
        b bVar = new b(clientChannelOptionsV2.getTrustLevel(), channelInnerListener);
        try {
            addServiceListener(bVar);
            service = getService();
        } catch (RemoteException e) {
            C2974a.b(TAG, e, "createChannel:", new Object[0]);
        }
        int iA = service != null ? checkApiFeatureUserData() ? service.a(this.mPackageName, str, serviceName, clientChannelOptionsV2, bVar) : service.F(this.mPackageName, str, serviceName, clientChannelOptionsV2.toClientChannelOptions(), bVar) : -3;
        if (iA < 0) {
            removeServiceListener(bVar);
        }
        return iA;
    }
}
