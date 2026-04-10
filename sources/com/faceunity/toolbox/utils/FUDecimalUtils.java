package com.faceunity.toolbox.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u0014\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0013\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J%\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0007¢\u0006\u0002\u0010\tJ\u0010\u0010\u0005\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\nH\u0007J\u0010\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u000bH\u0007J\u0010\u0010\u0005\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\fH\u0007J\u001c\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007J\u0018\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u0013H\u0007J\u001c\u0010\u0014\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000bH\u0007J\u0018\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H\u0007R\u0012\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/faceunity/toolbox/utils/FUDecimalUtils;", "", "()V", "THRESHOLD", "", "copyArray", "", "", "array", "([Ljava/lang/String;)[Ljava/lang/String;", "", "", "", "doubleArrayEquals", "", "a", "", "b", "doubleEquals", "", "floatArrayEquals", "floatEquals", "lib_toolbox_release"}, k = 1, mv = {1, 1, 15})
public final class FUDecimalUtils {
    public static final FUDecimalUtils INSTANCE = new FUDecimalUtils();
    public static float THRESHOLD = 0.001f;

    private FUDecimalUtils() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final String[] copyArray(String[] array) {
        l.g(array, "array");
        String[] strArr = new String[array.length];
        System.arraycopy(array, 0, strArr, 0, array.length);
        return strArr;
    }

    public static final boolean doubleArrayEquals(double[] a10, double[] b) {
        if (a10 == null && b == null) {
            return true;
        }
        if (a10 == null || b == null || a10.length != b.length) {
            return false;
        }
        int length = a10.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (!doubleEquals(a10[i10], b[i10])) {
                return false;
            }
        }
        return true;
    }

    public static final boolean doubleEquals(double a10, double b) {
        return Math.abs(a10 - b) < ((double) THRESHOLD);
    }

    public static final boolean floatArrayEquals(float[] a10, float[] b) {
        if (a10 == null && b == null) {
            return true;
        }
        if (a10 == null || b == null || a10.length != b.length) {
            return false;
        }
        int length = a10.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (!floatEquals(a10[i10], b[i10])) {
                return false;
            }
        }
        return true;
    }

    public static final boolean floatEquals(float a10, float b) {
        return Math.abs(a10 - b) < THRESHOLD;
    }

    public static final float[] copyArray(float[] array) {
        l.g(array, "array");
        float[] fArr = new float[array.length];
        System.arraycopy(array, 0, fArr, 0, array.length);
        return fArr;
    }

    public static final int[] copyArray(int[] array) {
        l.g(array, "array");
        int[] iArr = new int[array.length];
        System.arraycopy(array, 0, iArr, 0, array.length);
        return iArr;
    }

    public static final byte[] copyArray(byte[] array) {
        l.g(array, "array");
        byte[] bArr = new byte[array.length];
        System.arraycopy(array, 0, bArr, 0, array.length);
        return bArr;
    }
}
