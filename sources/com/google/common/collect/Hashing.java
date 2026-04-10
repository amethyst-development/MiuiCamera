package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class Hashing {

    /* JADX INFO: renamed from: C1, reason: collision with root package name */
    private static final long f17921C1 = -862048943;

    /* JADX INFO: renamed from: C2, reason: collision with root package name */
    private static final long f17922C2 = 461845907;
    private static final int MAX_TABLE_SIZE = 1073741824;

    private Hashing() {
    }

    public static int closedTableSize(int i10, double d) {
        int iMax = Math.max(i10, 2);
        int iHighestOneBit = Integer.highestOneBit(iMax);
        if (iMax <= ((int) (d * ((double) iHighestOneBit)))) {
            return iHighestOneBit;
        }
        int i11 = iHighestOneBit << 1;
        if (i11 > 0) {
            return i11;
        }
        return 1073741824;
    }

    public static boolean needsResizing(int i10, int i11, double d) {
        return ((double) i10) > d * ((double) i11) && i11 < 1073741824;
    }

    public static int smear(int i10) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i10) * f17921C1), 15)) * f17922C2);
    }

    public static int smearedHash(@CheckForNull Object obj) {
        return smear(obj == null ? 0 : obj.hashCode());
    }
}
