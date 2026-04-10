package com.iqiyi.android.qigsaw.core.splitrequest.splitinfo;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
final class SplitInfoListing {
    private final LinkedHashMap<String, SplitInfo> splitInfoMap;

    public SplitInfoListing(LinkedHashMap<String, SplitInfo> linkedHashMap) {
        this.splitInfoMap = linkedHashMap;
    }

    public LinkedHashMap<String, SplitInfo> getSplitInfoMap() {
        return this.splitInfoMap;
    }
}
