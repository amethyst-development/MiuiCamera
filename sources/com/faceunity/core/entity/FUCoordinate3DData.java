package com.faceunity.core.entity;

import A.C0594m2;
import com.faceunity.toolbox.utils.FUDecimalUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\u000e\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0000J\r\u0010\u001a\u001a\u00020\u001bH\u0000¢\u0006\u0002\b\u001cJ\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u001f"}, d2 = {"Lcom/faceunity/core/entity/FUCoordinate3DData;", "", "x", "", "y", "z", "(FFF)V", "getX", "()F", "setX", "(F)V", "getY", "setY", "getZ", "setZ", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "isEqual", "data", "toDataArray", "", "toDataArray$lib_core_release", "toString", "", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final /* data */ class FUCoordinate3DData {
    private float x;
    private float y;
    private float z;

    public FUCoordinate3DData(float f10, float f11, float f12) {
        this.x = f10;
        this.y = f11;
        this.z = f12;
    }

    public static /* synthetic */ FUCoordinate3DData copy$default(FUCoordinate3DData fUCoordinate3DData, float f10, float f11, float f12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = fUCoordinate3DData.x;
        }
        if ((i10 & 2) != 0) {
            f11 = fUCoordinate3DData.y;
        }
        if ((i10 & 4) != 0) {
            f12 = fUCoordinate3DData.z;
        }
        return fUCoordinate3DData.copy(f10, f11, f12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getY() {
        return this.y;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getZ() {
        return this.z;
    }

    public final FUCoordinate3DData copy(float x2, float y10, float z4) {
        return new FUCoordinate3DData(x2, y10, z4);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FUCoordinate3DData)) {
            return false;
        }
        FUCoordinate3DData fUCoordinate3DData = (FUCoordinate3DData) other;
        return Float.compare(this.x, fUCoordinate3DData.x) == 0 && Float.compare(this.y, fUCoordinate3DData.y) == 0 && Float.compare(this.z, fUCoordinate3DData.z) == 0;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public final float getZ() {
        return this.z;
    }

    public int hashCode() {
        return Float.hashCode(this.z) + ((Float.hashCode(this.y) + (Float.hashCode(this.x) * 31)) * 31);
    }

    public final boolean isEqual(FUCoordinate3DData data) {
        l.f(data, "data");
        return FUDecimalUtils.floatEquals(data.x, this.x) && FUDecimalUtils.floatEquals(data.y, this.y) && FUDecimalUtils.floatEquals(data.z, this.z);
    }

    public final void setX(float f10) {
        this.x = f10;
    }

    public final void setY(float f10) {
        this.y = f10;
    }

    public final void setZ(float f10) {
        this.z = f10;
    }

    public final float[] toDataArray$lib_core_release() {
        return new float[]{this.x, this.y, this.z};
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("FUCoordinate3DData(x=");
        sb2.append(this.x);
        sb2.append(", y=");
        sb2.append(this.y);
        sb2.append(", z=");
        return C0594m2.g(sb2, ")", this.z);
    }
}
