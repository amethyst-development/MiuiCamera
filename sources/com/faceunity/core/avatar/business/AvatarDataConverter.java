package com.faceunity.core.avatar.business;

import We.s;
import Xe.m;
import com.faceunity.core.avatar.entity.FUAAvatarData;
import com.faceunity.core.avatar.entity.FUACompareData;
import com.faceunity.core.avatar.entity.FUASceneData;
import com.faceunity.core.entity.FUAnimationBundleData;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUEmotionBundleData;
import com.faceunity.core.entity.FUGroupAnimationBundleData;
import com.xiaomi.onetrack.h.b.a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003Jw\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\"\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b`\t2\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r2\"\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000f0\u0006j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000f`\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0013Jw\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\"\u0010\u0016\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b`\t2\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r2\"\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000f0\u0006j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000f`\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0018JE\u0010\u001c\u001a\u00020\u00112\"\u0010\u0019\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000f0\u0006j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000f`\t2\u0006\u0010\u001a\u001a\u00020\b2\b\b\u0002\u0010\u001b\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010 \u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u001d\u0010\"\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\"\u0010!J%\u0010%\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b%\u0010&J%\u0010)\u001a\u00020\u00112\u0006\u0010(\u001a\u00020'2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b)\u0010*J%\u0010+\u001a\u00020\u00112\u0006\u0010(\u001a\u00020'2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b+\u0010*J%\u0010.\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00142\u0006\u0010-\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b.\u0010/J1\u00102\u001a\u00020\u00112\u0006\u0010(\u001a\u00020'2\b\u00100\u001a\u0004\u0018\u00010\b2\b\u00101\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b2\u00103J1\u00105\u001a\u00020\u00112\u0006\u00104\u001a\u00020'2\b\u00100\u001a\u0004\u0018\u00010\b2\b\u00101\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b5\u00103J9\u00105\u001a\u00020\u00112\u0006\u00104\u001a\u00020'2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\b062\f\u00101\u001a\b\u0012\u0004\u0012\u00020\b062\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b5\u00107J1\u0010:\u001a\u00020\u00112\u0006\u0010(\u001a\u00020'2\b\u00108\u001a\u0004\u0018\u00010\f2\b\u00109\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b:\u0010;J1\u0010<\u001a\u00020\u00112\u0006\u00104\u001a\u00020'2\b\u00108\u001a\u0004\u0018\u00010\f2\b\u00109\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b<\u0010;JE\u0010@\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\f2\u0016\u0010>\u001a\u0012\u0012\u0004\u0012\u00020\b0\u000bj\b\u0012\u0004\u0012\u00020\b`\r2\u0016\u0010?\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r¢\u0006\u0004\b@\u0010A¨\u0006B"}, d2 = {"Lcom/faceunity/core/avatar/business/AvatarDataConverter;", "", "<init>", "()V", "Lcom/faceunity/core/avatar/entity/FUASceneData;", "sceneData", "Ljava/util/LinkedHashMap;", "", "Lcom/faceunity/core/entity/FUBundleData;", "Lkotlin/collections/LinkedHashMap;", "sceneBundleMap", "Ljava/util/ArrayList;", "Lcom/faceunity/core/entity/FUAnimationBundleData;", "Lkotlin/collections/ArrayList;", "animationBundles", "", "referenceMap", "LWe/s;", "analyzeScene", "(Lcom/faceunity/core/avatar/entity/FUASceneData;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/LinkedHashMap;)V", "Lcom/faceunity/core/avatar/entity/FUAAvatarData;", "avatarData", "avatarBundleMap", "analyzeAvatar", "(Lcom/faceunity/core/avatar/entity/FUAAvatarData;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/LinkedHashMap;)V", "cacheMap", "key", a.f20280h, "addReferenceCount", "(Ljava/util/LinkedHashMap;Lcom/faceunity/core/entity/FUBundleData;I)V", "Lcom/faceunity/core/avatar/entity/FUACompareData;", "compareData", "converterAddScene", "(Lcom/faceunity/core/avatar/entity/FUASceneData;Lcom/faceunity/core/avatar/entity/FUACompareData;)V", "converterRemoveScene", "oldSceneData", "newSceneData", "converterReplaceScene", "(Lcom/faceunity/core/avatar/entity/FUASceneData;Lcom/faceunity/core/avatar/entity/FUASceneData;Lcom/faceunity/core/avatar/entity/FUACompareData;)V", "", "sceneId", "converterAddAvatar", "(JLcom/faceunity/core/avatar/entity/FUAAvatarData;Lcom/faceunity/core/avatar/entity/FUACompareData;)V", "converterRemoveAvatar", "oldAvatarData", "newAvatarData", "converterReplaceAvatar", "(Lcom/faceunity/core/avatar/entity/FUAAvatarData;Lcom/faceunity/core/avatar/entity/FUAAvatarData;Lcom/faceunity/core/avatar/entity/FUACompareData;)V", "oldBundleData", "newBundleData", "converterReplaceSceneBundle", "(JLcom/faceunity/core/entity/FUBundleData;Lcom/faceunity/core/entity/FUBundleData;Lcom/faceunity/core/avatar/entity/FUACompareData;)V", "avatarId", "converterReplaceAvatarBundle", "", "(JLjava/util/List;Ljava/util/List;Lcom/faceunity/core/avatar/entity/FUACompareData;)V", "oldAnimation", "newAnimation", "converterReplaceSceneAnimationBundle", "(JLcom/faceunity/core/entity/FUAnimationBundleData;Lcom/faceunity/core/entity/FUAnimationBundleData;Lcom/faceunity/core/avatar/entity/FUACompareData;)V", "converterReplaceAvatarAnimationBundle", "animationData", "propList", "animationList", "converterAnimationData", "(Lcom/faceunity/core/entity/FUAnimationBundleData;Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class AvatarDataConverter {
    private final void addReferenceCount(LinkedHashMap<FUBundleData, Integer> cacheMap, FUBundleData key, int count) {
        Integer num = cacheMap.get(key);
        cacheMap.put(key, Integer.valueOf((num != null ? num.intValue() : 0) + count));
    }

    public static /* synthetic */ void addReferenceCount$default(AvatarDataConverter avatarDataConverter, LinkedHashMap linkedHashMap, FUBundleData fUBundleData, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 1;
        }
        avatarDataConverter.addReferenceCount(linkedHashMap, fUBundleData, i10);
    }

    private final void analyzeAvatar(FUAAvatarData avatarData, LinkedHashMap<String, FUBundleData> avatarBundleMap, ArrayList<FUAnimationBundleData> animationBundles, LinkedHashMap<FUBundleData, Integer> referenceMap) {
        for (FUBundleData fUBundleData : avatarData.getItemBundles()) {
            if (!avatarBundleMap.containsKey(fUBundleData.getPath())) {
                addReferenceCount$default(this, referenceMap, fUBundleData, 0, 4, null);
                avatarBundleMap.put(fUBundleData.getPath(), fUBundleData);
            }
        }
        for (FUAnimationBundleData fUAnimationBundleData : avatarData.getAnimationBundles()) {
            ArrayList<FUBundleData> arrayList = new ArrayList<>();
            ArrayList<FUAnimationBundleData> arrayList2 = new ArrayList<>();
            converterAnimationData(fUAnimationBundleData, arrayList, arrayList2);
            arrayList.addAll(arrayList2);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                addReferenceCount$default(this, referenceMap, (FUBundleData) it.next(), 0, 4, null);
            }
        }
        animationBundles.addAll(avatarData.getAnimationBundles());
    }

    private final void analyzeScene(FUASceneData sceneData, LinkedHashMap<String, FUBundleData> sceneBundleMap, ArrayList<FUAnimationBundleData> animationBundles, LinkedHashMap<FUBundleData, Integer> referenceMap) {
        FUBundleData configBundle = sceneData.getConfigBundle();
        if (configBundle != null) {
            addReferenceCount$default(this, referenceMap, configBundle, 0, 4, null);
        }
        for (FUBundleData fUBundleData : sceneData.getItemBundles()) {
            if (!sceneBundleMap.containsKey(fUBundleData.getPath())) {
                addReferenceCount$default(this, referenceMap, fUBundleData, 0, 4, null);
                sceneBundleMap.put(fUBundleData.getPath(), fUBundleData);
            }
        }
        Iterator<T> it = sceneData.getAnimationBundles().iterator();
        while (it.hasNext()) {
            addReferenceCount$default(this, referenceMap, (FUAnimationBundleData) it.next(), 0, 4, null);
        }
        animationBundles.addAll(sceneData.getAnimationBundles());
    }

    public final void converterAddAvatar(long sceneId, FUAAvatarData avatarData, FUACompareData compareData) {
        l.f(avatarData, "avatarData");
        l.f(compareData, "compareData");
        LinkedHashMap<String, FUBundleData> linkedHashMap = new LinkedHashMap<>();
        ArrayList<FUAnimationBundleData> arrayList = new ArrayList<>();
        analyzeAvatar(avatarData, linkedHashMap, arrayList, compareData.getBundleAddMap());
        compareData.getAvatarPriorityParamsMap().put(Long.valueOf(avatarData.getId()), avatarData.getPriorityParams());
        compareData.getAvatarParamsMap().put(Long.valueOf(avatarData.getId()), avatarData.getParam());
        compareData.getAvatarBindHandleMap().put(Long.valueOf(avatarData.getId()), linkedHashMap);
        compareData.getAvatarBindAnimationMap().put(Long.valueOf(avatarData.getId()), arrayList);
        for (FUAnimationBundleData fUAnimationBundleData : avatarData.getCurrentAnimationData()) {
            if (fUAnimationBundleData instanceof FUEmotionBundleData) {
                compareData.getAvatarEmotionPlayMap().put(Long.valueOf(avatarData.getId()), fUAnimationBundleData);
            } else {
                compareData.getAvatarAnimationPlayMap().put(Long.valueOf(avatarData.getId()), fUAnimationBundleData);
            }
        }
        compareData.getSceneBindAvatarMap().put(Long.valueOf(sceneId), m.x(Long.valueOf(avatarData.getId())));
    }

    public final void converterAddScene(FUASceneData sceneData, FUACompareData compareData) {
        l.f(sceneData, "sceneData");
        l.f(compareData, "compareData");
        LinkedHashMap<String, FUBundleData> linkedHashMap = new LinkedHashMap<>();
        ArrayList<FUAnimationBundleData> arrayList = new ArrayList<>();
        analyzeScene(sceneData, linkedHashMap, arrayList, compareData.getBundleAddMap());
        if (!compareData.getSceneAddList().contains(sceneData)) {
            compareData.getSceneAddList().add(sceneData);
        }
        FUBundleData configBundle = sceneData.getConfigBundle();
        if (configBundle != null) {
            compareData.getSceneBindConfigMap().put(Long.valueOf(sceneData.getId()), configBundle);
        }
        compareData.getSceneBindHandleMap().put(Long.valueOf(sceneData.getId()), linkedHashMap);
        compareData.getSceneBindAnimationMap().put(Long.valueOf(sceneData.getId()), arrayList);
        compareData.getSceneParamsMap().put(Long.valueOf(sceneData.getId()), sceneData.getParams());
        compareData.getScenePriorityParamsMap().put(Long.valueOf(sceneData.getId()), sceneData.getPriorityParams());
        Iterator<T> it = sceneData.getAvatars().iterator();
        while (it.hasNext()) {
            converterAddAvatar(sceneData.getId(), (FUAAvatarData) it.next(), compareData);
        }
    }

    public final void converterAnimationData(FUAnimationBundleData animationData, ArrayList<FUBundleData> propList, ArrayList<FUAnimationBundleData> animationList) {
        l.f(animationData, "animationData");
        l.f(propList, "propList");
        l.f(animationList, "animationList");
        if (!(animationData instanceof FUGroupAnimationBundleData)) {
            animationList.add(animationData);
            return;
        }
        animationList.add(animationData);
        FUGroupAnimationBundleData fUGroupAnimationBundleData = (FUGroupAnimationBundleData) animationData;
        animationList.addAll(fUGroupAnimationBundleData.getSubAnimations());
        propList.addAll(fUGroupAnimationBundleData.getSubProps());
    }

    public final void converterRemoveAvatar(long sceneId, FUAAvatarData avatarData, FUACompareData compareData) {
        l.f(avatarData, "avatarData");
        l.f(compareData, "compareData");
        LinkedHashMap<String, FUBundleData> linkedHashMap = new LinkedHashMap<>();
        ArrayList<FUAnimationBundleData> arrayList = new ArrayList<>();
        analyzeAvatar(avatarData, linkedHashMap, arrayList, compareData.getBundleRemoveMap());
        compareData.getAvatarUnbindHandleMap().put(Long.valueOf(avatarData.getId()), linkedHashMap);
        compareData.getAvatarUnbindAnimationMap().put(Long.valueOf(avatarData.getId()), arrayList);
        compareData.getSceneUnbindAvatarMap().put(Long.valueOf(sceneId), m.x(Long.valueOf(avatarData.getId())));
    }

    public final void converterRemoveScene(FUASceneData sceneData, FUACompareData compareData) {
        l.f(sceneData, "sceneData");
        l.f(compareData, "compareData");
        LinkedHashMap<String, FUBundleData> linkedHashMap = new LinkedHashMap<>();
        ArrayList<FUAnimationBundleData> arrayList = new ArrayList<>();
        analyzeScene(sceneData, linkedHashMap, arrayList, compareData.getBundleRemoveMap());
        if (!compareData.getSceneRemoveList().contains(sceneData)) {
            compareData.getSceneRemoveList().add(sceneData);
        }
        FUBundleData configBundle = sceneData.getConfigBundle();
        if (configBundle != null) {
            compareData.getSceneUnbindConfigMap().put(Long.valueOf(sceneData.getId()), configBundle);
        }
        compareData.getSceneUnbindHandleMap().put(Long.valueOf(sceneData.getId()), linkedHashMap);
        compareData.getSceneUnbindAnimationMap().put(Long.valueOf(sceneData.getId()), arrayList);
        Iterator<T> it = sceneData.getAvatars().iterator();
        while (it.hasNext()) {
            converterRemoveAvatar(sceneData.getId(), (FUAAvatarData) it.next(), compareData);
        }
    }

    public final void converterReplaceAvatar(FUAAvatarData oldAvatarData, FUAAvatarData newAvatarData, FUACompareData compareData) {
        l.f(oldAvatarData, "oldAvatarData");
        l.f(newAvatarData, "newAvatarData");
        l.f(compareData, "compareData");
        ArrayList<FUBundleData> arrayList = new ArrayList();
        arrayList.addAll(newAvatarData.getItemBundles());
        for (FUBundleData fUBundleData : arrayList) {
            Iterator<FUBundleData> it = oldAvatarData.getItemBundles().iterator();
            l.e(it, "oldAvatarData.itemBundles.iterator()");
            while (true) {
                if (it.hasNext()) {
                    FUBundleData next = it.next();
                    l.e(next, "iterators.next()");
                    FUBundleData fUBundleData2 = next;
                    if (fUBundleData.isEqual(fUBundleData2)) {
                        oldAvatarData.getItemBundles().remove(fUBundleData2);
                        newAvatarData.getItemBundles().remove(fUBundleData);
                        break;
                    }
                }
            }
        }
        ArrayList<FUAnimationBundleData> arrayList2 = new ArrayList();
        arrayList2.addAll(newAvatarData.getAnimationBundles());
        for (FUAnimationBundleData fUAnimationBundleData : arrayList2) {
            Iterator<FUAnimationBundleData> it2 = oldAvatarData.getAnimationBundles().iterator();
            l.e(it2, "oldAvatarData.animationBundles.iterator()");
            while (true) {
                if (it2.hasNext()) {
                    FUAnimationBundleData next2 = it2.next();
                    l.e(next2, "iterators.next()");
                    FUAnimationBundleData fUAnimationBundleData2 = next2;
                    if (fUAnimationBundleData.isEqual(fUAnimationBundleData2)) {
                        oldAvatarData.getAnimationBundles().remove(fUAnimationBundleData2);
                        newAvatarData.getAnimationBundles().remove(fUAnimationBundleData);
                        break;
                    }
                }
            }
        }
        LinkedHashMap<String, FUBundleData> linkedHashMap = new LinkedHashMap<>();
        ArrayList<FUAnimationBundleData> arrayList3 = new ArrayList<>();
        analyzeAvatar(oldAvatarData, linkedHashMap, arrayList3, compareData.getBundleRemoveMap());
        LinkedHashMap<String, FUBundleData> linkedHashMap2 = new LinkedHashMap<>();
        ArrayList<FUAnimationBundleData> arrayList4 = new ArrayList<>();
        analyzeAvatar(newAvatarData, linkedHashMap2, arrayList4, compareData.getBundleAddMap());
        compareData.getAvatarParamsMap().put(Long.valueOf(newAvatarData.getId()), newAvatarData.getParam());
        compareData.getAvatarBindHandleMap().put(Long.valueOf(newAvatarData.getId()), linkedHashMap2);
        compareData.getAvatarBindAnimationMap().put(Long.valueOf(newAvatarData.getId()), arrayList4);
        compareData.getAvatarUnbindHandleMap().put(Long.valueOf(oldAvatarData.getId()), linkedHashMap);
        compareData.getAvatarUnbindAnimationMap().put(Long.valueOf(oldAvatarData.getId()), arrayList3);
        for (FUAnimationBundleData fUAnimationBundleData3 : newAvatarData.getCurrentAnimationData()) {
            if (fUAnimationBundleData3 instanceof FUEmotionBundleData) {
                compareData.getAvatarEmotionPlayMap().put(Long.valueOf(newAvatarData.getId()), fUAnimationBundleData3);
            } else {
                compareData.getAvatarAnimationPlayMap().put(Long.valueOf(newAvatarData.getId()), fUAnimationBundleData3);
            }
        }
        compareData.getSceneReplaceAvatarMap().put(Long.valueOf(oldAvatarData.getId()), Long.valueOf(newAvatarData.getId()));
    }

    public final void converterReplaceAvatarAnimationBundle(long avatarId, FUAnimationBundleData oldAnimation, FUAnimationBundleData newAnimation, FUACompareData compareData) {
        l.f(compareData, "compareData");
        if (l.a(oldAnimation, newAnimation)) {
            return;
        }
        if (oldAnimation == null || newAnimation == null || !oldAnimation.isEqual(newAnimation)) {
            ArrayList<FUAnimationBundleData> arrayList = compareData.getAvatarBindAnimationMap().get(Long.valueOf(avatarId));
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            ArrayList<FUAnimationBundleData> arrayList2 = compareData.getAvatarUnbindAnimationMap().get(Long.valueOf(avatarId));
            if (arrayList2 == null) {
                arrayList2 = new ArrayList<>();
            }
            if (newAnimation != null && !arrayList.contains(newAnimation)) {
                arrayList.add(newAnimation);
                ArrayList<FUBundleData> arrayList3 = new ArrayList<>();
                ArrayList<FUAnimationBundleData> arrayList4 = new ArrayList<>();
                converterAnimationData(newAnimation, arrayList3, arrayList4);
                arrayList3.addAll(arrayList4);
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    addReferenceCount$default(this, compareData.getBundleAddMap(), (FUBundleData) it.next(), 0, 4, null);
                }
            }
            if (oldAnimation != null && !arrayList2.contains(oldAnimation)) {
                arrayList2.add(oldAnimation);
                ArrayList<FUBundleData> arrayList5 = new ArrayList<>();
                ArrayList<FUAnimationBundleData> arrayList6 = new ArrayList<>();
                converterAnimationData(oldAnimation, arrayList5, arrayList6);
                arrayList5.addAll(arrayList6);
                Iterator it2 = arrayList5.iterator();
                while (it2.hasNext()) {
                    addReferenceCount$default(this, compareData.getBundleRemoveMap(), (FUBundleData) it2.next(), 0, 4, null);
                }
            }
            compareData.getAvatarBindAnimationMap().put(Long.valueOf(avatarId), arrayList);
            compareData.getAvatarUnbindAnimationMap().put(Long.valueOf(avatarId), arrayList2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void converterReplaceAvatarBundle(long avatarId, FUBundleData oldBundleData, FUBundleData newBundleData, FUACompareData compareData) {
        l.f(compareData, "compareData");
        LinkedHashMap<String, FUBundleData> linkedHashMap = compareData.getAvatarBindHandleMap().get(Long.valueOf(avatarId));
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        LinkedHashMap<String, FUBundleData> linkedHashMap2 = compareData.getAvatarUnbindHandleMap().get(Long.valueOf(avatarId));
        if (linkedHashMap2 == null) {
            linkedHashMap2 = new LinkedHashMap<>();
        }
        if (oldBundleData != null && !linkedHashMap2.containsKey(oldBundleData.getPath())) {
            addReferenceCount$default(this, compareData.getBundleRemoveMap(), oldBundleData, 0, 4, null);
            linkedHashMap2.put(oldBundleData.getPath(), oldBundleData);
        }
        if (newBundleData != null && !linkedHashMap.containsKey(newBundleData.getPath())) {
            addReferenceCount$default(this, compareData.getBundleAddMap(), newBundleData, 0, 4, null);
            linkedHashMap.put(newBundleData.getPath(), newBundleData);
        }
        compareData.getAvatarBindHandleMap().put(Long.valueOf(avatarId), linkedHashMap);
        compareData.getAvatarUnbindHandleMap().put(Long.valueOf(avatarId), linkedHashMap2);
    }

    public final void converterReplaceScene(FUASceneData oldSceneData, FUASceneData newSceneData, FUACompareData compareData) {
        l.f(oldSceneData, "oldSceneData");
        l.f(newSceneData, "newSceneData");
        l.f(compareData, "compareData");
        ArrayList<FUBundleData> arrayList = new ArrayList();
        arrayList.addAll(newSceneData.getItemBundles());
        for (FUBundleData fUBundleData : arrayList) {
            Iterator<FUBundleData> it = oldSceneData.getItemBundles().iterator();
            l.e(it, "oldSceneData.itemBundles.iterator()");
            while (true) {
                if (it.hasNext()) {
                    FUBundleData next = it.next();
                    l.e(next, "iterators.next()");
                    FUBundleData fUBundleData2 = next;
                    if (fUBundleData.isEqual(fUBundleData2)) {
                        oldSceneData.getItemBundles().remove(fUBundleData2);
                        newSceneData.getItemBundles().remove(fUBundleData);
                        break;
                    }
                }
            }
        }
        ArrayList<FUAnimationBundleData> arrayList2 = new ArrayList();
        arrayList2.addAll(newSceneData.getAnimationBundles());
        for (FUAnimationBundleData fUAnimationBundleData : arrayList2) {
            Iterator<FUAnimationBundleData> it2 = oldSceneData.getAnimationBundles().iterator();
            l.e(it2, "oldSceneData.animationBundles.iterator()");
            while (true) {
                if (it2.hasNext()) {
                    FUAnimationBundleData next2 = it2.next();
                    l.e(next2, "iterators.next()");
                    FUAnimationBundleData fUAnimationBundleData2 = next2;
                    if (fUAnimationBundleData.isEqual(fUAnimationBundleData2)) {
                        oldSceneData.getAnimationBundles().remove(fUAnimationBundleData2);
                        newSceneData.getAnimationBundles().remove(fUAnimationBundleData);
                        break;
                    }
                }
            }
        }
        LinkedHashMap<String, FUBundleData> linkedHashMap = new LinkedHashMap<>();
        ArrayList<FUAnimationBundleData> arrayList3 = new ArrayList<>();
        analyzeScene(oldSceneData, linkedHashMap, arrayList3, compareData.getBundleRemoveMap());
        LinkedHashMap<String, FUBundleData> linkedHashMap2 = new LinkedHashMap<>();
        ArrayList<FUAnimationBundleData> arrayList4 = new ArrayList<>();
        analyzeScene(newSceneData, linkedHashMap2, arrayList4, compareData.getBundleAddMap());
        compareData.getSceneParamsMap().put(Long.valueOf(newSceneData.getId()), newSceneData.getParams());
        compareData.getScenePriorityParamsMap().put(Long.valueOf(newSceneData.getId()), newSceneData.getPriorityParams());
        compareData.getSceneBindHandleMap().put(Long.valueOf(newSceneData.getId()), linkedHashMap2);
        compareData.getSceneBindAnimationMap().put(Long.valueOf(newSceneData.getId()), arrayList4);
        compareData.getSceneUnbindHandleMap().put(Long.valueOf(oldSceneData.getId()), linkedHashMap);
        compareData.getSceneUnbindAnimationMap().put(Long.valueOf(oldSceneData.getId()), arrayList3);
        compareData.getSceneReplaceMap().put(Long.valueOf(oldSceneData.getId()), Long.valueOf(newSceneData.getId()));
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        Iterator<T> it3 = newSceneData.getAvatars().iterator();
        while (it3.hasNext()) {
            hashSet.add(Long.valueOf(((FUAAvatarData) it3.next()).getId()));
        }
        Iterator<T> it4 = oldSceneData.getAvatars().iterator();
        while (it4.hasNext()) {
            hashSet2.add(Long.valueOf(((FUAAvatarData) it4.next()).getId()));
        }
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        for (FUAAvatarData fUAAvatarData : newSceneData.getAvatars()) {
            if (!hashSet2.contains(Long.valueOf(fUAAvatarData.getId()))) {
                arrayList5.add(fUAAvatarData);
            }
        }
        for (FUAAvatarData fUAAvatarData2 : oldSceneData.getAvatars()) {
            if (!hashSet.contains(Long.valueOf(fUAAvatarData2.getId()))) {
                arrayList6.add(fUAAvatarData2);
            }
        }
        while (true) {
            if (arrayList6.isEmpty() && arrayList5.isEmpty()) {
                return;
            }
            if (!arrayList6.isEmpty() && !arrayList5.isEmpty()) {
                Object objRemove = arrayList6.remove(0);
                l.e(objRemove, "oldAvatarTemps.removeAt(0)");
                Object objRemove2 = arrayList5.remove(0);
                l.e(objRemove2, "newAvatarTemps.removeAt(0)");
                converterReplaceAvatar((FUAAvatarData) objRemove, (FUAAvatarData) objRemove2, compareData);
            } else if (arrayList6.isEmpty()) {
                Object objRemove3 = arrayList5.remove(0);
                l.e(objRemove3, "newAvatarTemps.removeAt(0)");
                converterAddAvatar(newSceneData.getId(), (FUAAvatarData) objRemove3, compareData);
            } else {
                Object objRemove4 = arrayList6.remove(0);
                l.e(objRemove4, "oldAvatarTemps.removeAt(0)");
                converterRemoveAvatar(oldSceneData.getId(), (FUAAvatarData) objRemove4, compareData);
            }
        }
    }

    public final void converterReplaceSceneAnimationBundle(long sceneId, FUAnimationBundleData oldAnimation, FUAnimationBundleData newAnimation, FUACompareData compareData) {
        l.f(compareData, "compareData");
        ArrayList<FUAnimationBundleData> arrayList = compareData.getSceneBindAnimationMap().get(Long.valueOf(sceneId));
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        ArrayList<FUAnimationBundleData> arrayList2 = compareData.getSceneUnbindAnimationMap().get(Long.valueOf(sceneId));
        if (arrayList2 == null) {
            arrayList2 = new ArrayList<>();
        }
        if (newAnimation != null && !arrayList.contains(newAnimation)) {
            arrayList.add(newAnimation);
            ArrayList<FUBundleData> arrayList3 = new ArrayList<>();
            ArrayList<FUAnimationBundleData> arrayList4 = new ArrayList<>();
            converterAnimationData(newAnimation, arrayList3, arrayList4);
            arrayList3.addAll(arrayList4);
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                addReferenceCount$default(this, compareData.getBundleAddMap(), (FUBundleData) it.next(), 0, 4, null);
            }
        }
        if (oldAnimation != null && !arrayList2.contains(oldAnimation)) {
            arrayList2.add(oldAnimation);
            ArrayList<FUBundleData> arrayList5 = new ArrayList<>();
            ArrayList<FUAnimationBundleData> arrayList6 = new ArrayList<>();
            converterAnimationData(oldAnimation, arrayList5, arrayList6);
            arrayList5.addAll(arrayList6);
            Iterator it2 = arrayList5.iterator();
            while (it2.hasNext()) {
                addReferenceCount$default(this, compareData.getBundleRemoveMap(), (FUBundleData) it2.next(), 0, 4, null);
            }
        }
        compareData.getSceneBindAnimationMap().put(Long.valueOf(sceneId), arrayList);
        compareData.getSceneUnbindAnimationMap().put(Long.valueOf(sceneId), arrayList2);
    }

    public final void converterReplaceSceneBundle(long sceneId, FUBundleData oldBundleData, FUBundleData newBundleData, FUACompareData compareData) {
        l.f(compareData, "compareData");
        LinkedHashMap<String, FUBundleData> linkedHashMap = compareData.getSceneBindHandleMap().get(Long.valueOf(sceneId));
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        LinkedHashMap<String, FUBundleData> linkedHashMap2 = compareData.getSceneUnbindHandleMap().get(Long.valueOf(sceneId));
        if (linkedHashMap2 == null) {
            linkedHashMap2 = new LinkedHashMap<>();
        }
        LinkedHashMap<String, InterfaceC2906a<s>> linkedHashMap3 = compareData.getSceneParamsMap().get(Long.valueOf(sceneId));
        if (linkedHashMap3 == null) {
            linkedHashMap3 = new LinkedHashMap<>();
        }
        if (oldBundleData != null && !linkedHashMap2.containsKey(oldBundleData.getPath())) {
            addReferenceCount$default(this, compareData.getBundleRemoveMap(), oldBundleData, 0, 4, null);
            linkedHashMap2.put(oldBundleData.getPath(), oldBundleData);
        }
        if (newBundleData != null && !linkedHashMap.containsKey(newBundleData.getPath())) {
            addReferenceCount$default(this, compareData.getBundleAddMap(), newBundleData, 0, 4, null);
            linkedHashMap.put(newBundleData.getPath(), newBundleData);
        }
        compareData.getSceneBindHandleMap().put(Long.valueOf(sceneId), linkedHashMap);
        compareData.getSceneUnbindHandleMap().put(Long.valueOf(sceneId), linkedHashMap2);
        compareData.getSceneParamsMap().put(Long.valueOf(sceneId), linkedHashMap3);
    }

    public final void converterReplaceAvatarBundle(long avatarId, List<? extends FUBundleData> oldBundleData, List<? extends FUBundleData> newBundleData, FUACompareData compareData) {
        l.f(oldBundleData, "oldBundleData");
        l.f(newBundleData, "newBundleData");
        l.f(compareData, "compareData");
        LinkedHashMap<String, FUBundleData> linkedHashMap = compareData.getAvatarBindHandleMap().get(Long.valueOf(avatarId));
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        LinkedHashMap<String, FUBundleData> linkedHashMap2 = compareData.getAvatarUnbindHandleMap().get(Long.valueOf(avatarId));
        if (linkedHashMap2 == null) {
            linkedHashMap2 = new LinkedHashMap<>();
        }
        for (FUBundleData fUBundleData : oldBundleData) {
            if (!linkedHashMap2.containsKey(fUBundleData.getPath())) {
                addReferenceCount$default(this, compareData.getBundleRemoveMap(), fUBundleData, 0, 4, null);
                linkedHashMap2.put(fUBundleData.getPath(), fUBundleData);
            }
        }
        for (FUBundleData fUBundleData2 : newBundleData) {
            if (!linkedHashMap.containsKey(fUBundleData2.getPath())) {
                addReferenceCount$default(this, compareData.getBundleAddMap(), fUBundleData2, 0, 4, null);
                linkedHashMap.put(fUBundleData2.getPath(), fUBundleData2);
            }
        }
        compareData.getAvatarBindHandleMap().put(Long.valueOf(avatarId), linkedHashMap);
        compareData.getAvatarUnbindHandleMap().put(Long.valueOf(avatarId), linkedHashMap2);
    }
}
