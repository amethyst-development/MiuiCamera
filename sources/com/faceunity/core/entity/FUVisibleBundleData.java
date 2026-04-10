package com.faceunity.core.entity;

import com.xiaomi.onetrack.api.al;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\b\u0018\u00002\u00020\u0001B=\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\b\u0010\f\u001a\u00020\u0001H\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/faceunity/core/entity/FUVisibleBundleData;", "Lcom/faceunity/core/entity/FUBundleData;", al.f19770I, "", "visibleList", "", "name", "fileId", "slot", "(Ljava/lang/String;[ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getVisibleList", "()[I", "clone", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class FUVisibleBundleData extends FUBundleData {
    private final int[] visibleList;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public FUVisibleBundleData(String str) {
        this(str, null, null, null, null, 30, null);
    }

    @Override // com.faceunity.core.entity.FUBundleData
    public FUBundleData clone() {
        int[] iArrCopyOf;
        String path = getPath();
        int[] iArr = this.visibleList;
        if (iArr != null) {
            iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            l.e(iArrCopyOf, "java.util.Arrays.copyOf(this, size)");
        } else {
            iArrCopyOf = null;
        }
        return new FUVisibleBundleData(path, iArrCopyOf, getName(), getFileId(), getSlot());
    }

    public final int[] getVisibleList() {
        return this.visibleList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public FUVisibleBundleData(String str, int[] iArr) {
        this(str, iArr, null, null, null, 28, null);
    }

    public FUVisibleBundleData(String str, int[] iArr, String str2) {
        this(str, iArr, str2, null, null, 24, null);
    }

    public FUVisibleBundleData(String str, int[] iArr, String str2, String str3) {
        this(str, iArr, str2, str3, null, 16, null);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0023: CONSTRUCTOR 
      (r8v0 java.lang.String)
      (wrap:int[]:?: TERNARY null = ((wrap:int:0x0000: ARITH (r13v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (null int[]) : (r9v0 int[]))
      (wrap:java.lang.String:0x0012: TERNARY null = ((wrap:int:0x0008: ARITH (r13v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (wrap:java.lang.String:0x000e: INVOKE 
      (wrap:com.faceunity.core.entity.FUBundleData$Companion:0x000c: SGET  A[WRAPPED] (LINE:5) com.faceunity.core.entity.FUBundleData.Companion com.faceunity.core.entity.FUBundleData$Companion)
      (r8v0 java.lang.String)
     VIRTUAL call: com.faceunity.core.entity.FUBundleData.Companion.getFileName(java.lang.String):java.lang.String A[MD:(java.lang.String):java.lang.String (m), WRAPPED] (LINE:5)) : (r10v0 java.lang.String))
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x0013: ARITH (r13v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (null java.lang.String) : (r11v0 java.lang.String))
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x001a: ARITH (r13v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? (null java.lang.String) : (r12v0 java.lang.String))
     A[MD:(java.lang.String, int[], java.lang.String, java.lang.String, java.lang.String):void (m)] (LINE:6) call: com.faceunity.core.entity.FUVisibleBundleData.<init>(java.lang.String, int[], java.lang.String, java.lang.String, java.lang.String):void type: THIS */
    public /* synthetic */ FUVisibleBundleData(String str, int[] iArr, String str2, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : iArr, (i10 & 4) != 0 ? FUBundleData.INSTANCE.getFileName(str) : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FUVisibleBundleData(String path, int[] iArr, String name, String str, String str2) {
        super(path, name, str, str2);
        l.f(path, "path");
        l.f(name, "name");
        this.visibleList = iArr;
    }
}
