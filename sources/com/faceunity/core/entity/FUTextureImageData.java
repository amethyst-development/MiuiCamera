package com.faceunity.core.entity;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0014\u001a\u00020\u0003H\u0016J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/faceunity/core/entity/FUTextureImageData;", "", "width", "", "height", "bytes", "", "(II[B)V", "getBytes", "()[B", "getHeight", "()I", "getWidth", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final /* data */ class FUTextureImageData {
    private final byte[] bytes;
    private final int height;
    private final int width;

    public FUTextureImageData(int i10, int i11, byte[] bytes) {
        l.f(bytes, "bytes");
        this.width = i10;
        this.height = i11;
        this.bytes = bytes;
    }

    public static /* synthetic */ FUTextureImageData copy$default(FUTextureImageData fUTextureImageData, int i10, int i11, byte[] bArr, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = fUTextureImageData.width;
        }
        if ((i12 & 2) != 0) {
            i11 = fUTextureImageData.height;
        }
        if ((i12 & 4) != 0) {
            bArr = fUTextureImageData.bytes;
        }
        return fUTextureImageData.copy(i10, i11, bArr);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final byte[] getBytes() {
        return this.bytes;
    }

    public final FUTextureImageData copy(int width, int height, byte[] bytes) {
        l.f(bytes, "bytes");
        return new FUTextureImageData(width, height, bytes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!FUTextureImageData.class.equals(other != null ? other.getClass() : null)) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.faceunity.core.entity.FUTextureImageData");
        }
        FUTextureImageData fUTextureImageData = (FUTextureImageData) other;
        return this.width == fUTextureImageData.width && this.height == fUTextureImageData.height && Arrays.equals(this.bytes, fUTextureImageData.bytes);
    }

    public final byte[] getBytes() {
        return this.bytes;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        return Arrays.hashCode(this.bytes) + (((this.width * 31) + this.height) * 31);
    }

    public String toString() {
        return "FUTextureImageData(width=" + this.width + ", height=" + this.height + ", bytes=" + Arrays.toString(this.bytes) + ")";
    }
}
