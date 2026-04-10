package com.xiaomi.idm.api;

import A.RunnableC0532a0;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Pair;
import androidx.annotation.GuardedBy;
import com.xiaomi.idm.constant.ResponseCode;
import com.xiaomi.idm.internal.Connection;
import com.xiaomi.idm.task.RecvBlockTask;
import com.xiaomi.idm.task.SendBlockTask;
import com.xiaomi.idm.util.LogUtil;
import com.xiaomi.mi_connect_service.IMiConnect;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b\u0005\b\u0010\u0018\u0000 ]2\u00020\u0001:\u0001]B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001c\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u000f¢\u0006\u0004\b\u001d\u0010\u0011J\r\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u000f¢\u0006\u0004\b#\u0010\u0011J\u001f\u0010'\u001a\u00020\u000f2\b\u0010$\u001a\u0004\u0018\u00010\b2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u000fH\u0014¢\u0006\u0004\b)\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010*R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b,\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010.R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010/R\u0018\u00101\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R$\u00104\u001a\u00020\u00182\u0006\u00103\u001a\u00020\u00188\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u000209088\u0004X\u0085\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010=\u001a\u00020<8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\b=\u0010>R,\u0010A\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040@0?8\u0004X\u0085\u0004¢\u0006\u0006\n\u0004\bA\u0010BR \u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020C0?8\u0004X\u0085\u0004¢\u0006\u0006\n\u0004\bD\u0010BR \u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00150?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010BR\u0014\u0010G\u001a\u00020F8\u0004X\u0085\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010J\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010M\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010O\u001a\u00020\u001e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010R\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010V\u001a\u0002008DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bT\u0010UR\u0014\u0010X\u001a\u00020\u00048DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bW\u0010-R\u0016\u0010\\\u001a\u0004\u0018\u00010Y8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[¨\u0006^"}, d2 = {"Lcom/xiaomi/idm/api/IDMBase;", "", "Landroid/content/Context;", "context", "", "clientId", "Lcom/xiaomi/idm/api/IDMProcessCallback;", "processCallback", "Landroid/os/Looper;", "callbackLooper", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/xiaomi/idm/api/IDMProcessCallback;Landroid/os/Looper;)V", "serviceId", "connectionId", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "LWe/s;", "unbindService", "()V", "Landroid/content/Intent;", "createMiConnectIntent", "()Landroid/content/Intent;", "Lcom/xiaomi/idm/internal/Connection;", "getConnection", "(Ljava/lang/String;Ljava/lang/String;)Lcom/xiaomi/idm/internal/Connection;", "", "connLevel", "addConnection", "(Ljava/lang/String;Ljava/lang/String;I)V", "removeConnection", "init", "", "serviceAvailable", "()Z", "tryStartASendBlockTask", "()Ljava/lang/Boolean;", "destroy", "looper", "Ljava/lang/Runnable;", "runnable", "tryDoOnLooper", "(Landroid/os/Looper;Ljava/lang/Runnable;)V", "doDestroy", "Landroid/content/Context;", "Ljava/lang/String;", "getClientId", "()Ljava/lang/String;", "Lcom/xiaomi/idm/api/IDMProcessCallback;", "Landroid/os/Looper;", "Lcom/xiaomi/mi_connect_service/IMiConnect;", "_iMiConnect", "Lcom/xiaomi/mi_connect_service/IMiConnect;", "<set-?>", "serviceApiVersion", "I", "getServiceApiVersion", "()I", "Ljava/util/concurrent/ConcurrentLinkedDeque;", "Lcom/xiaomi/idm/task/SendBlockTask;", "sendBlockTasks", "Ljava/util/concurrent/ConcurrentLinkedDeque;", "Ljava/util/concurrent/atomic/AtomicInteger;", "sendBlockMemoryUsage", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/ConcurrentHashMap;", "Landroid/util/Pair;", "seqBlockMap", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/xiaomi/idm/task/RecvBlockTask;", "recvBlockTasks", "connectionMap", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "Landroid/os/HandlerThread;", "handlerThread", "Landroid/os/HandlerThread;", "Ljava/util/concurrent/atomic/AtomicLong;", "atomicLong", "Ljava/util/concurrent/atomic/AtomicLong;", "mShouldUnbind", "Z", "Landroid/content/ServiceConnection;", "mConnection", "Landroid/content/ServiceConnection;", "getIMiConnect", "()Lcom/xiaomi/mi_connect_service/IMiConnect;", "iMiConnect", "getNextRequestId", "nextRequestId", "", "getIdHash", "()[B", "idHash", "Companion", "IDMSdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class IDMBase {
    protected static final int MAX_SEND_BLOCK_MEMORY = 100000000;
    protected static final int MIN_AIDL_VERSION_SUPPORT_FIXED_SERVICE_ID = 10;
    protected static final int MIN_AIDL_VERSION_SUPPORT_OFFLINE_ACCOUNT = 14;
    protected static final int MIN_AIDL_VERSION_SUPPORT_OUT_OF_BAND_INFO = 11;
    protected static final int MIN_AIDL_VERSION_SUPPORT_REI_EVENT = 9;
    protected static final int MIN_AIDL_VERSION_SUPPORT_SEND_BLOCK = 14;
    protected static final int MIN_AIDL_VERSION_SUPPORT_UPDATE_SERVICE = 14;
    private static final int REQUIRED_MIN_VERSION = 6;
    private static final String TAG = "IDMBase";
    private IMiConnect _iMiConnect;
    private final AtomicLong atomicLong;
    private Looper callbackLooper;
    private final String clientId;
    private final ConcurrentHashMap<String, Connection> connectionMap;
    private final Context context;
    protected final Handler handler;
    private HandlerThread handlerThread;
    private final ServiceConnection mConnection;

    @GuardedBy("this")
    private boolean mShouldUnbind;
    private final IDMProcessCallback processCallback;
    protected final ConcurrentHashMap<String, RecvBlockTask> recvBlockTasks;
    protected AtomicInteger sendBlockMemoryUsage;
    protected final ConcurrentLinkedDeque<SendBlockTask> sendBlockTasks;
    protected final ConcurrentHashMap<String, Pair<String, String>> seqBlockMap;
    private int serviceApiVersion;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IDMBase(Context context, String clientId, IDMProcessCallback processCallback) {
        this(context, clientId, processCallback, null, 8, null);
        kotlin.jvm.internal.l.f(context, "context");
        kotlin.jvm.internal.l.f(clientId, "clientId");
        kotlin.jvm.internal.l.f(processCallback, "processCallback");
    }

    private final String connectionId(String clientId, String serviceId) {
        return "<" + clientId + ">+<" + serviceId + '>';
    }

    private final Intent createMiConnectIntent() {
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.mi_connect_service.MiConnectService");
        intent.setComponent(new ComponentName("com.xiaomi.mi_connect_service", "com.xiaomi.mi_connect_service.MiConnectService"));
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-9$lambda-8, reason: not valid java name */
    public static final void m38init$lambda9$lambda8(IDMBase this$0) {
        kotlin.jvm.internal.l.f(this$0, "this$0");
        this$0.processCallback.onProcessConnectionError(ResponseCode.MiConnectCode.MI_CONNECT_ERR_NOT_FOUND);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tryStartASendBlockTask$lambda-14$lambda-13, reason: not valid java name */
    public static final void m39tryStartASendBlockTask$lambda14$lambda13(SendBlockTask this_run) {
        kotlin.jvm.internal.l.f(this_run, "$this_run");
        this_run.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void unbindService() {
        Object objA;
        synchronized (this) {
            try {
                this._iMiConnect = null;
                if (this.mShouldUnbind) {
                    try {
                        this.context.unbindService(this.mConnection);
                        objA = We.s.f9920a;
                    } catch (Throwable th2) {
                        objA = We.l.a(th2);
                    }
                    Throwable thA = We.k.a(objA);
                    if (thA != null) {
                        LogUtil.e(TAG, kotlin.jvm.internal.l.k(thA.getMessage(), "unbindService error: "), new Object[0]);
                    }
                    this.mShouldUnbind = false;
                }
                We.s sVar = We.s.f9920a;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void addConnection(String clientId, String serviceId, int connLevel) {
        Connection connectionPutIfAbsent;
        kotlin.jvm.internal.l.f(clientId, "clientId");
        kotlin.jvm.internal.l.f(serviceId, "serviceId");
        String strConnectionId = connectionId(clientId, serviceId);
        ConcurrentHashMap<String, Connection> concurrentHashMap = this.connectionMap;
        Connection connection = concurrentHashMap.get(strConnectionId);
        if (connection == null && (connectionPutIfAbsent = concurrentHashMap.putIfAbsent(strConnectionId, (connection = new Connection(strConnectionId)))) != null) {
            connection = connectionPutIfAbsent;
        }
        Connection connection2 = connection;
        if (connLevel == 0) {
            connection2.setAutoChannelConnected(true);
            return;
        }
        if (connLevel == 1) {
            connection2.setBasicChannelConnected(true);
            return;
        }
        if (connLevel == 2) {
            connection2.setAdvanceChannelConnected(true);
        } else if (connLevel != 3) {
            LogUtil.w(TAG, K2.j.g(connLevel, "addConnection: connectLevel=", " not recognized"), new Object[0]);
        } else {
            connection2.setAdvancedDirectChannelConnected(true);
        }
    }

    public final synchronized void destroy() {
        try {
            LogUtil.v(TAG, "destroy: [" + this.clientId + ']', new Object[0]);
            doDestroy();
            this.handler.removeCallbacksAndMessages(null);
            HandlerThread handlerThread = this.handlerThread;
            if (handlerThread != null && handlerThread.isAlive()) {
                handlerThread.quitSafely();
            }
            unbindService();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void doDestroy() {
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final Connection getConnection(String clientId, String serviceId) {
        kotlin.jvm.internal.l.f(clientId, "clientId");
        kotlin.jvm.internal.l.f(serviceId, "serviceId");
        return this.connectionMap.get(connectionId(clientId, serviceId));
    }

    public final IMiConnect getIMiConnect() {
        IMiConnect iMiConnect = this._iMiConnect;
        if (iMiConnect == null) {
            LogUtil.e(TAG, "IMiConnect null calling", new Object[0]);
            return new IMiConnect.Default();
        }
        kotlin.jvm.internal.l.c(iMiConnect);
        return iMiConnect;
    }

    public byte[] getIdHash() {
        LogUtil.d(TAG, "getIdHash", new Object[0]);
        if (!serviceAvailable()) {
            return null;
        }
        try {
            IMiConnect iMiConnect = this._iMiConnect;
            if (iMiConnect == null) {
                return null;
            }
            return iMiConnect.getIdHash();
        } catch (RemoteException e) {
            LogUtil.e(TAG, e.getMessage(), e);
            return null;
        }
    }

    public final String getNextRequestId() {
        return String.valueOf(this.atomicLong.incrementAndGet());
    }

    public final int getServiceApiVersion() {
        return this.serviceApiVersion;
    }

    public final void init() {
        Object objA;
        synchronized (this) {
            try {
                LogUtil.setDebug((this.context.getApplicationInfo().flags & 2) != 0);
                LogUtil.i(TAG, "IDM SDK VERSION = 2.12.126", new Object[0]);
                Context context = this.context;
                try {
                    Intent intentCreateMiConnectIntent = createMiConnectIntent();
                    context.startService(intentCreateMiConnectIntent);
                    this.mShouldUnbind = context.bindService(intentCreateMiConnectIntent, this.mConnection, 65);
                    objA = We.s.f9920a;
                } catch (Throwable th2) {
                    objA = We.l.a(th2);
                }
                Throwable thA = We.k.a(objA);
                if (thA != null) {
                    LogUtil.e(TAG, thA.getMessage(), thA);
                }
                if (!this.mShouldUnbind) {
                    this.handler.post(new RunnableC0532a0(this, 23));
                }
                We.s sVar = We.s.f9920a;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void removeConnection(String clientId, String serviceId, int connLevel) {
        kotlin.jvm.internal.l.f(clientId, "clientId");
        kotlin.jvm.internal.l.f(serviceId, "serviceId");
        String strConnectionId = connectionId(clientId, serviceId);
        Connection connection = this.connectionMap.get(strConnectionId);
        if (connection == null) {
            connection = null;
        } else {
            if (connLevel == 0) {
                connection.setAutoChannelConnected(false);
            } else if (connLevel == 1) {
                connection.setBasicChannelConnected(false);
            } else if (connLevel == 2) {
                connection.setAdvanceChannelConnected(false);
            } else if (connLevel != 3) {
                LogUtil.w(TAG, K2.j.g(connLevel, "connectLevel=", " not recognized"), new Object[0]);
            } else {
                connection.setAdvancedDirectChannelConnected(false);
            }
            if (!connection.getConnected()) {
                this.connectionMap.remove(strConnectionId);
            }
        }
        if (connection == null) {
            LogUtil.w(TAG, kotlin.jvm.internal.l.k(strConnectionId, "removeConnection: could not found connection="), new Object[0]);
        }
    }

    public final boolean serviceAvailable() {
        IBinder iBinderAsBinder;
        IMiConnect iMiConnect = this._iMiConnect;
        if (iMiConnect == null || (iBinderAsBinder = iMiConnect.asBinder()) == null) {
            return false;
        }
        return iBinderAsBinder.pingBinder();
    }

    public final void tryDoOnLooper(Looper looper, Runnable runnable) {
        kotlin.jvm.internal.l.f(runnable, "runnable");
        if ((looper == null ? null : Boolean.valueOf(new Handler(looper).post(runnable))) == null) {
            runnable.run();
        }
    }

    public final Boolean tryStartASendBlockTask() {
        SendBlockTask sendBlockTaskPeekLast = this.sendBlockTasks.peekLast();
        if (sendBlockTaskPeekLast == null) {
            return null;
        }
        return Boolean.valueOf(this.handler.post(new com.google.android.material.search.k(sendBlockTaskPeekLast, 2)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public IDMBase(Context context, String clientId, IDMProcessCallback processCallback, Looper looper) {
        kotlin.jvm.internal.l.f(context, "context");
        kotlin.jvm.internal.l.f(clientId, "clientId");
        kotlin.jvm.internal.l.f(processCallback, "processCallback");
        this.context = context;
        this.clientId = clientId;
        this.processCallback = processCallback;
        this.callbackLooper = looper;
        this.serviceApiVersion = -1;
        this.sendBlockTasks = new ConcurrentLinkedDeque<SendBlockTask>() { // from class: com.xiaomi.idm.api.IDMBase$sendBlockTasks$1
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public /* bridge */ boolean contains(SendBlockTask sendBlockTask) {
                return super.contains((Object) sendBlockTask);
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public /* bridge */ boolean remove(SendBlockTask sendBlockTask) {
                return super.remove((Object) sendBlockTask);
            }

            @Override // java.util.concurrent.ConcurrentLinkedDeque, java.util.AbstractCollection, java.util.Collection, java.util.Deque
            public final /* bridge */ int size() {
                return getSize();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: addFirst(Ljava/lang/Object;)V */
            @Override // java.util.concurrent.ConcurrentLinkedDeque, java.util.Deque
            public void addFirst(SendBlockTask e) {
                byte[] data;
                super.addFirst(e);
                if (e == null || (data = e.getData()) == null) {
                    return;
                }
                LogUtil.i("IDMBase", kotlin.jvm.internal.l.k(Integer.valueOf(this.this$0.sendBlockMemoryUsage.addAndGet(data.length)), "sendBlock memory usage = "), new Object[0]);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            @Override // java.util.concurrent.ConcurrentLinkedDeque, java.util.AbstractCollection, java.util.Collection, java.util.Deque
            public final /* bridge */ boolean contains(Object obj) {
                if (obj == null ? true : obj instanceof SendBlockTask) {
                    return contains((SendBlockTask) obj);
                }
                return false;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: pollLast()Ljava/lang/Object; */
            @Override // java.util.concurrent.ConcurrentLinkedDeque, java.util.Deque
            public SendBlockTask pollLast() {
                SendBlockTask sendBlockTask = (SendBlockTask) super.pollLast();
                if (sendBlockTask == null) {
                    return null;
                }
                LogUtil.i("IDMBase", kotlin.jvm.internal.l.k(Integer.valueOf(this.this$0.sendBlockMemoryUsage.addAndGet(-sendBlockTask.getData().length)), "sendBlock memory usage = "), new Object[0]);
                return sendBlockTask;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            @Override // java.util.concurrent.ConcurrentLinkedDeque, java.util.AbstractCollection, java.util.Collection, java.util.Deque
            public final /* bridge */ boolean remove(Object obj) {
                if (obj == null ? true : obj instanceof SendBlockTask) {
                    return remove((SendBlockTask) obj);
                }
                return false;
            }
        };
        this.sendBlockMemoryUsage = new AtomicInteger();
        this.seqBlockMap = new ConcurrentHashMap<>();
        this.recvBlockTasks = new ConcurrentHashMap<>();
        this.connectionMap = new ConcurrentHashMap<>();
        this.atomicLong = new AtomicLong(0L);
        if (this.callbackLooper == null) {
            HandlerThread handlerThread = new HandlerThread(kotlin.jvm.internal.l.k("-callback-thread", getClass().getSimpleName()));
            this.handlerThread = handlerThread;
            handlerThread.start();
            HandlerThread handlerThread2 = this.handlerThread;
            kotlin.jvm.internal.l.c(handlerThread2);
            this.callbackLooper = handlerThread2.getLooper();
        }
        Looper looper2 = this.callbackLooper;
        kotlin.jvm.internal.l.c(looper2);
        this.handler = new Handler(looper2);
        this.mConnection = new IDMBase$mConnection$1(this);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0005: CONSTRUCTOR 
      (r1v0 android.content.Context)
      (r2v0 java.lang.String)
      (r3v0 com.xiaomi.idm.api.IDMProcessCallback)
      (wrap:android.os.Looper:?: TERNARY null = ((wrap:int:0x0000: ARITH (r5v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (null android.os.Looper) : (r4v0 android.os.Looper))
     A[MD:(android.content.Context, java.lang.String, com.xiaomi.idm.api.IDMProcessCallback, android.os.Looper):void (m)] (LINE:20) call: com.xiaomi.idm.api.IDMBase.<init>(android.content.Context, java.lang.String, com.xiaomi.idm.api.IDMProcessCallback, android.os.Looper):void type: THIS */
    public /* synthetic */ IDMBase(Context context, String str, IDMProcessCallback iDMProcessCallback, Looper looper, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, iDMProcessCallback, (i10 & 8) != 0 ? null : looper);
    }
}
