package com.android.camera2.compat.theme.custom.mm.friend.wizad;

import A.N2;
import A.P;
import A.S;
import A.W;
import I0.c;
import Ib.g;
import Ib.i;
import L0.C0928u;
import V3.U;
import Xb.G;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera2.compat.theme.custom.mm.friend.FriendModeError;
import com.xiaomi.camera.basic.Global;
import java.net.Socket;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import ob.C3107a;
import ob.d;
import ob.j;
import ob.k;
import ob.n;
import ob.q;
import org.json.JSONObject;
import pb.C3154a;
import rb.e;
import rb.f;
import tb.C3377a;

/* JADX INFO: loaded from: classes2.dex */
public class FriendWizard implements Handler.Callback {
    private static final String TAG = C3377a.a("FriendWizard");
    private final ICallBack iCallBack;
    private final ActivityBase mActivity;
    private e mClientManager;
    private ConnectivityManager mConnectivityManager;
    private e mServerManager;
    private final q mSocketManager;
    private ConnectivityManager.NetworkCallback mWiFiStateCallback;
    private final Map<String, c> mRemoteDeviceCache = new ConcurrentHashMap();
    private String mSelectedRemoteDeviceId = "NA";
    private final AtomicBoolean isStopClientByMe = new AtomicBoolean(false);
    private final Handler mTimerThreadHandler = new Handler(Looper.getMainLooper(), this);
    private final f eventsIDM = new f() { // from class: com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizard.1
        private void handleEndpointFound(@NonNull c cVar) {
            Log.println(3, FriendWizard.TAG, "handleEndpointFound: " + cVar.d);
            Fragment fragmentFindFragmentByTag = FriendWizard.this.mActivity.getSupportFragmentManager().findFragmentByTag(FriendWizard.TAG);
            if (fragmentFindFragmentByTag == null || !FriendWizardFragment.class.isAssignableFrom(fragmentFindFragmentByTag.getClass())) {
                return;
            }
            ((FriendWizardFragment) fragmentFindFragmentByTag).onAvailabilityStateChanged(cVar);
        }

        @JacocoForceIgnore
        private void handleEndpointLost(@NonNull c cVar) {
            Log.println(3, FriendWizard.TAG, "handleEndpointLost: " + cVar.d);
            Fragment fragmentFindFragmentByTag = FriendWizard.this.mActivity.getSupportFragmentManager().findFragmentByTag(FriendWizard.TAG);
            if (fragmentFindFragmentByTag == null || !FriendWizardFragment.class.isAssignableFrom(fragmentFindFragmentByTag.getClass())) {
                return;
            }
            ((FriendWizardFragment) fragmentFindFragmentByTag).onAvailabilityStateChanged(cVar);
        }

        @Override // rb.f
        public void onAdvertingResult(boolean z4) {
            if (z4) {
                Log.println(3, FriendWizard.TAG, "onAdvertingResult server advertising success");
                FriendWizard.this.createTcpServerChannel();
            }
        }

        @Override // rb.f
        public void onDiscoveryResult(boolean z4) {
            if (z4) {
                Log.println(3, FriendWizard.TAG, "onDiscoveryResult: client discovery success");
            }
        }

        @Override // rb.f
        public void onEndpointFound(C3154a c3154a, int i10) {
            G.a();
            String str = c3154a.b;
            if (str == null || str.isEmpty()) {
                return;
            }
            String strA = pb.b.a();
            String str2 = c3154a.f27475a;
            if (str2 == null || str2.isEmpty() || strA.equals(str2)) {
                return;
            }
            c cVar = (c) FriendWizard.this.mRemoteDeviceCache.get(str);
            if (cVar == null) {
                cVar = new c(str2, c3154a.b, c3154a.f27476c);
                FriendWizard.this.mRemoteDeviceCache.put(str, cVar);
            }
            handleEndpointFound(cVar);
            i iVar = new i();
            iVar.f3746a = "key_multi_link_click";
            g gVar = new g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            S.l(iVar, "attr_feature_name", i10 == 1 ? "lyra" : "idm", "attr_module_name", "M_capture_");
        }

        @Override // rb.f
        public void onEndpointLost(C3154a c3154a) {
            com.android.camera.log.Log.d(FriendWizard.TAG, "onEndpointLost: unused", new Object[0]);
        }

        @Override // rb.f
        public void onServiceBind() {
            com.android.camera.log.Log.d(FriendWizard.TAG, "onServiceBind: ", new Object[0]);
        }

        @Override // rb.f
        public void onServiceError(int i10, String str) {
            G.a();
            FriendWizard.this.stopIDMServerManager();
            FriendWizard.this.stopIDMClientManager();
            if (FriendWizard.this.iCallBack != null) {
                FriendWizard.this.iCallBack.onStartError(new FriendModeError(1, "IDM\u3000onServiceError"));
            }
        }

        @Override // rb.f
        public void onServiceUnbind() {
            com.android.camera.log.Log.d(FriendWizard.TAG, "onServiceUnbind: ", new Object[0]);
        }
    };
    private final k eventsTCP = new AnonymousClass2();

    /* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizard$2, reason: invalid class name */
    public class AnonymousClass2 implements k {
        public AnonymousClass2() {
        }

        private void handleConnectivityStateChanged(@NonNull c cVar) {
            Log.println(3, FriendWizard.TAG, "handleConnectivityStateChanged: " + cVar.d);
            Fragment fragmentFindFragmentByTag = FriendWizard.this.mActivity.getSupportFragmentManager().findFragmentByTag(FriendWizard.TAG);
            if (fragmentFindFragmentByTag == null || !FriendWizardFragment.class.isAssignableFrom(fragmentFindFragmentByTag.getClass())) {
                return;
            }
            ((FriendWizardFragment) fragmentFindFragmentByTag).onConnectivityStateChanged(cVar);
        }

        @Override // ob.k
        public void onChannelClose(boolean z4) {
            Log.println(3, FriendWizard.TAG, "onChannelClose: isServer = " + z4);
            if (z4) {
                if (FriendWizard.this.mSocketManager.e()) {
                    FriendWizard.this.mSocketManager.b();
                }
                FriendWizard.this.stopTimer(Timer.TIMER_TYPE_RESET_CONNECTION);
                if (FriendWizard.this.iCallBack != null) {
                    FriendWizard.this.iCallBack.onFriendModeServerReceiveCancelConnect();
                    return;
                }
                return;
            }
            com.android.camera.log.Log.d(FriendWizard.TAG, "onChannelClose: isStopClientByMe = " + FriendWizard.this.isStopClientByMe.get(), new Object[0]);
            if (!FriendWizard.this.isStopClientByMe.get()) {
                if (!FriendWizard.this.mSocketManager.d()) {
                    FriendWizard friendWizard = FriendWizard.this;
                    c remoteDeviceById = friendWizard.getRemoteDeviceById(friendWizard.getSelectedRemoteDeviceId());
                    if (remoteDeviceById != null) {
                        remoteDeviceById.f3638i = 4;
                        handleConnectivityStateChanged(remoteDeviceById);
                    }
                } else if (FriendWizard.this.iCallBack != null) {
                    FriendWizard.this.iCallBack.onRemoteCancel();
                }
            }
            FriendWizard.this.stopFriendShotService();
            FriendWizard.this.isStopClientByMe.set(false);
        }

        @Override // ob.k
        public void onChannelError(n nVar, boolean z4, String str) {
            String str2 = FriendWizard.TAG;
            StringBuilder sbH = P.h("onChannelError: isServer = ", " \n", z4);
            sbH.append(C3377a.d(str));
            Log.println(3, str2, sbH.toString());
            if (!z4 || FriendWizard.this.iCallBack == null) {
                return;
            }
            FriendWizard.this.iCallBack.onStartError(new FriendModeError(2, N2.g("onChannelError:", str)));
        }

        @Override // ob.k
        public void onClientCancel(String str) {
            FriendWizard.this.stopTimer(Timer.TIMER_TYPE_CANCEL_CONNECTION);
            if (FriendWizard.this.iCallBack != null) {
                FriendWizard.this.iCallBack.onFriendModeServerReceiveCancelConnect();
            }
        }

        @Override // ob.k
        public void onClientConnected(String str) {
            Log.println(3, FriendWizard.TAG, "onClientConnected: " + C3377a.d(str));
            FriendWizard friendWizard = FriendWizard.this;
            c remoteDeviceById = friendWizard.getRemoteDeviceById(friendWizard.getSelectedRemoteDeviceId());
            if (remoteDeviceById != null) {
                remoteDeviceById.f3638i = 1;
                com.android.camera.log.Log.d(FriendWizard.TAG, "onConnected: handleConnectivityStateChanged", new Object[0]);
                handleConnectivityStateChanged(remoteDeviceById);
            }
        }

        @Override // ob.k
        public void onClientHeartbeat() {
        }

        @Override // ob.k
        @JacocoForceIgnore
        public void onClientInvite(String str) {
            Log.println(3, FriendWizard.TAG, "onClientInvite");
            FriendWizard.this.mSocketManager.g();
            if (FriendWizard.this.iCallBack != null) {
                FriendWizard.this.iCallBack.onFriendModeServerReceiveConnect(FriendWizard.this.getDeviceNameByIp(str));
            }
        }

        @Override // ob.k
        public void onClientLeave(String str) {
        }

        @Override // ob.k
        public void onClientRejectAck(String str) {
        }

        @Override // ob.k
        public void onClientStreamState(boolean z4) {
        }

        @Override // ob.k
        public void onConnected(boolean z4) {
            Socket socket;
            if (z4) {
                Log.println(3, FriendWizard.TAG, "onConnected: server");
                FriendWizard.this.mSocketManager.g();
                FriendWizard.this.startTimer(Timer.TIMER_TYPE_RESET_CONNECTION);
                if (FriendWizard.this.iCallBack != null) {
                    q qVar = FriendWizard.this.mSocketManager;
                    C3107a c3107a = qVar.d;
                    String hostAddress = null;
                    if (c3107a != null && c3107a.a() && (socket = qVar.d.b.f27205c.f27207c) != null) {
                        hostAddress = socket.getInetAddress().getHostAddress();
                    }
                    FriendWizard.this.iCallBack.onFriendModeServerReceiveConnect(FriendWizard.this.getDeviceNameByIp(hostAddress));
                }
            }
        }

        @Override // ob.k
        public void onExtendMsg(final String str, final String str2) {
            com.android.camera.log.Log.d(FriendWizard.TAG, N2.g("onExtendMsg: msg = ", str2), new Object[0]);
            U.impl().ifPresent(new Consumer() { // from class: com.android.camera2.compat.theme.custom.mm.friend.wizad.a
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ((U) obj).onExtendMsgFromRemoteReceived(str, str2);
                }
            });
        }

        @Override // ob.k
        public void onFriendReady(String str) {
            if (FriendWizard.this.iCallBack != null) {
                FriendWizard.this.stopFriendShotService();
                FriendWizard.this.iCallBack.onFriendReady(str);
            }
        }

        @Override // ob.k
        public void onServerAcceptInvite(String str) {
            c cVar;
            Log.println(3, FriendWizard.TAG, "onServerAcceptInvite: " + C3377a.d(str));
            FriendWizard.this.stopTimer(Timer.TIMER_TYPE_CANCEL_CONNECTION);
            Iterator it = FriendWizard.this.mRemoteDeviceCache.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    cVar = null;
                    break;
                }
                cVar = (c) it.next();
                if (cVar != null && str.equals(cVar.e)) {
                    break;
                }
            }
            if (cVar != null) {
                cVar.f3638i = 2;
                handleConnectivityStateChanged(cVar);
            }
            if (FriendWizard.this.iCallBack != null) {
                FriendWizard.this.iCallBack.onFriendModeConnectSuccess(str);
            }
        }

        @Override // ob.k
        public void onServerHeartBeatAck() {
            com.android.camera.log.Log.d(FriendWizard.TAG, "onServerHeartBeatAck: ", new Object[0]);
        }

        @Override // ob.k
        public void onServerRejectInvite(String str) {
            c cVar;
            Log.println(3, FriendWizard.TAG, "onServerRejectInvite: " + C3377a.d(str));
            FriendWizard.this.stopTimer(Timer.TIMER_TYPE_CANCEL_CONNECTION);
            FriendWizard.this.sendRejectAck();
            Iterator it = FriendWizard.this.mRemoteDeviceCache.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    cVar = null;
                    break;
                }
                cVar = (c) it.next();
                if (cVar != null && str.equals(cVar.e)) {
                    break;
                }
            }
            if (cVar != null) {
                cVar.f3638i = 4;
                handleConnectivityStateChanged(cVar);
            }
        }

        @Override // ob.k
        public void onServerTimeOut() {
            FriendWizard.this.stopFriendShotService();
            FriendWizard.this.stopTcpChannel();
            FriendWizard.this.release();
            if (FriendWizard.this.iCallBack != null) {
                FriendWizard.this.iCallBack.onServerTimeOut();
            }
            i iVar = new i();
            iVar.f3746a = "key_multi_link_click";
            g gVar = new g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.a(new Nb.a("tips_signal_lost", "master", null));
            iVar.d();
        }

        @Override // ob.k
        public void onStreamStart(String str, String str2) {
            Log.println(3, FriendWizard.TAG, "onStreamStart: " + C3377a.d(str) + str2);
            FriendWizard.this.stopTimer(Timer.TIMER_TYPE_CONNECT_ACK);
            if (FriendWizard.this.iCallBack != null) {
                FriendWizard.this.stopFriendShotService();
                FriendWizard.this.iCallBack.onStreamStart(str, str2);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizard$3, reason: invalid class name */
    public class AnonymousClass3 extends ConnectivityManager.NetworkCallback {
        public AnonymousClass3() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onLost$0() {
            FriendWizard.this.handleWifiLost();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(@NonNull Network network) {
            Log.println(3, FriendWizard.TAG, "WiFi connection onAvailable: ");
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(@NonNull Network network) {
            Log.println(3, FriendWizard.TAG, "WiFi connection lost: " + network);
            ActivityBase activity = FriendWizard.this.getActivity();
            if (activity == null || activity.isFinishing()) {
                return;
            }
            activity.runOnUiThread(new Runnable() { // from class: com.android.camera2.compat.theme.custom.mm.friend.wizad.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f17303a.lambda$onLost$0();
                }
            });
        }
    }

    public interface ICallBack {
        void onFriendModeCancel();

        void onFriendModeConnectSuccess(String str);

        void onFriendModeServerReceiveCancelConnect();

        void onFriendModeServerReceiveConnect(String str);

        void onFriendReady(String str);

        void onRemoteCancel();

        void onRemoteError();

        void onServerTimeOut();

        void onStartError(FriendModeError friendModeError);

        void onStreamStart(String str, String str2);
    }

    public enum Timer {
        TIMER_TYPE_CANCEL_DISCOVERY(65281, 60000),
        TIMER_TYPE_CANCEL_CONNECTION(65282, 30000),
        TIMER_TYPE_RESET_STATE(65283, 5000),
        TIMER_TYPE_RESET_CONNECTION(65284, 35000),
        TIMER_TYPE_CONNECT_ACK(65285, 5000);

        public final long delayMillis;
        public final int type;

        Timer(int i10, long j10) {
            this.type = i10;
            this.delayMillis = j10;
        }
    }

    public FriendWizard(ActivityBase activityBase, ICallBack iCallBack) {
        if (activityBase == null) {
            throw new IllegalArgumentException("Activity must not be null");
        }
        this.mActivity = activityBase;
        this.iCallBack = iCallBack;
        this.mSocketManager = q.b.f27203a;
    }

    private void createIDMClientManager() {
        stopIDMClientManager();
        Log.println(3, TAG, "createIDMClientManager");
        e eVarO = e.o(Global.getApplication(), 2, (byte) 4);
        this.mClientManager = eVarO;
        eVarO.n(this.eventsIDM);
        this.mClientManager.i();
        this.mClientManager.e(47806);
    }

    private void createIDMServerManager() {
        stopIDMServerManager();
        Log.println(3, TAG, "createIDMServerManager");
        e eVarO = e.o(Global.getApplication(), 1, (byte) 0);
        this.mServerManager = eVarO;
        eVarO.n(this.eventsIDM);
        this.mServerManager.i();
        this.mServerManager.e(47806);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getDeviceNameByIp(String str) {
        String str2;
        for (c cVar : this.mRemoteDeviceCache.values()) {
            if (cVar != null && (str2 = cVar.e) != null && str2.equals(str)) {
                return cVar.d;
            }
        }
        return "";
    }

    private String getIpByDeviceId(String str) {
        Iterator<Map.Entry<String, c>> it = this.mRemoteDeviceCache.entrySet().iterator();
        while (it.hasNext()) {
            c value = it.next().getValue();
            if (value.b.equals(str)) {
                return value.e;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleWifiLost() {
        q qVar = q.b.f27203a;
        if (!qVar.e() && !qVar.d()) {
            stopFriendShotService();
            stopTcpChannel();
        }
        showNoWifiView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getRemoteDeviceList$0(c cVar) {
        return cVar.f3637h == 1;
    }

    private void registerWifiState() {
        this.mConnectivityManager = (ConnectivityManager) Global.getApplication().getSystemService("connectivity");
        this.mWiFiStateCallback = new AnonymousClass3();
        ConnectivityManager connectivityManager = this.mConnectivityManager;
        if (connectivityManager != null) {
            try {
                connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), this.mWiFiStateCallback);
            } catch (Exception e) {
                com.android.camera.log.Log.d(TAG, W.d(e, "registerWifiState: "), new Object[0]);
            }
        }
    }

    private void showDialog(@StringRes int i10) {
        if (this.mActivity == null) {
            return;
        }
        String str = TAG;
        Log.println(3, str, "showDialog: ");
        Fragment fragmentFindFragmentByTag = this.mActivity.getSupportFragmentManager().findFragmentByTag(str);
        if (fragmentFindFragmentByTag != null && FriendWizardFragment.class.isAssignableFrom(fragmentFindFragmentByTag.getClass())) {
            ((FriendWizardFragment) fragmentFindFragmentByTag).dismissAllowingStateLoss();
        }
        if (this.mActivity.isFinishing()) {
            return;
        }
        FriendWizardFragment friendWizardFragment = new FriendWizardFragment();
        friendWizardFragment.setSetupWizard(this);
        friendWizardFragment.setAlertDialogTitle(i10);
        friendWizardFragment.show(this.mActivity.getSupportFragmentManager(), str);
    }

    private void unRegisterWifiState() {
        ConnectivityManager connectivityManager = this.mConnectivityManager;
        if (connectivityManager != null) {
            try {
                connectivityManager.unregisterNetworkCallback(this.mWiFiStateCallback);
            } catch (Exception e) {
                com.android.camera.log.Log.d(TAG, W.d(e, "unRegisterWifiState: "), new Object[0]);
            }
        }
    }

    public void cancelFriendShotService() {
        dismiss();
        ICallBack iCallBack = this.iCallBack;
        if (iCallBack != null) {
            iCallBack.onFriendModeCancel();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void connectServerChannel(String str) {
        this.isStopClientByMe.set(false);
        String ipByDeviceId = getIpByDeviceId(str);
        Log.println(3, TAG, "connectServerChannel: connectToServer:" + C3377a.d(ipByDeviceId));
        q qVar = this.mSocketManager;
        qVar.getClass();
        com.android.camera.log.Log.d("SocketManager", "connectToServer: " + C3377a.d(ipByDeviceId), new Object[0]);
        C3107a c3107a = qVar.f27197c;
        if (c3107a == null || !c3107a.a()) {
            C3107a c3107a2 = new C3107a(qVar);
            qVar.f27197c = c3107a2;
            c3107a2.d = C3107a.EnumC0371a.f27163a;
            c3107a2.e = false;
            c3107a2.f27160a.execute(new I.a(11, c3107a2, ipByDeviceId));
        } else {
            Socket socket = qVar.f27197c.b.f27205c.f27207c;
            if (ipByDeviceId.equals(socket != null ? socket.getInetAddress().getHostAddress() : null)) {
                C3107a c3107a3 = qVar.f27197c;
                c3107a3.getClass();
                JSONObject jSONObject = new JSONObject();
                C3107a.b(jSONObject, "type", 17);
                c3107a3.e(jSONObject.toString());
            }
        }
        qVar.e = qVar.f27197c;
        i iVar = new i();
        iVar.f3746a = "key_multi_link_click";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c("click_invitation", "attr_feature_name");
        iVar.d();
    }

    public void createTcpServerChannel() {
        Log.println(3, TAG, "createTcpServerChannel: ");
        this.mSocketManager.b();
    }

    public void dismiss() {
        Fragment fragmentFindFragmentByTag = this.mActivity.getSupportFragmentManager().findFragmentByTag(TAG);
        if (fragmentFindFragmentByTag == null || !FriendWizardFragment.class.isAssignableFrom(fragmentFindFragmentByTag.getClass())) {
            return;
        }
        ((FriendWizardFragment) fragmentFindFragmentByTag).dismissAllowingStateLoss();
    }

    public ActivityBase getActivity() {
        return this.mActivity;
    }

    @Nullable
    public c getRemoteDeviceById(String str) {
        if (!Objects.equals(str, "NA") && !this.mRemoteDeviceCache.isEmpty()) {
            for (c cVar : this.mRemoteDeviceCache.values()) {
                if (cVar != null && Objects.equals(cVar.b, str)) {
                    return cVar;
                }
            }
        }
        return null;
    }

    public List<c> getRemoteDeviceList() {
        return (List) this.mRemoteDeviceCache.values().stream().filter(new C0928u(2)).collect(Collectors.toList());
    }

    public String getSelectedRemoteDeviceId() {
        return this.mSelectedRemoteDeviceId;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        for (Timer timer : Timer.values()) {
            if (timer.type == message.what) {
                onTimeReached(timer);
                return true;
            }
        }
        return true;
    }

    public void handleRemoteError() {
        ICallBack iCallBack = this.iCallBack;
        if (iCallBack != null) {
            iCallBack.onRemoteError();
        }
    }

    public void onAttach() {
        Log.println(3, TAG, "onAttach: ");
        registerWifiState();
    }

    public void onDetach() {
        Log.println(3, TAG, "onDetach: ");
        unRegisterWifiState();
        dismiss();
    }

    public void onPause() {
        Log.println(3, TAG, "onPause: ");
        this.mSocketManager.f(this.eventsTCP);
    }

    public void onResume() {
        Log.println(3, TAG, "onResume: ");
        this.mSocketManager.a(this.eventsTCP);
    }

    public void onTimeReached(@NonNull Timer timer) {
        Fragment fragmentFindFragmentByTag = this.mActivity.getSupportFragmentManager().findFragmentByTag(TAG);
        if (fragmentFindFragmentByTag == null || !FriendWizardFragment.class.isAssignableFrom(fragmentFindFragmentByTag.getClass())) {
            return;
        }
        ((FriendWizardFragment) fragmentFindFragmentByTag).onTimeReached(timer);
    }

    public void release() {
        this.mRemoteDeviceCache.clear();
        dismiss();
    }

    public void sendAcceptMsg() {
        stopTimer(Timer.TIMER_TYPE_RESET_CONNECTION);
        startTimer(Timer.TIMER_TYPE_CONNECT_ACK);
        q qVar = this.mSocketManager;
        C3107a c3107a = qVar.d;
        if (c3107a != null && c3107a.a()) {
            com.android.camera.log.Log.d("SocketManager", "sendAcceptInvite: ", new Object[0]);
            C3107a c3107a2 = qVar.d;
            qVar.e = c3107a2;
            c3107a2.getClass();
            JSONObject jSONObject = new JSONObject();
            C3107a.b(jSONObject, "type", 2);
            c3107a2.e(jSONObject.toString());
        }
        i iVar = new i();
        iVar.f3746a = "key_multi_link_click";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c("accept", "attr_feature_name");
        iVar.d();
    }

    public void sendCancelConnect() {
        q qVar = this.mSocketManager;
        C3107a c3107a = qVar.f27197c;
        if (c3107a == null || !c3107a.a()) {
            return;
        }
        C3107a c3107a2 = qVar.f27197c;
        c3107a2.getClass();
        JSONObject jSONObject = new JSONObject();
        C3107a.b(jSONObject, "type", 19);
        c3107a2.e(jSONObject.toString());
    }

    public void sendExtendMsg(int i10, String str) {
        this.mSocketManager.h(i10, str);
    }

    public void sendLeave() {
        q qVar = this.mSocketManager;
        C3107a c3107a = qVar.f27197c;
        if (c3107a == null || !c3107a.a()) {
            return;
        }
        C3107a c3107a2 = qVar.f27197c;
        c3107a2.getClass();
        JSONObject jSONObject = new JSONObject();
        C3107a.b(jSONObject, "type", 20);
        c3107a2.e(jSONObject.toString());
    }

    public void sendRejectAck() {
        q qVar = this.mSocketManager;
        C3107a c3107a = qVar.f27197c;
        if (c3107a == null || !c3107a.a()) {
            return;
        }
        C3107a c3107a2 = qVar.f27197c;
        c3107a2.getClass();
        JSONObject jSONObject = new JSONObject();
        C3107a.b(jSONObject, "type", 21);
        c3107a2.e(jSONObject.toString());
    }

    public void sendRejectMsg() {
        stopTimer(Timer.TIMER_TYPE_RESET_CONNECTION);
        q qVar = this.mSocketManager;
        C3107a c3107a = qVar.d;
        if (c3107a != null && c3107a.a()) {
            com.android.camera.log.Log.d("SocketManager", "sendRejectInvite: ", new Object[0]);
            C3107a c3107a2 = qVar.f27197c;
            if (c3107a2 == null || !c3107a2.f27162f) {
                qVar.e = qVar.d;
            }
            C3107a c3107a3 = qVar.d;
            c3107a3.getClass();
            JSONObject jSONObject = new JSONObject();
            C3107a.b(jSONObject, "type", 3);
            c3107a3.e(jSONObject.toString());
        }
        stopServerChannel();
        createTcpServerChannel();
        i iVar = new i();
        iVar.f3746a = "key_multi_link_click";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c("reject", "attr_feature_name");
        iVar.d();
    }

    public void setSelectedRemoteDeviceId(String str) {
        this.mSelectedRemoteDeviceId = str;
    }

    public void showListView() {
        Fragment fragmentFindFragmentByTag = this.mActivity.getSupportFragmentManager().findFragmentByTag(TAG);
        if (fragmentFindFragmentByTag == null || !FriendWizardFragment.class.isAssignableFrom(fragmentFindFragmentByTag.getClass())) {
            return;
        }
        ((FriendWizardFragment) fragmentFindFragmentByTag).showListView();
    }

    public void showNoWifiView() {
        Fragment fragmentFindFragmentByTag = this.mActivity.getSupportFragmentManager().findFragmentByTag(TAG);
        if (fragmentFindFragmentByTag == null || !FriendWizardFragment.class.isAssignableFrom(fragmentFindFragmentByTag.getClass())) {
            return;
        }
        ((FriendWizardFragment) fragmentFindFragmentByTag).showNoWifiView();
    }

    @JacocoForceIgnore
    public void showScanView() {
        Fragment fragmentFindFragmentByTag = this.mActivity.getSupportFragmentManager().findFragmentByTag(TAG);
        if (fragmentFindFragmentByTag == null || !FriendWizardFragment.class.isAssignableFrom(fragmentFindFragmentByTag.getClass())) {
            return;
        }
        ((FriendWizardFragment) fragmentFindFragmentByTag).showScanView();
    }

    @JacocoForceIgnore
    public void startDisDiscovery() {
        e eVar = this.mClientManager;
        if (eVar == null) {
            createIDMClientManager();
        } else {
            eVar.e(256);
        }
    }

    public void startFriendShotService() {
        showDialog(R.string.fnj);
        if (getActivity() == null || pb.b.d(getActivity())) {
            String str = TAG;
            Log.println(3, str, "startFriendShotService: E");
            this.isStopClientByMe.set(false);
            this.mRemoteDeviceCache.clear();
            this.mSelectedRemoteDeviceId = "NA";
            q qVar = this.mSocketManager;
            qVar.getClass();
            com.android.camera.log.Log.d("SocketManager", "disconnectAll: ", new Object[0]);
            C3107a c3107a = qVar.f27197c;
            if (c3107a != null) {
                c3107a.f27160a.execute(new gd.i(c3107a, 5));
                qVar.f27197c = null;
            }
            j jVar = qVar.f27198f;
            if (jVar.f27189a != null) {
                com.android.camera.log.Log.d("FileChannelSession", "stopClient: ", new Object[0]);
                d dVar = jVar.f27189a;
                ExecutorService executorService = dVar.f27168c;
                if (executorService != null && !executorService.isShutdown() && !executorService.isTerminated()) {
                    executorService.execute(new com.xiaomi.mimoji.common.module.f(dVar, 4));
                }
                jVar.f27189a = null;
            }
            qVar.c();
            stopIDMServerManager();
            stopIDMClientManager();
            createIDMServerManager();
            createIDMClientManager();
            startTimer(Timer.TIMER_TYPE_CANCEL_DISCOVERY);
            Log.println(3, str, "startFriendShotService: X");
        }
    }

    public void startTimer(@NonNull Timer timer) {
        Log.println(3, TAG, "startTimer: " + timer);
        this.mTimerThreadHandler.removeMessages(timer.type);
        this.mTimerThreadHandler.sendEmptyMessageDelayed(timer.type, timer.delayMillis);
    }

    public void stopClientChannel() {
        Log.println(3, TAG, "stopClientChannel: ");
        this.isStopClientByMe.set(true);
        q qVar = this.mSocketManager;
        if (qVar != null) {
            C3107a c3107a = qVar.f27197c;
            if (c3107a != null) {
                c3107a.f27160a.execute(new gd.i(c3107a, 5));
                qVar.f27197c = null;
            }
            j jVar = qVar.f27198f;
            if (jVar.f27189a != null) {
                com.android.camera.log.Log.d("FileChannelSession", "stopClient: ", new Object[0]);
                d dVar = jVar.f27189a;
                ExecutorService executorService = dVar.f27168c;
                if (executorService != null && !executorService.isShutdown() && !executorService.isTerminated()) {
                    executorService.execute(new com.xiaomi.mimoji.common.module.f(dVar, 4));
                }
                jVar.f27189a = null;
            }
        }
    }

    public void stopDisDiscovery() {
        e eVar = this.mClientManager;
        if (eVar != null) {
            eVar.e(257);
        }
    }

    public void stopFriendShotService() {
        Log.println(3, TAG, "stopFriendShotService: ");
        stopTimer(Timer.TIMER_TYPE_CANCEL_DISCOVERY);
        stopTimer(Timer.TIMER_TYPE_RESET_CONNECTION);
        stopTimer(Timer.TIMER_TYPE_CONNECT_ACK);
        stopIDMServerManager();
        stopIDMClientManager();
    }

    public void stopIDMClientManager() {
        if (this.mClientManager != null) {
            Log.println(3, TAG, "stopIDMClientManager");
            this.mClientManager.e(57005);
            this.mClientManager.u();
            this.mClientManager.q(this.eventsIDM);
            this.mClientManager = null;
        }
    }

    public void stopIDMServerManager() {
        if (this.mServerManager != null) {
            Log.println(3, TAG, "stopIDMServerManager");
            this.mServerManager.e(57005);
            this.mServerManager.u();
            this.mServerManager.q(this.eventsIDM);
            this.mServerManager = null;
        }
    }

    public void stopServerChannel() {
        Log.println(3, TAG, "stopServerChannel: ");
        q qVar = this.mSocketManager;
        if (qVar != null) {
            qVar.c();
        }
    }

    public void stopTcpChannel() {
        Log.println(3, TAG, "stopTcpChannel: ");
        stopClientChannel();
        stopServerChannel();
    }

    public void stopTimer(@NonNull Timer timer) {
        if (this.mTimerThreadHandler.hasMessages(timer.type)) {
            Log.println(3, TAG, "stopTimer: " + timer);
            this.mTimerThreadHandler.removeMessages(timer.type);
        }
    }
}
