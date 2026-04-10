package com.faceunity.core.camera.scheduler;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0014\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\u0003R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001c\u0010\u0010\u001a\b\u0018\u00010\u000fR\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/faceunity/core/camera/scheduler/CustomFpsScheduler;", "", "<init>", "()V", "", "fps", "Lcom/faceunity/core/camera/scheduler/CustomFpsScheduler$CustomFpsSchedulerListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "LWe/s;", "startRotation", "(ILcom/faceunity/core/camera/scheduler/CustomFpsScheduler$CustomFpsSchedulerListener;)V", "stopRotation", "Ljava/lang/Thread;", "mRotationThread", "Ljava/lang/Thread;", "Lcom/faceunity/core/camera/scheduler/CustomFpsScheduler$RotationRunnable;", "mRotationRunnable", "Lcom/faceunity/core/camera/scheduler/CustomFpsScheduler$RotationRunnable;", "mCustomFpsSchedulerListener", "Lcom/faceunity/core/camera/scheduler/CustomFpsScheduler$CustomFpsSchedulerListener;", "CustomFpsSchedulerListener", "RotationRunnable", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class CustomFpsScheduler {
    private CustomFpsSchedulerListener mCustomFpsSchedulerListener;
    private RotationRunnable mRotationRunnable;
    private Thread mRotationThread;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/faceunity/core/camera/scheduler/CustomFpsScheduler$CustomFpsSchedulerListener;", "", "LWe/s;", "onRotationTime", "()V", "lib_core_release"}, k = 1, mv = {1, 4, 2})
    public interface CustomFpsSchedulerListener {
        void onRotationTime();
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\bR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/faceunity/core/camera/scheduler/CustomFpsScheduler$RotationRunnable;", "Ljava/lang/Runnable;", "", "fps", "<init>", "(Lcom/faceunity/core/camera/scheduler/CustomFpsScheduler;I)V", "LWe/s;", "rotationTimeControl", "()V", "run", "stopRunnable", "", "mRotationInterval", "J", "mLastAnimationTime", "", "isRunning", "Z", "I", "getFps", "()I", "lib_core_release"}, k = 1, mv = {1, 4, 2})
    public final class RotationRunnable implements Runnable {
        private final int fps;
        private volatile boolean isRunning;
        private long mLastAnimationTime;
        private final long mRotationInterval;

        public RotationRunnable(int i10) {
            this.fps = i10;
            long j10 = 1000;
            i10 = 100 <= i10 ? 100 : i10;
            this.mRotationInterval = j10 / ((long) (10 >= i10 ? 10 : i10));
            this.isRunning = true;
        }

        private final void rotationTimeControl() throws InterruptedException {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.mLastAnimationTime;
            long j10 = this.mRotationInterval;
            if (jCurrentTimeMillis < j10) {
                Thread.sleep(j10 - jCurrentTimeMillis);
            }
            this.mLastAnimationTime = System.currentTimeMillis();
        }

        public final int getFps() {
            return this.fps;
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            while (this.isRunning) {
                rotationTimeControl();
                CustomFpsSchedulerListener customFpsSchedulerListener = CustomFpsScheduler.this.mCustomFpsSchedulerListener;
                if (customFpsSchedulerListener != null) {
                    customFpsSchedulerListener.onRotationTime();
                }
            }
        }

        public final void stopRunnable() {
            this.isRunning = false;
        }
    }

    public final void startRotation(int fps, CustomFpsSchedulerListener listener) {
        l.f(listener, "listener");
        this.mCustomFpsSchedulerListener = listener;
        RotationRunnable rotationRunnable = this.mRotationRunnable;
        if (rotationRunnable != null) {
            rotationRunnable.stopRunnable();
        }
        this.mRotationRunnable = new RotationRunnable(fps);
        Thread thread = new Thread(this.mRotationRunnable);
        this.mRotationThread = thread;
        thread.start();
    }

    public final void stopRotation() {
        RotationRunnable rotationRunnable = this.mRotationRunnable;
        if (rotationRunnable != null) {
            rotationRunnable.stopRunnable();
        }
        this.mCustomFpsSchedulerListener = null;
    }
}
