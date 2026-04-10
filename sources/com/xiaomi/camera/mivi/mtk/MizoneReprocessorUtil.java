package com.xiaomi.camera.mivi.mtk;

import android.content.Context;
import com.xiaomi.camera.imagecodec.Reprocessor;
import com.xiaomi.camera.imagecodec.ReprocessorFactory;
import com.xiaomi.camera.imagecodec.impl.IspInterfaceReprocessorV2;

/* JADX INFO: loaded from: classes5.dex */
public class MizoneReprocessorUtil {
    public static Reprocessor getReprocessor() {
        return IspInterfaceReprocessorV2.sInstance.get();
    }

    public static void init(Context context) {
        ReprocessorFactory.init(context);
        IspInterfaceReprocessorV2.sInstance.get().init(context);
    }
}
