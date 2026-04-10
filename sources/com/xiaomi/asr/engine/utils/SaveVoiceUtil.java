package com.xiaomi.asr.engine.utils;

import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Calendar;

/* JADX INFO: loaded from: classes4.dex */
public class SaveVoiceUtil {
    private static String RECORD_DIR = "/sdcard/miasr/voiceprint/record";
    private static final String TAG = "SaveVoiceUtil";
    private FileOutputStream mOutputStream;
    private Handler mSaveHandle;
    private HandlerThread mSaveThread;

    public class SaveVoiceCallback implements Handler.Callback {
        public SaveVoiceCallback() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                if (!SaveVoiceUtil.this.checkAndCreateDir(SaveVoiceUtil.RECORD_DIR)) {
                    return false;
                }
                try {
                    SaveVoiceUtil.this.mOutputStream = new FileOutputStream(SaveVoiceUtil.RECORD_DIR + "/" + SaveVoiceUtil.this.getCurrentTime() + "_" + ((String) message.obj) + ".cmvn");
                    return false;
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                    Log.e(SaveVoiceUtil.TAG, "create error:" + e.getMessage());
                    return false;
                }
            }
            if (i10 == 2) {
                byte[] byteArray = message.getData().getByteArray("data");
                if (SaveVoiceUtil.this.mOutputStream == null) {
                    return false;
                }
                try {
                    SaveVoiceUtil.this.mOutputStream.write(byteArray);
                    return false;
                } catch (IOException e2) {
                    e2.printStackTrace();
                    Log.e(SaveVoiceUtil.TAG, "write error:" + e2.getMessage());
                    return false;
                }
            }
            if (i10 != 3 || SaveVoiceUtil.this.mOutputStream == null) {
                return false;
            }
            try {
                SaveVoiceUtil.this.mOutputStream.close();
                SaveVoiceUtil.this.mOutputStream = null;
                return false;
            } catch (IOException e4) {
                e4.printStackTrace();
                Log.e(SaveVoiceUtil.TAG, "close error:" + e4.getMessage());
                return false;
            }
        }
    }

    public SaveVoiceUtil() {
        HandlerThread handlerThread = new HandlerThread("save_voice");
        this.mSaveThread = handlerThread;
        handlerThread.start();
        this.mSaveHandle = new Handler(this.mSaveThread.getLooper(), new SaveVoiceCallback());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkAndCreateDir(String str) {
        File file = new File(str);
        if (file.exists()) {
            return true;
        }
        return file.mkdirs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getCurrentTime() {
        Calendar calendar = Calendar.getInstance();
        int i10 = calendar.get(1);
        int i11 = calendar.get(2);
        int i12 = calendar.get(5);
        int i13 = calendar.get(11);
        int i14 = calendar.get(12);
        int i15 = calendar.get(13);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(i10);
        stringBuffer.append("-");
        stringBuffer.append(i11 + 1);
        stringBuffer.append("-");
        stringBuffer.append(i12);
        stringBuffer.append("-");
        stringBuffer.append(i13);
        stringBuffer.append("-");
        stringBuffer.append(i14);
        stringBuffer.append("-");
        stringBuffer.append(i15);
        return stringBuffer.toString();
    }

    public void closeFile() {
        this.mSaveHandle.sendMessage(this.mSaveHandle.obtainMessage(3));
    }

    public void createFile(String str) {
        Message messageObtainMessage = this.mSaveHandle.obtainMessage(1);
        messageObtainMessage.obj = str;
        this.mSaveHandle.sendMessage(messageObtainMessage);
    }

    public void setSaveDir(String str) {
        RECORD_DIR = str;
    }

    public void writeFile(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        Message messageObtainMessage = this.mSaveHandle.obtainMessage(2);
        Bundle bundle = new Bundle();
        bundle.putByteArray("data", bArr);
        messageObtainMessage.setData(bundle);
        this.mSaveHandle.sendMessage(messageObtainMessage);
    }
}
