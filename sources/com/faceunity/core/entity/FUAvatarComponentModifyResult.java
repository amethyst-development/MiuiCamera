package com.faceunity.core.entity;

import A.S;
import Xe.k;
import com.faceunity.wrapper.faceunity;
import com.xiaomi.onetrack.api.al;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0011\b\u0001\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\u0013\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u000bHÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\bR*\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R*\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R*\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/faceunity/core/entity/FUAvatarComponentModifyResult;", "", al.f19774N, "Lcom/faceunity/wrapper/faceunity$InstanceModifyTestReuslt;", "(Lcom/faceunity/wrapper/faceunity$InstanceModifyTestReuslt;)V", "isSuccess", "", "(Z)V", "()Z", "needAddPaths", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "getNeedAddPaths", "()Ljava/util/ArrayList;", "setNeedAddPaths", "(Ljava/util/ArrayList;)V", "needAddSlot", "getNeedAddSlot", "setNeedAddSlot", "needRemovePaths", "getNeedRemovePaths", "setNeedRemovePaths", "component1", "copy", "equals", "other", "hashCode", "", "toString", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final /* data */ class FUAvatarComponentModifyResult {
    private final boolean isSuccess;
    private ArrayList<String> needAddPaths;
    private ArrayList<String> needAddSlot;
    private ArrayList<String> needRemovePaths;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public FUAvatarComponentModifyResult() {
        this(false, 1, null);
    }

    public static /* synthetic */ FUAvatarComponentModifyResult copy$default(FUAvatarComponentModifyResult fUAvatarComponentModifyResult, boolean z4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z4 = fUAvatarComponentModifyResult.isSuccess;
        }
        return fUAvatarComponentModifyResult.copy(z4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsSuccess() {
        return this.isSuccess;
    }

    public final FUAvatarComponentModifyResult copy(boolean isSuccess) {
        return new FUAvatarComponentModifyResult(isSuccess);
    }

    public boolean equals(Object other) {
        if (this != other) {
            return (other instanceof FUAvatarComponentModifyResult) && this.isSuccess == ((FUAvatarComponentModifyResult) other).isSuccess;
        }
        return true;
    }

    public final ArrayList<String> getNeedAddPaths() {
        return this.needAddPaths;
    }

    public final ArrayList<String> getNeedAddSlot() {
        return this.needAddSlot;
    }

    public final ArrayList<String> getNeedRemovePaths() {
        return this.needRemovePaths;
    }

    public int hashCode() {
        boolean z4 = this.isSuccess;
        if (z4) {
            return 1;
        }
        return z4 ? 1 : 0;
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }

    public final void setNeedAddPaths(ArrayList<String> arrayList) {
        l.f(arrayList, "<set-?>");
        this.needAddPaths = arrayList;
    }

    public final void setNeedAddSlot(ArrayList<String> arrayList) {
        l.f(arrayList, "<set-?>");
        this.needAddSlot = arrayList;
    }

    public final void setNeedRemovePaths(ArrayList<String> arrayList) {
        l.f(arrayList, "<set-?>");
        this.needRemovePaths = arrayList;
    }

    public String toString() {
        return S.j(new StringBuilder("FUAvatarComponentModifyResult(isSuccess="), this.isSuccess, ")");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public FUAvatarComponentModifyResult(boolean z4) {
        this.isSuccess = z4;
        this.needAddPaths = new ArrayList<>();
        this.needRemovePaths = new ArrayList<>();
        this.needAddSlot = new ArrayList<>();
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0005: CONSTRUCTOR 
      (wrap:boolean:?: TERNARY null = ((wrap:int:0x0000: ARITH (r2v0 int) & (1 int) A[WRAPPED]) != (0 int)) ? false : (r1v0 boolean))
     A[MD:(boolean):void (m)] (LINE:6) call: com.faceunity.core.entity.FUAvatarComponentModifyResult.<init>(boolean):void type: THIS */
    public /* synthetic */ FUAvatarComponentModifyResult(boolean z4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z4);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FUAvatarComponentModifyResult(faceunity.InstanceModifyTestReuslt result) {
        this(result.mSuccess);
        l.f(result, "result");
        String[] strArr = result.mToAdd;
        if (strArr != null) {
            this.needAddPaths.addAll(k.T(strArr));
        }
        String[] strArr2 = result.mToRemove;
        if (strArr2 != null) {
            this.needRemovePaths.addAll(k.T(strArr2));
        }
        String[] strArr3 = result.mToAddSlot;
        if (strArr3 != null) {
            this.needAddSlot.addAll(k.T(strArr3));
        }
    }
}
