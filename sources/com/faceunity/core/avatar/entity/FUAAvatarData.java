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
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001BÁ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0004j\b\u0012\u0004\u0012\u00020\b`\u0006\u00120\b\u0002\u0010\u000f\u001a*\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\nj\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f`\u000e\u00120\b\u0002\u0010\u0010\u001a*\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\nj\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f`\u000e\u0012\u0018\b\u0002\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0004j\b\u0012\u0004\u0012\u00020\b`\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J \u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0004j\b\u0012\u0004\u0012\u00020\b`\u0006HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J8\u0010\u0019\u001a*\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\nj\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f`\u000eHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ8\u0010\u001b\u001a*\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\nj\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f`\u000eHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ \u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0004j\b\u0012\u0004\u0012\u00020\b`\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0017JÌ\u0001\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00062\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0004j\b\u0012\u0004\u0012\u00020\b`\u000620\b\u0002\u0010\u000f\u001a*\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\nj\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f`\u000e20\b\u0002\u0010\u0010\u001a*\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\nj\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f`\u000e2\u0018\b\u0002\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0004j\b\u0012\u0004\u0012\u00020\b`\u0006HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u0015R'\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b+\u0010\u0017R'\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0004j\b\u0012\u0004\u0012\u00020\b`\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b,\u0010\u0017R?\u0010\u000f\u001a*\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\nj\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f`\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010-\u001a\u0004\b.\u0010\u001aRJ\u0010\u0010\u001a*\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\nj\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f`\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010-\u001a\u0004\b/\u0010\u001a\"\u0004\b0\u00101R'\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0004j\b\u0012\u0004\u0012\u00020\b`\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010*\u001a\u0004\b2\u0010\u0017¨\u00063"}, d2 = {"Lcom/faceunity/core/avatar/entity/FUAAvatarData;", "", "", TtmlNode.ATTR_ID, "Ljava/util/ArrayList;", "Lcom/faceunity/core/entity/FUBundleData;", "Lkotlin/collections/ArrayList;", "itemBundles", "Lcom/faceunity/core/entity/FUAnimationBundleData;", "animationBundles", "Ljava/util/LinkedHashMap;", "", "Lkotlin/Function0;", "LWe/s;", "Lkotlin/collections/LinkedHashMap;", "param", "priorityParams", "currentAnimationData", "<init>", "(JLjava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/LinkedHashMap;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;)V", "component1", "()J", "component2", "()Ljava/util/ArrayList;", "component3", "component4", "()Ljava/util/LinkedHashMap;", "component5", "component6", "copy", "(JLjava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/LinkedHashMap;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;)Lcom/faceunity/core/avatar/entity/FUAAvatarData;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getId", "Ljava/util/ArrayList;", "getItemBundles", "getAnimationBundles", "Ljava/util/LinkedHashMap;", "getParam", "getPriorityParams", "setPriorityParams", "(Ljava/util/LinkedHashMap;)V", "getCurrentAnimationData", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final /* data */ class FUAAvatarData {
    private final ArrayList<FUAnimationBundleData> animationBundles;
    private final ArrayList<FUAnimationBundleData> currentAnimationData;
    private final long id;
    private final ArrayList<FUBundleData> itemBundles;
    private final LinkedHashMap<String, InterfaceC2906a<s>> param;
    private LinkedHashMap<String, InterfaceC2906a<s>> priorityParams;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public FUAAvatarData(long j10, ArrayList<FUBundleData> itemBundles, ArrayList<FUAnimationBundleData> animationBundles, LinkedHashMap<String, InterfaceC2906a<s>> param, LinkedHashMap<String, InterfaceC2906a<s>> priorityParams, ArrayList<FUAnimationBundleData> currentAnimationData) {
        l.f(itemBundles, "itemBundles");
        l.f(animationBundles, "animationBundles");
        l.f(param, "param");
        l.f(priorityParams, "priorityParams");
        l.f(currentAnimationData, "currentAnimationData");
        this.id = j10;
        this.itemBundles = itemBundles;
        this.animationBundles = animationBundles;
        this.param = param;
        this.priorityParams = priorityParams;
        this.currentAnimationData = currentAnimationData;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    public final ArrayList<FUBundleData> component2() {
        return this.itemBundles;
    }

    public final ArrayList<FUAnimationBundleData> component3() {
        return this.animationBundles;
    }

    public final LinkedHashMap<String, InterfaceC2906a<s>> component4() {
        return this.param;
    }

    public final LinkedHashMap<String, InterfaceC2906a<s>> component5() {
        return this.priorityParams;
    }

    public final ArrayList<FUAnimationBundleData> component6() {
        return this.currentAnimationData;
    }

    public final FUAAvatarData copy(long id2, ArrayList<FUBundleData> itemBundles, ArrayList<FUAnimationBundleData> animationBundles, LinkedHashMap<String, InterfaceC2906a<s>> param, LinkedHashMap<String, InterfaceC2906a<s>> priorityParams, ArrayList<FUAnimationBundleData> currentAnimationData) {
        l.f(itemBundles, "itemBundles");
        l.f(animationBundles, "animationBundles");
        l.f(param, "param");
        l.f(priorityParams, "priorityParams");
        l.f(currentAnimationData, "currentAnimationData");
        return new FUAAvatarData(id2, itemBundles, animationBundles, param, priorityParams, currentAnimationData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FUAAvatarData)) {
            return false;
        }
        FUAAvatarData fUAAvatarData = (FUAAvatarData) other;
        return this.id == fUAAvatarData.id && l.a(this.itemBundles, fUAAvatarData.itemBundles) && l.a(this.animationBundles, fUAAvatarData.animationBundles) && l.a(this.param, fUAAvatarData.param) && l.a(this.priorityParams, fUAAvatarData.priorityParams) && l.a(this.currentAnimationData, fUAAvatarData.currentAnimationData);
    }

    public final ArrayList<FUAnimationBundleData> getAnimationBundles() {
        return this.animationBundles;
    }

    public final ArrayList<FUAnimationBundleData> getCurrentAnimationData() {
        return this.currentAnimationData;
    }

    public final long getId() {
        return this.id;
    }

    public final ArrayList<FUBundleData> getItemBundles() {
        return this.itemBundles;
    }

    public final LinkedHashMap<String, InterfaceC2906a<s>> getParam() {
        return this.param;
    }

    public final LinkedHashMap<String, InterfaceC2906a<s>> getPriorityParams() {
        return this.priorityParams;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.id) * 31;
        ArrayList<FUBundleData> arrayList = this.itemBundles;
        int iHashCode2 = (iHashCode + (arrayList != null ? arrayList.hashCode() : 0)) * 31;
        ArrayList<FUAnimationBundleData> arrayList2 = this.animationBundles;
        int iHashCode3 = (iHashCode2 + (arrayList2 != null ? arrayList2.hashCode() : 0)) * 31;
        LinkedHashMap<String, InterfaceC2906a<s>> linkedHashMap = this.param;
        int iHashCode4 = (iHashCode3 + (linkedHashMap != null ? linkedHashMap.hashCode() : 0)) * 31;
        LinkedHashMap<String, InterfaceC2906a<s>> linkedHashMap2 = this.priorityParams;
        int iHashCode5 = (iHashCode4 + (linkedHashMap2 != null ? linkedHashMap2.hashCode() : 0)) * 31;
        ArrayList<FUAnimationBundleData> arrayList3 = this.currentAnimationData;
        return iHashCode5 + (arrayList3 != null ? arrayList3.hashCode() : 0);
    }

    public final void setPriorityParams(LinkedHashMap<String, InterfaceC2906a<s>> linkedHashMap) {
        l.f(linkedHashMap, "<set-?>");
        this.priorityParams = linkedHashMap;
    }

    public String toString() {
        return "FUAAvatarData(id=" + this.id + ", itemBundles=" + this.itemBundles + ", animationBundles=" + this.animationBundles + ", param=" + this.param + ", priorityParams=" + this.priorityParams + ", currentAnimationData=" + this.currentAnimationData + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x003f: CONSTRUCTOR 
      (r10v0 long)
      (wrap:java.util.ArrayList:?: TERNARY null = ((wrap:int:0x0000: ARITH (r17v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0009: CONSTRUCTOR  A[MD:():void (c), WRAPPED] (LINE:2) call: java.util.ArrayList.<init>():void type: CONSTRUCTOR) : (r12v0 java.util.ArrayList))
      (wrap:java.util.ArrayList:?: TERNARY null = ((wrap:int:0x000c: ARITH (r17v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0015: CONSTRUCTOR  A[MD:():void (c), WRAPPED] (LINE:3) call: java.util.ArrayList.<init>():void type: CONSTRUCTOR) : (r13v0 java.util.ArrayList))
      (wrap:java.util.LinkedHashMap:?: TERNARY null = ((wrap:int:0x0018: ARITH (r17v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0021: CONSTRUCTOR  A[MD:():void (c), WRAPPED] (LINE:4) call: java.util.LinkedHashMap.<init>():void type: CONSTRUCTOR) : (r14v0 java.util.LinkedHashMap))
      (wrap:java.util.LinkedHashMap:?: TERNARY null = ((wrap:int:0x0024: ARITH (r17v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x002d: CONSTRUCTOR  A[MD:():void (c), WRAPPED] (LINE:5) call: java.util.LinkedHashMap.<init>():void type: CONSTRUCTOR) : (r15v0 java.util.LinkedHashMap))
      (wrap:java.util.ArrayList:?: TERNARY null = ((wrap:int:0x0030: ARITH (r17v0 int) & (32 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0039: CONSTRUCTOR  A[MD:():void (c), WRAPPED] (LINE:6) call: java.util.ArrayList.<init>():void type: CONSTRUCTOR) : (r16v0 java.util.ArrayList))
     A[MD:(long, java.util.ArrayList<com.faceunity.core.entity.FUBundleData>, java.util.ArrayList<com.faceunity.core.entity.FUAnimationBundleData>, java.util.LinkedHashMap<java.lang.String, lf.a<We.s>>, java.util.LinkedHashMap<java.lang.String, lf.a<We.s>>, java.util.ArrayList<com.faceunity.core.entity.FUAnimationBundleData>):void (m)] (LINE:6) call: com.faceunity.core.avatar.entity.FUAAvatarData.<init>(long, java.util.ArrayList, java.util.ArrayList, java.util.LinkedHashMap, java.util.LinkedHashMap, java.util.ArrayList):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ FUAAvatarData(long j10, ArrayList arrayList, ArrayList arrayList2, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, ArrayList arrayList3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, (i10 & 2) != 0 ? new ArrayList() : arrayList, (i10 & 4) != 0 ? new ArrayList() : arrayList2, (i10 & 8) != 0 ? new LinkedHashMap() : linkedHashMap, (i10 & 16) != 0 ? new LinkedHashMap() : linkedHashMap2, (i10 & 32) != 0 ? new ArrayList() : arrayList3);
    }
}
