package com.faceunity.core.entity;

import com.xiaomi.onetrack.api.al;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import org.apache.poi.hssf.record.BOFRecord;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u009b\u0001\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\u0018\b\u0002\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u000fj\b\u0012\u0004\u0012\u00020\u0001`\u0010\u0012\u0018\b\u0002\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u000fj\b\u0012\u0004\u0012\u00020\u0012`\u0010¢\u0006\u0002\u0010\u0013J\b\u0010\u0017\u001a\u00020\u0000H\u0016J\u0010\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0001H\u0016J\u000e\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0000R!\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u000fj\b\u0012\u0004\u0012\u00020\u0001`\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R!\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u000fj\b\u0012\u0004\u0012\u00020\u0012`\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/faceunity/core/entity/FUGroupAnimationBundleData;", "Lcom/faceunity/core/entity/FUAnimationBundleData;", al.f19770I, "", "name", "nodeName", "repeatable", "", "internalLerp", "probability", "", "randomGroupMark", "randomGroupIndex", "randomGroupRepeatable", "subAnimations", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "subProps", "Lcom/faceunity/core/entity/FUBundleData;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "getSubAnimations", "()Ljava/util/ArrayList;", "getSubProps", "clone", "isEqual", "data", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class FUGroupAnimationBundleData extends FUAnimationBundleData {
    private final ArrayList<FUAnimationBundleData> subAnimations;
    private final ArrayList<FUBundleData> subProps;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public FUGroupAnimationBundleData(String str) {
        this(str, null, null, false, null, 0, null, null, null, null, null, 2046, null);
    }

    public final ArrayList<FUAnimationBundleData> getSubAnimations() {
        return this.subAnimations;
    }

    public final ArrayList<FUBundleData> getSubProps() {
        return this.subProps;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.faceunity.core.entity.FUAnimationBundleData
    public boolean isEqual(FUAnimationBundleData data) {
        l.f(data, "data");
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public FUGroupAnimationBundleData(String str, String str2) {
        this(str, str2, null, false, null, 0, null, null, null, null, null, 2044, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final boolean isEqual(FUGroupAnimationBundleData data) {
        l.f(data, "data");
        if (!l.a(getPath(), data.getPath()) || !l.a(getNodeName(), data.getNodeName()) || getRepeatable() != data.getRepeatable()) {
            return false;
        }
        HashSet hashSet = new HashSet();
        Iterator<T> it = this.subAnimations.iterator();
        while (it.hasNext()) {
            hashSet.add(((FUAnimationBundleData) it.next()).getPath());
        }
        Iterator<T> it2 = this.subProps.iterator();
        while (it2.hasNext()) {
            hashSet.add(((FUBundleData) it2.next()).getPath());
        }
        for (FUAnimationBundleData fUAnimationBundleData : data.subAnimations) {
            if (!hashSet.contains(fUAnimationBundleData.getPath())) {
                return false;
            }
            hashSet.remove(fUAnimationBundleData.getPath());
        }
        for (FUBundleData fUBundleData : data.subProps) {
            if (!hashSet.contains(fUBundleData.getPath())) {
                return false;
            }
            hashSet.remove(fUBundleData.getPath());
        }
        return hashSet.isEmpty();
    }

    public FUGroupAnimationBundleData(String str, String str2, String str3) {
        this(str, str2, str3, false, null, 0, null, null, null, null, null, 2040, null);
    }

    /* JADX DEBUG: Method merged with bridge method: clone()Lcom/faceunity/core/entity/FUAnimationBundleData; */
    /* JADX DEBUG: Method merged with bridge method: clone()Lcom/faceunity/core/entity/FUBundleData; */
    @Override // com.faceunity.core.entity.FUAnimationBundleData, com.faceunity.core.entity.FUBundleData
    public FUGroupAnimationBundleData clone() {
        FUGroupAnimationBundleData fUGroupAnimationBundleData = new FUGroupAnimationBundleData(getPath(), getName(), getNodeName(), getRepeatable(), getInternalLerp(), getProbability(), getRandomGroupMark(), getRandomGroupIndex(), getRandomGroupRepeatable(), null, null, BOFRecord.VERSION, null);
        Iterator<T> it = this.subAnimations.iterator();
        while (it.hasNext()) {
            fUGroupAnimationBundleData.subAnimations.add(((FUAnimationBundleData) it.next()).clone());
        }
        Iterator<T> it2 = this.subProps.iterator();
        while (it2.hasNext()) {
            fUGroupAnimationBundleData.subProps.add(((FUBundleData) it2.next()).clone());
        }
        return fUGroupAnimationBundleData;
    }

    public FUGroupAnimationBundleData(String str, String str2, String str3, boolean z4) {
        this(str, str2, str3, z4, null, 0, null, null, null, null, null, 2032, null);
    }

    public FUGroupAnimationBundleData(String str, String str2, String str3, boolean z4, Boolean bool) {
        this(str, str2, str3, z4, bool, 0, null, null, null, null, null, 2016, null);
    }

    public FUGroupAnimationBundleData(String str, String str2, String str3, boolean z4, Boolean bool, int i10) {
        this(str, str2, str3, z4, bool, i10, null, null, null, null, null, 1984, null);
    }

    public FUGroupAnimationBundleData(String str, String str2, String str3, boolean z4, Boolean bool, int i10, String str4) {
        this(str, str2, str3, z4, bool, i10, str4, null, null, null, null, 1920, null);
    }

    public FUGroupAnimationBundleData(String str, String str2, String str3, boolean z4, Boolean bool, int i10, String str4, Integer num) {
        this(str, str2, str3, z4, bool, i10, str4, num, null, null, null, 1792, null);
    }

    public FUGroupAnimationBundleData(String str, String str2, String str3, boolean z4, Boolean bool, int i10, String str4, Integer num, Boolean bool2) {
        this(str, str2, str3, z4, bool, i10, str4, num, bool2, null, null, BOFRecord.VERSION, null);
    }

    public FUGroupAnimationBundleData(String str, String str2, String str3, boolean z4, Boolean bool, int i10, String str4, Integer num, Boolean bool2, ArrayList<FUAnimationBundleData> arrayList) {
        this(str, str2, str3, z4, bool, i10, str4, num, bool2, arrayList, null, 1024, null);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0078: CONSTRUCTOR 
      (r12v0 java.lang.String)
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x0002: ARITH (r23v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0009: INVOKE 
      (wrap:com.faceunity.core.entity.FUBundleData$Companion:0x0006: SGET  A[WRAPPED] (LINE:11) com.faceunity.core.entity.FUBundleData.Companion com.faceunity.core.entity.FUBundleData$Companion)
      (r12v0 java.lang.String)
     VIRTUAL call: com.faceunity.core.entity.FUBundleData.Companion.getFileName(java.lang.String):java.lang.String A[MD:(java.lang.String):java.lang.String (m), WRAPPED] (LINE:11)) : (r13v0 java.lang.String))
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x0010: ARITH (r23v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0016: INVOKE 
      (wrap:com.faceunity.core.entity.FULogicNodeEnum:0x0014: SGET  A[WRAPPED] (LINE:12) com.faceunity.core.entity.FULogicNodeEnum.DEFAULT com.faceunity.core.entity.FULogicNodeEnum)
     VIRTUAL call: com.faceunity.core.entity.FULogicNodeEnum.getNodeName():java.lang.String A[MD:():java.lang.String (m), WRAPPED] (LINE:12)) : (r14v0 java.lang.String))
      (wrap:boolean:?: TERNARY null = ((wrap:int:0x001c: ARITH (r23v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? true : (r15v0 boolean))
      (wrap:java.lang.Boolean:?: TERNARY null = ((wrap:int:0x0024: ARITH (r23v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? (null java.lang.Boolean) : (r16v0 java.lang.Boolean))
      (wrap:int:?: TERNARY null = ((wrap:int:0x002d: ARITH (r23v0 int) & (32 int) A[WRAPPED]) == (0 int)) ? (r17v0 int) : (1 int))
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x0034: ARITH (r23v0 int) & (64 int) A[WRAPPED]) != (0 int)) ? (null java.lang.String) : (r18v0 java.lang.String))
      (wrap:java.lang.Integer:?: TERNARY null = ((wrap:int:0x003c: ARITH (r23v0 int) & (128 int) A[WRAPPED]) != (0 int)) ? (null java.lang.Integer) : (r19v0 java.lang.Integer))
      (wrap:java.lang.Boolean:?: TERNARY null = ((wrap:int:0x0044: ARITH (r23v0 int) & (256 int) A[WRAPPED]) == (0 int)) ? (r20v0 java.lang.Boolean) : (null java.lang.Boolean))
      (wrap:java.util.ArrayList:?: TERNARY null = ((wrap:int:0x004b: ARITH (r23v0 int) & (512 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0051: CONSTRUCTOR  A[MD:():void (c), WRAPPED] (LINE:13) call: java.util.ArrayList.<init>():void type: CONSTRUCTOR) : (r21v0 java.util.ArrayList))
      (wrap:java.util.ArrayList:?: TERNARY null = ((wrap:int:0x0057: ARITH (r23v0 int) & (1024 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x005d: CONSTRUCTOR  A[MD:():void (c), WRAPPED] (LINE:14) call: java.util.ArrayList.<init>():void type: CONSTRUCTOR) : (r22v0 java.util.ArrayList))
     A[MD:(java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.Boolean, int, java.lang.String, java.lang.Integer, java.lang.Boolean, java.util.ArrayList<com.faceunity.core.entity.FUAnimationBundleData>, java.util.ArrayList<com.faceunity.core.entity.FUBundleData>):void (m)] (LINE:14) call: com.faceunity.core.entity.FUGroupAnimationBundleData.<init>(java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.Boolean, int, java.lang.String, java.lang.Integer, java.lang.Boolean, java.util.ArrayList, java.util.ArrayList):void type: THIS */
    public /* synthetic */ FUGroupAnimationBundleData(String str, String str2, String str3, boolean z4, Boolean bool, int i10, String str4, Integer num, Boolean bool2, ArrayList arrayList, ArrayList arrayList2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? FUBundleData.INSTANCE.getFileName(str) : str2, (i11 & 4) != 0 ? FULogicNodeEnum.DEFAULT.getNodeName() : str3, (i11 & 8) != 0 ? true : z4, (i11 & 16) != 0 ? null : bool, (i11 & 32) == 0 ? i10 : 1, (i11 & 64) != 0 ? null : str4, (i11 & 128) != 0 ? null : num, (i11 & 256) == 0 ? bool2 : null, (i11 & 512) != 0 ? new ArrayList() : arrayList, (i11 & 1024) != 0 ? new ArrayList() : arrayList2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FUGroupAnimationBundleData(String path, String name, String nodeName, boolean z4, Boolean bool, int i10, String str, Integer num, Boolean bool2, ArrayList<FUAnimationBundleData> subAnimations, ArrayList<FUBundleData> subProps) {
        super(path, name, nodeName, z4, bool, i10, str, num, bool2);
        l.f(path, "path");
        l.f(name, "name");
        l.f(nodeName, "nodeName");
        l.f(subAnimations, "subAnimations");
        l.f(subProps, "subProps");
        this.subAnimations = subAnimations;
        this.subProps = subProps;
    }
}
