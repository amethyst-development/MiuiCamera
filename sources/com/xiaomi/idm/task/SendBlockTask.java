package com.xiaomi.idm.task;

import A.C0542c0;
import A.N;
import A.Q;
import A3.C0671c2;
import Jg.i;
import We.s;
import Zi.b;
import Zi.c;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.idm.compat.proto.IPCParam;
import com.xiaomi.idm.constant.ResponseCode;
import com.xiaomi.idm.exception.IDMException;
import com.xiaomi.idm.internal.Connection;
import com.xiaomi.idm.task.CallFuture;
import com.xiaomi.idm.util.LogUtil;
import com.xiaomi.onetrack.api.al;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import lf.r;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000 >2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001>B?\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012$\u0010\n\u001a \u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u000eJ\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!R2\u0010\n\u001a \u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\"R\u0017\u0010$\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010+\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010%R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00101Rl\u00105\u001aZ\u0012\f\u0012\n 4*\u0004\u0018\u00010\u00070\u0007\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020/ 4*\n\u0012\u0004\u0012\u00020/\u0018\u00010\u00010\u0001 4*,\u0012\f\u0012\n 4*\u0004\u0018\u00010\u00070\u0007\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020/ 4*\n\u0012\u0004\u0012\u00020/\u0018\u00010\u00010\u0001\u0018\u000103038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00108\u001a\u00020#8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u0010'R\u0014\u0010:\u001a\u00020#8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b9\u0010'R\u0014\u0010=\u001a\u00020(8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006?"}, d2 = {"Lcom/xiaomi/idm/task/SendBlockTask;", "Lcom/xiaomi/idm/task/CallFuture;", "", "data", "Lcom/xiaomi/idm/internal/Connection;", "connection", "Lkotlin/Function4;", "", "Lcom/xiaomi/idm/compat/proto/IPCParam$BlockFragment;", "LWe/s;", "dispatcher", "<init>", "([BLcom/xiaomi/idm/internal/Connection;Llf/r;)V", "recordTimeConsumed", "()V", TtmlNode.START, "taskId", "setDoneSubTask", "(Ljava/lang/String;)V", "Lcom/xiaomi/idm/exception/IDMException;", "e", "setFailedSubTask", "(Ljava/lang/String;Lcom/xiaomi/idm/exception/IDMException;)V", "tryArrangeNextTask", al.f19772K, "setDone", "([B)Lcom/xiaomi/idm/task/CallFuture;", "", "setFailed", "(Ljava/lang/Throwable;)Lcom/xiaomi/idm/task/CallFuture;", "[B", "getData", "()[B", "Lcom/xiaomi/idm/internal/Connection;", "Llf/r;", "", "blockId", "I", "getBlockId", "()I", "", "initTime", "J", "offset", "Ljava/util/concurrent/atomic/AtomicInteger;", "sentPackets", "Ljava/util/concurrent/atomic/AtomicInteger;", "", "started", "Z", "complete", "LZi/c;", "kotlin.jvm.PlatformType", "taskMap", "LZi/c;", "getSizePerPacket", "sizePerPacket", "getMaxParallelTaskNumber", "maxParallelTaskNumber", "getTimeout", "()J", "timeout", "Companion", "IDMSdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SendBlockTask extends CallFuture<byte[]> {
    private static final String TAG = "BlockTask";
    private final int blockId;
    private volatile boolean complete;
    private final Connection connection;
    private final byte[] data;
    private final r<SendBlockTask, byte[], String, IPCParam.BlockFragment, s> dispatcher;
    private final long initTime;
    private int offset;
    private AtomicInteger sentPackets;
    private volatile boolean started;
    private final c<String, CallFuture<Boolean>> taskMap;
    private static final AtomicInteger BLOCK_ID = new AtomicInteger(1000);

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: lf.r<? super com.xiaomi.idm.task.SendBlockTask, ? super byte[], ? super java.lang.String, ? super com.xiaomi.idm.compat.proto.IPCParam$BlockFragment, We.s> */
    /* JADX WARN: Multi-variable type inference failed */
    public SendBlockTask(byte[] data, Connection connection, r<? super SendBlockTask, ? super byte[], ? super String, ? super IPCParam.BlockFragment, s> dispatcher) {
        l.f(data, "data");
        l.f(connection, "connection");
        l.f(dispatcher, "dispatcher");
        this.data = data;
        this.connection = connection;
        this.dispatcher = dispatcher;
        this.blockId = BLOCK_ID.incrementAndGet();
        this.initTime = System.currentTimeMillis();
        this.sentPackets = new AtomicInteger();
        c.e<Object, Object> eVarA = c.a();
        long timeout = getTimeout();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        eVarA.d = timeout;
        C0671c2.s(timeUnit, "timeUnit");
        eVarA.f10652c = timeUnit;
        eVarA.f10651a = b.b;
        eVarA.a(new a());
        this.taskMap = new c<>(eVarA);
    }

    private final int getMaxParallelTaskNumber() {
        return this.connection.getSendBlockMaxParallelTaskNumber();
    }

    private final int getSizePerPacket() {
        return this.connection.getSendBlockSizePerPacket();
    }

    private final long getTimeout() {
        return this.connection.getSendBlockTimeout();
    }

    private final void recordTimeConsumed() {
        StringBuilder sb2 = new StringBuilder("recordTimeConsumed: blockId=");
        sb2.append(this.blockId);
        sb2.append(" timeConsumed=");
        LogUtil.v(TAG, Q.d(System.currentTimeMillis(), this.initTime, sb2), new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: taskMap$lambda-0, reason: not valid java name */
    public static final void m45taskMap$lambda0(String noName_0, CallFuture value) {
        l.f(noName_0, "$noName_0");
        l.f(value, "value");
        value.setFailed(ResponseCode.SendBlockCode.SEND_BLOCK_ERR_TIMEOUT.createException());
    }

    public final int getBlockId() {
        return this.blockId;
    }

    public final byte[] getData() {
        return this.data;
    }

    public final void setDoneSubTask(String taskId) {
        l.f(taskId, "taskId");
        CallFuture<Boolean> callFutureRemove = this.taskMap.remove(taskId);
        if (callFutureRemove != null) {
            callFutureRemove.setDone(Boolean.TRUE);
        } else {
            StringBuilder sbI = N.i("setDone: could not find the task=", taskId, " in block=");
            sbI.append(this.blockId);
            LogUtil.w(TAG, sbI.toString(), new Object[0]);
        }
        int i10 = this.sentPackets.get();
        byte[] bArr = this.data;
        if (i10 == bArr.length) {
            setDone(bArr);
        } else {
            tryArrangeNextTask();
        }
    }

    @Override // com.xiaomi.idm.task.CallFuture
    public CallFuture<byte[]> setFailed(Throwable e) {
        l.f(e, "e");
        if (!this.complete) {
            StringBuilder sb2 = new StringBuilder("sendBlock failed:\tblockId=");
            sb2.append(this.blockId);
            sb2.append(" \tdata(size)=");
            sb2.append(getSizePerPacket());
            sb2.append("\tsent=");
            sb2.append(this.sentPackets);
            sb2.append("\ttotal=");
            LogUtil.v(TAG, C0542c0.k(sb2, " message=e.message", this.data.length), new Object[0]);
            recordTimeConsumed();
        }
        this.complete = true;
        CallFuture<byte[]> failed = super.setFailed(e);
        l.e(failed, "super.setFailed(e)");
        return failed;
    }

    public final void setFailedSubTask(String taskId, IDMException e) {
        l.f(taskId, "taskId");
        l.f(e, "e");
        CallFuture<Boolean> callFutureRemove = this.taskMap.remove(taskId);
        if (callFutureRemove != null) {
            callFutureRemove.setFailed(e);
            return;
        }
        StringBuilder sbI = N.i("setFailed: could not find the task=", taskId, " in block=");
        sbI.append(this.blockId);
        LogUtil.w(TAG, sbI.toString(), new Object[0]);
    }

    public final void start() {
        if (this.started) {
            return;
        }
        this.started = true;
        LogUtil.v(TAG, "run: \tblockId=" + this.blockId + "\tdata(len)=" + this.data.length, new Object[0]);
        tryArrangeNextTask();
    }

    public final synchronized void tryArrangeNextTask() {
        if (this.taskMap.size() >= getMaxParallelTaskNumber()) {
            return;
        }
        if (this.offset > this.data.length) {
            return;
        }
        final int sizePerPacket = getSizePerPacket();
        byte[] bArr = this.data;
        int length = bArr.length;
        int i10 = this.offset;
        int i11 = length - i10;
        if (sizePerPacket > i11) {
            sizePerPacket = i11;
        }
        byte[] bArrG = i.g(bArr, i10, i10 + sizePerPacket);
        CallFuture<Boolean> callFuture = new CallFuture<>();
        String strValueOf = String.valueOf(this.offset);
        callFuture.setCallBack(new CallFuture.Callback<Boolean>() { // from class: com.xiaomi.idm.task.SendBlockTask.tryArrangeNextTask.1
            @Override // com.xiaomi.idm.task.CallFuture.Callback
            public void onFailed(CallFuture<Boolean> callFuture2, Throwable exception) {
                l.f(callFuture2, "callFuture");
                l.f(exception, "exception");
                SendBlockTask.this.setFailed(exception);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.xiaomi.idm.task.CallFuture, java.lang.Object] */
            @Override // com.xiaomi.idm.task.CallFuture.Callback
            public /* bridge */ /* synthetic */ void onResponse(CallFuture<Boolean> callFuture2, Boolean bool) {
                onResponse(callFuture2, bool.booleanValue());
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public void onResponse(CallFuture<Boolean> callFuture2, boolean response) {
                l.f(callFuture2, "callFuture");
                SendBlockTask.this.sentPackets.addAndGet(sizePerPacket);
            }
        });
        c<String, CallFuture<Boolean>> taskMap = this.taskMap;
        l.e(taskMap, "taskMap");
        taskMap.put(strValueOf, callFuture);
        IPCParam.BlockFragment.Builder builderNewBuilder = IPCParam.BlockFragment.newBuilder();
        builderNewBuilder.setBlockId(getBlockId());
        builderNewBuilder.setBlockSize(getData().length);
        builderNewBuilder.setFragmentOffset(this.offset);
        builderNewBuilder.setFragmentSize(sizePerPacket);
        r<SendBlockTask, byte[], String, IPCParam.BlockFragment, s> rVar = this.dispatcher;
        IPCParam.BlockFragment blockFragmentBuild = builderNewBuilder.build();
        l.e(blockFragmentBuild, "build()");
        rVar.invoke(this, bArrG, strValueOf, blockFragmentBuild);
        this.offset += getSizePerPacket();
        tryArrangeNextTask();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: setDone(Ljava/lang/Object;)Lcom/xiaomi/idm/task/CallFuture; */
    @Override // com.xiaomi.idm.task.CallFuture
    public CallFuture<byte[]> setDone(byte[] response) {
        l.f(response, "response");
        if (!this.complete) {
            StringBuilder sb2 = new StringBuilder("sendBlock success:\tblockId=");
            sb2.append(this.blockId);
            sb2.append(" \tdata(size)=");
            sb2.append(getSizePerPacket());
            sb2.append("\tsent=");
            sb2.append(this.sentPackets);
            sb2.append("\ttotal=");
            LogUtil.v(TAG, C0542c0.k(sb2, " message=e.message", this.data.length), new Object[0]);
            recordTimeConsumed();
        }
        this.complete = true;
        CallFuture<byte[]> done = super.setDone(response);
        l.e(done, "super.setDone(response)");
        return done;
    }
}
