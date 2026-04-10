package com.faceunity.pta_helper.encode;

/* JADX INFO: loaded from: classes2.dex */
public class EncoderGIF extends SequenceFrame {
    public static final int GifDitherBayer = 2;
    public static final int GifDitherFloydSteinberg = 3;
    public static final int GifDitherM2 = 1;
    public static final int GifDitherNo = 0;
    public static final int GifEncoderKMeans = 2;
    public static final int GifEncoderMedianCut = 1;
    public static final int GifEncoderNeuQuant = 5;
    public static final int GifEncoderOctree = 4;
    public static final int GifEncoderRandom = 3;
    public static final int GifEncoderUniform = 0;
    private static final String TAG = "FaceUnity-helper";

    static {
        System.loadLibrary("FUP2AHelper");
    }

    private native boolean setDither(long j10, int i10);

    private native boolean setEncoder(long j10, int i10);

    private native boolean setImageSizeToComputeColorTable(long j10, int i10, int i11);

    private native boolean setSample(long j10, int i10);

    private native boolean setThreadCount(long j10, int i10);

    public boolean init(String str, int i10, int i11) {
        return init(str, i10, i11, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean setDither(int i10) {
        return setDither(this.encoder, i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean setEncoder(int i10) {
        return setEncoder(this.encoder, i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean setImageSizeToComputeColorTable(int i10, int i11) {
        return setImageSizeToComputeColorTable(this.encoder, i10, i11);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean setSample(int i10) {
        return setSample(this.encoder, i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean setThreadCount(int i10) {
        return setThreadCount(this.encoder, i10);
    }
}
