package com.miui.extravideo.interpolation;

import A.M;
import com.android.camera.log.Log;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
class InterpolatorJNI {
    public static final int RGBA8888 = 2;
    public static final int YUV420SP = 0;
    public static final int YVU420SP = 1;
    private String failureCode;
    private long handler = 0;
    private ArrayList<TypicalMotion> motionList = new ArrayList<>();
    private final int MOTION_LIST_MAX_NUM = 30;
    private TypicalMotion motionAve = new TypicalMotion();

    public static class Params {
        public int accuracy;
        public int mult;
    }

    static {
        System.loadLibrary("video_extra_interpolator");
    }

    private final native int finishJNI(long j10);

    private final native int getDefaultParamsJNI(long j10, Params params);

    private final native ByteBuffer getImageBufferJNI(long j10, int i10, int i11);

    private final native int getImageIndexJNI(long j10, int[] iArr);

    public static final native String getVersion();

    private final native long initializeJNI(int i10, int i11, int i12, int i13, int i14);

    private final native int processJNI(long j10, byte[] bArr, int i10, int i11, int[] iArr, double[] dArr, boolean z4);

    private final native int setDividePositionJNI(long j10, int i10);

    private final native int startJNI(long j10);

    public void clearMotion() {
        TypicalMotion typicalMotion = this.motionAve;
        typicalMotion.f18088y = 0.0d;
        typicalMotion.f18087x = 0.0d;
        this.motionList.clear();
    }

    public void finalize() {
        long j10 = this.handler;
        if (j10 != 0) {
            finishJNI(j10);
        }
    }

    public void finish() {
        long j10 = this.handler;
        if (j10 != 0) {
            this.handler = 0L;
            finishJNI(j10);
        }
    }

    public int getDefaultParams(Params params) {
        return getDefaultParamsJNI(0L, params);
    }

    public String getFailureCode() {
        return this.failureCode;
    }

    public ByteBuffer getImageBuffer(int i10, int i11) {
        long j10 = this.handler;
        if (j10 != 0) {
            return getImageBufferJNI(j10, i10, i11);
        }
        return null;
    }

    public int getImageIndex(int[] iArr) {
        long j10 = this.handler;
        if (j10 != 0) {
            return getImageIndexJNI(j10, iArr);
        }
        return -1;
    }

    public double getMotionX() {
        return this.motionAve.f18087x;
    }

    public double getMotionY() {
        return this.motionAve.f18088y;
    }

    public int initialize(int i10, int i11, int i12, int i13, int i14) {
        long jInitializeJNI = initializeJNI(i10, i11, i12, i13, i14);
        this.handler = jInitializeJNI;
        int i15 = jInitializeJNI == 0 ? Integer.MIN_VALUE : 0;
        this.failureCode = "";
        Log.i("FN_FF", "version = " + getVersion(), new Object[0]);
        return i15;
    }

    public int process(byte[] bArr, int i10, int i11, boolean z4) {
        if (this.handler == 0) {
            return -2147483646;
        }
        int[] iArr = new int[1];
        long jNanoTime = System.nanoTime();
        int iProcessJNI = processJNI(this.handler, bArr, i10, i11, iArr, new double[2], z4);
        StringBuilder sb2 = new StringBuilder("processJNI diff = ");
        sb2.append((System.nanoTime() - jNanoTime) / 1000000.0d);
        sb2.append(", skip_engine_process=");
        sb2.append(z4);
        Log.i("FN_FF", M.g(sb2, ", index=", i10), new Object[0]);
        int i12 = iArr[0];
        if (i12 == 1) {
            this.failureCode = "Local motion";
            return iProcessJNI;
        }
        if (i12 == 2) {
            this.failureCode = "Global motion";
            return iProcessJNI;
        }
        if (i12 != 4) {
            this.failureCode = "";
            return iProcessJNI;
        }
        this.failureCode = "Scene change";
        return iProcessJNI;
    }

    public int setDividePosition(int i10) {
        long j10 = this.handler;
        if (j10 != 0) {
            return setDividePositionJNI(j10, i10);
        }
        return -2147483646;
    }

    public int start() {
        if (this.handler == 0) {
            return -2147483646;
        }
        clearMotion();
        return startJNI(this.handler);
    }

    public class TypicalMotion {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public double f18087x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public double f18088y;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public TypicalMotion(double d, double d10) {
            this.f18087x = d;
            this.f18088y = d10;
        }

        public TypicalMotion() {
            this.f18087x = 0.0d;
            this.f18088y = 0.0d;
        }
    }
}
