package com.faceunity.core.entity;

import A.S;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/faceunity/core/entity/FUAnimationPlayData;", "", "data", "Lcom/faceunity/core/entity/FUAnimationBundleData;", "isLooper", "", "(Lcom/faceunity/core/entity/FUAnimationBundleData;Z)V", "getData", "()Lcom/faceunity/core/entity/FUAnimationBundleData;", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final /* data */ class FUAnimationPlayData {
    private final FUAnimationBundleData data;
    private final boolean isLooper;

    public FUAnimationPlayData(FUAnimationBundleData data, boolean z4) {
        l.f(data, "data");
        this.data = data;
        this.isLooper = z4;
    }

    public static /* synthetic */ FUAnimationPlayData copy$default(FUAnimationPlayData fUAnimationPlayData, FUAnimationBundleData fUAnimationBundleData, boolean z4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            fUAnimationBundleData = fUAnimationPlayData.data;
        }
        if ((i10 & 2) != 0) {
            z4 = fUAnimationPlayData.isLooper;
        }
        return fUAnimationPlayData.copy(fUAnimationBundleData, z4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FUAnimationBundleData getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsLooper() {
        return this.isLooper;
    }

    public final FUAnimationPlayData copy(FUAnimationBundleData data, boolean isLooper) {
        l.f(data, "data");
        return new FUAnimationPlayData(data, isLooper);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FUAnimationPlayData)) {
            return false;
        }
        FUAnimationPlayData fUAnimationPlayData = (FUAnimationPlayData) other;
        return l.a(this.data, fUAnimationPlayData.data) && this.isLooper == fUAnimationPlayData.isLooper;
    }

    public final FUAnimationBundleData getData() {
        return this.data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public int hashCode() {
        FUAnimationBundleData fUAnimationBundleData = this.data;
        int iHashCode = (fUAnimationBundleData != null ? fUAnimationBundleData.hashCode() : 0) * 31;
        boolean z4 = this.isLooper;
        ?? r12 = z4;
        if (z4) {
            r12 = 1;
        }
        return iHashCode + r12;
    }

    public final boolean isLooper() {
        return this.isLooper;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("FUAnimationPlayData(data=");
        sb2.append(this.data);
        sb2.append(", isLooper=");
        return S.j(sb2, this.isLooper, ")");
    }
}
