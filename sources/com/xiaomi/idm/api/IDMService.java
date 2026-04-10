package com.xiaomi.idm.api;

import A.C0542c0;
import A.W;
import A.X;
import com.google.protobuf.ByteString;
import com.xiaomi.idm.api.proto.IDMServiceProto;
import com.xiaomi.idm.bean.ClientInfo;
import com.xiaomi.idm.bean.ConnParam;
import com.xiaomi.idm.bean.EndPoint;
import com.xiaomi.idm.bean.RpcChannelStatus;
import com.xiaomi.idm.constant.ResponseCode;
import com.xiaomi.idm.exception.EventException;
import com.xiaomi.idm.exception.RmiException;
import com.xiaomi.idm.task.CallFuture;
import com.xiaomi.idm.util.LogUtil;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public abstract class IDMService implements IIDMService {
    private static final String TAG = "IDMService";
    public static final String TYPE_HANDOFF = "urn:aiot-spec-v3:service:handoff:00000001:1";
    public static final String TYPE_INPUT = "urn:aiot-spec-v3:service:input:00000001:1";
    public static final String TYPE_IOT = "urn:aiot-spec-v3:service:iot-local-control:00000001:1";
    public static final String TYPE_IPC = "urn:aiot-spec-v3:service:ip-camera:00000001:1";
    public static final String TYPE_LIGHT = "urn:aiot-spec-v3:service:light:00000001:1";
    public static final String TYPE_MOTIONSENSOR = "urn:aiot-spec-v3:service:motionsensor:00000001:1";
    private static final ThreadLocal<ClientInfo> sCallingClientInfo = new ThreadLocal<>();
    private byte[] mAppData;
    private EndPoint mEndpoint;
    protected IDMEventCallback mEventCallback;
    private String mServiceId;
    private String mServiceName;
    private final String mServiceType;
    private String mSuperType;

    public static abstract class Action<T> {
        protected int aid;
        protected IDMService service;

        public Action(int i10, IDMService iDMService) {
            this.aid = i10;
            this.service = iDMService;
        }

        public int getAid() {
            return this.aid;
        }

        public String getServiceId() {
            return this.service.getServiceId();
        }

        public abstract byte[] invoke();

        public abstract T parseResponse(byte[] bArr) throws RmiException;

        public abstract byte[] toBytes();
    }

    public static abstract class BuiltinService extends IDMService {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public BuiltinService(IDMServiceProto.IDMService iDMService) {
            super(iDMService);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public BuiltinService(String str, String str2, String str3) {
            super(str, str2, str3);
        }

        public BuiltinService(String str, String str2, String str3, String str4) {
            super(str, str2, str3, str4);
        }
    }

    public static abstract class Event<T> {
        private final int mEid;
        private final IDMService mService;

        public Event(IDMService iDMService, int i10) {
            this.mService = iDMService;
            this.mEid = i10;
        }

        public int getEid() {
            return this.mEid;
        }

        public String getServiceId() {
            return this.mService.getServiceId();
        }

        public abstract byte[] onEvent(byte[] bArr) throws RmiException;

        public abstract T parseResponse(byte[] bArr) throws RmiException;

        public abstract byte[] toBytes();

        public String toString() {
            return "eventClass[" + getClass().getName() + "] serviceId[" + getServiceId() + "] eid[" + getEid() + "]";
        }
    }

    public interface IDMEventCallback {
        <T> CallFuture<T> onNotifyEvent(Event<T> event, String str, boolean z4) throws EventException;
    }

    public static abstract class Property<T> {
        protected int propertyId;
        protected IDMService service;

        public Property(IDMService iDMService, int i10) {
            this.service = iDMService;
            this.propertyId = i10;
        }

        public int getPropertyId() {
            return this.propertyId;
        }

        public String getServiceId() {
            return this.service.getUUID();
        }

        public abstract T readProperty();

        public abstract byte[] readPropertyBytes();

        public abstract ResponseCode.PropertyStatusCode writeProperty(byte[] bArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public IDMService(String str, String str2, String str3) {
        if (str == null || str.isEmpty()) {
            this.mServiceId = UUID.randomUUID().toString();
        } else {
            this.mServiceId = str;
        }
        this.mServiceName = str2;
        this.mServiceType = str3;
    }

    public static ClientInfo getCallingClient() {
        return sCallingClientInfo.get();
    }

    public static void setCallingClient(ClientInfo clientInfo) {
        sCallingClientInfo.set(clientInfo);
    }

    @Override // com.xiaomi.idm.api.IIDMService
    public byte[] getAppData() {
        byte[] bArr = this.mAppData;
        return bArr == null ? new byte[0] : bArr;
    }

    @Override // com.xiaomi.idm.api.IIDMService
    public EndPoint getEndpoint() {
        return this.mEndpoint;
    }

    @Override // com.xiaomi.idm.api.IIDMService
    public IDMServiceProto.IDMService getIDMServiceProto() {
        IDMServiceProto.IDMService.Builder appData = IDMServiceProto.IDMService.newBuilder().setServiceId(this.mServiceId).setName(this.mServiceName).setType(this.mServiceType).setSuperType(getUseSuper()).setAppData(ByteString.copyFrom(getAppData()));
        EndPoint endPoint = this.mEndpoint;
        if (endPoint != null) {
            appData.setEndpoint(endPoint.toProto());
        }
        return appData.build();
    }

    @Override // com.xiaomi.idm.api.IIDMService
    public String getName() {
        return this.mServiceName;
    }

    @Override // com.xiaomi.idm.api.IIDMService
    public String getServiceId() {
        return this.mServiceId;
    }

    @Override // com.xiaomi.idm.api.IIDMService
    public String getType() {
        return this.mServiceType;
    }

    @Deprecated
    public String getUUID() {
        return this.mServiceId;
    }

    public String getUseSuper() {
        String str = this.mSuperType;
        return str == null ? "" : str;
    }

    public <T> CallFuture<T> notifyEvent(Event<T> event, String str, boolean z4) throws EventException {
        IDMEventCallback iDMEventCallback = this.mEventCallback;
        if (iDMEventCallback != null) {
            return iDMEventCallback.onNotifyEvent(event, str, z4);
        }
        throw new EventException(ResponseCode.EventCode.EVENT_ERR_EVENT_CALLBACK_NOT_SET_YET);
    }

    public void onAccountChanged(ResponseCode.AccountChangedCode accountChangedCode) {
        LogUtil.v(TAG, "Id[" + getServiceId() + "]: onAccountChanged: \tchangeType=" + accountChangedCode.msg, new Object[0]);
    }

    public void onAdvertisingResult(ResponseCode.AdvertisingCode advertisingCode) {
        LogUtil.v(TAG, "Id[" + getServiceId() + "]: onAdvertisingResult: \tstatus[" + advertisingCode + "]", new Object[0]);
    }

    public void onBlockReceived(String str, byte[] bArr) {
        StringBuilder sb2 = new StringBuilder("Id[");
        sb2.append(getServiceId());
        sb2.append("]: onBlockDataReceived: \tclientId[");
        sb2.append(str);
        sb2.append("]\tdata(len)[");
        LogUtil.v(TAG, C0542c0.k(sb2, "]", bArr.length), new Object[0]);
    }

    public void onRpcChannelConnected(RpcChannelStatus rpcChannelStatus) {
        LogUtil.v(TAG, "onRpcChannelConnected: No Impl", new Object[0]);
    }

    public void onRpcChannelDisconnected(RpcChannelStatus rpcChannelStatus) {
        LogUtil.v(TAG, "onRpcChannelDisconnected: No Impl", new Object[0]);
    }

    public boolean onServiceConnectStatus(int i10, String str, EndPoint endPoint, ConnParam connParam) {
        LogUtil.d(TAG, "onServiceConnectStatus request: default ", new Object[0]);
        return false;
    }

    public int onSubscribeEventStatus(String str, int i10, boolean z4) {
        LogUtil.v(TAG, "Id[" + getServiceId() + "]: onSubscribeEventStatus: \tclientId[" + str + "]\teid[" + i10 + "]\tenable[" + z4 + "]", new Object[0]);
        return ResponseCode.SubsEventCode.SUBS_EVENT_ERR_EVENT_NOT_FOUND.getCode();
    }

    public void onSubscriptionSucceed(String str, int i10) {
        StringBuilder sb2 = new StringBuilder("Id[");
        sb2.append(getServiceId());
        sb2.append("]: onSubscriptionSucceed: \tclientId[");
        sb2.append(str);
        sb2.append("]\teid[");
        LogUtil.v(TAG, C0542c0.k(sb2, "]", i10), new Object[0]);
    }

    public abstract IDMServiceProto.IDMResponse request(IDMServiceProto.IDMRequest iDMRequest);

    public void setAppData(byte[] bArr) {
        this.mAppData = bArr;
    }

    public void setEventCallback(IDMEventCallback iDMEventCallback) {
        this.mEventCallback = iDMEventCallback;
    }

    public void setServiceId(String str) {
        this.mServiceId = str;
    }

    public byte[] toByteArray() {
        return getIDMServiceProto().toByteArray();
    }

    public void update(IDMServiceProto.IDMService iDMService) {
        String serviceId = iDMService.getServiceId();
        String type = iDMService.getType();
        if (this.mServiceId.equals(serviceId) && this.mServiceType.equals(type)) {
            this.mServiceName = iDMService.getName();
            this.mAppData = iDMService.getAppData().toByteArray();
            EndPoint endPoint = this.mEndpoint;
            if (endPoint != null) {
                endPoint.updateFromProto(iDMService.getEndpoint());
                return;
            } else {
                this.mEndpoint = EndPoint.buildFromProto(iDMService.getEndpoint());
                return;
            }
        }
        StringBuilder sb2 = new StringBuilder("Id[");
        X.o(sb2, this.mServiceId, "]: update: failed, proto's ServiceId[", serviceId, "] or type[");
        sb2.append(type);
        sb2.append("] does not match current serviceId[");
        sb2.append(this.mServiceId);
        sb2.append("] or type[");
        LogUtil.e(TAG, W.h(sb2, this.mServiceType, "]"), new Object[0]);
    }

    public IDMService(String str, String str2, String str3, String str4) {
        this(str, str2, str3);
        this.mSuperType = str4;
    }

    public IDMService(IDMServiceProto.IDMService iDMService) {
        this(iDMService.getServiceId(), iDMService.getName(), iDMService.getType());
        this.mSuperType = iDMService.getSuperType();
        this.mAppData = iDMService.getAppData().toByteArray();
        this.mEndpoint = EndPoint.buildFromProto(iDMService.getEndpoint());
    }
}
