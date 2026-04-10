package com.xiaomi.camera.mivi.qcom;

import com.xiaomi.camera.mivi.qcom.bean.ResultImageData;
import com.xiaomi.camera.mivi.qcom.bean.ResultOutputData;

/* JADX INFO: loaded from: classes5.dex */
public abstract class IReProcessor {

    public interface Callback {
        void onError(String str);

        void onSuccess(ResultOutputData resultOutputData, String str);
    }

    public abstract void submit(ResultImageData resultImageData, Callback callback, String str);
}
