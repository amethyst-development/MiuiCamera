package com.xiaomi.idm.api;

import A.C0542c0;
import A.C0644w3;
import A.N;
import A.N2;
import A.P;
import A.Q;
import A.W;
import A3.C0671c2;
import Zi.c;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.google.protobuf.ByteString;
import com.google.protobuf.InvalidProtocolBufferException;
import com.xiaomi.idm.api.IDMServer;
import com.xiaomi.idm.api.IDMService;
import com.xiaomi.idm.api.proto.IDMServiceProto;
import com.xiaomi.idm.bean.ClientInfo;
import com.xiaomi.idm.bean.ConnConfig;
import com.xiaomi.idm.bean.ConnParam;
import com.xiaomi.idm.bean.EndPoint;
import com.xiaomi.idm.bean.RpcChannelStatus;
import com.xiaomi.idm.compat.proto.IPCParam;
import com.xiaomi.idm.constant.ResponseCode;
import com.xiaomi.idm.exception.EventException;
import com.xiaomi.idm.exception.IDMException;
import com.xiaomi.idm.exception.OobException;
import com.xiaomi.idm.exception.RmiException;
import com.xiaomi.idm.internal.Configuration;
import com.xiaomi.idm.internal.Connection;
import com.xiaomi.idm.task.CallFuture;
import com.xiaomi.idm.task.RecvBlockTask;
import com.xiaomi.idm.task.SendBlockTask;
import com.xiaomi.idm.util.LogUtil;
import com.xiaomi.mi_connect_service.IConnectionCallback;
import com.xiaomi.mi_connect_service.IIDMServiceProcCallback;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class IDMServer extends IDMBase {
    private static final int APPDATA_MAX_LENGTH = 256;
    public static final String PERSIST_TYPE_ACTIVITY = "activity";
    public static final String PERSIST_TYPE_SERVICE = "service";
    private static final String TAG = "IDMServer";
    private final IDMService.IDMEventCallback mEventCallback;
    private final ConcurrentHashMap<String, EventCall<?>> mEventCalls;
    private final IIDMServiceProcCallback mInnerCallback;
    private final Zi.c<String, CallFuture<String>> mOobCalls;
    private final Map<String, IDMService> mRegisteredServices;

    /* JADX INFO: renamed from: com.xiaomi.idm.api.IDMServer$1, reason: invalid class name */
    public class AnonymousClass1 implements CallFuture.Callback<byte[]> {
        final /* synthetic */ Looper val$myLooper;
        final /* synthetic */ CallFuture val$retFuture;
        final /* synthetic */ SendBlockTask val$sendBlockTask;

        public AnonymousClass1(SendBlockTask sendBlockTask, Looper looper, CallFuture callFuture) {
            this.val$sendBlockTask = sendBlockTask;
            this.val$myLooper = looper;
            this.val$retFuture = callFuture;
        }

        @Override // com.xiaomi.idm.task.CallFuture.Callback
        public void onFailed(CallFuture<byte[]> callFuture, final Throwable th2) {
            SendBlockTask sendBlockTaskPollLast = IDMServer.this.sendBlockTasks.pollLast();
            if (sendBlockTaskPollLast == null || sendBlockTaskPollLast.getBlockId() == this.val$sendBlockTask.getBlockId()) {
                IDMServer iDMServer = IDMServer.this;
                Looper looper = this.val$myLooper;
                final CallFuture callFuture2 = this.val$retFuture;
                iDMServer.tryDoOnLooper(looper, new Runnable() { // from class: com.xiaomi.idm.api.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        callFuture2.setFailed(th2);
                    }
                });
                IDMServer.this.tryStartASendBlockTask();
                return;
            }
            LogUtil.e(IDMServer.TAG, "fatal idm internal error: block in deque not match current finished block; in deque=" + sendBlockTaskPollLast.getBlockId() + " current block=" + this.val$sendBlockTask.getBlockId(), new Object[0]);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: onResponse(Lcom/xiaomi/idm/task/CallFuture;Ljava/lang/Object;)V */
        @Override // com.xiaomi.idm.task.CallFuture.Callback
        public void onResponse(CallFuture<byte[]> callFuture, final byte[] bArr) {
            SendBlockTask sendBlockTaskPollLast = IDMServer.this.sendBlockTasks.pollLast();
            if (sendBlockTaskPollLast == null || sendBlockTaskPollLast.getBlockId() == this.val$sendBlockTask.getBlockId()) {
                IDMServer iDMServer = IDMServer.this;
                Looper looper = this.val$myLooper;
                final CallFuture callFuture2 = this.val$retFuture;
                iDMServer.tryDoOnLooper(looper, new Runnable() { // from class: com.xiaomi.idm.api.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        callFuture2.setDone(bArr);
                    }
                });
                IDMServer.this.tryStartASendBlockTask();
                return;
            }
            LogUtil.e(IDMServer.TAG, "fatal idm internal error: block in deque not match current finished block; in deque=" + sendBlockTaskPollLast.getBlockId() + " current block=" + this.val$sendBlockTask.getBlockId(), new Object[0]);
        }
    }

    public static class EventCall<T> {
        IDMService.Event<T> event;
        IDMServiceProto.IDMEvent eventRequest;
        CallFuture<T> future = new CallFuture<>();

        public EventCall(IDMServiceProto.IDMEvent iDMEvent, IDMService.Event<T> event) {
            this.eventRequest = iDMEvent;
            this.event = event;
        }
    }

    public interface IDMConnectionCallback {
        void onDisconnected();

        void onFailure(ConnParam connParam, int i10, String str);

        void onSuccess(ConnParam connParam, Object obj);
    }

    public static class InternalCallback extends IConnectionCallback.Stub {
        private final IDMConnectionCallback connectionCallback;

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR (r1v0 com.xiaomi.idm.api.IDMServer$IDMConnectionCallback) A[MD:(com.xiaomi.idm.api.IDMServer$IDMConnectionCallback):void (m)] (LINE:1) call: com.xiaomi.idm.api.IDMServer.InternalCallback.<init>(com.xiaomi.idm.api.IDMServer$IDMConnectionCallback):void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public /* synthetic */ InternalCallback(IDMConnectionCallback iDMConnectionCallback, AnonymousClass1 anonymousClass1) {
            this(iDMConnectionCallback);
        }

        @Override // com.xiaomi.mi_connect_service.IConnectionCallback
        public void onDisconnected() throws RemoteException {
            IDMConnectionCallback iDMConnectionCallback = this.connectionCallback;
            if (iDMConnectionCallback != null) {
                iDMConnectionCallback.onDisconnected();
            }
        }

        @Override // com.xiaomi.mi_connect_service.IConnectionCallback
        public void onFailure(byte[] bArr) throws RemoteException {
            ConnParam connParamBuildFromProto = ConnParam.buildFromProto(bArr);
            if (connParamBuildFromProto != null) {
                int errCode = connParamBuildFromProto.getErrCode();
                String errMsg = connParamBuildFromProto.getErrMsg();
                IDMConnectionCallback iDMConnectionCallback = this.connectionCallback;
                if (iDMConnectionCallback != null) {
                    iDMConnectionCallback.onFailure(connParamBuildFromProto, errCode, errMsg);
                }
            }
        }

        @Override // com.xiaomi.mi_connect_service.IConnectionCallback
        public void onSuccess(byte[] bArr) throws RemoteException {
            IDMConnectionCallback iDMConnectionCallback;
            ConnParam connParamBuildFromProto = ConnParam.buildFromProto(bArr);
            ConnConfig config = connParamBuildFromProto == null ? null : connParamBuildFromProto.getConfig();
            if (connParamBuildFromProto == null || config == null || (iDMConnectionCallback = this.connectionCallback) == null) {
                return;
            }
            iDMConnectionCallback.onSuccess(connParamBuildFromProto, config);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private InternalCallback(IDMConnectionCallback iDMConnectionCallback) {
            this.connectionCallback = iDMConnectionCallback;
        }
    }

    public static final class RSParamBuilder {
        int commType;
        int discType;
        IDMService idmService;
        String intentStr = null;
        String intentType = null;
        byte[] privateData = new byte[0];
        int serviceSecurityType;

        public RSParamBuilder(@NonNull IDMService iDMService) {
            Objects.requireNonNull(iDMService);
            this.idmService = iDMService;
            this.discType = 195;
            this.commType = 8;
            this.serviceSecurityType = 0;
        }

        public RSParamBuilder appData(byte[] bArr) {
            this.idmService.setAppData(bArr);
            return this;
        }

        public RSParamBuilder commType(int i10) {
            this.commType = i10;
            return this;
        }

        public RSParamBuilder discType(int i10) {
            this.discType = i10;
            return this;
        }

        public RSParamBuilder intentStr(String str) {
            this.intentStr = str;
            return this;
        }

        public RSParamBuilder intentType(String str) {
            this.intentType = str;
            return this;
        }

        public RSParamBuilder privateData(@NonNull byte[] bArr) {
            this.privateData = bArr;
            return this;
        }

        public RSParamBuilder serviceSecurityType(int i10) {
            this.serviceSecurityType = i10;
            return this;
        }

        @NonNull
        public String toString() {
            return "RSParamBuilder{\nidmService[" + this.idmService.getIDMServiceProto() + "]\nintentStr[\"" + this.intentStr + "\"]\nintentType[\"" + this.intentType + "\"]\ndiscType[" + this.discType + "]\ncommType[" + this.commType + "]\nserviceSecurityType[" + this.serviceSecurityType + "]\nprivateData[" + Arrays.toString(this.privateData) + "]}";
        }
    }

    public static final class USParamBuilder {
        IDMService idmService;
        String appData = null;
        int discType = -1;
        int commType = 8;
        int advMode = 0;
        int updateStrategy = 0;
        boolean updateAppData = false;
        int updateType = 0;

        public USParamBuilder(@NonNull IDMService iDMService) {
            this.idmService = iDMService;
        }

        public USParamBuilder advMode(int i10) {
            this.advMode = i10;
            return this;
        }

        public USParamBuilder appData(String str) {
            this.appData = str;
            this.idmService.setAppData(str.getBytes());
            this.updateAppData = true;
            return this;
        }

        public USParamBuilder commType(int i10) {
            this.commType = i10;
            return this;
        }

        public USParamBuilder discType(int i10) {
            this.discType = i10;
            return this;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("USParamBuilder{\nIDMService[");
            sb2.append(this.idmService.getIDMServiceProto());
            sb2.append("]\ndiscType[");
            sb2.append(this.discType);
            sb2.append("]\ncommType[");
            sb2.append(this.commType);
            sb2.append("]\nadvMode[");
            sb2.append(this.advMode);
            sb2.append("]\nupdateStrategy[");
            sb2.append(this.updateStrategy);
            sb2.append("]\nupdateAppData[");
            sb2.append(this.updateAppData);
            sb2.append("]\nupdateType[");
            return C0542c0.k(sb2, "]}", this.updateType);
        }

        public USParamBuilder updateAppData(boolean z4) {
            this.updateAppData = z4;
            return this;
        }

        public USParamBuilder updateStrategy(int i10) {
            this.updateStrategy = i10;
            return this;
        }

        public USParamBuilder updateType(int i10) {
            this.updateType = i10;
            return this;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public IDMServer(@NonNull Context context, @NonNull String str, @NonNull IDMProcessCallback iDMProcessCallback) {
        super(context.getApplicationContext(), str, iDMProcessCallback);
        this.mEventCalls = new ConcurrentHashMap<>();
        c.e<Object, Object> eVarA = Zi.c.a();
        eVarA.f10651a = Zi.b.b;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        eVarA.d = 5L;
        C0671c2.s(timeUnit, "timeUnit");
        eVarA.f10652c = timeUnit;
        eVarA.a(new r());
        this.mOobCalls = new Zi.c<>(eVarA);
        this.mInnerCallback = new AnonymousClass2();
        this.mEventCallback = new IDMService.IDMEventCallback() { // from class: com.xiaomi.idm.api.IDMServer.3
            @Override // com.xiaomi.idm.api.IDMService.IDMEventCallback
            public <T> CallFuture<T> onNotifyEvent(IDMService.Event<T> event, String str2, boolean z4) throws EventException {
                if (str2 != null && !str2.isEmpty()) {
                    return IDMServer.this.eventRequest(event, str2, z4);
                }
                IDMServer.this.broadcastEvent(event);
                return null;
            }
        };
        this.mRegisteredServices = new ConcurrentHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String assembleRecvTaskKey(String str, int i10) {
        return P.c(i10, str, ":");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T> void broadcastEvent(IDMService.Event<T> event) throws EventException {
        LogUtil.v(TAG, "Id[" + getClientId() + "]: broadcastEvent:  event[" + event + "]", new Object[0]);
        IDMServiceProto.IDMEvent iDMEventBuildEventProto = buildEventProto(event, null, false);
        int code = ResponseCode.EventCode.EVENT_ERR_REQUEST_SENDING_FAILED.getCode();
        try {
            code = getIMiConnect().event(getClientId(), buildIPCEventProto(iDMEventBuildEventProto).toByteArray());
        } catch (RemoteException e) {
            LogUtil.e(TAG, e.getMessage(), e);
        }
        if (code < ResponseCode.EventCode.EVENT_SUCCESS.getCode()) {
            throw new EventException(ResponseCode.EventCode.EVENT_ERR_REQUEST_SENDING_FAILED);
        }
    }

    private <T> IDMServiceProto.IDMEvent buildEventProto(IDMService.Event<T> event, String str, boolean z4) {
        String nextRequestId = "";
        IDMServiceProto.IDMEvent.Builder eid = IDMServiceProto.IDMEvent.newBuilder().setClientId(str == null ? "" : str).setEid(event.getEid());
        if (str != null && z4) {
            nextRequestId = getNextRequestId();
        }
        return eid.setRequestId(nextRequestId).setServiceId(event.getServiceId()).setEvent(ByteString.copyFrom(event.toBytes())).build();
    }

    private IPCParam.Event buildIPCEventProto(IDMServiceProto.IDMEvent iDMEvent) {
        return IPCParam.Event.newBuilder().setIdmEvent(iDMEvent).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callOnAdvertisingResult(IDMService iDMService, ResponseCode.AdvertisingCode advertisingCode) {
        this.handler.post(new I.a(8, iDMService, advertisingCode));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAllEventRequestCallCache() {
        for (Map.Entry<String, EventCall<?>> entry : this.mEventCalls.entrySet()) {
            if (entry.getValue().future.isDone()) {
                this.mEventCalls.remove(entry.getKey());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T> CallFuture<T> eventRequest(IDMService.Event<T> event, String str, boolean z4) throws EventException {
        LogUtil.v(TAG, "Id[" + getClientId() + "]: eventRequest:  event[" + event + "] clientId[" + str + "] isNeedReply[" + z4 + "]", new Object[0]);
        if (getServiceApiVersion() < 9) {
            throw new EventException(ResponseCode.EventCode.EVENT_ERR_LOCAL_MC_VERSION_TOO_LOW);
        }
        IDMServiceProto.IDMEvent iDMEventBuildEventProto = buildEventProto(event, str, z4);
        if (!z4) {
            LogUtil.d(TAG, "eventRequest: this event request does not required a reply", new Object[0]);
            sendEventRequest(iDMEventBuildEventProto);
            return null;
        }
        String requestId = iDMEventBuildEventProto.getRequestId();
        EventCall<?> eventCall = new EventCall<>(iDMEventBuildEventProto, event);
        this.mEventCalls.put(requestId, eventCall);
        int iSendEventRequest = sendEventRequest(iDMEventBuildEventProto);
        if (iSendEventRequest < ResponseCode.EventCode.EVENT_SUCCESS.getCode()) {
            eventCall.future.setFailed(new EventException(iSendEventRequest));
            clearAllEventRequestCallCache();
        }
        return (CallFuture<T>) eventCall.future;
    }

    private IPCParam.SetConnParam generateSetConnParam(ConnParam connParam) {
        if (connParam == null) {
            return null;
        }
        return IPCParam.SetConnParam.newBuilder().setConnParam(connParam.toProto()).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$new$0(String str, CallFuture callFuture) {
        callFuture.setFailed(ResponseCode.OobCode.OOB_ERR_SDK_TIMEOUT.createException());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ We.s lambda$sendBlock$1(String str, String str2, SendBlockTask sendBlockTask, byte[] bArr, String str3, IPCParam.BlockFragment blockFragment) {
        String nextRequestId = getNextRequestId();
        this.seqBlockMap.put(nextRequestId, new Pair<>(String.valueOf(sendBlockTask.getBlockId()), str3));
        try {
            getIMiConnect().serverSendBlock(getClientId(), IPCParam.SendBlock.newBuilder().setHead(IPCParam.TransHead.newBuilder().setSeq(nextRequestId)).setClientId(str).setServiceId(str2).setBlockFragment(blockFragment).build().toByteArray(), bArr);
        } catch (RemoteException unused) {
            sendBlockTask.setFailedSubTask(str3, ResponseCode.MiConnectCode.MI_CONNECT_ERR_REMOTE_EXCEPTION.createException());
        }
        return We.s.f9920a;
    }

    private int registerServiceV1(@NonNull RSParamBuilder rSParamBuilder) {
        String strStartAdvertisingIDM;
        LogUtil.v(TAG, "Id[" + getClientId() + "]: registerServiceV1:  registerServiceParamBuilder[" + rSParamBuilder.toString() + "]", new Object[0]);
        IPCParam.RegisterService.Builder builderNewBuilder = IPCParam.RegisterService.newBuilder();
        IDMService iDMService = rSParamBuilder.idmService;
        IDMServiceProto.IDMService iDMServiceBuild = IDMServiceProto.IDMService.newBuilder(iDMService.getIDMServiceProto()).setOriginalServiceId("o").build();
        String serviceId = iDMService.getServiceId();
        this.mRegisteredServices.put(serviceId, iDMService);
        builderNewBuilder.setServiceProto(iDMServiceBuild).setDiscType(rSParamBuilder.discType).setCommType(rSParamBuilder.commType).setServiceSecurityType(rSParamBuilder.serviceSecurityType);
        String str = rSParamBuilder.intentStr;
        String str2 = rSParamBuilder.intentType;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            builderNewBuilder.setIntentStr(str).setIntentType(str2);
        }
        if (!serviceAvailable()) {
            iDMService.onAdvertisingResult(ResponseCode.AdvertisingCode.ADV_ERR_SERVICE_NOT_AVAILABLE);
            return -1;
        }
        try {
            strStartAdvertisingIDM = getIMiConnect().startAdvertisingIDM(getClientId(), builderNewBuilder.build().toByteArray());
        } catch (RemoteException e) {
            LogUtil.e(TAG, e.getMessage(), e);
            strStartAdvertisingIDM = "";
        }
        if (TextUtils.isEmpty(strStartAdvertisingIDM)) {
            LogUtil.e(TAG, W.b(this, new StringBuilder("Id["), "]: registerServiceV1: returned serviceId is empty, register service failed"), new Object[0]);
            return -1;
        }
        StringBuilder sb2 = new StringBuilder("Id[");
        sb2.append(getClientId());
        sb2.append("]: registerServiceV1: oldServiceId[");
        sb2.append(serviceId);
        sb2.append("], new serviceId return, set new serviceId[");
        LogUtil.e(TAG, W.h(sb2, strStartAdvertisingIDM, "]"), new Object[0]);
        iDMService.setServiceId(strStartAdvertisingIDM);
        iDMService.setEventCallback(this.mEventCallback);
        this.mRegisteredServices.put(iDMService.getServiceId(), iDMService);
        return 0;
    }

    private void registerServiceV2(@NonNull RSParamBuilder rSParamBuilder) {
        LogUtil.v(TAG, "Id[" + getClientId() + "]: registerServiceV2: \nregisterServiceParamBuilder[" + rSParamBuilder + "]", new Object[0]);
        IDMService iDMService = rSParamBuilder.idmService;
        if (!validateService(iDMService)) {
            LogUtil.e(TAG, W.b(this, new StringBuilder("Id["), "]: registerServiceV2: validate service failed"), new Object[0]);
            return;
        }
        if (rSParamBuilder.serviceSecurityType == 2 && getServiceApiVersion() < 14) {
            LogUtil.e(TAG, "MiConnect Version too low to offline verify account, version=" + getServiceApiVersion(), new Object[0]);
            iDMService.onAdvertisingResult(ResponseCode.AdvertisingCode.ADV_ERR_NOT_SUPPORT_OFFLINE_ACCOUNT);
            return;
        }
        IDMServiceProto.IDMService iDMServiceProto = iDMService.getIDMServiceProto();
        IPCParam.RegisterService.Builder builderNewBuilder = IPCParam.RegisterService.newBuilder();
        builderNewBuilder.setServiceProto(iDMServiceProto).setDiscType(rSParamBuilder.discType).setCommType(rSParamBuilder.commType).setServiceSecurityType(rSParamBuilder.serviceSecurityType).setPrivateData(ByteString.copyFrom(rSParamBuilder.privateData));
        String str = rSParamBuilder.intentStr;
        if (!TextUtils.isEmpty(str)) {
            builderNewBuilder.setIntentStr(str);
        }
        if (!serviceAvailable()) {
            iDMService.onAdvertisingResult(ResponseCode.AdvertisingCode.ADV_ERR_SERVICE_NOT_AVAILABLE);
            return;
        }
        iDMService.setEventCallback(this.mEventCallback);
        this.mRegisteredServices.put(iDMService.getServiceId(), iDMService);
        try {
            getIMiConnect().startAdvertisingIDM(getClientId(), builderNewBuilder.build().toByteArray());
        } catch (RemoteException e) {
            LogUtil.e(TAG, e.getMessage(), e);
        }
    }

    private int sendEventRequest(IDMServiceProto.IDMEvent iDMEvent) {
        IPCParam.Event eventBuild = IPCParam.Event.newBuilder().setIdmEvent(iDMEvent).build();
        int code = ResponseCode.EventCode.EVENT_ERR_REQUEST_SENDING_FAILED.getCode();
        try {
            return getIMiConnect().event(getClientId(), eventBuild.toByteArray());
        } catch (RemoteException e) {
            LogUtil.e(TAG, e.getMessage(), e);
            return code;
        }
    }

    private void sendServiceStatusResponse(int i10, String str, String str2, int i11) {
        LogUtil.d(TAG, "sendServiceStatusResponse", new Object[0]);
        if (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) {
            LogUtil.d(TAG, N.g("clientId and serviceId are required. ClientId = ", str, " serviceId = ", str2), new Object[0]);
            i10 = ResponseCode.ConnectCode.CONN_STAT_ERR_ILLEGAL_PARAMETER.getCode();
        } else if (this.mRegisteredServices.get(str2) == null) {
            LogUtil.d(TAG, "Service is not registered : ServiceId = ".concat(str2), new Object[0]);
            i10 = ResponseCode.ConnectCode.CONN_STAT_ERR_SERVICE_NOT_FOUND.getCode();
        }
        IDMServiceProto.IDMConnectServiceResponse.Builder connLevel = IDMServiceProto.IDMConnectServiceResponse.newBuilder().setStatus(i10).setClientId(str).setServiceId(str2).setConnLevel(i11);
        if (!serviceAvailable()) {
            LogUtil.e(TAG, "sendServiceStatusResponse, service unavailable", new Object[0]);
            return;
        }
        try {
            getIMiConnect().connectServiceStatusResponse(getClientId(), IPCParam.ConnectServiceResponse.newBuilder().setIdmConnectServiceResponse(connLevel.build()).build().toByteArray());
        } catch (RemoteException e) {
            LogUtil.e(TAG, e.getMessage(), e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T> void setDoneEventCallFutureTask(EventCall<T> eventCall, byte[] bArr) throws RmiException {
        eventCall.future.setDone(eventCall.event.parseResponse(bArr));
    }

    private boolean validateService(IDMService iDMService) {
        String serviceId = iDMService.getServiceId();
        if (serviceId != null && !serviceId.isEmpty()) {
            return true;
        }
        iDMService.onAdvertisingResult(ResponseCode.AdvertisingCode.ADV_ERR_SERVICE_ID_EMPTY);
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void acceptConnection(@NonNull String str, @NonNull String str2) {
        acceptConnection(str, str2, 0);
    }

    public void acceptInvitation(String str, String str2) {
        StringBuilder sb2 = new StringBuilder("Id[");
        sb2.append(getClientId());
        sb2.append("]: acceptInvitation:  serviceId[");
        sb2.append(str);
        sb2.append("] inviteStr[");
        LogUtil.v(TAG, W.h(sb2, str2, "]"), new Object[0]);
        if (serviceAvailable()) {
            try {
                getIMiConnect().acceptInvitation(getClientId(), IPCParam.AcceptInvitation.newBuilder().setServiceId(str).setInviteStr(str2).build().toByteArray());
            } catch (RemoteException e) {
                LogUtil.e(TAG, e.getMessage(), e);
            }
        }
    }

    public int createConnection(ConnParam connParam, IDMConnectionCallback iDMConnectionCallback) {
        LogUtil.i(TAG, "createConnection", new Object[0]);
        if (serviceAvailable()) {
            try {
                InternalCallback internalCallback = new InternalCallback(iDMConnectionCallback, null);
                IPCParam.SetConnParam setConnParamGenerateSetConnParam = generateSetConnParam(connParam);
                if (setConnParamGenerateSetConnParam == null) {
                    return -1;
                }
                return getIMiConnect().createConnection(getClientId(), setConnParamGenerateSetConnParam.toByteArray(), internalCallback);
            } catch (RemoteException e) {
                LogUtil.e(TAG, "createConnection failed", e);
            }
        }
        LogUtil.i(TAG, "!serviceAvailable", new Object[0]);
        return -1;
    }

    public CallFuture<String> createOutOfBandInfo(IDMService iDMService) {
        Objects.requireNonNull(iDMService, "service == null");
        CallFuture<String> callFuture = new CallFuture<>();
        if (!serviceAvailable()) {
            callFuture.setFailed(new IDMException(-1, "MiConnect not init yet"));
            return callFuture;
        }
        if (getServiceApiVersion() < 11) {
            callFuture.setFailed(new OobException(-1, "MiConnect Version too low to support out of band info: serviceApi=" + getServiceApiVersion()));
            return callFuture;
        }
        String nextRequestId = getNextRequestId();
        byte[] byteArray = IPCParam.CreateOutOfBoundInfo.newBuilder().setHead(IPCParam.TransHead.newBuilder().setSeq(nextRequestId).build()).setServiceId(iDMService.getServiceId()).build().toByteArray();
        try {
            this.mOobCalls.put(nextRequestId, callFuture);
            getIMiConnect().createOutOfBandInfo(getClientId(), byteArray);
        } catch (RemoteException e) {
            LogUtil.e(TAG, e.getMessage(), e);
        }
        return callFuture;
    }

    public int createWifiConfigConnectionByQRCode(String str, IDMConnectionCallback iDMConnectionCallback) {
        LogUtil.i(TAG, "createWifiConfigConnectionByQRCode", new Object[0]);
        ConnParam connParamBuildFromQRCodeProto = ConnParam.buildFromQRCodeProto(str);
        if (connParamBuildFromQRCodeProto != null) {
            return createConnection(connParamBuildFromQRCodeProto, iDMConnectionCallback);
        }
        LogUtil.i(TAG, "connParam == null", new Object[0]);
        return -1;
    }

    public int destroyConnection(ConnParam connParam) {
        LogUtil.i(TAG, "destroyConnection", new Object[0]);
        if (serviceAvailable()) {
            try {
                IPCParam.SetConnParam setConnParamGenerateSetConnParam = generateSetConnParam(connParam);
                if (setConnParamGenerateSetConnParam == null) {
                    return -1;
                }
                return getIMiConnect().destroyConnection(getClientId(), setConnParamGenerateSetConnParam.toByteArray());
            } catch (RemoteException e) {
                LogUtil.e(TAG, "destroyConnection failed", e);
            }
        }
        LogUtil.i(TAG, "!serviceAvailable", new Object[0]);
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void disconnectClient(@NonNull String str, @NonNull String str2) {
        disconnectClient(str, str2, 0);
    }

    @Override // com.xiaomi.idm.api.IDMBase
    public void doDestroy() {
        LogUtil.d(TAG, W.b(this, new StringBuilder("Id["), "]: doDestroy"), new Object[0]);
        if (serviceAvailable()) {
            try {
                getIMiConnect().unregisterProc(getClientId());
            } catch (RemoteException e) {
                LogUtil.e(TAG, e.getMessage(), e);
            }
        }
        this.mRegisteredServices.clear();
        this.mEventCalls.clear();
        super.doDestroy();
    }

    @Override // com.xiaomi.idm.api.IDMBase
    public byte[] getIdHash() {
        return super.getIdHash();
    }

    public int registerIDM() {
        LogUtil.d(TAG, W.b(this, new StringBuilder("Id["), "]: registerIDM"), new Object[0]);
        if (!serviceAvailable()) {
            return -1;
        }
        try {
            return getIMiConnect().registerProc(getClientId(), IPCParam.RegisterIDMServer.newBuilder().setSdkVersion(2012126).build().toByteArray(), this.mInnerCallback);
        } catch (RemoteException e) {
            LogUtil.e(TAG, e.getMessage(), e);
            return -1;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int registerService(@NonNull IDMService iDMService) {
        Objects.requireNonNull(iDMService);
        return registerService(new RSParamBuilder(iDMService));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void rejectConnection(@NonNull String str, @NonNull String str2) {
        rejectConnection(str, str2, 0);
    }

    public CallFuture<byte[]> sendBlock(@NonNull IDMService iDMService, @NonNull final String str, @NonNull byte[] bArr) {
        if (iDMService == null || str == null || bArr == null) {
            return CallFuture.failed(ResponseCode.SendBlockCode.SEND_BLOCK_ERR_PARAM_ILLEGAL.createException());
        }
        if (!serviceAvailable()) {
            return CallFuture.failed(ResponseCode.MiConnectCode.MI_CONNECT_DISCONNECTED.createException());
        }
        if (getServiceApiVersion() < 14) {
            return CallFuture.failed(ResponseCode.MiConnectCode.MI_CONNECT_ERR_VERSION_TOO_LOW.createException());
        }
        if (this.sendBlockMemoryUsage.get() > 100000000) {
            return CallFuture.failed(ResponseCode.SendBlockCode.SEND_BLOCK_ERR_MEM_EXCEED.createException());
        }
        final String serviceId = iDMService.getServiceId();
        Connection connection = getConnection(str, serviceId);
        if (connection == null) {
            return CallFuture.failed(ResponseCode.ConnectCode.CONN_STAT_DISCONNECT.createException());
        }
        CallFuture<byte[]> callFuture = new CallFuture<>();
        SendBlockTask sendBlockTask = new SendBlockTask(bArr, connection, new lf.r() { // from class: com.xiaomi.idm.api.q
            @Override // lf.r
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                String str2 = str;
                String str3 = serviceId;
                return this.f18722a.lambda$sendBlock$1(str2, str3, (SendBlockTask) obj, (byte[]) obj2, (String) obj3, (IPCParam.BlockFragment) obj4);
            }
        });
        sendBlockTask.setCallBack(new AnonymousClass1(sendBlockTask, Looper.myLooper(), callFuture));
        this.sendBlockTasks.addFirst(sendBlockTask);
        tryStartASendBlockTask();
        return callFuture;
    }

    public void unregisterService(@NonNull IDMService iDMService) {
        Objects.requireNonNull(iDMService);
        if (!serviceAvailable()) {
            iDMService.onAdvertisingResult(ResponseCode.AdvertisingCode.ADV_ERR_SERVICE_NOT_AVAILABLE);
            return;
        }
        try {
            getIMiConnect().stopAdvertisingIDM(getClientId(), IPCParam.UnregisterService.newBuilder().setIdmService(iDMService.getIDMServiceProto()).build().toByteArray());
        } catch (RemoteException e) {
            LogUtil.e(TAG, e.getMessage(), e);
        }
        if (this.mRegisteredServices.remove(iDMService.getServiceId()) != null) {
            iDMService.onAdvertisingResult(ResponseCode.AdvertisingCode.STOP_ADVERTISING_SUCCESS);
        } else {
            iDMService.onAdvertisingResult(ResponseCode.AdvertisingCode.NOT_IN_ADVERTISING);
        }
    }

    public int updateService(@NonNull USParamBuilder uSParamBuilder) {
        Objects.requireNonNull(uSParamBuilder);
        IDMService iDMService = uSParamBuilder.idmService;
        int length = iDMService.getAppData().length;
        if (length > 256) {
            LogUtil.e(TAG, "The appData length is %d bytes, which is larger than limit of %d bytes", Integer.valueOf(length), 256);
            return -1;
        }
        if (!serviceAvailable()) {
            iDMService.onAdvertisingResult(ResponseCode.AdvertisingCode.ADV_ERR_SERVICE_NOT_AVAILABLE);
            return -1;
        }
        if (getServiceApiVersion() < 14) {
            LogUtil.e(TAG, "MiConnect Version too low to update service: serviceApi=" + getServiceApiVersion(), new Object[0]);
            iDMService.onAdvertisingResult(ResponseCode.AdvertisingCode.ADV_ERR_NOT_SUPPORT_UPDATE_SERVICE);
            return -1;
        }
        String str = uSParamBuilder.appData;
        if (str == null) {
            str = "";
        }
        try {
            getIMiConnect().updateService(getClientId(), uSParamBuilder.idmService.getServiceId(), IPCParam.UpdateServiceParam.newBuilder().setAppData(ByteString.copyFrom(str.getBytes())).setAdvMode(uSParamBuilder.advMode).setDiscType(uSParamBuilder.discType).setCommType(uSParamBuilder.commType).setUpdateStrategy(uSParamBuilder.updateStrategy).setUpdateAppData(uSParamBuilder.updateAppData).setUpdateType(uSParamBuilder.updateType).build().toByteArray());
            return 0;
        } catch (RemoteException e) {
            LogUtil.e(TAG, e.getMessage(), e);
            return -1;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void acceptConnection(@NonNull String str, @NonNull String str2, int i10) {
        Objects.requireNonNull(str, "serviceId is not allowed to be null here");
        Objects.requireNonNull(str2, "clientId is not allowed to be null here");
        LogUtil.v(TAG, "Id[" + getClientId() + "]: acceptConnection:  serviceId[" + str + "] clientId[" + str2 + "] connLevel[" + i10 + "]", new Object[0]);
        sendServiceStatusResponse(ResponseCode.ConnectCode.CONN_STAT_CONNECTED.getCode(), str2, str, i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void disconnectClient(@NonNull String str, @NonNull String str2, int i10) {
        Objects.requireNonNull(str, "serviceId is not allowed to be null here");
        Objects.requireNonNull(str2, "clientId is not allowed to be null here");
        LogUtil.v(TAG, "Id[" + getClientId() + "]: disconnectClient:  serviceId[" + str + "] clientId[" + str2 + "] connLevel[" + i10 + "]", new Object[0]);
        sendServiceStatusResponse(ResponseCode.ConnectCode.CONN_STAT_DISCONNECT.getCode(), str2, str, i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void rejectConnection(@NonNull String str, @NonNull String str2, int i10) {
        Objects.requireNonNull(str, "serviceId is not allowed to be null here");
        Objects.requireNonNull(str2, "clientId is not allowed to be null here");
        LogUtil.v(TAG, "Id[" + getClientId() + "]: rejectConnection:  serviceId[" + str + "] clientId[" + str2 + "] connLevel[" + i10 + "]", new Object[0]);
        sendServiceStatusResponse(ResponseCode.ConnectCode.CONN_STAT_LOCAL_REJECTED.getCode(), str2, str, i10);
    }

    public int registerService(@NonNull RSParamBuilder rSParamBuilder) {
        Objects.requireNonNull(rSParamBuilder);
        int length = rSParamBuilder.idmService.getAppData().length;
        if (length > 256) {
            LogUtil.e(TAG, "The appData length is %d bytes, which is larger than limit of %d bytes", Integer.valueOf(length), 256);
            return -1;
        }
        if (getServiceApiVersion() < 10) {
            return registerServiceV1(rSParamBuilder);
        }
        registerServiceV2(rSParamBuilder);
        return 0;
    }

    public IDMServer(@NonNull Context context, @NonNull String str, @NonNull IDMProcessCallback iDMProcessCallback, @NonNull Looper looper) {
        super(context.getApplicationContext(), str, iDMProcessCallback, looper);
        this.mEventCalls = new ConcurrentHashMap<>();
        c.e<Object, Object> eVarA = Zi.c.a();
        eVarA.f10651a = Zi.b.b;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        eVarA.d = 5L;
        C0671c2.s(timeUnit, "timeUnit");
        eVarA.f10652c = timeUnit;
        eVarA.a(new r());
        this.mOobCalls = new Zi.c<>(eVarA);
        this.mInnerCallback = new AnonymousClass2();
        this.mEventCallback = new IDMService.IDMEventCallback() { // from class: com.xiaomi.idm.api.IDMServer.3
            @Override // com.xiaomi.idm.api.IDMService.IDMEventCallback
            public <T> CallFuture<T> onNotifyEvent(IDMService.Event<T> event, String str2, boolean z4) throws EventException {
                if (str2 != null && !str2.isEmpty()) {
                    return IDMServer.this.eventRequest(event, str2, z4);
                }
                IDMServer.this.broadcastEvent(event);
                return null;
            }
        };
        this.mRegisteredServices = new ConcurrentHashMap();
    }

    /* JADX INFO: renamed from: com.xiaomi.idm.api.IDMServer$2, reason: invalid class name */
    public class AnonymousClass2 extends IIDMServiceProcCallback.Stub {
        public AnonymousClass2() {
        }

        private void callOnConnectServiceStatus(final IDMService iDMService, final int i10, final String str, final EndPoint endPoint, final ConnParam connParam) {
            IDMServer.this.handler.post(new Runnable() { // from class: com.xiaomi.idm.api.y
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18734a.lambda$callOnConnectServiceStatus$0(iDMService, connParam, i10, str, endPoint);
                }
            });
        }

        private void callOnRequest(final IDMService iDMService, final IDMServiceProto.IDMRequest iDMRequest) {
            IDMServer.this.handler.post(new Runnable() { // from class: com.xiaomi.idm.api.z
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18737a.lambda$callOnRequest$1(iDMService, iDMRequest);
                }
            });
        }

        private void callOnSubscribeEventStatus(final IDMService iDMService, final IDMServiceProto.IDMEvent iDMEvent) {
            IDMServer.this.handler.post(new Runnable() { // from class: com.xiaomi.idm.api.u
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18726a.lambda$callOnSubscribeEventStatus$2(iDMEvent, iDMService);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$callOnConnectServiceStatus$0(IDMService iDMService, ConnParam connParam, int i10, String str, EndPoint endPoint) {
            String serviceId = iDMService.getServiceId();
            int connLevel = connParam.getConnLevel();
            if (i10 == ResponseCode.ConnectCode.CONN_STAT_CONNECTED.getCode()) {
                StringBuilder sb2 = new StringBuilder("Id[");
                sb2.append(IDMServer.this.getClientId());
                sb2.append("]: onConnectServiceStatus: service[");
                sb2.append(serviceId);
                sb2.append("] & client[");
                LogUtil.i(IDMServer.TAG, W.h(sb2, str, "] connected"), new Object[0]);
                IDMServer.this.addConnection(str, serviceId, connLevel);
            }
            if (i10 == ResponseCode.ConnectCode.CONN_STAT_DISCONNECT.getCode()) {
                StringBuilder sb3 = new StringBuilder("Id[");
                sb3.append(IDMServer.this.getClientId());
                sb3.append("]: onConnectServiceStatus: service[");
                sb3.append(serviceId);
                sb3.append("] & client[");
                LogUtil.i(IDMServer.TAG, W.h(sb3, str, "] disconnected"), new Object[0]);
                IDMServer.this.removeConnection(str, serviceId, connLevel);
            }
            if (iDMService.onServiceConnectStatus(i10, str, endPoint, connParam) || i10 != ResponseCode.ConnectCode.CONN_STAT_TO_BE_CONFIRM.getCode()) {
                return;
            }
            LogUtil.i(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onConnectServiceStatus: auto accept connection"), new Object[0]);
            IDMServer.this.acceptConnection(serviceId, str, connLevel);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$callOnRequest$1(IDMService iDMService, IDMServiceProto.IDMRequest iDMRequest) {
            IDMServiceProto.IDMResponse iDMResponseRequest;
            if (iDMService == null) {
                LogUtil.e(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onRequest: registered service not found"), new Object[0]);
                iDMResponseRequest = ResponseHelper.buildResponse(ResponseCode.RequestCode.ERR_SERVICE_NOT_FOUND, iDMRequest, (byte[]) null);
            } else {
                IDMService.setCallingClient(new ClientInfo(iDMRequest.getClientId()));
                iDMResponseRequest = iDMService.request(iDMRequest);
                IDMService.setCallingClient(null);
            }
            if (iDMResponseRequest == null) {
                LogUtil.e(IDMServer.TAG, "onRequest response null", new Object[0]);
                LogUtil.e(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onRequest: response is null"), new Object[0]);
                iDMResponseRequest = ResponseHelper.buildResponse(ResponseCode.RequestCode.ERR_RESPONSE_NULL, iDMRequest, (byte[]) null);
            }
            if (!IDMServer.this.serviceAvailable()) {
                LogUtil.e(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onRequest: mi connect service current unavailable"), new Object[0]);
                return;
            }
            try {
                IDMServer.this.getIMiConnect().response(IDMServer.this.getClientId(), IPCParam.Response.newBuilder().setIdmResponse(iDMResponseRequest).build().toByteArray());
            } catch (RemoteException e) {
                LogUtil.e(IDMServer.TAG, e.getMessage(), e);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$callOnSubscribeEventStatus$2(IDMServiceProto.IDMEvent iDMEvent, IDMService iDMService) {
            String clientId = iDMEvent.getClientId();
            int eid = iDMEvent.getEid();
            boolean enable = iDMEvent.getEnable();
            int iOnSubscribeEventStatus = iDMService.onSubscribeEventStatus(clientId, eid, enable);
            String serviceId = iDMEvent.getServiceId();
            if (clientId.isEmpty()) {
                LogUtil.i(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onSubscribeEventStatus: subscriber info ins null, maybe from an old sdk, unable to reply subscribeEventResponse"), new Object[0]);
                iDMService.onSubscriptionSucceed(clientId, eid);
                return;
            }
            if (IDMServer.this.getServiceApiVersion() < 9) {
                LogUtil.i(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onSubscribeEventStatus: mi_connect_service version too low to reply subscribeEventResponse"), new Object[0]);
                iDMService.onSubscriptionSucceed(clientId, eid);
            } else if (IDMServer.this.serviceAvailable()) {
                if (!enable) {
                    LogUtil.i(IDMServer.TAG, "onSubscribeEventStatus: unSubscribe call, will not reply", new Object[0]);
                    return;
                }
                try {
                    IDMServer.this.getIMiConnect().subscribeEventResult(IDMServer.this.getClientId(), IPCParam.SubscribeEventResult.newBuilder().setEventResult(IDMServiceProto.IDMEventResult.newBuilder().setClientId(clientId).setEid(eid).setServiceId(serviceId).setCode(iOnSubscribeEventStatus).build()).build().toByteArray());
                } catch (RemoteException e) {
                    LogUtil.e(IDMServer.TAG, e.getMessage(), e);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onBlockSendResult$4(SendBlockTask sendBlockTask, String str, int i10) {
            sendBlockTask.setFailedSubTask(str, ResponseCode.SendBlockCode.fromCode(i10).createException());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onRpcChannelConnected$6(IDMService iDMService, IPCParam.RpcChannelStatus rpcChannelStatus) {
            iDMService.onRpcChannelConnected(RpcChannelStatus.Builder.newBuilder().setClientId(IDMServer.this.getClientId()).setServiceId(rpcChannelStatus.getServiceId()).setConnectLevel(rpcChannelStatus.getConnectLevel()).setRpcChannelType(rpcChannelStatus.getRpcChannelType()).build());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onRpcChannelDisconnected$7(IDMService iDMService, IPCParam.RpcChannelStatus rpcChannelStatus) {
            iDMService.onRpcChannelDisconnected(RpcChannelStatus.Builder.newBuilder().setClientId(IDMServer.this.getClientId()).setServiceId(rpcChannelStatus.getServiceId()).setConnectLevel(rpcChannelStatus.getConnectLevel()).setRpcChannelType(rpcChannelStatus.getRpcChannelType()).build());
        }

        private void onServiceChangedV1(IPCParam.ServiceOnServiceChanged serviceOnServiceChanged) {
            LogUtil.v(IDMServer.TAG, "Id[" + IDMServer.this.getClientId() + "]: onServiceChangedV1: \nipcOnServiceChangedProto[" + serviceOnServiceChanged + "]", new Object[0]);
            String serviceId = serviceOnServiceChanged.getServiceId();
            String newServiceId = serviceOnServiceChanged.getNewServiceId();
            ResponseCode.AccountChangedCode.fromCode(serviceOnServiceChanged.getSubChangeTypeValue());
            if (serviceId.isEmpty()) {
                LogUtil.e(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onServiceChangedV1: oldServiceId is null"), new Object[0]);
                return;
            }
            if (newServiceId.isEmpty()) {
                LogUtil.e(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onServiceChangedV1: newServiceId is null"), new Object[0]);
                return;
            }
            IDMService iDMService = (IDMService) IDMServer.this.mRegisteredServices.remove(serviceId);
            if (iDMService != null) {
                iDMService.setServiceId(newServiceId);
                IDMServer.this.mRegisteredServices.put(iDMService.getServiceId(), iDMService);
                return;
            }
            LogUtil.e(IDMServer.TAG, "Id[" + IDMServer.this.getClientId() + "]: onServiceChangedV1: service not found for oldServiceId[" + serviceId + "]", new Object[0]);
        }

        private void onServiceChangedV2(IPCParam.ServiceOnServiceChanged serviceOnServiceChanged) {
            LogUtil.v(IDMServer.TAG, "Id[" + IDMServer.this.getClientId() + "]: onServiceChangedV2: \nipcOnServiceChangedProto[" + serviceOnServiceChanged + "]", new Object[0]);
            String serviceId = serviceOnServiceChanged.getServiceId();
            IDMService iDMService = (IDMService) IDMServer.this.mRegisteredServices.get(serviceId);
            if (iDMService != null) {
                iDMService.onAccountChanged(ResponseCode.AccountChangedCode.fromCode(serviceOnServiceChanged.getSubChangeTypeValue()));
                return;
            }
            LogUtil.e(IDMServer.TAG, "Id[" + IDMServer.this.getClientId() + "]: onServiceChangedV2: service not found for serviceId[" + serviceId + "]", new Object[0]);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.xiaomi.mi_connect_service.IIDMServiceProcCallback
        public void onAdvertisingResult(byte[] bArr) {
            IPCParam.OnAdvertisingResult from;
            if (bArr == null) {
                LogUtil.e(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onAdvertisingResult: abort, ipcAdvertisingResultProtoBytes is null"), new Object[0]);
                return;
            }
            try {
                from = IPCParam.OnAdvertisingResult.parseFrom(bArr);
            } catch (InvalidProtocolBufferException e) {
                LogUtil.e(IDMServer.TAG, e.getMessage(), e);
                from = null;
            }
            if (from == null) {
                LogUtil.e(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onAdvertisingResult: abort, ipcOnIDMAdvertisingResult parse failed"), new Object[0]);
            } else if (from.hasIdmAdvertisingResult()) {
                onAdvertisingResult(from.getIdmAdvertisingResult());
            } else {
                LogUtil.e(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onAdvertisingResult: abort, idmAdvertisingResult not set in ipcOnIDMAdvertisingResult"), new Object[0]);
            }
        }

        @Override // com.xiaomi.mi_connect_service.IIDMServiceProcCallback
        public void onBlockReceived(byte[] bArr, final byte[] bArr2) {
            try {
                IPCParam.OnBlockReceived from = IPCParam.OnBlockReceived.parseFrom(bArr);
                IPCParam.BlockFragment blockFragment = from.getBlockFragment();
                String serviceId = from.getServiceId();
                final IDMService iDMService = (IDMService) IDMServer.this.mRegisteredServices.get(serviceId);
                if (iDMService == null) {
                    LogUtil.w(IDMServer.TAG, Q.e("onBlockReceived: service=", serviceId, " not found"), new Object[0]);
                    return;
                }
                final String clientId = from.getClientId();
                final int blockId = blockFragment.getBlockId();
                int blockSize = blockFragment.getBlockSize();
                final int fragmentOffset = blockFragment.getFragmentOffset();
                final int fragmentSize = blockFragment.getFragmentSize();
                final String strAssembleRecvTaskKey = IDMServer.this.assembleRecvTaskKey(clientId, blockId);
                final RecvBlockTask recvBlockTask = IDMServer.this.recvBlockTasks.get(strAssembleRecvTaskKey);
                if (recvBlockTask == null) {
                    recvBlockTask = new RecvBlockTask(clientId, blockId, blockSize);
                    recvBlockTask.setCallBack(new CallFuture.Callback<byte[]>() { // from class: com.xiaomi.idm.api.IDMServer.2.1
                        @Override // com.xiaomi.idm.task.CallFuture.Callback
                        public void onFailed(CallFuture<byte[]> callFuture, Throwable th2) {
                            LogUtil.e(IDMServer.TAG, "RecvTask onFailed clientId = " + clientId + " blockId = " + blockId, new Object[0]);
                            if (th2 instanceof IDMException) {
                                LogUtil.e(IDMServer.TAG, C0644w3.i("RecvTask onFailed: code=", ((IDMException) th2).getCode()), new Object[0]);
                            }
                            IDMServer.this.recvBlockTasks.remove(strAssembleRecvTaskKey);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
                        /* JADX DEBUG: Method merged with bridge method: onResponse(Lcom/xiaomi/idm/task/CallFuture;Ljava/lang/Object;)V */
                        @Override // com.xiaomi.idm.task.CallFuture.Callback
                        public void onResponse(CallFuture<byte[]> callFuture, byte[] bArr3) {
                            LogUtil.d(IDMServer.TAG, "RecvTask success! clientId = " + clientId + " blockId = " + blockId, new Object[0]);
                            IDMServer.this.recvBlockTasks.remove(strAssembleRecvTaskKey);
                            iDMService.onBlockReceived(clientId, bArr3);
                        }
                    });
                    IDMServer.this.recvBlockTasks.put(strAssembleRecvTaskKey, recvBlockTask);
                }
                IDMServer.this.handler.post(new Runnable() { // from class: com.xiaomi.idm.api.w
                    @Override // java.lang.Runnable
                    public final void run() {
                        recvBlockTask.receive(fragmentOffset, fragmentSize, bArr2);
                    }
                });
            } catch (InvalidProtocolBufferException unused) {
                LogUtil.e(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onBlockReceived: param parse failed"), new Object[0]);
            }
        }

        @Override // com.xiaomi.mi_connect_service.IIDMServiceProcCallback
        public void onBlockSendResult(byte[] bArr) {
            try {
                IPCParam.OnBlockSendResult from = IPCParam.OnBlockSendResult.parseFrom(bArr);
                String ack = from.getHead().getAck();
                Pair<String, String> pair = IDMServer.this.seqBlockMap.get(ack);
                if (pair == null) {
                    LogUtil.w(IDMServer.TAG, "Id[" + IDMServer.this.getClientId() + "]: onBlockSendResult: ack =" + ack + " not found", new Object[0]);
                    return;
                }
                String str = (String) pair.first;
                final String str2 = (String) pair.second;
                final SendBlockTask sendBlockTaskPeekLast = IDMServer.this.sendBlockTasks.peekLast();
                if (sendBlockTaskPeekLast == null) {
                    LogUtil.w(IDMServer.TAG, N2.g("onBlockSendResult: no blockTask found for blockId=", str), new Object[0]);
                    return;
                }
                if (!str.equals(String.valueOf(sendBlockTaskPeekLast.getBlockId()))) {
                    throw new IllegalStateException("block in deque not match current finished block; in deque=" + sendBlockTaskPeekLast.getBlockId() + " current block=" + str);
                }
                final int code = from.getCode();
                if (code == ResponseCode.SendBlockCode.SEND_BLOCK_SUCCESS.getCode()) {
                    IDMServer.this.handler.post(new e(sendBlockTaskPeekLast, str2, 1));
                    return;
                }
                StringBuilder sbG = P.g("onBlockSendResult: send block failed, \tblockId=", str, "\ttaskId=", str2, "\tcode=");
                sbG.append(code);
                LogUtil.e(IDMServer.TAG, sbG.toString(), new Object[0]);
                IDMServer.this.handler.post(new Runnable() { // from class: com.xiaomi.idm.api.x
                    @Override // java.lang.Runnable
                    public final void run() {
                        IDMServer.AnonymousClass2.lambda$onBlockSendResult$4(sendBlockTaskPeekLast, str2, code);
                    }
                });
            } catch (InvalidProtocolBufferException unused) {
                LogUtil.e(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onBlockSendResult: param parse failed"), new Object[0]);
            }
        }

        @Override // com.xiaomi.mi_connect_service.IIDMServiceProcCallback
        public void onConfigurationReceived(byte[] bArr) {
            try {
                Configuration configurationFromProto = Configuration.fromProto(IPCParam.Configuration.parseFrom(bArr));
                if (configurationFromProto != null) {
                    configurationFromProto.enableConfig(IDMServer.this);
                }
            } catch (InvalidProtocolBufferException e) {
                LogUtil.e(IDMServer.TAG, e.getMessage(), e);
            }
        }

        @Override // com.xiaomi.mi_connect_service.IIDMServiceProcCallback
        public void onConnectServiceStatus(byte[] bArr) {
            IPCParam.OnConnectServiceRequest from;
            LogUtil.d(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onConnectServiceStatus"), new Object[0]);
            if (bArr == null) {
                LogUtil.e(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onConnectServiceStatus: abort, ipcOnConnectServiceRequestProtoBytes is null"), new Object[0]);
                return;
            }
            try {
                from = IPCParam.OnConnectServiceRequest.parseFrom(bArr);
            } catch (InvalidProtocolBufferException e) {
                LogUtil.e(IDMServer.TAG, e.getMessage(), e);
                from = null;
            }
            if (from == null) {
                LogUtil.e(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onConnectServiceStatus: abort, ipcOnConnectServiceRequestProto parse failed"), new Object[0]);
                return;
            }
            if (!from.hasIdmConnectServiceRequest()) {
                LogUtil.e(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onConnectServiceStatus: abort, connectServiceRequestProto not set in ipcOnConnectServiceRequestProto"), new Object[0]);
                return;
            }
            IDMServiceProto.IDMConnectServiceRequest idmConnectServiceRequest = from.getIdmConnectServiceRequest();
            LogUtil.v(IDMServer.TAG, "Id[" + IDMServer.this.getClientId() + "]: onConnectServiceStatus: \nconnectServiceRequestProto[" + idmConnectServiceRequest + "]", new Object[0]);
            String serviceId = idmConnectServiceRequest.getServiceId();
            IDMService iDMService = (IDMService) IDMServer.this.mRegisteredServices.get(serviceId);
            if (iDMService != null) {
                callOnConnectServiceStatus(iDMService, idmConnectServiceRequest.getStatus(), idmConnectServiceRequest.getClientId(), EndPoint.buildFromProto(idmConnectServiceRequest.getEndpoint()), ConnParam.buildFromProto(idmConnectServiceRequest.getConnParam()));
                return;
            }
            LogUtil.e(IDMServer.TAG, "Id[" + IDMServer.this.getClientId() + "]: onConnectServiceStatus: abort, no registered service found for serviceId[" + serviceId + "]", new Object[0]);
        }

        @Override // com.xiaomi.mi_connect_service.IIDMServiceProcCallback
        public void onNotifyEventResponse(byte[] bArr) {
            IPCParam.OnNotifyEventResponse from;
            LogUtil.d(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onNotifyEventResponse"), new Object[0]);
            if (bArr == null) {
                LogUtil.e(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onNotifyEventResponse: abort, ipcOnNotifyEventResponseProtoBytes is null"), new Object[0]);
                return;
            }
            try {
                from = IPCParam.OnNotifyEventResponse.parseFrom(bArr);
            } catch (InvalidProtocolBufferException e) {
                LogUtil.e(IDMServer.TAG, e.getMessage(), e);
                from = null;
            }
            if (from == null) {
                LogUtil.e(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onNotifyEventResponse: ipcOnNotifyEventResponseProto parse failed"), new Object[0]);
                return;
            }
            if (!from.hasEventResponse()) {
                LogUtil.e(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onNotifyEventResponse: eventResponse not set in ipcOnNotifyEventResponseProto"), new Object[0]);
                return;
            }
            IDMServiceProto.IDMEventResponse eventResponse = from.getEventResponse();
            LogUtil.v(IDMServer.TAG, "Id[" + IDMServer.this.getClientId() + "]: onNotifyEventResponse: \neventResponse[" + eventResponse + "]", new Object[0]);
            String clientId = eventResponse.getClientId();
            String requestId = eventResponse.getRequestId();
            int code = eventResponse.getCode();
            String msg = eventResponse.getMsg();
            byte[] byteArray = eventResponse.getResponse().toByteArray();
            EventCall eventCall = (EventCall) IDMServer.this.mEventCalls.get(requestId);
            if (eventCall == null) {
                LogUtil.e(IDMServer.TAG, "Id[" + IDMServer.this.getClientId() + "]: onNotifyEventResponse: co-response event request call not found for requestId[" + requestId + "]", new Object[0]);
                return;
            }
            if (clientId.equals(eventCall.eventRequest.getClientId())) {
                if (code == ResponseCode.EventCode.EVENT_SUCCESS.getCode()) {
                    try {
                        IDMServer.this.setDoneEventCallFutureTask(eventCall, byteArray);
                    } catch (RmiException e2) {
                        LogUtil.e(IDMServer.TAG, e2.getMessage(), e2);
                        eventCall.future.setFailed(e2);
                    }
                } else {
                    eventCall.future.setFailed(new EventException(code, msg));
                }
                IDMServer.this.clearAllEventRequestCallCache();
                return;
            }
            LogUtil.e(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onNotifyEventResponse: event response does not match the co-response event request call"), new Object[0]);
            LogUtil.v(IDMServer.TAG, "Id[" + IDMServer.this.getClientId() + "]: onNotifyEventResponse: request clientId[" + eventCall.eventRequest.getClientId() + "], response clientId[" + clientId + "]", new Object[0]);
        }

        @Override // com.xiaomi.mi_connect_service.IIDMServiceProcCallback
        public void onOobInfoCreatedResult(byte[] bArr) {
            IPCParam.OnOobInfoCreatedResult from;
            LogUtil.d(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onOobInfoCreatedResult"), new Object[0]);
            if (bArr == null) {
                LogUtil.e(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onOobInfoCreatedResult: abort, ipcOnNotifyEventResponseProtoBytes is null"), new Object[0]);
                return;
            }
            try {
                from = IPCParam.OnOobInfoCreatedResult.parseFrom(bArr);
            } catch (InvalidProtocolBufferException e) {
                LogUtil.e(IDMServer.TAG, e.getMessage(), e);
                from = null;
            }
            if (from == null) {
                LogUtil.e(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onOobInfoCreatedResult: ipcOnNotifyEventResponseProto parse failed"), new Object[0]);
                return;
            }
            IPCParam.TransHead head = from.getHead();
            CallFuture callFuture = (CallFuture) IDMServer.this.mOobCalls.remove(head.getAck());
            if (callFuture == null) {
                LogUtil.e(IDMServer.TAG, "Oob call not found for ack=" + head.getAck(), new Object[0]);
            } else {
                int code = from.getCode();
                LogUtil.d(IDMServer.TAG, C0644w3.i("onOobInfoCreatedResult: code=", code), new Object[0]);
                if (code == 0) {
                    callFuture.setDone(from.getOobInfo());
                } else {
                    callFuture.setFailed(ResponseCode.OobCode.fromCode(code).createException());
                }
            }
        }

        @Override // com.xiaomi.mi_connect_service.IIDMServiceProcCallback
        public void onRequest(byte[] bArr) {
            IPCParam.OnRequest from;
            LogUtil.d(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onRequest"), new Object[0]);
            if (bArr == null) {
                LogUtil.e(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onRequest: abort, ipcOnRequestProtoBytes is null"), new Object[0]);
                return;
            }
            try {
                from = IPCParam.OnRequest.parseFrom(bArr);
            } catch (InvalidProtocolBufferException e) {
                LogUtil.e(IDMServer.TAG, e.getMessage(), e);
                from = null;
            }
            if (from == null) {
                LogUtil.e(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onRequest: abort, ipcOnRequestProto parse failed"), new Object[0]);
                return;
            }
            if (!from.hasIdmRequest()) {
                LogUtil.e(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onRequest: abort, idmRequest not set in ipcOnRequestProto"), new Object[0]);
                return;
            }
            IDMServiceProto.IDMRequest idmRequest = from.getIdmRequest();
            LogUtil.v(IDMServer.TAG, "Id[" + IDMServer.this.getClientId() + "]: onRequest: \nrequestProto[" + idmRequest + "]", new Object[0]);
            callOnRequest((IDMService) IDMServer.this.mRegisteredServices.get(idmRequest.getServiceId()), idmRequest);
        }

        @Override // com.xiaomi.mi_connect_service.IIDMServiceProcCallback
        @SuppressLint({"WrongConstant"})
        public void onRpcChannelConnected(byte[] bArr) throws RemoteException {
            LogUtil.d(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onRpcChannelConnected"), new Object[0]);
            try {
                final IPCParam.RpcChannelStatus from = IPCParam.RpcChannelStatus.parseFrom(bArr);
                LogUtil.v(IDMServer.TAG, "serviceId=" + from.getServiceId(), new Object[0]);
                LogUtil.v(IDMServer.TAG, "connectLevel=" + from.getConnectLevel(), new Object[0]);
                LogUtil.v(IDMServer.TAG, "rpcChannelType=" + from.getRpcChannelType(), new Object[0]);
                final IDMService iDMService = (IDMService) IDMServer.this.mRegisteredServices.get(from.getServiceId());
                if (iDMService != null) {
                    IDMServer.this.handler.post(new Runnable() { // from class: com.xiaomi.idm.api.v
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f18728a.lambda$onRpcChannelConnected$6(iDMService, from);
                        }
                    });
                    return;
                }
                LogUtil.e(IDMServer.TAG, "Id[" + IDMServer.this.getClientId() + "]: onRpcChannelConnected: service not found for serviceId[" + from.getServiceId() + "]", new Object[0]);
            } catch (InvalidProtocolBufferException e) {
                LogUtil.e(IDMServer.TAG, e.getMessage(), e);
            }
        }

        @Override // com.xiaomi.mi_connect_service.IIDMServiceProcCallback
        @SuppressLint({"WrongConstant"})
        public void onRpcChannelDisconnected(byte[] bArr) throws RemoteException {
            LogUtil.d(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onRpcChannelDisconnected"), new Object[0]);
            try {
                final IPCParam.RpcChannelStatus from = IPCParam.RpcChannelStatus.parseFrom(bArr);
                LogUtil.v(IDMServer.TAG, "serviceId=" + from.getServiceId(), new Object[0]);
                LogUtil.v(IDMServer.TAG, "connectLevel=" + from.getConnectLevel(), new Object[0]);
                LogUtil.v(IDMServer.TAG, "rpcChannelType=" + from.getRpcChannelType(), new Object[0]);
                final IDMService iDMService = (IDMService) IDMServer.this.mRegisteredServices.get(from.getServiceId());
                if (iDMService != null) {
                    IDMServer.this.handler.post(new Runnable() { // from class: com.xiaomi.idm.api.A
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f18697a.lambda$onRpcChannelDisconnected$7(iDMService, from);
                        }
                    });
                    return;
                }
                LogUtil.e(IDMServer.TAG, "Id[" + IDMServer.this.getClientId() + "]: onRpcChannelDisconnected: service not found for serviceId[" + from.getServiceId() + "]", new Object[0]);
            } catch (InvalidProtocolBufferException e) {
                LogUtil.e(IDMServer.TAG, e.getMessage(), e);
            }
        }

        @Override // com.xiaomi.mi_connect_service.IIDMServiceProcCallback
        public void onServiceChanged(byte[] bArr) {
            IPCParam.ServiceOnServiceChanged from;
            LogUtil.d(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onServiceChanged"), new Object[0]);
            if (bArr == null) {
                LogUtil.e(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onServiceChanged: ipcOnServiceChangedProtoBytes is null"), new Object[0]);
                return;
            }
            try {
                from = IPCParam.ServiceOnServiceChanged.parseFrom(bArr);
            } catch (InvalidProtocolBufferException e) {
                LogUtil.e(IDMServer.TAG, e.getMessage(), e);
                from = null;
            }
            if (from == null) {
                LogUtil.e(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onServiceChanged: ipcOnServiceChangedProto parse failed"), new Object[0]);
            } else if (IDMServer.this.getServiceApiVersion() < 10) {
                onServiceChangedV1(from);
            } else {
                onServiceChangedV2(from);
            }
        }

        @Override // com.xiaomi.mi_connect_service.IIDMServiceProcCallback
        public void onSetEventCallback(byte[] bArr) {
            LogUtil.i(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onSetEventCallback: ignore the onSetEventCallback call"), new Object[0]);
        }

        @Override // com.xiaomi.mi_connect_service.IIDMServiceProcCallback
        public void onSubscribeEventStatus(byte[] bArr) {
            IPCParam.OnSubscribeEventRequest from;
            LogUtil.d(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onSubscribeEventStatus"), new Object[0]);
            if (bArr == null) {
                LogUtil.e(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onSubscribeEventStatus: abort, ipcOnSubscribeEventRequestProtoBytes is null"), new Object[0]);
                return;
            }
            try {
                from = IPCParam.OnSubscribeEventRequest.parseFrom(bArr);
            } catch (InvalidProtocolBufferException e) {
                LogUtil.e(IDMServer.TAG, e.getMessage(), e);
                from = null;
            }
            if (from == null) {
                LogUtil.e(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onSubscribeEventStatus: abort, ipcOnSubscribeEventRequestProto parse failed"), new Object[0]);
                return;
            }
            if (!from.hasSubsEventRequest()) {
                LogUtil.e(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onSubscribeEventStatus: abort, subsEventRequestProto is not set in ipcOnSubscribeEventRequestProto"), new Object[0]);
                return;
            }
            IDMServiceProto.IDMEvent subsEventRequest = from.getSubsEventRequest();
            LogUtil.v(IDMServer.TAG, "Id[" + IDMServer.this.getClientId() + "]: onSubscribeEventStatus: \nsubsEventRequestProto[" + subsEventRequest + "]", new Object[0]);
            IDMService iDMService = (IDMService) IDMServer.this.mRegisteredServices.get(subsEventRequest.getServiceId());
            if (iDMService != null) {
                callOnSubscribeEventStatus(iDMService, subsEventRequest);
            } else {
                LogUtil.e(IDMServer.TAG, W.b(IDMServer.this, new StringBuilder("Id["), "]: onSubscribeEventStatus: subscribe target service not found"), new Object[0]);
            }
        }

        private void onAdvertisingResult(@NonNull IDMServiceProto.IDMAdvertisingResult iDMAdvertisingResult) {
            LogUtil.v(IDMServer.TAG, "Id[" + IDMServer.this.getClientId() + "]: onAdvertisingResult: \nadvertisingResultProto[" + iDMAdvertisingResult + "]", new Object[0]);
            String serviceId = iDMAdvertisingResult.getServiceId();
            IDMService iDMService = (IDMService) IDMServer.this.mRegisteredServices.get(serviceId);
            if (iDMService == null) {
                LogUtil.e(IDMServer.TAG, "Id[" + IDMServer.this.getClientId() + "]: onAdvertisingResult: abort, can not find service for serviceId[" + serviceId + "]", new Object[0]);
                return;
            }
            ResponseCode.AdvertisingCode advertisingCodeFromCode = ResponseCode.AdvertisingCode.fromCode(iDMAdvertisingResult.getStatus());
            IDMServer.this.callOnAdvertisingResult(iDMService, advertisingCodeFromCode);
            if (advertisingCodeFromCode == ResponseCode.AdvertisingCode.START_ADVERTISING_SUCCESS || advertisingCodeFromCode == ResponseCode.AdvertisingCode.ALREADY_ADVERTISING || advertisingCodeFromCode == ResponseCode.AdvertisingCode.UPDATE_ADVERTISING_SUCCESS || advertisingCodeFromCode == ResponseCode.AdvertisingCode.UPDATE_SERVICE_OPERATION_DENIED || advertisingCodeFromCode == ResponseCode.AdvertisingCode.UPDATE_SERVICE_UNNECESSARY || advertisingCodeFromCode == ResponseCode.AdvertisingCode.UPDATE_SERVICE_PARAM_ILLEGAL) {
                return;
            }
            if (advertisingCodeFromCode == ResponseCode.AdvertisingCode.STOP_ADVERTISING_SUCCESS) {
                LogUtil.w(IDMServer.TAG, "Id[" + IDMServer.this.getClientId() + "]: onAdvertisingResult: [" + serviceId + "]unexpected advertising result, advertisingStatus[" + advertisingCodeFromCode + "]", new Object[0]);
                return;
            }
            IDMServer.this.mRegisteredServices.remove(serviceId);
            LogUtil.w(IDMServer.TAG, "Id[" + IDMServer.this.getClientId() + "]: onAdvertisingResult: [" + serviceId + "]advertising not success, advertisingStatus[" + advertisingCodeFromCode + "]", new Object[0]);
        }
    }
}
