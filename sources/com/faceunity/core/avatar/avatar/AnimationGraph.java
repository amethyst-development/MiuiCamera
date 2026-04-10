package com.faceunity.core.avatar.avatar;

import We.h;
import We.s;
import com.faceunity.core.avatar.base.BaseAvatarAttribute;
import com.faceunity.core.entity.FULogicNodeEnum;
import com.faceunity.core.entity.FULogicNodeSwitchEnum;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u001a2\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0018\u0010\u001bJ)\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0018\u0010\u001cJ)\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0018\u0010\u000bJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0015\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010!\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0015\u001a\u00020\u0004H\u0007¢\u0006\u0004\b!\u0010\"J\u0019\u0010#\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0015\u001a\u00020\u0004H\u0007¢\u0006\u0004\b#\u0010$Jo\u0010,\u001a\u00020\t2.\u0010(\u001a*\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0&0%j\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0&`'2.\u0010)\u001a*\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0&0%j\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0&`'H\u0000¢\u0006\u0004\b*\u0010+J\u0017\u00100\u001a\u00020\t2\u0006\u0010-\u001a\u00020\u0000H\u0000¢\u0006\u0004\b.\u0010/R$\u00101\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u00107\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b7\u00102\u001a\u0004\b8\u00104\"\u0004\b9\u00106R6\u0010=\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020;0:j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020;`<8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\"\u0010A\u001a\u00020\u00168\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010F¨\u0006G"}, d2 = {"Lcom/faceunity/core/avatar/avatar/AnimationGraph;", "Lcom/faceunity/core/avatar/base/BaseAvatarAttribute;", "<init>", "()V", "", "graphJson", "logicJson", "", "needBackgroundThread", "LWe/s;", "setAnimationGraphAndLogic", "(Ljava/lang/String;Ljava/lang/String;Z)V", "clearAnimationGraphAndLogic", "(Z)V", "Lcom/faceunity/core/entity/FULogicNodeEnum;", "getCurrentLogicNode", "()Lcom/faceunity/core/entity/FULogicNodeEnum;", "Lcom/faceunity/core/entity/FULogicNodeSwitchEnum;", "logicNode", "switchLogicNode", "(Lcom/faceunity/core/entity/FULogicNodeSwitchEnum;Z)V", "paramName", "", "paramValue", "setAnimationGraphParam", "(Ljava/lang/String;IZ)V", "", "(Ljava/lang/String;FZ)V", "(Ljava/lang/String;ZZ)V", "getAnimationGraphParamInt", "(Ljava/lang/String;)Ljava/lang/Integer;", "getAnimationGraphParamFloat", "(Ljava/lang/String;)Ljava/lang/Float;", "getAnimationGraphParamString", "(Ljava/lang/String;)Ljava/lang/String;", "getAnimationGraphParamBoolean", "(Ljava/lang/String;)Ljava/lang/Boolean;", "Ljava/util/LinkedHashMap;", "Lkotlin/Function0;", "Lkotlin/collections/LinkedHashMap;", "params", "priorityParams", "loadParams$lib_core_release", "(Ljava/util/LinkedHashMap;Ljava/util/LinkedHashMap;)V", "loadParams", "animationGraph", "clone$lib_core_release", "(Lcom/faceunity/core/avatar/avatar/AnimationGraph;)V", "clone", "mGraphJson", "Ljava/lang/String;", "getMGraphJson$lib_core_release", "()Ljava/lang/String;", "setMGraphJson$lib_core_release", "(Ljava/lang/String;)V", "mLogicJson", "getMLogicJson$lib_core_release", "setMLogicJson$lib_core_release", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "mGraphParamsMap", "Ljava/util/HashMap;", "getMGraphParamsMap$lib_core_release", "()Ljava/util/HashMap;", "mCurrentLogicIndex", "I", "getMCurrentLogicIndex$lib_core_release", "()I", "setMCurrentLogicIndex$lib_core_release", "(I)V", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class AnimationGraph extends BaseAvatarAttribute {
    private int mCurrentLogicIndex;
    private String mGraphJson;
    private final HashMap<String, Object> mGraphParamsMap = new HashMap<String, Object>() { // from class: com.faceunity.core.avatar.avatar.AnimationGraph$mGraphParamsMap$1
        {
            put("ItemBlendNodeBlendTime0", Float.valueOf(0.0f));
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsKey(Object obj) {
            if (obj instanceof String) {
                return containsKey((String) obj);
            }
            return false;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<Map.Entry<String, Object>> entrySet() {
            return getEntries();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Object get(Object obj) {
            if (obj instanceof String) {
                return get((String) obj);
            }
            return null;
        }

        public /* bridge */ Set getEntries() {
            return super.entrySet();
        }

        public /* bridge */ Set getKeys() {
            return super.keySet();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // java.util.HashMap, java.util.Map
        public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
            return obj instanceof String ? getOrDefault((String) obj, obj2) : obj2;
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        public /* bridge */ Collection getValues() {
            return super.values();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<String> keySet() {
            return getKeys();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Object remove(Object obj) {
            if (obj instanceof String) {
                return remove((String) obj);
            }
            return null;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Collection<Object> values() {
            return getValues();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public /* bridge */ boolean containsKey(String str) {
            return super.containsKey((Object) str);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public /* bridge */ Object get(String str) {
            return super.get((Object) str);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public /* bridge */ Object getOrDefault(String str, Object obj) {
            return super.getOrDefault((Object) str, obj);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public /* bridge */ Object remove(String str) {
            return super.remove((Object) str);
        }

        @Override // java.util.HashMap, java.util.Map
        public final /* bridge */ boolean remove(Object obj, Object obj2) {
            if (!(obj instanceof String) || obj2 == null) {
                return false;
            }
            return remove((String) obj, obj2);
        }

        public /* bridge */ boolean remove(String str, Object obj) {
            return super.remove((Object) str, obj);
        }
    };
    private String mLogicJson;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 2})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FULogicNodeSwitchEnum.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[FULogicNodeSwitchEnum.IDLE.ordinal()] = 1;
            iArr[FULogicNodeSwitchEnum.TALK.ordinal()] = 2;
            iArr[FULogicNodeSwitchEnum.LISTEN.ordinal()] = 3;
        }
    }

    public static /* synthetic */ void clearAnimationGraphAndLogic$default(AnimationGraph animationGraph, boolean z4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z4 = true;
        }
        animationGraph.clearAnimationGraphAndLogic(z4);
    }

    public static /* synthetic */ void setAnimationGraphAndLogic$default(AnimationGraph animationGraph, String str, String str2, boolean z4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z4 = true;
        }
        animationGraph.setAnimationGraphAndLogic(str, str2, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ void setAnimationGraphParam$default(AnimationGraph animationGraph, String str, int i10, boolean z4, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z4 = true;
        }
        animationGraph.setAnimationGraphParam(str, i10, z4);
    }

    public static /* synthetic */ void switchLogicNode$default(AnimationGraph animationGraph, FULogicNodeSwitchEnum fULogicNodeSwitchEnum, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        animationGraph.switchLogicNode(fULogicNodeSwitchEnum, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void clearAnimationGraphAndLogic() {
        clearAnimationGraphAndLogic$default(this, false, 1, null);
    }

    public final void clone$lib_core_release(AnimationGraph animationGraph) {
        l.f(animationGraph, "animationGraph");
        this.mGraphJson = animationGraph.mGraphJson;
        this.mLogicJson = animationGraph.mLogicJson;
        this.mGraphParamsMap.clear();
        this.mGraphParamsMap.putAll(animationGraph.mGraphParamsMap);
    }

    public final Boolean getAnimationGraphParamBoolean(String paramName) {
        l.f(paramName, "paramName");
        return getMFUAvatarController$lib_core_release().getInstanceAnimationGraphParamBoolean(getMAvatarId(), paramName);
    }

    public final Float getAnimationGraphParamFloat(String paramName) {
        l.f(paramName, "paramName");
        return getMFUAvatarController$lib_core_release().getInstanceAnimationGraphParamFloat(getMAvatarId(), paramName);
    }

    public final Integer getAnimationGraphParamInt(String paramName) {
        l.f(paramName, "paramName");
        return getMFUAvatarController$lib_core_release().getInstanceAnimationGraphParamInt(getMAvatarId(), paramName);
    }

    public final String getAnimationGraphParamString(String paramName) {
        l.f(paramName, "paramName");
        return getMFUAvatarController$lib_core_release().getInstanceAnimationGraphParamString(getMAvatarId(), paramName);
    }

    public final FULogicNodeEnum getCurrentLogicNode() {
        int i10 = this.mCurrentLogicIndex;
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? FULogicNodeEnum.DEFAULT : FULogicNodeEnum.LISTEN : FULogicNodeEnum.TALK : FULogicNodeEnum.IDLE : FULogicNodeEnum.DEFAULT;
    }

    /* JADX INFO: renamed from: getMCurrentLogicIndex$lib_core_release, reason: from getter */
    public final int getMCurrentLogicIndex() {
        return this.mCurrentLogicIndex;
    }

    /* JADX INFO: renamed from: getMGraphJson$lib_core_release, reason: from getter */
    public final String getMGraphJson() {
        return this.mGraphJson;
    }

    public final HashMap<String, Object> getMGraphParamsMap$lib_core_release() {
        return this.mGraphParamsMap;
    }

    /* JADX INFO: renamed from: getMLogicJson$lib_core_release, reason: from getter */
    public final String getMLogicJson() {
        return this.mLogicJson;
    }

    public final void loadParams$lib_core_release(LinkedHashMap<String, InterfaceC2906a<s>> params, LinkedHashMap<String, InterfaceC2906a<s>> priorityParams) {
        String str;
        l.f(params, "params");
        l.f(priorityParams, "priorityParams");
        setHasLoaded$lib_core_release(true);
        String str2 = this.mGraphJson;
        if (str2 != null && (str = this.mLogicJson) != null) {
            priorityParams.put(getMAvatarId() + "_setInstanceAnimationGraphAndLogic", new AnimationGraph$loadParams$$inlined$let$lambda$1(str, str2, this, priorityParams));
        }
        if (this.mGraphParamsMap.isEmpty()) {
            return;
        }
        params.put(getMAvatarId() + "_setInstanceAnimationGraphParam", new AnimationGraph$loadParams$2(this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setAnimationGraphAndLogic(String str, String str2) {
        setAnimationGraphAndLogic$default(this, str, str2, false, 4, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setAnimationGraphParam(String str, float f10) {
        setAnimationGraphParam$default(this, str, f10, false, 4, (Object) null);
    }

    public final void setMCurrentLogicIndex$lib_core_release(int i10) {
        this.mCurrentLogicIndex = i10;
    }

    public final void setMGraphJson$lib_core_release(String str) {
        this.mGraphJson = str;
    }

    public final void setMLogicJson$lib_core_release(String str) {
        this.mLogicJson = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void switchLogicNode(FULogicNodeSwitchEnum fULogicNodeSwitchEnum) {
        switchLogicNode$default(this, fULogicNodeSwitchEnum, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static /* synthetic */ void setAnimationGraphParam$default(AnimationGraph animationGraph, String str, float f10, boolean z4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z4 = true;
        }
        animationGraph.setAnimationGraphParam(str, f10, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void clearAnimationGraphAndLogic(boolean needBackgroundThread) {
        this.mGraphJson = null;
        this.mLogicJson = null;
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().clearInstanceAnimationGraphAndLogic(getMAvatarId(), needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setAnimationGraphAndLogic(String graphJson, String logicJson, boolean needBackgroundThread) {
        l.f(graphJson, "graphJson");
        l.f(logicJson, "logicJson");
        this.mGraphJson = graphJson;
        this.mLogicJson = logicJson;
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceAnimationGraphAndLogic(getMAvatarId(), graphJson, logicJson, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setAnimationGraphParam(String str, int i10) {
        setAnimationGraphParam$default(this, str, i10, false, 4, (Object) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void switchLogicNode(FULogicNodeSwitchEnum logicNode, boolean needBackgroundThread) {
        l.f(logicNode, "logicNode");
        int i10 = WhenMappings.$EnumSwitchMapping$0[logicNode.ordinal()];
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                i11 = 3;
                if (i10 != 3) {
                    throw new h();
                }
            }
        }
        setAnimationGraphParam("BaseBlendNodeActiveIndex", i11, needBackgroundThread);
    }

    public static /* synthetic */ void setAnimationGraphParam$default(AnimationGraph animationGraph, String str, boolean z4, boolean z7, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z7 = true;
        }
        animationGraph.setAnimationGraphParam(str, z4, z7);
    }

    public final void setAnimationGraphParam(String str, String str2) {
        setAnimationGraphParam$default(this, str, str2, false, 4, (Object) null);
    }

    public static /* synthetic */ void setAnimationGraphParam$default(AnimationGraph animationGraph, String str, String str2, boolean z4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z4 = true;
        }
        animationGraph.setAnimationGraphParam(str, str2, z4);
    }

    public final void setAnimationGraphParam(String str, boolean z4) {
        setAnimationGraphParam$default(this, str, z4, false, 4, (Object) null);
    }

    public final void setAnimationGraphParam(String paramName, float paramValue, boolean needBackgroundThread) {
        l.f(paramName, "paramName");
        this.mGraphParamsMap.put(paramName, Float.valueOf(paramValue));
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceAnimationGraphParam(getMAvatarId(), paramName, paramValue, needBackgroundThread);
        }
    }

    public final void setAnimationGraphParam(String paramName, boolean paramValue, boolean needBackgroundThread) {
        l.f(paramName, "paramName");
        this.mGraphParamsMap.put(paramName, Boolean.valueOf(paramValue));
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceAnimationGraphParam(getMAvatarId(), paramName, paramValue, needBackgroundThread);
        }
    }

    public final void setAnimationGraphParam(String paramName, String paramValue, boolean needBackgroundThread) {
        l.f(paramName, "paramName");
        l.f(paramValue, "paramValue");
        this.mGraphParamsMap.put(paramName, paramValue);
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceAnimationGraphParam(getMAvatarId(), paramName, paramValue, needBackgroundThread);
        }
    }

    public final void setAnimationGraphParam(String paramName, int paramValue, boolean needBackgroundThread) {
        l.f(paramName, "paramName");
        if (paramName.equals("BaseBlendNodeActiveIndex")) {
            this.mCurrentLogicIndex = paramValue;
        }
        this.mGraphParamsMap.put(paramName, Integer.valueOf(paramValue));
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceAnimationGraphParam(getMAvatarId(), paramName, paramValue, needBackgroundThread);
        }
    }
}
