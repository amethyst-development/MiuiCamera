package com.faceunity.toolbox.async;

import android.os.Handler;
import android.os.Looper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b&\u0018\u0000 \u00042\u00020\u0001:\u0002\u0003\u0004B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/faceunity/toolbox/async/FUSchedulerAbs;", "", "()V", "AsyncTask", "Companion", "lib_toolbox_release"}, k = 1, mv = {1, 1, 15})
public abstract class FUSchedulerAbs {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Handler mHandler = new Handler(Looper.getMainLooper());

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/faceunity/toolbox/async/FUSchedulerAbs$AsyncTask;", "Params", "Result", "Ljava/lang/Runnable;", "Lcom/faceunity/toolbox/async/FUAsyncTask;", "FUAsyncTask", "<init>", "(Lcom/faceunity/toolbox/async/FUAsyncTask;)V", "LWe/s;", "run", "()V", "Lcom/faceunity/toolbox/async/FUAsyncTask;", "lib_toolbox_release"}, k = 1, mv = {1, 4, 0})
    public static final class AsyncTask<Params, Result> implements Runnable {
        private final FUAsyncTask<Params, Result> FUAsyncTask;

        public AsyncTask(FUAsyncTask<Params, Result> FUAsyncTask) {
            l.g(FUAsyncTask, "FUAsyncTask");
            this.FUAsyncTask = FUAsyncTask;
        }

        @Override // java.lang.Runnable
        public void run() {
            FUAsyncTask<Params, Result> fUAsyncTask = this.FUAsyncTask;
            final Result resultDoInBackground = fUAsyncTask.doInBackground(fUAsyncTask.getParams());
            FUSchedulerAbs.INSTANCE.getMHandler().post(new Runnable() { // from class: com.faceunity.toolbox.async.FUSchedulerAbs$AsyncTask$run$1
                @Override // java.lang.Runnable
                public final void run() {
                    this.this$0.FUAsyncTask.onPostExecute(resultDoInBackground);
                }
            });
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/faceunity/toolbox/async/FUSchedulerAbs$Companion;", "", "()V", "mHandler", "Landroid/os/Handler;", "getMHandler", "()Landroid/os/Handler;", "lib_toolbox_release"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private Companion() {
        }

        public final Handler getMHandler() {
            return FUSchedulerAbs.mHandler;
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:2) call: com.faceunity.toolbox.async.FUSchedulerAbs.Companion.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
