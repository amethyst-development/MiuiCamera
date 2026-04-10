package com.android.camera;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import ca.d;
import com.android.camera.features.mode.capture.CaptureModule;
import com.android.camera.log.Log;
import com.android.camera.statistic.SettingUploadJobService;

/* JADX INFO: loaded from: classes.dex */
public class PreloadReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.intent.action.BOOT_COMPLETED".equals(intent.getAction())) {
            Log.i("PreloadReceiver", "receive boot complete", new Object[0]);
            d.d();
            new CaptureModule();
            Log.i("ConfigChangeImpl", "preload", new Object[0]);
            SettingUploadJobService.a(context);
        }
    }
}
