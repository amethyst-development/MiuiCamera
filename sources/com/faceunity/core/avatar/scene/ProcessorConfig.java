package com.faceunity.core.avatar.scene;

import We.s;
import com.faceunity.core.avatar.base.BaseSceneAttribute;
import com.faceunity.toolbox.utils.FUDecimalUtils;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b4\u0018\u00002\u00020\u0001:\u0001]B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\f\u0010\u0006J!\u0010\r\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000bJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u0006J!\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u000bJ!\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u000bJ!\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u000bJ\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00122\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0018\u0010\u0006J!\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0019\u0010\u000bJ\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u001a\u0010\u0006J!\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001b\u0010\u000bJ)\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001f\u0010 J\u0011\u0010\"\u001a\u0004\u0018\u00010!H\u0007¢\u0006\u0004\b\"\u0010#J!\u0010%\u001a\u00020\t2\u0006\u0010$\u001a\u00020!2\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b%\u0010&J?\u0010.\u001a\u00020\t2.\u0010+\u001a*\u0012\u0004\u0012\u00020(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0)0'j\u0014\u0012\u0004\u0012\u00020(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0)`*H\u0000¢\u0006\u0004\b,\u0010-J\u0017\u00102\u001a\u00020\t2\u0006\u0010/\u001a\u00020\u0000H\u0000¢\u0006\u0004\b0\u00101R$\u00103\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u0010\u0006\"\u0004\b6\u00107R$\u00108\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b8\u00104\u001a\u0004\b9\u0010\u0006\"\u0004\b:\u00107R$\u0010;\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b;\u00104\u001a\u0004\b<\u0010\u0006\"\u0004\b=\u00107R$\u0010>\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b>\u00104\u001a\u0004\b?\u0010\u0006\"\u0004\b@\u00107R$\u0010A\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bA\u00104\u001a\u0004\bB\u0010\u0006\"\u0004\bC\u00107R$\u0010D\u001a\u0004\u0018\u00010\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010\u0014\"\u0004\bG\u0010HR$\u0010I\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bI\u00104\u001a\u0004\bJ\u0010\u0006\"\u0004\bK\u00107R$\u0010L\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bL\u00104\u001a\u0004\bM\u0010\u0006\"\u0004\bN\u00107R$\u0010O\u001a\u0004\u0018\u00010\u001c8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR$\u0010U\u001a\u0004\u0018\u00010\u001c8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bU\u0010P\u001a\u0004\bV\u0010R\"\u0004\bW\u0010TR$\u0010X\u001a\u0004\u0018\u00010!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010#\"\u0004\b[\u0010\\¨\u0006^"}, d2 = {"Lcom/faceunity/core/avatar/scene/ProcessorConfig;", "Lcom/faceunity/core/avatar/base/BaseSceneAttribute;", "<init>", "()V", "", "getEnableARModel", "()Ljava/lang/Boolean;", "enable", "needBackgroundThread", "LWe/s;", "setEnableARModel", "(ZZ)V", "getEnableHumanProcessor", "setEnableHumanProcessor", "getEnableFaceProcessor", "setEnableFaceProcessor", "setEnableFaceProcessorTransitionWhenLostFace", "setEnableFaceProcessorTransitionWhenDetectFace", "Lcom/faceunity/core/avatar/scene/ProcessorConfig$TrackScene;", "getTrackScene", "()Lcom/faceunity/core/avatar/scene/ProcessorConfig$TrackScene;", "trackScene", "setTrackScene", "(Lcom/faceunity/core/avatar/scene/ProcessorConfig$TrackScene;Z)V", "getEnableDynamicBone", "setEnableDynamicBone", "getEnableRiggingBVHInputProcessor", "setEnableRiggingBVHInputProcessor", "", "bvhHeaderBuffer", "retargetMappingBuffer", "setRiggingBVHInputProcessorConfig", "([B[BZ)V", "", "getRiggingBVHInputProcessorMotionFrame", "()[F", "motionFrameBuffer", "setRiggingBVHInputProcessorMotionFrame", "([FZ)V", "Ljava/util/LinkedHashMap;", "", "Lkotlin/Function0;", "Lkotlin/collections/LinkedHashMap;", "params", "loadParams$lib_core_release", "(Ljava/util/LinkedHashMap;)V", "loadParams", "processorConfig", "clone$lib_core_release", "(Lcom/faceunity/core/avatar/scene/ProcessorConfig;)V", "clone", "mEnableARModel", "Ljava/lang/Boolean;", "getMEnableARModel$lib_core_release", "setMEnableARModel$lib_core_release", "(Ljava/lang/Boolean;)V", "mEnableHumanProcessor", "getMEnableHumanProcessor$lib_core_release", "setMEnableHumanProcessor$lib_core_release", "mEnableFaceProcessor", "getMEnableFaceProcessor$lib_core_release", "setMEnableFaceProcessor$lib_core_release", "mEnableFaceProcessorTransitionWhenLostFace", "getMEnableFaceProcessorTransitionWhenLostFace$lib_core_release", "setMEnableFaceProcessorTransitionWhenLostFace$lib_core_release", "mEnableFaceProcessorTransitionWhenDetectFace", "getMEnableFaceProcessorTransitionWhenDetectFace$lib_core_release", "setMEnableFaceProcessorTransitionWhenDetectFace$lib_core_release", "mTrackScene", "Lcom/faceunity/core/avatar/scene/ProcessorConfig$TrackScene;", "getMTrackScene$lib_core_release", "setMTrackScene$lib_core_release", "(Lcom/faceunity/core/avatar/scene/ProcessorConfig$TrackScene;)V", "mEnableDynamicBone", "getMEnableDynamicBone$lib_core_release", "setMEnableDynamicBone$lib_core_release", "mEnableRiggingBVHInputProcessor", "getMEnableRiggingBVHInputProcessor$lib_core_release", "setMEnableRiggingBVHInputProcessor$lib_core_release", "mRetargetMappingBuffer", "[B", "getMRetargetMappingBuffer$lib_core_release", "()[B", "setMRetargetMappingBuffer$lib_core_release", "([B)V", "mBvhHeaderBuffer", "getMBvhHeaderBuffer$lib_core_release", "setMBvhHeaderBuffer$lib_core_release", "mMotionFrameBuffer", "[F", "getMMotionFrameBuffer$lib_core_release", "setMMotionFrameBuffer$lib_core_release", "([F)V", "TrackScene", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class ProcessorConfig extends BaseSceneAttribute {
    private byte[] mBvhHeaderBuffer;
    private Boolean mEnableARModel;
    private Boolean mEnableDynamicBone;
    private Boolean mEnableFaceProcessor;
    private Boolean mEnableFaceProcessorTransitionWhenDetectFace;
    private Boolean mEnableFaceProcessorTransitionWhenLostFace;
    private Boolean mEnableHumanProcessor;
    private Boolean mEnableRiggingBVHInputProcessor;
    private float[] mMotionFrameBuffer;
    private byte[] mRetargetMappingBuffer;
    private TrackScene mTrackScene;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/faceunity/core/avatar/scene/ProcessorConfig$TrackScene;", "", "(Ljava/lang/String;I)V", "SCENE_FULL", "SCENE_HALF", "lib_core_release"}, k = 1, mv = {1, 4, 2})
    public enum TrackScene {
        SCENE_FULL,
        SCENE_HALF
    }

    public static /* synthetic */ void setEnableARModel$default(ProcessorConfig processorConfig, boolean z4, boolean z7, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z7 = true;
        }
        processorConfig.setEnableARModel(z4, z7);
    }

    public static /* synthetic */ void setEnableDynamicBone$default(ProcessorConfig processorConfig, boolean z4, boolean z7, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z7 = true;
        }
        processorConfig.setEnableDynamicBone(z4, z7);
    }

    public static /* synthetic */ void setEnableFaceProcessor$default(ProcessorConfig processorConfig, boolean z4, boolean z7, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z7 = true;
        }
        processorConfig.setEnableFaceProcessor(z4, z7);
    }

    public static /* synthetic */ void setEnableFaceProcessorTransitionWhenDetectFace$default(ProcessorConfig processorConfig, boolean z4, boolean z7, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z7 = true;
        }
        processorConfig.setEnableFaceProcessorTransitionWhenDetectFace(z4, z7);
    }

    public static /* synthetic */ void setEnableFaceProcessorTransitionWhenLostFace$default(ProcessorConfig processorConfig, boolean z4, boolean z7, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z7 = true;
        }
        processorConfig.setEnableFaceProcessorTransitionWhenLostFace(z4, z7);
    }

    public static /* synthetic */ void setEnableHumanProcessor$default(ProcessorConfig processorConfig, boolean z4, boolean z7, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z7 = true;
        }
        processorConfig.setEnableHumanProcessor(z4, z7);
    }

    public static /* synthetic */ void setEnableRiggingBVHInputProcessor$default(ProcessorConfig processorConfig, boolean z4, boolean z7, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z7 = true;
        }
        processorConfig.setEnableRiggingBVHInputProcessor(z4, z7);
    }

    public static /* synthetic */ void setRiggingBVHInputProcessorConfig$default(ProcessorConfig processorConfig, byte[] bArr, byte[] bArr2, boolean z4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z4 = true;
        }
        processorConfig.setRiggingBVHInputProcessorConfig(bArr, bArr2, z4);
    }

    public static /* synthetic */ void setRiggingBVHInputProcessorMotionFrame$default(ProcessorConfig processorConfig, float[] fArr, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        processorConfig.setRiggingBVHInputProcessorMotionFrame(fArr, z4);
    }

    public static /* synthetic */ void setTrackScene$default(ProcessorConfig processorConfig, TrackScene trackScene, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        processorConfig.setTrackScene(trackScene, z4);
    }

    public final void clone$lib_core_release(ProcessorConfig processorConfig) {
        l.f(processorConfig, "processorConfig");
        this.mEnableARModel = processorConfig.mEnableARModel;
        this.mEnableHumanProcessor = processorConfig.mEnableHumanProcessor;
        this.mEnableFaceProcessor = processorConfig.mEnableFaceProcessor;
        this.mEnableFaceProcessorTransitionWhenLostFace = processorConfig.mEnableFaceProcessorTransitionWhenLostFace;
        this.mEnableFaceProcessorTransitionWhenDetectFace = processorConfig.mEnableFaceProcessorTransitionWhenDetectFace;
        this.mTrackScene = processorConfig.mTrackScene;
        this.mEnableDynamicBone = processorConfig.mEnableDynamicBone;
        this.mEnableRiggingBVHInputProcessor = processorConfig.mEnableDynamicBone;
        byte[] bArr = processorConfig.mBvhHeaderBuffer;
        this.mBvhHeaderBuffer = bArr != null ? FUDecimalUtils.copyArray(bArr) : null;
        byte[] bArr2 = processorConfig.mRetargetMappingBuffer;
        this.mRetargetMappingBuffer = bArr2 != null ? FUDecimalUtils.copyArray(bArr2) : null;
        float[] fArr = processorConfig.mMotionFrameBuffer;
        this.mMotionFrameBuffer = fArr != null ? FUDecimalUtils.copyArray(fArr) : null;
    }

    /* JADX INFO: renamed from: getEnableARModel, reason: from getter */
    public final Boolean getMEnableARModel() {
        return this.mEnableARModel;
    }

    /* JADX INFO: renamed from: getEnableDynamicBone, reason: from getter */
    public final Boolean getMEnableDynamicBone() {
        return this.mEnableDynamicBone;
    }

    /* JADX INFO: renamed from: getEnableFaceProcessor, reason: from getter */
    public final Boolean getMEnableFaceProcessor() {
        return this.mEnableFaceProcessor;
    }

    /* JADX INFO: renamed from: getEnableHumanProcessor, reason: from getter */
    public final Boolean getMEnableHumanProcessor() {
        return this.mEnableHumanProcessor;
    }

    /* JADX INFO: renamed from: getEnableRiggingBVHInputProcessor, reason: from getter */
    public final Boolean getMEnableRiggingBVHInputProcessor() {
        return this.mEnableRiggingBVHInputProcessor;
    }

    /* JADX INFO: renamed from: getMBvhHeaderBuffer$lib_core_release, reason: from getter */
    public final byte[] getMBvhHeaderBuffer() {
        return this.mBvhHeaderBuffer;
    }

    public final Boolean getMEnableARModel$lib_core_release() {
        return this.mEnableARModel;
    }

    public final Boolean getMEnableDynamicBone$lib_core_release() {
        return this.mEnableDynamicBone;
    }

    public final Boolean getMEnableFaceProcessor$lib_core_release() {
        return this.mEnableFaceProcessor;
    }

    /* JADX INFO: renamed from: getMEnableFaceProcessorTransitionWhenDetectFace$lib_core_release, reason: from getter */
    public final Boolean getMEnableFaceProcessorTransitionWhenDetectFace() {
        return this.mEnableFaceProcessorTransitionWhenDetectFace;
    }

    /* JADX INFO: renamed from: getMEnableFaceProcessorTransitionWhenLostFace$lib_core_release, reason: from getter */
    public final Boolean getMEnableFaceProcessorTransitionWhenLostFace() {
        return this.mEnableFaceProcessorTransitionWhenLostFace;
    }

    public final Boolean getMEnableHumanProcessor$lib_core_release() {
        return this.mEnableHumanProcessor;
    }

    public final Boolean getMEnableRiggingBVHInputProcessor$lib_core_release() {
        return this.mEnableRiggingBVHInputProcessor;
    }

    /* JADX INFO: renamed from: getMMotionFrameBuffer$lib_core_release, reason: from getter */
    public final float[] getMMotionFrameBuffer() {
        return this.mMotionFrameBuffer;
    }

    /* JADX INFO: renamed from: getMRetargetMappingBuffer$lib_core_release, reason: from getter */
    public final byte[] getMRetargetMappingBuffer() {
        return this.mRetargetMappingBuffer;
    }

    /* JADX INFO: renamed from: getMTrackScene$lib_core_release, reason: from getter */
    public final TrackScene getMTrackScene() {
        return this.mTrackScene;
    }

    public final float[] getRiggingBVHInputProcessorMotionFrame() {
        return this.mMotionFrameBuffer;
    }

    public final TrackScene getTrackScene() {
        return this.mTrackScene;
    }

    public final void loadParams$lib_core_release(LinkedHashMap<String, InterfaceC2906a<s>> params) {
        byte[] bArr;
        l.f(params, "params");
        Boolean bool = this.mEnableARModel;
        if (bool != null) {
            params.put(getMSceneId() + "_enableARMode", new ProcessorConfig$loadParams$$inlined$let$lambda$1(bool.booleanValue(), this, params));
        }
        Boolean bool2 = this.mEnableHumanProcessor;
        if (bool2 != null) {
            params.put(getMSceneId() + "_enableHumanProcessor", new ProcessorConfig$loadParams$$inlined$let$lambda$2(bool2.booleanValue(), this, params));
        }
        Boolean bool3 = this.mEnableFaceProcessor;
        if (bool3 != null) {
            params.put(getMSceneId() + "_enableFaceProcessor", new ProcessorConfig$loadParams$$inlined$let$lambda$3(bool3.booleanValue(), this, params));
        }
        Boolean bool4 = this.mEnableFaceProcessorTransitionWhenLostFace;
        if (bool4 != null) {
            params.put(getMSceneId() + "_enableFaceProcessorTransitionWhenLostFace", new ProcessorConfig$loadParams$$inlined$let$lambda$4(bool4.booleanValue(), this, params));
        }
        Boolean bool5 = this.mEnableFaceProcessorTransitionWhenDetectFace;
        if (bool5 != null) {
            params.put(getMSceneId() + "_enableFaceProcessorTransitionWhenDetectFace", new ProcessorConfig$loadParams$$inlined$let$lambda$5(bool5.booleanValue(), this, params));
        }
        TrackScene trackScene = this.mTrackScene;
        if (trackScene != null) {
            params.put(getMSceneId() + "_humanProcessorSet3DScene", new ProcessorConfig$loadParams$$inlined$let$lambda$6(trackScene, this, params));
        }
        Boolean bool6 = this.mEnableDynamicBone;
        if (bool6 != null) {
            params.put(getMSceneId() + "_enableDynamicBone", new ProcessorConfig$loadParams$$inlined$let$lambda$7(bool6.booleanValue(), this, params));
        }
        Boolean bool7 = this.mEnableRiggingBVHInputProcessor;
        if (bool7 != null) {
            params.put(getMSceneId() + "_enableRiggingBVHInputProcessor", new ProcessorConfig$loadParams$$inlined$let$lambda$8(bool7.booleanValue(), this, params));
        }
        byte[] bArr2 = this.mBvhHeaderBuffer;
        if (bArr2 != null && (bArr = this.mRetargetMappingBuffer) != null) {
            params.put(getMSceneId() + "_setRiggingBVHInputProcessorConfig", new ProcessorConfig$loadParams$$inlined$let$lambda$9(bArr, bArr2, this, params));
        }
        float[] fArr = this.mMotionFrameBuffer;
        if (fArr != null) {
            params.put(getMSceneId() + "_setRiggingBVHInputProcessorMotionFrame", new ProcessorConfig$loadParams$$inlined$let$lambda$10(fArr, this, params));
        }
        setHasLoaded$lib_core_release(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setEnableARModel(boolean z4) {
        setEnableARModel$default(this, z4, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setEnableDynamicBone(boolean z4) {
        setEnableDynamicBone$default(this, z4, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setEnableFaceProcessor(boolean z4) {
        setEnableFaceProcessor$default(this, z4, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setEnableFaceProcessorTransitionWhenDetectFace(boolean z4) {
        setEnableFaceProcessorTransitionWhenDetectFace$default(this, z4, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setEnableFaceProcessorTransitionWhenLostFace(boolean z4) {
        setEnableFaceProcessorTransitionWhenLostFace$default(this, z4, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setEnableHumanProcessor(boolean z4) {
        setEnableHumanProcessor$default(this, z4, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setEnableRiggingBVHInputProcessor(boolean z4) {
        setEnableRiggingBVHInputProcessor$default(this, z4, false, 2, null);
    }

    public final void setMBvhHeaderBuffer$lib_core_release(byte[] bArr) {
        this.mBvhHeaderBuffer = bArr;
    }

    public final void setMEnableARModel$lib_core_release(Boolean bool) {
        this.mEnableARModel = bool;
    }

    public final void setMEnableDynamicBone$lib_core_release(Boolean bool) {
        this.mEnableDynamicBone = bool;
    }

    public final void setMEnableFaceProcessor$lib_core_release(Boolean bool) {
        this.mEnableFaceProcessor = bool;
    }

    public final void setMEnableFaceProcessorTransitionWhenDetectFace$lib_core_release(Boolean bool) {
        this.mEnableFaceProcessorTransitionWhenDetectFace = bool;
    }

    public final void setMEnableFaceProcessorTransitionWhenLostFace$lib_core_release(Boolean bool) {
        this.mEnableFaceProcessorTransitionWhenLostFace = bool;
    }

    public final void setMEnableHumanProcessor$lib_core_release(Boolean bool) {
        this.mEnableHumanProcessor = bool;
    }

    public final void setMEnableRiggingBVHInputProcessor$lib_core_release(Boolean bool) {
        this.mEnableRiggingBVHInputProcessor = bool;
    }

    public final void setMMotionFrameBuffer$lib_core_release(float[] fArr) {
        this.mMotionFrameBuffer = fArr;
    }

    public final void setMRetargetMappingBuffer$lib_core_release(byte[] bArr) {
        this.mRetargetMappingBuffer = bArr;
    }

    public final void setMTrackScene$lib_core_release(TrackScene trackScene) {
        this.mTrackScene = trackScene;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setRiggingBVHInputProcessorConfig(byte[] bArr, byte[] bArr2) {
        setRiggingBVHInputProcessorConfig$default(this, bArr, bArr2, false, 4, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setRiggingBVHInputProcessorMotionFrame(float[] fArr) {
        setRiggingBVHInputProcessorMotionFrame$default(this, fArr, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setTrackScene(TrackScene trackScene) {
        setTrackScene$default(this, trackScene, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setEnableARModel(boolean enable, boolean needBackgroundThread) {
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().enableARMode(getMSceneId(), enable, needBackgroundThread);
        }
        this.mEnableARModel = Boolean.valueOf(enable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setEnableDynamicBone(boolean enable, boolean needBackgroundThread) {
        this.mEnableDynamicBone = Boolean.valueOf(enable);
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().enableDynamicBone(getMSceneId(), enable, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setEnableFaceProcessor(boolean enable, boolean needBackgroundThread) {
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().enableFaceProcessor(getMSceneId(), enable, needBackgroundThread);
        }
        this.mEnableFaceProcessor = Boolean.valueOf(enable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setEnableFaceProcessorTransitionWhenDetectFace(boolean enable, boolean needBackgroundThread) {
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().enableFaceProcessorTransitionWhenDetectFace(getMSceneId(), enable, needBackgroundThread);
        }
        this.mEnableFaceProcessorTransitionWhenDetectFace = Boolean.valueOf(enable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setEnableFaceProcessorTransitionWhenLostFace(boolean enable, boolean needBackgroundThread) {
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().enableFaceProcessorTransitionWhenLostFace(getMSceneId(), enable, needBackgroundThread);
        }
        this.mEnableFaceProcessorTransitionWhenLostFace = Boolean.valueOf(enable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setEnableHumanProcessor(boolean enable, boolean needBackgroundThread) {
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().enableHumanProcessor(getMSceneId(), enable, needBackgroundThread);
        }
        this.mEnableHumanProcessor = Boolean.valueOf(enable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setEnableRiggingBVHInputProcessor(boolean enable, boolean needBackgroundThread) {
        this.mEnableDynamicBone = Boolean.valueOf(enable);
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().enableRiggingBVHInputProcessor(getMSceneId(), enable, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setRiggingBVHInputProcessorConfig(byte[] bvhHeaderBuffer, byte[] retargetMappingBuffer, boolean needBackgroundThread) {
        l.f(bvhHeaderBuffer, "bvhHeaderBuffer");
        l.f(retargetMappingBuffer, "retargetMappingBuffer");
        this.mBvhHeaderBuffer = bvhHeaderBuffer;
        this.mRetargetMappingBuffer = retargetMappingBuffer;
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setRiggingBVHInputProcessorConfig(getMSceneId(), bvhHeaderBuffer, retargetMappingBuffer, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setRiggingBVHInputProcessorMotionFrame(float[] motionFrameBuffer, boolean needBackgroundThread) {
        l.f(motionFrameBuffer, "motionFrameBuffer");
        this.mMotionFrameBuffer = motionFrameBuffer;
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setRiggingBVHInputProcessorMotionFrame(getMSceneId(), motionFrameBuffer, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setTrackScene(TrackScene trackScene, boolean needBackgroundThread) {
        l.f(trackScene, "trackScene");
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().humanProcessorSet3DScene(getMSceneId(), trackScene == TrackScene.SCENE_FULL, needBackgroundThread);
        }
        this.mTrackScene = trackScene;
    }
}
