package com.faceunity.core.faceunity;

import Ag.a;
import We.f;
import We.s;
import android.graphics.Bitmap;
import android.opengl.GLES20;
import com.faceunity.core.FURenderConstants;
import com.faceunity.core.callback.OnPosterRenderCallback;
import com.faceunity.core.camera.enumeration.FUCameraFacingEnum;
import com.faceunity.core.controller.poster.PosterController;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FURenderInputData;
import com.faceunity.core.entity.FURenderOutputData;
import com.faceunity.core.enumeration.FUExternalInputEnum;
import com.faceunity.core.enumeration.FUFaceProcessorDetectModeEnum;
import com.faceunity.core.enumeration.FUInputBufferEnum;
import com.faceunity.core.enumeration.FUInputTextureEnum;
import com.faceunity.core.enumeration.FUTransformMatrixEnum;
import com.faceunity.core.model.poster.Poster;
import com.faceunity.core.support.FURenderBridge;
import com.faceunity.toolbox.media.FUMediaUtils;
import com.faceunity.toolbox.utils.FUDecimalUtils;
import com.faceunity.toolbox.utils.FUGLUtils;
import com.faceunity.toolbox.utils.FULogger;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0010\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0012\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 f2\u00020\u0001:\u0001fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0007¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u001eJ\u001f\u0010 \u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u000fH\u0002¢\u0006\u0004\b \u0010\u0019J\u001f\u0010#\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010\tJ'\u0010(\u001a\u0012\u0012\u0004\u0012\u00020&0%j\b\u0012\u0004\u0012\u00020&`'2\u0006\u0010$\u001a\u00020\u0004H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020&2\u0006\u0010*\u001a\u00020&H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0007H\u0002¢\u0006\u0004\b-\u0010\u0003J\u000f\u0010.\u001a\u00020\u0007H\u0002¢\u0006\u0004\b.\u0010\u0003R\u0018\u00100\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00103\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u001b\u0010:\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001b\u0010?\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u00107\u001a\u0004\b=\u0010>R\u001b\u0010D\u001a\u00020@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u00107\u001a\u0004\bB\u0010CR\u0016\u0010E\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010G\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010FR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010HR\"\u0010I\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010F\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010\u0017R\"\u0010M\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010F\u001a\u0004\bN\u0010K\"\u0004\bO\u0010\u0017R\u0018\u0010Q\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010\u001f\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010SR\"\u0010!\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010F\u001a\u0004\bT\u0010K\"\u0004\bU\u0010\u0017R\"\u0010\"\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010F\u001a\u0004\bV\u0010K\"\u0004\bW\u0010\u0017R\u0018\u0010X\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010RR\u0018\u0010Y\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010RR\u0016\u0010Z\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010FR\u0016\u0010[\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010FR\u0016\u0010\\\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010FR\u0016\u0010]\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010FR\u0016\u0010_\u001a\u00020^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010b\u001a\u00020a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010d\u001a\u00020a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010cR\u0016\u0010e\u001a\u00020a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010c¨\u0006g"}, d2 = {"Lcom/faceunity/core/faceunity/FUPosterKit;", "", "<init>", "()V", "", "width", "height", "LWe/s;", "bindSurfaceSize", "(II)V", "Landroid/graphics/Bitmap;", "photoBitmap", "photoTexId", "", "templatePath", "", "intensity", "renderPoster", "(Landroid/graphics/Bitmap;ILjava/lang/String;D)V", "photoPath", "(Ljava/lang/String;Ljava/lang/String;D)V", "index", "bindPhotoData", "(I)V", "updateTemplate", "(Ljava/lang/String;D)V", "onDestroy", "bindController", "loadPhotoData", "(Ljava/lang/String;)V", "(Landroid/graphics/Bitmap;I)V", "warpIntensity", "loadTemplateData", "photoWidth", "photoHeight", "scale", "trackFace", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "getPhotoMaskData", "(I)Ljava/util/ArrayList;", "faceRect", "convertFaceRect", "([F)[F", "doMerge", "destroyPhotoTexture", "Lcom/faceunity/core/callback/OnPosterRenderCallback;", "posterRenderCallback", "Lcom/faceunity/core/callback/OnPosterRenderCallback;", "Lcom/faceunity/core/model/poster/Poster;", "mPoster", "Lcom/faceunity/core/model/poster/Poster;", "Lcom/faceunity/core/controller/poster/PosterController;", "mPosterController$delegate", "LWe/f;", "getMPosterController", "()Lcom/faceunity/core/controller/poster/PosterController;", "mPosterController", "Lcom/faceunity/core/faceunity/FURenderKit;", "mFURenderKit$delegate", "getMFURenderKit", "()Lcom/faceunity/core/faceunity/FURenderKit;", "mFURenderKit", "Lcom/faceunity/core/faceunity/FUAIKit;", "mFUAIKit$delegate", "getMFUAIKit", "()Lcom/faceunity/core/faceunity/FUAIKit;", "mFUAIKit", "viewWidth", "I", "viewHeight", "Ljava/lang/String;", "templateWidth", "getTemplateWidth", "()I", "setTemplateWidth", "templateHeight", "getTemplateHeight", "setTemplateHeight", "", "templateBytes", "[B", "D", "getPhotoWidth", "setPhotoWidth", "getPhotoHeight", "setPhotoHeight", "photoBytes", "photoRGBABytes", "photoTextureId", "mergeTexId", "mViewPortX", "mViewPortY", "", "mViewPortScale", "F", "", "hasPhotoDraw", "Z", "isNeedPhotoDraw", "hasTemplateDraw", "Companion", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class FUPosterKit {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile FUPosterKit INSTANCE = null;
    public static final String TAG = "KIT_FUPosterKit";
    private boolean hasPhotoDraw;
    private boolean hasTemplateDraw;
    private boolean isNeedPhotoDraw;

    /* JADX INFO: renamed from: mFUAIKit$delegate, reason: from kotlin metadata */
    private final f mFUAIKit;

    /* JADX INFO: renamed from: mFURenderKit$delegate, reason: from kotlin metadata */
    private final f mFURenderKit;
    private Poster mPoster;

    /* JADX INFO: renamed from: mPosterController$delegate, reason: from kotlin metadata */
    private final f mPosterController;
    private float mViewPortScale;
    private int mViewPortX;
    private int mViewPortY;
    private int mergeTexId;
    private byte[] photoBytes;
    private int photoHeight;
    private byte[] photoRGBABytes;
    private int photoTextureId;
    private int photoWidth;
    private OnPosterRenderCallback posterRenderCallback;
    private byte[] templateBytes;
    private int templateHeight;
    private String templatePath;
    private int templateWidth;
    private int viewHeight;
    private int viewWidth;
    private double warpIntensity;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/faceunity/core/faceunity/FUPosterKit$Companion;", "", "()V", "INSTANCE", "Lcom/faceunity/core/faceunity/FUPosterKit;", "TAG", "", "getInstance", "handleData", "Lcom/faceunity/core/entity/FUBundleData;", "callback", "Lcom/faceunity/core/callback/OnPosterRenderCallback;", "lib_core_release"}, k = 1, mv = {1, 4, 2})
    public static final class Companion {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private Companion() {
        }

        public final FUPosterKit getInstance(FUBundleData handleData, OnPosterRenderCallback callback) {
            l.f(handleData, "handleData");
            l.f(callback, "callback");
            if (FUPosterKit.INSTANCE == null) {
                synchronized (this) {
                    try {
                        if (FUPosterKit.INSTANCE == null) {
                            FUPosterKit.INSTANCE = new FUPosterKit(null);
                        }
                        s sVar = s.f9920a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            FUPosterKit fUPosterKit = FUPosterKit.INSTANCE;
            l.c(fUPosterKit);
            fUPosterKit.mPoster = new Poster(handleData);
            FUPosterKit fUPosterKit2 = FUPosterKit.INSTANCE;
            l.c(fUPosterKit2);
            fUPosterKit2.posterRenderCallback = callback;
            FUPosterKit fUPosterKit3 = FUPosterKit.INSTANCE;
            l.c(fUPosterKit3);
            fUPosterKit3.bindController();
            FUPosterKit fUPosterKit4 = FUPosterKit.INSTANCE;
            l.c(fUPosterKit4);
            return fUPosterKit4;
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:2) call: com.faceunity.core.faceunity.FUPosterKit.Companion.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private FUPosterKit() {
        this.mPosterController = a.w(FUPosterKit$mPosterController$2.INSTANCE);
        this.mFURenderKit = a.w(FUPosterKit$mFURenderKit$2.INSTANCE);
        this.mFUAIKit = a.w(FUPosterKit$mFUAIKit$2.INSTANCE);
        this.templateWidth = 720;
        this.templateHeight = 1280;
        this.warpIntensity = 1.0d;
        this.photoWidth = 720;
        this.photoHeight = 1280;
        this.mViewPortScale = 1.0f;
    }

    public static final /* synthetic */ Poster access$getMPoster$p(FUPosterKit fUPosterKit) {
        Poster poster = fUPosterKit.mPoster;
        if (poster != null) {
            return poster;
        }
        l.n("mPoster");
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void bindController() {
        PosterController mPosterController = getMPosterController();
        Poster poster = this.mPoster;
        if (poster != null) {
            mPosterController.replaceModel(null, poster.buildFUFeaturesData$lib_core_release());
        } else {
            l.n("mPoster");
            throw null;
        }
    }

    private final float[] convertFaceRect(float[] faceRect) {
        float f10 = faceRect[0];
        float f11 = this.mViewPortScale;
        int i10 = this.mViewPortX;
        float f12 = faceRect[1] * f11;
        int i11 = this.mViewPortY;
        return new float[]{(f10 * f11) + i10, f12 + i11, (faceRect[2] * f11) + i10, (faceRect[3] * f11) + i11};
    }

    private final void destroyPhotoTexture() {
        int i10 = this.photoTextureId;
        if (i10 != 0) {
            GLES20.glDeleteTextures(1, new int[]{i10}, 0);
            this.photoTextureId = 0;
        }
    }

    private final void doMerge() {
        if (this.hasPhotoDraw && this.hasTemplateDraw) {
            FURenderInputData fURenderInputData = new FURenderInputData(this.templateWidth, this.templateHeight);
            fURenderInputData.setTexture(new FURenderInputData.FUTexture(FUInputTextureEnum.FU_ADM_FLAG_COMMON_TEXTURE, this.photoTextureId));
            byte[] bArr = this.templateBytes;
            if (bArr != null) {
                fURenderInputData.setImageBuffer(new FURenderInputData.FUImageBuffer(FUInputBufferEnum.FU_FORMAT_NV21_BUFFER, bArr, null, null, 12, null));
            }
            FUExternalInputEnum fUExternalInputEnum = FUExternalInputEnum.EXTERNAL_INPUT_TYPE_IMAGE;
            FUCameraFacingEnum fUCameraFacingEnum = FUCameraFacingEnum.CAMERA_FRONT;
            FUTransformMatrixEnum fUTransformMatrixEnum = FUTransformMatrixEnum.CCROT0_FLIPVERTICAL;
            fURenderInputData.setRenderConfig(new FURenderInputData.FURenderConfig(fUExternalInputEnum, 0, 90, fUCameraFacingEnum, fUTransformMatrixEnum, fUTransformMatrixEnum, null, false, false, 448, null));
            boolean z4 = false;
            int i10 = 0;
            while (true) {
                if (i10 > 50) {
                    break;
                }
                FURenderOutputData.FUTexture texture = FURenderBridge.INSTANCE.getInstance$lib_core_release().renderWithPoster(fURenderInputData).getTexture();
                this.mergeTexId = texture != null ? texture.getTexId() : 0;
                if (getMFUAIKit().isTracking() > 0) {
                    z4 = true;
                    break;
                }
                i10++;
            }
            OnPosterRenderCallback onPosterRenderCallback = this.posterRenderCallback;
            if (onPosterRenderCallback != null) {
                onPosterRenderCallback.onMergeResult(z4, this.mergeTexId);
            }
        }
    }

    public static final FUPosterKit getInstance(FUBundleData fUBundleData, OnPosterRenderCallback onPosterRenderCallback) {
        return INSTANCE.getInstance(fUBundleData, onPosterRenderCallback);
    }

    private final FUAIKit getMFUAIKit() {
        return (FUAIKit) this.mFUAIKit.getValue();
    }

    private final FURenderKit getMFURenderKit() {
        return (FURenderKit) this.mFURenderKit.getValue();
    }

    private final PosterController getMPosterController() {
        return (PosterController) this.mPosterController.getValue();
    }

    private final ArrayList<float[]> getPhotoMaskData(int trackFace) {
        ArrayList<float[]> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < trackFace; i10++) {
            arrayList.add(convertFaceRect(FUDecimalUtils.copyArray(getMPosterController().getFaceRectData(i10))));
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void loadPhotoData(String photoPath) {
        Bitmap bitmapLoadBitmap = FUMediaUtils.loadBitmap(photoPath, 720);
        if (bitmapLoadBitmap != null) {
            destroyPhotoTexture();
            loadPhotoData(bitmapLoadBitmap, FUGLUtils.createImageTexture(bitmapLoadBitmap));
        }
    }

    private final void loadTemplateData(String templatePath, double warpIntensity) {
        try {
            Bitmap bitmapLoadBitmap = FUMediaUtils.loadBitmap(FURenderConstants.getApplication(), templatePath);
            if (bitmapLoadBitmap == null) {
                FULogger.e(TAG, "loadTemplateData failed TemplateData path:" + templatePath);
                return;
            }
            this.templateWidth = bitmapLoadBitmap.getWidth();
            this.templateHeight = bitmapLoadBitmap.getHeight();
            byte[] rgbaByteFromBitmap = FUMediaUtils.readRgbaByteFromBitmap(bitmapLoadBitmap);
            if (rgbaByteFromBitmap != null) {
                this.templateBytes = FUMediaUtils.readNV21FromBitmap$default(FUMediaUtils.INSTANCE, bitmapLoadBitmap, this.templateWidth, this.templateHeight, false, 8, null);
                boolean z4 = false;
                int iTrackFace = 0;
                for (int i10 = 0; i10 < 50; i10++) {
                    getMFURenderKit().clearCameraCache();
                    FUAIKit mFUAIKit = getMFUAIKit();
                    byte[] bArr = this.templateBytes;
                    l.c(bArr);
                    iTrackFace = mFUAIKit.trackFace(bArr, FUInputBufferEnum.FU_FORMAT_NV21_BUFFER, this.templateWidth, this.templateHeight, 0);
                    if (iTrackFace > 0) {
                        break;
                    }
                }
                if (iTrackFace > 0) {
                    float[] fArr = new float[150];
                    getMPosterController().getLandmarksData(0, fArr);
                    PosterController mPosterController = getMPosterController();
                    Poster poster = this.mPoster;
                    if (poster == null) {
                        l.n("mPoster");
                        throw null;
                    }
                    mPosterController.fixPosterFaceParam(poster.getMModelId(), warpIntensity);
                    PosterController mPosterController2 = getMPosterController();
                    Poster poster2 = this.mPoster;
                    if (poster2 == null) {
                        l.n("mPoster");
                        throw null;
                    }
                    mPosterController2.loadPosterTemplate(poster2.getMModelId(), this.templateWidth, this.templateHeight, rgbaByteFromBitmap, fArr);
                    z4 = true;
                } else {
                    OnPosterRenderCallback onPosterRenderCallback = this.posterRenderCallback;
                    if (onPosterRenderCallback != null) {
                        onPosterRenderCallback.onTemplateLoaded(iTrackFace);
                    }
                }
                this.hasTemplateDraw = z4;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final void scale(int photoWidth, int photoHeight) {
        int i10 = this.viewWidth;
        float f10 = photoHeight;
        int i11 = this.viewHeight;
        float f11 = photoWidth;
        float f12 = ((i10 * f10) / i11) / f11;
        float f13 = 1;
        if (f12 > f13) {
            this.mViewPortY = 0;
            float f14 = i11 / f10;
            this.mViewPortScale = f14;
            this.mViewPortX = (int) ((i10 - (f14 * f11)) / 2);
            return;
        }
        if (f12 >= f13) {
            this.mViewPortX = 0;
            this.mViewPortY = 0;
            this.mViewPortScale = i10 / f11;
        } else {
            this.mViewPortX = 0;
            float f15 = i10 / f11;
            this.mViewPortScale = f15;
            this.mViewPortY = (int) ((i11 - (f15 * f10)) / 2);
        }
    }

    public final void bindPhotoData(int index) {
        if (this.isNeedPhotoDraw) {
            try {
                float[] fArr = new float[150];
                getMPosterController().getLandmarksData(index, fArr);
                PosterController mPosterController = getMPosterController();
                Poster poster = this.mPoster;
                if (poster == null) {
                    l.n("mPoster");
                    throw null;
                }
                long mModelId = poster.getMModelId();
                int i10 = this.photoWidth;
                int i11 = this.photoHeight;
                byte[] bArr = this.photoRGBABytes;
                l.c(bArr);
                mPosterController.loadPosterPhoto(mModelId, i10, i11, bArr, fArr);
                this.hasPhotoDraw = true;
                String str = this.templatePath;
                if (str == null) {
                    return;
                }
                l.c(str);
                loadTemplateData(str, this.warpIntensity);
                if (this.hasTemplateDraw) {
                    doMerge();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final void bindSurfaceSize(int width, int height) {
        this.viewWidth = width;
        this.viewHeight = height;
    }

    public final int getPhotoHeight() {
        return this.photoHeight;
    }

    public final int getPhotoWidth() {
        return this.photoWidth;
    }

    public final int getTemplateHeight() {
        return this.templateHeight;
    }

    public final int getTemplateWidth() {
        return this.templateWidth;
    }

    public final void onDestroy() throws InterruptedException {
        this.photoBytes = null;
        this.photoRGBABytes = null;
        this.templateBytes = null;
        this.mViewPortScale = 1.0f;
        this.mViewPortX = 0;
        this.mViewPortY = 0;
        this.hasPhotoDraw = false;
        this.isNeedPhotoDraw = false;
        this.hasTemplateDraw = false;
        this.posterRenderCallback = null;
        int i10 = this.photoTextureId;
        if (i10 != 0) {
            FUGLUtils.deleteTextures(new int[]{i10});
            this.photoTextureId = 0;
        }
        int i11 = this.mergeTexId;
        if (i11 != 0) {
            FUGLUtils.deleteTextures(new int[]{i11});
            this.mergeTexId = 0;
        }
        getMFUAIKit().setFaceProcessorDetectMode(FUFaceProcessorDetectModeEnum.VIDEO);
        FURenderBridge.INSTANCE.getInstance$lib_core_release().getMPosterController$lib_core_release().release$lib_core_release();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void renderPoster(Bitmap photoBitmap, int photoTexId, String templatePath, double intensity) {
        l.f(photoBitmap, "photoBitmap");
        l.f(templatePath, "templatePath");
        this.templatePath = templatePath;
        this.warpIntensity = intensity;
        loadPhotoData(photoBitmap, photoTexId);
        if (this.hasPhotoDraw) {
            loadTemplateData(templatePath, intensity);
            if (this.hasTemplateDraw) {
                doMerge();
            }
        }
    }

    public final void setPhotoHeight(int i10) {
        this.photoHeight = i10;
    }

    public final void setPhotoWidth(int i10) {
        this.photoWidth = i10;
    }

    public final void setTemplateHeight(int i10) {
        this.templateHeight = i10;
    }

    public final void setTemplateWidth(int i10) {
        this.templateWidth = i10;
    }

    public final void updateTemplate(String templatePath, double intensity) {
        l.f(templatePath, "templatePath");
        if (!this.hasPhotoDraw) {
            FULogger.e(TAG, "please renderPoster first");
            return;
        }
        this.hasTemplateDraw = false;
        loadTemplateData(templatePath, intensity);
        if (this.hasTemplateDraw) {
            doMerge();
        }
    }

    private final void loadPhotoData(Bitmap photoBitmap, int photoTexId) {
        try {
            this.photoTextureId = photoTexId;
            this.photoWidth = photoBitmap.getWidth();
            int height = photoBitmap.getHeight();
            this.photoHeight = height;
            scale(this.photoWidth, height);
            this.photoRGBABytes = FUMediaUtils.readRgbaByteFromBitmap(photoBitmap);
            this.photoBytes = FUMediaUtils.INSTANCE.readNV21FromBitmap(photoBitmap, this.photoWidth, this.photoHeight, false);
            int iTrackFace = 0;
            for (int i10 = 0; i10 < 50; i10++) {
                getMFURenderKit().clearCameraCache();
                FUAIKit mFUAIKit = getMFUAIKit();
                byte[] bArr = this.photoBytes;
                l.c(bArr);
                iTrackFace = mFUAIKit.trackFace(bArr, FUInputBufferEnum.FU_FORMAT_NV21_BUFFER, this.photoWidth, this.photoHeight, 0);
                if (iTrackFace > 0) {
                    break;
                }
            }
            if (iTrackFace == 0) {
                OnPosterRenderCallback onPosterRenderCallback = this.posterRenderCallback;
                if (onPosterRenderCallback != null) {
                    OnPosterRenderCallback.DefaultImpls.onPhotoLoaded$default(onPosterRenderCallback, 0, null, 2, null);
                }
                this.isNeedPhotoDraw = false;
                return;
            }
            if (iTrackFace != 1) {
                this.isNeedPhotoDraw = true;
                OnPosterRenderCallback onPosterRenderCallback2 = this.posterRenderCallback;
                if (onPosterRenderCallback2 != null) {
                    onPosterRenderCallback2.onPhotoLoaded(iTrackFace, getPhotoMaskData(iTrackFace));
                    return;
                }
                return;
            }
            if (getMPosterController().checkRotation()) {
                OnPosterRenderCallback onPosterRenderCallback3 = this.posterRenderCallback;
                if (onPosterRenderCallback3 != null) {
                    OnPosterRenderCallback.DefaultImpls.onPhotoLoaded$default(onPosterRenderCallback3, -1, null, 2, null);
                }
                this.isNeedPhotoDraw = false;
                return;
            }
            float[] fArr = new float[150];
            getMPosterController().getLandmarksData(0, fArr);
            PosterController mPosterController = getMPosterController();
            Poster poster = this.mPoster;
            if (poster != null) {
                long mModelId = poster.getMModelId();
                int i11 = this.photoWidth;
                int i12 = this.photoHeight;
                byte[] bArr2 = this.photoRGBABytes;
                l.c(bArr2);
                mPosterController.loadPosterPhoto(mModelId, i11, i12, bArr2, fArr);
                this.hasPhotoDraw = true;
                return;
            }
            l.n("mPoster");
            throw null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void renderPoster(String photoPath, String templatePath, double intensity) {
        l.f(photoPath, "photoPath");
        l.f(templatePath, "templatePath");
        this.templatePath = templatePath;
        this.warpIntensity = intensity;
        loadPhotoData(photoPath);
        if (this.hasPhotoDraw) {
            loadTemplateData(templatePath, intensity);
            if (this.hasTemplateDraw) {
                doMerge();
            }
        }
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:11) call: com.faceunity.core.faceunity.FUPosterKit.<init>():void type: THIS */
    public /* synthetic */ FUPosterKit(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
