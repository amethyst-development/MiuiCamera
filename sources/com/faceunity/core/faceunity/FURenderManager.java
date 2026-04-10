package com.faceunity.core.faceunity;

import com.faceunity.core.support.FURenderManagerProxy;
import com.faceunity.toolbox.utils.FULogger;
import com.xiaomi.onetrack.b.a;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u001a\u001bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ+\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\fJ+\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0019\u0010\u0003¨\u0006\u001c"}, d2 = {"Lcom/faceunity/core/faceunity/FURenderManager;", "", "<init>", "()V", "", "auth", "Lcom/faceunity/core/faceunity/FURenderManager$RegisterCallback;", "callback", "LWe/s;", "registerFURender", "([BLcom/faceunity/core/faceunity/FURenderManager$RegisterCallback;)V", "encryptInfo", "([B[BLcom/faceunity/core/faceunity/FURenderManager$RegisterCallback;)V", "Lcom/faceunity/core/faceunity/FURenderManager$RegisterDeviceCallback;", "registerFURenderDevice", "([B[BLcom/faceunity/core/faceunity/FURenderManager$RegisterDeviceCallback;)V", "", "deviceId", "registerFURenderWithDeviceId", "([BLjava/lang/String;Lcom/faceunity/core/faceunity/FURenderManager$RegisterCallback;)V", "Lcom/faceunity/toolbox/utils/FULogger$LogLevel;", a.d, "setKitDebug", "(Lcom/faceunity/toolbox/utils/FULogger$LogLevel;)V", "setCoreDebug", "release", "RegisterCallback", "RegisterDeviceCallback", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class FURenderManager {
    public static final FURenderManager INSTANCE = new FURenderManager();

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \t2\u00020\u0001:\u0001\tJ\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/faceunity/core/faceunity/FURenderManager$RegisterCallback;", "", "", com.xiaomi.onetrack.g.a.d, "", "msg", "LWe/s;", "onRegister", "(ILjava/lang/String;)V", "Companion", "lib_core_release"}, k = 1, mv = {1, 4, 2})
    public interface RegisterCallback {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.$$INSTANCE;
        public static final int FAILED = -1;
        public static final String FAILED_MSG_UNKNOWN = "unknown";
        public static final int SUCCESS = 0;
        public static final String SUCCESS_MSG = "success";

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/faceunity/core/faceunity/FURenderManager$RegisterCallback$Companion;", "", "()V", "FAILED", "", "FAILED_MSG_UNKNOWN", "", "SUCCESS", "SUCCESS_MSG", "lib_core_release"}, k = 1, mv = {1, 4, 2})
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final int FAILED = -1;
            public static final String FAILED_MSG_UNKNOWN = "unknown";
            public static final int SUCCESS = 0;
            public static final String SUCCESS_MSG = "success";

            private Companion() {
            }
        }

        void onRegister(int code, String msg);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bJ)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/faceunity/core/faceunity/FURenderManager$RegisterDeviceCallback;", "", "", com.xiaomi.onetrack.g.a.d, "", "msg", "", "keyBundle", "LWe/s;", "onRegister", "(ILjava/lang/String;[B)V", "Companion", "lib_core_release"}, k = 1, mv = {1, 4, 2})
    public interface RegisterDeviceCallback {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.$$INSTANCE;
        public static final int FAILED = -1;
        public static final String FAILED_MSG_UNKNOWN = "unknown";
        public static final int SUCCESS = 0;
        public static final String SUCCESS_MSG = "success";

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/faceunity/core/faceunity/FURenderManager$RegisterDeviceCallback$Companion;", "", "()V", "FAILED", "", "FAILED_MSG_UNKNOWN", "", "SUCCESS", "SUCCESS_MSG", "lib_core_release"}, k = 1, mv = {1, 4, 2})
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final int FAILED = -1;
            public static final String FAILED_MSG_UNKNOWN = "unknown";
            public static final int SUCCESS = 0;
            public static final String SUCCESS_MSG = "success";

            private Companion() {
            }
        }

        void onRegister(int code, String msg, byte[] keyBundle);
    }

    private FURenderManager() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void registerFURender(byte[] bArr) {
        registerFURender$default(bArr, null, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ void registerFURender$default(byte[] bArr, RegisterCallback registerCallback, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            registerCallback = null;
        }
        registerFURender(bArr, registerCallback);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void registerFURenderDevice(byte[] bArr, byte[] bArr2) {
        registerFURenderDevice$default(bArr, bArr2, null, 4, null);
    }

    public static /* synthetic */ void registerFURenderDevice$default(byte[] bArr, byte[] bArr2, RegisterDeviceCallback registerDeviceCallback, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            registerDeviceCallback = null;
        }
        registerFURenderDevice(bArr, bArr2, registerDeviceCallback);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void registerFURenderWithDeviceId(byte[] bArr, String str) {
        registerFURenderWithDeviceId$default(bArr, str, null, 4, null);
    }

    public static /* synthetic */ void registerFURenderWithDeviceId$default(byte[] bArr, String str, RegisterCallback registerCallback, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            registerCallback = null;
        }
        registerFURenderWithDeviceId(bArr, str, registerCallback);
    }

    public static final void release() {
        FURenderKit.INSTANCE.getInstance().release();
        FUAIKit.INSTANCE.getInstance().releaseAllAIProcessor();
    }

    public static final void setCoreDebug(FULogger.LogLevel level) {
        l.f(level, "level");
        FURenderManagerProxy.INSTANCE.setCoreDebug(level);
    }

    public static final void setKitDebug(FULogger.LogLevel level) {
        l.f(level, "level");
        FURenderManagerProxy.INSTANCE.setKitDebug(level);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static final void registerFURender(byte[] bArr, byte[] bArr2) {
        registerFURender$default(bArr, bArr2, null, 4, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static /* synthetic */ void registerFURender$default(byte[] bArr, byte[] bArr2, RegisterCallback registerCallback, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            registerCallback = null;
        }
        registerFURender(bArr, bArr2, registerCallback);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static final void registerFURenderDevice(byte[] auth, byte[] encryptInfo, RegisterDeviceCallback callback) {
        l.f(auth, "auth");
        l.f(encryptInfo, "encryptInfo");
        FURenderManagerProxy.INSTANCE.setupDevice(auth, encryptInfo, callback);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static final void registerFURenderWithDeviceId(byte[] auth, String deviceId, RegisterCallback callback) {
        l.f(auth, "auth");
        l.f(deviceId, "deviceId");
        FURenderManagerProxy.INSTANCE.setupWithDeviceId(auth, deviceId, callback);
    }

    public static final void registerFURender(byte[] auth, RegisterCallback callback) {
        l.f(auth, "auth");
        FURenderManagerProxy.INSTANCE.setup(auth, null, callback);
    }

    public static final void registerFURender(byte[] auth, byte[] encryptInfo, RegisterCallback callback) {
        l.f(auth, "auth");
        l.f(encryptInfo, "encryptInfo");
        FURenderManagerProxy.INSTANCE.setup(auth, encryptInfo, callback);
    }
}
