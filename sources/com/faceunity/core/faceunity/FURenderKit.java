package com.faceunity.core.faceunity;

import We.f;
import We.s;
import com.faceunity.core.controller.BaseSingleController;
import com.faceunity.core.controller.bgSegGreen.BgSegGreenController;
import com.faceunity.core.controller.makeup.MakeupController;
import com.faceunity.core.entity.FURenderInputData;
import com.faceunity.core.entity.FURenderOutputData;
import com.faceunity.core.model.action.ActionRecognition;
import com.faceunity.core.model.animationFilter.AnimationFilter;
import com.faceunity.core.model.antialiasing.Antialiasing;
import com.faceunity.core.model.bgSegGreen.BgSegGreen;
import com.faceunity.core.model.bodyBeauty.BodyBeauty;
import com.faceunity.core.model.facebeauty.FaceBeauty;
import com.faceunity.core.model.hairBeauty.HairBeauty;
import com.faceunity.core.model.littleMakeup.LightMakeup;
import com.faceunity.core.model.makeup.SimpleMakeup;
import com.faceunity.core.model.musicFilter.MusicFilter;
import com.faceunity.core.model.prop.PropContainer;
import com.faceunity.core.support.FURenderBridge;
import com.faceunity.core.support.FUSDKController;
import com.xiaomi.onetrack.g.a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u008e\u00012\u00020\u0001:\u0002\u008e\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u0003J\r\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\u0003J\u0019\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0003J\r\u0010\u0018\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0003J\r\u0010\u0019\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u0003J\r\u0010\u001a\u001a\u00020\t¢\u0006\u0004\b\u001a\u0010\u0003J\u0015\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u0010¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\"\u0010!J\u001d\u0010%\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u0013¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020\t2\u0006\u0010'\u001a\u00020\u0013¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b*\u0010\u0012J\u0015\u0010,\u001a\u00020\t2\u0006\u0010+\u001a\u00020\u0010¢\u0006\u0004\b,\u0010\u001dJ\u0015\u0010.\u001a\u00020\t2\u0006\u0010-\u001a\u00020\u0013¢\u0006\u0004\b.\u0010)J\u000f\u0010/\u001a\u00020\tH\u0002¢\u0006\u0004\b/\u0010\u0003R\u001b\u00105\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R.\u00108\u001a\u0004\u0018\u0001062\b\u00107\u001a\u0004\u0018\u0001068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R.\u0010?\u001a\u0004\u0018\u00010>2\b\u00107\u001a\u0004\u0018\u00010>8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR.\u0010F\u001a\u0004\u0018\u00010E2\b\u00107\u001a\u0004\u0018\u00010E8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR.\u0010M\u001a\u0004\u0018\u00010L2\b\u00107\u001a\u0004\u0018\u00010L8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR.\u0010T\u001a\u0004\u0018\u00010S2\b\u00107\u001a\u0004\u0018\u00010S8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR.\u0010[\u001a\u0004\u0018\u00010Z2\b\u00107\u001a\u0004\u0018\u00010Z8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R.\u0010b\u001a\u0004\u0018\u00010a2\b\u00107\u001a\u0004\u0018\u00010a8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR.\u0010i\u001a\u0004\u0018\u00010h2\b\u00107\u001a\u0004\u0018\u00010h8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR.\u0010p\u001a\u0004\u0018\u00010o2\b\u00107\u001a\u0004\u0018\u00010o8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR.\u0010w\u001a\u0004\u0018\u00010v2\b\u00107\u001a\u0004\u0018\u00010v8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R\u001d\u0010\u0081\u0001\u001a\u00020}8FX\u0086\u0084\u0002¢\u0006\r\n\u0004\b~\u00102\u001a\u0005\b\u007f\u0010\u0080\u0001R'\u0010\u0087\u0001\u001a\u00030\u0082\u00018FX\u0087\u0084\u0002¢\u0006\u0016\n\u0005\b\u0083\u0001\u00102\u0012\u0005\b\u0086\u0001\u0010\u0003\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R'\u0010\u008d\u0001\u001a\u00030\u0088\u00018FX\u0087\u0084\u0002¢\u0006\u0016\n\u0005\b\u0089\u0001\u00102\u0012\u0005\b\u008c\u0001\u0010\u0003\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001¨\u0006\u008f\u0001"}, d2 = {"Lcom/faceunity/core/faceunity/FURenderKit;", "", "<init>", "()V", "Lcom/faceunity/core/entity/FURenderInputData;", "input", "Lcom/faceunity/core/entity/FURenderOutputData;", "renderWithInput", "(Lcom/faceunity/core/entity/FURenderInputData;)Lcom/faceunity/core/entity/FURenderOutputData;", "LWe/s;", "release", "releaseSafe", "", "threadId", "bindGLThread", "(J)V", "", "getVersion", "()Ljava/lang/String;", "", a.d, "getModuleCode", "(I)I", "clearCameraCache", "clearCacheResource", "createEGLContext", "releaseEGLContext", "libDir", "loadLibrary", "(Ljava/lang/String;)V", "", "enable", "setReadBackSync", "(Z)V", "setRttCacheState", "width", "height", "setOutputResolution", "(II)V", "samples", "setMultiSamples", "(I)V", "getSystemError", "tag", "recordMemoryUsage", com.xiaomi.onetrack.h.b.a.f20280h, "setInputCameraTextureCacheCount", "releaseModel", "Lcom/faceunity/core/support/FURenderBridge;", "mFURenderBridge$delegate", "LWe/f;", "getMFURenderBridge", "()Lcom/faceunity/core/support/FURenderBridge;", "mFURenderBridge", "Lcom/faceunity/core/model/facebeauty/FaceBeauty;", "value", "faceBeauty", "Lcom/faceunity/core/model/facebeauty/FaceBeauty;", "getFaceBeauty", "()Lcom/faceunity/core/model/facebeauty/FaceBeauty;", "setFaceBeauty", "(Lcom/faceunity/core/model/facebeauty/FaceBeauty;)V", "Lcom/faceunity/core/model/makeup/SimpleMakeup;", "makeup", "Lcom/faceunity/core/model/makeup/SimpleMakeup;", "getMakeup", "()Lcom/faceunity/core/model/makeup/SimpleMakeup;", "setMakeup", "(Lcom/faceunity/core/model/makeup/SimpleMakeup;)V", "Lcom/faceunity/core/model/animationFilter/AnimationFilter;", "animationFilter", "Lcom/faceunity/core/model/animationFilter/AnimationFilter;", "getAnimationFilter", "()Lcom/faceunity/core/model/animationFilter/AnimationFilter;", "setAnimationFilter", "(Lcom/faceunity/core/model/animationFilter/AnimationFilter;)V", "Lcom/faceunity/core/model/antialiasing/Antialiasing;", "antialiasing", "Lcom/faceunity/core/model/antialiasing/Antialiasing;", "getAntialiasing", "()Lcom/faceunity/core/model/antialiasing/Antialiasing;", "setAntialiasing", "(Lcom/faceunity/core/model/antialiasing/Antialiasing;)V", "Lcom/faceunity/core/model/bgSegGreen/BgSegGreen;", "bgSegGreen", "Lcom/faceunity/core/model/bgSegGreen/BgSegGreen;", "getBgSegGreen", "()Lcom/faceunity/core/model/bgSegGreen/BgSegGreen;", "setBgSegGreen", "(Lcom/faceunity/core/model/bgSegGreen/BgSegGreen;)V", "Lcom/faceunity/core/model/bodyBeauty/BodyBeauty;", "bodyBeauty", "Lcom/faceunity/core/model/bodyBeauty/BodyBeauty;", "getBodyBeauty", "()Lcom/faceunity/core/model/bodyBeauty/BodyBeauty;", "setBodyBeauty", "(Lcom/faceunity/core/model/bodyBeauty/BodyBeauty;)V", "Lcom/faceunity/core/model/hairBeauty/HairBeauty;", "hairBeauty", "Lcom/faceunity/core/model/hairBeauty/HairBeauty;", "getHairBeauty", "()Lcom/faceunity/core/model/hairBeauty/HairBeauty;", "setHairBeauty", "(Lcom/faceunity/core/model/hairBeauty/HairBeauty;)V", "Lcom/faceunity/core/model/littleMakeup/LightMakeup;", "lightMakeup", "Lcom/faceunity/core/model/littleMakeup/LightMakeup;", "getLightMakeup", "()Lcom/faceunity/core/model/littleMakeup/LightMakeup;", "setLightMakeup", "(Lcom/faceunity/core/model/littleMakeup/LightMakeup;)V", "Lcom/faceunity/core/model/musicFilter/MusicFilter;", "musicFilter", "Lcom/faceunity/core/model/musicFilter/MusicFilter;", "getMusicFilter", "()Lcom/faceunity/core/model/musicFilter/MusicFilter;", "setMusicFilter", "(Lcom/faceunity/core/model/musicFilter/MusicFilter;)V", "Lcom/faceunity/core/model/action/ActionRecognition;", "actionRecognition", "Lcom/faceunity/core/model/action/ActionRecognition;", "getActionRecognition", "()Lcom/faceunity/core/model/action/ActionRecognition;", "setActionRecognition", "(Lcom/faceunity/core/model/action/ActionRecognition;)V", "Lcom/faceunity/core/model/prop/PropContainer;", "propContainer$delegate", "getPropContainer", "()Lcom/faceunity/core/model/prop/PropContainer;", "propContainer", "Lcom/faceunity/core/faceunity/FUSceneKit;", "sceneManager$delegate", "getSceneManager", "()Lcom/faceunity/core/faceunity/FUSceneKit;", "getSceneManager$annotations", "sceneManager", "Lcom/faceunity/core/faceunity/FUAIKit;", "FUAIController$delegate", "getFUAIController", "()Lcom/faceunity/core/faceunity/FUAIKit;", "getFUAIController$annotations", "FUAIController", "Companion", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class FURenderKit {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile FURenderKit INSTANCE = null;
    public static final String TAG = "KIT_FURenderKit";

    /* JADX INFO: renamed from: FUAIController$delegate, reason: from kotlin metadata */
    private final f FUAIController;
    private ActionRecognition actionRecognition;
    private AnimationFilter animationFilter;
    private Antialiasing antialiasing;
    private BgSegGreen bgSegGreen;
    private BodyBeauty bodyBeauty;
    private FaceBeauty faceBeauty;
    private HairBeauty hairBeauty;
    private LightMakeup lightMakeup;

    /* JADX INFO: renamed from: mFURenderBridge$delegate, reason: from kotlin metadata */
    private final f mFURenderBridge;
    private SimpleMakeup makeup;
    private MusicFilter musicFilter;

    /* JADX INFO: renamed from: propContainer$delegate, reason: from kotlin metadata */
    private final f propContainer;

    /* JADX INFO: renamed from: sceneManager$delegate, reason: from kotlin metadata */
    private final f sceneManager;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/faceunity/core/faceunity/FURenderKit$Companion;", "", "()V", "INSTANCE", "Lcom/faceunity/core/faceunity/FURenderKit;", "TAG", "", "getInstance", "lib_core_release"}, k = 1, mv = {1, 4, 2})
    public static final class Companion {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private Companion() {
        }

        public final FURenderKit getInstance() {
            if (FURenderKit.INSTANCE == null) {
                synchronized (this) {
                    try {
                        if (FURenderKit.INSTANCE == null) {
                            FURenderKit.INSTANCE = new FURenderKit(null);
                        }
                        s sVar = s.f9920a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            FURenderKit fURenderKit = FURenderKit.INSTANCE;
            l.c(fURenderKit);
            return fURenderKit;
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:2) call: com.faceunity.core.faceunity.FURenderKit.Companion.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private FURenderKit() {
        this.mFURenderBridge = Ag.a.w(FURenderKit$mFURenderBridge$2.INSTANCE);
        this.propContainer = Ag.a.w(FURenderKit$propContainer$2.INSTANCE);
        this.sceneManager = Ag.a.w(FURenderKit$sceneManager$2.INSTANCE);
        this.FUAIController = Ag.a.w(FURenderKit$FUAIController$2.INSTANCE);
    }

    public static /* synthetic */ void bindGLThread$default(FURenderKit fURenderKit, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            Thread threadCurrentThread = Thread.currentThread();
            l.e(threadCurrentThread, "Thread.currentThread()");
            j10 = threadCurrentThread.getId();
        }
        fURenderKit.bindGLThread(j10);
    }

    public static /* synthetic */ void getFUAIController$annotations() {
    }

    public static final FURenderKit getInstance() {
        return INSTANCE.getInstance();
    }

    private final FURenderBridge getMFURenderBridge() {
        return (FURenderBridge) this.mFURenderBridge.getValue();
    }

    public static /* synthetic */ void getSceneManager$annotations() {
    }

    private final void releaseModel() throws InterruptedException {
        if (this.faceBeauty != null) {
            setFaceBeauty(null);
        }
        if (this.makeup != null) {
            setMakeup(null);
        }
        if (this.animationFilter != null) {
            setAnimationFilter(null);
        }
        if (this.antialiasing != null) {
            setAntialiasing(null);
        }
        if (this.bgSegGreen != null) {
            setBgSegGreen(null);
        }
        if (this.bodyBeauty != null) {
            setBodyBeauty(null);
        }
        if (this.hairBeauty != null) {
            setHairBeauty(null);
        }
        if (this.lightMakeup != null) {
            setLightMakeup(null);
        }
        if (this.musicFilter != null) {
            setMusicFilter(null);
        }
        if (this.actionRecognition != null) {
            setActionRecognition(null);
        }
        getPropContainer().release();
        getSceneManager().release();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void bindGLThread() {
        bindGLThread$default(this, 0L, 1, null);
    }

    public final void clearCacheResource() {
        FUSDKController.INSTANCE.clearCacheResource();
    }

    public final void clearCameraCache() {
        FUSDKController.INSTANCE.onCameraChange();
    }

    public final void createEGLContext() {
        FUSDKController.INSTANCE.createEGLContext();
    }

    public final ActionRecognition getActionRecognition() {
        return this.actionRecognition;
    }

    public final AnimationFilter getAnimationFilter() {
        return this.animationFilter;
    }

    public final Antialiasing getAntialiasing() {
        return this.antialiasing;
    }

    public final BgSegGreen getBgSegGreen() {
        return this.bgSegGreen;
    }

    public final BodyBeauty getBodyBeauty() {
        return this.bodyBeauty;
    }

    public final FUAIKit getFUAIController() {
        return (FUAIKit) this.FUAIController.getValue();
    }

    public final FaceBeauty getFaceBeauty() {
        return this.faceBeauty;
    }

    public final HairBeauty getHairBeauty() {
        return this.hairBeauty;
    }

    public final LightMakeup getLightMakeup() {
        return this.lightMakeup;
    }

    public final SimpleMakeup getMakeup() {
        return this.makeup;
    }

    public final int getModuleCode(int code) {
        return FUSDKController.INSTANCE.getModuleCode(code);
    }

    public final MusicFilter getMusicFilter() {
        return this.musicFilter;
    }

    public final PropContainer getPropContainer() {
        return (PropContainer) this.propContainer.getValue();
    }

    public final FUSceneKit getSceneManager() {
        return (FUSceneKit) this.sceneManager.getValue();
    }

    public final String getSystemError() {
        return FUSDKController.INSTANCE.callBackSystemError();
    }

    public final String getVersion() {
        return FUSDKController.INSTANCE.getVersion();
    }

    public final void loadLibrary(String libDir) {
        l.f(libDir, "libDir");
        FUSDKController.INSTANCE.loadLibrary(libDir);
    }

    public final void recordMemoryUsage(String tag) {
        l.f(tag, "tag");
        FUSDKController.INSTANCE.recordMemoryUsage(tag);
    }

    public final void release() {
        releaseModel();
        getMFURenderBridge().release(false);
    }

    public final void releaseEGLContext() {
        FUSDKController.INSTANCE.releaseEGLContext();
    }

    public final void releaseSafe() throws InterruptedException {
        releaseModel();
        getMFURenderBridge().release(true);
    }

    public final FURenderOutputData renderWithInput(FURenderInputData input) {
        l.f(input, "input");
        return getMFURenderBridge().renderWithInput(input);
    }

    public final void setActionRecognition(ActionRecognition actionRecognition) throws InterruptedException {
        if (l.a(this.actionRecognition, actionRecognition)) {
            return;
        }
        if (actionRecognition != null) {
            BaseSingleController mActionRecognitionController$lib_core_release = getMFURenderBridge().getMActionRecognitionController$lib_core_release();
            ActionRecognition actionRecognition2 = this.actionRecognition;
            mActionRecognitionController$lib_core_release.replaceModel(actionRecognition2 != null ? actionRecognition2.buildFUFeaturesData$lib_core_release() : null, actionRecognition.buildFUFeaturesData$lib_core_release());
        } else {
            getMFURenderBridge().getMActionRecognitionController$lib_core_release().release$lib_core_release();
        }
        this.actionRecognition = actionRecognition;
    }

    public final void setAnimationFilter(AnimationFilter animationFilter) throws InterruptedException {
        if (l.a(this.animationFilter, animationFilter)) {
            return;
        }
        if (animationFilter != null) {
            BaseSingleController mAnimationFilterController$lib_core_release = getMFURenderBridge().getMAnimationFilterController$lib_core_release();
            AnimationFilter animationFilter2 = this.animationFilter;
            mAnimationFilterController$lib_core_release.replaceModel(animationFilter2 != null ? animationFilter2.buildFUFeaturesData$lib_core_release() : null, animationFilter.buildFUFeaturesData$lib_core_release());
        } else {
            getMFURenderBridge().getMAnimationFilterController$lib_core_release().release$lib_core_release();
        }
        this.animationFilter = animationFilter;
    }

    public final void setAntialiasing(Antialiasing antialiasing) throws InterruptedException {
        if (l.a(this.antialiasing, antialiasing)) {
            return;
        }
        if (antialiasing != null) {
            BaseSingleController mAntialiasingController$lib_core_release = getMFURenderBridge().getMAntialiasingController$lib_core_release();
            Antialiasing antialiasing2 = this.antialiasing;
            mAntialiasingController$lib_core_release.replaceModel(antialiasing2 != null ? antialiasing2.buildFUFeaturesData$lib_core_release() : null, antialiasing.buildFUFeaturesData$lib_core_release());
        } else {
            getMFURenderBridge().getMAntialiasingController$lib_core_release().release$lib_core_release();
        }
        this.antialiasing = antialiasing;
    }

    public final void setBgSegGreen(BgSegGreen bgSegGreen) throws InterruptedException {
        if (l.a(this.bgSegGreen, bgSegGreen)) {
            return;
        }
        if (bgSegGreen != null) {
            BgSegGreenController mBgSegGreenController$lib_core_release = getMFURenderBridge().getMBgSegGreenController$lib_core_release();
            BgSegGreen bgSegGreen2 = this.bgSegGreen;
            mBgSegGreenController$lib_core_release.replaceModel(bgSegGreen2 != null ? bgSegGreen2.buildFUFeaturesData$lib_core_release() : null, bgSegGreen.buildFUFeaturesData$lib_core_release());
        } else {
            getMFURenderBridge().getMBgSegGreenController$lib_core_release().release$lib_core_release();
        }
        this.bgSegGreen = bgSegGreen;
    }

    public final void setBodyBeauty(BodyBeauty bodyBeauty) throws InterruptedException {
        if (l.a(this.bodyBeauty, bodyBeauty)) {
            return;
        }
        if (bodyBeauty != null) {
            BaseSingleController mBodyBeautyController$lib_core_release = getMFURenderBridge().getMBodyBeautyController$lib_core_release();
            BodyBeauty bodyBeauty2 = this.bodyBeauty;
            mBodyBeautyController$lib_core_release.replaceModel(bodyBeauty2 != null ? bodyBeauty2.buildFUFeaturesData$lib_core_release() : null, bodyBeauty.buildFUFeaturesData$lib_core_release());
        } else {
            getMFURenderBridge().getMBodyBeautyController$lib_core_release().release$lib_core_release();
        }
        this.bodyBeauty = bodyBeauty;
    }

    public final void setFaceBeauty(FaceBeauty faceBeauty) throws InterruptedException {
        if (l.a(this.faceBeauty, faceBeauty)) {
            return;
        }
        if (faceBeauty != null) {
            BaseSingleController mFaceBeautyController$lib_core_release = getMFURenderBridge().getMFaceBeautyController$lib_core_release();
            FaceBeauty faceBeauty2 = this.faceBeauty;
            mFaceBeautyController$lib_core_release.replaceModel(faceBeauty2 != null ? faceBeauty2.buildFUFeaturesData$lib_core_release() : null, faceBeauty.buildFUFeaturesData$lib_core_release());
        } else {
            getMFURenderBridge().getMFaceBeautyController$lib_core_release().release$lib_core_release();
        }
        this.faceBeauty = faceBeauty;
    }

    public final void setHairBeauty(HairBeauty hairBeauty) throws InterruptedException {
        if (l.a(this.hairBeauty, hairBeauty)) {
            return;
        }
        if (hairBeauty != null) {
            BaseSingleController mHairBeautyController$lib_core_release = getMFURenderBridge().getMHairBeautyController$lib_core_release();
            HairBeauty hairBeauty2 = this.hairBeauty;
            mHairBeautyController$lib_core_release.replaceModel(hairBeauty2 != null ? hairBeauty2.buildFUFeaturesData$lib_core_release() : null, hairBeauty.buildFUFeaturesData$lib_core_release());
        } else {
            getMFURenderBridge().getMHairBeautyController$lib_core_release().release$lib_core_release();
        }
        this.hairBeauty = hairBeauty;
    }

    public final void setInputCameraTextureCacheCount(int count) {
        FUSDKController.INSTANCE.setInputCameraTextureCacheCount(count);
    }

    public final void setLightMakeup(LightMakeup lightMakeup) throws InterruptedException {
        if (l.a(this.lightMakeup, lightMakeup)) {
            return;
        }
        if (lightMakeup != null) {
            BaseSingleController mLightMakeupController$lib_core_release = getMFURenderBridge().getMLightMakeupController$lib_core_release();
            LightMakeup lightMakeup2 = this.lightMakeup;
            mLightMakeupController$lib_core_release.replaceModel(lightMakeup2 != null ? lightMakeup2.buildFUFeaturesData$lib_core_release() : null, lightMakeup.buildFUFeaturesData$lib_core_release());
        } else {
            getMFURenderBridge().getMLightMakeupController$lib_core_release().release$lib_core_release();
        }
        this.lightMakeup = lightMakeup;
    }

    public final void setMakeup(SimpleMakeup simpleMakeup) throws InterruptedException {
        if (l.a(this.makeup, simpleMakeup)) {
            return;
        }
        if (simpleMakeup != null) {
            MakeupController mMakeupController$lib_core_release = getMFURenderBridge().getMMakeupController$lib_core_release();
            SimpleMakeup simpleMakeup2 = this.makeup;
            mMakeupController$lib_core_release.replaceModel(simpleMakeup2 != null ? simpleMakeup2.buildFUFeaturesData$lib_core_release() : null, simpleMakeup.buildFUFeaturesData$lib_core_release());
        } else {
            getMFURenderBridge().getMMakeupController$lib_core_release().release$lib_core_release();
        }
        this.makeup = simpleMakeup;
    }

    public final void setMultiSamples(int samples) {
        FUSDKController.INSTANCE.setMultiSamples(samples);
    }

    public final void setMusicFilter(MusicFilter musicFilter) throws InterruptedException {
        if (l.a(this.musicFilter, musicFilter)) {
            return;
        }
        if (musicFilter != null) {
            BaseSingleController mMusicFilterController$lib_core_release = getMFURenderBridge().getMMusicFilterController$lib_core_release();
            MusicFilter musicFilter2 = this.musicFilter;
            mMusicFilterController$lib_core_release.replaceModel(musicFilter2 != null ? musicFilter2.buildFUFeaturesData$lib_core_release() : null, musicFilter.buildFUFeaturesData$lib_core_release());
        } else {
            getMFURenderBridge().getMMusicFilterController$lib_core_release().release$lib_core_release();
        }
        this.musicFilter = musicFilter;
    }

    public final void setOutputResolution(int width, int height) {
        FUSDKController.INSTANCE.setOutputResolution(width, height);
    }

    public final void setReadBackSync(boolean enable) {
        FUSDKController.INSTANCE.setReadBackSync(enable);
    }

    public final void setRttCacheState(boolean enable) {
        FUSDKController.INSTANCE.setRttCacheState(enable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void bindGLThread(long threadId) {
        getMFURenderBridge().bindGLThread(threadId);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:6) call: com.faceunity.core.faceunity.FURenderKit.<init>():void type: THIS */
    public /* synthetic */ FURenderKit(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
