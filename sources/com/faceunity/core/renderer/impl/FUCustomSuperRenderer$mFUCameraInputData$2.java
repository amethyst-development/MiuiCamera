package com.faceunity.core.renderer.impl;

import com.faceunity.core.camera.enumeration.FUCameraFacingEnum;
import com.faceunity.core.entity.FURenderInputData;
import com.faceunity.core.enumeration.FUExternalInputEnum;
import com.faceunity.core.enumeration.FUInputTextureEnum;
import com.faceunity.core.enumeration.FUTransformMatrixEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/faceunity/core/entity/FURenderInputData;", "invoke"}, k = 3, mv = {1, 4, 2})
public final class FUCustomSuperRenderer$mFUCameraInputData$2 extends Lambda implements InterfaceC2906a<FURenderInputData> {
    final /* synthetic */ FUCustomSuperRenderer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FUCustomSuperRenderer$mFUCameraInputData$2(FUCustomSuperRenderer fUCustomSuperRenderer) {
        super(0);
        this.this$0 = fUCustomSuperRenderer;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: invoke()Ljava/lang/Object; */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // lf.InterfaceC2906a
    public final FURenderInputData invoke() {
        FURenderInputData fURenderInputData = new FURenderInputData(720, 1280);
        fURenderInputData.setTexture(new FURenderInputData.FUTexture(FUInputTextureEnum.FU_ADM_FLAG_EXTERNAL_OES_TEXTURE, this.this$0.mCameraTextId));
        FURenderInputData.FURenderConfig renderConfig = fURenderInputData.getRenderConfig();
        renderConfig.setExternalInputType(FUExternalInputEnum.EXTERNAL_INPUT_TYPE_IMAGE);
        renderConfig.setCameraFacing(FUCameraFacingEnum.CAMERA_BACK);
        FUTransformMatrixEnum fUTransformMatrixEnum = FUTransformMatrixEnum.CCROT0_FLIPVERTICAL;
        renderConfig.setInputTextureMatrix(fUTransformMatrixEnum);
        renderConfig.setInputBufferMatrix(fUTransformMatrixEnum);
        return fURenderInputData;
    }
}
