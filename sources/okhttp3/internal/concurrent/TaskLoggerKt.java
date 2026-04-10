package okhttp3.internal.concurrent;

import A.M;
import androidx.exifinterface.media.ExifInterface;
import com.android.camera.module.LongExposureModule;
import com.xiaomi.onetrack.api.al;
import java.util.Arrays;
import java.util.logging.Level;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0004\u001a1\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0080\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a7\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0080\bø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a'\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0015\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0015"}, d2 = {"Lokhttp3/internal/concurrent/Task;", "task", "Lokhttp3/internal/concurrent/TaskQueue;", "queue", "Lkotlin/Function0;", "", "messageBlock", "LWe/s;", "taskLog", "(Lokhttp3/internal/concurrent/Task;Lokhttp3/internal/concurrent/TaskQueue;Llf/a;)V", ExifInterface.GPS_DIRECTION_TRUE, "block", "logElapsed", "(Lokhttp3/internal/concurrent/Task;Lokhttp3/internal/concurrent/TaskQueue;Llf/a;)Ljava/lang/Object;", al.f19808o, "log", "(Lokhttp3/internal/concurrent/Task;Lokhttp3/internal/concurrent/TaskQueue;Ljava/lang/String;)V", "", "ns", "formatDuration", "(J)Ljava/lang/String;", "okhttp"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class TaskLoggerKt {
    public static final String formatDuration(long j10) {
        String strE;
        if (j10 <= -999500000) {
            strE = M.e((j10 - ((long) 500000000)) / ((long) 1000000000), " s ", new StringBuilder());
        } else if (j10 <= -999500) {
            strE = M.e((j10 - ((long) 500000)) / ((long) 1000000), " ms", new StringBuilder());
        } else if (j10 <= 0) {
            strE = M.e((j10 - ((long) LongExposureModule.NEXT_UPDATE_DELAY)) / ((long) 1000), " µs", new StringBuilder());
        } else if (j10 < 999500) {
            strE = M.e((j10 + ((long) LongExposureModule.NEXT_UPDATE_DELAY)) / ((long) 1000), " µs", new StringBuilder());
        } else if (j10 < 999500000) {
            strE = M.e((j10 + ((long) 500000)) / ((long) 1000000), " ms", new StringBuilder());
        } else {
            strE = M.e((j10 + ((long) 500000000)) / ((long) 1000000000), " s ", new StringBuilder());
        }
        return String.format("%6s", Arrays.copyOf(new Object[]{strE}, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void log(Task task, TaskQueue taskQueue, String str) {
        TaskRunner.INSTANCE.getLogger().fine(taskQueue.getName() + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ": " + task.getName());
    }

    public static final <T> T logElapsed(Task task, TaskQueue queue, InterfaceC2906a<? extends T> block) {
        long jNanoTime;
        l.f(task, "task");
        l.f(queue, "queue");
        l.f(block, "block");
        boolean zIsLoggable = TaskRunner.INSTANCE.getLogger().isLoggable(Level.FINE);
        if (zIsLoggable) {
            jNanoTime = queue.getTaskRunner().getBackend().nanoTime();
            log(task, queue, "starting");
        } else {
            jNanoTime = -1;
        }
        try {
            T tInvoke = block.invoke();
            if (zIsLoggable) {
                log(task, queue, l.k(formatDuration(queue.getTaskRunner().getBackend().nanoTime() - jNanoTime), "finished run in "));
            }
            return tInvoke;
        } catch (Throwable th2) {
            if (zIsLoggable) {
                log(task, queue, l.k(formatDuration(queue.getTaskRunner().getBackend().nanoTime() - jNanoTime), "failed a run in "));
            }
            throw th2;
        }
    }

    public static final void taskLog(Task task, TaskQueue queue, InterfaceC2906a<String> messageBlock) {
        l.f(task, "task");
        l.f(queue, "queue");
        l.f(messageBlock, "messageBlock");
        if (TaskRunner.INSTANCE.getLogger().isLoggable(Level.FINE)) {
            log(task, queue, messageBlock.invoke());
        }
    }
}
