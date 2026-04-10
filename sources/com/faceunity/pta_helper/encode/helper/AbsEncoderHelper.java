package com.faceunity.pta_helper.encode.helper;

import A.M;
import android.util.Log;
import com.faceunity.pta_helper.encode.RecordListener;
import com.faceunity.pta_helper.encode.SequenceFrame;
import com.faceunity.pta_helper.texture.TextureReader;
import java.io.File;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbsEncoderHelper {
    private static final String BUNDLE_KEY_BUFFER_PTR = "bundle_key_buffer_ptr";
    private static final String TAG = "AbsEncoderHelper";
    private static final int WHAT_CODE_CANCEL = 3;
    private static final int WHAT_CODE_ENCODER = 1;
    private static final int WHAT_CODE_END = 2;
    private int height;
    private RecordListener recordListener;
    private int width;
    private int fps = 0;
    private long lastEncodeTime = 0;
    private AtomicInteger taskIndex = new AtomicInteger(0);
    private Deque<EncoderPartner> encoderPartnerDeque = new LinkedBlockingDeque();

    public static class EncoderPartner {
        private String filePath;
        private AtomicBoolean isCancel = new AtomicBoolean(false);
        private SequenceFrame sequenceFrame;
        private TextureReader textureReader;

        public EncoderPartner(SequenceFrame sequenceFrame, TextureReader textureReader, String str) {
            this.sequenceFrame = sequenceFrame;
            this.textureReader = textureReader;
            this.filePath = str;
        }
    }

    private void recordCancel(EncoderPartner encoderPartner) {
        encoderPartner.sequenceFrame.release();
        encoderPartner.textureReader.release();
        RecordListener recordListener = this.recordListener;
        if (recordListener != null) {
            recordListener.onRecoreCancel();
        }
        Log.i(TAG, "gif cancel record end");
        Deque<EncoderPartner> deque = this.encoderPartnerDeque;
        if (deque != null) {
            deque.remove(encoderPartner);
        }
    }

    private void recordEnd(EncoderPartner encoderPartner) {
        if (encoderPartner.isCancel.get()) {
            Log.i(TAG, "gif cancel record end");
            return;
        }
        encoderPartner.sequenceFrame.release();
        encoderPartner.textureReader.release();
        String str = TAG;
        Log.i(str, "release gif record end");
        if (encoderPartner.isCancel.get()) {
            File file = new File(encoderPartner.filePath);
            if (file.exists()) {
                file.delete();
                Log.i(str, "release gif file cancel and delete file");
            } else {
                Log.i(str, "release gif file is not file");
            }
        } else if (this.recordListener != null) {
            Log.i(str, "release gif file OnRecordEnd");
            this.recordListener.onRecoreEnd(encoderPartner.filePath);
        }
        Deque<EncoderPartner> deque = this.encoderPartnerDeque;
        if (deque != null) {
            deque.remove(encoderPartner);
        }
    }

    private void recordFrame(EncoderPartner encoderPartner, long j10) {
        if (this.fps > 0) {
            encoderPartner.sequenceFrame.encodeFrame(j10, (int) (1000.0d / ((double) this.fps)));
            encoderPartner.textureReader.releaseReadBuffer(j10);
            return;
        }
        long jNanoTime = System.nanoTime() / 1000000;
        if (this.lastEncodeTime == 0) {
            this.lastEncodeTime = jNanoTime;
        }
        encoderPartner.sequenceFrame.encodeFrame(j10, (int) (jNanoTime - this.lastEncodeTime));
        encoderPartner.textureReader.releaseReadBuffer(j10);
        this.lastEncodeTime = jNanoTime;
    }

    public void cancel(SequenceFrame sequenceFrame) {
        Deque<EncoderPartner> deque;
        String str = TAG;
        Log.i(str, "cancel : Cancel task");
        if (sequenceFrame == null || (deque = this.encoderPartnerDeque) == null) {
            StringBuilder sb2 = new StringBuilder("cancel : Failed to cancel the task，sequenceFrame null empty =");
            sb2.append(sequenceFrame == null);
            sb2.append(", encoderPartnerDeque is null = ");
            sb2.append(this.encoderPartnerDeque == null);
            Log.i(str, sb2.toString());
            return;
        }
        if (deque.isEmpty()) {
            Log.i(str, "cancel : Failed to cancel the task，encoderPartnerDeque is empty");
            return;
        }
        for (EncoderPartner encoderPartner : this.encoderPartnerDeque) {
            if (encoderPartner.sequenceFrame == sequenceFrame) {
                encoderPartner.isCancel.set(false);
                recordCancel(encoderPartner);
                return;
            }
        }
    }

    public void encodeFrame(int i10, float[] fArr, float[] fArr2) {
        Deque<EncoderPartner> deque = this.encoderPartnerDeque;
        if (deque == null) {
            Log.i(TAG, "encoderPartnerDeque == null");
            return;
        }
        EncoderPartner encoderPartnerPeekLast = deque.peekLast();
        if (encoderPartnerPeekLast == null || encoderPartnerPeekLast.textureReader == null) {
            return;
        }
        recordFrame(encoderPartnerPeekLast, encoderPartnerPeekLast.textureReader.readBuffer(i10, fArr, fArr2, true));
    }

    public void release() {
        Deque<EncoderPartner> deque = this.encoderPartnerDeque;
        if (deque == null || deque.isEmpty()) {
            return;
        }
        this.recordListener = null;
        this.encoderPartnerDeque.clear();
    }

    public void setFps(int i10) {
        this.fps = i10;
    }

    public void setRecordListener(RecordListener recordListener) {
        this.recordListener = recordListener;
    }

    public SequenceFrame startRecord(String str, int i10, int i11, SequenceFrame sequenceFrame) {
        this.width = i10;
        this.height = i11;
        String str2 = TAG;
        StringBuilder sbH = M.h("startRecord : resultPath = ", str, ", width = ", i10, ",height = ");
        sbH.append(i11);
        sbH.append(",taskIndex = ");
        sbH.append(this.taskIndex.get());
        Log.i(str2, sbH.toString());
        TextureReader textureReader = new TextureReader();
        if (!textureReader.init(i10, i11)) {
            Log.e(str2, "textureReader init failure");
        }
        this.encoderPartnerDeque.add(new EncoderPartner(sequenceFrame, textureReader, str));
        return sequenceFrame;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void staskEnd() {
        Log.i(TAG, "staskEnd : task end");
        staskEnd(null);
    }

    public void staskEnd(SequenceFrame sequenceFrame) {
        EncoderPartner encoderPartnerPeekFirst;
        Deque<EncoderPartner> deque = this.encoderPartnerDeque;
        if (deque == null || deque.isEmpty()) {
            Log.i(TAG, "staskEnd : encoderPartnerDeque is empty");
            return;
        }
        if (sequenceFrame == null) {
            encoderPartnerPeekFirst = this.encoderPartnerDeque.peekFirst();
            if (encoderPartnerPeekFirst != null) {
                sequenceFrame = encoderPartnerPeekFirst.sequenceFrame;
            }
        } else {
            Iterator<EncoderPartner> it = this.encoderPartnerDeque.iterator();
            while (true) {
                if (!it.hasNext()) {
                    encoderPartnerPeekFirst = null;
                    break;
                }
                EncoderPartner next = it.next();
                if (next.sequenceFrame == sequenceFrame) {
                    encoderPartnerPeekFirst = next;
                    break;
                }
            }
        }
        if (sequenceFrame != null && encoderPartnerPeekFirst != null) {
            recordEnd(encoderPartnerPeekFirst);
        } else {
            Log.i(TAG, "staskEnd : sequenceFrame or encoderPartner is null");
        }
    }
}
