package com.faceunity.core.support;

import Ag.a;
import We.f;
import We.s;
import android.opengl.EGL14;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.faceunity.core.avatar.control.AvatarController;
import com.faceunity.core.bundle.FUBundleManager;
import com.faceunity.core.camera.FUCameraConstants;
import com.faceunity.core.camera.enumeration.FUCameraFacingEnum;
import com.faceunity.core.controller.BaseSingleController;
import com.faceunity.core.controller.bgSegGreen.BgSegGreenController;
import com.faceunity.core.controller.makeup.MakeupController;
import com.faceunity.core.controller.poster.PosterController;
import com.faceunity.core.controller.prop.PropController;
import com.faceunity.core.entity.FURenderInputData;
import com.faceunity.core.entity.FURenderOutputData;
import com.faceunity.core.enumeration.FUExternalInputEnum;
import com.faceunity.core.enumeration.FUInputBufferEnum;
import com.faceunity.core.enumeration.FUTransformMatrixEnum;
import com.faceunity.core.faceunity.FURenderKit;
import com.faceunity.toolbox.utils.FUDecimalUtils;
import com.faceunity.toolbox.utils.FULogger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010!\n\u0002\b\u0004\u0018\u0000 \u0097\u00012\u00020\u0001:\u0002\u0097\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0018\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ1\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00142\b\b\u0002\u0010\u0018\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001f\u0010\u001aJ'\u0010 \u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u0014H\u0002¢\u0006\u0004\b \u0010!J'\u0010\"\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\"\u0010!J\u001f\u0010#\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u0014H\u0002¢\u0006\u0004\b#\u0010\u001aJ\u001f\u0010$\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u0014H\u0002¢\u0006\u0004\b$\u0010\u001aJ'\u0010%\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u0014H\u0002¢\u0006\u0004\b%\u0010!J\u0019\u0010(\u001a\u00020\u00142\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0005H\u0002¢\u0006\u0004\b,\u0010\u0003J\u0017\u0010-\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0005H\u0002¢\u0006\u0004\b/\u0010\u0003J\u000f\u00100\u001a\u00020\u0005H\u0002¢\u0006\u0004\b0\u0010\u0003J\u000f\u00102\u001a\u000201H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0005H\u0002¢\u0006\u0004\b4\u0010\u0003R\u001b\u0010:\u001a\u0002058@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001b\u0010=\u001a\u0002058@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b;\u00107\u001a\u0004\b<\u00109R\u001b\u0010B\u001a\u00020>8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b?\u00107\u001a\u0004\b@\u0010AR\u001b\u0010E\u001a\u0002058@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bC\u00107\u001a\u0004\bD\u00109R\u001b\u0010H\u001a\u0002058@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bF\u00107\u001a\u0004\bG\u00109R\u001b\u0010M\u001a\u00020I8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bJ\u00107\u001a\u0004\bK\u0010LR\u001b\u0010P\u001a\u0002058@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bN\u00107\u001a\u0004\bO\u00109R\u001b\u0010S\u001a\u0002058@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bQ\u00107\u001a\u0004\bR\u00109R\u001b\u0010V\u001a\u0002058@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bT\u00107\u001a\u0004\bU\u00109R\u001b\u0010Y\u001a\u0002058@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bW\u00107\u001a\u0004\bX\u00109R\u001b\u0010^\u001a\u00020Z8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b[\u00107\u001a\u0004\b\\\u0010]R\u001b\u0010c\u001a\u00020_8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b`\u00107\u001a\u0004\ba\u0010bR\u001b\u0010h\u001a\u00020d8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\be\u00107\u001a\u0004\bf\u0010gR\u0014\u0010j\u001a\u00020i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u001b\u0010p\u001a\u00020l8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bm\u00107\u001a\u0004\bn\u0010oR\u001b\u0010u\u001a\u00020q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\br\u00107\u001a\u0004\bs\u0010tR\u0016\u0010v\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\"\u0010x\u001a\u0002018\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bx\u0010w\u001a\u0004\by\u00103\"\u0004\bz\u0010{R'\u0010}\u001a\u0004\u0018\u00010|8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0018\u0010\u0083\u0001\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010wR\u0018\u0010\u0084\u0001\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010wR,\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0085\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001b\u0010\u008c\u0001\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001b\u0010\u008e\u0001\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008d\u0001R\u001b\u0010\u008f\u0001\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u008d\u0001R\u0019\u0010\u0090\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0019\u0010\u0092\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R&\u0010\u0095\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0094\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001¨\u0006\u0098\u0001"}, d2 = {"Lcom/faceunity/core/support/FURenderBridge;", "", "<init>", "()V", "Lkotlin/Function0;", "LWe/s;", "unit", "doGLThreadAction$lib_core_release", "(Llf/a;)V", "doGLThreadAction", "", "threadId", "bindGLThread", "(J)V", "Lcom/faceunity/core/entity/FURenderInputData;", "input", "Lcom/faceunity/core/entity/FURenderOutputData;", "renderWithInput", "(Lcom/faceunity/core/entity/FURenderInputData;)Lcom/faceunity/core/entity/FURenderOutputData;", "renderWithPoster", "", "isSafe", "release", "(Z)V", "isPoster", "applyRenderWithInput", "(Lcom/faceunity/core/entity/FURenderInputData;Z)Lcom/faceunity/core/entity/FURenderOutputData;", "needSwapBuffer", "needSwapTexture", "renderDistribution", "(Lcom/faceunity/core/entity/FURenderInputData;ZZZ)Lcom/faceunity/core/entity/FURenderOutputData;", "drawFrameBeautify", "drawFrameYUV", "(Lcom/faceunity/core/entity/FURenderInputData;ZZ)Lcom/faceunity/core/entity/FURenderOutputData;", "drawFrameDualInput", "drawFrameForPoster", "drawFrameTexture", "drawFrameImg", "Lcom/faceunity/core/enumeration/FUTransformMatrixEnum;", "matrix", "verifyWidthAndHeight", "(Lcom/faceunity/core/enumeration/FUTransformMatrixEnum;)Z", "verifyRenderInputData", "(Lcom/faceunity/core/entity/FURenderInputData;)Z", "prepareGLEventQueue", "updateRenderEnvironment", "(Lcom/faceunity/core/entity/FURenderInputData;)V", "updateFlipMode", "updateRotationMode", "", "calculateRotationMode", "()I", "resetFrameCache", "Lcom/faceunity/core/controller/BaseSingleController;", "mActionRecognitionController$delegate", "LWe/f;", "getMActionRecognitionController$lib_core_release", "()Lcom/faceunity/core/controller/BaseSingleController;", "mActionRecognitionController", "mFaceBeautyController$delegate", "getMFaceBeautyController$lib_core_release", "mFaceBeautyController", "Lcom/faceunity/core/controller/makeup/MakeupController;", "mMakeupController$delegate", "getMMakeupController$lib_core_release", "()Lcom/faceunity/core/controller/makeup/MakeupController;", "mMakeupController", "mAnimationFilterController$delegate", "getMAnimationFilterController$lib_core_release", "mAnimationFilterController", "mAntialiasingController$delegate", "getMAntialiasingController$lib_core_release", "mAntialiasingController", "Lcom/faceunity/core/controller/bgSegGreen/BgSegGreenController;", "mBgSegGreenController$delegate", "getMBgSegGreenController$lib_core_release", "()Lcom/faceunity/core/controller/bgSegGreen/BgSegGreenController;", "mBgSegGreenController", "mBodyBeautyController$delegate", "getMBodyBeautyController$lib_core_release", "mBodyBeautyController", "mHairBeautyController$delegate", "getMHairBeautyController$lib_core_release", "mHairBeautyController", "mLightMakeupController$delegate", "getMLightMakeupController$lib_core_release", "mLightMakeupController", "mMusicFilterController$delegate", "getMMusicFilterController$lib_core_release", "mMusicFilterController", "Lcom/faceunity/core/controller/prop/PropController;", "mPropContainerController$delegate", "getMPropContainerController$lib_core_release", "()Lcom/faceunity/core/controller/prop/PropController;", "mPropContainerController", "Lcom/faceunity/core/controller/poster/PosterController;", "mPosterController$delegate", "getMPosterController$lib_core_release", "()Lcom/faceunity/core/controller/poster/PosterController;", "mPosterController", "Lcom/faceunity/core/avatar/control/AvatarController;", "mAvatarController$delegate", "getMAvatarController$lib_core_release", "()Lcom/faceunity/core/avatar/control/AvatarController;", "mAvatarController", "Ljava/util/concurrent/locks/ReentrantLock;", "mRenderLock", "Ljava/util/concurrent/locks/ReentrantLock;", "Lcom/faceunity/core/bundle/FUBundleManager;", "mFUBundleManager$delegate", "getMFUBundleManager", "()Lcom/faceunity/core/bundle/FUBundleManager;", "mFUBundleManager", "Lcom/faceunity/core/faceunity/FURenderKit;", "mFURenderKit$delegate", "getMFURenderKit", "()Lcom/faceunity/core/faceunity/FURenderKit;", "mFURenderKit", "mFrameId", "I", "mRotationMode", "getMRotationMode$lib_core_release", "setMRotationMode$lib_core_release", "(I)V", "Lcom/faceunity/core/camera/enumeration/FUCameraFacingEnum;", "mCameraFacing", "Lcom/faceunity/core/camera/enumeration/FUCameraFacingEnum;", "getMCameraFacing$lib_core_release", "()Lcom/faceunity/core/camera/enumeration/FUCameraFacingEnum;", "setMCameraFacing$lib_core_release", "(Lcom/faceunity/core/camera/enumeration/FUCameraFacingEnum;)V", "mInputOrientation", "mDeviceOrientation", "Lcom/faceunity/core/enumeration/FUExternalInputEnum;", "mExternalInputType", "Lcom/faceunity/core/enumeration/FUExternalInputEnum;", "getMExternalInputType$lib_core_release", "()Lcom/faceunity/core/enumeration/FUExternalInputEnum;", "setMExternalInputType$lib_core_release", "(Lcom/faceunity/core/enumeration/FUExternalInputEnum;)V", "mInputTextureMatrix", "Lcom/faceunity/core/enumeration/FUTransformMatrixEnum;", "mInputBufferMatrix", "mOutputMatrix", "mLastFrameTextureFlag", "Z", "mGLThreadId", "J", "", "mGLEventQueue", "Ljava/util/List;", "Companion", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class FURenderBridge {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile FURenderBridge INSTANCE = null;
    public static final String TAG = "KIT_FURenderBridge";

    /* JADX INFO: renamed from: mActionRecognitionController$delegate, reason: from kotlin metadata */
    private final f mActionRecognitionController;

    /* JADX INFO: renamed from: mAnimationFilterController$delegate, reason: from kotlin metadata */
    private final f mAnimationFilterController;

    /* JADX INFO: renamed from: mAntialiasingController$delegate, reason: from kotlin metadata */
    private final f mAntialiasingController;

    /* JADX INFO: renamed from: mAvatarController$delegate, reason: from kotlin metadata */
    private final f mAvatarController;

    /* JADX INFO: renamed from: mBgSegGreenController$delegate, reason: from kotlin metadata */
    private final f mBgSegGreenController;

    /* JADX INFO: renamed from: mBodyBeautyController$delegate, reason: from kotlin metadata */
    private final f mBodyBeautyController;
    private FUCameraFacingEnum mCameraFacing;
    private int mDeviceOrientation;
    private FUExternalInputEnum mExternalInputType;

    /* JADX INFO: renamed from: mFUBundleManager$delegate, reason: from kotlin metadata */
    private final f mFUBundleManager;

    /* JADX INFO: renamed from: mFURenderKit$delegate, reason: from kotlin metadata */
    private final f mFURenderKit;

    /* JADX INFO: renamed from: mFaceBeautyController$delegate, reason: from kotlin metadata */
    private final f mFaceBeautyController;
    private int mFrameId;
    private List<InterfaceC2906a<s>> mGLEventQueue;
    private long mGLThreadId;

    /* JADX INFO: renamed from: mHairBeautyController$delegate, reason: from kotlin metadata */
    private final f mHairBeautyController;
    private FUTransformMatrixEnum mInputBufferMatrix;
    private int mInputOrientation;
    private FUTransformMatrixEnum mInputTextureMatrix;
    private boolean mLastFrameTextureFlag;

    /* JADX INFO: renamed from: mLightMakeupController$delegate, reason: from kotlin metadata */
    private final f mLightMakeupController;

    /* JADX INFO: renamed from: mMakeupController$delegate, reason: from kotlin metadata */
    private final f mMakeupController;

    /* JADX INFO: renamed from: mMusicFilterController$delegate, reason: from kotlin metadata */
    private final f mMusicFilterController;
    private FUTransformMatrixEnum mOutputMatrix;

    /* JADX INFO: renamed from: mPosterController$delegate, reason: from kotlin metadata */
    private final f mPosterController;

    /* JADX INFO: renamed from: mPropContainerController$delegate, reason: from kotlin metadata */
    private final f mPropContainerController;
    private final ReentrantLock mRenderLock;
    private int mRotationMode;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\u0007\u001a\u00020\u0004H\u0001¢\u0006\u0002\b\bR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/faceunity/core/support/FURenderBridge$Companion;", "", "()V", "INSTANCE", "Lcom/faceunity/core/support/FURenderBridge;", "TAG", "", "getInstance", "getInstance$lib_core_release", "lib_core_release"}, k = 1, mv = {1, 4, 2})
    public static final class Companion {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private Companion() {
        }

        public final FURenderBridge getInstance$lib_core_release() {
            if (FURenderBridge.INSTANCE == null) {
                synchronized (this) {
                    try {
                        if (FURenderBridge.INSTANCE == null) {
                            FURenderBridge.INSTANCE = new FURenderBridge(null);
                        }
                        s sVar = s.f9920a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            FURenderBridge fURenderBridge = FURenderBridge.INSTANCE;
            l.c(fURenderBridge);
            return fURenderBridge;
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:2) call: com.faceunity.core.support.FURenderBridge.Companion.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 2})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FUExternalInputEnum.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[FUExternalInputEnum.EXTERNAL_INPUT_TYPE_IMAGE.ordinal()] = 1;
            iArr[FUExternalInputEnum.EXTERNAL_INPUT_TYPE_VIDEO.ordinal()] = 2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private FURenderBridge() {
        this.mActionRecognitionController = a.w(FURenderBridge$mActionRecognitionController$2.INSTANCE);
        this.mFaceBeautyController = a.w(FURenderBridge$mFaceBeautyController$2.INSTANCE);
        this.mMakeupController = a.w(FURenderBridge$mMakeupController$2.INSTANCE);
        this.mAnimationFilterController = a.w(FURenderBridge$mAnimationFilterController$2.INSTANCE);
        this.mAntialiasingController = a.w(FURenderBridge$mAntialiasingController$2.INSTANCE);
        this.mBgSegGreenController = a.w(FURenderBridge$mBgSegGreenController$2.INSTANCE);
        this.mBodyBeautyController = a.w(FURenderBridge$mBodyBeautyController$2.INSTANCE);
        this.mHairBeautyController = a.w(FURenderBridge$mHairBeautyController$2.INSTANCE);
        this.mLightMakeupController = a.w(FURenderBridge$mLightMakeupController$2.INSTANCE);
        this.mMusicFilterController = a.w(FURenderBridge$mMusicFilterController$2.INSTANCE);
        this.mPropContainerController = a.w(FURenderBridge$mPropContainerController$2.INSTANCE);
        this.mPosterController = a.w(FURenderBridge$mPosterController$2.INSTANCE);
        this.mAvatarController = a.w(FURenderBridge$mAvatarController$2.INSTANCE);
        this.mRenderLock = new ReentrantLock(true);
        this.mFUBundleManager = a.w(FURenderBridge$mFUBundleManager$2.INSTANCE);
        this.mFURenderKit = a.w(FURenderBridge$mFURenderKit$2.INSTANCE);
        this.mRotationMode = -1;
        this.mInputOrientation = -1;
        this.mDeviceOrientation = -1;
        this.mGLThreadId = -1L;
        List<InterfaceC2906a<s>> listSynchronizedList = Collections.synchronizedList(new ArrayList(16));
        l.e(listSynchronizedList, "Collections.synchronized…rrayList<() -> Unit>(16))");
        this.mGLEventQueue = listSynchronizedList;
    }

    private final FURenderOutputData applyRenderWithInput(FURenderInputData input, boolean isPoster) {
        prepareGLEventQueue();
        return renderDistribution(input, verifyWidthAndHeight(this.mInputBufferMatrix), verifyWidthAndHeight(this.mInputTextureMatrix), isPoster);
    }

    public static /* synthetic */ FURenderOutputData applyRenderWithInput$default(FURenderBridge fURenderBridge, FURenderInputData fURenderInputData, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = false;
        }
        return fURenderBridge.applyRenderWithInput(fURenderInputData, z4);
    }

    private final int calculateRotationMode() {
        FUExternalInputEnum fUExternalInputEnum = this.mExternalInputType;
        if (fUExternalInputEnum != null) {
            int i10 = WhenMappings.$EnumSwitchMapping$0[fUExternalInputEnum.ordinal()];
            if (i10 == 1) {
                return 0;
            }
            if (i10 == 2) {
                int i11 = this.mInputOrientation;
                if (i11 == 90) {
                    return 3;
                }
                if (i11 != 180) {
                    return i11 != 270 ? 0 : 1;
                }
                return 2;
            }
        }
        return this.mCameraFacing == FUCameraFacingEnum.CAMERA_FRONT ? (((this.mInputOrientation + this.mDeviceOrientation) + 90) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY) / 90 : (((this.mInputOrientation - this.mDeviceOrientation) + FUCameraConstants.FRONT_CAMERA_ORIENTATION) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY) / 90;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r9v5, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    private final FURenderOutputData drawFrameBeautify(FURenderInputData input, boolean needSwapTexture) {
        FUSDKController fUSDKController = FUSDKController.INSTANCE;
        int width = input.getWidth();
        int height = input.getHeight();
        int i10 = this.mFrameId;
        this.mFrameId = i10 + 1;
        int[] renderBindBundles$lib_core_release = getMFUBundleManager().getRenderBindBundles$lib_core_release();
        FURenderInputData.FUTexture texture = input.getTexture();
        l.c(texture);
        int type = texture.getInputTextureType().getType();
        FURenderInputData.FUTexture texture2 = input.getTexture();
        l.c(texture2);
        int iFuRenderBeautifyOnly = fUSDKController.fuRenderBeautifyOnly(width, height, i10, renderBindBundles$lib_core_release, type, texture2.getTexId());
        if (iFuRenderBeautifyOnly <= 0) {
            fUSDKController.callBackSystemError();
        }
        int width2 = needSwapTexture ? input.getWidth() : input.getHeight();
        return new FURenderOutputData(new FURenderOutputData.FUTexture(iFuRenderBeautifyOnly, needSwapTexture ? input.getHeight() : input.getWidth(), width2), null, 2, 0 == true ? 1 : 0);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r15v3, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    private final FURenderOutputData drawFrameDualInput(FURenderInputData input, boolean needSwapBuffer, boolean needSwapTexture) {
        byte[] bArr;
        int width = needSwapTexture ? input.getWidth() : input.getHeight();
        int height = needSwapTexture ? input.getHeight() : input.getWidth();
        int width2 = needSwapBuffer ? input.getWidth() : input.getHeight();
        int height2 = needSwapBuffer ? input.getHeight() : input.getWidth();
        FURenderOutputData.FUImageBuffer fUImageBuffer = null;
        Object[] objArr = 0;
        if (input.getRenderConfig().getIsNeedBufferReturn()) {
            FURenderInputData.FUImageBuffer imageBuffer = input.getImageBuffer();
            l.c(imageBuffer);
            bArr = new byte[imageBuffer.getBuffer().length];
        } else {
            bArr = null;
        }
        FUSDKController fUSDKController = FUSDKController.INSTANCE;
        int width3 = input.getWidth();
        int height3 = input.getHeight();
        int i10 = this.mFrameId;
        this.mFrameId = i10 + 1;
        int[] renderBindBundles$lib_core_release = getMFUBundleManager().getRenderBindBundles$lib_core_release();
        FURenderInputData.FUTexture texture = input.getTexture();
        l.c(texture);
        int texId = texture.getTexId();
        FURenderInputData.FUTexture texture2 = input.getTexture();
        l.c(texture2);
        int type = texture2.getInputTextureType().getType();
        FURenderInputData.FUImageBuffer imageBuffer2 = input.getImageBuffer();
        l.c(imageBuffer2);
        byte[] buffer = imageBuffer2.getBuffer();
        FURenderInputData.FUImageBuffer imageBuffer3 = input.getImageBuffer();
        l.c(imageBuffer3);
        int iFuRenderDualInput = fUSDKController.fuRenderDualInput(width3, height3, i10, renderBindBundles$lib_core_release, texId, type, buffer, imageBuffer3.getInputBufferType().getType(), height2, width2, bArr);
        if (iFuRenderDualInput <= 0) {
            fUSDKController.callBackSystemError();
        }
        if (input.getRenderConfig().getIsNeedBufferReturn()) {
            return new FURenderOutputData(new FURenderOutputData.FUTexture(iFuRenderDualInput, height, width), new FURenderOutputData.FUImageBuffer(height2, width2, bArr, null, null, 0, 0, 0, 248, null));
        }
        return new FURenderOutputData(new FURenderOutputData.FUTexture(iFuRenderDualInput, height, width), fUImageBuffer, 2, objArr == true ? 1 : 0);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r13v5, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    private final FURenderOutputData drawFrameForPoster(FURenderInputData input, boolean needSwapTexture) {
        int width = needSwapTexture ? input.getWidth() : input.getHeight();
        int height = needSwapTexture ? input.getHeight() : input.getWidth();
        FUSDKController fUSDKController = FUSDKController.INSTANCE;
        int width2 = input.getWidth();
        int height2 = input.getHeight();
        int i10 = this.mFrameId;
        this.mFrameId = i10 + 1;
        int[] renderBindBundles$lib_core_release = getMFUBundleManager().getRenderBindBundles$lib_core_release();
        FURenderInputData.FUTexture texture = input.getTexture();
        l.c(texture);
        int texId = texture.getTexId();
        FURenderInputData.FUTexture texture2 = input.getTexture();
        l.c(texture2);
        int type = texture2.getInputTextureType().getType();
        FURenderInputData.FUImageBuffer imageBuffer = input.getImageBuffer();
        l.c(imageBuffer);
        byte[] buffer = imageBuffer.getBuffer();
        FURenderInputData.FUImageBuffer imageBuffer2 = input.getImageBuffer();
        l.c(imageBuffer2);
        int iFuRenderDualInput = fUSDKController.fuRenderDualInput(width2, height2, i10, renderBindBundles$lib_core_release, texId, type, buffer, imageBuffer2.getInputBufferType().getType());
        if (iFuRenderDualInput <= 0) {
            fUSDKController.callBackSystemError();
        }
        return new FURenderOutputData(new FURenderOutputData.FUTexture(iFuRenderDualInput, height, width), null, 2, 0 == true ? 1 : 0);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r14v3, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    private final FURenderOutputData drawFrameImg(FURenderInputData input, boolean needSwapBuffer, boolean needSwapTexture) {
        byte[] bArr;
        int width = needSwapTexture ? input.getWidth() : input.getHeight();
        int height = needSwapTexture ? input.getHeight() : input.getWidth();
        int width2 = needSwapBuffer ? input.getWidth() : input.getHeight();
        int height2 = needSwapBuffer ? input.getHeight() : input.getWidth();
        FURenderOutputData.FUImageBuffer fUImageBuffer = null;
        Object[] objArr = 0;
        if (input.getRenderConfig().getIsNeedBufferReturn()) {
            FURenderInputData.FUImageBuffer imageBuffer = input.getImageBuffer();
            l.c(imageBuffer);
            bArr = new byte[imageBuffer.getBuffer().length];
        } else {
            bArr = null;
        }
        FUSDKController fUSDKController = FUSDKController.INSTANCE;
        int width3 = input.getWidth();
        int height3 = input.getHeight();
        int i10 = this.mFrameId;
        this.mFrameId = i10 + 1;
        int[] renderBindBundles$lib_core_release = getMFUBundleManager().getRenderBindBundles$lib_core_release();
        FURenderInputData.FUImageBuffer imageBuffer2 = input.getImageBuffer();
        l.c(imageBuffer2);
        byte[] buffer = imageBuffer2.getBuffer();
        FURenderInputData.FUImageBuffer imageBuffer3 = input.getImageBuffer();
        l.c(imageBuffer3);
        int iFuRenderImg = fUSDKController.fuRenderImg(width3, height3, i10, renderBindBundles$lib_core_release, 0, buffer, imageBuffer3.getInputBufferType().getType(), height2, width2, bArr);
        if (iFuRenderImg <= 0) {
            fUSDKController.callBackSystemError();
        }
        if (input.getRenderConfig().getIsNeedBufferReturn()) {
            return new FURenderOutputData(new FURenderOutputData.FUTexture(iFuRenderImg, height, width), new FURenderOutputData.FUImageBuffer(height2, width2, bArr, null, null, 0, 0, 0, 248, null));
        }
        return new FURenderOutputData(new FURenderOutputData.FUTexture(iFuRenderImg, height, width), fUImageBuffer, 2, objArr == true ? 1 : 0);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r11v5, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    private final FURenderOutputData drawFrameTexture(FURenderInputData input, boolean needSwapTexture) {
        int width = needSwapTexture ? input.getWidth() : input.getHeight();
        int height = needSwapTexture ? input.getHeight() : input.getWidth();
        FUSDKController fUSDKController = FUSDKController.INSTANCE;
        int width2 = input.getWidth();
        int height2 = input.getHeight();
        int i10 = this.mFrameId;
        this.mFrameId = i10 + 1;
        int[] renderBindBundles$lib_core_release = getMFUBundleManager().getRenderBindBundles$lib_core_release();
        FURenderInputData.FUTexture texture = input.getTexture();
        l.c(texture);
        int texId = texture.getTexId();
        FURenderInputData.FUTexture texture2 = input.getTexture();
        l.c(texture2);
        int iFuRenderTexture = fUSDKController.fuRenderTexture(width2, height2, i10, renderBindBundles$lib_core_release, texId, texture2.getInputTextureType().getType());
        if (iFuRenderTexture <= 0) {
            fUSDKController.callBackSystemError();
        }
        return new FURenderOutputData(new FURenderOutputData.FUTexture(iFuRenderTexture, height, width), null, 2, 0 == true ? 1 : 0);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v11, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r2v10, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r2v9, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    private final FURenderOutputData drawFrameYUV(FURenderInputData input, boolean needSwapBuffer, boolean needSwapTexture) {
        FURenderInputData.FUImageBuffer imageBuffer = input.getImageBuffer();
        byte[] buffer = imageBuffer != null ? imageBuffer.getBuffer() : null;
        FURenderInputData.FUImageBuffer imageBuffer2 = input.getImageBuffer();
        byte[] buffer1 = imageBuffer2 != null ? imageBuffer2.getBuffer1() : null;
        FURenderInputData.FUImageBuffer imageBuffer3 = input.getImageBuffer();
        byte[] buffer2 = imageBuffer3 != null ? imageBuffer3.getBuffer2() : null;
        if (buffer == null || buffer1 == null || buffer2 == null) {
            byte[] bArr = buffer;
            StringBuilder sb2 = new StringBuilder("drawFrameYUV data is illegal  y_buffer:");
            sb2.append(bArr == null);
            sb2.append("  u_buffer:");
            sb2.append(buffer1 == null);
            sb2.append(" v_buffer:");
            sb2.append(buffer2 == null);
            sb2.append(' ');
            FULogger.e("KIT_FURenderBridge", sb2.toString());
            return new FURenderOutputData(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }
        int width = input.getWidth() >> 1;
        int width2 = needSwapTexture ? input.getWidth() : input.getHeight();
        int height = needSwapTexture ? input.getHeight() : input.getWidth();
        int width3 = needSwapBuffer ? input.getWidth() : input.getHeight();
        int height2 = needSwapBuffer ? input.getHeight() : input.getWidth();
        int i10 = height2 >> 1;
        FUSDKController fUSDKController = FUSDKController.INSTANCE;
        int width4 = input.getWidth();
        int height3 = input.getHeight();
        int i11 = this.mFrameId;
        this.mFrameId = i11 + 1;
        byte[] bArr2 = buffer;
        int iFuRenderYUV = fUSDKController.fuRenderYUV(width4, height3, i11, getMFUBundleManager().getRenderBindBundles$lib_core_release(), 0, buffer, buffer1, buffer2, input.getWidth(), width, width, input.getRenderConfig().getIsNeedBufferReturn());
        if (iFuRenderYUV <= 0) {
            fUSDKController.callBackSystemError();
        }
        if (input.getRenderConfig().getIsNeedBufferReturn()) {
            return new FURenderOutputData(new FURenderOutputData.FUTexture(iFuRenderYUV, height, width2), new FURenderOutputData.FUImageBuffer(height2, width3, FUDecimalUtils.copyArray(bArr2), FUDecimalUtils.copyArray(buffer1), FUDecimalUtils.copyArray(buffer2), height2, i10, i10));
        }
        return new FURenderOutputData(new FURenderOutputData.FUTexture(iFuRenderYUV, height, width2), null, 2, 0 == true ? 1 : 0);
    }

    private final FUBundleManager getMFUBundleManager() {
        return (FUBundleManager) this.mFUBundleManager.getValue();
    }

    private final FURenderKit getMFURenderKit() {
        return (FURenderKit) this.mFURenderKit.getValue();
    }

    private final void prepareGLEventQueue() {
        while (true) {
            List<InterfaceC2906a<s>> list = this.mGLEventQueue;
            if (list == null || list.isEmpty()) {
                return;
            } else {
                this.mGLEventQueue.remove(0).invoke();
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v5, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r5v6, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    private final FURenderOutputData renderDistribution(FURenderInputData input, boolean needSwapBuffer, boolean needSwapTexture, boolean isPoster) {
        if (input.getRenderConfig().getIsRenderFaceBeautyOnly() && input.getTexture() != null) {
            FURenderInputData.FUTexture texture = input.getTexture();
            l.c(texture);
            if (texture.getTexId() > 0) {
                this.mLastFrameTextureFlag = false;
                return drawFrameBeautify(input, needSwapTexture);
            }
        }
        if (input.getImageBuffer() != null) {
            FURenderInputData.FUImageBuffer imageBuffer = input.getImageBuffer();
            l.c(imageBuffer);
            if (imageBuffer.getInputBufferType() == FUInputBufferEnum.FU_FORMAT_YUV_BUFFER) {
                this.mLastFrameTextureFlag = false;
                return drawFrameYUV(input, needSwapBuffer, needSwapTexture);
            }
        }
        if (input.getTexture() != null && input.getImageBuffer() != null) {
            this.mLastFrameTextureFlag = false;
            return isPoster ? drawFrameForPoster(input, needSwapTexture) : drawFrameDualInput(input, needSwapBuffer, needSwapTexture);
        }
        if (input.getTexture() != null) {
            if (!this.mLastFrameTextureFlag) {
                this.mLastFrameTextureFlag = true;
                FUSDKController.INSTANCE.clearCacheResource();
            }
            return drawFrameTexture(input, needSwapTexture);
        }
        if (input.getImageBuffer() != null) {
            this.mLastFrameTextureFlag = false;
            return drawFrameImg(input, needSwapBuffer, needSwapTexture);
        }
        FULogger.e("KIT_FURenderBridge", "no suitable rendering pass");
        return new FURenderOutputData(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ FURenderOutputData renderDistribution$default(FURenderBridge fURenderBridge, FURenderInputData fURenderInputData, boolean z4, boolean z7, boolean z10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        return fURenderBridge.renderDistribution(fURenderInputData, z4, z7, z10);
    }

    private final void resetFrameCache() {
        this.mFrameId = 0;
        this.mRotationMode = -1;
        this.mCameraFacing = null;
        this.mInputOrientation = -1;
        this.mDeviceOrientation = -1;
        this.mExternalInputType = null;
        this.mInputTextureMatrix = null;
        this.mInputBufferMatrix = null;
        this.mOutputMatrix = null;
        this.mLastFrameTextureFlag = false;
    }

    private final void updateFlipMode() {
        int iCalculateRotationMode = calculateRotationMode();
        if (this.mRotationMode != iCalculateRotationMode) {
            this.mRotationMode = iCalculateRotationMode;
            FUSDKController fUSDKController = FUSDKController.INSTANCE;
            fUSDKController.onCameraChange();
            fUSDKController.humanProcessorReset();
            fUSDKController.setDefaultRotationMode(this.mRotationMode);
        }
        if (getMFURenderKit().getBgSegGreen() != null) {
            getMBgSegGreenController$lib_core_release().updateFlipMode$lib_core_release();
        }
        if (getMFURenderKit().getMakeup() != null) {
            getMMakeupController$lib_core_release().updateFlipMode$lib_core_release();
        }
        getMPropContainerController$lib_core_release().updateFlipMode$lib_core_release();
    }

    private final void updateRenderEnvironment(FURenderInputData input) {
        boolean z4;
        Thread threadCurrentThread = Thread.currentThread();
        l.e(threadCurrentThread, "Thread.currentThread()");
        this.mGLThreadId = threadCurrentThread.getId();
        FURenderInputData.FURenderConfig renderConfig = input.getRenderConfig();
        if (this.mExternalInputType == renderConfig.getExternalInputType() && this.mInputOrientation == renderConfig.getInputOrientation() && this.mDeviceOrientation == renderConfig.getDeviceOrientation()) {
            z4 = false;
        } else {
            this.mExternalInputType = renderConfig.getExternalInputType();
            this.mInputOrientation = renderConfig.getInputOrientation();
            this.mDeviceOrientation = renderConfig.getDeviceOrientation();
            z4 = true;
        }
        if (this.mCameraFacing != renderConfig.getCameraFacing()) {
            FUSDKController.INSTANCE.clearCacheResource();
            this.mCameraFacing = renderConfig.getCameraFacing();
            updateFlipMode();
        } else if (z4) {
            updateRotationMode();
        }
        if (renderConfig.getInputTextureMatrix() != this.mInputTextureMatrix) {
            FUSDKController fUSDKController = FUSDKController.INSTANCE;
            fUSDKController.clearCacheResource();
            this.mInputTextureMatrix = renderConfig.getInputTextureMatrix();
            fUSDKController.setInputCameraTextureMatrix(renderConfig.getInputTextureMatrix().getIndex());
        }
        if (renderConfig.getInputBufferMatrix() != this.mInputBufferMatrix) {
            this.mInputBufferMatrix = renderConfig.getInputBufferMatrix();
            FUSDKController.INSTANCE.setInputCameraBufferMatrix(renderConfig.getInputBufferMatrix().getIndex());
        }
        if (renderConfig.getOutputMatrix() != this.mOutputMatrix) {
            FUTransformMatrixEnum outputMatrix = renderConfig.getOutputMatrix();
            this.mOutputMatrix = outputMatrix;
            if (outputMatrix != null) {
                FUSDKController.INSTANCE.setOutputMatrix(outputMatrix.getIndex());
            }
        }
    }

    private final void updateRotationMode() {
        int iCalculateRotationMode = calculateRotationMode();
        if (this.mRotationMode == iCalculateRotationMode) {
            return;
        }
        this.mRotationMode = iCalculateRotationMode;
        FUSDKController fUSDKController = FUSDKController.INSTANCE;
        fUSDKController.humanProcessorReset();
        fUSDKController.setDefaultRotationMode(this.mRotationMode);
        if (getMFURenderKit().getBgSegGreen() != null) {
            getMBgSegGreenController$lib_core_release().updateRotationMode$lib_core_release();
        }
        getMPropContainerController$lib_core_release().updateRotationMode$lib_core_release();
    }

    private final boolean verifyRenderInputData(FURenderInputData input) {
        if (input.getWidth() > 0 && input.getHeight() > 0) {
            return true;
        }
        FULogger.e("KIT_FURenderBridge", "renderInputData  is illegal   width:" + input.getWidth() + "  height:" + input.getHeight() + "  ");
        return false;
    }

    private final boolean verifyWidthAndHeight(FUTransformMatrixEnum matrix) {
        return matrix == FUTransformMatrixEnum.CCROT90 || matrix == FUTransformMatrixEnum.CCROT270 || matrix == FUTransformMatrixEnum.CCROT90_FLIPVERTICAL || matrix == FUTransformMatrixEnum.CCROT90_FLIPHORIZONTAL;
    }

    public final void bindGLThread(long threadId) {
        this.mGLThreadId = threadId;
    }

    public final void doGLThreadAction$lib_core_release(InterfaceC2906a<s> unit) {
        l.f(unit, "unit");
        Thread threadCurrentThread = Thread.currentThread();
        l.e(threadCurrentThread, "Thread.currentThread()");
        if (threadCurrentThread.getId() == this.mGLThreadId) {
            unit.invoke();
        } else {
            this.mGLEventQueue.add(unit);
        }
    }

    public final BaseSingleController getMActionRecognitionController$lib_core_release() {
        return (BaseSingleController) this.mActionRecognitionController.getValue();
    }

    public final BaseSingleController getMAnimationFilterController$lib_core_release() {
        return (BaseSingleController) this.mAnimationFilterController.getValue();
    }

    public final BaseSingleController getMAntialiasingController$lib_core_release() {
        return (BaseSingleController) this.mAntialiasingController.getValue();
    }

    public final AvatarController getMAvatarController$lib_core_release() {
        return (AvatarController) this.mAvatarController.getValue();
    }

    public final BgSegGreenController getMBgSegGreenController$lib_core_release() {
        return (BgSegGreenController) this.mBgSegGreenController.getValue();
    }

    public final BaseSingleController getMBodyBeautyController$lib_core_release() {
        return (BaseSingleController) this.mBodyBeautyController.getValue();
    }

    /* JADX INFO: renamed from: getMCameraFacing$lib_core_release, reason: from getter */
    public final FUCameraFacingEnum getMCameraFacing() {
        return this.mCameraFacing;
    }

    /* JADX INFO: renamed from: getMExternalInputType$lib_core_release, reason: from getter */
    public final FUExternalInputEnum getMExternalInputType() {
        return this.mExternalInputType;
    }

    public final BaseSingleController getMFaceBeautyController$lib_core_release() {
        return (BaseSingleController) this.mFaceBeautyController.getValue();
    }

    public final BaseSingleController getMHairBeautyController$lib_core_release() {
        return (BaseSingleController) this.mHairBeautyController.getValue();
    }

    public final BaseSingleController getMLightMakeupController$lib_core_release() {
        return (BaseSingleController) this.mLightMakeupController.getValue();
    }

    public final MakeupController getMMakeupController$lib_core_release() {
        return (MakeupController) this.mMakeupController.getValue();
    }

    public final BaseSingleController getMMusicFilterController$lib_core_release() {
        return (BaseSingleController) this.mMusicFilterController.getValue();
    }

    public final PosterController getMPosterController$lib_core_release() {
        return (PosterController) this.mPosterController.getValue();
    }

    public final PropController getMPropContainerController$lib_core_release() {
        return (PropController) this.mPropContainerController.getValue();
    }

    /* JADX INFO: renamed from: getMRotationMode$lib_core_release, reason: from getter */
    public final int getMRotationMode() {
        return this.mRotationMode;
    }

    public final void release(boolean isSafe) {
        this.mRenderLock.lock();
        try {
            getMFaceBeautyController$lib_core_release().release$lib_core_release();
            getMMakeupController$lib_core_release().release$lib_core_release();
            getMActionRecognitionController$lib_core_release().release$lib_core_release();
            getMAnimationFilterController$lib_core_release().release$lib_core_release();
            getMAntialiasingController$lib_core_release().release$lib_core_release();
            getMBgSegGreenController$lib_core_release().release$lib_core_release();
            getMBodyBeautyController$lib_core_release().release$lib_core_release();
            getMHairBeautyController$lib_core_release().release$lib_core_release();
            getMLightMakeupController$lib_core_release().release$lib_core_release();
            getMMusicFilterController$lib_core_release().release$lib_core_release();
            getMPosterController$lib_core_release().release$lib_core_release();
            resetFrameCache();
            this.mGLThreadId = -1L;
            FUBundleManager.INSTANCE.getInstance$lib_core_release().release();
            this.mGLEventQueue.clear();
            FUSDKController fUSDKController = FUSDKController.INSTANCE;
            fUSDKController.onCameraChange();
            fUSDKController.humanProcessorReset();
            fUSDKController.done();
            if (isSafe) {
                fUSDKController.onDeviceLostSafe();
            } else {
                fUSDKController.onDeviceLost();
            }
            this.mRenderLock.unlock();
        } catch (Throwable th2) {
            this.mRenderLock.unlock();
            throw th2;
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:21:0x000c */
    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r1v5, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r1v6, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r1v7, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r1v8, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: com.faceunity.core.support.FURenderBridge */
    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: com.faceunity.core.support.FURenderBridge */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.concurrent.locks.ReentrantLock] */
    public final FURenderOutputData renderWithInput(FURenderInputData input) {
        FURenderOutputData fURenderOutputData;
        l.f(input, "input");
        this.mRenderLock.lock();
        int i10 = 3;
        FURenderOutputData.FUTexture fUTexture = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        Object[] objArr8 = 0;
        try {
            try {
                if (EGL14.eglGetCurrentContext() == null) {
                    FULogger.e("KIT_FURenderBridge", "EGL14.eglGetCurrentContext is null");
                    fURenderOutputData = new FURenderOutputData(fUTexture, objArr8 == true ? 1 : 0, i10, objArr7 == true ? 1 : 0);
                } else if (verifyRenderInputData(input)) {
                    updateRenderEnvironment(input);
                    fURenderOutputData = applyRenderWithInput$default(this, input, false, 2, null);
                } else {
                    fURenderOutputData = new FURenderOutputData(objArr6 == true ? 1 : 0, objArr5 == true ? 1 : 0, i10, objArr4 == true ? 1 : 0);
                }
            } catch (Exception e) {
                e.printStackTrace();
                fURenderOutputData = new FURenderOutputData(objArr3 == true ? 1 : 0, objArr2 == true ? 1 : 0, i10, objArr == true ? 1 : 0);
            }
            return fURenderOutputData;
        } finally {
            this.mRenderLock.unlock();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r2v5, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    public final FURenderOutputData renderWithPoster(FURenderInputData input) {
        FURenderOutputData fURenderOutputDataApplyRenderWithInput;
        l.f(input, "input");
        this.mRenderLock.lock();
        try {
            int i10 = 3;
            FURenderOutputData.FUTexture fUTexture = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            Object[] objArr4 = 0;
            Object[] objArr5 = 0;
            if (EGL14.eglGetCurrentContext() == null) {
                FULogger.e("KIT_FURenderBridge", "EGL14.eglGetCurrentContext is null");
                fURenderOutputDataApplyRenderWithInput = new FURenderOutputData(fUTexture, objArr5 == true ? 1 : 0, i10, objArr4 == true ? 1 : 0);
            } else if (verifyRenderInputData(input)) {
                updateRenderEnvironment(input);
                fURenderOutputDataApplyRenderWithInput = applyRenderWithInput(input, true);
            } else {
                fURenderOutputDataApplyRenderWithInput = new FURenderOutputData(objArr3 == true ? 1 : 0, objArr2 == true ? 1 : 0, i10, objArr == true ? 1 : 0);
            }
            return fURenderOutputDataApplyRenderWithInput;
        } finally {
            this.mRenderLock.unlock();
        }
    }

    public final void setMCameraFacing$lib_core_release(FUCameraFacingEnum fUCameraFacingEnum) {
        this.mCameraFacing = fUCameraFacingEnum;
    }

    public final void setMExternalInputType$lib_core_release(FUExternalInputEnum fUExternalInputEnum) {
        this.mExternalInputType = fUExternalInputEnum;
    }

    public final void setMRotationMode$lib_core_release(int i10) {
        this.mRotationMode = i10;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:23) call: com.faceunity.core.support.FURenderBridge.<init>():void type: THIS */
    public /* synthetic */ FURenderBridge(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
