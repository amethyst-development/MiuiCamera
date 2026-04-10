package com.miui.misight.mievent;

import I8.a;
import android.util.Log;
import java.nio.charset.StandardCharsets;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class MiSight {
    static {
        System.loadLibrary("mievent");
    }

    public static void a(a aVar) {
        Log.d("MiSightSdkMiSight:", " sendEvent id=" + aVar.f3733a);
        StringBuilder sb2 = new StringBuilder("EventId ");
        sb2.append(aVar.f3733a);
        sb2.append(" -t ");
        sb2.append(System.currentTimeMillis() / 1000);
        sb2.append(" -paraList ");
        JSONObject jSONObject = aVar.b;
        sb2.append(jSONObject == null ? null : jSONObject.toString());
        nativeSendEvent(sb2.toString().getBytes(StandardCharsets.UTF_8));
    }

    private static native int nativeSendEvent(byte[] bArr);
}
