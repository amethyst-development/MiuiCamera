package com.android.camera.fragment.smartComposition;

import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class SmartCompositionJsonBean {
    public List<SmartCompositionJsonItem> creativeCompositionList;
    public List<SmartCompositionJsonItem> smartCompositionList;
    public String version;

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("version:" + this.version);
        if (this.smartCompositionList != null) {
            sb2.append(",smartCompositionList:" + Arrays.toString(this.smartCompositionList.toArray()));
        }
        if (this.creativeCompositionList != null) {
            sb2.append(",creativeCompositionList:" + Arrays.toString(this.creativeCompositionList.toArray()));
        }
        return sb2.toString();
    }
}
