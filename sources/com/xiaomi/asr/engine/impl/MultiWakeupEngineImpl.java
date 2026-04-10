package com.xiaomi.asr.engine.impl;

import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.android.camera.module.LongExposureModule;
import com.xiaomi.asr.engine.PhraseWakeupResult;
import com.xiaomi.asr.engine.WVPListener;
import com.xiaomi.asr.engine.jni.MultiWakeupEngineInterface;
import com.xiaomi.asr.engine.jni.WakeupInfo;
import com.xiaomi.asr.engine.record.VoiceRecord;
import com.xiaomi.asr.engine.utils.CircleBuffer;
import com.xiaomi.asr.engine.utils.MultiWakeupLog;
import com.xiaomi.asr.engine.utils.SaveVoiceUtil;

/* JADX INFO: loaded from: classes4.dex */
public class MultiWakeupEngineImpl {
    private static final int FEED_RESULT_DETECTED_END = 2;
    private static final int FEED_RESULT_DETECTED_LEVEL_ONE = 1;
    private static final String SDK_VERSION = "wakeup_sdk_202501071636";
    private static final String TAG = "WakeupEngineImpl";
    private static final int WAKEUP_BUFFER_SIZE = 640;
    private static MultiWakeupEngineImpl mInstance;
    private CircleBuffer mCacheData;
    private WVPListener mOutListener;
    private VoiceRecord mVoiceRecord;
    private MultiWakeupEngineInterface mWakeupEngineInterface;
    private Handler mWorkHandler;
    private HandlerThread mWorkHandlerThread;
    private SaveVoiceUtil saveVoiceUtil;
    private boolean init = false;
    private boolean running = false;
    private boolean pause = false;
    private boolean isWakeup = false;
    private boolean saveRecord = false;

    public class HandlerCallback implements Handler.Callback {
        public HandlerCallback() {
        }

        /* JADX WARN: Removed duplicated region for block: B:40:0x011e  */
        @Override // android.os.Handler.Callback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean handleMessage(Message message) {
            MultiWakeupLog.i("start msg.what:" + message.what);
            int i10 = message.what;
            if (i10 == 1) {
                if (MultiWakeupEngineImpl.this.mWakeupEngineInterface.wakeupInit("") == 0) {
                    MultiWakeupEngineImpl.this.init = true;
                }
                if (!MultiWakeupEngineImpl.this.init) {
                    MultiWakeupLog.e("init failed");
                }
                if (MultiWakeupEngineImpl.this.mOutListener != null) {
                    MultiWakeupEngineImpl.this.mOutListener.onInit(MultiWakeupEngineImpl.this.init);
                }
            } else if (i10 != 2) {
                if (i10 == 3) {
                    try {
                        if (MultiWakeupEngineImpl.this.init) {
                            byte[] byteArray = message.getData().getByteArray("data");
                            int i11 = message.arg1;
                            if (MultiWakeupEngineImpl.this.saveRecord) {
                                MultiWakeupEngineImpl.this.saveVoiceUtil.writeFile(byteArray);
                            }
                            WakeupInfo wakeupInfo = new WakeupInfo();
                            MultiWakeupEngineImpl.this.mWakeupEngineInterface.wakeupFeedData(byteArray, i11, 0, wakeupInfo);
                            if (wakeupInfo.wakeup == 2) {
                                MultiWakeupLog.e("Voice wakeup has been successful:" + wakeupInfo.text);
                                MultiWakeupEngineImpl.this.isWakeup = true;
                                if (MultiWakeupEngineImpl.this.mOutListener != null) {
                                    PhraseWakeupResult phraseWakeupResult = new PhraseWakeupResult();
                                    phraseWakeupResult.setVoconWakeupPassed(true);
                                    phraseWakeupResult.setVoconPhrase(wakeupInfo.text);
                                    phraseWakeupResult.setScore(0.0f);
                                    phraseWakeupResult.setAec(false);
                                    MultiWakeupEngineImpl.this.mOutListener.onPhraseSpotted(phraseWakeupResult);
                                }
                            }
                            MultiWakeupEngineImpl.this.mCacheData.writeBuffer(byteArray);
                            if (MultiWakeupEngineImpl.this.mCacheData.isFull()) {
                                MultiWakeupLog.e("MultiWakeupEngineImpl call wakeupReset");
                                MultiWakeupEngineImpl.this.mWakeupEngineInterface.wakeupReset();
                                byte[] buffer = MultiWakeupEngineImpl.this.mCacheData.readBuffer();
                                if (MultiWakeupEngineImpl.this.mOutListener != null) {
                                    int length = buffer.length;
                                    byte[] bArr = new byte[length];
                                    System.arraycopy(buffer, 0, bArr, 0, length);
                                    MultiWakeupEngineImpl.this.mOutListener.onAudioData(bArr);
                                }
                                MultiWakeupEngineImpl.this.mCacheData.reset();
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        MultiWakeupLog.e("case 0x03 process failed !!!");
                        if (MultiWakeupEngineImpl.this.init) {
                        }
                    }
                } else if (i10 != 5) {
                    if (i10 == 6 && MultiWakeupEngineImpl.this.init && MultiWakeupEngineImpl.this.running) {
                        MultiWakeupEngineImpl.this.mVoiceRecord.stopRecord();
                        MultiWakeupEngineImpl.this.running = false;
                    }
                } else if (MultiWakeupEngineImpl.this.init) {
                    if (MultiWakeupEngineImpl.this.running) {
                        MultiWakeupEngineImpl.this.mVoiceRecord.stopRecord();
                        MultiWakeupEngineImpl.this.running = false;
                    }
                    MultiWakeupEngineImpl.this.mWakeupEngineInterface.wakeupDestroy();
                    MultiWakeupEngineImpl.this.init = false;
                    if (MultiWakeupEngineImpl.this.mOutListener != null) {
                        MultiWakeupEngineImpl.this.mOutListener.onRelease();
                    }
                }
            } else if (MultiWakeupEngineImpl.this.init && !MultiWakeupEngineImpl.this.running) {
                MultiWakeupEngineImpl.this.mVoiceRecord.startRecord();
                MultiWakeupEngineImpl.this.running = true;
                MultiWakeupEngineImpl.this.mWakeupEngineInterface.wakeupReset();
            }
            MultiWakeupLog.d("end msg.what:" + message.what);
            return false;
        }
    }

    public class VoiceRecordListener implements VoiceRecord.RecordListener {
        public VoiceRecordListener() {
        }

        @Override // com.xiaomi.asr.engine.record.VoiceRecord.RecordListener
        public void onAudioSessionId(int i10) {
        }

        @Override // com.xiaomi.asr.engine.record.VoiceRecord.RecordListener
        public void onRecordCreateError() {
            MultiWakeupEngineImpl.this.running = false;
            if (MultiWakeupEngineImpl.this.mOutListener != null) {
                MultiWakeupEngineImpl.this.mOutListener.onConflictAudio();
            }
        }

        @Override // com.xiaomi.asr.engine.record.VoiceRecord.RecordListener
        public void onRecordRelease() {
            if (MultiWakeupEngineImpl.this.mOutListener != null) {
                MultiWakeupEngineImpl.this.mOutListener.onStopAudio();
            }
        }

        @Override // com.xiaomi.asr.engine.record.VoiceRecord.RecordListener
        public void onRecording(byte[] bArr, int i10) {
            if (MultiWakeupEngineImpl.this.pause) {
                return;
            }
            byte[] bArr2 = new byte[i10];
            System.arraycopy(bArr, 0, bArr2, 0, i10);
            Message messageObtainMessage = MultiWakeupEngineImpl.this.mWorkHandler.obtainMessage(3);
            Bundle bundle = new Bundle();
            bundle.putByteArray("data", bArr2);
            messageObtainMessage.setData(bundle);
            messageObtainMessage.arg1 = i10;
            MultiWakeupEngineImpl.this.mWorkHandler.sendMessage(messageObtainMessage);
        }

        @Override // com.xiaomi.asr.engine.record.VoiceRecord.RecordListener
        public void onRecordingEnd() {
            if (MultiWakeupEngineImpl.this.saveRecord) {
                MultiWakeupEngineImpl.this.saveVoiceUtil.closeFile();
            }
        }

        @Override // com.xiaomi.asr.engine.record.VoiceRecord.RecordListener
        public void onRecordingFailed() {
            MultiWakeupEngineImpl.this.running = false;
            if (MultiWakeupEngineImpl.this.mOutListener != null) {
                MultiWakeupEngineImpl.this.mOutListener.onConflictAudio();
            }
        }

        @Override // com.xiaomi.asr.engine.record.VoiceRecord.RecordListener
        public void onRecordingStart() {
            if (MultiWakeupEngineImpl.this.mOutListener != null) {
                MultiWakeupEngineImpl.this.mOutListener.onStartAudio();
            }
            if (MultiWakeupEngineImpl.this.saveRecord) {
                MultiWakeupEngineImpl.this.saveVoiceUtil.createFile("record");
            }
        }
    }

    private MultiWakeupEngineImpl() {
        MultiWakeupEngineInterface.loadLibrary("multi-wakeup-engine");
        this.mWakeupEngineInterface = new MultiWakeupEngineInterface();
        VoiceRecord voiceRecord = new VoiceRecord(new VoiceRecordListener());
        this.mVoiceRecord = voiceRecord;
        voiceRecord.setParam(1, 1);
        this.mVoiceRecord.setParam(2, 320);
        this.mVoiceRecord.setParam(0, 16);
        HandlerThread handlerThread = new HandlerThread("wakeup-engine-impl-thread");
        this.mWorkHandlerThread = handlerThread;
        handlerThread.start();
        this.mWorkHandler = new Handler(this.mWorkHandlerThread.getLooper(), new HandlerCallback());
        this.mCacheData = new CircleBuffer(1920000);
        SaveVoiceUtil saveVoiceUtil = new SaveVoiceUtil();
        this.saveVoiceUtil = saveVoiceUtil;
        saveVoiceUtil.setSaveDir("/sdcard/miasr/asr/record");
    }

    public static MultiWakeupEngineImpl getInstance() {
        if (mInstance == null) {
            synchronized (MultiWakeupEngineImpl.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new MultiWakeupEngineImpl();
                    }
                } finally {
                }
            }
        }
        return mInstance;
    }

    public void init() {
        Message messageObtainMessage = this.mWorkHandler.obtainMessage(1);
        MultiWakeupLog.e("MultiWakeupEngineImpl init");
        this.mWorkHandler.sendMessage(messageObtainMessage);
    }

    public void release() {
        MultiWakeupLog.e("MultiWakeupEngineImpl call release, releaseRecordMs:0");
        this.mWorkHandler.sendMessage(this.mWorkHandler.obtainMessage(5));
        this.mWorkHandler.removeMessages(6);
    }

    public void restart() {
        MultiWakeupLog.e("MultiWakeupEngineImpl call restart");
        stop(0L);
        start(LongExposureModule.NEXT_UPDATE_DELAY);
    }

    public void saveRecord(boolean z4, String str) {
        this.saveRecord = z4;
        if (str.isEmpty()) {
            return;
        }
        this.saveVoiceUtil.setSaveDir(str);
    }

    public void setListener(WVPListener wVPListener) {
        this.mOutListener = wVPListener;
    }

    public void start(int i10) {
        MultiWakeupLog.e("MultiWakeupEngineImpl call start, startRecordMs:" + i10);
        if (i10 <= 0) {
            this.mWorkHandler.removeMessages(3);
            this.mWorkHandler.removeMessages(6);
        }
        this.pause = false;
        this.mWorkHandler.sendMessageDelayed(this.mWorkHandler.obtainMessage(2), i10);
    }

    public void stop(long j10) {
        MultiWakeupLog.e("MultiWakeupEngineImpl call stop, stopRecordMs:" + j10);
        this.pause = true;
        this.mWorkHandler.removeMessages(3);
        this.mWorkHandler.removeMessages(2);
        this.mWorkHandler.sendMessageDelayed(this.mWorkHandler.obtainMessage(6), j10);
    }

    public String wakeupVersion() {
        String str;
        if (this.init) {
            str = SDK_VERSION + this.mWakeupEngineInterface.wakeupVersion();
        } else {
            str = "";
        }
        MultiWakeupLog.e("MultiWakeupEngineImpl call wakeupVersion, ver ：" + str);
        return str;
    }
}
