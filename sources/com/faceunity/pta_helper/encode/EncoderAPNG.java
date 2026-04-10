package com.faceunity.pta_helper.encode;

/* JADX INFO: loaded from: classes2.dex */
public class EncoderAPNG extends SequenceFrame {
    private static final String TAG = "FaceUnity-helper";

    static {
        System.loadLibrary("FUP2AHelper");
    }

    public boolean init(String str, int i10, int i11) {
        return init(str, i10, i11, 1);
    }
}
