package com.faceunity.core.entity;

import A.C0542c0;
import A.C0594m2;
import com.xiaomi.onetrack.b.e;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0006\u0010\u000b\u001a\u00020\u0000J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\u000e\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0000J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/faceunity/core/entity/FUColorLABData;", "", e.f19985a, "", "a", "b", "(III)V", "getA", "()I", "getB", "getL", "clone", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "isEqual", "data", "toString", "", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final /* data */ class FUColorLABData {
    private final int a;
    private final int b;
    private final int l;

    public FUColorLABData(int i10, int i11, int i12) {
        this.l = i10;
        this.a = i11;
        this.b = i12;
    }

    public static /* synthetic */ FUColorLABData copy$default(FUColorLABData fUColorLABData, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i10 = fUColorLABData.l;
        }
        if ((i13 & 2) != 0) {
            i11 = fUColorLABData.a;
        }
        if ((i13 & 4) != 0) {
            i12 = fUColorLABData.b;
        }
        return fUColorLABData.copy(i10, i11, i12);
    }

    public final FUColorLABData clone() {
        return new FUColorLABData(this.l, this.a, this.b);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getL() {
        return this.l;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getA() {
        return this.a;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getB() {
        return this.b;
    }

    public final FUColorLABData copy(int l8, int a10, int b) {
        return new FUColorLABData(l8, a10, b);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FUColorLABData)) {
            return false;
        }
        FUColorLABData fUColorLABData = (FUColorLABData) other;
        return this.l == fUColorLABData.l && this.a == fUColorLABData.a && this.b == fUColorLABData.b;
    }

    public final int getA() {
        return this.a;
    }

    public final int getB() {
        return this.b;
    }

    public final int getL() {
        return this.l;
    }

    public int hashCode() {
        return Integer.hashCode(this.b) + C0594m2.a(this.a, Integer.hashCode(this.l) * 31, 31);
    }

    public final boolean isEqual(FUColorLABData data) {
        l.f(data, "data");
        return this.l == data.l && this.a == data.a && this.b == data.b;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("FUColorLABData(l=");
        sb2.append(this.l);
        sb2.append(", a=");
        sb2.append(this.a);
        sb2.append(", b=");
        return C0542c0.k(sb2, ")", this.b);
    }
}
