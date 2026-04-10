package com.faceunity.core.faceunity;

import We.s;
import com.faceunity.core.FURenderConstants;
import com.faceunity.core.enumeration.FUAIHumanMirrorTypeEnum;
import com.faceunity.core.enumeration.FUAIHumanRotTypeEnum;
import com.faceunity.core.enumeration.FUAITypeEnum;
import com.faceunity.core.enumeration.FUFaceProcessorDetectModeEnum;
import com.faceunity.core.enumeration.FUInputBufferEnum;
import com.faceunity.core.model.action.ActionRecognitionParam;
import com.faceunity.core.support.FUSDKController;
import com.faceunity.toolbox.file.FUFileUtils;
import com.faceunity.toolbox.utils.FULogger;
import com.faceunity.toolbox.utils.FUVerifyUtils;
import com.xiaomi.onetrack.api.al;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 v2\u00020\u0001:\u0001vB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0003J!\u0010\u0016\u001a\u00020\u000b2\u0012\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0014\"\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0010J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\"\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u0019¢\u0006\u0004\b\"\u0010#J5\u0010\"\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u00192\u0006\u0010$\u001a\u00020\u0019¢\u0006\u0004\b\"\u0010%J%\u0010*\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u00192\u0006\u0010'\u001a\u00020\t2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J%\u0010*\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u00192\u0006\u0010'\u001a\u00020\t2\u0006\u0010)\u001a\u00020,¢\u0006\u0004\b*\u0010-J%\u0010.\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u00192\u0006\u0010'\u001a\u00020\t2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b.\u0010+J%\u0010.\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u00192\u0006\u0010'\u001a\u00020\t2\u0006\u0010)\u001a\u00020,¢\u0006\u0004\b.\u0010-J\u0015\u00101\u001a\u00020\u000b2\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\u0015\u00104\u001a\u00020\u000b2\u0006\u00103\u001a\u00020/¢\u0006\u0004\b4\u00102J\u001d\u00107\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u00192\u0006\u00106\u001a\u00020(¢\u0006\u0004\b7\u00108J\u001d\u00109\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u00192\u0006\u00106\u001a\u00020(¢\u0006\u0004\b9\u00108J\u0015\u0010:\u001a\u00020/2\u0006\u00105\u001a\u00020\u0019¢\u0006\u0004\b:\u0010;J\u0015\u0010=\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020\u0006¢\u0006\u0004\b=\u0010>J\u0015\u0010?\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\u0019¢\u0006\u0004\b?\u0010@J\u0015\u0010C\u001a\u00020\u000b2\u0006\u0010B\u001a\u00020A¢\u0006\u0004\bC\u0010DJ\u0015\u0010E\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020\u0006¢\u0006\u0004\bE\u0010>J\u0015\u0010F\u001a\u00020\u00192\u0006\u00105\u001a\u00020\u0019¢\u0006\u0004\bF\u0010GJ\r\u0010H\u001a\u00020\u000b¢\u0006\u0004\bH\u0010\u0003J\r\u0010I\u001a\u00020\u0019¢\u0006\u0004\bI\u0010\u001bJ\u0015\u0010J\u001a\u00020\u00192\u0006\u00105\u001a\u00020\u0019¢\u0006\u0004\bJ\u0010GJ\u001d\u0010L\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u00192\u0006\u0010K\u001a\u00020(¢\u0006\u0004\bL\u00108J\u001d\u0010N\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u00192\u0006\u0010M\u001a\u00020(¢\u0006\u0004\bN\u00108J\u001d\u0010O\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u00192\u0006\u0010M\u001a\u00020(¢\u0006\u0004\bO\u00108J\u001d\u0010P\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u00192\u0006\u0010M\u001a\u00020(¢\u0006\u0004\bP\u00108J\u001d\u0010R\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u00192\u0006\u0010Q\u001a\u00020(¢\u0006\u0004\bR\u00108J\u0015\u0010S\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020\u0006¢\u0006\u0004\bS\u0010>J\u001d\u0010U\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u00192\u0006\u0010T\u001a\u00020(¢\u0006\u0004\bU\u00108J\u0015\u0010X\u001a\u00020\u000b2\u0006\u0010W\u001a\u00020V¢\u0006\u0004\bX\u0010YJ\u0015\u0010\\\u001a\u00020\u000b2\u0006\u0010[\u001a\u00020Z¢\u0006\u0004\b\\\u0010]J\r\u0010^\u001a\u00020/¢\u0006\u0004\b^\u0010_J\u001d\u0010`\u001a\u00020\u00192\u0006\u00105\u001a\u00020\u00192\u0006\u00106\u001a\u00020(¢\u0006\u0004\b`\u0010aJ\u0015\u0010b\u001a\u00020\u00192\u0006\u00105\u001a\u00020\u0019¢\u0006\u0004\bb\u0010GJ\u0015\u0010c\u001a\u00020/2\u0006\u00105\u001a\u00020\u0019¢\u0006\u0004\bc\u0010;J\u0015\u0010d\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020\u0006¢\u0006\u0004\bd\u0010>J\r\u0010e\u001a\u00020\u0019¢\u0006\u0004\be\u0010\u001bJ\u001d\u0010f\u001a\u00020\u00192\u0006\u00105\u001a\u00020\u00192\u0006\u0010K\u001a\u00020(¢\u0006\u0004\bf\u0010aJ\u0015\u0010g\u001a\u00020\u00192\u0006\u00105\u001a\u00020\u0019¢\u0006\u0004\bg\u0010GJ\u0015\u0010h\u001a\u00020/2\u0006\u00105\u001a\u00020\u0019¢\u0006\u0004\bh\u0010;J\u0017\u0010j\u001a\u00020\u000b2\u0006\u0010i\u001a\u00020\u0019H\u0002¢\u0006\u0004\bj\u0010@J\u0017\u0010l\u001a\u00020\u000b2\u0006\u0010k\u001a\u00020\u0019H\u0002¢\u0006\u0004\bl\u0010@R$\u0010o\u001a\u0012\u0012\u0004\u0012\u00020\u00040mj\b\u0012\u0004\u0012\u00020\u0004`n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR*\u0010i\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u00198\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010q\u001a\u0004\br\u0010\u001b\"\u0004\bs\u0010@R*\u0010k\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u00198\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bk\u0010q\u001a\u0004\bt\u0010\u001b\"\u0004\bu\u0010@¨\u0006w"}, d2 = {"Lcom/faceunity/core/faceunity/FUAIKit;", "", "<init>", "()V", "Lcom/faceunity/core/enumeration/FUAITypeEnum;", "aiType", "", "isAIProcessorLoaded", "(Lcom/faceunity/core/enumeration/FUAITypeEnum;)Z", "", al.f19770I, "LWe/s;", "loadAIProcessor", "(Ljava/lang/String;Lcom/faceunity/core/enumeration/FUAITypeEnum;)V", "preProcessAIModel", "initAISNPEFromPackage", "(Ljava/lang/String;)V", "releaseAIProcessor", "(Lcom/faceunity/core/enumeration/FUAITypeEnum;)V", "releaseAllAIProcessor", "", "aiTypes", "setTrackFaceAIType", "([Lcom/faceunity/core/enumeration/FUAITypeEnum;)V", "setAICacheDirectory", "", "isTracking", "()I", "", "imgBuffer", "Lcom/faceunity/core/enumeration/FUInputBufferEnum;", IjkMediaMeta.IJKM_KEY_FORMAT, "width", "height", "trackFace", "([BLcom/faceunity/core/enumeration/FUInputBufferEnum;II)I", ActionRecognitionParam.ROT_MODE, "([BLcom/faceunity/core/enumeration/FUInputBufferEnum;III)I", "faceId", "name", "", "value", "getFaceProcessorFaceInfo", "(ILjava/lang/String;[F)V", "", "(ILjava/lang/String;[I)V", "getFaceProcessorFaceInfoRotated", "", "ratio", "setFaceProcessorMinFaceRatio", "(F)V", "fov", "setFaceProcessorFov", "index", "mask", "getFaceProcessorResultHairMask", "(I[F)V", "getFaceProcessorResultHeadMask", "getFaceProcessorConfidenceScore", "(I)F", "enable", "setFaceProcessorDetectSmallFace", "(Z)V", "setFaceProcessorFaceLandmarkQuality", "(I)V", "Lcom/faceunity/core/enumeration/FUFaceProcessorDetectModeEnum;", "mode", "setFaceProcessorDetectMode", "(Lcom/faceunity/core/enumeration/FUFaceProcessorDetectModeEnum;)V", "setFaceProcessorUseCaptureEyeLookCam", "getFaceProcessorFaceOcclusionResult", "(I)I", "resetHumanProcessor", "getHumanProcessorNumResults", "getHumanProcessorResultTrackId", "rect", "getHumanProcessorResultRect", "joint2ds", "getHumanProcessorResultJoint2ds", "getHumanProcessorResultJoint3ds", "getHumanProcessorResultPofJoint2ds", "scores", "getHumanProcessorResultPofJoint2dScores", "setHumanProcessorEnableBVHOutput", "bvhMotionFrame", "getHumanProcessorResultBVHMotionFrameOutput", "Lcom/faceunity/core/enumeration/FUAIHumanRotTypeEnum;", "rotType", "setHumanProcessorBVHInPlaneRotation", "(Lcom/faceunity/core/enumeration/FUAIHumanRotTypeEnum;)V", "Lcom/faceunity/core/enumeration/FUAIHumanMirrorTypeEnum;", "mirrorType", "setHumanProcessorBVHInPlaneMirrorType", "(Lcom/faceunity/core/enumeration/FUAIHumanMirrorTypeEnum;)V", "getHumanProcessorFov", "()F", "getHumanProcessorResultHumanMask", "(I[F)I", "getHumanProcessorResultActionType", "getHumanProcessorResultActionScore", "setHumanProcessorEnableHandProcessor", "getHandProcessorNumResults", "getHandProcessorResultHandRect", "getHandProcessorResultGestureType", "getHandProcessorGetResultHandScore", "maxFaces", "setFaceProcessorMaxFaces", "maxHumans", "humanProcessorSetMaxHumans", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "hasLoadAIProcessorSet", "Ljava/util/HashSet;", "I", "getMaxFaces", "setMaxFaces", "getMaxHumans", "setMaxHumans", "Companion", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class FUAIKit {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile FUAIKit INSTANCE = null;
    public static final String TAG = "KIT_FUAIController";
    private final HashSet<FUAITypeEnum> hasLoadAIProcessorSet;
    private int maxFaces;
    private int maxHumans;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/faceunity/core/faceunity/FUAIKit$Companion;", "", "()V", "INSTANCE", "Lcom/faceunity/core/faceunity/FUAIKit;", "TAG", "", "getInstance", "lib_core_release"}, k = 1, mv = {1, 4, 2})
    public static final class Companion {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private Companion() {
        }

        public final FUAIKit getInstance() {
            if (FUAIKit.INSTANCE == null) {
                synchronized (this) {
                    try {
                        if (FUAIKit.INSTANCE == null) {
                            FUAIKit.INSTANCE = new FUAIKit(null);
                        }
                        s sVar = s.f9920a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            FUAIKit fUAIKit = FUAIKit.INSTANCE;
            l.c(fUAIKit);
            return fUAIKit;
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:2) call: com.faceunity.core.faceunity.FUAIKit.Companion.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 2})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[FUAITypeEnum.values().length];
            $EnumSwitchMapping$0 = iArr;
            FUAITypeEnum fUAITypeEnum = FUAITypeEnum.FUAITYPE_FACEPROCESSOR;
            iArr[fUAITypeEnum.ordinal()] = 1;
            FUAITypeEnum fUAITypeEnum2 = FUAITypeEnum.FUAITYPE_HUMAN_PROCESSOR;
            iArr[fUAITypeEnum2.ordinal()] = 2;
            int[] iArr2 = new int[FUAITypeEnum.values().length];
            $EnumSwitchMapping$1 = iArr2;
            iArr2[fUAITypeEnum.ordinal()] = 1;
            iArr2[fUAITypeEnum2.ordinal()] = 2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private FUAIKit() {
        this.hasLoadAIProcessorSet = new HashSet<>();
        this.maxFaces = 4;
        this.maxHumans = 1;
    }

    public static final FUAIKit getInstance() {
        return INSTANCE.getInstance();
    }

    private final void humanProcessorSetMaxHumans(int maxHumans) {
        FUSDKController.INSTANCE.humanProcessorSetMaxHumans(maxHumans);
    }

    private final void setFaceProcessorMaxFaces(int maxFaces) {
        FUSDKController.INSTANCE.setMaxFaces(maxFaces);
    }

    public final float getFaceProcessorConfidenceScore(int index) {
        return FUSDKController.INSTANCE.faceProcessorGetConfidenceScore$lib_core_release(index);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void getFaceProcessorFaceInfo(int faceId, String name, float[] value) {
        l.f(name, "name");
        l.f(value, "value");
        FUSDKController.INSTANCE.getFaceInfo(faceId, name, value);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void getFaceProcessorFaceInfoRotated(int faceId, String name, float[] value) {
        l.f(name, "name");
        l.f(value, "value");
        FUSDKController.INSTANCE.getFaceInfoRotated(faceId, name, value);
    }

    public final int getFaceProcessorFaceOcclusionResult(int index) {
        return FUSDKController.INSTANCE.faceProcessorGetResultFaceOcclusion$lib_core_release(index);
    }

    public final void getFaceProcessorResultHairMask(int index, float[] mask) {
        l.f(mask, "mask");
        FUSDKController.INSTANCE.faceProcessorGetResultHairMask(index, mask);
    }

    public final void getFaceProcessorResultHeadMask(int index, float[] mask) {
        l.f(mask, "mask");
        FUSDKController.INSTANCE.faceProcessorGetResultHeadMask(index, mask);
    }

    public final float getHandProcessorGetResultHandScore(int index) {
        return FUSDKController.INSTANCE.handDetectorGetResultHandScore(index);
    }

    public final int getHandProcessorNumResults() {
        return FUSDKController.INSTANCE.handDetectorGetResultNumHands();
    }

    public final int getHandProcessorResultGestureType(int index) {
        return FUSDKController.INSTANCE.handDetectorGetResultGestureType(index);
    }

    public final int getHandProcessorResultHandRect(int index, float[] rect) {
        l.f(rect, "rect");
        return FUSDKController.INSTANCE.handDetectorGetResultHandRect(index, rect);
    }

    public final float getHumanProcessorFov() {
        return FUSDKController.INSTANCE.humanProcessorGetFov();
    }

    public final int getHumanProcessorNumResults() {
        return FUSDKController.INSTANCE.humanProcessorGetNumResults();
    }

    public final float getHumanProcessorResultActionScore(int index) {
        return FUSDKController.INSTANCE.humanProcessorGetResultActionScore(index);
    }

    public final int getHumanProcessorResultActionType(int index) {
        return FUSDKController.INSTANCE.humanProcessorGetResultActionType(index);
    }

    public final void getHumanProcessorResultBVHMotionFrameOutput(int index, float[] bvhMotionFrame) {
        l.f(bvhMotionFrame, "bvhMotionFrame");
        FUSDKController.INSTANCE.humanProcessorGetResultBVHMotionFrameOutput(index, bvhMotionFrame);
    }

    public final int getHumanProcessorResultHumanMask(int index, float[] mask) {
        l.f(mask, "mask");
        return FUSDKController.INSTANCE.humanProcessorGetResultHumanMask(index, mask);
    }

    public final void getHumanProcessorResultJoint2ds(int index, float[] joint2ds) {
        l.f(joint2ds, "joint2ds");
        FUSDKController.INSTANCE.humanProcessorGetResultJoint2ds(index, joint2ds);
    }

    public final void getHumanProcessorResultJoint3ds(int index, float[] joint2ds) {
        l.f(joint2ds, "joint2ds");
        FUSDKController.INSTANCE.humanProcessorGetResultJoint3ds(index, joint2ds);
    }

    public final void getHumanProcessorResultPofJoint2dScores(int index, float[] scores) {
        l.f(scores, "scores");
        FUSDKController.INSTANCE.humanProcessorGetResultPofJoint2dScores(index, scores);
    }

    public final void getHumanProcessorResultPofJoint2ds(int index, float[] joint2ds) {
        l.f(joint2ds, "joint2ds");
        FUSDKController.INSTANCE.humanProcessorGetResultPofJoint2ds(index, joint2ds);
    }

    public final void getHumanProcessorResultRect(int index, float[] rect) {
        l.f(rect, "rect");
        FUSDKController.INSTANCE.humanProcessorGetResultRect(index, rect);
    }

    public final int getHumanProcessorResultTrackId(int index) {
        return FUSDKController.INSTANCE.humanProcessorGetResultTrackId(index);
    }

    public final int getMaxFaces() {
        return this.maxFaces;
    }

    public final int getMaxHumans() {
        return this.maxHumans;
    }

    public final void initAISNPEFromPackage(String path) throws Throwable {
        l.f(path, "path");
        if (FUVerifyUtils.isBlank(path)) {
            FULogger.e(TAG, "initAISNPEFromPackage failed    bundle path isBlank");
            return;
        }
        byte[] byteArrayByPath = FUFileUtils.readByteArrayByPath(FURenderConstants.getApplication(), path);
        if (byteArrayByPath == null) {
            FULogger.e(TAG, "initAISNPEFromPackage failed  file not found: ".concat(path));
            return;
        }
        boolean zInitAISNPEFromPackage = FUSDKController.INSTANCE.initAISNPEFromPackage(byteArrayByPath, path);
        if (zInitAISNPEFromPackage) {
            return;
        }
        FULogger.e(TAG, "initAISNPEFromPackage failed  initAISNPEFromPackage return: " + zInitAISNPEFromPackage);
    }

    public final boolean isAIProcessorLoaded(FUAITypeEnum aiType) {
        l.f(aiType, "aiType");
        return FUSDKController.INSTANCE.isAIModelLoaded(aiType.getType());
    }

    public final int isTracking() {
        return FUSDKController.INSTANCE.isTracking();
    }

    public final void loadAIProcessor(String path, FUAITypeEnum aiType) throws Throwable {
        l.f(path, "path");
        l.f(aiType, "aiType");
        if (isAIProcessorLoaded(aiType)) {
            int i10 = WhenMappings.$EnumSwitchMapping$0[aiType.ordinal()];
            if (i10 == 1) {
                setFaceProcessorMaxFaces(this.maxFaces);
                return;
            } else {
                if (i10 != 2) {
                    return;
                }
                humanProcessorSetMaxHumans(this.maxHumans);
                return;
            }
        }
        if (FUVerifyUtils.isBlank(path)) {
            FULogger.e(TAG, "loadAIProcessor failed   type=" + aiType.getType() + "  bundle path isBlank");
            return;
        }
        byte[] byteArrayByPath = FUFileUtils.readByteArrayByPath(FURenderConstants.getApplication(), path);
        if (byteArrayByPath == null) {
            FULogger.e(TAG, "loadAIProcessor failed  file not found: ".concat(path));
            return;
        }
        if (aiType == FUAITypeEnum.FUAITYPE_TONGUETRACKING) {
            boolean zLoadTongueModel = FUSDKController.INSTANCE.loadTongueModel(byteArrayByPath, path);
            if (zLoadTongueModel) {
                this.hasLoadAIProcessorSet.add(aiType);
                return;
            }
            FULogger.e(TAG, "loadAIProcessor failed  loadTongueModel return: " + zLoadTongueModel);
            return;
        }
        if (FUSDKController.INSTANCE.loadAIModelFromPackage(byteArrayByPath, aiType.getType(), path)) {
            int i11 = WhenMappings.$EnumSwitchMapping$1[aiType.ordinal()];
            if (i11 == 1) {
                setFaceProcessorMaxFaces(this.maxFaces);
            } else if (i11 == 2) {
                humanProcessorSetMaxHumans(this.maxHumans);
            }
            this.hasLoadAIProcessorSet.add(aiType);
        }
    }

    public final void preProcessAIModel(String path, FUAITypeEnum aiType) throws Throwable {
        l.f(path, "path");
        l.f(aiType, "aiType");
        if (FUVerifyUtils.isBlank(path)) {
            FULogger.e(TAG, "preProcessAIModelFromPackage failed   type=" + aiType.getType() + "  bundle path isBlank");
            return;
        }
        byte[] byteArrayByPath = FUFileUtils.readByteArrayByPath(FURenderConstants.getApplication(), path);
        if (byteArrayByPath == null) {
            FULogger.e(TAG, "preProcessAIModelFromPackage failed  file not found: ".concat(path));
            return;
        }
        boolean zPreProcessAIModelFromPackage = FUSDKController.INSTANCE.preProcessAIModelFromPackage(byteArrayByPath, aiType.getType(), path);
        if (zPreProcessAIModelFromPackage) {
            return;
        }
        FULogger.e(TAG, "preProcessAIModelFromPackage failed  preProcessAIModelFromPackage return: " + zPreProcessAIModelFromPackage);
    }

    public final void releaseAIProcessor(FUAITypeEnum aiType) {
        l.f(aiType, "aiType");
        FUSDKController.INSTANCE.releaseAIModel(aiType.getType());
        this.hasLoadAIProcessorSet.remove(aiType);
    }

    public final void releaseAllAIProcessor() {
        Iterator it = new HashSet(this.hasLoadAIProcessorSet).iterator();
        while (it.hasNext()) {
            FUSDKController.INSTANCE.releaseAIModel(((FUAITypeEnum) it.next()).getType());
        }
        this.hasLoadAIProcessorSet.clear();
    }

    public final void resetHumanProcessor() {
        FUSDKController.INSTANCE.humanProcessorReset();
    }

    public final void setAICacheDirectory(String path) {
        l.f(path, "path");
        FUSDKController.INSTANCE.setAICacheDirectory(path);
    }

    public final void setFaceProcessorDetectMode(FUFaceProcessorDetectModeEnum mode) {
        l.f(mode, "mode");
        FUSDKController.INSTANCE.setFaceProcessorDetectMode(mode.getType());
    }

    public final void setFaceProcessorDetectSmallFace(boolean enable) {
        FUSDKController.INSTANCE.faceProcessorSetDetectSmallFace$lib_core_release(enable);
    }

    public final void setFaceProcessorFaceLandmarkQuality(int ratio) {
        FUSDKController.INSTANCE.faceProcessorSetFaceLandmarkQuality$lib_core_release(ratio);
    }

    public final void setFaceProcessorFov(float fov) {
        FUSDKController.INSTANCE.setFaceProcessorFov(fov);
    }

    public final void setFaceProcessorMinFaceRatio(float ratio) {
        FUSDKController.INSTANCE.faceProcessorSetMinFaceRatio(ratio);
    }

    public final void setFaceProcessorUseCaptureEyeLookCam(boolean enable) {
        FUSDKController.INSTANCE.faceProcessorSetUseCaptureEyeLookCam$lib_core_release(enable);
    }

    public final void setHumanProcessorBVHInPlaneMirrorType(FUAIHumanMirrorTypeEnum mirrorType) {
        l.f(mirrorType, "mirrorType");
        FUSDKController.INSTANCE.humanProcessorSetBVHInPlaneMirrorType(mirrorType.getType());
    }

    public final void setHumanProcessorBVHInPlaneRotation(FUAIHumanRotTypeEnum rotType) {
        l.f(rotType, "rotType");
        FUSDKController.INSTANCE.humanProcessorSetBVHInPlaneRotation(rotType.getType());
    }

    public final void setHumanProcessorEnableBVHOutput(boolean enable) {
        FUSDKController.INSTANCE.humanProcessorSetEnableBVHOutput(enable);
    }

    public final void setHumanProcessorEnableHandProcessor(boolean enable) {
        FUSDKController.INSTANCE.humanProcessorSetEnableHandProcessor(enable);
    }

    public final void setMaxFaces(int i10) {
        if (i10 != this.maxFaces) {
            this.maxFaces = i10;
        }
        setFaceProcessorMaxFaces(i10);
    }

    public final void setMaxHumans(int i10) {
        if (i10 != this.maxHumans) {
            this.maxHumans = i10;
        }
        humanProcessorSetMaxHumans(i10);
    }

    public final void setTrackFaceAIType(FUAITypeEnum... aiTypes) {
        l.f(aiTypes, "aiTypes");
        int type = 0;
        for (FUAITypeEnum fUAITypeEnum : aiTypes) {
            type |= fUAITypeEnum.getType();
        }
        if (type != 0) {
            FUSDKController.INSTANCE.setTrackFaceAIType(type);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int trackFace(byte[] imgBuffer, FUInputBufferEnum format, int width, int height) {
        l.f(imgBuffer, "imgBuffer");
        l.f(format, "format");
        return trackFace(imgBuffer, format, width, height, -1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void getFaceProcessorFaceInfo(int faceId, String name, int[] value) {
        l.f(name, "name");
        l.f(value, "value");
        FUSDKController.INSTANCE.getFaceInfo(faceId, name, value);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void getFaceProcessorFaceInfoRotated(int faceId, String name, int[] value) {
        l.f(name, "name");
        l.f(value, "value");
        FUSDKController.INSTANCE.getFaceInfoRotated(faceId, name, value);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final int trackFace(byte[] imgBuffer, FUInputBufferEnum format, int width, int height, int rotMode) {
        l.f(imgBuffer, "imgBuffer");
        l.f(format, "format");
        if (width <= 0 || height <= 0) {
            return 0;
        }
        FUSDKController fUSDKController = FUSDKController.INSTANCE;
        int currentRotationMode = fUSDKController.getCurrentRotationMode();
        if (rotMode >= 0 && rotMode != currentRotationMode) {
            fUSDKController.setDefaultRotationMode(rotMode);
        }
        fUSDKController.trackFace(imgBuffer, format.getType(), width, height);
        int iIsTracking = fUSDKController.isTracking();
        if (rotMode >= 0 && rotMode != currentRotationMode) {
            fUSDKController.setDefaultRotationMode(currentRotationMode);
        }
        return iIsTracking;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:5) call: com.faceunity.core.faceunity.FUAIKit.<init>():void type: THIS */
    public /* synthetic */ FUAIKit(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
