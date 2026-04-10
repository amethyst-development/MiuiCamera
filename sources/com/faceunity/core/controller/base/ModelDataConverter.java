package com.faceunity.core.controller.base;

import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUFeaturesData;
import com.faceunity.core.entity.FUModelCompareData;
import com.xiaomi.onetrack.h.b.a;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J_\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\"\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b`\t2\"\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0\u000bj\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f`\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011Je\u0010\u0016\u001a\u00020\u000f2\"\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0\u000bj\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f`\r2\"\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0\u000bj\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f`\r2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017Je\u0010\u0019\u001a\u00020\u000f2\"\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0\u000bj\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f`\r2\"\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0\u000bj\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f`\r2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u0017J%\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJE\u0010 \u001a\u00020\u000f2\"\u0010\u001d\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0\u000bj\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f`\r2\u0006\u0010\u001e\u001a\u00020\u00072\b\b\u0002\u0010\u001f\u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010!J%\u0010&\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u001d\u0010(\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b(\u0010)J\u001d\u0010*\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b*\u0010)¨\u0006+"}, d2 = {"Lcom/faceunity/core/controller/base/ModelDataConverter;", "", "<init>", "()V", "Lcom/faceunity/core/entity/FUFeaturesData;", "modelData", "Ljava/util/HashMap;", "", "Lcom/faceunity/core/entity/FUBundleData;", "Lkotlin/collections/HashMap;", "childBundleMap", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "referenceMap", "LWe/s;", "analyzeModel", "(Lcom/faceunity/core/entity/FUFeaturesData;Ljava/util/HashMap;Ljava/util/LinkedHashMap;)V", "removeMap", "addMap", "Ljava/util/LinkedList;", "destroyList", "analyzeDestroyBundle", "(Ljava/util/LinkedHashMap;Ljava/util/LinkedHashMap;Ljava/util/LinkedList;)V", "createList", "analyzeCreateBundle", "texList", "analyzeModelTex", "(Lcom/faceunity/core/entity/FUFeaturesData;Ljava/util/LinkedList;)V", "cacheMap", "key", a.f20280h, "addReferenceCount", "(Ljava/util/LinkedHashMap;Ljava/lang/String;I)V", "oldModelData", "newModelData", "Lcom/faceunity/core/entity/FUModelCompareData;", "compareData", "converterReplaceModel", "(Lcom/faceunity/core/entity/FUFeaturesData;Lcom/faceunity/core/entity/FUFeaturesData;Lcom/faceunity/core/entity/FUModelCompareData;)V", "converterAddModel", "(Lcom/faceunity/core/entity/FUFeaturesData;Lcom/faceunity/core/entity/FUModelCompareData;)V", "converterRemoveModel", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class ModelDataConverter {
    private final void addReferenceCount(LinkedHashMap<String, Integer> cacheMap, String key, int count) {
        Integer num = cacheMap.get(key);
        cacheMap.put(key, Integer.valueOf((num != null ? num.intValue() : 0) + count));
    }

    public static /* synthetic */ void addReferenceCount$default(ModelDataConverter modelDataConverter, LinkedHashMap linkedHashMap, String str, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 1;
        }
        modelDataConverter.addReferenceCount(linkedHashMap, str, i10);
    }

    private final void analyzeCreateBundle(LinkedHashMap<String, Integer> removeMap, LinkedHashMap<String, Integer> addMap, LinkedList<String> createList) {
        Iterator<Map.Entry<String, Integer>> it = addMap.entrySet().iterator();
        while (it.hasNext()) {
            String key = it.next().getKey();
            if (!removeMap.containsKey(key)) {
                createList.add(key);
            }
        }
    }

    private final void analyzeDestroyBundle(LinkedHashMap<String, Integer> removeMap, LinkedHashMap<String, Integer> addMap, LinkedList<String> destroyList) {
        for (Map.Entry<String, Integer> entry : removeMap.entrySet()) {
            String key = entry.getKey();
            int iIntValue = entry.getValue().intValue();
            Integer num = addMap.get(key);
            if (num == null) {
                num = 0;
            }
            int iIntValue2 = num.intValue();
            if (iIntValue2 == 0 || iIntValue2 < iIntValue) {
                destroyList.add(key);
            }
        }
    }

    private final void analyzeModel(FUFeaturesData modelData, HashMap<String, FUBundleData> childBundleMap, LinkedHashMap<String, Integer> referenceMap) {
        for (FUBundleData fUBundleData : modelData.getChildBundles()) {
            if (!childBundleMap.containsKey(fUBundleData.getPath())) {
                addReferenceCount$default(this, referenceMap, fUBundleData.getPath(), 0, 4, null);
                childBundleMap.put(fUBundleData.getPath(), fUBundleData);
            }
        }
    }

    private final void analyzeModelTex(FUFeaturesData modelData, LinkedList<String> texList) {
        Iterator<Map.Entry<String, String>> it = modelData.getTexPaths().entrySet().iterator();
        while (it.hasNext()) {
            texList.add(it.next().getValue());
        }
    }

    public final void converterAddModel(FUFeaturesData newModelData, FUModelCompareData compareData) {
        l.f(newModelData, "newModelData");
        l.f(compareData, "compareData");
        compareData.getBindControllerBundleMap().put(Long.valueOf(newModelData.getId()), newModelData.getBundle());
        compareData.getEnableControllerBundleMap().put(Long.valueOf(newModelData.getId()), Boolean.valueOf(newModelData.getEnable()));
        HashMap<String, FUBundleData> map = new HashMap<>();
        LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap<>();
        analyzeModel(newModelData, map, linkedHashMap);
        compareData.getBindChildBundleMap().put(Long.valueOf(newModelData.getId()), map);
        analyzeCreateBundle(new LinkedHashMap<>(), linkedHashMap, compareData.getChildBundleCreateList());
        compareData.getParamsMap().put(Long.valueOf(newModelData.getId()), newModelData.getParams());
        analyzeModelTex(newModelData, compareData.getChildTexAddList());
        compareData.getBindTexMap().put(Long.valueOf(newModelData.getId()), newModelData.getTexPaths());
    }

    public final void converterRemoveModel(FUFeaturesData oldModelData, FUModelCompareData compareData) {
        l.f(oldModelData, "oldModelData");
        l.f(compareData, "compareData");
        compareData.getUnbindControllerBundleMap().put(Long.valueOf(oldModelData.getId()), oldModelData.getBundle());
        HashMap<String, FUBundleData> map = new HashMap<>();
        LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap<>();
        analyzeModel(oldModelData, map, linkedHashMap);
        compareData.getUnbindChildBundleMap().put(Long.valueOf(oldModelData.getId()), map);
        analyzeDestroyBundle(linkedHashMap, new LinkedHashMap<>(), compareData.getChildBundleDestroyList());
    }

    public final void converterReplaceModel(FUFeaturesData oldModelData, FUFeaturesData newModelData, FUModelCompareData compareData) {
        l.f(oldModelData, "oldModelData");
        l.f(newModelData, "newModelData");
        l.f(compareData, "compareData");
        if (l.a(oldModelData.getBundle().getPath(), newModelData.getBundle().getPath())) {
            compareData.getReplaceControllerBundleMap().put(Long.valueOf(oldModelData.getId()), Long.valueOf(newModelData.getId()));
        } else {
            compareData.getBindControllerBundleMap().put(Long.valueOf(newModelData.getId()), newModelData.getBundle());
            compareData.getUnbindControllerBundleMap().put(Long.valueOf(oldModelData.getId()), newModelData.getBundle());
        }
        compareData.getEnableControllerBundleMap().put(Long.valueOf(newModelData.getId()), Boolean.valueOf(newModelData.getEnable()));
        HashMap<String, FUBundleData> map = new HashMap<>();
        LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap<>();
        analyzeModel(oldModelData, map, linkedHashMap);
        compareData.getUnbindChildBundleMap().put(Long.valueOf(oldModelData.getId()), map);
        HashMap<String, FUBundleData> map2 = new HashMap<>();
        LinkedHashMap<String, Integer> linkedHashMap2 = new LinkedHashMap<>();
        analyzeModel(newModelData, map2, linkedHashMap2);
        compareData.getBindChildBundleMap().put(Long.valueOf(newModelData.getId()), map2);
        analyzeDestroyBundle(linkedHashMap, linkedHashMap2, compareData.getChildBundleDestroyList());
        analyzeCreateBundle(linkedHashMap, linkedHashMap2, compareData.getChildBundleCreateList());
        compareData.getParamsMap().put(Long.valueOf(newModelData.getId()), newModelData.getParams());
        analyzeModelTex(newModelData, compareData.getChildTexAddList());
        compareData.getBindTexMap().put(Long.valueOf(newModelData.getId()), newModelData.getTexPaths());
    }
}
