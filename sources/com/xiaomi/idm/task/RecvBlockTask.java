package com.xiaomi.idm.task;

import A.Q;
import We.s;
import com.xiaomi.idm.constant.ResponseCode;
import com.xiaomi.idm.util.LogUtil;
import com.xiaomi.idm.util.ResettableTimerTask;
import com.xiaomi.onetrack.api.al;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u000f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\"\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u0019¨\u0006$"}, d2 = {"Lcom/xiaomi/idm/task/RecvBlockTask;", "Lcom/xiaomi/idm/task/CallFuture;", "", "", "hostId", "", "blockId", "len", "<init>", "(Ljava/lang/String;II)V", "LWe/s;", "recordTimeConsumed", "()V", "offset", "fragment", "receive", "(II[B)V", al.f19772K, "setDone", "([B)Lcom/xiaomi/idm/task/CallFuture;", "", "e", "setFailed", "(Ljava/lang/Throwable;)Lcom/xiaomi/idm/task/CallFuture;", "Ljava/lang/String;", "I", "", "initTime", "J", "data", "[B", "Lcom/xiaomi/idm/util/ResettableTimerTask;", "timeoutTimer", "Lcom/xiaomi/idm/util/ResettableTimerTask;", "received", "Companion", "IDMSdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RecvBlockTask extends CallFuture<byte[]> {
    private static final String TAG = "RecvBlockTask";
    private final int blockId;
    private final byte[] data;
    private final String hostId;
    private final long initTime;
    private int received;
    private final ResettableTimerTask timeoutTimer;

    /* JADX INFO: renamed from: com.xiaomi.idm.task.RecvBlockTask$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "<anonymous>", "()V"}, k = 3, mv = {1, 5, 1})
    public static final class AnonymousClass1 extends Lambda implements InterfaceC2906a<s> {
        public AnonymousClass1() {
            super(0);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public /* bridge */ /* synthetic */ s invoke() {
            invoke2();
            return s.f9920a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Possible override for method lf.a.invoke()Ljava/lang/Object; */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            LogUtil.e(RecvBlockTask.TAG, "time out: hostId=" + RecvBlockTask.this.hostId + " blockId=" + RecvBlockTask.this.blockId + " data.len=" + RecvBlockTask.this.data.length + " received=" + RecvBlockTask.this.received, new Object[0]);
            RecvBlockTask.this.setFailed(ResponseCode.SendBlockCode.SEND_BLOCK_ERR_TIMEOUT.createException());
        }
    }

    public RecvBlockTask(String hostId, int i10, int i11) {
        l.f(hostId, "hostId");
        this.hostId = hostId;
        this.blockId = i10;
        this.initTime = System.currentTimeMillis();
        this.data = new byte[i11];
        this.timeoutTimer = new ResettableTimerTask(new AnonymousClass1());
    }

    private final void recordTimeConsumed() {
        StringBuilder sb2 = new StringBuilder("recordTimeConsumed: hostId=");
        sb2.append(this.hostId);
        sb2.append(" blockId=");
        sb2.append(this.blockId);
        sb2.append(" timeConsumed=");
        LogUtil.v(TAG, Q.d(System.currentTimeMillis(), this.initTime, sb2), new Object[0]);
    }

    public final synchronized void receive(int offset, int len, byte[] fragment) {
        l.f(fragment, "fragment");
        if (fragment.length != len) {
            LogUtil.e(TAG, "receive: blockId[" + this.blockId + "] fragment len validate failed,offset=" + offset + " len=" + len + " real=" + fragment.length, new Object[0]);
            setFailed(ResponseCode.SendBlockCode.SEND_BLOCK_ERR_PARAM_ILLEGAL.createException());
            return;
        }
        int i10 = this.received;
        byte[] bArr = this.data;
        if (i10 > bArr.length) {
            LogUtil.e(TAG, "receive:[" + this.blockId + "] received=" + this.received + " is over total len=" + this.data.length, new Object[0]);
            setFailed(ResponseCode.SendBlockCode.SEND_BLOCK_ERR_PARAM_ILLEGAL.createException());
            return;
        }
        System.arraycopy(fragment, 0, bArr, offset, len);
        int i11 = this.received + len;
        this.received = i11;
        byte[] bArr2 = this.data;
        if (i11 == bArr2.length) {
            setDone(bArr2);
            this.timeoutTimer.cancel();
            return;
        }
        if (i11 > bArr2.length) {
            LogUtil.e(TAG, "receive:[" + this.blockId + "] received=" + this.received + " is over total len=" + this.data.length, new Object[0]);
            setFailed(ResponseCode.SendBlockCode.SEND_BLOCK_ERR_PARAM_ILLEGAL.createException());
        }
        this.timeoutTimer.reschedule();
    }

    @Override // com.xiaomi.idm.task.CallFuture
    public CallFuture<byte[]> setFailed(Throwable e) {
        recordTimeConsumed();
        CallFuture<byte[]> failed = super.setFailed(e);
        l.e(failed, "super.setFailed(e)");
        return failed;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: setDone(Ljava/lang/Object;)Lcom/xiaomi/idm/task/CallFuture; */
    @Override // com.xiaomi.idm.task.CallFuture
    public CallFuture<byte[]> setDone(byte[] response) {
        recordTimeConsumed();
        CallFuture<byte[]> done = super.setDone(response);
        l.e(done, "super.setDone(response)");
        return done;
    }
}
