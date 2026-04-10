package com.faceunity.core.entity;

import com.xiaomi.onetrack.api.al;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\u0000H\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0000¨\u0006\r"}, d2 = {"Lcom/faceunity/core/entity/FUEmotionBundleData;", "Lcom/faceunity/core/entity/FUAnimationBundleData;", al.f19770I, "", "name", "repeatable", "", "internalLerp", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;)V", "clone", "getDataMark", "isEqual", "data", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class FUEmotionBundleData extends FUAnimationBundleData {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public FUEmotionBundleData(String str) {
        this(str, null, false, null, 14, null);
    }

    @Override // com.faceunity.core.entity.FUAnimationBundleData, com.faceunity.core.entity.FUBundleData
    public String getDataMark() {
        return getNodeName() + "_" + getPath() + "_" + getRepeatable();
    }

    public final boolean isEqual(FUEmotionBundleData data) {
        l.f(data, "data");
        return l.a(getPath(), data.getPath()) && l.a(getNodeName(), data.getNodeName()) && getRepeatable() == data.getRepeatable();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public FUEmotionBundleData(String str, String str2) {
        this(str, str2, false, null, 12, null);
    }

    public FUEmotionBundleData(String str, String str2, boolean z4) {
        this(str, str2, z4, null, 8, null);
    }

    /* JADX DEBUG: Method merged with bridge method: clone()Lcom/faceunity/core/entity/FUAnimationBundleData; */
    /* JADX DEBUG: Method merged with bridge method: clone()Lcom/faceunity/core/entity/FUBundleData; */
    @Override // com.faceunity.core.entity.FUAnimationBundleData, com.faceunity.core.entity.FUBundleData
    public FUEmotionBundleData clone() {
        return new FUEmotionBundleData(getPath(), getName(), getRepeatable(), getInternalLerp());
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0014: CONSTRUCTOR 
      (r1v0 java.lang.String)
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x0000: ARITH (r5v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (wrap:java.lang.String:0x0006: INVOKE 
      (wrap:com.faceunity.core.entity.FUBundleData$Companion:0x0004: SGET  A[WRAPPED] (LINE:4) com.faceunity.core.entity.FUBundleData.Companion com.faceunity.core.entity.FUBundleData$Companion)
      (r1v0 java.lang.String)
     VIRTUAL call: com.faceunity.core.entity.FUBundleData.Companion.getFileName(java.lang.String):java.lang.String A[MD:(java.lang.String):java.lang.String (m), WRAPPED] (LINE:4)) : (r2v0 java.lang.String))
      (wrap:boolean:?: TERNARY null = ((wrap:int:0x000a: ARITH (r5v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? true : (r3v0 boolean))
      (wrap:java.lang.Boolean:?: TERNARY null = ((wrap:int:0x000f: ARITH (r5v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (null java.lang.Boolean) : (r4v0 java.lang.Boolean))
     A[MD:(java.lang.String, java.lang.String, boolean, java.lang.Boolean):void (m)] (LINE:5) call: com.faceunity.core.entity.FUEmotionBundleData.<init>(java.lang.String, java.lang.String, boolean, java.lang.Boolean):void type: THIS */
    public /* synthetic */ FUEmotionBundleData(String str, String str2, boolean z4, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? FUBundleData.INSTANCE.getFileName(str) : str2, (i10 & 4) != 0 ? true : z4, (i10 & 8) != 0 ? null : bool);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FUEmotionBundleData(String path, String name, boolean z4, Boolean bool) {
        super(path, name, FULogicNodeEnum.HEAD_ANIMATION.getNodeName(), z4, bool, 0, null, null, null, 480, null);
        l.f(path, "path");
        l.f(name, "name");
    }
}
