package I6;

import java.util.concurrent.atomic.AtomicReferenceArray;
import miuix.animation.internal.AnimTask;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f3700c = {8000, 8000, 2000, 2000};
    public static final int[] d = {AnimTask.MAX_MAIN_THREAD_TASK_SIZE, AnimTask.MAX_MAIN_THREAD_TASK_SIZE, 200, 200};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReferenceArray<byte[]> f3701a = new AtomicReferenceArray<>(4);
    public final AtomicReferenceArray<char[]> b = new AtomicReferenceArray<>(4);

    public final byte[] a(int i10) {
        int i11 = f3700c[i10];
        if (i11 <= 0) {
            i11 = 0;
        }
        byte[] andSet = this.f3701a.getAndSet(i10, null);
        return (andSet == null || andSet.length < i11) ? new byte[i11] : andSet;
    }

    public final char[] b(int i10, int i11) {
        int i12 = d[i10];
        if (i11 < i12) {
            i11 = i12;
        }
        char[] andSet = this.b.getAndSet(i10, null);
        return (andSet == null || andSet.length < i11) ? new char[i11] : andSet;
    }
}
