package com.xiaomi.camera.mivi.qcom.bean;

import A.N2;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.android.camera.log.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class CallbackDataMetadata {
    private static final String TAG = "CallbackDataMetadata";
    public String key;
    public String value;

    public static List<CallbackDataMetadata> unmarshal(String str) {
        String[] strArrSplit;
        Log.d(TAG, N2.g("callbackdata metadata = ", str), new Object[0]);
        if (TextUtils.isEmpty(str) || (strArrSplit = str.split("\\,")) == null || strArrSplit.length <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : strArrSplit) {
            String[] strArrSplit2 = str2.split("\\|");
            if (strArrSplit2 != null && strArrSplit2.length == 2) {
                CallbackDataMetadata callbackDataMetadata = new CallbackDataMetadata();
                callbackDataMetadata.key = strArrSplit2[0];
                callbackDataMetadata.value = strArrSplit2[1];
                arrayList.add(callbackDataMetadata);
            }
        }
        return arrayList;
    }

    @NonNull
    public String toString() {
        return "key=" + this.key + ",value=" + this.value;
    }
}
