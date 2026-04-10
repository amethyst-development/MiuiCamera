package com.faceunity.core.camera.entity;

import A.C0542c0;
import com.faceunity.core.camera.enumeration.FUCameraFacingEnum;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0002\u0010\nJ\u0006\u0010\u0013\u001a\u00020\u0000J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001d\u001a\u00020\u0007H\u0016J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010¨\u0006 "}, d2 = {"Lcom/faceunity/core/camera/entity/FUCameraPreviewData;", "", "buffer", "", "cameraFacing", "Lcom/faceunity/core/camera/enumeration/FUCameraFacingEnum;", "cameraOrientation", "", "width", "height", "([BLcom/faceunity/core/camera/enumeration/FUCameraFacingEnum;III)V", "getBuffer", "()[B", "getCameraFacing", "()Lcom/faceunity/core/camera/enumeration/FUCameraFacingEnum;", "getCameraOrientation", "()I", "getHeight", "getWidth", "clone", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final /* data */ class FUCameraPreviewData {
    private final byte[] buffer;
    private final FUCameraFacingEnum cameraFacing;
    private final int cameraOrientation;
    private final int height;
    private final int width;

    public FUCameraPreviewData(byte[] buffer, FUCameraFacingEnum cameraFacing, int i10, int i11, int i12) {
        l.f(buffer, "buffer");
        l.f(cameraFacing, "cameraFacing");
        this.buffer = buffer;
        this.cameraFacing = cameraFacing;
        this.cameraOrientation = i10;
        this.width = i11;
        this.height = i12;
    }

    public static /* synthetic */ FUCameraPreviewData copy$default(FUCameraPreviewData fUCameraPreviewData, byte[] bArr, FUCameraFacingEnum fUCameraFacingEnum, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            bArr = fUCameraPreviewData.buffer;
        }
        if ((i13 & 2) != 0) {
            fUCameraFacingEnum = fUCameraPreviewData.cameraFacing;
        }
        FUCameraFacingEnum fUCameraFacingEnum2 = fUCameraFacingEnum;
        if ((i13 & 4) != 0) {
            i10 = fUCameraPreviewData.cameraOrientation;
        }
        int i14 = i10;
        if ((i13 & 8) != 0) {
            i11 = fUCameraPreviewData.width;
        }
        int i15 = i11;
        if ((i13 & 16) != 0) {
            i12 = fUCameraPreviewData.height;
        }
        return fUCameraPreviewData.copy(bArr, fUCameraFacingEnum2, i14, i15, i12);
    }

    public final FUCameraPreviewData clone() {
        return new FUCameraPreviewData(this.buffer, this.cameraFacing, this.cameraOrientation, this.width, this.height);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final byte[] getBuffer() {
        return this.buffer;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FUCameraFacingEnum getCameraFacing() {
        return this.cameraFacing;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCameraOrientation() {
        return this.cameraOrientation;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    public final FUCameraPreviewData copy(byte[] buffer, FUCameraFacingEnum cameraFacing, int cameraOrientation, int width, int height) {
        l.f(buffer, "buffer");
        l.f(cameraFacing, "cameraFacing");
        return new FUCameraPreviewData(buffer, cameraFacing, cameraOrientation, width, height);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!FUCameraPreviewData.class.equals(other != null ? other.getClass() : null)) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.faceunity.core.camera.entity.FUCameraPreviewData");
        }
        FUCameraPreviewData fUCameraPreviewData = (FUCameraPreviewData) other;
        return Arrays.equals(this.buffer, fUCameraPreviewData.buffer) && this.cameraFacing == fUCameraPreviewData.cameraFacing && this.cameraOrientation == fUCameraPreviewData.cameraOrientation && this.width == fUCameraPreviewData.width && this.height == fUCameraPreviewData.height;
    }

    public final byte[] getBuffer() {
        return this.buffer;
    }

    public final FUCameraFacingEnum getCameraFacing() {
        return this.cameraFacing;
    }

    public final int getCameraOrientation() {
        return this.cameraOrientation;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        return ((((((this.cameraFacing.hashCode() + (Arrays.hashCode(this.buffer) * 31)) * 31) + this.cameraOrientation) * 31) + this.width) * 31) + this.height;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("FUCameraPreviewData(buffer=");
        sb2.append(Arrays.toString(this.buffer));
        sb2.append(", cameraFacing=");
        sb2.append(this.cameraFacing);
        sb2.append(", cameraOrientation=");
        sb2.append(this.cameraOrientation);
        sb2.append(", width=");
        sb2.append(this.width);
        sb2.append(", height=");
        return C0542c0.k(sb2, ")", this.height);
    }
}
