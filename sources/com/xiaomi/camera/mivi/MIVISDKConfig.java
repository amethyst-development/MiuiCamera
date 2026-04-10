package com.xiaomi.camera.mivi;

import android.app.Application;
import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.util.SparseArray;
import io.reactivex.Scheduler;
import io.reactivex.internal.schedulers.SingleScheduler;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class MIVISDKConfig {
    protected static final String DEFAULT_PACKAGENAME = "com.android.camera";
    private static volatile MIVISDKConfig sInstance;
    private Application mApplication;
    private Scheduler mCameraWorkScheduler;
    private Scheduler mImageProcessScheduler;
    private volatile List<String> mMockCameraIds;
    private boolean isSupportMIVI2 = false;
    private boolean isSupportInfinityQuickSnapshot = false;
    private boolean isSupportMIVI3OutputJpeg = false;
    private boolean isSupportMIVI2InMTK = false;
    private boolean isSupportAidlBGService = false;
    private boolean isMainProcess = false;
    private String mPackageName = "";
    private volatile List<String> mVirtualCameraIds = new ArrayList();
    private volatile SparseArray<CameraCharacteristics> mCameraCharacteristics = null;
    private boolean isSupportAlgoUp = false;
    private boolean isAndroidGo = false;
    private boolean isAndroidOne = false;
    private boolean isSupportSmallPicCheck = false;
    private boolean isEnableUfsform = false;

    public static MIVISDKConfig getInstance() {
        if (sInstance == null) {
            synchronized (MIVISDKConfig.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new MIVISDKConfig();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public SparseArray<CameraCharacteristics> getCameraCharacteristics() {
        return this.mCameraCharacteristics;
    }

    public Scheduler getCameraWorkScheduler() {
        Scheduler scheduler = this.mCameraWorkScheduler;
        return scheduler == null ? new SingleScheduler() : scheduler;
    }

    public Context getContext() {
        return this.mApplication.getApplicationContext();
    }

    public Scheduler getImageProcessScheduler() {
        Scheduler scheduler = this.mImageProcessScheduler;
        return scheduler == null ? new SingleScheduler() : scheduler;
    }

    public List<String> getMockCameraIds() {
        return this.mMockCameraIds;
    }

    public List<String> getVirtualCameraIds() {
        return this.mVirtualCameraIds;
    }

    public MIVISDKConfig init(Application application) {
        this.mApplication = application;
        return this;
    }

    public boolean isAndroidGo() {
        return this.isAndroidGo;
    }

    public boolean isAndroidOne() {
        return this.isAndroidOne;
    }

    public boolean isEnableUfsform() {
        return this.isEnableUfsform;
    }

    public boolean isMainProcess() {
        return this.isMainProcess;
    }

    public boolean isMiuiCamera() {
        return this.mPackageName.equals(DEFAULT_PACKAGENAME);
    }

    public boolean isSupportAidlBGService() {
        return this.isSupportAidlBGService;
    }

    public boolean isSupportAlgoUp() {
        return this.isSupportAlgoUp;
    }

    public boolean isSupportInfinityQuickSnapshot() {
        return this.isSupportInfinityQuickSnapshot;
    }

    public boolean isSupportMIVI2() {
        return this.isSupportMIVI2;
    }

    public boolean isSupportMIVI2InMTK() {
        return this.isSupportMIVI2InMTK;
    }

    public boolean isSupportMIVI3OutputJpeg() {
        return this.isSupportMIVI3OutputJpeg;
    }

    public boolean isSupportSmallPicCheck() {
        return this.isSupportSmallPicCheck;
    }

    public MIVISDKConfig setCameraCharacteristics(SparseArray<CameraCharacteristics> sparseArray) {
        this.mCameraCharacteristics = sparseArray;
        AidlBGServiceClient.getInstance().notifyCameraInitialized();
        return this;
    }

    public MIVISDKConfig setEnableUfsform(boolean z4) {
        this.isEnableUfsform = z4;
        return this;
    }

    public MIVISDKConfig setImageProcessScheduler(Scheduler scheduler, Scheduler scheduler2) {
        this.mImageProcessScheduler = scheduler;
        this.mCameraWorkScheduler = scheduler2;
        return this;
    }

    public MIVISDKConfig setIsAndroidGo(boolean z4) {
        this.isAndroidGo = z4;
        return this;
    }

    public MIVISDKConfig setIsAndroidOne(boolean z4) {
        this.isAndroidOne = z4;
        return this;
    }

    public MIVISDKConfig setMainProcess(boolean z4) {
        this.isMainProcess = z4;
        return this;
    }

    public void setMockCameraIds(List<String> list) {
        this.mMockCameraIds = list;
        AidlBGServiceClient.getInstance().initMockCamera();
    }

    public MIVISDKConfig setPackageName(String str) {
        this.mPackageName = str;
        return this;
    }

    public MIVISDKConfig setSupportAidlBGService(boolean z4) {
        this.isSupportAidlBGService = z4;
        return this;
    }

    public MIVISDKConfig setSupportAlgoUp(boolean z4) {
        this.isSupportAlgoUp = z4;
        return this;
    }

    public MIVISDKConfig setSupportInfinityQuickSnapshot(boolean z4) {
        this.isSupportInfinityQuickSnapshot = z4;
        return this;
    }

    public MIVISDKConfig setSupportMIVI2(boolean z4) {
        this.isSupportMIVI2 = z4;
        return this;
    }

    public MIVISDKConfig setSupportMIVI2InMTK(boolean z4) {
        this.isSupportMIVI2InMTK = z4;
        return this;
    }

    public MIVISDKConfig setSupportMIVI3OutputJpeg(boolean z4) {
        this.isSupportMIVI3OutputJpeg = z4;
        return this;
    }

    public MIVISDKConfig setSupportSmallPicCheck(boolean z4) {
        this.isSupportSmallPicCheck = z4;
        return this;
    }

    public void setVirtualCameraIds(String str, String str2) {
        this.mVirtualCameraIds.clear();
        this.mVirtualCameraIds.add(str);
        this.mVirtualCameraIds.add(str2);
    }
}
