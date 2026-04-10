package com.faceunity.core.renderer.entity;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0014\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/faceunity/core/renderer/entity/FUDrawFrameMatrix;", "", "texMatrix", "", "mvpMatrix", "([F[F)V", "getMvpMatrix", "()[F", "setMvpMatrix", "([F)V", "getTexMatrix", "setTexMatrix", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final /* data */ class FUDrawFrameMatrix {
    private float[] mvpMatrix;
    private float[] texMatrix;

    public FUDrawFrameMatrix(float[] texMatrix, float[] mvpMatrix) {
        l.f(texMatrix, "texMatrix");
        l.f(mvpMatrix, "mvpMatrix");
        this.texMatrix = texMatrix;
        this.mvpMatrix = mvpMatrix;
    }

    public static /* synthetic */ FUDrawFrameMatrix copy$default(FUDrawFrameMatrix fUDrawFrameMatrix, float[] fArr, float[] fArr2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            fArr = fUDrawFrameMatrix.texMatrix;
        }
        if ((i10 & 2) != 0) {
            fArr2 = fUDrawFrameMatrix.mvpMatrix;
        }
        return fUDrawFrameMatrix.copy(fArr, fArr2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float[] getTexMatrix() {
        return this.texMatrix;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float[] getMvpMatrix() {
        return this.mvpMatrix;
    }

    public final FUDrawFrameMatrix copy(float[] texMatrix, float[] mvpMatrix) {
        l.f(texMatrix, "texMatrix");
        l.f(mvpMatrix, "mvpMatrix");
        return new FUDrawFrameMatrix(texMatrix, mvpMatrix);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!FUDrawFrameMatrix.class.equals(other != null ? other.getClass() : null)) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.faceunity.core.renderer.entity.FUDrawFrameMatrix");
        }
        FUDrawFrameMatrix fUDrawFrameMatrix = (FUDrawFrameMatrix) other;
        return Arrays.equals(this.texMatrix, fUDrawFrameMatrix.texMatrix) && Arrays.equals(this.mvpMatrix, fUDrawFrameMatrix.mvpMatrix);
    }

    public final float[] getMvpMatrix() {
        return this.mvpMatrix;
    }

    public final float[] getTexMatrix() {
        return this.texMatrix;
    }

    public int hashCode() {
        return Arrays.hashCode(this.mvpMatrix) + (Arrays.hashCode(this.texMatrix) * 31);
    }

    public final void setMvpMatrix(float[] fArr) {
        l.f(fArr, "<set-?>");
        this.mvpMatrix = fArr;
    }

    public final void setTexMatrix(float[] fArr) {
        l.f(fArr, "<set-?>");
        this.texMatrix = fArr;
    }

    public String toString() {
        return "FUDrawFrameMatrix(texMatrix=" + Arrays.toString(this.texMatrix) + ", mvpMatrix=" + Arrays.toString(this.mvpMatrix) + ")";
    }
}
