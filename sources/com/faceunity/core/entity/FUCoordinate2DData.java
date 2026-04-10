package com.faceunity.core.entity;

import A.C0594m2;
import com.faceunity.toolbox.utils.FUDecimalUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\u000e\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0000J\r\u0010\u0016\u001a\u00020\u0017H\u0000¢\u0006\u0002\b\u0018J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u001b"}, d2 = {"Lcom/faceunity/core/entity/FUCoordinate2DData;", "", "x", "", "y", "(FF)V", "getX", "()F", "setX", "(F)V", "getY", "setY", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "isEqual", "data", "toDataArray", "", "toDataArray$lib_core_release", "toString", "", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final /* data */ class FUCoordinate2DData {
    private float x;
    private float y;

    public FUCoordinate2DData(float f10, float f11) {
        this.x = f10;
        this.y = f11;
    }

    public static /* synthetic */ FUCoordinate2DData copy$default(FUCoordinate2DData fUCoordinate2DData, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = fUCoordinate2DData.x;
        }
        if ((i10 & 2) != 0) {
            f11 = fUCoordinate2DData.y;
        }
        return fUCoordinate2DData.copy(f10, f11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getY() {
        return this.y;
    }

    public final FUCoordinate2DData copy(float x2, float y10) {
        return new FUCoordinate2DData(x2, y10);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FUCoordinate2DData)) {
            return false;
        }
        FUCoordinate2DData fUCoordinate2DData = (FUCoordinate2DData) other;
        return Float.compare(this.x, fUCoordinate2DData.x) == 0 && Float.compare(this.y, fUCoordinate2DData.y) == 0;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public int hashCode() {
        return Float.hashCode(this.y) + (Float.hashCode(this.x) * 31);
    }

    public final boolean isEqual(FUCoordinate2DData data) {
        l.f(data, "data");
        return FUDecimalUtils.floatEquals(data.x, this.x) && FUDecimalUtils.floatEquals(data.y, this.y);
    }

    public final void setX(float f10) {
        this.x = f10;
    }

    public final void setY(float f10) {
        this.y = f10;
    }

    public final float[] toDataArray$lib_core_release() {
        return new float[]{this.x, this.y};
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("FUCoordinate2DData(x=");
        sb2.append(this.x);
        sb2.append(", y=");
        return C0594m2.g(sb2, ")", this.y);
    }
}
