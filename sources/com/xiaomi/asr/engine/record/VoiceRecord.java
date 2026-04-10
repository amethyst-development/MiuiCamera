package com.xiaomi.asr.engine.record;

import A.Q;
import android.annotation.SuppressLint;
import android.media.AudioRecord;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Process;
import android.util.Log;
import com.google.android.exoplayer2.audio.AacUtil;
import com.xiaomi.asr.engine.utils.MultiWakeupLog;
import org.apache.poi.hssf.record.BOFRecord;

/* JADX INFO: loaded from: classes4.dex */
public class VoiceRecord {
    public static final int PARAM_KEY_SET_AUDIO_SOURCE = 1;
    public static final int PARAM_KEY_SET_CHANNEL = 0;
    public static final int PARAM_KEY_SET_ENCODING_BITS = 4;
    public static final int PARAM_KEY_SET_PRINT_LOG = 5;
    public static final int PARAM_KEY_SET_RECORD_BUFFER_SIZE = 2;
    public static final int PARAM_KEY_SET_SAMPLE_RATE = 3;
    private static final String TAG = "VoiceRecord";
    private Handler mHandler;
    private HandlerThread mHandlerThread;
    private RecordListener mListener;
    private RecordingRunnable mRecordThread;
    private int mChannels = 16;
    private int mAudioSource = 1;
    private int mRecordBufferSize = BOFRecord.VERSION;
    private int mSampleRate = AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND;
    private int mAudioEncodingBits = 2;
    protected Object syncObj = new Object();
    private volatile int mRecordTaskType = 0;
    private Runnable mStartNewTask = new Runnable() { // from class: com.xiaomi.asr.engine.record.VoiceRecord.1
        @Override // java.lang.Runnable
        public void run() {
            RecorderSynchronizer.getInstance().stop();
            try {
                RecorderSynchronizer.getInstance().getCountDownLatch().await();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            if (VoiceRecord.this.mRecordTaskType > 0) {
                VoiceRecord.this.startRecordImp();
            }
        }
    };

    public interface RecordListener {
        void onAudioSessionId(int i10);

        void onRecordCreateError();

        void onRecordRelease();

        void onRecording(byte[] bArr, int i10);

        void onRecordingEnd();

        void onRecordingFailed();

        void onRecordingStart();
    }

    public class RecordingRunnable implements Runnable {
        private AudioRecord mAudioRecord;
        private boolean mIsEnd;
        private boolean mIsExit;

        @SuppressLint({"MissingPermission"})
        private boolean init() {
            MultiWakeupLog.e("VoiceRecord: init start");
            try {
                if (this.mIsEnd) {
                    if (VoiceRecord.this.mListener != null) {
                        VoiceRecord.this.mListener.onRecordingEnd();
                    }
                    MultiWakeupLog.e("VoiceRecord: The user set up stop");
                    return false;
                }
                int minBufferSize = AudioRecord.getMinBufferSize(VoiceRecord.this.mSampleRate, VoiceRecord.this.mChannels, VoiceRecord.this.mAudioEncodingBits) * 4;
                if (minBufferSize < 0) {
                    MultiWakeupLog.e("VoiceRecord: AudioRecord call getMinBufferSize < 0");
                    VoiceRecord.this.onAudioRecordFail();
                    return false;
                }
                if (this.mAudioRecord == null) {
                    this.mAudioRecord = new AudioRecord(VoiceRecord.this.mAudioSource, VoiceRecord.this.mSampleRate, VoiceRecord.this.mChannels, VoiceRecord.this.mAudioEncodingBits, minBufferSize);
                    MultiWakeupLog.e("mAudioSource:" + VoiceRecord.this.mAudioSource + ", mSampleRate:" + VoiceRecord.this.mSampleRate + ", mChannels:" + VoiceRecord.this.mChannels + ", mAudioEncodingBits:" + VoiceRecord.this.mAudioEncodingBits + ", mRecordBufferSize:" + VoiceRecord.this.mRecordBufferSize + ", mixRecordBufferSize:" + minBufferSize);
                    if (VoiceRecord.this.mListener != null) {
                        VoiceRecord.this.mListener.onAudioSessionId(this.mAudioRecord.getAudioSessionId());
                    }
                }
                if (this.mAudioRecord.getState() == 1) {
                    return true;
                }
                MultiWakeupLog.e("AudioRecord state is not correct");
                VoiceRecord.this.onAudioRecordFail();
                return false;
            } catch (Exception e) {
                e.printStackTrace();
                MultiWakeupLog.e("VoiceRecord: init Exception");
                VoiceRecord.this.onAudioRecordFail();
                return false;
            }
        }

        private void releaseAudioRecordImp() {
            StringBuilder sb2 = new StringBuilder("VoiceRecord mAudioSource stopAudioRecordImp is not null: ");
            sb2.append(this.mAudioRecord != null);
            MultiWakeupLog.e(sb2.toString());
            AudioRecord audioRecord = this.mAudioRecord;
            if (audioRecord != null) {
                audioRecord.stop();
                this.mAudioRecord.release();
                this.mAudioRecord = null;
            }
            MultiWakeupLog.e("VoiceRecord mAudioSource stopAudioRecordImp over");
        }

        private boolean startup() {
            Log.d(VoiceRecord.TAG, "startup");
            this.mIsExit = false;
            if (this.mIsEnd) {
                if (VoiceRecord.this.mListener != null) {
                    VoiceRecord.this.mListener.onRecordingEnd();
                }
                Log.d(VoiceRecord.TAG, "The user set up stop");
                return false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.mAudioRecord.getState() != 1) {
                Log.e(VoiceRecord.TAG, "start Recording failed");
                VoiceRecord.this.onAudioRecordFail();
                return false;
            }
            try {
                Log.d(VoiceRecord.TAG, "start Recording");
                this.mAudioRecord.startRecording();
                if (this.mAudioRecord.getRecordingState() == 3) {
                    Log.d(VoiceRecord.TAG, Q.d(System.currentTimeMillis(), jCurrentTimeMillis, new StringBuilder("start recording deltaTime = ")));
                    return true;
                }
                Log.e(VoiceRecord.TAG, "AudioRecord recordingState is not correct");
                VoiceRecord.this.onAudioRecordFail();
                return false;
            } catch (Exception e) {
                e.printStackTrace();
                Log.e(VoiceRecord.TAG, "start Recording failed");
                VoiceRecord.this.onAudioRecordFail();
                return false;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Process.setThreadPriority(-19);
            RecorderSynchronizer.getInstance().start();
            if (!init()) {
                RecorderSynchronizer.getInstance().stop();
                RecorderSynchronizer.getInstance().countDown();
                MultiWakeupLog.e("VoiceRecord: init fail");
                return;
            }
            MultiWakeupLog.e("VoiceRecord: init suc , start Recording");
            try {
                byte[] bArr = new byte[VoiceRecord.this.mRecordBufferSize];
                MultiWakeupLog.e("mRecordBufferSize: " + VoiceRecord.this.mRecordBufferSize);
                if (startup()) {
                    if (VoiceRecord.this.mListener != null) {
                        VoiceRecord.this.mListener.onRecordingStart();
                    }
                    while (!this.mIsExit) {
                        int i10 = this.mAudioRecord.read(bArr, 0, VoiceRecord.this.mRecordBufferSize);
                        if (i10 == -3) {
                            MultiWakeupLog.e("read() returned AudioRecord.ERROR_INVALID_OPERATION");
                            throw new IllegalStateException("read() returned AudioRecord.ERROR_INVALID_OPERATION");
                        }
                        if (i10 == -2) {
                            MultiWakeupLog.e("read() returned AudioRecord.ERROR_BAD_VALUE");
                            throw new IllegalStateException("read() returned AudioRecord.ERROR_BAD_VALUE");
                        }
                        synchronized (VoiceRecord.this.syncObj) {
                            try {
                                if (VoiceRecord.this.mListener != null) {
                                    VoiceRecord.this.mListener.onRecording(bArr, i10);
                                }
                                if (this.mIsEnd) {
                                    MultiWakeupLog.e("VoiceRecord onRecordingEnd ");
                                    this.mIsExit = true;
                                }
                            } finally {
                            }
                        }
                    }
                    if (VoiceRecord.this.mListener != null) {
                        VoiceRecord.this.mListener.onRecordingEnd();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                MultiWakeupLog.e("VoiceRecord recording Exception");
                VoiceRecord.this.mRecordThread = null;
                if (VoiceRecord.this.mListener != null) {
                    VoiceRecord.this.mListener.onRecordingFailed();
                }
            }
            if (this.mAudioRecord != null) {
                synchronized (VoiceRecord.this.syncObj) {
                    try {
                        releaseAudioRecordImp();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        this.mAudioRecord = null;
                    }
                }
            }
            MultiWakeupLog.e("VoiceRecord RecordingRunnable is exit");
            RecorderSynchronizer.getInstance().stop();
            RecorderSynchronizer.getInstance().countDown();
            if (VoiceRecord.this.mListener != null) {
                VoiceRecord.this.mListener.onRecordRelease();
            }
        }

        public void stop() {
            synchronized (VoiceRecord.this.syncObj) {
                this.mIsEnd = true;
                MultiWakeupLog.e("VoiceRecord:stop");
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private RecordingRunnable() {
            this.mAudioRecord = null;
            this.mIsEnd = false;
            this.mIsExit = false;
        }
    }

    public VoiceRecord(RecordListener recordListener) {
        this.mListener = recordListener;
        HandlerThread handlerThread = new HandlerThread(TAG);
        this.mHandlerThread = handlerThread;
        handlerThread.start();
        this.mHandler = new Handler(this.mHandlerThread.getLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAudioRecordFail() {
        MultiWakeupLog.e("onAudioRecordFail");
        this.mRecordThread = null;
        RecordListener recordListener = this.mListener;
        if (recordListener != null) {
            recordListener.onRecordCreateError();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startRecordImp() {
        MultiWakeupLog.d("startRecordImp");
        try {
            if (this.mRecordThread != null) {
                MultiWakeupLog.d("record already start");
            } else {
                this.mRecordThread = new RecordingRunnable();
                new Thread(this.mRecordThread).start();
            }
        } catch (IllegalStateException e) {
            e.printStackTrace();
            RecordListener recordListener = this.mListener;
            if (recordListener != null) {
                recordListener.onRecordCreateError();
                this.mRecordThread = null;
            }
        }
    }

    public int getParamValue(int i10) {
        if (i10 == 0) {
            return this.mChannels;
        }
        if (i10 == 1) {
            return this.mAudioSource;
        }
        if (i10 == 2) {
            return this.mRecordBufferSize;
        }
        if (i10 == 3) {
            return this.mSampleRate;
        }
        if (i10 != 4) {
            return -1;
        }
        return this.mAudioEncodingBits;
    }

    public void setParam(int i10, int i11) {
        if (i10 == 0) {
            this.mChannels = i11;
            return;
        }
        if (i10 == 1) {
            this.mAudioSource = i11;
            return;
        }
        if (i10 == 2) {
            this.mRecordBufferSize = i11;
        } else if (i10 == 3) {
            this.mSampleRate = i11;
        } else {
            if (i10 != 4) {
                return;
            }
            this.mAudioEncodingBits = i11;
        }
    }

    public void startRecord() {
        MultiWakeupLog.d("startRecord");
        this.mRecordTaskType = 1;
        this.mHandler.removeCallbacks(this.mStartNewTask);
        this.mHandler.post(this.mStartNewTask);
    }

    public void stopRecord() {
        MultiWakeupLog.d("startRecordImp");
        this.mRecordTaskType = 0;
        this.mHandler.removeCallbacks(this.mStartNewTask);
        stopRecordImp();
    }

    public void stopRecordImp() {
        MultiWakeupLog.d("stopRecordImp");
        if (this.mRecordThread != null) {
            MultiWakeupLog.d("stopRecord");
            this.mRecordThread.stop();
            this.mRecordThread = null;
        }
    }
}
