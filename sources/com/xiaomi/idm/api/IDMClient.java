package com.xiaomi.idm.api;

import A.C0542c0;
import A.C0644w3;
import A.N;
import A.N2;
import A.P;
import A.Q;
import A.S;
import A.W;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.google.protobuf.ByteString;
import com.google.protobuf.InvalidProtocolBufferException;
import com.xiaomi.idm.api.IDMClient;
import com.xiaomi.idm.api.IDMService;
import com.xiaomi.idm.api.proto.IDMServiceProto;
import com.xiaomi.idm.bean.ConnParam;
import com.xiaomi.idm.bean.EndPoint;
import com.xiaomi.idm.bean.RpcChannelStatus;
import com.xiaomi.idm.compat.proto.IPCParam;
import com.xiaomi.idm.constant.ResponseCode;
import com.xiaomi.idm.exception.IDMException;
import com.xiaomi.idm.exception.RequestException;
import com.xiaomi.idm.exception.RmiException;
import com.xiaomi.idm.exception.SubsEventException;
import com.xiaomi.idm.identify.IdentifyParam;
import com.xiaomi.idm.internal.Configuration;
import com.xiaomi.idm.internal.Connection;
import com.xiaomi.idm.task.CallFuture;
import com.xiaomi.idm.task.RecvBlockTask;
import com.xiaomi.idm.task.SendBlockTask;
import com.xiaomi.idm.util.LogUtil;
import com.xiaomi.mi_connect_service.IIDMClientCallback;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes4.dex */
public final class IDMClient extends IDMBase {
    private static final String TAG = "IDMClient";
    private final ConcurrentHashMap<String, IDMService.Event<?>> mEvents;
    private IDMClientCallback mIDMCallback;
    private final IIDMClientCallback mInnerCallback;
    private final ConcurrentHashMap<String, RmiCall<?>> mRmiCalls;
    private final IIDMServiceFactory mServiceFactory;
    private final ConcurrentHashMap<String, IDMService> mServiceMap;
    private final ConcurrentHashMap<String, SubsEventCall> mSubsEventCalls;

    /* JADX INFO: renamed from: com.xiaomi.idm.api.IDMClient$1, reason: invalid class name */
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
            SendBlockTask sendBlockTaskPollLast = IDMClient.this.sendBlockTasks.pollLast();
            if (sendBlockTaskPollLast == null || sendBlockTaskPollLast.getBlockId() == this.val$sendBlockTask.getBlockId()) {
                IDMClient iDMClient = IDMClient.this;
                Looper looper = this.val$myLooper;
                final CallFuture callFuture2 = this.val$retFuture;
                iDMClient.tryDoOnLooper(looper, new Runnable() { // from class: com.xiaomi.idm.api.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        callFuture2.setFailed(th2);
                    }
                });
                IDMClient.this.tryStartASendBlockTask();
                return;
            }
            LogUtil.e(IDMClient.TAG, "fatal idm internal error: block in deque not match current finished block; in deque=" + sendBlockTaskPollLast.getBlockId() + " current block=" + this.val$sendBlockTask.getBlockId(), new Object[0]);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: onResponse(Lcom/xiaomi/idm/task/CallFuture;Ljava/lang/Object;)V */
        /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: byte[] */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.xiaomi.idm.task.CallFuture.Callback
        public void onResponse(CallFuture<byte[]> callFuture, byte[] bArr) {
            SendBlockTask sendBlockTaskPollLast = IDMClient.this.sendBlockTasks.pollLast();
            if (sendBlockTaskPollLast == null || sendBlockTaskPollLast.getBlockId() == this.val$sendBlockTask.getBlockId()) {
                IDMClient.this.tryDoOnLooper(this.val$myLooper, new e(this.val$retFuture, bArr, 0));
                IDMClient.this.tryStartASendBlockTask();
                return;
            }
            LogUtil.e(IDMClient.TAG, "fatal idm internal error: block in deque not match current finished block; in deque=" + sendBlockTaskPollLast.getBlockId() + " current block=" + this.val$sendBlockTask.getBlockId(), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.idm.api.IDMClient$2, reason: invalid class name */
    public class AnonymousClass2 extends IIDMClientCallback.Stub {
        public AnonymousClass2() {
        }

        private void callOnAccountChanged(final String str, final String str2) {
            LogUtil.v(IDMClient.TAG, N2.h("callAccountChanged:  newIdHash[", str, "] changeType[", str2, "]begin"), new Object[0]);
            LogUtil.v(IDMClient.TAG, S.j(P.g("callAccountChanged:  newIdHash[", str, "] changeType[", str2, "]posted["), IDMClient.this.handler.post(new Runnable() { // from class: com.xiaomi.idm.api.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18709a.lambda$callOnAccountChanged$5(str, str2);
                }
            }), "]end"), new Object[0]);
        }

        private void callOnEvent(final IDMService.Event<?> event, final byte[] bArr, final IDMServiceProto.IDMEvent iDMEvent) {
            IDMClient.this.handler.post(new Runnable() { // from class: com.xiaomi.idm.api.o
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18719a.lambda$callOnEvent$3(event, bArr, iDMEvent);
                }
            });
        }

        private void callOnInvitationAccepted(final IDMService iDMService) {
            LogUtil.v(IDMClient.TAG, "callOnInvitationAccepted:  service[" + iDMService + "]begin", new Object[0]);
            LogUtil.v(IDMClient.TAG, "callOnInvitationAccepted:  service[" + iDMService + "]posted[" + IDMClient.this.handler.post(new Runnable() { // from class: com.xiaomi.idm.api.m
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18717a.lambda$callOnInvitationAccepted$4(iDMService);
                }
            }) + "]", new Object[0]);
        }

        private void callOnServiceFound(final IDMService iDMService) {
            IDMClient.this.handler.post(new Runnable() { // from class: com.xiaomi.idm.api.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18711a.lambda$callOnServiceFound$0(iDMService);
                }
            });
        }

        private void callOnServiceLost(final IDMService iDMService) {
            IDMClient.this.handler.post(new Runnable() { // from class: com.xiaomi.idm.api.n
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18718a.lambda$callOnServiceLost$2(iDMService);
                }
            });
        }

        private void callOnServiceUpdate(final IDMService iDMService) {
            IDMClient.this.handler.post(new Runnable() { // from class: com.xiaomi.idm.api.k
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18715a.lambda$callOnServiceUpdate$1(iDMService);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$callOnAccountChanged$5(String str, String str2) {
            IDMClient.this.mIDMCallback.onAccountChanged(str, str2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$callOnEvent$3(IDMService.Event event, byte[] bArr, IDMServiceProto.IDMEvent iDMEvent) {
            try {
                byte[] bArrOnEvent = event.onEvent(bArr);
                String clientId = iDMEvent.getClientId();
                if (clientId.isEmpty()) {
                    LogUtil.d(IDMClient.TAG, androidx.appcompat.widget.a.e(IDMClient.this, new StringBuilder("Id["), "]: onEvent: event clientId is null, indicate that is not an p2p event, should not reply"), new Object[0]);
                    return;
                }
                if (bArrOnEvent == null) {
                    LogUtil.d(IDMClient.TAG, androidx.appcompat.widget.a.e(IDMClient.this, new StringBuilder("Id["), "]: onEvent: event response is null, indicate that is a void event"), new Object[0]);
                    return;
                }
                if (IDMClient.this.getServiceApiVersion() < 9) {
                    LogUtil.d(IDMClient.TAG, androidx.appcompat.widget.a.e(IDMClient.this, new StringBuilder("Id["), "]: onEvent: mi_connect_service's version on current device is too low to support event response"), new Object[0]);
                    return;
                }
                if (IDMClient.this.serviceAvailable()) {
                    IDMServiceProto.IDMEventResponse.Builder serviceId = IDMServiceProto.IDMEventResponse.newBuilder().setClientId(clientId).setServiceId(iDMEvent.getServiceId());
                    ResponseCode.EventCode eventCode = ResponseCode.EventCode.EVENT_SUCCESS;
                    IPCParam.EventResponse eventResponseBuild = IPCParam.EventResponse.newBuilder().setEventResponse(serviceId.setCode(eventCode.getCode()).setMsg(eventCode.getMsg()).setRequestId(iDMEvent.getRequestId()).setResponse(ByteString.copyFrom(bArrOnEvent)).build()).build();
                    LogUtil.d(IDMClient.TAG, Q.e("onEvent: response to event sender client[", clientId, "]"), new Object[0]);
                    try {
                        IDMClient.this.getIMiConnect().notifyEventResponse(IDMClient.this.getClientId(), eventResponseBuild.toByteArray());
                    } catch (RemoteException e) {
                        LogUtil.e(IDMClient.TAG, e.getMessage(), e);
                    }
                }
            } catch (RmiException e2) {
                LogUtil.e(IDMClient.TAG, e2.getMessage(), e2);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$callOnInvitationAccepted$4(IDMService iDMService) {
            IDMClient.this.mIDMCallback.onInvitationAccepted(iDMService);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$callOnServiceFound$0(IDMService iDMService) {
            IDMClient.this.mIDMCallback.onServiceFound(iDMService);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$callOnServiceLost$2(IDMService iDMService) {
            IDMClient.this.mIDMCallback.onServiceLost(iDMService);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$callOnServiceUpdate$1(IDMService iDMService) {
            IDMClient.this.mIDMCallback.onServiceUpdated(iDMService);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onBlockSendResult$7(SendBlockTask sendBlockTask, String str, IPCParam.OnBlockSendResult onBlockSendResult) {
            sendBlockTask.setFailedSubTask(str, ResponseCode.SendBlockCode.fromCode(onBlockSendResult.getCode()).createException());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onRpcChannelConnected$9(IPCParam.RpcChannelStatus rpcChannelStatus) {
            IDMClient.this.mIDMCallback.onRpcChannelConnected(RpcChannelStatus.Builder.newBuilder().setClientId(IDMClient.this.getClientId()).setServiceId(rpcChannelStatus.getServiceId()).setConnectLevel(rpcChannelStatus.getConnectLevel()).setRpcChannelType(rpcChannelStatus.getRpcChannelType()).build());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onRpcChannelDisconnected$10(IPCParam.RpcChannelStatus rpcChannelStatus) {
            IDMClient.this.mIDMCallback.onRpcChannelDisconnected(RpcChannelStatus.Builder.newBuilder().setClientId(IDMClient.this.getClientId()).setServiceId(rpcChannelStatus.getServiceId()).setConnectLevel(rpcChannelStatus.getConnectLevel()).setRpcChannelType(rpcChannelStatus.getRpcChannelType()).build());
        }

        private <T> void setDoneRmiCallFutureTask(RmiCall<T> rmiCall, byte[] bArr) throws RmiException {
            rmiCall.future.setDone(rmiCall.action.parseResponse(bArr));
        }

        @Override // com.xiaomi.mi_connect_service.IIDMClientCallback
        public void onAccountChanged(byte[] bArr) {
            IPCParam.ClientOnAccountChanged from;
            LogUtil.d(IDMClient.TAG, androidx.appcompat.widget.a.e(IDMClient.this, new StringBuilder("Id["), "]: onAccountChanged"), new Object[0]);
            try {
                from = IPCParam.ClientOnAccountChanged.parseFrom(bArr);
            } catch (InvalidProtocolBufferException e) {
                LogUtil.e(IDMClient.TAG, e.getMessage(), e);
                from = null;
            }
            if (from == null) {
                LogUtil.e(IDMClient.TAG, androidx.appcompat.widget.a.e(IDMClient.this, new StringBuilder("Id["), "]: onAccountChanged: ipcOnAccountChangedProto parse failed"), new Object[0]);
                return;
            }
            String newIdHash = from.getNewIdHash();
            IDMServiceProto.OnAccountChangeResult.SubChangeType subChangeType = from.getSubChangeType();
            LogUtil.v(IDMClient.TAG, "Id[" + IDMClient.this.getClientId() + "]: onAccountChanged: \nnewIdHash[" + newIdHash + "]\nsubChangeType[" + subChangeType.name() + "]", new Object[0]);
            if (!TextUtils.isEmpty(newIdHash)) {
                callOnAccountChanged(newIdHash, subChangeType.name());
            } else {
                LogUtil.e(IDMClient.TAG, androidx.appcompat.widget.a.e(IDMClient.this, new StringBuilder("Id["), "]: onAccountChanged: newIdHash is empty!"), new Object[0]);
            }
        }

        @Override // com.xiaomi.mi_connect_service.IIDMClientCallback
        public void onBlockReceived(byte[] bArr, final byte[] bArr2) throws RemoteException {
            try {
                IPCParam.OnBlockReceived from = IPCParam.OnBlockReceived.parseFrom(bArr);
                IPCParam.BlockFragment blockFragment = from.getBlockFragment();
                final String serviceId = from.getServiceId();
                final int blockId = blockFragment.getBlockId();
                int blockSize = blockFragment.getBlockSize();
                final int fragmentOffset = blockFragment.getFragmentOffset();
                final int fragmentSize = blockFragment.getFragmentSize();
                final String strAssembleRecvTaskKey = IDMClient.this.assembleRecvTaskKey(serviceId, blockId);
                final RecvBlockTask recvBlockTask = IDMClient.this.recvBlockTasks.get(strAssembleRecvTaskKey);
                if (recvBlockTask == null) {
                    recvBlockTask = new RecvBlockTask(serviceId, blockId, blockSize);
                    recvBlockTask.setCallBack(new CallFuture.Callback<byte[]>() { // from class: com.xiaomi.idm.api.IDMClient.2.1
                        @Override // com.xiaomi.idm.task.CallFuture.Callback
                        public void onFailed(CallFuture<byte[]> callFuture, Throwable th2) {
                            LogUtil.e(IDMClient.TAG, "RecvTask onFailed serviceId = " + serviceId + " blockId = " + blockId, new Object[0]);
                            if (th2 instanceof IDMException) {
                                LogUtil.e(IDMClient.TAG, C0644w3.i("RecvTask onFailed: code=", ((IDMException) th2).getCode()), new Object[0]);
                            }
                            IDMClient.this.recvBlockTasks.remove(strAssembleRecvTaskKey);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
                        /* JADX DEBUG: Method merged with bridge method: onResponse(Lcom/xiaomi/idm/task/CallFuture;Ljava/lang/Object;)V */
                        @Override // com.xiaomi.idm.task.CallFuture.Callback
                        public void onResponse(CallFuture<byte[]> callFuture, byte[] bArr3) {
                            LogUtil.d(IDMClient.TAG, "RecvTask success! serviceId = " + serviceId + " blockId = " + blockId, new Object[0]);
                            IDMClient.this.recvBlockTasks.remove(strAssembleRecvTaskKey);
                            IDMClient.this.mIDMCallback.onBlockReceived(serviceId, bArr3);
                        }
                    });
                    IDMClient.this.recvBlockTasks.put(strAssembleRecvTaskKey, recvBlockTask);
                }
                IDMClient.this.handler.post(new Runnable() { // from class: com.xiaomi.idm.api.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        recvBlockTask.receive(fragmentOffset, fragmentSize, bArr2);
                    }
                });
            } catch (InvalidProtocolBufferException unused) {
                LogUtil.e(IDMClient.TAG, androidx.appcompat.widget.a.e(IDMClient.this, new StringBuilder("Id["), "]: onBlockReceived: param parse failed"), new Object[0]);
            }
        }

        @Override // com.xiaomi.mi_connect_service.IIDMClientCallback
        public void onBlockSendResult(byte[] bArr) {
            LogUtil.d(IDMClient.TAG, androidx.appcompat.widget.a.e(IDMClient.this, new StringBuilder("Id["), "]: onBlockSendResult"), new Object[0]);
            try {
                final IPCParam.OnBlockSendResult from = IPCParam.OnBlockSendResult.parseFrom(bArr);
                String ack = from.getHead().getAck();
                Pair<String, String> pair = IDMClient.this.seqBlockMap.get(ack);
                if (pair == null) {
                    LogUtil.w(IDMClient.TAG, "Id[" + IDMClient.this.getClientId() + "]: onBlockSendResult: ack =" + ack + " not found", new Object[0]);
                    return;
                }
                String str = (String) pair.first;
                final String str2 = (String) pair.second;
                final SendBlockTask sendBlockTaskPeekLast = IDMClient.this.sendBlockTasks.peekLast();
                if (sendBlockTaskPeekLast == null) {
                    LogUtil.w(IDMClient.TAG, N.g("onBlockSendResult: no blockTask found for blockId=", str, " taskId=", str2), new Object[0]);
                    return;
                }
                if (!str.equals(String.valueOf(sendBlockTaskPeekLast.getBlockId()))) {
                    throw new IllegalStateException("block in deque not match current finished block; in deque=" + sendBlockTaskPeekLast.getBlockId() + " current block=" + str);
                }
                if (from.getCode() != ResponseCode.SendBlockCode.SEND_BLOCK_SUCCESS.getCode()) {
                    IDMClient.this.handler.post(new Runnable() { // from class: com.xiaomi.idm.api.j
                        @Override // java.lang.Runnable
                        public final void run() {
                            IDMClient.AnonymousClass2.lambda$onBlockSendResult$7(sendBlockTaskPeekLast, str2, from);
                        }
                    });
                } else {
                    LogUtil.v(IDMClient.TAG, N2.g("onBlockSendResult: setDone subtask taskId = ", str2), new Object[0]);
                    IDMClient.this.handler.post(new Runnable() { // from class: com.xiaomi.idm.api.i
                        @Override // java.lang.Runnable
                        public final void run() {
                            sendBlockTaskPeekLast.setDoneSubTask(str2);
                        }
                    });
                }
            } catch (InvalidProtocolBufferException unused) {
                LogUtil.e(IDMClient.TAG, androidx.appcompat.widget.a.e(IDMClient.this, new StringBuilder("Id["), "]: onBlockSendResult: param parse failed"), new Object[0]);
            }
        }

        @Override // com.xiaomi.mi_connect_service.IIDMClientCallback
        public void onConfigurationReceived(byte[] bArr) {
            try {
                Configuration configurationFromProto = Configuration.fromProto(IPCParam.Configuration.parseFrom(bArr));
                if (configurationFromProto != null) {
                    configurationFromProto.enableConfig(IDMClient.this);
                }
            } catch (InvalidProtocolBufferException e) {
                LogUtil.e(IDMClient.TAG, e.getMessage(), e);
            }
        }

        @Override // com.xiaomi.mi_connect_service.IIDMClientCallback
        public void onDiscoveryResult(byte[] bArr) {
            IPCParam.OnDiscoveryResult from;
            LogUtil.d(IDMClient.TAG, androidx.appcompat.widget.a.e(IDMClient.this, new StringBuilder("Id["), "]: onDiscoveryResult"), new Object[0]);
            try {
                from = IPCParam.OnDiscoveryResult.parseFrom(bArr);
            } catch (InvalidProtocolBufferException e) {
                LogUtil.e(IDMClient.TAG, e.getMessage(), e);
                from = null;
            }
            if (from == null) {
                LogUtil.e(IDMClient.TAG, androidx.appcompat.widget.a.e(IDMClient.this, new StringBuilder("Id["), "]: onDiscoveryResult: ipcOnDiscoveryResultProto parse failed"), new Object[0]);
                return;
            }
            int status = from.getStatus();
            LogUtil.v(IDMClient.TAG, "Id[" + IDMClient.this.getClientId() + "]: onDiscoveryResult: \nstatus[" + status + "]", new Object[0]);
            IDMClient.this.callOnDiscoveryResult(status);
        }

        @Override // com.xiaomi.mi_connect_service.IIDMClientCallback
        public void onEvent(byte[] bArr) throws RemoteException {
            IPCParam.OnEventRequest from;
            LogUtil.d(IDMClient.TAG, androidx.appcompat.widget.a.e(IDMClient.this, new StringBuilder("Id["), "]: onEvent"), new Object[0]);
            try {
                from = IPCParam.OnEventRequest.parseFrom(bArr);
            } catch (InvalidProtocolBufferException e) {
                LogUtil.e(IDMClient.TAG, e.getMessage(), e);
                from = null;
            }
            if (from == null) {
                LogUtil.e(IDMClient.TAG, androidx.appcompat.widget.a.e(IDMClient.this, new StringBuilder("Id["), "]: onEvent: ipcOnEventRequestProto parse failed"), new Object[0]);
                return;
            }
            if (!from.hasIdmEvent()) {
                LogUtil.e(IDMClient.TAG, androidx.appcompat.widget.a.e(IDMClient.this, new StringBuilder("Id["), "]: onEvent: eventRequest proto not set in ipcOnEventRequestProto"), new Object[0]);
                return;
            }
            IDMServiceProto.IDMEvent idmEvent = from.getIdmEvent();
            LogUtil.v(IDMClient.TAG, "Id[" + IDMClient.this.getClientId() + "]: onEvent: \neventRequest[" + idmEvent + "]", new Object[0]);
            String serviceId = idmEvent.getServiceId();
            int eid = idmEvent.getEid();
            byte[] byteArray = idmEvent.getEvent().toByteArray();
            IDMService.Event<?> event = (IDMService.Event) IDMClient.this.mEvents.get(IDMClient.this.generateEventKey(serviceId, eid));
            if (event == null) {
                LogUtil.e(IDMClient.TAG, "onEvent: reiEvent not found", new Object[0]);
            } else {
                callOnEvent(event, byteArray, idmEvent);
            }
        }

        @Override // com.xiaomi.mi_connect_service.IIDMClientCallback
        public void onInvitationAccepted(byte[] bArr) {
            IPCParam.OnInvitationAccepted from;
            IDMService iDMServiceCreateIdmService;
            LogUtil.d(IDMClient.TAG, androidx.appcompat.widget.a.e(IDMClient.this, new StringBuilder("Id["), "]: onInvitationAccepted"), new Object[0]);
            try {
                from = IPCParam.OnInvitationAccepted.parseFrom(bArr);
            } catch (InvalidProtocolBufferException e) {
                LogUtil.e(IDMClient.TAG, e.getMessage(), e);
                from = null;
            }
            if (from == null) {
                LogUtil.e(IDMClient.TAG, androidx.appcompat.widget.a.e(IDMClient.this, new StringBuilder("Id["), "]: onInvitationAccepted: ipcOnInvitationAcceptedProto parse failed"), new Object[0]);
                return;
            }
            if (!from.hasIdmService()) {
                LogUtil.e(IDMClient.TAG, androidx.appcompat.widget.a.e(IDMClient.this, new StringBuilder("Id["), "]: onInvitationAccepted: serviceProto not set in ipcOnInvitationAcceptedProto"), new Object[0]);
                return;
            }
            IDMServiceProto.IDMService idmService = from.getIdmService();
            LogUtil.v(IDMClient.TAG, "Id[" + IDMClient.this.getClientId() + "]: onInvitationAccepted: \nserviceProto[" + idmService + "]", new Object[0]);
            if (IDMClient.this.mServiceMap.containsKey(idmService.getServiceId())) {
                iDMServiceCreateIdmService = (IDMService) IDMClient.this.mServiceMap.get(idmService.getServiceId());
                iDMServiceCreateIdmService.update(idmService);
            } else {
                iDMServiceCreateIdmService = IDMClient.this.mServiceFactory.createIdmService(IDMClient.this, idmService);
            }
            if (iDMServiceCreateIdmService != null) {
                IDMClient.this.mServiceMap.put(iDMServiceCreateIdmService.getServiceId(), iDMServiceCreateIdmService);
                callOnInvitationAccepted(iDMServiceCreateIdmService);
            }
        }

        @Override // com.xiaomi.mi_connect_service.IIDMClientCallback
        public void onInviteConnection(byte[] bArr) {
            IPCParam.OnInviteConnection from;
            LogUtil.d(IDMClient.TAG, androidx.appcompat.widget.a.e(IDMClient.this, new StringBuilder("Id["), "]: onInviteConnection"), new Object[0]);
            try {
                from = IPCParam.OnInviteConnection.parseFrom(bArr);
            } catch (InvalidProtocolBufferException e) {
                LogUtil.e(IDMClient.TAG, e.getMessage(), e);
                from = null;
            }
            if (from == null) {
                LogUtil.e(IDMClient.TAG, androidx.appcompat.widget.a.e(IDMClient.this, new StringBuilder("Id["), "]: onInviteConnection: ipcOnInviteConnectionProto parse failed"), new Object[0]);
                return;
            }
            int code = from.getCode();
            String inviteStr = from.getInviteStr();
            StringBuilder sb2 = new StringBuilder("Id[");
            sb2.append(IDMClient.this.getClientId());
            sb2.append("]: onInviteConnection: \ncode[");
            sb2.append(code);
            sb2.append("]\ninviteString[");
            LogUtil.v(IDMClient.TAG, W.h(sb2, inviteStr, "]"), new Object[0]);
            IDMClient.this.callOnInvitationConnection(code, inviteStr);
        }

        @Override // com.xiaomi.mi_connect_service.IIDMClientCallback
        public void onResponse(byte[] bArr) {
            IPCParam.OnResponse from;
            RmiCall rmiCall;
            LogUtil.d(IDMClient.TAG, androidx.appcompat.widget.a.e(IDMClient.this, new StringBuilder("Id["), "]: onResponse"), new Object[0]);
            try {
                from = IPCParam.OnResponse.parseFrom(bArr);
            } catch (InvalidProtocolBufferException e) {
                LogUtil.e(IDMClient.TAG, e.getMessage(), e);
                from = null;
            }
            if (from == null) {
                LogUtil.e(IDMClient.TAG, androidx.appcompat.widget.a.e(IDMClient.this, new StringBuilder("Id["), "]: onResponse: ipcOnResponseProto parse failed"), new Object[0]);
                return;
            }
            if (!from.hasIdmResponse()) {
                LogUtil.e(IDMClient.TAG, androidx.appcompat.widget.a.e(IDMClient.this, new StringBuilder("Id["), "]: onResponse: responseProto not set in ipcOnResponseProto"), new Object[0]);
                return;
            }
            IDMServiceProto.IDMResponse idmResponse = from.getIdmResponse();
            LogUtil.v(IDMClient.TAG, "Id[" + IDMClient.this.getClientId() + "]: onResponse: \nresponseProto[" + idmResponse + "]", new Object[0]);
            String requestId = idmResponse.getRequestId();
            synchronized (IDMClient.this.mRmiCalls) {
                rmiCall = (RmiCall) IDMClient.this.mRmiCalls.get(requestId);
            }
            if (rmiCall == null) {
                LogUtil.e(IDMClient.TAG, "Id[" + IDMClient.this.getClientId() + "]: onResponse: no rmiCall found for requestId[" + requestId + "]", new Object[0]);
                return;
            }
            if (idmResponse.getCode() == ResponseCode.RequestCode.REQUEST_SUCCEED.getCode()) {
                try {
                    setDoneRmiCallFutureTask(rmiCall, idmResponse.getResponse().toByteArray());
                } catch (RmiException e2) {
                    LogUtil.e(IDMClient.TAG, e2.getMessage(), e2);
                    rmiCall.future.setFailed(e2);
                }
            } else {
                rmiCall.future.setFailed(new Throwable("{\"code\":\"" + idmResponse.getCode() + "\"}"));
            }
            IDMClient.this.clearRequestCallCache();
        }

        @Override // com.xiaomi.mi_connect_service.IIDMClientCallback
        @SuppressLint({"WrongConstant"})
        public void onRpcChannelConnected(byte[] bArr) throws RemoteException {
            LogUtil.d(IDMClient.TAG, androidx.appcompat.widget.a.e(IDMClient.this, new StringBuilder("Id["), "]: onRpcChannelConnected"), new Object[0]);
            try {
                final IPCParam.RpcChannelStatus from = IPCParam.RpcChannelStatus.parseFrom(bArr);
                LogUtil.v(IDMClient.TAG, "serviceId=" + from.getServiceId(), new Object[0]);
                LogUtil.v(IDMClient.TAG, "connectLevel=" + from.getConnectLevel(), new Object[0]);
                LogUtil.v(IDMClient.TAG, "rpcChannelType=" + from.getRpcChannelType(), new Object[0]);
                IDMClient.this.handler.post(new Runnable() { // from class: com.xiaomi.idm.api.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f18716a.lambda$onRpcChannelConnected$9(from);
                    }
                });
            } catch (InvalidProtocolBufferException e) {
                LogUtil.e(IDMClient.TAG, e.getMessage(), e);
            }
        }

        @Override // com.xiaomi.mi_connect_service.IIDMClientCallback
        @SuppressLint({"WrongConstant"})
        public void onRpcChannelDisconnected(byte[] bArr) throws RemoteException {
            LogUtil.d(IDMClient.TAG, androidx.appcompat.widget.a.e(IDMClient.this, new StringBuilder("Id["), "]: onRpcChannelDisconnected"), new Object[0]);
            try {
                final IPCParam.RpcChannelStatus from = IPCParam.RpcChannelStatus.parseFrom(bArr);
                LogUtil.v(IDMClient.TAG, "serviceId=" + from.getServiceId(), new Object[0]);
                LogUtil.v(IDMClient.TAG, "connectLevel=" + from.getConnectLevel(), new Object[0]);
                LogUtil.v(IDMClient.TAG, "rpcChannelType=" + from.getRpcChannelType(), new Object[0]);
                IDMClient.this.handler.post(new Runnable() { // from class: com.xiaomi.idm.api.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f18721a.lambda$onRpcChannelDisconnected$10(from);
                    }
                });
            } catch (InvalidProtocolBufferException e) {
                LogUtil.e(IDMClient.TAG, e.getMessage(), e);
            }
        }

        @Override // com.xiaomi.mi_connect_service.IIDMClientCallback
        public void onServiceConnectStatus(byte[] bArr) {
            LogUtil.d(IDMClient.TAG, androidx.appcompat.widget.a.e(IDMClient.this, new StringBuilder("Id["), "]: onServiceConnectStatus"), new Object[0]);
            if (bArr == null) {
                LogUtil.e(IDMClient.TAG, "onServiceConnectStatus: param is null", new Object[0]);
                return;
            }
            try {
                IPCParam.OnServiceConnectStatus from = IPCParam.OnServiceConnectStatus.parseFrom(bArr);
                int status = from.getStatus();
                String serviceId = from.getServiceId();
                IDMServiceProto.Endpoint endpoint = from.getEndpoint();
                IDMServiceProto.ConnParam connParam = from.getConnParam();
                LogUtil.v(IDMClient.TAG, "Id[" + IDMClient.this.getClientId() + "]: onServiceConnectStatus: \tstatus[" + status + "]\tserviceId[" + serviceId + "]\tendpointProto[" + endpoint + "]\tconnParamProto[" + connParam + "]", new Object[0]);
                IDMClient.this.callOnServiceConnectStatus(status, serviceId, EndPoint.buildFromProto(endpoint), ConnParam.buildFromProto(connParam));
            } catch (InvalidProtocolBufferException e) {
                LogUtil.e(IDMClient.TAG, e.getMessage(), e);
            }
        }

        @Override // com.xiaomi.mi_connect_service.IIDMClientCallback
        public void onServiceFound(byte[] bArr) {
            IPCParam.OnServiceFound from;
            LogUtil.d(IDMClient.TAG, androidx.appcompat.widget.a.e(IDMClient.this, new StringBuilder("Id["), "]: onServiceFound"), new Object[0]);
            if (IDMClient.this.mIDMCallback == null || IDMClient.this.mServiceFactory == null) {
                LogUtil.e(IDMClient.TAG, androidx.appcompat.widget.a.e(IDMClient.this, new StringBuilder("Id["), "]: onServiceFound: callback or service factory not set"), new Object[0]);
                return;
            }
            try {
                from = IPCParam.OnServiceFound.parseFrom(bArr);
            } catch (InvalidProtocolBufferException e) {
                LogUtil.e(IDMClient.TAG, e.getMessage(), e);
                from = null;
            }
            if (from == null) {
                LogUtil.e(IDMClient.TAG, androidx.appcompat.widget.a.e(IDMClient.this, new StringBuilder("Id["), "]: onServiceFound: ipcOnServiceFoundProto parse failed"), new Object[0]);
                return;
            }
            if (!from.hasIdmService()) {
                LogUtil.e(IDMClient.TAG, androidx.appcompat.widget.a.e(IDMClient.this, new StringBuilder("Id["), "]: onServiceFound: serviceProto not set in ipcOnServiceFoundProto"), new Object[0]);
                return;
            }
            IDMServiceProto.IDMService idmService = from.getIdmService();
            LogUtil.v(IDMClient.TAG, "Id[" + IDMClient.this.getClientId() + "]: onServiceFound: \nserviceProto[" + idmService + "]", new Object[0]);
            IDMService iDMService = (IDMService) IDMClient.this.mServiceMap.get(idmService.getServiceId());
            if (iDMService != null) {
                iDMService.update(idmService);
                callOnServiceUpdate(iDMService);
                return;
            }
            IDMService iDMServiceCreateIdmService = IDMClient.this.mServiceFactory.createIdmService(IDMClient.this, idmService);
            Objects.requireNonNull(iDMServiceCreateIdmService, "parse service failed, service factory can not parse serviceType = " + idmService.getType());
            IDMClient.this.mServiceMap.put(iDMServiceCreateIdmService.getServiceId(), iDMServiceCreateIdmService);
            callOnServiceFound(iDMServiceCreateIdmService);
        }

        @Override // com.xiaomi.mi_connect_service.IIDMClientCallback
        public void onServiceLost(byte[] bArr) {
            IPCParam.OnServiceLost from;
            LogUtil.d(IDMClient.TAG, androidx.appcompat.widget.a.e(IDMClient.this, new StringBuilder("Id["), "]: onServiceLost"), new Object[0]);
            try {
                from = IPCParam.OnServiceLost.parseFrom(bArr);
            } catch (InvalidProtocolBufferException e) {
                LogUtil.e(IDMClient.TAG, e.getMessage(), e);
                from = null;
            }
            if (from == null) {
                LogUtil.e(IDMClient.TAG, androidx.appcompat.widget.a.e(IDMClient.this, new StringBuilder("Id["), "]: onServiceLost: ipcOnServiceLostProto parse failed"), new Object[0]);
                return;
            }
            String serviceId = from.getServiceId();
            LogUtil.v(IDMClient.TAG, "Id[" + IDMClient.this.getClientId() + "]: onServiceLost: \nserviceId[" + serviceId + "]", new Object[0]);
            IDMService iDMService = serviceId.isEmpty() ? null : (IDMService) IDMClient.this.mServiceMap.get(serviceId);
            if (iDMService != null) {
                IDMClient.this.mServiceMap.remove(iDMService.getServiceId());
                callOnServiceLost(iDMService);
                IDMClient.this.removeDeadCalls(iDMService.getServiceId());
            } else {
                LogUtil.e(IDMClient.TAG, "Id[" + IDMClient.this.getClientId() + "]: onServiceLost: abort, no service found for serviceId[" + serviceId + "]", new Object[0]);
            }
        }

        @Override // com.xiaomi.mi_connect_service.IIDMClientCallback
        public void onSubscribeEventResult(byte[] bArr) {
            IPCParam.OnSubscribeEventResult from;
            LogUtil.d(IDMClient.TAG, androidx.appcompat.widget.a.e(IDMClient.this, new StringBuilder("Id["), "]: onSubscribeEventResult"), new Object[0]);
            try {
                from = IPCParam.OnSubscribeEventResult.parseFrom(bArr);
            } catch (InvalidProtocolBufferException e) {
                LogUtil.e(IDMClient.TAG, e.getMessage(), e);
                from = null;
            }
            if (from == null) {
                LogUtil.e(IDMClient.TAG, androidx.appcompat.widget.a.e(IDMClient.this, new StringBuilder("Id["), "]: onSubscribeEventResult: ipcOnSubscribeEventResultProto parse failed"), new Object[0]);
                return;
            }
            if (!from.hasEventResult()) {
                LogUtil.e(IDMClient.TAG, androidx.appcompat.widget.a.e(IDMClient.this, new StringBuilder("Id["), "]: onSubscribeEventResult: eventResultProto not set in ipcOnSubscribeEventResultProto"), new Object[0]);
                return;
            }
            IDMServiceProto.IDMEventResult eventResult = from.getEventResult();
            LogUtil.v(IDMClient.TAG, "Id[" + IDMClient.this.getClientId() + "]: onSubscribeEventResult: \neventResultProto[" + eventResult + "]", new Object[0]);
            String serviceId = eventResult.getServiceId();
            int eid = eventResult.getEid();
            int code = eventResult.getCode();
            SubsEventCall subsEventCall = (SubsEventCall) IDMClient.this.mSubsEventCalls.get(IDMClient.this.generateEventKey(serviceId, eid));
            if (subsEventCall == null) {
                LogUtil.e(IDMClient.TAG, androidx.appcompat.widget.a.e(IDMClient.this, new StringBuilder("Id["), "]: onSubscribeEventResult: subsEventCall not found"), new Object[0]);
            } else {
                subsEventCall.future.setDone(Integer.valueOf(code));
                IDMClient.this.clearSubsEventCallCache();
            }
        }
    }

    public static abstract class IDMClientCallback {
        public void onAccountChanged(String str, String str2) {
            LogUtil.d(IDMClient.TAG, "onMiIdentityChanged, newIdHash = [%s], subChangeType = [%s]", str, str2);
        }

        public void onBlockReceived(String str, byte[] bArr) {
            StringBuilder sbI = N.i("onBlockReceived, serviceId = ", str, " data(len) = ");
            sbI.append(bArr.length);
            LogUtil.d(IDMClient.TAG, sbI.toString(), new Object[0]);
        }

        public void onDiscoveryResult(int i10) {
            LogUtil.d(IDMClient.TAG, "onDiscoveryResult, status = [%d]", Integer.valueOf(i10));
        }

        public void onInvitationAccepted(IDMService iDMService) {
            LogUtil.d(IDMClient.TAG, "onInvitationAccepted, service name = [%s]\nserviceId = [%s]", iDMService.getName(), iDMService.getServiceId());
        }

        public void onInviteConnection(int i10, String str) {
            LogUtil.d(IDMClient.TAG, "onInviteConnection, code = [%d], inviteStr = [%s]", Integer.valueOf(i10), str);
        }

        public void onRpcChannelConnected(RpcChannelStatus rpcChannelStatus) {
            LogUtil.v(IDMClient.TAG, "onRpcChannelConnected: No Impl", new Object[0]);
        }

        public void onRpcChannelDisconnected(RpcChannelStatus rpcChannelStatus) {
            LogUtil.v(IDMClient.TAG, "onRpcChannelDisconnected: No Impl", new Object[0]);
        }

        public abstract boolean onServiceConnectStatus(int i10, String str, EndPoint endPoint, ConnParam connParam);

        public abstract void onServiceFound(IDMService iDMService);

        public void onServiceLost(IDMService iDMService) {
            LogUtil.d(IDMClient.TAG, "onServiceLost, service name = [%s]\nserviceId = [%s]", iDMService.getName(), iDMService.getServiceId());
        }

        public abstract void onServiceUpdated(IDMService iDMService);
    }

    public static class RmiCall<T> {
        IDMService.Action<T> action;
        CallFuture<T> future = new CallFuture<>();
        IDMServiceProto.IDMRequest request;

        public RmiCall(IDMService.Action<T> action, IDMServiceProto.IDMRequest iDMRequest) {
            this.action = action;
            this.request = iDMRequest;
        }
    }

    public static final class SDParamBuilder {
        ServiceFilter serviceFilter;
        int discType = 195;
        int serviceSecurityType = 0;

        public SDParamBuilder(@NonNull ServiceFilter serviceFilter) {
            this.serviceFilter = serviceFilter;
        }

        public SDParamBuilder discType(int i10) {
            this.discType = i10;
            return this;
        }

        public SDParamBuilder serviceSecurityType(int i10) {
            this.serviceSecurityType = i10;
            return this;
        }

        public String toString() {
            return "StartDiscoveryParamBuilder{discType=" + this.discType + ", serviceSecurityType=" + this.serviceSecurityType + ", serviceFilter=" + this.serviceFilter + '}';
        }
    }

    public static class ServiceFilter {
        private final List<String> types = new ArrayList();
        private final List<String> uuids = new ArrayList();

        public ServiceFilter addType(@NonNull String str) {
            Objects.requireNonNull(str, "<type> param is not allowed to be null");
            this.types.add(str);
            return this;
        }

        public ServiceFilter addUUID(@NonNull String str) {
            Objects.requireNonNull(str, "<serviceId> param is not allowed to be null");
            this.uuids.add(str);
            return this;
        }

        public String toString() {
            return "ServiceFilter{types=" + this.types + ", uuids=" + this.uuids + '}';
        }
    }

    public static class SubsEventCall {
        IDMService.Event<?> event;
        IDMServiceProto.IDMEvent eventProto;
        CallFuture<Integer> future = new CallFuture<>();

        public SubsEventCall(IDMServiceProto.IDMEvent iDMEvent, IDMService.Event<?> event) {
            this.eventProto = iDMEvent;
            this.event = event;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public IDMClient(@NonNull Context context, @NonNull String str, @NonNull IIDMServiceFactory iIDMServiceFactory, @NonNull IDMProcessCallback iDMProcessCallback) {
        super(context.getApplicationContext(), str, iDMProcessCallback);
        this.mInnerCallback = new AnonymousClass2();
        this.mServiceFactory = iIDMServiceFactory;
        this.mRmiCalls = new ConcurrentHashMap<>();
        this.mSubsEventCalls = new ConcurrentHashMap<>();
        this.mEvents = new ConcurrentHashMap<>();
        this.mServiceMap = new ConcurrentHashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String assembleRecvTaskKey(String str, int i10) {
        return P.c(i10, str, ":");
    }

    private IDMServiceProto.IDMEvent buildIDMEvent(String str, int i10, boolean z4) {
        return IDMServiceProto.IDMEvent.newBuilder().setServiceId(str).setEid(i10).setEnable(z4).setClientId(getClientId()).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callOnDiscoveryResult(int i10) {
        LogUtil.v(TAG, K2.j.g(i10, "callOnDiscoveryResult:  status[", "]begin"), new Object[0]);
        LogUtil.v(TAG, "callOnDiscoveryResult:  status[" + i10 + "]posted[" + this.handler.post(new com.android.camera2.compat.theme.custom.mm.cinemaster.c(this, i10, 2)) + "]end", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callOnInvitationConnection(int i10, String str) {
        LogUtil.v(TAG, "callOnInvitationConnection:  code[" + i10 + "] inviteString[" + str + "]begin", new Object[0]);
        boolean zPost = this.handler.post(new c(this, str, i10, 0));
        StringBuilder sb2 = new StringBuilder("callOnInvitationConnection:  code[");
        sb2.append(i10);
        sb2.append("] inviteString[");
        sb2.append(str);
        sb2.append("]posted[");
        LogUtil.v(TAG, S.j(sb2, zPost, "]end"), new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callOnServiceConnectStatus(final int i10, final String str, final EndPoint endPoint, final ConnParam connParam) {
        this.handler.post(new Runnable() { // from class: com.xiaomi.idm.api.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f18700a.lambda$callOnServiceConnectStatus$1(connParam, i10, str, endPoint);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRequestCallCache() {
        synchronized (this.mRmiCalls) {
            try {
                for (Map.Entry<String, RmiCall<?>> entry : this.mRmiCalls.entrySet()) {
                    if (entry.getValue().future.isDone()) {
                        this.mRmiCalls.remove(entry.getKey());
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSubsEventCallCache() {
        synchronized (this.mSubsEventCalls) {
            try {
                for (Map.Entry<String, SubsEventCall> entry : this.mSubsEventCalls.entrySet()) {
                    if (entry.getValue().future.isDone()) {
                        this.mSubsEventCalls.remove(entry.getKey());
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private byte[] doRequest(IDMServiceProto.IDMRequest iDMRequest) {
        if (!serviceAvailable()) {
            return null;
        }
        try {
            return getIMiConnect().request(getClientId(), IPCParam.Request.newBuilder().setIdmRequest(iDMRequest).build().toByteArray());
        } catch (RemoteException e) {
            LogUtil.e(TAG, e.getMessage(), e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$callOnDiscoveryResult$3(int i10) {
        this.mIDMCallback.onDiscoveryResult(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$callOnInvitationConnection$2(int i10, String str) {
        this.mIDMCallback.onInviteConnection(i10, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$callOnServiceConnectStatus$1(ConnParam connParam, int i10, String str, EndPoint endPoint) {
        int connLevel;
        if (connParam != null) {
            connLevel = connParam.getConnLevel();
        } else {
            LogUtil.w(TAG, "ConnParam is null", new Object[0]);
            connLevel = 0;
        }
        if (i10 == ResponseCode.ConnectCode.CONN_STAT_CONNECTED.getCode()) {
            LogUtil.i(TAG, "Id[" + getClientId() + "]: onServiceConnectStatus: service[" + str + "] connected", new Object[0]);
            addConnection(getClientId(), str, connLevel);
        }
        if (i10 == ResponseCode.ConnectCode.CONN_STAT_DISCONNECT.getCode()) {
            LogUtil.i(TAG, "Id[" + getClientId() + "]: onServiceConnectStatus: service[" + str + "] disconnected", new Object[0]);
            removeConnection(getClientId(), str, connLevel);
        }
        if (this.mIDMCallback.onServiceConnectStatus(i10, str, endPoint, connParam) || i10 != ResponseCode.ConnectCode.CONN_STAT_TO_BE_CONFIRM.getCode()) {
            return;
        }
        LogUtil.i(TAG, "Id[" + getClientId() + "]: onServiceConnectStatus: auto accept connection for service[" + str + "]", new Object[0]);
        acceptConnection(str, connLevel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ We.s lambda$sendBlock$0(String str, SendBlockTask sendBlockTask, byte[] bArr, String str2, IPCParam.BlockFragment blockFragment) {
        String nextRequestId = getNextRequestId();
        this.seqBlockMap.put(nextRequestId, new Pair<>(String.valueOf(sendBlockTask.getBlockId()), str2));
        try {
            getIMiConnect().clientSendBlock(getClientId(), IPCParam.SendBlock.newBuilder().setServiceId(str).setBlockFragment(blockFragment).setHead(IPCParam.TransHead.newBuilder().setSeq(nextRequestId)).build().toByteArray(), bArr);
        } catch (RemoteException unused) {
            sendBlockTask.setFailedSubTask(str2, ResponseCode.MiConnectCode.MI_CONNECT_ERR_REMOTE_EXCEPTION.createException());
        }
        return We.s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeDeadCalls(String str) {
        for (RmiCall<?> rmiCall : this.mRmiCalls.values()) {
            if (rmiCall.request.getServiceId().equals(str)) {
                rmiCall.future.setFailed(new RequestException(ResponseCode.RequestCode.ERR_SERVICE_LOST.getCode()));
            }
        }
        for (SubsEventCall subsEventCall : this.mSubsEventCalls.values()) {
            if (subsEventCall.eventProto.getServiceId().equals(str)) {
                subsEventCall.future.setFailed(new SubsEventException(ResponseCode.SubsEventCode.SUBS_EVENT_ERR_SERVICE_LOST));
            }
        }
        clearRequestCallCache();
        clearSubsEventCallCache();
    }

    private int sendSetEventCallback(IDMServiceProto.IDMEvent iDMEvent) {
        try {
            return getIMiConnect().setEventCallback(getClientId(), IPCParam.SetEventCallback.newBuilder().setIdmEvent(iDMEvent).build().toByteArray());
        } catch (RemoteException e) {
            LogUtil.e(TAG, e.getMessage(), e);
            return -1;
        }
    }

    private int subscribeEvent(IDMService.Event<?> event) {
        int code;
        LogUtil.v(TAG, "Id[" + getClientId() + "]: subscribeEvent:  event[" + event.getClass() + "] event eid[" + event.getEid() + "] event serviceId[" + event.getServiceId() + "]", new Object[0]);
        String serviceId = event.getServiceId();
        int eid = event.getEid();
        String strGenerateEventKey = generateEventKey(serviceId, eid);
        if (this.mSubsEventCalls.containsKey(strGenerateEventKey)) {
            LogUtil.v(TAG, androidx.appcompat.widget.a.e(this, new StringBuilder("Id["), "]: subscribeEvent: SUBS_EVENT_ERR_REPEATED_REQUEST"), new Object[0]);
            return ResponseCode.SubsEventCode.SUBS_EVENT_ERR_REPEATED_REQUEST.getCode();
        }
        if (!serviceAvailable()) {
            LogUtil.v(TAG, androidx.appcompat.widget.a.e(this, new StringBuilder("Id["), "]: subscribeEvent: SUBS_EVENT_ERR_LOCAL_SERVICE_NOT_AVAILABLE"), new Object[0]);
            return ResponseCode.SubsEventCode.SUBS_EVENT_ERR_LOCAL_SERVICE_NOT_AVAILABLE.getCode();
        }
        IDMServiceProto.IDMEvent iDMEventBuildIDMEvent = buildIDMEvent(serviceId, eid, true);
        SubsEventCall subsEventCall = new SubsEventCall(iDMEventBuildIDMEvent, event);
        this.mSubsEventCalls.put(strGenerateEventKey, subsEventCall);
        int iSendSetEventCallback = sendSetEventCallback(iDMEventBuildIDMEvent);
        if (iSendSetEventCallback < 0) {
            this.mSubsEventCalls.remove(strGenerateEventKey);
            return iSendSetEventCallback;
        }
        if (getServiceApiVersion() < 9) {
            this.mSubsEventCalls.remove(strGenerateEventKey);
            this.mEvents.put(strGenerateEventKey, event);
            LogUtil.v(TAG, androidx.appcompat.widget.a.e(this, new StringBuilder("Id["), "]: subscribeEvent: sgetServiceApiVersion() < MIN_AIDL_VERSION_SUPPORT_REI_EVENT"), new Object[0]);
            return ResponseCode.SubsEventCode.SUBS_EVENT_SUBSCRIBE_SUCCESS.getCode();
        }
        try {
            code = subsEventCall.future.get(5L, TimeUnit.SECONDS).intValue();
        } catch (InterruptedException | CancellationException unused) {
            LogUtil.v(TAG, androidx.appcompat.widget.a.e(this, new StringBuilder("Id["), "]: subscribeEvent: InterruptedException or CancellationException"), new Object[0]);
            code = ResponseCode.SubsEventCode.SUBS_EVENT_ERR_CANCELED.getCode();
        } catch (ExecutionException unused2) {
            LogUtil.v(TAG, androidx.appcompat.widget.a.e(this, new StringBuilder("Id["), "]: subscribeEvent: ExecutionException"), new Object[0]);
            code = ResponseCode.SubsEventCode.SUBS_EVENT_ERR_FUTURE_EXCEPTION.getCode();
        } catch (TimeoutException unused3) {
            LogUtil.v(TAG, androidx.appcompat.widget.a.e(this, new StringBuilder("Id["), "]: subscribeEvent: TimeoutException"), new Object[0]);
            code = ResponseCode.SubsEventCode.SUBS_EVENT_ERR_TIMEOUT.getCode();
        }
        if (code >= 0) {
            this.mEvents.put(strGenerateEventKey, event);
        } else {
            this.mSubsEventCalls.remove(strGenerateEventKey);
        }
        return code;
    }

    private int unsubscribeEvent(IDMService.Event<?> event) {
        LogUtil.v(TAG, "Id[" + getClientId() + "]: unsubscribeEvent:  event[" + event.getClass() + "] event eid[" + event.getEid() + "] event serviceId[" + event.getServiceId() + "]", new Object[0]);
        String serviceId = event.getServiceId();
        int eid = event.getEid();
        this.mEvents.remove(generateEventKey(serviceId, eid));
        sendSetEventCallback(buildIDMEvent(serviceId, eid, false));
        return ResponseCode.SubsEventCode.SUBS_EVENT_UNSUBSCRIBE_SUCCESS.getCode();
    }

    public void abortInvitation(@NonNull String str) {
        Objects.requireNonNull(str, "<serviceType> param is not allowed to be null");
        LogUtil.v(TAG, "Id[" + getClientId() + "]: abortInvitation: \nserviceType[" + str + "]", new Object[0]);
        if (!serviceAvailable()) {
            LogUtil.e(TAG, androidx.appcompat.widget.a.e(this, new StringBuilder("Id["), "]: abortInvitation: mi_connect_service current unavailable"), new Object[0]);
            return;
        }
        try {
            getIMiConnect().abortInvitation(getClientId(), IPCParam.AbortInvitation.newBuilder().setServiceType(str).build().toByteArray());
        } catch (RemoteException e) {
            LogUtil.e(TAG, e.getMessage(), e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void acceptConnection(@NonNull String str) {
        acceptConnection(str, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public IDMService connectService(@NonNull IDMServiceProto.IDMService iDMService) {
        Objects.requireNonNull(iDMService, "IDMServiceProto is not allowed to be null here");
        return connectService(new CSParamBuilder(iDMService));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void disconnectService(@NonNull String str) {
        disconnectService(str, 0);
    }

    @Override // com.xiaomi.idm.api.IDMBase
    public void doDestroy() {
        LogUtil.d(TAG, androidx.appcompat.widget.a.e(this, new StringBuilder("Id["), "]: doDestroy"), new Object[0]);
        if (serviceAvailable()) {
            try {
                getIMiConnect().unregisterIDMClient(getClientId());
            } catch (RemoteException e) {
                LogUtil.e(TAG, e.toString(), e);
            }
        }
        Iterator<RmiCall<?>> it = this.mRmiCalls.values().iterator();
        while (it.hasNext()) {
            it.next().future.setFailed(new RequestException(ResponseCode.RequestCode.ERR_CLIENT_DESTROYED));
        }
        Iterator<SubsEventCall> it2 = this.mSubsEventCalls.values().iterator();
        while (it2.hasNext()) {
            it2.next().future.setFailed(new SubsEventException(ResponseCode.SubsEventCode.SUBS_EVENT_ERR_CLIENT_DESTROYED));
        }
        super.doDestroy();
    }

    public String generateEventKey(String str, int i10) {
        return P.c(i10, str, ":");
    }

    @Override // com.xiaomi.idm.api.IDMBase
    public byte[] getIdHash() {
        return super.getIdHash();
    }

    public void inviteConnection(@NonNull String str) {
        Objects.requireNonNull(str, "<serviceType> param is not allowed to be null");
        LogUtil.v(TAG, "Id[" + getClientId() + "]: inviteConnection: \nserviceType[" + str + "]", new Object[0]);
        if (!serviceAvailable()) {
            LogUtil.e(TAG, androidx.appcompat.widget.a.e(this, new StringBuilder("Id["), "]: inviteConnection: mi_connect_service current unavailable"), new Object[0]);
            return;
        }
        try {
            getIMiConnect().inviteConnection(getClientId(), IPCParam.InviteConnection.newBuilder().setServiceType(str).build().toByteArray());
        } catch (RemoteException e) {
            LogUtil.e(TAG, e.getMessage(), e);
        }
    }

    public void receivedOutOfBandInfo(@NonNull String str, @NonNull String str2) {
        LogUtil.v(TAG, "Id[" + getClientId() + "]: receivedOutOfBandInfo:  oobInfo[" + str + "]", new Object[0]);
        Objects.requireNonNull(str, "oobInfo == null");
        Objects.requireNonNull(str2, "serviceType == null");
        if (!serviceAvailable()) {
            LogUtil.e(TAG, androidx.appcompat.widget.a.e(this, new StringBuilder("Id["), "]: receivedOutOfBandInfo: mi_connect_service current unavailable"), new Object[0]);
            return;
        }
        try {
            getIMiConnect().receivedOutOfBandInfo(getClientId(), IPCParam.ReceivedOutOfBandInfo.newBuilder().setServiceType(str2).setOobInfo(str).build().toByteArray());
        } catch (RemoteException e) {
            LogUtil.e(TAG, e.getMessage(), e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int registerIDM(@NonNull IDMClientCallback iDMClientCallback) {
        Objects.requireNonNull(iDMClientCallback, "IDMClientCallback is not allowed to be null");
        if (!serviceAvailable()) {
            return -1;
        }
        try {
            this.mIDMCallback = iDMClientCallback;
            IPCParam.RegisterIDMClient.Builder builderNewBuilder = IPCParam.RegisterIDMClient.newBuilder();
            builderNewBuilder.setSdkVersion(2012126);
            return getIMiConnect().registerIDMClient(getClientId(), builderNewBuilder.build().toByteArray(), this.mInnerCallback).equals(getClientId()) ? 0 : -1;
        } catch (RemoteException e) {
            LogUtil.e(TAG, e.toString(), e);
            return -1;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void rejectConnection(@NonNull String str) {
        rejectConnection(str, 0);
    }

    public <T> CallFuture<T> request(IDMService.Action<T> action) {
        IDMServiceProto.IDMResponse from;
        int code;
        LogUtil.v(TAG, "Id[" + getClientId() + "]: request:  action[" + action.getClass() + "] action aid[" + action.getAid() + "]", new Object[0]);
        IDMServiceProto.IDMRequest iDMRequestBuild = IDMServiceProto.IDMRequest.newBuilder().setServiceId(action.getServiceId()).setAid(action.getAid()).setRequestId(getNextRequestId()).setClientId(getClientId()).setRequest(ByteString.copyFrom(action.toBytes())).build();
        String requestId = iDMRequestBuild.getRequestId();
        RmiCall<?> rmiCall = new RmiCall<>(action, iDMRequestBuild);
        synchronized (this.mRmiCalls) {
            this.mRmiCalls.put(requestId, rmiCall);
        }
        byte[] bArrDoRequest = doRequest(iDMRequestBuild);
        if (bArrDoRequest == null) {
            LogUtil.e(TAG, androidx.appcompat.widget.a.e(this, new StringBuilder("Id["), "]: request: Response bytes null when do request"), new Object[0]);
            code = ResponseCode.RequestCode.ERR_RESPONSE_NULL.getCode();
        } else {
            try {
                from = IDMServiceProto.IDMResponse.parseFrom(bArrDoRequest);
            } catch (InvalidProtocolBufferException e) {
                LogUtil.e(TAG, e.getMessage(), e);
                from = null;
            }
            if (from == null) {
                LogUtil.e(TAG, "Response parse error when do request", new Object[0]);
                code = ResponseCode.RequestCode.ERR_RESPONSE_PARSE.getCode();
            } else {
                code = from.getCode();
            }
        }
        if (code < 0) {
            LogUtil.e(TAG, C0644w3.i("Error when do request responseCode = ", code), new Object[0]);
            rmiCall.future.setFailed(new RequestException(ResponseCode.RequestCode.fromCode(code)));
        }
        clearRequestCallCache();
        return (CallFuture<T>) rmiCall.future;
    }

    public CallFuture<byte[]> sendBlock(@NonNull final String str, @NonNull byte[] bArr) {
        if (str == null || bArr == null) {
            return CallFuture.failed(ResponseCode.SendBlockCode.SEND_BLOCK_ERR_PARAM_ILLEGAL.createException());
        }
        LogUtil.v(TAG, C0542c0.k(N.i("sendBlock:  serviceId[", str, "] data.len["), "]", bArr.length), new Object[0]);
        if (!serviceAvailable()) {
            return CallFuture.failed(ResponseCode.MiConnectCode.MI_CONNECT_DISCONNECTED.createException());
        }
        if (getServiceApiVersion() < 14) {
            return CallFuture.failed(ResponseCode.MiConnectCode.MI_CONNECT_ERR_VERSION_TOO_LOW.createException());
        }
        if (this.sendBlockMemoryUsage.get() > 100000000) {
            return CallFuture.failed(ResponseCode.SendBlockCode.SEND_BLOCK_ERR_MEM_EXCEED.createException());
        }
        Connection connection = getConnection(getClientId(), str);
        if (connection == null) {
            LogUtil.v(TAG, Q.e("sendBlock: connection not found for serviceId[", str, "]"), new Object[0]);
            return CallFuture.failed(ResponseCode.ConnectCode.CONN_STAT_DISCONNECT.createException());
        }
        CallFuture<byte[]> callFuture = new CallFuture<>();
        SendBlockTask sendBlockTask = new SendBlockTask(bArr, connection, new lf.r() { // from class: com.xiaomi.idm.api.a
            @Override // lf.r
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return this.f18699a.lambda$sendBlock$0(str, (SendBlockTask) obj, (byte[]) obj2, (String) obj3, (IPCParam.BlockFragment) obj4);
            }
        });
        sendBlockTask.setCallBack(new AnonymousClass1(sendBlockTask, Looper.myLooper(), callFuture));
        this.sendBlockTasks.addFirst(sendBlockTask);
        tryStartASendBlockTask();
        return callFuture;
    }

    public int setEventCallback(IDMService.Event<?> event, boolean z4) {
        return z4 ? subscribeEvent(event) : unsubscribeEvent(event);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void startDiscovery(@NonNull ServiceFilter serviceFilter, int i10) {
        Objects.requireNonNull(serviceFilter, "service filter is not allowed to be null here");
        startDiscovery(new SDParamBuilder(serviceFilter).discType(i10));
    }

    public void stopDiscovery() {
        LogUtil.v(TAG, androidx.appcompat.widget.a.e(this, new StringBuilder("Id["), "]: stopDiscovery"), new Object[0]);
        if (!serviceAvailable()) {
            LogUtil.e(TAG, androidx.appcompat.widget.a.e(this, new StringBuilder("Id["), "]: stopDiscovery: mi_connect_service current unavailable"), new Object[0]);
            return;
        }
        try {
            getIMiConnect().stopDiscoveryIDM(getClientId(), null);
            this.mServiceMap.clear();
        } catch (RemoteException e) {
            LogUtil.e(TAG, e.toString(), e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void acceptConnection(@NonNull String str, int i10) {
        StringBuilder sb2 = new StringBuilder("Id[");
        sb2.append(getClientId());
        sb2.append("]: acceptConnection:  serviceId[");
        sb2.append(str);
        sb2.append("] connLevel[");
        LogUtil.v(TAG, C0542c0.k(sb2, "]", i10), new Object[0]);
        try {
            getIMiConnect().clientAcceptConnection(getClientId(), IPCParam.ClientAcceptConnection.newBuilder().setServiceId(str).setConnLevel(i10).build().toByteArray());
        } catch (RemoteException e) {
            LogUtil.e(TAG, e.getMessage(), e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void disconnectService(@NonNull String str, int i10) {
        Objects.requireNonNull(str, "serviceId is not allowed to be null here");
        StringBuilder sb2 = new StringBuilder("Id[");
        sb2.append(getClientId());
        sb2.append("]: disconnectService:  serviceId[");
        sb2.append(str);
        sb2.append("] connLevel[");
        LogUtil.v(TAG, C0542c0.k(sb2, "]", i10), new Object[0]);
        try {
            getIMiConnect().disconnectService(getClientId(), IPCParam.DisconnectService.newBuilder().setServiceId(str).setConnLevel(i10).build().toByteArray());
        } catch (RemoteException e) {
            LogUtil.e(TAG, e.getMessage(), e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void rejectConnection(@NonNull String str, int i10) {
        StringBuilder sb2 = new StringBuilder("Id[");
        sb2.append(getClientId());
        sb2.append("]: rejectConnection:  serviceId[");
        sb2.append(str);
        sb2.append("] connLevel[");
        LogUtil.v(TAG, C0542c0.k(sb2, "]", i10), new Object[0]);
        try {
            getIMiConnect().clientRejectConnection(getClientId(), IPCParam.ClientRejectConnection.newBuilder().setServiceId(str).setConnLevel(i10).build().toByteArray());
        } catch (RemoteException e) {
            LogUtil.e(TAG, e.getMessage(), e);
        }
    }

    public IDMService connectService(@NonNull CSParamBuilder cSParamBuilder) {
        Objects.requireNonNull(cSParamBuilder, "ConnectServiceParamBuilder is not allowed to be null here");
        LogUtil.v(TAG, "Id[" + getClientId() + "]: connectService:  connParamBuilder[" + cSParamBuilder + "]", new Object[0]);
        if (cSParamBuilder.serviceSecurityType == 2 && getServiceApiVersion() < 14) {
            LogUtil.e(TAG, "MiConnect Version too low to offline verify account, version=" + getServiceApiVersion(), new Object[0]);
            EndPoint endPointBuildFromProto = EndPoint.buildFromProto(cSParamBuilder.serviceProto.getEndpoint());
            ConnParam connParam = new ConnParam();
            connParam.setConnLevel(cSParamBuilder.connLevel);
            connParam.setIdHash(endPointBuildFromProto.getIdhash());
            connParam.setLinkRole(ConnParam.LinkRole.MC_LINK_ROLE_NONE);
            connParam.setPrivateData(cSParamBuilder.privateData);
            callOnServiceConnectStatus(ResponseCode.ConnectCode.CONN_STAT_ERR_NOT_SUPPORT_OFFLINE_ACCOUNT.getCode(), cSParamBuilder.serviceProto.getServiceId(), endPointBuildFromProto, connParam);
        } else {
            try {
                getIMiConnect().connectService(getClientId(), IPCParam.ConnectService.newBuilder().setIdmService(cSParamBuilder.serviceProto).setCommType(cSParamBuilder.commType).setCommDataType(cSParamBuilder.commDataType).setConnLevel(cSParamBuilder.connLevel).setVerifySameAccount(cSParamBuilder.verifySameAccount).setServiceSecurityType(cSParamBuilder.serviceSecurityType).setPrivateData(ByteString.copyFrom(cSParamBuilder.privateData)).setLinkRole(cSParamBuilder.linkRole).addAllRpcChannel(cSParamBuilder.rpcChannels).build().toByteArray());
            } catch (RemoteException e) {
                LogUtil.e(TAG, e.getMessage(), e);
            }
        }
        IDMService iDMService = this.mServiceMap.get(cSParamBuilder.serviceProto.getServiceId());
        return iDMService != null ? iDMService : this.mServiceFactory.createIdmService(this, cSParamBuilder.serviceProto);
    }

    public void startDiscovery(@NonNull ServiceFilter serviceFilter) {
        Objects.requireNonNull(serviceFilter, "service filter is not allowed to be null here");
        startDiscovery(new SDParamBuilder(serviceFilter));
    }

    public void startDiscovery(@NonNull SDParamBuilder sDParamBuilder) {
        Objects.requireNonNull(sDParamBuilder, "StartDiscoveryParamBuilder is not allowed to be null here");
        LogUtil.v(TAG, "Id[" + getClientId() + "]: startDiscovery:  paramBuilder[" + sDParamBuilder + "]", new Object[0]);
        if (!serviceAvailable()) {
            LogUtil.e(TAG, androidx.appcompat.widget.a.e(this, new StringBuilder("Id["), "]: startDiscovery: mi_connect_service current unavailable"), new Object[0]);
            return;
        }
        if (sDParamBuilder.serviceSecurityType == 2 && getServiceApiVersion() < 14) {
            LogUtil.e(TAG, "MiConnect Version too low to offline verify account, version=" + getServiceApiVersion(), new Object[0]);
            this.mIDMCallback.onDiscoveryResult(ResponseCode.DiscoveryCode.DISC_ERR_NOT_SUPPORT_OFFLINE_ACCOUNT.getCode());
            return;
        }
        this.mServiceMap.clear();
        try {
            getIMiConnect().startDiscoveryIDM(getClientId(), IPCParam.StartDiscovery.newBuilder().addAllServiceTypes(sDParamBuilder.serviceFilter.types).addAllServiceUuids(sDParamBuilder.serviceFilter.uuids).setDiscType(sDParamBuilder.discType).setServiceSecurityType(sDParamBuilder.serviceSecurityType).build().toByteArray());
        } catch (RemoteException e) {
            LogUtil.e(TAG, e.toString(), e);
        }
    }

    public static final class CSParamBuilder {
        int commDataType;
        int commType;
        int connLevel;
        int linkRole;
        byte[] privateData;
        List<Integer> rpcChannels;
        IDMServiceProto.IDMService serviceProto;
        int serviceSecurityType;
        boolean verifySameAccount;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private CSParamBuilder() {
            this.commType = 8;
            this.commDataType = 4;
            this.connLevel = 0;
            this.verifySameAccount = false;
            this.serviceSecurityType = 0;
            this.privateData = new byte[0];
            this.rpcChannels = new ArrayList();
        }

        public CSParamBuilder addRpcChannel(int... iArr) {
            for (int i10 : iArr) {
                this.rpcChannels.add(Integer.valueOf(i10));
            }
            return this;
        }

        public CSParamBuilder clearRpcChannel() {
            this.rpcChannels.clear();
            return this;
        }

        public CSParamBuilder commDataType(int i10) {
            this.commDataType = i10;
            return this;
        }

        public CSParamBuilder commType(int i10) {
            this.commType = i10;
            return this;
        }

        public CSParamBuilder connLevel(int i10) {
            this.connLevel = i10;
            return this;
        }

        public CSParamBuilder linkRole(int i10) {
            this.linkRole = i10;
            return this;
        }

        public CSParamBuilder privateData(@NonNull byte[] bArr) {
            this.privateData = bArr;
            return this;
        }

        public CSParamBuilder serviceSecurityType(int i10) {
            this.verifySameAccount = i10 != 0;
            this.serviceSecurityType = i10;
            return this;
        }

        @Deprecated
        public CSParamBuilder verifySameAccount(boolean z4) {
            this.verifySameAccount = z4;
            return this;
        }

        public CSParamBuilder(@NonNull IDMServiceProto.IDMService iDMService) {
            this();
            this.serviceProto = iDMService;
        }
    }

    public IDMClient(@NonNull Context context, @NonNull String str, @NonNull IIDMServiceFactory iIDMServiceFactory, @NonNull IDMProcessCallback iDMProcessCallback, @NonNull Looper looper) {
        super(context.getApplicationContext(), str, iDMProcessCallback, looper);
        this.mInnerCallback = new AnonymousClass2();
        this.mServiceFactory = iIDMServiceFactory;
        this.mRmiCalls = new ConcurrentHashMap<>();
        this.mSubsEventCalls = new ConcurrentHashMap<>();
        this.mEvents = new ConcurrentHashMap<>();
        this.mServiceMap = new ConcurrentHashMap<>();
    }

    @Deprecated
    public int registerIDM(@NonNull IDMClientCallback iDMClientCallback, IdentifyParam identifyParam) {
        Objects.requireNonNull(iDMClientCallback, "IDMClientCallback is not allowed to be null");
        LogUtil.v(TAG, "Id[" + getClientId() + "]: registerIDM:  clientCallback[" + iDMClientCallback + "] identifyParam[" + identifyParam + "]", new Object[0]);
        if (!serviceAvailable()) {
            return -1;
        }
        try {
            this.mIDMCallback = iDMClientCallback;
            IPCParam.RegisterIDMClient.Builder builderNewBuilder = IPCParam.RegisterIDMClient.newBuilder();
            builderNewBuilder.setSdkVersion(2012126);
            if (identifyParam != null) {
                builderNewBuilder.setIdentify(identifyParam.toProto());
            }
            return getIMiConnect().registerIDMClient(getClientId(), builderNewBuilder.build().toByteArray(), this.mInnerCallback).equals(getClientId()) ? 0 : -1;
        } catch (RemoteException e) {
            LogUtil.e(TAG, e.toString(), e);
            return -1;
        }
    }
}
