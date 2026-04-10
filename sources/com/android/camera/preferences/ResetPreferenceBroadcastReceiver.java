package com.android.camera.preferences;

import A.N2;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.android.camera.fragment.settings.common.OtherSettingFragments;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import n9.C3012E;

/* JADX INFO: loaded from: classes2.dex */
public class ResetPreferenceBroadcastReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("miui.intent.action.RESET_CAMERA_PREF".equals(intent.getAction())) {
            Log.d("ResetPreference", "receive ACTION_RESET_CAMERA_PREF action, reset camera settings!", new Object[0]);
            OtherSettingFragments.vi(true);
            String stringExtra = intent.getStringExtra("watermark");
            Log.d("OtherSettingFragments", N2.g("on receive reset camera pref action, watermark: ", stringExtra), new Object[0]);
            if (stringExtra == null || !"on".equals(stringExtra)) {
                return;
            }
            C3012E c3012e = C3012E.f26691a;
            C3012E.b(true);
            C3012E.q(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        }
    }
}
