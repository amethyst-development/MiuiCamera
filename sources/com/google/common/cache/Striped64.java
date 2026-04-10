package com.google.common.cache;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.common.annotations.GwtIncompatible;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Random;
import javax.annotation.CheckForNull;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
abstract class Striped64 extends Number {
    private static final Unsafe UNSAFE;
    private static final long baseOffset;
    private static final long busyOffset;
    volatile transient long base;
    volatile transient int busy;

    @CheckForNull
    volatile transient Cell[] cells;
    static final ThreadLocal<int[]> threadHashCode = new ThreadLocal<>();
    static final Random rng = new Random();
    static final int NCPU = Runtime.getRuntime().availableProcessors();

    public static final class Cell {
        private static final Unsafe UNSAFE;
        private static final long valueOffset;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        volatile long f17904p0;

        /* JADX INFO: renamed from: p1, reason: collision with root package name */
        volatile long f17905p1;

        /* JADX INFO: renamed from: p2, reason: collision with root package name */
        volatile long f17906p2;

        /* JADX INFO: renamed from: p3, reason: collision with root package name */
        volatile long f17907p3;

        /* JADX INFO: renamed from: p4, reason: collision with root package name */
        volatile long f17908p4;

        /* JADX INFO: renamed from: p5, reason: collision with root package name */
        volatile long f17909p5;

        /* JADX INFO: renamed from: p6, reason: collision with root package name */
        volatile long f17910p6;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        volatile long f17911q0;

        /* JADX INFO: renamed from: q1, reason: collision with root package name */
        volatile long f17912q1;

        /* JADX INFO: renamed from: q2, reason: collision with root package name */
        volatile long f17913q2;

        /* JADX INFO: renamed from: q3, reason: collision with root package name */
        volatile long f17914q3;

        /* JADX INFO: renamed from: q4, reason: collision with root package name */
        volatile long f17915q4;

        /* JADX INFO: renamed from: q5, reason: collision with root package name */
        volatile long f17916q5;

        /* JADX INFO: renamed from: q6, reason: collision with root package name */
        volatile long f17917q6;
        volatile long value;

        static {
            try {
                Unsafe unsafe = Striped64.getUnsafe();
                UNSAFE = unsafe;
                valueOffset = unsafe.objectFieldOffset(Cell.class.getDeclaredField("value"));
            } catch (Exception e) {
                throw new Error(e);
            }
        }

        public Cell(long j10) {
            this.value = j10;
        }

        public final boolean cas(long j10, long j11) {
            return UNSAFE.compareAndSwapLong(this, valueOffset, j10, j11);
        }
    }

    static {
        try {
            Unsafe unsafe = getUnsafe();
            UNSAFE = unsafe;
            baseOffset = unsafe.objectFieldOffset(Striped64.class.getDeclaredField(TtmlNode.RUBY_BASE));
            busyOffset = unsafe.objectFieldOffset(Striped64.class.getDeclaredField("busy"));
        } catch (Exception e) {
            throw new Error(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Unsafe getUnsafe() {
        try {
            try {
                return Unsafe.getUnsafe();
            } catch (PrivilegedActionException e) {
                throw new RuntimeException("Could not initialize intrinsics", e.getCause());
            }
        } catch (SecurityException unused) {
            return (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction<Unsafe>() { // from class: com.google.common.cache.Striped64.1
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
                /* JADX DEBUG: Method merged with bridge method: run()Ljava/lang/Object; */
                @Override // java.security.PrivilegedExceptionAction
                public Unsafe run() throws Exception {
                    for (Field field : Unsafe.class.getDeclaredFields()) {
                        field.setAccessible(true);
                        Object obj = field.get(null);
                        if (Unsafe.class.isInstance(obj)) {
                            return (Unsafe) Unsafe.class.cast(obj);
                        }
                    }
                    throw new NoSuchFieldError("the Unsafe");
                }
            });
        }
    }

    public final boolean casBase(long j10, long j11) {
        return UNSAFE.compareAndSwapLong(this, baseOffset, j10, j11);
    }

    public final boolean casBusy() {
        return UNSAFE.compareAndSwapInt(this, busyOffset, 0, 1);
    }

    public abstract long fn(long j10, long j11);

    public final void internalReset(long j10) {
        Cell[] cellArr = this.cells;
        this.base = j10;
        if (cellArr != null) {
            for (Cell cell : cellArr) {
                if (cell != null) {
                    cell.value = j10;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0023 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00f1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void retryUpdate(long j10, @CheckForNull int[] iArr, boolean z4) {
        int iNextInt;
        int[] iArr2;
        boolean z7;
        int length;
        boolean z10;
        int length2;
        if (iArr == null) {
            iArr2 = new int[1];
            threadHashCode.set(iArr2);
            iNextInt = rng.nextInt();
            if (iNextInt == 0) {
                iNextInt = 1;
            }
            iArr2[0] = iNextInt;
        } else {
            iNextInt = iArr[0];
            iArr2 = iArr;
        }
        boolean z11 = false;
        int i10 = iNextInt;
        boolean z12 = z4;
        while (true) {
            Cell[] cellArr = this.cells;
            if (cellArr != null && (length = cellArr.length) > 0) {
                Cell cell = cellArr[(length - 1) & i10];
                if (cell == null) {
                    if (this.busy == 0) {
                        Cell cell2 = new Cell(j10);
                        if (this.busy == 0 && casBusy()) {
                            try {
                                Cell[] cellArr2 = this.cells;
                                if (cellArr2 == null || (length2 = cellArr2.length) <= 0) {
                                    z10 = false;
                                    if (!z10) {
                                        return;
                                    }
                                } else {
                                    int i11 = (length2 - 1) & i10;
                                    if (cellArr2[i11] == null) {
                                        cellArr2[i11] = cell2;
                                        z10 = true;
                                    }
                                    if (!z10) {
                                    }
                                }
                            } finally {
                            }
                        }
                    }
                    z11 = false;
                } else if (z12) {
                    long j11 = cell.value;
                    if (cell.cas(j11, fn(j11, j10))) {
                        return;
                    }
                    if (length >= NCPU || this.cells != cellArr) {
                        z11 = false;
                    } else if (!z11) {
                        z11 = true;
                    } else if (this.busy == 0 && casBusy()) {
                        try {
                            if (this.cells == cellArr) {
                                Cell[] cellArr3 = new Cell[length << 1];
                                for (int i12 = 0; i12 < length; i12++) {
                                    cellArr3[i12] = cellArr[i12];
                                }
                                this.cells = cellArr3;
                            }
                            this.busy = 0;
                            z11 = false;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                } else {
                    z12 = true;
                }
                int i13 = i10 ^ (i10 << 13);
                int i14 = i13 ^ (i13 >>> 17);
                i10 = i14 ^ (i14 << 5);
                iArr2[0] = i10;
            } else if (this.busy == 0 && this.cells == cellArr && casBusy()) {
                try {
                    if (this.cells == cellArr) {
                        Cell[] cellArr4 = new Cell[2];
                        cellArr4[i10 & 1] = new Cell(j10);
                        this.cells = cellArr4;
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (z7) {
                        return;
                    }
                } finally {
                }
            } else {
                long j12 = this.base;
                if (casBase(j12, fn(j12, j10))) {
                    return;
                }
            }
        }
    }
}
