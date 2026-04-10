package com.faceunity.core.avatar.entity;

import We.s;
import com.faceunity.core.entity.FUAnimationBundleData;
import com.faceunity.core.entity.FUBundleData;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001BÍ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0006j\b\u0012\u0004\u0012\u00020\u0004`\u0007\u0012\u0018\b\u0002\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\t0\u0006j\b\u0012\u0004\u0012\u00020\t`\u0007\u0012\u0018\b\u0002\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u0006j\b\u0012\u0004\u0012\u00020\u000b`\u0007\u00120\b\u0002\u0010\u0012\u001a*\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\rj\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f`\u0011\u00120\b\u0002\u0010\u0013\u001a*\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\rj\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f`\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J \u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0006j\b\u0012\u0004\u0012\u00020\u0004`\u0007HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ \u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\t0\u0006j\b\u0012\u0004\u0012\u00020\t`\u0007HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ \u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u0006j\b\u0012\u0004\u0012\u00020\u000b`\u0007HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001bJ8\u0010\u001e\u001a*\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\rj\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f`\u0011HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ8\u0010 \u001a*\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\rj\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f`\u0011HÆ\u0003¢\u0006\u0004\b \u0010\u001fJØ\u0001\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0006j\b\u0012\u0004\u0012\u00020\u0004`\u00072\u0018\b\u0002\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\t0\u0006j\b\u0012\u0004\u0012\u00020\t`\u00072\u0018\b\u0002\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u0006j\b\u0012\u0004\u0012\u00020\u000b`\u000720\b\u0002\u0010\u0012\u001a*\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\rj\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f`\u001120\b\u0002\u0010\u0013\u001a*\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\rj\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f`\u0011HÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010\u0017R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010.\u001a\u0004\b/\u0010\u0019\"\u0004\b0\u00101R'\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0006j\b\u0012\u0004\u0012\u00020\u0004`\u00078\u0006¢\u0006\f\n\u0004\b\b\u00102\u001a\u0004\b3\u0010\u001bR'\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\t0\u0006j\b\u0012\u0004\u0012\u00020\t`\u00078\u0006¢\u0006\f\n\u0004\b\n\u00102\u001a\u0004\b4\u0010\u001bR'\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u0006j\b\u0012\u0004\u0012\u00020\u000b`\u00078\u0006¢\u0006\f\n\u0004\b\f\u00102\u001a\u0004\b5\u0010\u001bRJ\u0010\u0012\u001a*\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\rj\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f`\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u00106\u001a\u0004\b7\u0010\u001f\"\u0004\b8\u00109RJ\u0010\u0013\u001a*\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\rj\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f`\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u00106\u001a\u0004\b:\u0010\u001f\"\u0004\b;\u00109¨\u0006<"}, d2 = {"Lcom/faceunity/core/avatar/entity/FUASceneData;", "", "", TtmlNode.ATTR_ID, "Lcom/faceunity/core/entity/FUBundleData;", "configBundle", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "itemBundles", "Lcom/faceunity/core/entity/FUAnimationBundleData;", "animationBundles", "Lcom/faceunity/core/avatar/entity/FUAAvatarData;", "avatars", "Ljava/util/LinkedHashMap;", "", "Lkotlin/Function0;", "LWe/s;", "Lkotlin/collections/LinkedHashMap;", "params", "priorityParams", "<init>", "(JLcom/faceunity/core/entity/FUBundleData;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/LinkedHashMap;Ljava/util/LinkedHashMap;)V", "component1", "()J", "component2", "()Lcom/faceunity/core/entity/FUBundleData;", "component3", "()Ljava/util/ArrayList;", "component4", "component5", "component6", "()Ljava/util/LinkedHashMap;", "component7", "copy", "(JLcom/faceunity/core/entity/FUBundleData;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/LinkedHashMap;Ljava/util/LinkedHashMap;)Lcom/faceunity/core/avatar/entity/FUASceneData;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getId", "Lcom/faceunity/core/entity/FUBundleData;", "getConfigBundle", "setConfigBundle", "(Lcom/faceunity/core/entity/FUBundleData;)V", "Ljava/util/ArrayList;", "getItemBundles", "getAnimationBundles", "getAvatars", "Ljava/util/LinkedHashMap;", "getParams", "setParams", "(Ljava/util/LinkedHashMap;)V", "getPriorityParams", "setPriorityParams", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final /* data */ class FUASceneData {
    private final ArrayList<FUAnimationBundleData> animationBundles;
    private final ArrayList<FUAAvatarData> avatars;
    private FUBundleData configBundle;
    private final long id;
    private final ArrayList<FUBundleData> itemBundles;
    private LinkedHashMap<String, InterfaceC2906a<s>> params;
    private LinkedHashMap<String, InterfaceC2906a<s>> priorityParams;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public FUASceneData(long j10, FUBundleData fUBundleData, ArrayList<FUBundleData> itemBundles, ArrayList<FUAnimationBundleData> animationBundles, ArrayList<FUAAvatarData> avatars, LinkedHashMap<String, InterfaceC2906a<s>> params, LinkedHashMap<String, InterfaceC2906a<s>> priorityParams) {
        l.f(itemBundles, "itemBundles");
        l.f(animationBundles, "animationBundles");
        l.f(avatars, "avatars");
        l.f(params, "params");
        l.f(priorityParams, "priorityParams");
        this.id = j10;
        this.configBundle = fUBundleData;
        this.itemBundles = itemBundles;
        this.animationBundles = animationBundles;
        this.avatars = avatars;
        this.params = params;
        this.priorityParams = priorityParams;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FUBundleData getConfigBundle() {
        return this.configBundle;
    }

    public final ArrayList<FUBundleData> component3() {
        return this.itemBundles;
    }

    public final ArrayList<FUAnimationBundleData> component4() {
        return this.animationBundles;
    }

    public final ArrayList<FUAAvatarData> component5() {
        return this.avatars;
    }

    public final LinkedHashMap<String, InterfaceC2906a<s>> component6() {
        return this.params;
    }

    public final LinkedHashMap<String, InterfaceC2906a<s>> component7() {
        return this.priorityParams;
    }

    public final FUASceneData copy(long id2, FUBundleData configBundle, ArrayList<FUBundleData> itemBundles, ArrayList<FUAnimationBundleData> animationBundles, ArrayList<FUAAvatarData> avatars, LinkedHashMap<String, InterfaceC2906a<s>> params, LinkedHashMap<String, InterfaceC2906a<s>> priorityParams) {
        l.f(itemBundles, "itemBundles");
        l.f(animationBundles, "animationBundles");
        l.f(avatars, "avatars");
        l.f(params, "params");
        l.f(priorityParams, "priorityParams");
        return new FUASceneData(id2, configBundle, itemBundles, animationBundles, avatars, params, priorityParams);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FUASceneData)) {
            return false;
        }
        FUASceneData fUASceneData = (FUASceneData) other;
        return this.id == fUASceneData.id && l.a(this.configBundle, fUASceneData.configBundle) && l.a(this.itemBundles, fUASceneData.itemBundles) && l.a(this.animationBundles, fUASceneData.animationBundles) && l.a(this.avatars, fUASceneData.avatars) && l.a(this.params, fUASceneData.params) && l.a(this.priorityParams, fUASceneData.priorityParams);
    }

    public final ArrayList<FUAnimationBundleData> getAnimationBundles() {
        return this.animationBundles;
    }

    public final ArrayList<FUAAvatarData> getAvatars() {
        return this.avatars;
    }

    public final FUBundleData getConfigBundle() {
        return this.configBundle;
    }

    public final long getId() {
        return this.id;
    }

    public final ArrayList<FUBundleData> getItemBundles() {
        return this.itemBundles;
    }

    public final LinkedHashMap<String, InterfaceC2906a<s>> getParams() {
        return this.params;
    }

    public final LinkedHashMap<String, InterfaceC2906a<s>> getPriorityParams() {
        return this.priorityParams;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.id) * 31;
        FUBundleData fUBundleData = this.configBundle;
        int iHashCode2 = (iHashCode + (fUBundleData != null ? fUBundleData.hashCode() : 0)) * 31;
        ArrayList<FUBundleData> arrayList = this.itemBundles;
        int iHashCode3 = (iHashCode2 + (arrayList != null ? arrayList.hashCode() : 0)) * 31;
        ArrayList<FUAnimationBundleData> arrayList2 = this.animationBundles;
        int iHashCode4 = (iHashCode3 + (arrayList2 != null ? arrayList2.hashCode() : 0)) * 31;
        ArrayList<FUAAvatarData> arrayList3 = this.avatars;
        int iHashCode5 = (iHashCode4 + (arrayList3 != null ? arrayList3.hashCode() : 0)) * 31;
        LinkedHashMap<String, InterfaceC2906a<s>> linkedHashMap = this.params;
        int iHashCode6 = (iHashCode5 + (linkedHashMap != null ? linkedHashMap.hashCode() : 0)) * 31;
        LinkedHashMap<String, InterfaceC2906a<s>> linkedHashMap2 = this.priorityParams;
        return iHashCode6 + (linkedHashMap2 != null ? linkedHashMap2.hashCode() : 0);
    }

    public final void setConfigBundle(FUBundleData fUBundleData) {
        this.configBundle = fUBundleData;
    }

    public final void setParams(LinkedHashMap<String, InterfaceC2906a<s>> linkedHashMap) {
        l.f(linkedHashMap, "<set-?>");
        this.params = linkedHashMap;
    }

    public final void setPriorityParams(LinkedHashMap<String, InterfaceC2906a<s>> linkedHashMap) {
        l.f(linkedHashMap, "<set-?>");
        this.priorityParams = linkedHashMap;
    }

    public String toString() {
        return "FUASceneData(id=" + this.id + ", configBundle=" + this.configBundle + ", itemBundles=" + this.itemBundles + ", animationBundles=" + this.animationBundles + ", avatars=" + this.avatars + ", params=" + this.params + ", priorityParams=" + this.priorityParams + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0049: CONSTRUCTOR 
      (r11v0 long)
      (wrap:com.faceunity.core.entity.FUBundleData:?: TERNARY null = ((wrap:int:0x0000: ARITH (r19v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (null com.faceunity.core.entity.FUBundleData) : (r13v0 com.faceunity.core.entity.FUBundleData))
      (wrap:java.util.ArrayList:?: TERNARY null = ((wrap:int:0x0008: ARITH (r19v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0011: CONSTRUCTOR  A[MD:():void (c), WRAPPED] (LINE:2) call: java.util.ArrayList.<init>():void type: CONSTRUCTOR) : (r14v0 java.util.ArrayList))
      (wrap:java.util.ArrayList:?: TERNARY null = ((wrap:int:0x0014: ARITH (r19v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x001d: CONSTRUCTOR  A[MD:():void (c), WRAPPED] (LINE:3) call: java.util.ArrayList.<init>():void type: CONSTRUCTOR) : (r15v0 java.util.ArrayList))
      (wrap:java.util.ArrayList:?: TERNARY null = ((wrap:int:0x0020: ARITH (r19v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0029: CONSTRUCTOR  A[MD:():void (c), WRAPPED] (LINE:4) call: java.util.ArrayList.<init>():void type: CONSTRUCTOR) : (r16v0 java.util.ArrayList))
      (wrap:java.util.LinkedHashMap:?: TERNARY null = ((wrap:int:0x002d: ARITH (r19v0 int) & (32 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0036: CONSTRUCTOR  A[MD:():void (c), WRAPPED] (LINE:5) call: java.util.LinkedHashMap.<init>():void type: CONSTRUCTOR) : (r17v0 java.util.LinkedHashMap))
      (wrap:java.util.LinkedHashMap:?: TERNARY null = ((wrap:int:0x003a: ARITH (r19v0 int) & (64 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0043: CONSTRUCTOR  A[MD:():void (c), WRAPPED] (LINE:6) call: java.util.LinkedHashMap.<init>():void type: CONSTRUCTOR) : (r18v0 java.util.LinkedHashMap))
     A[MD:(long, com.faceunity.core.entity.FUBundleData, java.util.ArrayList<com.faceunity.core.entity.FUBundleData>, java.util.ArrayList<com.faceunity.core.entity.FUAnimationBundleData>, java.util.ArrayList<com.faceunity.core.avatar.entity.FUAAvatarData>, java.util.LinkedHashMap<java.lang.String, lf.a<We.s>>, java.util.LinkedHashMap<java.lang.String, lf.a<We.s>>):void (m)] (LINE:6) call: com.faceunity.core.avatar.entity.FUASceneData.<init>(long, com.faceunity.core.entity.FUBundleData, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, java.util.LinkedHashMap, java.util.LinkedHashMap):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ FUASceneData(long j10, FUBundleData fUBundleData, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, (i10 & 2) != 0 ? null : fUBundleData, (i10 & 4) != 0 ? new ArrayList() : arrayList, (i10 & 8) != 0 ? new ArrayList() : arrayList2, (i10 & 16) != 0 ? new ArrayList() : arrayList3, (i10 & 32) != 0 ? new LinkedHashMap() : linkedHashMap, (i10 & 64) != 0 ? new LinkedHashMap() : linkedHashMap2);
    }
}
