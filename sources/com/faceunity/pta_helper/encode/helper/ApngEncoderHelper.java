package com.faceunity.pta_helper.encode.helper;

import android.util.Log;
import com.faceunity.pta_helper.encode.EncoderAPNG;
import com.faceunity.pta_helper.encode.SequenceFrame;

/* JADX INFO: loaded from: classes2.dex */
public class ApngEncoderHelper extends AbsEncoderHelper {
    private static final String TAG = "ApngEncoderHelper";

    public SequenceFrame startRecord(String str, int i10, int i11) {
        EncoderAPNG encoderAPNG = new EncoderAPNG();
        SequenceFrame sequenceFrameStartRecord = startRecord(str, i10, i11, encoderAPNG);
        if (!encoderAPNG.init(str, i10, i11)) {
            Log.e(TAG, "ApngEncoderHelper init failure");
        }
        return sequenceFrameStartRecord;
    }
}
