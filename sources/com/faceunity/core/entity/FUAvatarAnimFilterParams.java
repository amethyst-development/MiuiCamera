package com.faceunity.core.entity;

import A.C0594m2;
import com.faceunity.toolbox.utils.FUDecimalUtils;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0019\u001a\u00020\u0003H\u0016J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/faceunity/core/entity/FUAvatarAnimFilterParams;", "", "nBufferFrames", "", "pos", "", "angle", "(IFF)V", "getAngle", "()F", "setAngle", "(F)V", "getNBufferFrames", "()I", "setNBufferFrames", "(I)V", "getPos", "setPos", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final /* data */ class FUAvatarAnimFilterParams {
    private float angle;
    private int nBufferFrames;
    private float pos;

    public FUAvatarAnimFilterParams(int i10, float f10, float f11) {
        this.nBufferFrames = i10;
        this.pos = f10;
        this.angle = f11;
    }

    public static /* synthetic */ FUAvatarAnimFilterParams copy$default(FUAvatarAnimFilterParams fUAvatarAnimFilterParams, int i10, float f10, float f11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = fUAvatarAnimFilterParams.nBufferFrames;
        }
        if ((i11 & 2) != 0) {
            f10 = fUAvatarAnimFilterParams.pos;
        }
        if ((i11 & 4) != 0) {
            f11 = fUAvatarAnimFilterParams.angle;
        }
        return fUAvatarAnimFilterParams.copy(i10, f10, f11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getNBufferFrames() {
        return this.nBufferFrames;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getPos() {
        return this.pos;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getAngle() {
        return this.angle;
    }

    public final FUAvatarAnimFilterParams copy(int nBufferFrames, float pos, float angle) {
        return new FUAvatarAnimFilterParams(nBufferFrames, pos, angle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!FUAvatarAnimFilterParams.class.equals(other != null ? other.getClass() : null)) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.faceunity.core.entity.FUAvatarAnimFilterParams");
        }
        FUAvatarAnimFilterParams fUAvatarAnimFilterParams = (FUAvatarAnimFilterParams) other;
        return FUDecimalUtils.floatEquals((float) fUAvatarAnimFilterParams.nBufferFrames, (float) this.nBufferFrames) && FUDecimalUtils.floatEquals(fUAvatarAnimFilterParams.pos, this.pos) && FUDecimalUtils.floatEquals(fUAvatarAnimFilterParams.angle, this.angle);
    }

    public final float getAngle() {
        return this.angle;
    }

    public final int getNBufferFrames() {
        return this.nBufferFrames;
    }

    public final float getPos() {
        return this.pos;
    }

    public int hashCode() {
        return Float.hashCode(this.angle) + ((Float.hashCode(this.pos) + (Integer.hashCode(this.nBufferFrames) * 31)) * 31);
    }

    public final void setAngle(float f10) {
        this.angle = f10;
    }

    public final void setNBufferFrames(int i10) {
        this.nBufferFrames = i10;
    }

    public final void setPos(float f10) {
        this.pos = f10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("FUAvatarAnimFilterParams(nBufferFrames=");
        sb2.append(this.nBufferFrames);
        sb2.append(", pos=");
        sb2.append(this.pos);
        sb2.append(", angle=");
        return C0594m2.g(sb2, ")", this.angle);
    }
}
