package com.faceunity.core.entity;

import A.C0542c0;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.FrameMetricsAggregator;
import com.faceunity.core.camera.enumeration.FUCameraFacingEnum;
import com.faceunity.core.enumeration.FUExternalInputEnum;
import com.faceunity.core.enumeration.FUInputBufferEnum;
import com.faceunity.core.enumeration.FUInputTextureEnum;
import com.faceunity.core.enumeration.FUTransformMatrixEnum;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0003()*B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0006\u0010\u001e\u001a\u00020\u0000J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u001d\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0007\"\u0004\b\u001d\u0010\t¨\u0006+"}, d2 = {"Lcom/faceunity/core/entity/FURenderInputData;", "", "width", "", "height", "(II)V", "getHeight", "()I", "setHeight", "(I)V", "imageBuffer", "Lcom/faceunity/core/entity/FURenderInputData$FUImageBuffer;", "getImageBuffer", "()Lcom/faceunity/core/entity/FURenderInputData$FUImageBuffer;", "setImageBuffer", "(Lcom/faceunity/core/entity/FURenderInputData$FUImageBuffer;)V", "renderConfig", "Lcom/faceunity/core/entity/FURenderInputData$FURenderConfig;", "getRenderConfig", "()Lcom/faceunity/core/entity/FURenderInputData$FURenderConfig;", "setRenderConfig", "(Lcom/faceunity/core/entity/FURenderInputData$FURenderConfig;)V", "texture", "Lcom/faceunity/core/entity/FURenderInputData$FUTexture;", "getTexture", "()Lcom/faceunity/core/entity/FURenderInputData$FUTexture;", "setTexture", "(Lcom/faceunity/core/entity/FURenderInputData$FUTexture;)V", "getWidth", "setWidth", "clone", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "FUImageBuffer", "FURenderConfig", "FUTexture", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final /* data */ class FURenderInputData {
    private int height;
    private FUImageBuffer imageBuffer;
    private FURenderConfig renderConfig = new FURenderConfig(null, 0, 0, null, null, null, null, false, false, FrameMetricsAggregator.EVERY_DURATION, null);
    private FUTexture texture;
    private int width;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J5\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/faceunity/core/entity/FURenderInputData$FUImageBuffer;", "", "inputBufferType", "Lcom/faceunity/core/enumeration/FUInputBufferEnum;", "buffer", "", "buffer1", "buffer2", "(Lcom/faceunity/core/enumeration/FUInputBufferEnum;[B[B[B)V", "getBuffer", "()[B", "setBuffer", "([B)V", "getBuffer1", "setBuffer1", "getBuffer2", "setBuffer2", "getInputBufferType", "()Lcom/faceunity/core/enumeration/FUInputBufferEnum;", "setInputBufferType", "(Lcom/faceunity/core/enumeration/FUInputBufferEnum;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "lib_core_release"}, k = 1, mv = {1, 4, 2})
    public static final /* data */ class FUImageBuffer {
        private byte[] buffer;
        private byte[] buffer1;
        private byte[] buffer2;
        private FUInputBufferEnum inputBufferType;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public FUImageBuffer(FUInputBufferEnum fUInputBufferEnum, byte[] bArr) {
            this(fUInputBufferEnum, bArr, null, null, 12, null);
        }

        public static /* synthetic */ FUImageBuffer copy$default(FUImageBuffer fUImageBuffer, FUInputBufferEnum fUInputBufferEnum, byte[] bArr, byte[] bArr2, byte[] bArr3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                fUInputBufferEnum = fUImageBuffer.inputBufferType;
            }
            if ((i10 & 2) != 0) {
                bArr = fUImageBuffer.buffer;
            }
            if ((i10 & 4) != 0) {
                bArr2 = fUImageBuffer.buffer1;
            }
            if ((i10 & 8) != 0) {
                bArr3 = fUImageBuffer.buffer2;
            }
            return fUImageBuffer.copy(fUInputBufferEnum, bArr, bArr2, bArr3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final FUInputBufferEnum getInputBufferType() {
            return this.inputBufferType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final byte[] getBuffer() {
            return this.buffer;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final byte[] getBuffer1() {
            return this.buffer1;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final byte[] getBuffer2() {
            return this.buffer2;
        }

        public final FUImageBuffer copy(FUInputBufferEnum inputBufferType, byte[] buffer, byte[] buffer1, byte[] buffer2) {
            l.f(inputBufferType, "inputBufferType");
            l.f(buffer, "buffer");
            return new FUImageBuffer(inputBufferType, buffer, buffer1, buffer2);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!FUImageBuffer.class.equals(other != null ? other.getClass() : null)) {
                return false;
            }
            if (other == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.faceunity.core.entity.FURenderInputData.FUImageBuffer");
            }
            FUImageBuffer fUImageBuffer = (FUImageBuffer) other;
            if (this.inputBufferType != fUImageBuffer.inputBufferType || !Arrays.equals(this.buffer, fUImageBuffer.buffer)) {
                return false;
            }
            byte[] bArr = this.buffer1;
            if (bArr != null) {
                if (fUImageBuffer.buffer1 == null) {
                    return false;
                }
                l.c(bArr);
                byte[] bArr2 = fUImageBuffer.buffer1;
                l.c(bArr2);
                if (!Arrays.equals(bArr, bArr2)) {
                    return false;
                }
            } else if (fUImageBuffer.buffer1 != null) {
                return false;
            }
            byte[] bArr3 = this.buffer2;
            if (bArr3 != null) {
                if (fUImageBuffer.buffer2 == null) {
                    return false;
                }
                l.c(bArr3);
                byte[] bArr4 = fUImageBuffer.buffer2;
                l.c(bArr4);
                if (!Arrays.equals(bArr3, bArr4)) {
                    return false;
                }
            } else if (fUImageBuffer.buffer2 != null) {
                return false;
            }
            return true;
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

        public final FUInputBufferEnum getInputBufferType() {
            return this.inputBufferType;
        }

        public int hashCode() {
            int iHashCode = (Arrays.hashCode(this.buffer) + (this.inputBufferType.hashCode() * 31)) * 31;
            byte[] bArr = this.buffer1;
            int iHashCode2 = (iHashCode + (bArr != null ? Arrays.hashCode(bArr) : 0)) * 31;
            byte[] bArr2 = this.buffer2;
            return iHashCode2 + (bArr2 != null ? Arrays.hashCode(bArr2) : 0);
        }

        public final void setBuffer(byte[] bArr) {
            l.f(bArr, "<set-?>");
            this.buffer = bArr;
        }

        public final void setBuffer1(byte[] bArr) {
            this.buffer1 = bArr;
        }

        public final void setBuffer2(byte[] bArr) {
            this.buffer2 = bArr;
        }

        public final void setInputBufferType(FUInputBufferEnum fUInputBufferEnum) {
            l.f(fUInputBufferEnum, "<set-?>");
            this.inputBufferType = fUInputBufferEnum;
        }

        public String toString() {
            return "FUImageBuffer(inputBufferType=" + this.inputBufferType + ", buffer=" + Arrays.toString(this.buffer) + ", buffer1=" + Arrays.toString(this.buffer1) + ", buffer2=" + Arrays.toString(this.buffer2) + ")";
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public FUImageBuffer(FUInputBufferEnum fUInputBufferEnum, byte[] bArr, byte[] bArr2) {
            this(fUInputBufferEnum, bArr, bArr2, null, 8, null);
        }

        public FUImageBuffer(FUInputBufferEnum inputBufferType, byte[] buffer, byte[] bArr, byte[] bArr2) {
            l.f(inputBufferType, "inputBufferType");
            l.f(buffer, "buffer");
            this.inputBufferType = inputBufferType;
            this.buffer = buffer;
            this.buffer1 = bArr;
            this.buffer2 = bArr2;
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000b: CONSTRUCTOR 
          (r2v0 com.faceunity.core.enumeration.FUInputBufferEnum)
          (r3v0 byte[])
          (wrap:byte[]:?: TERNARY null = ((wrap:int:0x0000: ARITH (r6v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (null byte[]) : (r4v0 byte[]))
          (wrap:byte[]:?: TERNARY null = ((wrap:int:0x0006: ARITH (r6v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (null byte[]) : (r5v0 byte[]))
         A[MD:(com.faceunity.core.enumeration.FUInputBufferEnum, byte[], byte[], byte[]):void (m)] (LINE:4) call: com.faceunity.core.entity.FURenderInputData.FUImageBuffer.<init>(com.faceunity.core.enumeration.FUInputBufferEnum, byte[], byte[], byte[]):void type: THIS */
        public /* synthetic */ FUImageBuffer(FUInputBufferEnum fUInputBufferEnum, byte[] bArr, byte[] bArr2, byte[] bArr3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(fUInputBufferEnum, bArr, (i10 & 4) != 0 ? null : bArr2, (i10 & 8) != 0 ? null : bArr3);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001d\u0018\u00002\u00020\u0001Bc\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0002\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u000b\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0016\"\u0004\b\"\u0010\u0018R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R\u001a\u0010\u000f\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010%\"\u0004\b&\u0010'R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010%\"\u0004\b(\u0010'R\u001c\u0010\f\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001e\"\u0004\b*\u0010 ¨\u0006+"}, d2 = {"Lcom/faceunity/core/entity/FURenderInputData$FURenderConfig;", "", "externalInputType", "Lcom/faceunity/core/enumeration/FUExternalInputEnum;", "inputOrientation", "", "deviceOrientation", "cameraFacing", "Lcom/faceunity/core/camera/enumeration/FUCameraFacingEnum;", "inputTextureMatrix", "Lcom/faceunity/core/enumeration/FUTransformMatrixEnum;", "inputBufferMatrix", "outputMatrix", "isRenderFaceBeautyOnly", "", "isNeedBufferReturn", "(Lcom/faceunity/core/enumeration/FUExternalInputEnum;IILcom/faceunity/core/camera/enumeration/FUCameraFacingEnum;Lcom/faceunity/core/enumeration/FUTransformMatrixEnum;Lcom/faceunity/core/enumeration/FUTransformMatrixEnum;Lcom/faceunity/core/enumeration/FUTransformMatrixEnum;ZZ)V", "getCameraFacing", "()Lcom/faceunity/core/camera/enumeration/FUCameraFacingEnum;", "setCameraFacing", "(Lcom/faceunity/core/camera/enumeration/FUCameraFacingEnum;)V", "getDeviceOrientation", "()I", "setDeviceOrientation", "(I)V", "getExternalInputType", "()Lcom/faceunity/core/enumeration/FUExternalInputEnum;", "setExternalInputType", "(Lcom/faceunity/core/enumeration/FUExternalInputEnum;)V", "getInputBufferMatrix", "()Lcom/faceunity/core/enumeration/FUTransformMatrixEnum;", "setInputBufferMatrix", "(Lcom/faceunity/core/enumeration/FUTransformMatrixEnum;)V", "getInputOrientation", "setInputOrientation", "getInputTextureMatrix", "setInputTextureMatrix", "()Z", "setNeedBufferReturn", "(Z)V", "setRenderFaceBeautyOnly", "getOutputMatrix", "setOutputMatrix", "lib_core_release"}, k = 1, mv = {1, 4, 2})
    public static final class FURenderConfig {
        private FUCameraFacingEnum cameraFacing;
        private int deviceOrientation;
        private FUExternalInputEnum externalInputType;
        private FUTransformMatrixEnum inputBufferMatrix;
        private int inputOrientation;
        private FUTransformMatrixEnum inputTextureMatrix;
        private boolean isNeedBufferReturn;
        private boolean isRenderFaceBeautyOnly;
        private FUTransformMatrixEnum outputMatrix;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public FURenderConfig() {
            this(null, 0, 0, null, null, null, null, false, false, FrameMetricsAggregator.EVERY_DURATION, null);
        }

        public final FUCameraFacingEnum getCameraFacing() {
            return this.cameraFacing;
        }

        public final int getDeviceOrientation() {
            return this.deviceOrientation;
        }

        public final FUExternalInputEnum getExternalInputType() {
            return this.externalInputType;
        }

        public final FUTransformMatrixEnum getInputBufferMatrix() {
            return this.inputBufferMatrix;
        }

        public final int getInputOrientation() {
            return this.inputOrientation;
        }

        public final FUTransformMatrixEnum getInputTextureMatrix() {
            return this.inputTextureMatrix;
        }

        public final FUTransformMatrixEnum getOutputMatrix() {
            return this.outputMatrix;
        }

        /* JADX INFO: renamed from: isNeedBufferReturn, reason: from getter */
        public final boolean getIsNeedBufferReturn() {
            return this.isNeedBufferReturn;
        }

        /* JADX INFO: renamed from: isRenderFaceBeautyOnly, reason: from getter */
        public final boolean getIsRenderFaceBeautyOnly() {
            return this.isRenderFaceBeautyOnly;
        }

        public final void setCameraFacing(FUCameraFacingEnum fUCameraFacingEnum) {
            l.f(fUCameraFacingEnum, "<set-?>");
            this.cameraFacing = fUCameraFacingEnum;
        }

        public final void setDeviceOrientation(int i10) {
            this.deviceOrientation = i10;
        }

        public final void setExternalInputType(FUExternalInputEnum fUExternalInputEnum) {
            l.f(fUExternalInputEnum, "<set-?>");
            this.externalInputType = fUExternalInputEnum;
        }

        public final void setInputBufferMatrix(FUTransformMatrixEnum fUTransformMatrixEnum) {
            l.f(fUTransformMatrixEnum, "<set-?>");
            this.inputBufferMatrix = fUTransformMatrixEnum;
        }

        public final void setInputOrientation(int i10) {
            this.inputOrientation = i10;
        }

        public final void setInputTextureMatrix(FUTransformMatrixEnum fUTransformMatrixEnum) {
            l.f(fUTransformMatrixEnum, "<set-?>");
            this.inputTextureMatrix = fUTransformMatrixEnum;
        }

        public final void setNeedBufferReturn(boolean z4) {
            this.isNeedBufferReturn = z4;
        }

        public final void setOutputMatrix(FUTransformMatrixEnum fUTransformMatrixEnum) {
            this.outputMatrix = fUTransformMatrixEnum;
        }

        public final void setRenderFaceBeautyOnly(boolean z4) {
            this.isRenderFaceBeautyOnly = z4;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public FURenderConfig(FUExternalInputEnum fUExternalInputEnum) {
            this(fUExternalInputEnum, 0, 0, null, null, null, null, false, false, TypedValues.PositionType.TYPE_POSITION_TYPE, null);
        }

        public FURenderConfig(FUExternalInputEnum fUExternalInputEnum, int i10) {
            this(fUExternalInputEnum, i10, 0, null, null, null, null, false, false, TypedValues.PositionType.TYPE_CURVE_FIT, null);
        }

        public FURenderConfig(FUExternalInputEnum fUExternalInputEnum, int i10, int i11) {
            this(fUExternalInputEnum, i10, i11, null, null, null, null, false, false, TypedValues.PositionType.TYPE_PERCENT_HEIGHT, null);
        }

        public FURenderConfig(FUExternalInputEnum fUExternalInputEnum, int i10, int i11, FUCameraFacingEnum fUCameraFacingEnum) {
            this(fUExternalInputEnum, i10, i11, fUCameraFacingEnum, null, null, null, false, false, 496, null);
        }

        public FURenderConfig(FUExternalInputEnum fUExternalInputEnum, int i10, int i11, FUCameraFacingEnum fUCameraFacingEnum, FUTransformMatrixEnum fUTransformMatrixEnum) {
            this(fUExternalInputEnum, i10, i11, fUCameraFacingEnum, fUTransformMatrixEnum, null, null, false, false, 480, null);
        }

        public FURenderConfig(FUExternalInputEnum fUExternalInputEnum, int i10, int i11, FUCameraFacingEnum fUCameraFacingEnum, FUTransformMatrixEnum fUTransformMatrixEnum, FUTransformMatrixEnum fUTransformMatrixEnum2) {
            this(fUExternalInputEnum, i10, i11, fUCameraFacingEnum, fUTransformMatrixEnum, fUTransformMatrixEnum2, null, false, false, 448, null);
        }

        public FURenderConfig(FUExternalInputEnum fUExternalInputEnum, int i10, int i11, FUCameraFacingEnum fUCameraFacingEnum, FUTransformMatrixEnum fUTransformMatrixEnum, FUTransformMatrixEnum fUTransformMatrixEnum2, FUTransformMatrixEnum fUTransformMatrixEnum3) {
            this(fUExternalInputEnum, i10, i11, fUCameraFacingEnum, fUTransformMatrixEnum, fUTransformMatrixEnum2, fUTransformMatrixEnum3, false, false, 384, null);
        }

        public FURenderConfig(FUExternalInputEnum fUExternalInputEnum, int i10, int i11, FUCameraFacingEnum fUCameraFacingEnum, FUTransformMatrixEnum fUTransformMatrixEnum, FUTransformMatrixEnum fUTransformMatrixEnum2, FUTransformMatrixEnum fUTransformMatrixEnum3, boolean z4) {
            this(fUExternalInputEnum, i10, i11, fUCameraFacingEnum, fUTransformMatrixEnum, fUTransformMatrixEnum2, fUTransformMatrixEnum3, z4, false, 256, null);
        }

        public FURenderConfig(FUExternalInputEnum externalInputType, int i10, int i11, FUCameraFacingEnum cameraFacing, FUTransformMatrixEnum inputTextureMatrix, FUTransformMatrixEnum inputBufferMatrix, FUTransformMatrixEnum fUTransformMatrixEnum, boolean z4, boolean z7) {
            l.f(externalInputType, "externalInputType");
            l.f(cameraFacing, "cameraFacing");
            l.f(inputTextureMatrix, "inputTextureMatrix");
            l.f(inputBufferMatrix, "inputBufferMatrix");
            this.externalInputType = externalInputType;
            this.inputOrientation = i10;
            this.deviceOrientation = i11;
            this.cameraFacing = cameraFacing;
            this.inputTextureMatrix = inputTextureMatrix;
            this.inputBufferMatrix = inputBufferMatrix;
            this.outputMatrix = fUTransformMatrixEnum;
            this.isRenderFaceBeautyOnly = z4;
            this.isNeedBufferReturn = z7;
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0056: CONSTRUCTOR 
          (wrap:com.faceunity.core.enumeration.FUExternalInputEnum:?: TERNARY null = ((wrap:int:0x0002: ARITH (r20v0 int) & (1 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0006: SGET  A[WRAPPED] (LINE:11) com.faceunity.core.enumeration.FUExternalInputEnum.EXTERNAL_INPUT_TYPE_CAMERA com.faceunity.core.enumeration.FUExternalInputEnum) : (r11v0 com.faceunity.core.enumeration.FUExternalInputEnum))
          (wrap:int:?: TERNARY null = ((wrap:int:0x000a: ARITH (r20v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (0 int) : (r12v0 int))
          (wrap:int:?: TERNARY null = ((wrap:int:0x0012: ARITH (r20v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (0 int) : (r13v0 int))
          (wrap:com.faceunity.core.camera.enumeration.FUCameraFacingEnum:?: TERNARY null = ((wrap:int:0x0019: ARITH (r20v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x001d: SGET  A[WRAPPED] (LINE:12) com.faceunity.core.camera.enumeration.FUCameraFacingEnum.CAMERA_FRONT com.faceunity.core.camera.enumeration.FUCameraFacingEnum) : (r14v0 com.faceunity.core.camera.enumeration.FUCameraFacingEnum))
          (wrap:com.faceunity.core.enumeration.FUTransformMatrixEnum:?: TERNARY null = ((wrap:int:0x0021: ARITH (r20v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0025: SGET  A[WRAPPED] (LINE:13) com.faceunity.core.enumeration.FUTransformMatrixEnum.CCROT0 com.faceunity.core.enumeration.FUTransformMatrixEnum) : (r15v0 com.faceunity.core.enumeration.FUTransformMatrixEnum))
          (wrap:com.faceunity.core.enumeration.FUTransformMatrixEnum:?: TERNARY null = ((wrap:int:0x0029: ARITH (r20v0 int) & (32 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x002d: SGET  A[WRAPPED] (LINE:14) com.faceunity.core.enumeration.FUTransformMatrixEnum.CCROT0 com.faceunity.core.enumeration.FUTransformMatrixEnum) : (r16v0 com.faceunity.core.enumeration.FUTransformMatrixEnum))
          (wrap:com.faceunity.core.enumeration.FUTransformMatrixEnum:?: TERNARY null = ((wrap:int:0x0032: ARITH (r20v0 int) & (64 int) A[WRAPPED]) != (0 int)) ? (null com.faceunity.core.enumeration.FUTransformMatrixEnum) : (r17v0 com.faceunity.core.enumeration.FUTransformMatrixEnum))
          (wrap:boolean:?: TERNARY null = ((wrap:int:0x003a: ARITH (r20v0 int) & (128 int) A[WRAPPED]) != (0 int)) ? false : (r18v0 boolean))
          (wrap:boolean:?: TERNARY null = ((wrap:int:0x0042: ARITH (r20v0 int) & (256 int) A[WRAPPED]) == (0 int)) ? (r19v0 boolean) : false)
         A[MD:(com.faceunity.core.enumeration.FUExternalInputEnum, int, int, com.faceunity.core.camera.enumeration.FUCameraFacingEnum, com.faceunity.core.enumeration.FUTransformMatrixEnum, com.faceunity.core.enumeration.FUTransformMatrixEnum, com.faceunity.core.enumeration.FUTransformMatrixEnum, boolean, boolean):void (m)] (LINE:15) call: com.faceunity.core.entity.FURenderInputData.FURenderConfig.<init>(com.faceunity.core.enumeration.FUExternalInputEnum, int, int, com.faceunity.core.camera.enumeration.FUCameraFacingEnum, com.faceunity.core.enumeration.FUTransformMatrixEnum, com.faceunity.core.enumeration.FUTransformMatrixEnum, com.faceunity.core.enumeration.FUTransformMatrixEnum, boolean, boolean):void type: THIS */
        public /* synthetic */ FURenderConfig(FUExternalInputEnum fUExternalInputEnum, int i10, int i11, FUCameraFacingEnum fUCameraFacingEnum, FUTransformMatrixEnum fUTransformMatrixEnum, FUTransformMatrixEnum fUTransformMatrixEnum2, FUTransformMatrixEnum fUTransformMatrixEnum3, boolean z4, boolean z7, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this((i12 & 1) != 0 ? FUExternalInputEnum.EXTERNAL_INPUT_TYPE_CAMERA : fUExternalInputEnum, (i12 & 2) != 0 ? 0 : i10, (i12 & 4) != 0 ? 0 : i11, (i12 & 8) != 0 ? FUCameraFacingEnum.CAMERA_FRONT : fUCameraFacingEnum, (i12 & 16) != 0 ? FUTransformMatrixEnum.CCROT0 : fUTransformMatrixEnum, (i12 & 32) != 0 ? FUTransformMatrixEnum.CCROT0 : fUTransformMatrixEnum2, (i12 & 64) != 0 ? null : fUTransformMatrixEnum3, (i12 & 128) != 0 ? false : z4, (i12 & 256) == 0 ? z7 : false);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/faceunity/core/entity/FURenderInputData$FUTexture;", "", "inputTextureType", "Lcom/faceunity/core/enumeration/FUInputTextureEnum;", "texId", "", "(Lcom/faceunity/core/enumeration/FUInputTextureEnum;I)V", "getInputTextureType", "()Lcom/faceunity/core/enumeration/FUInputTextureEnum;", "setInputTextureType", "(Lcom/faceunity/core/enumeration/FUInputTextureEnum;)V", "getTexId", "()I", "setTexId", "(I)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "lib_core_release"}, k = 1, mv = {1, 4, 2})
    public static final /* data */ class FUTexture {
        private FUInputTextureEnum inputTextureType;
        private int texId;

        public FUTexture(FUInputTextureEnum inputTextureType, int i10) {
            l.f(inputTextureType, "inputTextureType");
            this.inputTextureType = inputTextureType;
            this.texId = i10;
        }

        public static /* synthetic */ FUTexture copy$default(FUTexture fUTexture, FUInputTextureEnum fUInputTextureEnum, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                fUInputTextureEnum = fUTexture.inputTextureType;
            }
            if ((i11 & 2) != 0) {
                i10 = fUTexture.texId;
            }
            return fUTexture.copy(fUInputTextureEnum, i10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final FUInputTextureEnum getInputTextureType() {
            return this.inputTextureType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getTexId() {
            return this.texId;
        }

        public final FUTexture copy(FUInputTextureEnum inputTextureType, int texId) {
            l.f(inputTextureType, "inputTextureType");
            return new FUTexture(inputTextureType, texId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FUTexture)) {
                return false;
            }
            FUTexture fUTexture = (FUTexture) other;
            return l.a(this.inputTextureType, fUTexture.inputTextureType) && this.texId == fUTexture.texId;
        }

        public final FUInputTextureEnum getInputTextureType() {
            return this.inputTextureType;
        }

        public final int getTexId() {
            return this.texId;
        }

        public int hashCode() {
            FUInputTextureEnum fUInputTextureEnum = this.inputTextureType;
            return Integer.hashCode(this.texId) + ((fUInputTextureEnum != null ? fUInputTextureEnum.hashCode() : 0) * 31);
        }

        public final void setInputTextureType(FUInputTextureEnum fUInputTextureEnum) {
            l.f(fUInputTextureEnum, "<set-?>");
            this.inputTextureType = fUInputTextureEnum;
        }

        public final void setTexId(int i10) {
            this.texId = i10;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("FUTexture(inputTextureType=");
            sb2.append(this.inputTextureType);
            sb2.append(", texId=");
            return C0542c0.k(sb2, ")", this.texId);
        }
    }

    public FURenderInputData(int i10, int i11) {
        this.width = i10;
        this.height = i11;
    }

    public static /* synthetic */ FURenderInputData copy$default(FURenderInputData fURenderInputData, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = fURenderInputData.width;
        }
        if ((i12 & 2) != 0) {
            i11 = fURenderInputData.height;
        }
        return fURenderInputData.copy(i10, i11);
    }

    public final FURenderInputData clone() {
        FURenderInputData fURenderInputData = new FURenderInputData(this.width, this.height);
        FUTexture fUTexture = this.texture;
        if (fUTexture != null) {
            fURenderInputData.texture = new FUTexture(fUTexture.getInputTextureType(), fUTexture.getTexId());
        }
        FUImageBuffer fUImageBuffer = this.imageBuffer;
        if (fUImageBuffer != null) {
            fURenderInputData.imageBuffer = new FUImageBuffer(fUImageBuffer.getInputBufferType(), fUImageBuffer.getBuffer(), fUImageBuffer.getBuffer1(), fUImageBuffer.getBuffer2());
        }
        fURenderInputData.renderConfig.setExternalInputType(this.renderConfig.getExternalInputType());
        fURenderInputData.renderConfig.setInputOrientation(this.renderConfig.getInputOrientation());
        fURenderInputData.renderConfig.setDeviceOrientation(this.renderConfig.getDeviceOrientation());
        fURenderInputData.renderConfig.setCameraFacing(this.renderConfig.getCameraFacing());
        fURenderInputData.renderConfig.setInputTextureMatrix(this.renderConfig.getInputTextureMatrix());
        fURenderInputData.renderConfig.setInputBufferMatrix(this.renderConfig.getInputBufferMatrix());
        fURenderInputData.renderConfig.setOutputMatrix(this.renderConfig.getOutputMatrix());
        fURenderInputData.renderConfig.setRenderFaceBeautyOnly(this.renderConfig.getIsRenderFaceBeautyOnly());
        fURenderInputData.renderConfig.setNeedBufferReturn(this.renderConfig.getIsNeedBufferReturn());
        return fURenderInputData;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    public final FURenderInputData copy(int width, int height) {
        return new FURenderInputData(width, height);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FURenderInputData)) {
            return false;
        }
        FURenderInputData fURenderInputData = (FURenderInputData) other;
        return this.width == fURenderInputData.width && this.height == fURenderInputData.height;
    }

    public final int getHeight() {
        return this.height;
    }

    public final FUImageBuffer getImageBuffer() {
        return this.imageBuffer;
    }

    public final FURenderConfig getRenderConfig() {
        return this.renderConfig;
    }

    public final FUTexture getTexture() {
        return this.texture;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        return Integer.hashCode(this.height) + (Integer.hashCode(this.width) * 31);
    }

    public final void setHeight(int i10) {
        this.height = i10;
    }

    public final void setImageBuffer(FUImageBuffer fUImageBuffer) {
        this.imageBuffer = fUImageBuffer;
    }

    public final void setRenderConfig(FURenderConfig fURenderConfig) {
        l.f(fURenderConfig, "<set-?>");
        this.renderConfig = fURenderConfig;
    }

    public final void setTexture(FUTexture fUTexture) {
        this.texture = fUTexture;
    }

    public final void setWidth(int i10) {
        this.width = i10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("FURenderInputData(width=");
        sb2.append(this.width);
        sb2.append(", height=");
        return C0542c0.k(sb2, ")", this.height);
    }
}
