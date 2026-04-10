package com.faceunity.toolbox.async;

import com.faceunity.toolbox.async.FUSchedulerAbs;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\t\"\u0004\b\u0001\u0010\n2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ3\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000e\"\u0004\b\u0000\u0010\t\"\u0004\b\u0001\u0010\n2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0013\u001a\n \u0012*\u0004\u0018\u00010\u00110\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/faceunity/toolbox/async/FUSerialScheduler;", "Lcom/faceunity/toolbox/async/FUSchedulerAbs;", "<init>", "()V", "Ljava/lang/Runnable;", "task", "LWe/s;", "execute", "(Ljava/lang/Runnable;)V", "Params", "Result", "Lcom/faceunity/toolbox/async/FUAsyncTask;", "FUAsyncTask", "(Lcom/faceunity/toolbox/async/FUAsyncTask;)V", "Ljava/util/concurrent/Future;", "submit", "(Lcom/faceunity/toolbox/async/FUAsyncTask;)Ljava/util/concurrent/Future;", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "mExecutor", "Ljava/util/concurrent/ExecutorService;", "lib_toolbox_release"}, k = 1, mv = {1, 4, 0})
public final class FUSerialScheduler extends FUSchedulerAbs {
    private final ExecutorService mExecutor = Executors.newSingleThreadExecutor();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void execute(Runnable task) {
        l.g(task, "task");
        this.mExecutor.execute(task);
    }

    public final <Params, Result> Future<Result> submit(final FUAsyncTask<Params, Result> FUAsyncTask) {
        l.g(FUAsyncTask, "FUAsyncTask");
        Future<Result> futureSubmit = this.mExecutor.submit(new Callable<Result>() { // from class: com.faceunity.toolbox.async.FUSerialScheduler.submit.1
            @Override // java.util.concurrent.Callable
            public final Result call() {
                FUAsyncTask fUAsyncTask = FUAsyncTask;
                return (Result) fUAsyncTask.doInBackground(fUAsyncTask.getParams());
            }
        });
        l.b(futureSubmit, "mExecutor.submit(Callabl…nd(FUAsyncTask.params) })");
        return futureSubmit;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final <Params, Result> void execute(FUAsyncTask<Params, Result> FUAsyncTask) {
        l.g(FUAsyncTask, "FUAsyncTask");
        this.mExecutor.execute(new FUSchedulerAbs.AsyncTask(FUAsyncTask));
    }
}
