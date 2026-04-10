package com.faceunity.pta_helper.encode.helper;

import android.util.Log;
import com.faceunity.pta_helper.encode.EncoderGIF;
import com.faceunity.pta_helper.encode.SequenceFrame;

/* JADX INFO: loaded from: classes2.dex */
public class GifEncoderHelper extends AbsEncoderHelper {
    private static final String TAG = "GifEncoderHelper";

    public boolean setDither(SequenceFrame sequenceFrame, int i10) {
        return ((EncoderGIF) sequenceFrame).setDither(i10);
    }

    public boolean setEncoder(SequenceFrame sequenceFrame, int i10) {
        return ((EncoderGIF) sequenceFrame).setEncoder(i10);
    }

    public boolean setImageSizeToComputeColorTable(SequenceFrame sequenceFrame, int i10, int i11) {
        return ((EncoderGIF) sequenceFrame).setImageSizeToComputeColorTable(i10, i11);
    }

    public boolean setSample(SequenceFrame sequenceFrame, int i10) {
        return ((EncoderGIF) sequenceFrame).setSample(i10);
    }

    public boolean setThreadCount(SequenceFrame sequenceFrame, int i10) {
        return ((EncoderGIF) sequenceFrame).setThreadCount(i10);
    }

    public SequenceFrame startRecord(String str, int i10, int i11) {
        EncoderGIF encoderGIF = new EncoderGIF();
        SequenceFrame sequenceFrameStartRecord = startRecord(str, i10, i11, encoderGIF);
        if (!encoderGIF.init(str, i10, i11)) {
            Log.e(TAG, "GifEncoderHelper init failure");
        }
        return sequenceFrameStartRecord;
    }
}
