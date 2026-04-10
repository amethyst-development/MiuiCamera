package com.xiaomi.camera.imagecodec;

import android.content.Context;
import android.content.res.Resources;
import com.xiaomi.camera.imagecodec.impl.HardwareCodecReprocessor;
import com.xiaomi.camera.imagecodec.impl.IspInterfaceReprocessorV2;
import com.xiaomi.camera.imagecodec.impl.QcomRaw2YuvReprocessor;
import com.xiaomi.camera.imagecodec.impl.SoftwareCodecReprocessor;
import com.xiaomi.camera.imagecodec.impl.VirtualCameraReprocessor;
import com.xiaomi.engine.Log;

/* JADX INFO: loaded from: classes5.dex */
public class ReprocessorFactory {
    private static final String TAG = "ReprocessorFactory";
    private static ReprocessorType sDefaultReprocessorType;

    /* JADX INFO: renamed from: com.xiaomi.camera.imagecodec.ReprocessorFactory$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$xiaomi$camera$imagecodec$ReprocessorFactory$ReprocessorType;

        static {
            int[] iArr = new int[ReprocessorType.values().length];
            $SwitchMap$com$xiaomi$camera$imagecodec$ReprocessorFactory$ReprocessorType = iArr;
            try {
                iArr[ReprocessorType.HARDWARE_CODEC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$xiaomi$camera$imagecodec$ReprocessorFactory$ReprocessorType[ReprocessorType.SOFTWARE_CODEC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$xiaomi$camera$imagecodec$ReprocessorFactory$ReprocessorType[ReprocessorType.ISP_INTERFACE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$xiaomi$camera$imagecodec$ReprocessorFactory$ReprocessorType[ReprocessorType.OFFLINE_CAMERA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public enum ReprocessorType {
        VIRTUAL_CAMERA,
        HARDWARE_CODEC,
        SOFTWARE_CODEC,
        ISP_INTERFACE,
        OFFLINE_CAMERA
    }

    private ReprocessorFactory() {
    }

    public static synchronized Reprocessor getDefaultReprocessor() {
        ReprocessorType reprocessorType;
        reprocessorType = sDefaultReprocessorType;
        if (reprocessorType == null) {
            throw new IllegalStateException("The default reprocessingType is not defined yet, make sure #init(Context) has been called");
        }
        return getReprocessor(reprocessorType);
    }

    public static synchronized Reprocessor getReprocessor(ReprocessorType reprocessorType) {
        if (reprocessorType == null) {
            throw new IllegalArgumentException("The given reprocessingType must not be null");
        }
        Log.d(TAG, "getReprocessor: type = " + reprocessorType);
        int i10 = AnonymousClass1.$SwitchMap$com$xiaomi$camera$imagecodec$ReprocessorFactory$ReprocessorType[reprocessorType.ordinal()];
        if (i10 == 1) {
            return HardwareCodecReprocessor.sInstance.get();
        }
        if (i10 == 2) {
            return SoftwareCodecReprocessor.sInstance.get();
        }
        if (i10 == 3) {
            return IspInterfaceReprocessorV2.sInstance.get();
        }
        if (i10 != 4) {
            return VirtualCameraReprocessor.sInstance.get();
        }
        return QcomRaw2YuvReprocessor.INSTANCE.get();
    }

    public static synchronized void init(Context context) {
        ReprocessorType reprocessorType = ReprocessorType.VIRTUAL_CAMERA;
        try {
            reprocessorType = ReprocessorType.values()[0];
        } catch (Resources.NotFoundException | ArrayIndexOutOfBoundsException e) {
            Log.d(TAG, "Failed to find the preferred reprocessor, defaults to use VIRTUAL_CAMERA instead", e);
        }
        Log.d(TAG, "reprocessorType = " + reprocessorType);
        ReprocessorType reprocessorType2 = sDefaultReprocessorType;
        if (reprocessorType2 == null) {
            sDefaultReprocessorType = reprocessorType;
        } else if (reprocessorType2 != reprocessorType) {
            throw new IllegalStateException("The type of preferred reprocessor is not allowed to be changed.");
        }
    }
}
