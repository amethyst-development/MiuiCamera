package net.majorkernelpanic.streaming.io;

import A.C0589l2;
import A.C0594m2;
import A.N;
import A.S;
import android.annotation.SuppressLint;
import com.android.camera.log.Log;
import d3.e;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Locale;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes7.dex */
public class ArrayByteBufferPool implements ByteBufferPool {
    public static final int DEFAULT_FACTOR = 4096;
    public static final int DEFAULT_MAX_CAPACITY_BY_FACTOR = 16;
    private static final String TAG = "ArrayByteBufferPool";
    private long acquiredBytes;
    private long acquiredCount;
    private final Bucket[] directBuckets;
    private final AtomicLong directMemory;
    private final int factor;
    private final Bucket[] heapBuckets;
    private final AtomicLong heapMemory;
    private long maxAcquiredBytes;
    private final int maxBucketSize;
    private final int maxCapacity;
    private final long maxDirectMemory;
    private final long maxHeapMemory;
    private long minAcquiredBytes;
    private final int minCapacity;
    private long releasedCount;
    private long replacedCount;
    private long reusedBytes;
    private long reusedCount;

    public static class Bucket {
        private final int capacity;
        private final int maxSize;
        private final IntConsumer memoryFunction;
        private final AtomicInteger size;
        private final Queue<ByteBuffer> queue = new ConcurrentLinkedQueue();
        private final AtomicLong lastUpdate = new AtomicLong(System.nanoTime());

        public Bucket(int i10, int i11, IntConsumer intConsumer) {
            this.capacity = i10;
            this.maxSize = i11;
            this.size = i11 > 0 ? new AtomicInteger() : null;
            Objects.requireNonNull(intConsumer);
            this.memoryFunction = intConsumer;
        }

        public ByteBuffer acquire() {
            ByteBuffer byteBufferPoll = this.queue.poll();
            if (byteBufferPoll != null) {
                AtomicInteger atomicInteger = this.size;
                if (atomicInteger != null) {
                    atomicInteger.decrementAndGet();
                }
                this.memoryFunction.accept(-byteBufferPoll.capacity());
            }
            return byteBufferPoll;
        }

        public void clear() {
            int i10 = this.size == null ? 0 : r0.get() - 1;
            while (i10 >= 0 && acquire() != null) {
                if (this.size != null) {
                    i10--;
                }
            }
        }

        public long getLastUpdate() {
            return this.lastUpdate.get();
        }

        public boolean isEmpty() {
            return this.queue.isEmpty();
        }

        public void release(ByteBuffer byteBuffer) {
            resetUpdateTime();
            byteBuffer.clear();
            AtomicInteger atomicInteger = this.size;
            if (atomicInteger != null && atomicInteger.incrementAndGet() > this.maxSize) {
                this.size.decrementAndGet();
            } else {
                this.queue.offer(byteBuffer);
                this.memoryFunction.accept(byteBuffer.capacity());
            }
        }

        public void resetUpdateTime() {
            this.lastUpdate.lazySet(System.nanoTime());
        }

        public int size() {
            return this.queue.size();
        }

        @SuppressLint({"DefaultLocale"})
        public String toString() {
            return String.format("%s@%x{capacity=%d, size=%d, maxSize=%d}", ArrayByteBufferPool.TAG, Integer.valueOf(hashCode()), Integer.valueOf(this.capacity), Integer.valueOf(size()), Integer.valueOf(this.maxSize));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ArrayByteBufferPool() {
        this(-1, -1, -1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private int bucketFor(int i10) {
        return (int) Math.ceil(((double) i10) / ((double) getCapacityFactor()));
    }

    private Bucket[] bucketsFor(boolean z4) {
        return z4 ? this.directBuckets : this.heapBuckets;
    }

    private int capacityFor(int i10) {
        return getCapacityFactor() * i10;
    }

    private long getByteBufferCount(boolean z4) {
        return Arrays.stream(bucketsFor(z4)).filter(new a()).mapToLong(new b()).sum();
    }

    private static float mb(long j10) {
        return j10 / 1048576.0f;
    }

    private static long memorySize(long j10) {
        if (j10 < 0) {
            return -1L;
        }
        return j10 == 0 ? Runtime.getRuntime().maxMemory() / 4 : j10;
    }

    private Bucket newBucket(int i10, boolean z4) {
        return new Bucket(capacityFor(i10), getMaxBucketSize(), updateMemory(z4));
    }

    private void releaseExcessMemory(boolean z4, Consumer<Boolean> consumer) {
        long maxMemory = getMaxMemory(z4);
        if (maxMemory > 0) {
            while (getMemory(z4) > maxMemory) {
                consumer.accept(Boolean.valueOf(z4));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void releaseMemory(boolean z4) {
        Bucket[] bucketArrBucketsFor = bucketsFor(z4);
        long j10 = Long.MAX_VALUE;
        int i10 = -1;
        for (int i11 = 0; i11 < bucketArrBucketsFor.length; i11++) {
            Bucket bucket = bucketArrBucketsFor[i11];
            if (!bucket.isEmpty()) {
                long lastUpdate = bucket.getLastUpdate();
                if (lastUpdate < j10) {
                    i10 = i11;
                    j10 = lastUpdate;
                }
            }
        }
        if (i10 >= 0) {
            bucketArrBucketsFor[i10].clear();
        }
    }

    private void resetStats() {
        this.acquiredCount = 0L;
        this.acquiredBytes = 0L;
        this.reusedCount = 0L;
        this.reusedBytes = 0L;
        this.releasedCount = 0L;
        this.replacedCount = 0L;
        this.minAcquiredBytes = Long.MAX_VALUE;
        this.maxAcquiredBytes = 0L;
    }

    private IntConsumer updateMemory(boolean z4) {
        if (z4) {
            final AtomicLong atomicLong = this.directMemory;
            Objects.requireNonNull(atomicLong);
            return new IntConsumer() { // from class: net.majorkernelpanic.streaming.io.c
                @Override // java.util.function.IntConsumer
                public final void accept(int i10) {
                    atomicLong.addAndGet(i10);
                }
            };
        }
        final AtomicLong atomicLong2 = this.heapMemory;
        Objects.requireNonNull(atomicLong2);
        return new IntConsumer() { // from class: net.majorkernelpanic.streaming.io.c
            @Override // java.util.function.IntConsumer
            public final void accept(int i10) {
                atomicLong2.addAndGet(i10);
            }
        };
    }

    @Override // net.majorkernelpanic.streaming.io.ByteBufferPool
    public ByteBuffer acquire(int i10, boolean z4) {
        ByteBuffer byteBufferAcquire;
        this.acquiredCount++;
        long j10 = i10;
        this.acquiredBytes += j10;
        if (j10 < this.minAcquiredBytes) {
            this.minAcquiredBytes = j10;
        }
        if (j10 > this.maxAcquiredBytes) {
            this.maxAcquiredBytes = j10;
        }
        int iCapacityFor = i10 < this.minCapacity ? i10 : capacityFor(bucketFor(i10));
        Bucket bucketBucketFor = bucketFor(i10, z4);
        if (bucketBucketFor != null && (byteBufferAcquire = bucketBucketFor.acquire()) != null) {
            this.reusedCount++;
            this.reusedBytes += j10;
            return byteBufferAcquire;
        }
        return newByteBuffer(iCapacityFor, z4);
    }

    @Override // net.majorkernelpanic.streaming.io.ByteBufferPool
    public void clear() {
        resetStats();
        this.heapMemory.set(0L);
        this.directMemory.set(0L);
        int i10 = 0;
        while (true) {
            Bucket[] bucketArr = this.directBuckets;
            if (i10 >= bucketArr.length) {
                return;
            }
            bucketArr[i10].clear();
            this.heapBuckets[i10].clear();
            i10++;
        }
    }

    public int getCapacityFactor() {
        return this.factor;
    }

    public int getMaxBucketSize() {
        return this.maxBucketSize;
    }

    public int getMaxCapacity() {
        return this.maxCapacity;
    }

    public long getMaxMemory(boolean z4) {
        return z4 ? this.maxDirectMemory : this.maxHeapMemory;
    }

    public long getMemory(boolean z4) {
        return (z4 ? this.directMemory : this.heapMemory).get();
    }

    @Override // net.majorkernelpanic.streaming.io.ByteBufferPool
    public void release(ByteBuffer byteBuffer) {
        boolean zIsDirect;
        Bucket bucketBucketFor;
        this.releasedCount++;
        if (byteBuffer == null) {
            return;
        }
        int iCapacity = byteBuffer.capacity();
        if (iCapacity != capacityFor(bucketFor(iCapacity))) {
            Locale locale = Locale.ENGLISH;
            Log.w(TAG, S.j(C0589l2.b(byteBuffer.hashCode(), iCapacity, "ByteBuffer@", "(capacity: ", ", direct: "), byteBuffer.isDirect(), ") does not belong to this pool, discarding it"), new Object[0]);
        } else if (iCapacity <= this.maxCapacity && (bucketBucketFor = bucketFor(iCapacity, (zIsDirect = byteBuffer.isDirect()))) != null) {
            bucketBucketFor.release(byteBuffer);
            if (getMaxMemory(zIsDirect) > 0 && getMemory(zIsDirect) > getMaxMemory(zIsDirect)) {
                this.replacedCount++;
            }
            releaseExcessMemory(zIsDirect, new e(this, 2));
        }
    }

    @Override // net.majorkernelpanic.streaming.io.ByteBufferPool
    public void statistics() {
        StringBuilder sbJ = N.j(TAG, "------------------------------------------------------", new Object[0], "directBufferCount: ");
        sbJ.append(getByteBufferCount(true));
        StringBuilder sbJ2 = N.j(TAG, sbJ.toString(), new Object[0], "  heapBufferCount: ");
        sbJ2.append(getByteBufferCount(false));
        StringBuilder sbJ3 = N.j(TAG, C0594m2.g(N.j(TAG, C0594m2.g(N.j(TAG, C0594m2.g(N.j(TAG, C0594m2.g(N.j(TAG, sbJ2.toString(), new Object[0], "     directMemory: "), "MiB", mb(getMemory(true))), new Object[0], "       heapMemory: "), "MiB", mb(getMemory(false))), new Object[0], "    acquiredBytes: "), "MiB", mb(this.acquiredBytes)), new Object[0], "      reusedBytes: "), "MiB", mb(this.reusedBytes)), new Object[0], "    acquiredCount: ");
        sbJ3.append(this.acquiredCount);
        StringBuilder sbJ4 = N.j(TAG, sbJ3.toString(), new Object[0], "      reusedCount: ");
        sbJ4.append(this.reusedCount);
        StringBuilder sbJ5 = N.j(TAG, sbJ4.toString(), new Object[0], "    releasedCount: ");
        sbJ5.append(this.releasedCount);
        StringBuilder sbJ6 = N.j(TAG, sbJ5.toString(), new Object[0], "    replacedCount: ");
        sbJ6.append(this.replacedCount);
        StringBuilder sbJ7 = N.j(TAG, sbJ6.toString(), new Object[0], " minAcquiredBytes: ");
        sbJ7.append(this.minAcquiredBytes);
        StringBuilder sbJ8 = N.j(TAG, sbJ7.toString(), new Object[0], " maxAcquiredBytes: ");
        sbJ8.append(this.maxAcquiredBytes);
        StringBuilder sbJ9 = N.j(TAG, sbJ8.toString(), new Object[0], "       efficiency: ");
        sbJ9.append((this.reusedBytes * 100.0f) / this.acquiredBytes);
        sbJ9.append("%");
        Log.d(TAG, sbJ9.toString(), new Object[0]);
        Log.d(TAG, "------------------------------------------------------", new Object[0]);
    }

    public String toString() {
        return String.format("%s@%x{minBufferCapacity=%s, maxBufferCapacity=%s, maxBucketSize=%s, factor=%s}", TAG, Integer.valueOf(hashCode()), Integer.valueOf(this.minCapacity), Integer.valueOf(this.maxCapacity), Integer.valueOf(getMaxBucketSize()), Integer.valueOf(getCapacityFactor()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ArrayByteBufferPool(int i10, int i11, int i12) {
        this(i10, i11, i12, -1, 0L, 0L);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private Bucket bucketFor(int i10, boolean z4) {
        int iBucketFor;
        if (i10 >= this.minCapacity && (iBucketFor = bucketFor(i10)) < this.directBuckets.length) {
            return bucketsFor(z4)[iBucketFor];
        }
        return null;
    }

    public ArrayByteBufferPool(int i10, int i11, int i12, int i13) {
        this(i10, i11, i12, i13, 0L, 0L);
    }

    public ArrayByteBufferPool(int i10, int i11, int i12, int i13, long j10, long j11) {
        this.heapMemory = new AtomicLong();
        this.directMemory = new AtomicLong();
        this.acquiredCount = 0L;
        this.acquiredBytes = 0L;
        this.reusedCount = 0L;
        this.reusedBytes = 0L;
        this.releasedCount = 0L;
        this.replacedCount = 0L;
        this.minAcquiredBytes = Long.MAX_VALUE;
        this.maxAcquiredBytes = 0L;
        resetStats();
        this.minCapacity = Math.max(i10, 0);
        int i14 = i11 <= 0 ? 4096 : i11;
        this.factor = i14;
        i12 = i12 <= 0 ? i14 * 16 : i12;
        if (i12 % i11 == 0 && i11 < i12) {
            this.maxCapacity = i12;
            this.maxBucketSize = i13;
            this.maxHeapMemory = memorySize(j10);
            this.maxDirectMemory = memorySize(j11);
            int iBucketFor = bucketFor(i12) + 1;
            this.directBuckets = new Bucket[iBucketFor];
            this.heapBuckets = new Bucket[iBucketFor];
            for (int i15 = 0; i15 < iBucketFor; i15++) {
                this.directBuckets[i15] = newBucket(i15, true);
                this.heapBuckets[i15] = newBucket(i15, false);
            }
            return;
        }
        throw new IllegalArgumentException("The capacity factor must be a divisor of maxCapacity");
    }
}
