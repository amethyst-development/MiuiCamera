package com.faceunity.core.entity;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.xiaomi.onetrack.api.al;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001b\b\u0016\u0018\u00002\u00020\u0001Bg\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u000eJ\b\u0010\u001d\u001a\u00020\u0000H\u0016J\b\u0010\u001e\u001a\u00020\u0003H\u0016J\u0006\u0010\u001f\u001a\u00020\u0007J\u0010\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0000H\u0016J\u0006\u0010\"\u001a\u00020\u0007J\u0006\u0010#\u001a\u00020\u0007J\u0006\u0010$\u001a\u00020\u0007R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0015\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u001a\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006%"}, d2 = {"Lcom/faceunity/core/entity/FUAnimationBundleData;", "Lcom/faceunity/core/entity/FUBundleData;", al.f19770I, "", "name", "nodeName", "repeatable", "", "internalLerp", "probability", "", "randomGroupMark", "randomGroupIndex", "randomGroupRepeatable", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "getInternalLerp", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getNodeName", "()Ljava/lang/String;", "getProbability", "()I", "getRandomGroupIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRandomGroupMark", "getRandomGroupRepeatable", "getRepeatable", "()Z", "clone", "getDataMark", "isDefaultNode", "isEqual", "data", "isHeadNode", "isSupportRandom", "isSupportRandomGroup", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public class FUAnimationBundleData extends FUBundleData {
    private final Boolean internalLerp;
    private final String nodeName;
    private final int probability;
    private final Integer randomGroupIndex;
    private final String randomGroupMark;
    private final Boolean randomGroupRepeatable;
    private final boolean repeatable;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public FUAnimationBundleData(String str) {
        this(str, null, null, false, null, 0, null, null, null, TypedValues.PositionType.TYPE_POSITION_TYPE, null);
    }

    @Override // com.faceunity.core.entity.FUBundleData
    public String getDataMark() {
        return this.nodeName + "_" + getPath() + "_" + this.repeatable;
    }

    public final Boolean getInternalLerp() {
        return this.internalLerp;
    }

    public final String getNodeName() {
        return this.nodeName;
    }

    public final int getProbability() {
        return this.probability;
    }

    public final Integer getRandomGroupIndex() {
        return this.randomGroupIndex;
    }

    public final String getRandomGroupMark() {
        return this.randomGroupMark;
    }

    public final Boolean getRandomGroupRepeatable() {
        return this.randomGroupRepeatable;
    }

    public final boolean getRepeatable() {
        return this.repeatable;
    }

    public final boolean isDefaultNode() {
        return l.a(this.nodeName, FULogicNodeEnum.DEFAULT.getNodeName());
    }

    public boolean isEqual(FUAnimationBundleData data) {
        l.f(data, "data");
        return l.a(getPath(), data.getPath()) && l.a(this.nodeName, data.nodeName) && this.repeatable == data.repeatable;
    }

    public final boolean isHeadNode() {
        return l.a(this.nodeName, FULogicNodeEnum.HEAD_ANIMATION.getNodeName());
    }

    public final boolean isSupportRandom() {
        return l.a(this.nodeName, FULogicNodeEnum.IDLE.getNodeName()) || l.a(this.nodeName, FULogicNodeEnum.TALK.getNodeName()) || l.a(this.nodeName, FULogicNodeEnum.LISTEN.getNodeName());
    }

    public final boolean isSupportRandomGroup() {
        return l.a(this.nodeName, FULogicNodeEnum.LISTEN.getNodeName());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public FUAnimationBundleData(String str, String str2) {
        this(str, str2, null, false, null, 0, null, null, null, TypedValues.PositionType.TYPE_CURVE_FIT, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: clone()Lcom/faceunity/core/entity/FUBundleData; */
    @Override // com.faceunity.core.entity.FUBundleData
    public FUAnimationBundleData clone() {
        return new FUAnimationBundleData(getPath(), getName(), this.nodeName, this.repeatable, this.internalLerp, this.probability, this.randomGroupMark, this.randomGroupIndex, this.randomGroupRepeatable);
    }

    public FUAnimationBundleData(String str, String str2, String str3) {
        this(str, str2, str3, false, null, 0, null, null, null, TypedValues.PositionType.TYPE_PERCENT_HEIGHT, null);
    }

    public FUAnimationBundleData(String str, String str2, String str3, boolean z4) {
        this(str, str2, str3, z4, null, 0, null, null, null, 496, null);
    }

    public FUAnimationBundleData(String str, String str2, String str3, boolean z4, Boolean bool) {
        this(str, str2, str3, z4, bool, 0, null, null, null, 480, null);
    }

    public FUAnimationBundleData(String str, String str2, String str3, boolean z4, Boolean bool, int i10) {
        this(str, str2, str3, z4, bool, i10, null, null, null, 448, null);
    }

    public FUAnimationBundleData(String str, String str2, String str3, boolean z4, Boolean bool, int i10, String str4) {
        this(str, str2, str3, z4, bool, i10, str4, null, null, 384, null);
    }

    public FUAnimationBundleData(String str, String str2, String str3, boolean z4, Boolean bool, int i10, String str4, Integer num) {
        this(str, str2, str3, z4, bool, i10, str4, num, null, 256, null);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x005a: CONSTRUCTOR 
      (r11v0 java.lang.String)
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x0002: ARITH (r20v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0009: INVOKE 
      (wrap:com.faceunity.core.entity.FUBundleData$Companion:0x0006: SGET  A[WRAPPED] (LINE:9) com.faceunity.core.entity.FUBundleData.Companion com.faceunity.core.entity.FUBundleData$Companion)
      (r11v0 java.lang.String)
     VIRTUAL call: com.faceunity.core.entity.FUBundleData.Companion.getFileName(java.lang.String):java.lang.String A[MD:(java.lang.String):java.lang.String (m), WRAPPED] (LINE:9)) : (r12v0 java.lang.String))
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x0010: ARITH (r20v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0016: INVOKE 
      (wrap:com.faceunity.core.entity.FULogicNodeEnum:0x0014: SGET  A[WRAPPED] com.faceunity.core.entity.FULogicNodeEnum.DEFAULT com.faceunity.core.entity.FULogicNodeEnum)
     VIRTUAL call: com.faceunity.core.entity.FULogicNodeEnum.getNodeName():java.lang.String A[MD:():java.lang.String (m), WRAPPED]) : (r13v0 java.lang.String))
      (wrap:boolean:?: TERNARY null = ((wrap:int:0x001c: ARITH (r20v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? true : (r14v0 boolean))
      (wrap:java.lang.Boolean:?: TERNARY null = ((wrap:int:0x0024: ARITH (r20v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? (null java.lang.Boolean) : (r15v0 java.lang.Boolean))
      (wrap:int:?: TERNARY null = ((wrap:int:0x002c: ARITH (r20v0 int) & (32 int) A[WRAPPED]) == (0 int)) ? (r16v0 int) : (1 int))
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x0033: ARITH (r20v0 int) & (64 int) A[WRAPPED]) != (0 int)) ? (null java.lang.String) : (r17v0 java.lang.String))
      (wrap:java.lang.Integer:?: TERNARY null = ((wrap:int:0x003b: ARITH (r20v0 int) & (128 int) A[WRAPPED]) != (0 int)) ? (null java.lang.Integer) : (r18v0 java.lang.Integer))
      (wrap:java.lang.Boolean:?: TERNARY null = ((wrap:int:0x0043: ARITH (r20v0 int) & (256 int) A[WRAPPED]) == (0 int)) ? (r19v0 java.lang.Boolean) : (null java.lang.Boolean))
     A[MD:(java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.Boolean, int, java.lang.String, java.lang.Integer, java.lang.Boolean):void (m)] (LINE:10) call: com.faceunity.core.entity.FUAnimationBundleData.<init>(java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.Boolean, int, java.lang.String, java.lang.Integer, java.lang.Boolean):void type: THIS */
    public /* synthetic */ FUAnimationBundleData(String str, String str2, String str3, boolean z4, Boolean bool, int i10, String str4, Integer num, Boolean bool2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? FUBundleData.INSTANCE.getFileName(str) : str2, (i11 & 4) != 0 ? FULogicNodeEnum.DEFAULT.getNodeName() : str3, (i11 & 8) != 0 ? true : z4, (i11 & 16) != 0 ? null : bool, (i11 & 32) == 0 ? i10 : 1, (i11 & 64) != 0 ? null : str4, (i11 & 128) != 0 ? null : num, (i11 & 256) == 0 ? bool2 : null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FUAnimationBundleData(String path, String name, String nodeName, boolean z4, Boolean bool, int i10, String str, Integer num, Boolean bool2) {
        super(path, name, null, null, 12, null);
        l.f(path, "path");
        l.f(name, "name");
        l.f(nodeName, "nodeName");
        this.nodeName = nodeName;
        this.repeatable = z4;
        this.internalLerp = bool;
        this.probability = i10;
        this.randomGroupMark = str;
        this.randomGroupIndex = num;
        this.randomGroupRepeatable = bool2;
    }
}
