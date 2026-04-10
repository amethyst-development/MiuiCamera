package com.hannto.avocado.lib.wlan;

import com.hannto.laser.HanntoError;

/* JADX INFO: loaded from: classes3.dex */
public interface ProgressListener {
    void onFinished(boolean z4, HanntoError hanntoError);

    void onProgressChange(boolean z4, int i10, HanntoError hanntoError);
}
