package com.google.android.play.core.remote;

import androidx.annotation.RestrictTo;
import com.google.android.play.core.tasks.TaskWrapper;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public abstract class RemoteTask implements Runnable {
    private final TaskWrapper<?> task;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public RemoteTask() {
        this.task = null;
    }

    public abstract void execute();

    public final TaskWrapper getTask() {
        return this.task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            execute();
        } catch (Exception e) {
            e.printStackTrace();
            if (this.task != null) {
                this.task.setException(e);
            }
        }
    }

    public RemoteTask(TaskWrapper<?> taskWrapper) {
        this.task = taskWrapper;
    }
}
