package com.faceunity.core.entity;

import A.C0594m2;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/faceunity/core/entity/FUAvatarFixModeTransScale;", "", "scaleX", "", "scaleY", "scaleZ", "(FFF)V", "getScaleX", "()F", "setScaleX", "(F)V", "getScaleY", "setScaleY", "getScaleZ", "setScaleZ", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final /* data */ class FUAvatarFixModeTransScale {
    private float scaleX;
    private float scaleY;
    private float scaleZ;

    public FUAvatarFixModeTransScale(float f10, float f11, float f12) {
        this.scaleX = f10;
        this.scaleY = f11;
        this.scaleZ = f12;
    }

    public static /* synthetic */ FUAvatarFixModeTransScale copy$default(FUAvatarFixModeTransScale fUAvatarFixModeTransScale, float f10, float f11, float f12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = fUAvatarFixModeTransScale.scaleX;
        }
        if ((i10 & 2) != 0) {
            f11 = fUAvatarFixModeTransScale.scaleY;
        }
        if ((i10 & 4) != 0) {
            f12 = fUAvatarFixModeTransScale.scaleZ;
        }
        return fUAvatarFixModeTransScale.copy(f10, f11, f12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getScaleX() {
        return this.scaleX;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getScaleY() {
        return this.scaleY;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getScaleZ() {
        return this.scaleZ;
    }

    public final FUAvatarFixModeTransScale copy(float scaleX, float scaleY, float scaleZ) {
        return new FUAvatarFixModeTransScale(scaleX, scaleY, scaleZ);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FUAvatarFixModeTransScale)) {
            return false;
        }
        FUAvatarFixModeTransScale fUAvatarFixModeTransScale = (FUAvatarFixModeTransScale) other;
        return Float.compare(this.scaleX, fUAvatarFixModeTransScale.scaleX) == 0 && Float.compare(this.scaleY, fUAvatarFixModeTransScale.scaleY) == 0 && Float.compare(this.scaleZ, fUAvatarFixModeTransScale.scaleZ) == 0;
    }

    public final float getScaleX() {
        return this.scaleX;
    }

    public final float getScaleY() {
        return this.scaleY;
    }

    public final float getScaleZ() {
        return this.scaleZ;
    }

    public int hashCode() {
        return Float.hashCode(this.scaleZ) + ((Float.hashCode(this.scaleY) + (Float.hashCode(this.scaleX) * 31)) * 31);
    }

    public final void setScaleX(float f10) {
        this.scaleX = f10;
    }

    public final void setScaleY(float f10) {
        this.scaleY = f10;
    }

    public final void setScaleZ(float f10) {
        this.scaleZ = f10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("FUAvatarFixModeTransScale(scaleX=");
        sb2.append(this.scaleX);
        sb2.append(", scaleY=");
        sb2.append(this.scaleY);
        sb2.append(", scaleZ=");
        return C0594m2.g(sb2, ")", this.scaleZ);
    }
}
