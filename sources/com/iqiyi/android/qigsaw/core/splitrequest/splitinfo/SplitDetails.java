package com.iqiyi.android.qigsaw.core.splitrequest.splitinfo;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class SplitDetails {
    private final List<String> abiFilters;
    private final String appVersionName;
    private final String qigsawId;
    private final List<String> splitEntryFragments;
    private final SplitInfoListing splitInfoListing;
    private final List<String> updateSplits;

    public SplitDetails(String str, String str2, List<String> list, List<String> list2, List<String> list3, SplitInfoListing splitInfoListing) {
        this.qigsawId = str;
        this.appVersionName = str2;
        this.abiFilters = list;
        this.updateSplits = list2;
        this.splitEntryFragments = list3;
        this.splitInfoListing = splitInfoListing;
    }

    public List<String> getAbiFilters() {
        return this.abiFilters;
    }

    public String getAppVersionName() {
        return this.appVersionName;
    }

    public String getQigsawId() {
        return "5.0.0.0";
    }

    public List<String> getSplitEntryFragments() {
        return this.splitEntryFragments;
    }

    public SplitInfoListing getSplitInfoListing() {
        return this.splitInfoListing;
    }

    public List<String> getUpdateSplits() {
        return this.updateSplits;
    }

    public boolean verifySplitInfoListing() {
        SplitInfoListing splitInfoListing = this.splitInfoListing;
        if (splitInfoListing == null || splitInfoListing.getSplitInfoMap() == null) {
            return false;
        }
        Iterator<SplitInfo> it = this.splitInfoListing.getSplitInfoMap().values().iterator();
        boolean z4 = true;
        while (it.hasNext()) {
            if (!it.next().isValid()) {
                z4 = false;
            }
        }
        return z4;
    }
}
