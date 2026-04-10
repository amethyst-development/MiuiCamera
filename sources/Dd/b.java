package Dd;

import com.faceunity.core.camera.enumeration.FUCameraFacingEnum;
import com.faceunity.core.entity.FURenderInputData;
import com.faceunity.core.enumeration.FUExternalInputEnum;
import com.faceunity.core.enumeration.FUInputTextureEnum;
import com.faceunity.core.enumeration.FUTransformMatrixEnum;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1917a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i10) {
        this.f1917a = i10;
        this.b = obj;
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        switch (this.f1917a) {
            case 0:
                d dVar = (d) this.b;
                FURenderInputData fURenderInputData = new FURenderInputData(dVar.b, dVar.f1921c);
                fURenderInputData.setTexture(new FURenderInputData.FUTexture(FUInputTextureEnum.FU_ADM_FLAG_COMMON_TEXTURE, 0));
                FURenderInputData.FURenderConfig renderConfig = fURenderInputData.getRenderConfig();
                renderConfig.setExternalInputType(FUExternalInputEnum.EXTERNAL_INPUT_TYPE_IMAGE);
                renderConfig.setCameraFacing(FUCameraFacingEnum.CAMERA_BACK);
                FUTransformMatrixEnum fUTransformMatrixEnum = FUTransformMatrixEnum.CCROT0_FLIPVERTICAL;
                renderConfig.setInputTextureMatrix(fUTransformMatrixEnum);
                renderConfig.setInputBufferMatrix(fUTransformMatrixEnum);
                return fURenderInputData;
            case 1:
                return Ae.b.p((Object[]) this.b);
            default:
                return "onSubItemSelected   currentAnimationPath:" + ((String) this.b);
        }
    }
}
