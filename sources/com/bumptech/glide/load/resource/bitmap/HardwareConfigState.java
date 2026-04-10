package com.bumptech.glide.load.resource.bitmap;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.VisibleForTesting;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public final class HardwareConfigState {
    private static final File FD_SIZE_LIST = new File("/proc/self/fd");
    private static final int MAXIMUM_FDS_FOR_HARDWARE_CONFIGS_O = 700;
    private static final int MAXIMUM_FDS_FOR_HARDWARE_CONFIGS_P = 20000;
    private static final int MINIMUM_DECODES_BETWEEN_FD_CHECKS = 50;

    @VisibleForTesting
    static final int MIN_HARDWARE_DIMENSION_O = 128;
    private static final int MIN_HARDWARE_DIMENSION_P = 0;
    private static volatile HardwareConfigState instance;

    @GuardedBy("this")
    private int decodesSinceLastFdCheck;

    @GuardedBy("this")
    private boolean isFdSizeBelowHardwareLimit = true;
    private final boolean isHardwareConfigAllowedByDeviceModel = isHardwareConfigAllowedByDeviceModel();
    private final int fdCountLimit = 20000;
    private final int minHardwareDimension = 0;

    @VisibleForTesting
    public HardwareConfigState() {
    }

    public static HardwareConfigState getInstance() {
        if (instance == null) {
            synchronized (HardwareConfigState.class) {
                try {
                    if (instance == null) {
                        instance = new HardwareConfigState();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    private synchronized boolean isFdSizeBelowHardwareLimit() {
        try {
            boolean z4 = true;
            int i10 = this.decodesSinceLastFdCheck + 1;
            this.decodesSinceLastFdCheck = i10;
            if (i10 >= 50) {
                this.decodesSinceLastFdCheck = 0;
                int length = FD_SIZE_LIST.list().length;
                if (length >= this.fdCountLimit) {
                    z4 = false;
                }
                this.isFdSizeBelowHardwareLimit = z4;
                if (!z4 && Log.isLoggable("Downsampler", 5)) {
                    Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + this.fdCountLimit);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.isFdSizeBelowHardwareLimit;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:37:0x006b. Please report as an issue. */
    private static boolean isHardwareConfigAllowedByDeviceModel() {
        String str = Build.MODEL;
        if (str != null && str.length() >= 7) {
            String strSubstring = str.substring(0, 7);
            strSubstring.getClass();
            switch (strSubstring) {
            }
        }
        return true;
    }

    public boolean isHardwareConfigAllowed(int i10, int i11, boolean z4, boolean z7) {
        int i12;
        return z4 && this.isHardwareConfigAllowedByDeviceModel && !z7 && i10 >= (i12 = this.minHardwareDimension) && i11 >= i12 && isFdSizeBelowHardwareLimit();
    }

    @TargetApi(26)
    public boolean setHardwareConfigIfAllowed(int i10, int i11, BitmapFactory.Options options, boolean z4, boolean z7) {
        boolean zIsHardwareConfigAllowed = isHardwareConfigAllowed(i10, i11, z4, z7);
        if (zIsHardwareConfigAllowed) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        return zIsHardwareConfigAllowed;
    }
}
