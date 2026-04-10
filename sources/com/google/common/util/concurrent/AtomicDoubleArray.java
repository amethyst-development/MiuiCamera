package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.primitives.ImmutableLongArray;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicLongArray;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes3.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public class AtomicDoubleArray implements Serializable {
    private static final long serialVersionUID = 0;
    private transient AtomicLongArray longs;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AtomicDoubleArray(int i10) {
        this.longs = new AtomicLongArray(i10);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i10 = objectInputStream.readInt();
        ImmutableLongArray.Builder builder = ImmutableLongArray.builder();
        for (int i11 = 0; i11 < i10; i11++) {
            builder.add(Double.doubleToRawLongBits(objectInputStream.readDouble()));
        }
        this.longs = new AtomicLongArray(builder.build().toArray());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        int length = length();
        objectOutputStream.writeInt(length);
        for (int i10 = 0; i10 < length; i10++) {
            objectOutputStream.writeDouble(get(i10));
        }
    }

    @CanIgnoreReturnValue
    public double addAndGet(int i10, double d) {
        long j10;
        double dLongBitsToDouble;
        do {
            j10 = this.longs.get(i10);
            dLongBitsToDouble = Double.longBitsToDouble(j10) + d;
        } while (!this.longs.compareAndSet(i10, j10, Double.doubleToRawLongBits(dLongBitsToDouble)));
        return dLongBitsToDouble;
    }

    public final boolean compareAndSet(int i10, double d, double d10) {
        return this.longs.compareAndSet(i10, Double.doubleToRawLongBits(d), Double.doubleToRawLongBits(d10));
    }

    public final double get(int i10) {
        return Double.longBitsToDouble(this.longs.get(i10));
    }

    @CanIgnoreReturnValue
    public final double getAndAdd(int i10, double d) {
        long j10;
        double dLongBitsToDouble;
        do {
            j10 = this.longs.get(i10);
            dLongBitsToDouble = Double.longBitsToDouble(j10);
        } while (!this.longs.compareAndSet(i10, j10, Double.doubleToRawLongBits(dLongBitsToDouble + d)));
        return dLongBitsToDouble;
    }

    public final double getAndSet(int i10, double d) {
        return Double.longBitsToDouble(this.longs.getAndSet(i10, Double.doubleToRawLongBits(d)));
    }

    public final void lazySet(int i10, double d) {
        this.longs.lazySet(i10, Double.doubleToRawLongBits(d));
    }

    public final int length() {
        return this.longs.length();
    }

    public final void set(int i10, double d) {
        this.longs.set(i10, Double.doubleToRawLongBits(d));
    }

    public String toString() {
        int length = length();
        int i10 = length - 1;
        if (i10 == -1) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb2 = new StringBuilder(length * 19);
        sb2.append('[');
        int i11 = 0;
        while (true) {
            sb2.append(Double.longBitsToDouble(this.longs.get(i11)));
            if (i11 == i10) {
                sb2.append(']');
                return sb2.toString();
            }
            sb2.append(", ");
            i11++;
        }
    }

    public final boolean weakCompareAndSet(int i10, double d, double d10) {
        return this.longs.weakCompareAndSet(i10, Double.doubleToRawLongBits(d), Double.doubleToRawLongBits(d10));
    }

    public AtomicDoubleArray(double[] dArr) {
        int length = dArr.length;
        long[] jArr = new long[length];
        for (int i10 = 0; i10 < length; i10++) {
            jArr[i10] = Double.doubleToRawLongBits(dArr[i10]);
        }
        this.longs = new AtomicLongArray(jArr);
    }
}
