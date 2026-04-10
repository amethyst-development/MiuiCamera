package com.xiaomi.camera.mivi.qcom;

import android.content.Context;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.xiaomi.camera.imagecodec.impl.VirtualCameraReprocessor;
import com.xiaomi.camera.mivi.MIVISDKConfig;
import com.xiaomi.camera.mivi.qcom.ICameraImageReceiver;
import com.xiaomi.camera.mivi.qcom.bean.RequestData;
import com.xiaomi.camera.mivi.util.LogPrefixUtil;
import com.xiaomi.onetrack.util.ab;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class ImageReceiverFactory {
    public static final int MAX_RECEIVERS_COUNT = 2;
    private static final String TAG = "ImageReceiverFactory";
    private final Object mLock;
    private final List<ICameraImageReceiver> mMockCameraReceiverList;
    private final List<RequestData> mPendingRequestDataList;
    private final ICameraImageReceiver.StateCallback mReceiverCallback;

    @JacocoForceIgnore
    public static class Holder {
        public static ImageReceiverFactory INSTANCE = new ImageReceiverFactory(0);

        private Holder() {
        }
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:1) call: com.xiaomi.camera.mivi.qcom.ImageReceiverFactory.<init>():void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ ImageReceiverFactory(int i10) {
        this();
    }

    public static ImageReceiverFactory getInstance() {
        return Holder.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0062 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[LOOP:0: B:5:0x000b->B:31:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean request(RequestData requestData, String str) {
        boolean z4;
        synchronized (this.mLock) {
            try {
                Iterator<ICameraImageReceiver> it = this.mMockCameraReceiverList.iterator();
                z4 = false;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ICameraImageReceiver next = it.next();
                    if (next.isRequestDataMatch(requestData)) {
                        Log.d(TAG, str + "request: submit to a matched cameraImageReceiver: " + next, new Object[0]);
                    } else if (!next.isWorking()) {
                        Log.d(TAG, str + "request: submit to a idle cameraImageReceiver: " + next, new Object[0]);
                    } else if (!z4) {
                        next.request(requestData, str);
                        break;
                    }
                    z4 = true;
                    if (!z4) {
                    }
                }
                if (z4) {
                    Log.i(TAG, LogPrefixUtil.getPrefix("CAPTURE", 10, requestData.getImageName()) + "request: " + z4 + "; frameNumber:" + requestData.getFrameNumber() + "; TimestampUs:" + requestData.getTimestampUs(), new Object[0]);
                } else {
                    Log.e(TAG, str + "mockCamera unprepared", new Object[0]);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z4;
    }

    public String getMockCameraInfo() {
        StringBuilder sb2 = new StringBuilder();
        synchronized (this.mLock) {
            try {
                if (!this.mMockCameraReceiverList.isEmpty()) {
                    boolean z4 = true;
                    for (ICameraImageReceiver iCameraImageReceiver : this.mMockCameraReceiverList) {
                        if (z4) {
                            z4 = false;
                        } else {
                            sb2.append(", ");
                        }
                        sb2.append(iCameraImageReceiver.getMockCameraSizeInfo());
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return "[" + ((Object) sb2) + "]";
    }

    public boolean init(Context context, int i10, ICameraImageReceiver.RequestCallback requestCallback) {
        synchronized (this.mLock) {
            try {
                List<String> mockCameraIds = MIVISDKConfig.getInstance().getMockCameraIds();
                List<String> virtualCameraIds = MIVISDKConfig.getInstance().getVirtualCameraIds();
                if (virtualCameraIds != null && virtualCameraIds.size() == 2) {
                    String str = virtualCameraIds.get(0);
                    String str2 = virtualCameraIds.get(1);
                    Log.i(TAG, "init: virtualCameraId: [" + str + ab.b + str2 + "]", new Object[0]);
                    if (!MIVISDKConfig.getInstance().isSupportMIVI3OutputJpeg()) {
                        VirtualCameraReprocessor.sInstance.get().setVirtualCameraIds(String.valueOf(str), String.valueOf(str2));
                    }
                }
                if (mockCameraIds != null && !mockCameraIds.isEmpty()) {
                    for (String str3 : mockCameraIds) {
                        int i11 = i10 / 2;
                        if (this.mMockCameraReceiverList.size() < 2) {
                            Log.i(TAG, "init: mockCameraId has existed : " + str3, new Object[0]);
                            MockCameraImageReceiver mockCameraImageReceiver = new MockCameraImageReceiver(context, str3, i11);
                            mockCameraImageReceiver.setRequestCallback(requestCallback);
                            mockCameraImageReceiver.setStateCallback(this.mReceiverCallback);
                            this.mReceiverCallback.onIdle();
                            this.mMockCameraReceiverList.add(mockCameraImageReceiver);
                        }
                    }
                    return true;
                }
                Log.e(TAG, "init: fail, can not obtain camera ids", new Object[0]);
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @JacocoForceIgnore
    public void release() {
        synchronized (this.mLock) {
            try {
                Log.d(TAG, "release: E", new Object[0]);
                if (this.mMockCameraReceiverList.isEmpty()) {
                    Log.d(TAG, "release: but no data", new Object[0]);
                    return;
                }
                Iterator<ICameraImageReceiver> it = this.mMockCameraReceiverList.iterator();
                while (it.hasNext()) {
                    it.next().releaseAll();
                }
                Log.d(TAG, "release: X", new Object[0]);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void submitRequest(RequestData requestData, String str) {
        if (request(requestData, str)) {
            return;
        }
        synchronized (this.mLock) {
            Log.d(TAG, String.format(Locale.ENGLISH, "submitRequest: add (%s) to pending list, after added size: %d", requestData, Integer.valueOf(this.mPendingRequestDataList.size() + 1)), new Object[0]);
            this.mPendingRequestDataList.add(requestData);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private ImageReceiverFactory() {
        this.mPendingRequestDataList = new ArrayList();
        this.mLock = new Object();
        this.mMockCameraReceiverList = new ArrayList();
        this.mReceiverCallback = new ICameraImageReceiver.StateCallback() { // from class: com.xiaomi.camera.mivi.qcom.ImageReceiverFactory.1
            private void submitPendingDataList() {
                synchronized (ImageReceiverFactory.this.mLock) {
                    try {
                        LogC.v(ImageReceiverFactory.TAG, "submitPendingDataList: E, mPendingRequestDataList size: " + ImageReceiverFactory.this.mPendingRequestDataList.size(), new Object[0]);
                        Iterator it = ImageReceiverFactory.this.mPendingRequestDataList.iterator();
                        while (it.hasNext()) {
                            RequestData requestData = (RequestData) it.next();
                            String prefix = LogPrefixUtil.getPrefix(requestData.getImageName());
                            boolean zRequest = ImageReceiverFactory.this.request(requestData, prefix);
                            Log.d(ImageReceiverFactory.TAG, prefix + "submitPendingDataList: data: " + requestData + ", success: " + zRequest, new Object[0]);
                            if (zRequest) {
                                it.remove();
                            }
                        }
                        Log.d(ImageReceiverFactory.TAG, "submitPendingDataList: X, mPendingRequestDataList size: " + ImageReceiverFactory.this.mPendingRequestDataList.size(), new Object[0]);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }

            @Override // com.xiaomi.camera.mivi.qcom.ICameraImageReceiver.StateCallback
            public void onIdle() {
                submitPendingDataList();
            }
        };
    }
}
