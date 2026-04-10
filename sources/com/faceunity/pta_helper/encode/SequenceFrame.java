package com.faceunity.pta_helper.encode;

/* JADX INFO: loaded from: classes2.dex */
public class SequenceFrame {
    public static final int EncoderTypeAPNG = 1;
    public static final int EncoderTypeGIF = 0;
    private static final String TAG = "FaceUnity-helper";
    protected long encoder = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected int f17511w = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected int f17510h = 0;

    static {
        System.loadLibrary("FUP2AHelper");
    }

    private native void cancelEncoder(long j10);

    private native long createEncoder(int i10, int i11, int i12, String str);

    private native void encodeFrame(long j10, long j11, int i10);

    private native void encodeFrame(long j10, byte[] bArr, int i10);

    private native void releaseEncoder(long j10);

    public void cancel() {
        long j10 = this.encoder;
        if (j10 != 0) {
            cancelEncoder(j10);
            this.encoder = 0L;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void encodeFrame(long j10, int i10) {
        encodeFrame(this.encoder, j10, i10);
    }

    public boolean init(String str, int i10, int i11, int i12) {
        long jCreateEncoder = createEncoder(i12, i10, i11, str);
        this.encoder = jCreateEncoder;
        return jCreateEncoder != 0;
    }

    public void release() {
        long j10 = this.encoder;
        if (j10 != 0) {
            releaseEncoder(j10);
            this.encoder = 0L;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void encodeFrame(byte[] bArr, int i10) {
        encodeFrame(this.encoder, bArr, i10);
    }
}
