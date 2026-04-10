package com.faceunity.toolbox.async;

import Ag.a;
import We.f;
import androidx.exifinterface.media.ExifInterface;
import com.faceunity.toolbox.async.FUSchedulerAbs;
import com.xiaomi.onetrack.api.al;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Metadata;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.E;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.v;
import sf.InterfaceC3339k;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u000bJ-\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\f\"\u0004\b\u0001\u0010\r2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000e¢\u0006\u0004\b\u0007\u0010\u0010J\u0019\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u00112\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u00142\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015¢\u0006\u0004\b\u0012\u0010\u0016J)\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00028\u0000¢\u0006\u0004\b\u0012\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/faceunity/toolbox/async/FUParallelScheduler;", "Lcom/faceunity/toolbox/async/FUSchedulerAbs;", "<init>", "()V", "Ljava/lang/Runnable;", "task", "LWe/s;", "execute", "(Ljava/lang/Runnable;)V", "backgroundTask", "frontTask", "(Ljava/lang/Runnable;Ljava/lang/Runnable;)V", "Params", "Result", "Lcom/faceunity/toolbox/async/FUAsyncTask;", "FUAsyncTask", "(Lcom/faceunity/toolbox/async/FUAsyncTask;)V", "Ljava/util/concurrent/Future;", "submit", "(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;", ExifInterface.GPS_DIRECTION_TRUE, "Ljava/util/concurrent/Callable;", "(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;", al.f19774N, "(Ljava/lang/Runnable;Ljava/lang/Object;)Ljava/util/concurrent/Future;", "Ljava/util/concurrent/ThreadPoolExecutor;", "mThreadPool$delegate", "LWe/f;", "getMThreadPool", "()Ljava/util/concurrent/ThreadPoolExecutor;", "mThreadPool", "Companion", "lib_toolbox_release"}, k = 1, mv = {1, 4, 0})
public final class FUParallelScheduler extends FUSchedulerAbs {
    static final /* synthetic */ InterfaceC3339k[] $$delegatedProperties;
    private static final int DEF_CORE_POOL_SIZE = 8;
    private static final int DEF_MAX_POOL_SIZE = 128;
    private static final long KEEP_ALIVE_TIME = 1;

    /* JADX INFO: renamed from: mThreadPool$delegate, reason: from kotlin metadata */
    private final f mThreadPool = a.w(FUParallelScheduler$mThreadPool$2.INSTANCE);

    static {
        E e = D.f23411a;
        $$delegatedProperties = new InterfaceC3339k[]{e.f(new v(e.b(FUParallelScheduler.class), "mThreadPool", "getMThreadPool()Ljava/util/concurrent/ThreadPoolExecutor;"))};
        INSTANCE = new Companion(null);
    }

    private final ThreadPoolExecutor getMThreadPool() {
        f fVar = this.mThreadPool;
        InterfaceC3339k interfaceC3339k = $$delegatedProperties[0];
        return (ThreadPoolExecutor) fVar.getValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void execute(Runnable task) {
        l.g(task, "task");
        getMThreadPool().execute(task);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Future<?> submit(Runnable task) {
        l.g(task, "task");
        Future<?> futureSubmit = getMThreadPool().submit(task);
        l.b(futureSubmit, "mThreadPool.submit(task)");
        return futureSubmit;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void execute(final Runnable backgroundTask, final Runnable frontTask) {
        l.g(backgroundTask, "backgroundTask");
        l.g(frontTask, "frontTask");
        getMThreadPool().execute(new Runnable() { // from class: com.faceunity.toolbox.async.FUParallelScheduler.execute.1
            @Override // java.lang.Runnable
            public final void run() {
                backgroundTask.run();
                FUSchedulerAbs.INSTANCE.getMHandler().post(frontTask);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final <T> Future<T> submit(Callable<T> task) {
        l.g(task, "task");
        Future<T> futureSubmit = getMThreadPool().submit(task);
        l.b(futureSubmit, "mThreadPool.submit(task)");
        return futureSubmit;
    }

    public final <Params, Result> void execute(FUAsyncTask<Params, Result> FUAsyncTask) {
        l.g(FUAsyncTask, "FUAsyncTask");
        getMThreadPool().execute(new FUSchedulerAbs.AsyncTask(FUAsyncTask));
    }

    public final <T> Future<T> submit(Runnable task, T result) {
        l.g(task, "task");
        Future<T> futureSubmit = getMThreadPool().submit(task, result);
        l.b(futureSubmit, "mThreadPool.submit(task, result)");
        return futureSubmit;
    }
}
