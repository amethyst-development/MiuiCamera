package com.faceunity.core.controller.prop;

import Ag.a;
import We.f;
import We.s;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.faceunity.core.bundle.FUBundleManager;
import com.faceunity.core.callback.OnPropCallBack;
import com.faceunity.core.controller.prop.PropQueuePool;
import com.faceunity.core.support.FURenderBridge;
import com.faceunity.core.support.FUSDKController;
import com.faceunity.toolbox.utils.FULogger;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0001FB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0012\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0017\u001a\u00020\u00042\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0013H\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0004¢\u0006\u0004\b\u0018\u0010\nJ\u001d\u0010\u0019\u001a\u00020\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0013H\u0004¢\u0006\u0004\b\u0019\u0010\u0016R\u001a\u0010\u001a\u001a\u00020\r8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020$8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R>\u0010/\u001a\u001e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u000b0,j\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u000b`.8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104Rv\u00107\u001aV\u0012\u0004\u0012\u00020-\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000105j\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0001`60,j*\u0012\u0004\u0012\u00020-\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000105j\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0001`6`.8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b7\u00100\u001a\u0004\b8\u00102\"\u0004\b9\u00104R$\u0010;\u001a\u0004\u0018\u00010:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0016\u0010A\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010D\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006G"}, d2 = {"Lcom/faceunity/core/controller/prop/BasePropController;", "", "<init>", "()V", "LWe/s;", "startBackgroundThread", "releaseThread", "Lcom/faceunity/core/controller/prop/PropQueuePool$QueueItem;", "queue", "applyThreadQueue", "(Lcom/faceunity/core/controller/prop/PropQueuePool$QueueItem;)V", "", "handle", "", "key", "value", "itemSetParam$lib_core_release", "(ILjava/lang/String;Ljava/lang/Object;)V", "itemSetParam", "Lkotlin/Function0;", "unit", "release$lib_core_release", "(Llf/a;)V", "release", "doBackgroundAction", "doGLThreadAction", "TAG", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "Lcom/faceunity/core/support/FURenderBridge;", "mFURenderBridge$delegate", "LWe/f;", "getMFURenderBridge", "()Lcom/faceunity/core/support/FURenderBridge;", "mFURenderBridge", "Lcom/faceunity/core/bundle/FUBundleManager;", "mBundleManager$delegate", "getMBundleManager", "()Lcom/faceunity/core/bundle/FUBundleManager;", "mBundleManager", "Lcom/faceunity/core/controller/prop/PropQueuePool;", "mPropQueuePool", "Lcom/faceunity/core/controller/prop/PropQueuePool;", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "mPropIdMap", "Ljava/util/HashMap;", "getMPropIdMap", "()Ljava/util/HashMap;", "setMPropIdMap", "(Ljava/util/HashMap;)V", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "mPropTypeMap", "getMPropTypeMap", "setMPropTypeMap", "Lcom/faceunity/core/callback/OnPropCallBack;", "mOnPropCallBack", "Lcom/faceunity/core/callback/OnPropCallBack;", "getMOnPropCallBack", "()Lcom/faceunity/core/callback/OnPropCallBack;", "setMOnPropCallBack", "(Lcom/faceunity/core/callback/OnPropCallBack;)V", "controllerThreadId", "J", "Lcom/faceunity/core/controller/prop/BasePropController$ControllerHandler;", "controllerHandler", "Lcom/faceunity/core/controller/prop/BasePropController$ControllerHandler;", "ControllerHandler", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public class BasePropController {
    private ControllerHandler controllerHandler;
    private OnPropCallBack mOnPropCallBack;
    private final String TAG = "KIT_".concat(getClass().getSimpleName());

    /* JADX INFO: renamed from: mFURenderBridge$delegate, reason: from kotlin metadata */
    private final f mFURenderBridge = a.w(BasePropController$mFURenderBridge$2.INSTANCE);

    /* JADX INFO: renamed from: mBundleManager$delegate, reason: from kotlin metadata */
    private final f mBundleManager = a.w(BasePropController$mBundleManager$2.INSTANCE);
    private final PropQueuePool mPropQueuePool = new PropQueuePool();
    private HashMap<Long, Integer> mPropIdMap = new HashMap<>(16);
    private HashMap<Long, LinkedHashMap<String, Object>> mPropTypeMap = new HashMap<>(16);
    private long controllerThreadId = -1;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/faceunity/core/controller/prop/BasePropController$ControllerHandler;", "Landroid/os/Handler;", "Landroid/os/Looper;", "looper", "Lcom/faceunity/core/controller/prop/BasePropController;", "propController", "<init>", "(Landroid/os/Looper;Lcom/faceunity/core/controller/prop/BasePropController;)V", "Landroid/os/Message;", "msg", "LWe/s;", "handleMessage", "(Landroid/os/Message;)V", "Lcom/faceunity/core/controller/prop/BasePropController;", "getPropController", "()Lcom/faceunity/core/controller/prop/BasePropController;", "lib_core_release"}, k = 1, mv = {1, 4, 2})
    public static final class ControllerHandler extends Handler {
        private final BasePropController propController;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ControllerHandler(Looper looper, BasePropController propController) {
            super(looper);
            l.f(looper, "looper");
            l.f(propController, "propController");
            this.propController = propController;
        }

        public final BasePropController getPropController() {
            return this.propController;
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            l.f(msg, "msg");
            super.handleMessage(msg);
            while (true) {
                PropQueuePool.QueueItem queueItemPull = this.propController.mPropQueuePool.pull();
                if (queueItemPull == null) {
                    break;
                }
                OnPropCallBack mOnPropCallBack = this.propController.getMOnPropCallBack();
                if (mOnPropCallBack != null) {
                    mOnPropCallBack.onStart();
                }
                this.propController.applyThreadQueue(queueItemPull);
            }
            OnPropCallBack mOnPropCallBack2 = this.propController.getMOnPropCallBack();
            if (mOnPropCallBack2 != null) {
                mOnPropCallBack2.onSuccess();
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.faceunity.core.controller.prop.BasePropController */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void release$lib_core_release$default(BasePropController basePropController, InterfaceC2906a interfaceC2906a, int i10, Object obj) throws InterruptedException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: release");
        }
        if ((i10 & 1) != 0) {
            interfaceC2906a = null;
        }
        basePropController.release$lib_core_release(interfaceC2906a);
    }

    private final void releaseThread() {
        Looper looper;
        ControllerHandler controllerHandler = this.controllerHandler;
        if (controllerHandler != null) {
            controllerHandler.removeCallbacksAndMessages(null);
        }
        ControllerHandler controllerHandler2 = this.controllerHandler;
        if (controllerHandler2 != null && (looper = controllerHandler2.getLooper()) != null) {
            looper.quitSafely();
        }
        this.controllerHandler = null;
    }

    private final void startBackgroundThread() {
        HandlerThread handlerThread = new HandlerThread("KIT_".concat(getClass().getSimpleName()));
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        l.e(looper, "backgroundThread.looper");
        ControllerHandler controllerHandler = new ControllerHandler(looper, this);
        this.controllerHandler = controllerHandler;
        Looper looper2 = controllerHandler.getLooper();
        l.e(looper2, "it.looper");
        Thread thread = looper2.getThread();
        l.e(thread, "it.looper.thread");
        this.controllerThreadId = thread.getId();
    }

    public void applyThreadQueue(PropQueuePool.QueueItem queue) {
        l.f(queue, "queue");
    }

    public final void doBackgroundAction(PropQueuePool.QueueItem queue) {
        l.f(queue, "queue");
        if (this.controllerHandler == null) {
            startBackgroundThread();
        }
        this.mPropQueuePool.push(queue);
        Message message = new Message();
        message.what = 1;
        ControllerHandler controllerHandler = this.controllerHandler;
        if (controllerHandler != null) {
            controllerHandler.removeMessages(1);
        }
        ControllerHandler controllerHandler2 = this.controllerHandler;
        if (controllerHandler2 != null) {
            controllerHandler2.sendMessage(message);
        }
    }

    public final void doGLThreadAction(InterfaceC2906a<s> unit) {
        l.f(unit, "unit");
        getMFURenderBridge().doGLThreadAction$lib_core_release(unit);
    }

    public final FUBundleManager getMBundleManager() {
        return (FUBundleManager) this.mBundleManager.getValue();
    }

    public final FURenderBridge getMFURenderBridge() {
        return (FURenderBridge) this.mFURenderBridge.getValue();
    }

    public final OnPropCallBack getMOnPropCallBack() {
        return this.mOnPropCallBack;
    }

    public final HashMap<Long, Integer> getMPropIdMap() {
        return this.mPropIdMap;
    }

    public final HashMap<Long, LinkedHashMap<String, Object>> getMPropTypeMap() {
        return this.mPropTypeMap;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final void itemSetParam$lib_core_release(int handle, String key, Object value) {
        l.f(key, "key");
        l.f(value, "value");
        FULogger.i(this.TAG, "setItemParam  key:" + key + "   value:" + value);
        if (handle <= 0) {
            FULogger.e(this.TAG, "setItemParam failed handle:" + handle + "  ");
            return;
        }
        if (value instanceof Double) {
            FUSDKController.INSTANCE.itemSetParam(handle, key, ((Number) value).doubleValue());
            return;
        }
        if (value instanceof String) {
            FUSDKController.INSTANCE.itemSetParam(handle, key, (String) value);
            return;
        }
        if (value instanceof double[]) {
            FUSDKController.INSTANCE.itemSetParam(handle, key, (double[]) value);
        } else if (value instanceof Integer) {
            FUSDKController.INSTANCE.itemSetParam(handle, key, ((Number) value).intValue());
        } else if (value instanceof Float) {
            FUSDKController.INSTANCE.itemSetParam(handle, key, ((Number) value).floatValue());
        }
    }

    public void release$lib_core_release(InterfaceC2906a<s> unit) throws InterruptedException {
        ControllerHandler controllerHandler = this.controllerHandler;
        if (controllerHandler != null) {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            controllerHandler.post(new Runnable() { // from class: com.faceunity.core.controller.prop.BasePropController$release$$inlined$let$lambda$1
                @Override // java.lang.Runnable
                public final void run() {
                    Iterator<Map.Entry<Long, Integer>> it = this.getMPropIdMap().entrySet().iterator();
                    while (it.hasNext()) {
                        this.getMBundleManager().unbindAndDestroyControllerBundle(it.next().getValue().intValue());
                    }
                    this.getMPropIdMap().clear();
                    this.getMPropTypeMap().clear();
                    this.setMOnPropCallBack(null);
                    countDownLatch.countDown();
                }
            });
            countDownLatch.await();
        }
        releaseThread();
    }

    public final void setMOnPropCallBack(OnPropCallBack onPropCallBack) {
        this.mOnPropCallBack = onPropCallBack;
    }

    public final void setMPropIdMap(HashMap<Long, Integer> map) {
        l.f(map, "<set-?>");
        this.mPropIdMap = map;
    }

    public final void setMPropTypeMap(HashMap<Long, LinkedHashMap<String, Object>> map) {
        l.f(map, "<set-?>");
        this.mPropTypeMap = map;
    }
}
