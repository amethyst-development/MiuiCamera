package com.faceunity.core.entity;

import A.C0542c0;
import A.C0594m2;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001:\u0002\u000f\u0010B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/faceunity/core/entity/FURenderOutputData;", "", "texture", "Lcom/faceunity/core/entity/FURenderOutputData$FUTexture;", "image", "Lcom/faceunity/core/entity/FURenderOutputData$FUImageBuffer;", "(Lcom/faceunity/core/entity/FURenderOutputData$FUTexture;Lcom/faceunity/core/entity/FURenderOutputData$FUImageBuffer;)V", "getImage", "()Lcom/faceunity/core/entity/FURenderOutputData$FUImageBuffer;", "setImage", "(Lcom/faceunity/core/entity/FURenderOutputData$FUImageBuffer;)V", "getTexture", "()Lcom/faceunity/core/entity/FURenderOutputData$FUTexture;", "setTexture", "(Lcom/faceunity/core/entity/FURenderOutputData$FUTexture;)V", "FUImageBuffer", "FUTexture", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class FURenderOutputData {
    private FUImageBuffer image;
    private FUTexture texture;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BY\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003¢\u0006\u0002\u0010\fJ\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J_\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010-\u001a\u00020\u0003H\u0016J\t\u0010.\u001a\u00020/HÖ\u0001R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0016\"\u0004\b \u0010\u0018¨\u00060"}, d2 = {"Lcom/faceunity/core/entity/FURenderOutputData$FUImageBuffer;", "", "width", "", "height", "buffer", "", "buffer1", "buffer2", "stride", "stride1", "stride2", "(II[B[B[BIII)V", "getBuffer", "()[B", "setBuffer", "([B)V", "getBuffer1", "setBuffer1", "getBuffer2", "setBuffer2", "getHeight", "()I", "setHeight", "(I)V", "getStride", "setStride", "getStride1", "setStride1", "getStride2", "setStride2", "getWidth", "setWidth", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "", "lib_core_release"}, k = 1, mv = {1, 4, 2})
    public static final /* data */ class FUImageBuffer {
        private byte[] buffer;
        private byte[] buffer1;
        private byte[] buffer2;
        private int height;
        private int stride;
        private int stride1;
        private int stride2;
        private int width;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public FUImageBuffer(int i10, int i11) {
            this(i10, i11, null, null, null, 0, 0, 0, 252, null);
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
        public final byte[] getBuffer() {
            return this.buffer;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final byte[] getBuffer1() {
            return this.buffer1;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final byte[] getBuffer2() {
            return this.buffer2;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getStride() {
            return this.stride;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final int getStride1() {
            return this.stride1;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final int getStride2() {
            return this.stride2;
        }

        public final FUImageBuffer copy(int width, int height, byte[] buffer, byte[] buffer1, byte[] buffer2, int stride, int stride1, int stride2) {
            return new FUImageBuffer(width, height, buffer, buffer1, buffer2, stride, stride1, stride2);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!FUImageBuffer.class.equals(other != null ? other.getClass() : null)) {
                return false;
            }
            if (other == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.faceunity.core.entity.FURenderOutputData.FUImageBuffer");
            }
            FUImageBuffer fUImageBuffer = (FUImageBuffer) other;
            if (this.width != fUImageBuffer.width || this.height != fUImageBuffer.height) {
                return false;
            }
            byte[] bArr = this.buffer;
            if (bArr != null) {
                if (fUImageBuffer.buffer == null) {
                    return false;
                }
                l.c(bArr);
                byte[] bArr2 = fUImageBuffer.buffer;
                l.c(bArr2);
                if (!Arrays.equals(bArr, bArr2)) {
                    return false;
                }
            } else if (fUImageBuffer.buffer != null) {
                return false;
            }
            byte[] bArr3 = this.buffer1;
            if (bArr3 != null) {
                if (fUImageBuffer.buffer1 == null) {
                    return false;
                }
                l.c(bArr3);
                byte[] bArr4 = fUImageBuffer.buffer1;
                l.c(bArr4);
                if (!Arrays.equals(bArr3, bArr4)) {
                    return false;
                }
            } else if (fUImageBuffer.buffer1 != null) {
                return false;
            }
            byte[] bArr5 = this.buffer2;
            if (bArr5 != null) {
                if (fUImageBuffer.buffer2 == null) {
                    return false;
                }
                l.c(bArr5);
                byte[] bArr6 = fUImageBuffer.buffer2;
                l.c(bArr6);
                if (!Arrays.equals(bArr5, bArr6)) {
                    return false;
                }
            } else if (fUImageBuffer.buffer2 != null) {
                return false;
            }
            return this.stride == fUImageBuffer.stride && this.stride1 == fUImageBuffer.stride1 && this.stride2 == fUImageBuffer.stride2;
        }

        public final byte[] getBuffer() {
            return this.buffer;
        }

        public final byte[] getBuffer1() {
            return this.buffer1;
        }

        public final byte[] getBuffer2() {
            return this.buffer2;
        }

        public final int getHeight() {
            return this.height;
        }

        public final int getStride() {
            return this.stride;
        }

        public final int getStride1() {
            return this.stride1;
        }

        public final int getStride2() {
            return this.stride2;
        }

        public final int getWidth() {
            return this.width;
        }

        public int hashCode() {
            int i10 = ((this.width * 31) + this.height) * 31;
            byte[] bArr = this.buffer;
            int iHashCode = (i10 + (bArr != null ? Arrays.hashCode(bArr) : 0)) * 31;
            byte[] bArr2 = this.buffer1;
            int iHashCode2 = (iHashCode + (bArr2 != null ? Arrays.hashCode(bArr2) : 0)) * 31;
            byte[] bArr3 = this.buffer2;
            return ((((((iHashCode2 + (bArr3 != null ? Arrays.hashCode(bArr3) : 0)) * 31) + this.stride) * 31) + this.stride1) * 31) + this.stride2;
        }

        public final void setBuffer(byte[] bArr) {
            this.buffer = bArr;
        }

        public final void setBuffer1(byte[] bArr) {
            this.buffer1 = bArr;
        }

        public final void setBuffer2(byte[] bArr) {
            this.buffer2 = bArr;
        }

        public final void setHeight(int i10) {
            this.height = i10;
        }

        public final void setStride(int i10) {
            this.stride = i10;
        }

        public final void setStride1(int i10) {
            this.stride1 = i10;
        }

        public final void setStride2(int i10) {
            this.stride2 = i10;
        }

        public final void setWidth(int i10) {
            this.width = i10;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("FUImageBuffer(width=");
            sb2.append(this.width);
            sb2.append(", height=");
            sb2.append(this.height);
            sb2.append(", buffer=");
            sb2.append(Arrays.toString(this.buffer));
            sb2.append(", buffer1=");
            sb2.append(Arrays.toString(this.buffer1));
            sb2.append(", buffer2=");
            sb2.append(Arrays.toString(this.buffer2));
            sb2.append(", stride=");
            sb2.append(this.stride);
            sb2.append(", stride1=");
            sb2.append(this.stride1);
            sb2.append(", stride2=");
            return C0542c0.k(sb2, ")", this.stride2);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public FUImageBuffer(int i10, int i11, byte[] bArr) {
            this(i10, i11, bArr, null, null, 0, 0, 0, 248, null);
        }

        public FUImageBuffer(int i10, int i11, byte[] bArr, byte[] bArr2) {
            this(i10, i11, bArr, bArr2, null, 0, 0, 0, PsExtractor.VIDEO_STREAM_MASK, null);
        }

        public FUImageBuffer(int i10, int i11, byte[] bArr, byte[] bArr2, byte[] bArr3) {
            this(i10, i11, bArr, bArr2, bArr3, 0, 0, 0, 224, null);
        }

        public FUImageBuffer(int i10, int i11, byte[] bArr, byte[] bArr2, byte[] bArr3, int i12) {
            this(i10, i11, bArr, bArr2, bArr3, i12, 0, 0, 192, null);
        }

        public FUImageBuffer(int i10, int i11, byte[] bArr, byte[] bArr2, byte[] bArr3, int i12, int i13) {
            this(i10, i11, bArr, bArr2, bArr3, i12, i13, 0, 128, null);
        }

        public FUImageBuffer(int i10, int i11, byte[] bArr, byte[] bArr2, byte[] bArr3, int i12, int i13, int i14) {
            this.width = i10;
            this.height = i11;
            this.buffer = bArr;
            this.buffer1 = bArr2;
            this.buffer2 = bArr3;
            this.stride = i12;
            this.stride1 = i13;
            this.stride2 = i14;
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0036: CONSTRUCTOR 
          (r13v0 int)
          (r14v0 int)
          (wrap:byte[]:?: TERNARY null = ((wrap:int:0x0002: ARITH (r21v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (null byte[]) : (r15v0 byte[]))
          (wrap:byte[]:?: TERNARY null = ((wrap:int:0x000a: ARITH (r21v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (null byte[]) : (r16v0 byte[]))
          (wrap:byte[]:?: TERNARY null = ((wrap:int:0x0012: ARITH (r21v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? (null byte[]) : (r17v0 byte[]))
          (wrap:int:?: TERNARY null = ((wrap:int:0x001a: ARITH (r21v0 int) & (32 int) A[WRAPPED]) != (0 int)) ? (0 int) : (r18v0 int))
          (wrap:int:?: TERNARY null = ((wrap:int:0x0023: ARITH (r21v0 int) & (64 int) A[WRAPPED]) != (0 int)) ? (0 int) : (r19v0 int))
          (wrap:int:?: TERNARY null = ((wrap:int:0x002b: ARITH (r21v0 int) & (128 int) A[WRAPPED]) != (0 int)) ? (0 int) : (r20v0 int))
         A[MD:(int, int, byte[], byte[], byte[], int, int, int):void (m)] (LINE:8) call: com.faceunity.core.entity.FURenderOutputData.FUImageBuffer.<init>(int, int, byte[], byte[], byte[], int, int, int):void type: THIS */
        public /* synthetic */ FUImageBuffer(int i10, int i11, byte[] bArr, byte[] bArr2, byte[] bArr3, int i12, int i13, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
            this(i10, i11, (i15 & 4) != 0 ? null : bArr, (i15 & 8) != 0 ? null : bArr2, (i15 & 16) != 0 ? null : bArr3, (i15 & 32) != 0 ? 0 : i12, (i15 & 64) != 0 ? 0 : i13, (i15 & 128) != 0 ? 0 : i14);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/faceunity/core/entity/FURenderOutputData$FUTexture;", "", "texId", "", "width", "height", "(III)V", "getHeight", "()I", "setHeight", "(I)V", "getTexId", "setTexId", "getWidth", "setWidth", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "lib_core_release"}, k = 1, mv = {1, 4, 2})
    public static final /* data */ class FUTexture {
        private int height;
        private int texId;
        private int width;

        public FUTexture(int i10, int i11, int i12) {
            this.texId = i10;
            this.width = i11;
            this.height = i12;
        }

        public static /* synthetic */ FUTexture copy$default(FUTexture fUTexture, int i10, int i11, int i12, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                i10 = fUTexture.texId;
            }
            if ((i13 & 2) != 0) {
                i11 = fUTexture.width;
            }
            if ((i13 & 4) != 0) {
                i12 = fUTexture.height;
            }
            return fUTexture.copy(i10, i11, i12);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTexId() {
            return this.texId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getWidth() {
            return this.width;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getHeight() {
            return this.height;
        }

        public final FUTexture copy(int texId, int width, int height) {
            return new FUTexture(texId, width, height);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FUTexture)) {
                return false;
            }
            FUTexture fUTexture = (FUTexture) other;
            return this.texId == fUTexture.texId && this.width == fUTexture.width && this.height == fUTexture.height;
        }

        public final int getHeight() {
            return this.height;
        }

        public final int getTexId() {
            return this.texId;
        }

        public final int getWidth() {
            return this.width;
        }

        public int hashCode() {
            return Integer.hashCode(this.height) + C0594m2.a(this.width, Integer.hashCode(this.texId) * 31, 31);
        }

        public final void setHeight(int i10) {
            this.height = i10;
        }

        public final void setTexId(int i10) {
            this.texId = i10;
        }

        public final void setWidth(int i10) {
            this.width = i10;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("FUTexture(texId=");
            sb2.append(this.texId);
            sb2.append(", width=");
            sb2.append(this.width);
            sb2.append(", height=");
            return C0542c0.k(sb2, ")", this.height);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    public FURenderOutputData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public final FUImageBuffer getImage() {
        return this.image;
    }

    public final FUTexture getTexture() {
        return this.texture;
    }

    public final void setImage(FUImageBuffer fUImageBuffer) {
        this.image = fUImageBuffer;
    }

    public final void setTexture(FUTexture fUTexture) {
        this.texture = fUTexture;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public FURenderOutputData(FUTexture fUTexture, FUImageBuffer fUImageBuffer) {
        this.texture = fUTexture;
        this.image = fUImageBuffer;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000b: CONSTRUCTOR 
      (wrap:com.faceunity.core.entity.FURenderOutputData$FUTexture:?: TERNARY null = ((wrap:int:0x0000: ARITH (r4v0 int) & (1 int) A[WRAPPED]) != (0 int)) ? (null com.faceunity.core.entity.FURenderOutputData$FUTexture) : (r2v0 com.faceunity.core.entity.FURenderOutputData$FUTexture))
      (wrap:com.faceunity.core.entity.FURenderOutputData$FUImageBuffer:?: TERNARY null = ((wrap:int:0x0006: ARITH (r4v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (null com.faceunity.core.entity.FURenderOutputData$FUImageBuffer) : (r3v0 com.faceunity.core.entity.FURenderOutputData$FUImageBuffer))
     A[MD:(com.faceunity.core.entity.FURenderOutputData$FUTexture, com.faceunity.core.entity.FURenderOutputData$FUImageBuffer):void (m)] (LINE:3) call: com.faceunity.core.entity.FURenderOutputData.<init>(com.faceunity.core.entity.FURenderOutputData$FUTexture, com.faceunity.core.entity.FURenderOutputData$FUImageBuffer):void type: THIS */
    public /* synthetic */ FURenderOutputData(FUTexture fUTexture, FUImageBuffer fUImageBuffer, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : fUTexture, (i10 & 2) != 0 ? null : fUImageBuffer);
    }
}
