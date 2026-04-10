package com.iqiyi.android.qigsaw.core.extension;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
final class SplitComponentInfoProvider {
    private final Set<String> splitNames;

    public SplitComponentInfoProvider(@NonNull Set<String> set) {
        this.splitNames = set;
    }

    @NonNull
    public Map<String, List<String>> getSplitActivitiesMap() {
        HashMap map = new HashMap(0);
        for (String str : this.splitNames) {
            String[] splitActivities = ComponentInfoManager.getSplitActivities(str);
            if (splitActivities != null && splitActivities.length > 0) {
                ArrayList arrayList = new ArrayList();
                Collections.addAll(arrayList, splitActivities);
                map.put(str, arrayList);
            }
        }
        return map;
    }

    public String getSplitApplicationName(String str) {
        return ComponentInfoManager.getSplitApplication(str);
    }

    @NonNull
    public List<String> getSplitReceivers() {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.splitNames.iterator();
        while (it.hasNext()) {
            String[] splitReceivers = ComponentInfoManager.getSplitReceivers(it.next());
            if (splitReceivers != null && splitReceivers.length > 0) {
                Collections.addAll(arrayList, splitReceivers);
            }
        }
        return arrayList;
    }

    @NonNull
    public List<String> getSplitServices() {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.splitNames.iterator();
        while (it.hasNext()) {
            String[] splitServices = ComponentInfoManager.getSplitServices(it.next());
            if (splitServices != null && splitServices.length > 0) {
                Collections.addAll(arrayList, splitServices);
            }
        }
        return arrayList;
    }
}
