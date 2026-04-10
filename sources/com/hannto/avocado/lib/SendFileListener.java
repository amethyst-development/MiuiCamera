package com.hannto.avocado.lib;

import com.hannto.laser.HanntoError;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public interface SendFileListener {
    void onCreated(boolean z4, JSONObject jSONObject, HanntoError hanntoError);

    void onFinished(boolean z4, HanntoError hanntoError);

    void onProgressChange(boolean z4, int i10, HanntoError hanntoError);
}
