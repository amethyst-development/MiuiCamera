package com.faceunity.core.entity;

import A.S;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012$\b\u0002\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0001`\t\u0012$\b\u0002\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b`\t\u0012\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u00050\fj\b\u0012\u0004\u0012\u00020\u0005`\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J%\u0010\u001e\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0001`\tHÆ\u0003J%\u0010\u001f\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b`\tHÆ\u0003J\u0019\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u00050\fj\b\u0012\u0004\u0012\u00020\u0005`\rHÆ\u0003J\t\u0010!\u001a\u00020\u000fHÆ\u0003J\u008d\u0001\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052$\b\u0002\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0001`\t2$\b\u0002\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b`\t2\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u00050\fj\b\u0012\u0004\u0012\u00020\u0005`\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u0010#\u001a\u00020\u000f2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R!\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u00050\fj\b\u0012\u0004\u0012\u00020\u0005`\r¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R-\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0001`\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR-\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b`\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001a¨\u0006("}, d2 = {"Lcom/faceunity/core/entity/FUFeaturesData;", "", TtmlNode.ATTR_ID, "", "bundle", "Lcom/faceunity/core/entity/FUBundleData;", "params", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "texPaths", "childBundles", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "enable", "", "(JLcom/faceunity/core/entity/FUBundleData;Ljava/util/LinkedHashMap;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Z)V", "getBundle", "()Lcom/faceunity/core/entity/FUBundleData;", "getChildBundles", "()Ljava/util/ArrayList;", "getEnable", "()Z", "getId", "()J", "getParams", "()Ljava/util/LinkedHashMap;", "getTexPaths", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final /* data */ class FUFeaturesData {
    private final FUBundleData bundle;
    private final ArrayList<FUBundleData> childBundles;
    private final boolean enable;
    private final long id;
    private final LinkedHashMap<String, Object> params;
    private final LinkedHashMap<String, String> texPaths;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public FUFeaturesData(long j10, FUBundleData bundle, LinkedHashMap<String, Object> params, LinkedHashMap<String, String> texPaths, ArrayList<FUBundleData> childBundles, boolean z4) {
        l.f(bundle, "bundle");
        l.f(params, "params");
        l.f(texPaths, "texPaths");
        l.f(childBundles, "childBundles");
        this.id = j10;
        this.bundle = bundle;
        this.params = params;
        this.texPaths = texPaths;
        this.childBundles = childBundles;
        this.enable = z4;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FUBundleData getBundle() {
        return this.bundle;
    }

    public final LinkedHashMap<String, Object> component3() {
        return this.params;
    }

    public final LinkedHashMap<String, String> component4() {
        return this.texPaths;
    }

    public final ArrayList<FUBundleData> component5() {
        return this.childBundles;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    public final FUFeaturesData copy(long id2, FUBundleData bundle, LinkedHashMap<String, Object> params, LinkedHashMap<String, String> texPaths, ArrayList<FUBundleData> childBundles, boolean enable) {
        l.f(bundle, "bundle");
        l.f(params, "params");
        l.f(texPaths, "texPaths");
        l.f(childBundles, "childBundles");
        return new FUFeaturesData(id2, bundle, params, texPaths, childBundles, enable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FUFeaturesData)) {
            return false;
        }
        FUFeaturesData fUFeaturesData = (FUFeaturesData) other;
        return this.id == fUFeaturesData.id && l.a(this.bundle, fUFeaturesData.bundle) && l.a(this.params, fUFeaturesData.params) && l.a(this.texPaths, fUFeaturesData.texPaths) && l.a(this.childBundles, fUFeaturesData.childBundles) && this.enable == fUFeaturesData.enable;
    }

    public final FUBundleData getBundle() {
        return this.bundle;
    }

    public final ArrayList<FUBundleData> getChildBundles() {
        return this.childBundles;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final long getId() {
        return this.id;
    }

    public final LinkedHashMap<String, Object> getParams() {
        return this.params;
    }

    public final LinkedHashMap<String, String> getTexPaths() {
        return this.texPaths;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    public int hashCode() {
        int iHashCode = Long.hashCode(this.id) * 31;
        FUBundleData fUBundleData = this.bundle;
        int iHashCode2 = (iHashCode + (fUBundleData != null ? fUBundleData.hashCode() : 0)) * 31;
        LinkedHashMap<String, Object> linkedHashMap = this.params;
        int iHashCode3 = (iHashCode2 + (linkedHashMap != null ? linkedHashMap.hashCode() : 0)) * 31;
        LinkedHashMap<String, String> linkedHashMap2 = this.texPaths;
        int iHashCode4 = (iHashCode3 + (linkedHashMap2 != null ? linkedHashMap2.hashCode() : 0)) * 31;
        ArrayList<FUBundleData> arrayList = this.childBundles;
        int iHashCode5 = (iHashCode4 + (arrayList != null ? arrayList.hashCode() : 0)) * 31;
        boolean z4 = this.enable;
        ?? r32 = z4;
        if (z4) {
            r32 = 1;
        }
        return iHashCode5 + r32;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("FUFeaturesData(id=");
        sb2.append(this.id);
        sb2.append(", bundle=");
        sb2.append(this.bundle);
        sb2.append(", params=");
        sb2.append(this.params);
        sb2.append(", texPaths=");
        sb2.append(this.texPaths);
        sb2.append(", childBundles=");
        sb2.append(this.childBundles);
        sb2.append(", enable=");
        return S.j(sb2, this.enable, ")");
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0030: CONSTRUCTOR 
      (r10v0 long)
      (r12v0 com.faceunity.core.entity.FUBundleData)
      (wrap:java.util.LinkedHashMap:?: TERNARY null = ((wrap:int:0x0000: ARITH (r17v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0009: CONSTRUCTOR  A[MD:():void (c), WRAPPED] (LINE:2) call: java.util.LinkedHashMap.<init>():void type: CONSTRUCTOR) : (r13v0 java.util.LinkedHashMap))
      (wrap:java.util.LinkedHashMap:?: TERNARY null = ((wrap:int:0x000c: ARITH (r17v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0015: CONSTRUCTOR  A[MD:():void (c), WRAPPED] (LINE:3) call: java.util.LinkedHashMap.<init>():void type: CONSTRUCTOR) : (r14v0 java.util.LinkedHashMap))
      (wrap:java.util.ArrayList:?: TERNARY null = ((wrap:int:0x0018: ARITH (r17v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0021: CONSTRUCTOR  A[MD:():void (c), WRAPPED] (LINE:4) call: java.util.ArrayList.<init>():void type: CONSTRUCTOR) : (r15v0 java.util.ArrayList))
      (wrap:boolean:?: TERNARY null = ((wrap:int:0x0024: ARITH (r17v0 int) & (32 int) A[WRAPPED]) != (0 int)) ? true : (r16v0 boolean))
     A[MD:(long, com.faceunity.core.entity.FUBundleData, java.util.LinkedHashMap<java.lang.String, java.lang.Object>, java.util.LinkedHashMap<java.lang.String, java.lang.String>, java.util.ArrayList<com.faceunity.core.entity.FUBundleData>, boolean):void (m)] (LINE:5) call: com.faceunity.core.entity.FUFeaturesData.<init>(long, com.faceunity.core.entity.FUBundleData, java.util.LinkedHashMap, java.util.LinkedHashMap, java.util.ArrayList, boolean):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ FUFeaturesData(long j10, FUBundleData fUBundleData, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, ArrayList arrayList, boolean z4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, fUBundleData, (i10 & 4) != 0 ? new LinkedHashMap() : linkedHashMap, (i10 & 8) != 0 ? new LinkedHashMap() : linkedHashMap2, (i10 & 16) != 0 ? new ArrayList() : arrayList, (i10 & 32) != 0 ? true : z4);
    }
}
