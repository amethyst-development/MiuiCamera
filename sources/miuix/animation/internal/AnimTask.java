package miuix.animation.internal;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import miuix.animation.listener.UpdateInfo;
import miuix.animation.utils.CommonUtils;
import miuix.animation.utils.LinkNode;
import miuix.animation.utils.LogUtils;

/* JADX INFO: loaded from: classes6.dex */
public class AnimTask extends LinkNode<AnimTask> implements Runnable {
    public static final int MAX_ANIM_COUNT_SINGLE_TASK = 100;
    public static final int MAX_MAIN_THREAD_TASK_SIZE = 4000;
    public static final int MAX_SUB_THREAD_TASK_SIZE = Math.round(56000.0f / (ThreadPoolUtil.MAX_SPLIT_COUNT - 1));
    public static final byte OP_CANCEL = 4;
    public static final byte OP_END = 3;
    public static final byte OP_FAILED = 5;
    public static final byte OP_INVALID = 0;
    public static final byte OP_REUSE = 6;
    public static final byte OP_START = 1;
    public static final byte OP_UPDATE = 2;
    public final AnimStats animStats = new AnimStats();
    public double delta;
    public long deltaTNanos;
    public int frameCount;
    public TransitionInfo info;
    public boolean runInMainThread;

    @Nullable
    public AnimScheduler scheduler;
    public int startPos;
    public long totalTNanos;

    public static void asyncStart(AnimTask animTask, AnimScheduler animScheduler, long j10, long j11, int i10, double d) {
        animTask.totalTNanos = j10;
        animTask.deltaTNanos = j11;
        animTask.runInMainThread = false;
        animTask.scheduler = animScheduler;
        animTask.frameCount = i10;
        animTask.delta = d;
        ThreadPoolUtil.post(animTask);
    }

    public static int getAnimCountOfTaskStack(AnimTask animTask) {
        int i10 = 0;
        while (animTask != null) {
            i10 += animTask.animStats.animCount;
            animTask = (AnimTask) animTask.next;
        }
        return i10;
    }

    public static boolean isRunning(byte b) {
        return b == 1 || b == 2;
    }

    public static void start(AnimTask animTask, AnimScheduler animScheduler, long j10, long j11, int i10, double d) {
        animTask.totalTNanos = j10;
        animTask.deltaTNanos = j11;
        animTask.runInMainThread = true;
        animTask.scheduler = animScheduler;
        animTask.frameCount = i10;
        animTask.delta = d;
        animTask.run();
    }

    public int getAnimCount() {
        return this.animStats.animCount;
    }

    @Override // java.lang.Runnable
    public void run() {
        long j10;
        String str;
        String str2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long id2 = Thread.currentThread().getId();
        boolean zIsLogDetailEnable = LogUtils.isLogDetailEnable();
        if (zIsLogDetailEnable) {
            LogUtils.logThread(CommonUtils.TAG, "++++ AnimTask run stack onFrame start belong to Scheduler@" + this.scheduler.hashCode() + "-" + id2);
        }
        try {
            long j11 = this.totalTNanos;
            long j12 = this.deltaTNanos;
            int i10 = this.frameCount;
            double d = this.delta;
            j10 = id2;
            str = CommonUtils.TAG;
            str2 = "-";
            try {
                AnimTaskStackRunner.doAnimationFrame(this, j11, j12, i10, d, true);
            } catch (Exception e) {
                e = e;
                LogUtils.logThread(str, "---- AnimTaskRunner.doAnimationFrame failed", Log.getStackTraceString(e));
            }
        } catch (Exception e2) {
            e = e2;
            j10 = id2;
            str = CommonUtils.TAG;
            str2 = "-";
        }
        int iDecrementAndGet = this.scheduler.runningStackCount.decrementAndGet();
        if (zIsLogDetailEnable) {
            LogUtils.logThread(str, "---- AnimTask run stack onFrame end cost " + (System.currentTimeMillis() - jCurrentTimeMillis) + " runStackCount " + iDecrementAndGet + " belong to Scheduler@" + this.scheduler.hashCode() + str2 + j10);
        }
        if (iDecrementAndGet == 0) {
            this.scheduler.executeUpdate();
        }
    }

    public void setup(int i10, int i11, int i12) {
        this.animStats.clear();
        AnimStats animStats = this.animStats;
        animStats.animCount = i11;
        animStats.focusCount = i12;
        this.startPos = i10;
    }

    @NonNull
    public String toString() {
        return "AnimTask@" + hashCode() + "{info.id=" + this.info.f24401id + " start=" + this.startPos + " animStats=" + this.animStats + "}";
    }

    public void updateAnimStats() {
        List<UpdateInfo> list = this.info.updateList;
        int i10 = this.startPos;
        int i11 = this.animStats.animCount + i10;
        while (i10 < i11) {
            UpdateInfo updateInfo = list.get(i10);
            if (updateInfo != null) {
                if (updateInfo.animInfo.op == 0 || updateInfo.animInfo.op == 1) {
                    this.animStats.prepareCount++;
                } else {
                    this.animStats.startedCount++;
                    byte b = updateInfo.animInfo.op;
                    if (b == 3) {
                        this.animStats.endCount++;
                    } else if (b == 4) {
                        this.animStats.cancelCount++;
                    } else if (b == 5 || b == 6) {
                        this.animStats.failCount++;
                    }
                }
            }
            i10++;
        }
    }
}
