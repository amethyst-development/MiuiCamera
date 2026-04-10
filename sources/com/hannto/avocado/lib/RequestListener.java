package com.hannto.avocado.lib;

import com.hannto.laser.HanntoError;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public interface RequestListener {
    void onResponse(boolean z4, JSONObject jSONObject, HanntoError hanntoError);
}
