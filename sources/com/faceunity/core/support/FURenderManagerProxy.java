package com.faceunity.core.support;

import com.faceunity.core.faceunity.FURenderManager;
import com.faceunity.toolbox.utils.FULogger;
import com.xiaomi.onetrack.b.a;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\r\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/faceunity/core/support/FURenderManagerProxy;", "", "<init>", "()V", "", "auth", "encryptInfo", "Lcom/faceunity/core/faceunity/FURenderManager$RegisterCallback;", "callback", "LWe/s;", "setup", "([B[BLcom/faceunity/core/faceunity/FURenderManager$RegisterCallback;)V", "Lcom/faceunity/core/faceunity/FURenderManager$RegisterDeviceCallback;", "setupDevice", "([B[BLcom/faceunity/core/faceunity/FURenderManager$RegisterDeviceCallback;)V", "", "deviceId", "setupWithDeviceId", "([BLjava/lang/String;Lcom/faceunity/core/faceunity/FURenderManager$RegisterCallback;)V", "Lcom/faceunity/toolbox/utils/FULogger$LogLevel;", a.d, "setKitDebug", "(Lcom/faceunity/toolbox/utils/FULogger$LogLevel;)V", "setCoreDebug", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class FURenderManagerProxy {
    public static final FURenderManagerProxy INSTANCE = new FURenderManagerProxy();

    private FURenderManagerProxy() {
    }

    public static /* synthetic */ void setup$default(FURenderManagerProxy fURenderManagerProxy, byte[] bArr, byte[] bArr2, FURenderManager.RegisterCallback registerCallback, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bArr2 = null;
        }
        fURenderManagerProxy.setup(bArr, bArr2, registerCallback);
    }

    public final void setCoreDebug(FULogger.LogLevel level) {
        l.f(level, "level");
        FUSDKController.INSTANCE.setLogLevel(level.ordinal());
    }

    public final void setKitDebug(FULogger.LogLevel level) {
        l.f(level, "level");
        FULogger.setLogLevel(level);
    }

    public final void setup(byte[] auth, byte[] encryptInfo, FURenderManager.RegisterCallback callback) {
        l.f(auth, "auth");
        FUSDKController fUSDKController = FUSDKController.INSTANCE;
        if (!fUSDKController.isLibraryInit()) {
            if (!(encryptInfo == null ? fUSDKController.setup(auth) : fUSDKController.setup(auth, encryptInfo))) {
                if (callback != null) {
                    String strCallBackSystemError = fUSDKController.callBackSystemError();
                    if (strCallBackSystemError == null) {
                        strCallBackSystemError = "unknown";
                    }
                    callback.onRegister(-1, strCallBackSystemError);
                    return;
                }
                return;
            }
        }
        if (callback != null) {
            callback.onRegister(0, "success");
        }
    }

    public final void setupDevice(byte[] auth, byte[] encryptInfo, FURenderManager.RegisterDeviceCallback callback) {
        l.f(auth, "auth");
        l.f(encryptInfo, "encryptInfo");
        FUSDKController fUSDKController = FUSDKController.INSTANCE;
        byte[] bArr = fUSDKController.setupDevice(auth, encryptInfo);
        if (bArr != null) {
            if (!(bArr.length == 0)) {
                if (callback != null) {
                    callback.onRegister(0, "success", bArr);
                    return;
                }
                return;
            }
        }
        if (callback != null) {
            String strCallBackSystemError = fUSDKController.callBackSystemError();
            if (strCallBackSystemError == null) {
                strCallBackSystemError = "unknown";
            }
            callback.onRegister(-1, strCallBackSystemError, null);
        }
    }

    public final void setupWithDeviceId(byte[] auth, String deviceId, FURenderManager.RegisterCallback callback) {
        l.f(auth, "auth");
        l.f(deviceId, "deviceId");
        FUSDKController fUSDKController = FUSDKController.INSTANCE;
        if (fUSDKController.isLibraryInit() || fUSDKController.setupWithDeviceId(auth, deviceId)) {
            if (callback != null) {
                callback.onRegister(0, "success");
            }
        } else if (callback != null) {
            String strCallBackSystemError = fUSDKController.callBackSystemError();
            if (strCallBackSystemError == null) {
                strCallBackSystemError = "unknown";
            }
            callback.onRegister(-1, strCallBackSystemError);
        }
    }
}
