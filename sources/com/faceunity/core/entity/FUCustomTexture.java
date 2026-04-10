package com.faceunity.core.entity;

import com.faceunity.toolbox.utils.FUDecimalUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0013\u0018\u00002\u00020\u0001BG\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007¢\u0006\u0002\u0010\u000bBG\b\u0017\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007¢\u0006\u0002\u0010\u000eB7\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0002\u0010\u000fJ\u0006\u0010\u001f\u001a\u00020\u0000R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001b¨\u0006 "}, d2 = {"Lcom/faceunity/core/entity/FUCustomTexture;", "", "textureId", "", "width", "height", "xSize", "", "ySize", "xOffset", "yOffset", "(IIIFFFF)V", "imageData", "", "([BIIFFFF)V", "(IIFFFF)V", "getHeight", "()I", "getImageData", "()[B", "setImageData", "([B)V", "getTextureId", "setTextureId", "(I)V", "getWidth", "getXOffset", "()F", "getXSize", "getYOffset", "getYSize", "clone", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class FUCustomTexture {
    private final int height;
    private byte[] imageData;
    private int textureId;
    private final int width;
    private final float xOffset;
    private final float xSize;
    private final float yOffset;
    private final float ySize;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public FUCustomTexture(int i10, int i11, int i12) {
        this(i10, i11, i12, 0.0f, 0.0f, 0.0f, 0.0f, 120, (DefaultConstructorMarker) null);
    }

    public final FUCustomTexture clone() {
        FUCustomTexture fUCustomTexture = new FUCustomTexture(this.width, this.height, this.xSize, this.ySize, this.xOffset, this.yOffset);
        fUCustomTexture.textureId = this.textureId;
        byte[] bArr = this.imageData;
        fUCustomTexture.imageData = bArr != null ? FUDecimalUtils.copyArray(bArr) : null;
        return fUCustomTexture;
    }

    public final int getHeight() {
        return this.height;
    }

    public final byte[] getImageData() {
        return this.imageData;
    }

    public final int getTextureId() {
        return this.textureId;
    }

    public final int getWidth() {
        return this.width;
    }

    public final float getXOffset() {
        return this.xOffset;
    }

    public final float getXSize() {
        return this.xSize;
    }

    public final float getYOffset() {
        return this.yOffset;
    }

    public final float getYSize() {
        return this.ySize;
    }

    public final void setImageData(byte[] bArr) {
        this.imageData = bArr;
    }

    public final void setTextureId(int i10) {
        this.textureId = i10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public FUCustomTexture(int i10, int i11, int i12, float f10) {
        this(i10, i11, i12, f10, 0.0f, 0.0f, 0.0f, 112, (DefaultConstructorMarker) null);
    }

    public FUCustomTexture(int i10, int i11, int i12, float f10, float f11) {
        this(i10, i11, i12, f10, f11, 0.0f, 0.0f, 96, (DefaultConstructorMarker) null);
    }

    public FUCustomTexture(int i10, int i11, int i12, float f10, float f11, float f12) {
        this(i10, i11, i12, f10, f11, f12, 0.0f, 64, (DefaultConstructorMarker) null);
    }

    public FUCustomTexture(byte[] bArr, int i10, int i11) {
        this(bArr, i10, i11, 0.0f, 0.0f, 0.0f, 0.0f, 120, (DefaultConstructorMarker) null);
    }

    public FUCustomTexture(byte[] bArr, int i10, int i11, float f10) {
        this(bArr, i10, i11, f10, 0.0f, 0.0f, 0.0f, 112, (DefaultConstructorMarker) null);
    }

    public FUCustomTexture(byte[] bArr, int i10, int i11, float f10, float f11) {
        this(bArr, i10, i11, f10, f11, 0.0f, 0.0f, 96, (DefaultConstructorMarker) null);
    }

    public FUCustomTexture(byte[] bArr, int i10, int i11, float f10, float f11, float f12) {
        this(bArr, i10, i11, f10, f11, f12, 0.0f, 64, (DefaultConstructorMarker) null);
    }

    private FUCustomTexture(int i10, int i11, float f10, float f11, float f12, float f13) {
        this.width = i10;
        this.height = i11;
        this.xSize = f10;
        this.ySize = f11;
        this.xOffset = f12;
        this.yOffset = f13;
        this.textureId = -1;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0025: CONSTRUCTOR 
      (r11v0 int)
      (r12v0 int)
      (r13v0 int)
      (wrap:float:?: TERNARY null = ((wrap:int:0x0000: ARITH (r18v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (1.0f float) : (r14v0 float))
      (wrap:float:?: TERNARY null = ((wrap:int:0x0009: ARITH (r18v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? (1.0f float) : (r15v0 float))
      (wrap:float:?: TERNARY null = ((wrap:int:0x0010: ARITH (r18v0 int) & (32 int) A[WRAPPED]) != (0 int)) ? (0.0f float) : (r16v0 float))
      (wrap:float:?: TERNARY null = ((wrap:int:0x0019: ARITH (r18v0 int) & (64 int) A[WRAPPED]) != (0 int)) ? (0.0f float) : (r17v0 float))
     A[MD:(int, int, int, float, float, float, float):void (m)] (LINE:11) call: com.faceunity.core.entity.FUCustomTexture.<init>(int, int, int, float, float, float, float):void type: THIS */
    public /* synthetic */ FUCustomTexture(int i10, int i11, int i12, float f10, float f11, float f12, float f13, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, i12, (i13 & 8) != 0 ? 1.0f : f10, (i13 & 16) != 0 ? 1.0f : f11, (i13 & 32) != 0 ? 0.0f : f12, (i13 & 64) != 0 ? 0.0f : f13);
    }

    public FUCustomTexture(int i10, int i11, int i12, float f10, float f11, float f12, float f13) {
        this(i11, i12, f10, f11, f12, f13);
        this.textureId = i10;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0025: CONSTRUCTOR 
      (r11v0 byte[])
      (r12v0 int)
      (r13v0 int)
      (wrap:float:?: TERNARY null = ((wrap:int:0x0000: ARITH (r18v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (1.0f float) : (r14v0 float))
      (wrap:float:?: TERNARY null = ((wrap:int:0x0009: ARITH (r18v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? (1.0f float) : (r15v0 float))
      (wrap:float:?: TERNARY null = ((wrap:int:0x0010: ARITH (r18v0 int) & (32 int) A[WRAPPED]) != (0 int)) ? (0.0f float) : (r16v0 float))
      (wrap:float:?: TERNARY null = ((wrap:int:0x0019: ARITH (r18v0 int) & (64 int) A[WRAPPED]) != (0 int)) ? (0.0f float) : (r17v0 float))
     A[MD:(byte[], int, int, float, float, float, float):void (m)] (LINE:14) call: com.faceunity.core.entity.FUCustomTexture.<init>(byte[], int, int, float, float, float, float):void type: THIS */
    public /* synthetic */ FUCustomTexture(byte[] bArr, int i10, int i11, float f10, float f11, float f12, float f13, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr, i10, i11, (i12 & 8) != 0 ? 1.0f : f10, (i12 & 16) != 0 ? 1.0f : f11, (i12 & 32) != 0 ? 0.0f : f12, (i12 & 64) != 0 ? 0.0f : f13);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FUCustomTexture(byte[] imageData, int i10, int i11, float f10, float f11, float f12, float f13) {
        this(i10, i11, f10, f11, f12, f13);
        l.f(imageData, "imageData");
        this.imageData = imageData;
    }
}
