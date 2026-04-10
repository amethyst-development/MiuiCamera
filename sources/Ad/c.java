package Ad;

import com.faceunity.core.avatar.avatar.BlendShape;
import com.faceunity.core.avatar.model.Avatar;
import com.faceunity.core.avatar.model.Scene;
import com.faceunity.core.camera.enumeration.FUCameraFacingEnum;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUCoordinate3DData;
import com.faceunity.core.entity.FURenderInputData;
import com.faceunity.core.entity.FURenderOutputData;
import com.faceunity.core.enumeration.FUExternalInputEnum;
import com.faceunity.core.enumeration.FUInputTextureEnum;
import com.faceunity.core.enumeration.FUTransformMatrixEnum;
import com.faceunity.core.faceunity.FURenderKit;
import com.faceunity.core.faceunity.FUSceneKit;
import com.faceunity.core.listener.OnExecuteListener;
import com.faceunity.core.media.photo.FUPhotoRecordHelper;
import com.faceunity.toolbox.utils.FUGLUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    public static final class a implements OnExecuteListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Scene f904a;
        public final /* synthetic */ f b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ c f905c;
        public final /* synthetic */ Avatar d;
        public final /* synthetic */ e e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Scene f906f;

        public a(Scene scene, f fVar, c cVar, Avatar avatar, e eVar, Scene scene2) {
            this.f904a = scene;
            this.b = fVar;
            this.f905c = cVar;
            this.d = avatar;
            this.e = eVar;
            this.f906f = scene2;
        }

        /* JADX DEBUG: Class process forced to load method for inline: com.faceunity.core.avatar.avatar.BlendShape.setEnableExpressionBlend$default(com.faceunity.core.avatar.avatar.BlendShape, boolean, boolean, int, java.lang.Object):void */
        /* JADX DEBUG: Class process forced to load method for inline: com.faceunity.core.avatar.model.Avatar.removeComponent$default(com.faceunity.core.avatar.model.Avatar, com.faceunity.core.entity.FUBundleData, boolean, int, java.lang.Object):void */
        @Override // com.faceunity.core.listener.OnExecuteListener
        public final void onCompleted() {
            Avatar avatarClone;
            f fVar = this.b;
            boolean z4 = fVar.f917k;
            Avatar avatar = this.d;
            c cVar = this.f905c;
            if (z4) {
                cVar.getClass();
                avatarClone = avatar.clone();
                ArrayList arrayList = new ArrayList();
                HashSet hashSet = new HashSet();
                for (Hd.a aVar : Hd.a.values()) {
                    hashSet.add(aVar.name());
                }
                Iterator<FUBundleData> it = avatarClone.getComponents().iterator();
                l.e(it, "iterator(...)");
                while (it.hasNext()) {
                    FUBundleData next = it.next();
                    l.e(next, "next(...)");
                    FUBundleData fUBundleData = next;
                    if (!hashSet.contains(fUBundleData.getName())) {
                        arrayList.add(fUBundleData);
                    }
                }
                for (Object obj : arrayList) {
                    l.e(obj, "next(...)");
                    Avatar.removeComponent$default(avatarClone, (FUBundleData) obj, false, 2, (Object) null);
                }
                arrayList.clear();
                hashSet.clear();
                BlendShape.setEnableExpressionBlend$default(avatarClone.blendShape, false, false, 2, null);
            } else {
                avatarClone = avatar;
            }
            Scene scene = this.f904a;
            scene.addAvatar(avatarClone, null, false);
            if (fVar.f916j > 0) {
                float animationFps = avatar.animation.getAnimationFps(fVar.f911c);
                scene.businessSupport.resetAnimationTime(false);
                scene.businessSupport.setEnableSetAnimationTime(true, false);
                scene.businessSupport.setAnimationDeltaTime(fVar.f916j / animationFps, false);
            }
            e eVar = this.e;
            cVar.getClass();
            c.a(eVar, fVar);
            FUSceneKit.INSTANCE.getInstance().replaceScene(scene, this.f906f, null, false);
        }
    }

    public static void a(e eVar, f fVar) {
        FURenderOutputData.FUTexture texture = FURenderKit.INSTANCE.getInstance().renderWithInput(b(fVar.f910a, fVar.b)).getTexture();
        if (texture == null || texture.getTexId() <= 0) {
            eVar.onError("FURenderOutputData  texture is null");
            return;
        }
        int texId = texture.getTexId();
        float[] IDENTITY_MATRIX = FUGLUtils.IDENTITY_MATRIX;
        l.e(IDENTITY_MATRIX, "IDENTITY_MATRIX");
        FUPhotoRecordHelper.RecordData recordData = new FUPhotoRecordHelper.RecordData(texId, IDENTITY_MATRIX, IDENTITY_MATRIX, texture.getWidth(), texture.getHeight());
        recordData.setOES(false);
        recordData.setAlpha(true);
        recordData.setSynchronize(true);
        FUPhotoRecordHelper fUPhotoRecordHelper = new FUPhotoRecordHelper();
        fUPhotoRecordHelper.bindListener(new Ad.a(eVar, fVar));
        fUPhotoRecordHelper.sendRecordingData(recordData);
    }

    public static FURenderInputData b(int i10, int i11) {
        FURenderInputData fURenderInputData = new FURenderInputData(i10, i11);
        fURenderInputData.setTexture(new FURenderInputData.FUTexture(FUInputTextureEnum.FU_ADM_FLAG_COMMON_TEXTURE, 0));
        FURenderInputData.FURenderConfig renderConfig = fURenderInputData.getRenderConfig();
        renderConfig.setExternalInputType(FUExternalInputEnum.EXTERNAL_INPUT_TYPE_IMAGE);
        renderConfig.setCameraFacing(FUCameraFacingEnum.CAMERA_BACK);
        FUTransformMatrixEnum fUTransformMatrixEnum = FUTransformMatrixEnum.CCROT0_FLIPVERTICAL;
        renderConfig.setInputTextureMatrix(fUTransformMatrixEnum);
        renderConfig.setInputBufferMatrix(fUTransformMatrixEnum);
        return fURenderInputData;
    }

    public static Avatar c(Avatar avatar, f fVar) {
        Avatar avatarClone = avatar.clone();
        avatarClone.animation.removeAllAnimations(false);
        avatarClone.animation.playAnimation(fVar.f911c, false);
        FUCoordinate3DData fUCoordinate3DData = fVar.e;
        if (fUCoordinate3DData != null) {
            avatarClone.transForm.setPosition(fUCoordinate3DData, false);
        }
        Float f10 = fVar.f912f;
        if (f10 != null) {
            avatarClone.transForm.setRotate(f10.floatValue(), false);
        }
        return avatarClone;
    }

    public static Scene d(Scene scene, f fVar) {
        Scene sceneClone = scene.clone();
        sceneClone.removeAllAvatar(null, false);
        sceneClone.cameraAnimation.resetCurrentAnimation(false);
        sceneClone.cameraAnimation.setAnimation(fVar.f913g, false);
        sceneClone.cameraAnimationGraph.setAnimationGraphParam("BaseBlendNodeBlendTime0", 0.0f, false);
        sceneClone.setLightingBundle(fVar.f914h, false);
        sceneClone.setBackgroundColor(null, false);
        return sceneClone;
    }

    public final void e(Scene scene, Avatar avatar, f fVar, e eVar) {
        l.f(scene, "scene");
        Avatar avatarC = c(avatar, fVar);
        Scene sceneD = d(scene, fVar);
        FUSceneKit.INSTANCE.getInstance().replaceScene(scene, sceneD, new a(sceneD, fVar, this, avatarC, eVar, scene), false);
    }
}
