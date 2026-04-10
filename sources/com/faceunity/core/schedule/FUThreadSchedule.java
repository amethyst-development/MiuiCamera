package com.faceunity.core.schedule;

import Ag.a;
import We.f;
import We.s;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.faceunity.core.support.FURenderBridge;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0003J\u001b\u0010\f\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\n¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\n¢\u0006\u0004\b\u000e\u0010\rJ\u001b\u0010\u000f\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\n¢\u0006\u0004\b\u000f\u0010\rR\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/faceunity/core/schedule/FUThreadSchedule;", "", "<init>", "()V", "LWe/s;", "startThread", "", "isBackgroundThreadStart", "()Z", "releaseThread", "Lkotlin/Function0;", "unit", "queueBackgroundEvent", "(Llf/a;)V", "queueGLEvent", "queueThreadPoolEvent", "", "mControllerThreadId", "J", "Landroid/os/Handler;", "mControllerHandler", "Landroid/os/Handler;", "Ljava/lang/Object;", "mThreadLock", "Ljava/lang/Object;", "Ljava/util/concurrent/ThreadPoolExecutor;", "mCachedThreadPool$delegate", "LWe/f;", "getMCachedThreadPool", "()Ljava/util/concurrent/ThreadPoolExecutor;", "mCachedThreadPool", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class FUThreadSchedule {
    private Handler mControllerHandler;
    private long mControllerThreadId = -1;
    private final Object mThreadLock = new Object();

    /* JADX INFO: renamed from: mCachedThreadPool$delegate, reason: from kotlin metadata */
    private final f mCachedThreadPool = a.w(FUThreadSchedule$mCachedThreadPool$2.INSTANCE);

    private final ThreadPoolExecutor getMCachedThreadPool() {
        return (ThreadPoolExecutor) this.mCachedThreadPool.getValue();
    }

    private final void startThread() {
        synchronized (this.mThreadLock) {
            HandlerThread handlerThread = new HandlerThread("ControllerThread_" + System.currentTimeMillis());
            handlerThread.start();
            Handler handler = new Handler(handlerThread.getLooper());
            this.mControllerHandler = handler;
            Looper looper = handler.getLooper();
            l.e(looper, "it.looper");
            Thread thread = looper.getThread();
            l.e(thread, "it.looper.thread");
            this.mControllerThreadId = thread.getId();
            s sVar = s.f9920a;
        }
    }

    public final boolean isBackgroundThreadStart() {
        return this.mControllerHandler != null;
    }

    public final void queueBackgroundEvent(InterfaceC2906a<s> unit) {
        l.f(unit, "unit");
        if (this.mControllerHandler == null) {
            startThread();
        }
        Thread threadCurrentThread = Thread.currentThread();
        l.e(threadCurrentThread, "Thread.currentThread()");
        if (threadCurrentThread.getId() == this.mControllerThreadId) {
            unit.invoke();
            return;
        }
        Handler handler = this.mControllerHandler;
        if (handler != null) {
            handler.post(new FUThreadSchedule$sam$java_lang_Runnable$0(unit));
        }
    }

    public final void queueGLEvent(InterfaceC2906a<s> unit) {
        l.f(unit, "unit");
        FURenderBridge.INSTANCE.getInstance$lib_core_release().doGLThreadAction$lib_core_release(unit);
    }

    public final void queueThreadPoolEvent(InterfaceC2906a<s> unit) {
        l.f(unit, "unit");
        getMCachedThreadPool().execute(new FUThreadSchedule$sam$java_lang_Runnable$0(unit));
    }

    public final void releaseThread() {
        Looper looper;
        synchronized (this.mThreadLock) {
            try {
                Handler handler = this.mControllerHandler;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
                Handler handler2 = this.mControllerHandler;
                if (handler2 != null && (looper = handler2.getLooper()) != null) {
                    looper.quitSafely();
                }
                this.mControllerHandler = null;
                this.mControllerThreadId = -1L;
                s sVar = s.f9920a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
