package com.faceunity.core.avatar.avatar;

import We.s;
import androidx.annotation.Nullable;
import com.faceunity.core.avatar.base.BaseAvatarAttribute;
import com.faceunity.core.entity.FUAvatarFixModeTransScale;
import com.faceunity.core.entity.FUCoordinate2DData;
import com.faceunity.core.enumeration.FUAIFaceProcessorTypeEnum;
import com.faceunity.core.enumeration.FUAIHumanAvatarFollowModeEnum;
import com.faceunity.core.enumeration.FUAIHumanProcessorTypeEnum;
import com.faceunity.toolbox.utils.FUDecimalUtils;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b=\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\r\u0010\u000eJI\u0010\u0015\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u0017\u0010\u000eJ\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJA\u0010#\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0004H\u0007¢\u0006\u0004\b#\u0010$JA\u0010%\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0004H\u0007¢\u0006\u0004\b%\u0010$J!\u0010'\u001a\u00020\t2\u0006\u0010&\u001a\u00020\u00182\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b'\u0010(J\u0011\u0010)\u001a\u0004\u0018\u00010\u0018H\u0007¢\u0006\u0004\b)\u0010*J!\u0010,\u001a\u00020\t2\u0006\u0010+\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b,\u0010-J\u0011\u0010.\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b.\u0010/J!\u00102\u001a\u00020\t2\u0006\u00101\u001a\u0002002\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b2\u00103J\u0011\u00104\u001a\u0004\u0018\u000100H\u0007¢\u0006\u0004\b4\u00105J!\u00108\u001a\u00020\t2\u0006\u00107\u001a\u0002062\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b8\u00109J\u0011\u0010:\u001a\u0004\u0018\u000106H\u0007¢\u0006\u0004\b:\u0010;J!\u0010>\u001a\u00020\t2\u0006\u0010=\u001a\u00020<2\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b>\u0010?J\u0011\u0010@\u001a\u0004\u0018\u00010<H\u0007¢\u0006\u0004\b@\u0010AJ\u0011\u0010C\u001a\u0004\u0018\u00010BH\u0007¢\u0006\u0004\bC\u0010DJ!\u0010F\u001a\u00020\t2\u0006\u0010E\u001a\u00020B2\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\bF\u0010GJ\u0011\u0010H\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\bH\u0010\u000eJ!\u0010J\u001a\u00020\t2\u0006\u0010I\u001a\u00020\f2\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\bJ\u0010KJ\u0011\u0010L\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\bL\u0010/J!\u0010M\u001a\u00020\t2\u0006\u0010+\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\bM\u0010-J\u0011\u0010N\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\bN\u0010/J!\u0010O\u001a\u00020\t2\u0006\u0010+\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\bO\u0010-J\u0011\u0010P\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\bP\u0010QJ!\u0010S\u001a\u00020\t2\u0006\u0010R\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\bS\u0010TJ?\u0010\\\u001a\u00020\t2.\u0010Y\u001a*\u0012\u0004\u0012\u00020V\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0W0Uj\u0014\u0012\u0004\u0012\u00020V\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0W`XH\u0000¢\u0006\u0004\bZ\u0010[J\u0017\u0010`\u001a\u00020\t2\u0006\u0010]\u001a\u00020\u0000H\u0000¢\u0006\u0004\b^\u0010_R$\u0010a\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010\u000e\"\u0004\bd\u0010eR$\u0010f\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bf\u0010b\u001a\u0004\bg\u0010\u000e\"\u0004\bh\u0010eR$\u0010i\u001a\u0004\u0018\u00010\u00188\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010*\"\u0004\bl\u0010mR$\u0010n\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010/\"\u0004\bq\u0010rR$\u0010s\u001a\u0004\u0018\u0001008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u00105\"\u0004\bv\u0010wR$\u0010x\u001a\u0004\u0018\u0001068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010;\"\u0004\b{\u0010|R&\u0010}\u001a\u0004\u0018\u00010<8\u0000@\u0000X\u0080\u000e¢\u0006\u0014\n\u0004\b}\u0010~\u001a\u0004\b\u007f\u0010A\"\u0006\b\u0080\u0001\u0010\u0081\u0001R*\u0010\u0082\u0001\u001a\u0004\u0018\u00010B8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0005\b\u0084\u0001\u0010D\"\u0006\b\u0085\u0001\u0010\u0086\u0001R(\u0010\u0087\u0001\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u0087\u0001\u0010b\u001a\u0005\b\u0088\u0001\u0010\u000e\"\u0005\b\u0089\u0001\u0010eR(\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u008a\u0001\u0010o\u001a\u0005\b\u008b\u0001\u0010/\"\u0005\b\u008c\u0001\u0010rR(\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u008d\u0001\u0010o\u001a\u0005\b\u008e\u0001\u0010/\"\u0005\b\u008f\u0001\u0010rR*\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0005\b\u0092\u0001\u0010Q\"\u0006\b\u0093\u0001\u0010\u0094\u0001¨\u0006\u0095\u0001"}, d2 = {"Lcom/faceunity/core/avatar/avatar/ProcessorConfig;", "Lcom/faceunity/core/avatar/base/BaseAvatarAttribute;", "<init>", "()V", "", "minRange", "maxRange", "", "needBackgroundThread", "LWe/s;", "setInstanceHeadRotationZRange", "(FFZ)V", "", "getInstanceHeadRotationZRange", "()[F", "minPitchRange", "minYawRange", "minRollRange", "maxPitchRange", "maxYawRange", "maxRollRange", "setInstanceEyeRotationRange", "(FFFFFFZ)V", "getInstanceEyeRotationRange", "", "index", "Lcom/faceunity/core/entity/FUCoordinate2DData;", "getInstanceFaceVertexScreenCoordinate", "(I)Lcom/faceunity/core/entity/FUCoordinate2DData;", "xMinOffset", "yMinOffset", "zMinOffset", "xMaxOffset", "yMaxOffset", "zMaxOffset", "getInstanceBoundingBoxScreenCoordinateWithOffset", "(FFFFFF)[F", "getInstanceBoundingBoxScreenCoordinateWithOffsetNoLimit", "faceId", "setInstanceFaceProcessorFaceId", "(IZ)V", "getInstanceFaceProcessorFaceId", "()Ljava/lang/Integer;", "enable", "setInstanceEnableHumanAnimDriver", "(ZZ)V", "getInstanceEnableHumanAnimDriver", "()Ljava/lang/Boolean;", "Lcom/faceunity/core/enumeration/FUAIHumanProcessorTypeEnum;", "processType", "setInstanceHumanProcessorType", "(Lcom/faceunity/core/enumeration/FUAIHumanProcessorTypeEnum;Z)V", "getInstanceHumanProcessorType", "()Lcom/faceunity/core/enumeration/FUAIHumanProcessorTypeEnum;", "Lcom/faceunity/core/enumeration/FUAIHumanAvatarFollowModeEnum;", "followMode", "setInstanceRiggingRetargeterAvatarFollowMode", "(Lcom/faceunity/core/enumeration/FUAIHumanAvatarFollowModeEnum;Z)V", "getInstanceRiggingRetargeterAvatarFollowMode", "()Lcom/faceunity/core/enumeration/FUAIHumanAvatarFollowModeEnum;", "Lcom/faceunity/core/entity/FUAvatarFixModeTransScale;", "transScale", "setInstanceRiggingRetargeterAvatarFixModeTransScale", "(Lcom/faceunity/core/entity/FUAvatarFixModeTransScale;Z)V", "getInstanceRiggingRetargeterAvatarFixModeTransScale", "()Lcom/faceunity/core/entity/FUAvatarFixModeTransScale;", "Lcom/faceunity/core/enumeration/FUAIFaceProcessorTypeEnum;", "getInstanceFaceProcessorType", "()Lcom/faceunity/core/enumeration/FUAIFaceProcessorTypeEnum;", "type", "setInstanceFaceProcessorType", "(Lcom/faceunity/core/enumeration/FUAIFaceProcessorTypeEnum;Z)V", "getInstanceFaceProcessorOuterResultPtr", "bsData", "setInstanceFaceProcessorOuterResultPtr", "([FZ)V", "getEnableFaceProcessorRotateByHeadCenter", "setEnableFaceProcessorRotateByHeadCenter", "getEnableInstanceRiggingRetargeterBreathPalm", "setEnableInstanceRiggingRetargeterBreathPalm", "getInstanceHumanProcessorFaceProcessorRotationWeight", "()Ljava/lang/Float;", "weight", "setInstanceHumanProcessorFaceProcessorRotationWeight", "(FZ)V", "Ljava/util/LinkedHashMap;", "", "Lkotlin/Function0;", "Lkotlin/collections/LinkedHashMap;", "params", "loadParams$lib_core_release", "(Ljava/util/LinkedHashMap;)V", "loadParams", "processorConfig", "clone$lib_core_release", "(Lcom/faceunity/core/avatar/avatar/ProcessorConfig;)V", "clone", "mHeadRotationZRange", "[F", "getMHeadRotationZRange$lib_core_release", "setMHeadRotationZRange$lib_core_release", "([F)V", "mEyeRotationRange", "getMEyeRotationRange$lib_core_release", "setMEyeRotationRange$lib_core_release", "mInstanceFaceProcessorFaceId", "Ljava/lang/Integer;", "getMInstanceFaceProcessorFaceId$lib_core_release", "setMInstanceFaceProcessorFaceId$lib_core_release", "(Ljava/lang/Integer;)V", "mInstanceEnableHumanAnimDriver", "Ljava/lang/Boolean;", "getMInstanceEnableHumanAnimDriver$lib_core_release", "setMInstanceEnableHumanAnimDriver$lib_core_release", "(Ljava/lang/Boolean;)V", "mFUAIHumanProcessorTypeEnum", "Lcom/faceunity/core/enumeration/FUAIHumanProcessorTypeEnum;", "getMFUAIHumanProcessorTypeEnum$lib_core_release", "setMFUAIHumanProcessorTypeEnum$lib_core_release", "(Lcom/faceunity/core/enumeration/FUAIHumanProcessorTypeEnum;)V", "mFUAIHumanAvatarFollowModeEnum", "Lcom/faceunity/core/enumeration/FUAIHumanAvatarFollowModeEnum;", "getMFUAIHumanAvatarFollowModeEnum$lib_core_release", "setMFUAIHumanAvatarFollowModeEnum$lib_core_release", "(Lcom/faceunity/core/enumeration/FUAIHumanAvatarFollowModeEnum;)V", "mFUAvatarFixModeTransScale", "Lcom/faceunity/core/entity/FUAvatarFixModeTransScale;", "getMFUAvatarFixModeTransScale$lib_core_release", "setMFUAvatarFixModeTransScale$lib_core_release", "(Lcom/faceunity/core/entity/FUAvatarFixModeTransScale;)V", "mFaceProcessorType", "Lcom/faceunity/core/enumeration/FUAIFaceProcessorTypeEnum;", "getMFaceProcessorType$lib_core_release", "setMFaceProcessorType$lib_core_release", "(Lcom/faceunity/core/enumeration/FUAIFaceProcessorTypeEnum;)V", "mFaceProcessorOuterResultPtr", "getMFaceProcessorOuterResultPtr$lib_core_release", "setMFaceProcessorOuterResultPtr$lib_core_release", "mEnableFaceProcessorRotateByHeadCenter", "getMEnableFaceProcessorRotateByHeadCenter$lib_core_release", "setMEnableFaceProcessorRotateByHeadCenter$lib_core_release", "mEnableInstanceRiggingRetargeterBreathPalm", "getMEnableInstanceRiggingRetargeterBreathPalm$lib_core_release", "setMEnableInstanceRiggingRetargeterBreathPalm$lib_core_release", "mInstanceHumanProcessorFaceProcessorRotationWeight", "Ljava/lang/Float;", "getMInstanceHumanProcessorFaceProcessorRotationWeight$lib_core_release", "setMInstanceHumanProcessorFaceProcessorRotationWeight$lib_core_release", "(Ljava/lang/Float;)V", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class ProcessorConfig extends BaseAvatarAttribute {
    private Boolean mEnableFaceProcessorRotateByHeadCenter;
    private Boolean mEnableInstanceRiggingRetargeterBreathPalm;
    private float[] mEyeRotationRange;
    private FUAIHumanAvatarFollowModeEnum mFUAIHumanAvatarFollowModeEnum;
    private FUAIHumanProcessorTypeEnum mFUAIHumanProcessorTypeEnum;
    private FUAvatarFixModeTransScale mFUAvatarFixModeTransScale;
    private float[] mFaceProcessorOuterResultPtr;
    private FUAIFaceProcessorTypeEnum mFaceProcessorType;
    private float[] mHeadRotationZRange;
    private Boolean mInstanceEnableHumanAnimDriver;
    private Integer mInstanceFaceProcessorFaceId;
    private Float mInstanceHumanProcessorFaceProcessorRotationWeight;

    public static /* synthetic */ void setEnableFaceProcessorRotateByHeadCenter$default(ProcessorConfig processorConfig, boolean z4, boolean z7, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z7 = true;
        }
        processorConfig.setEnableFaceProcessorRotateByHeadCenter(z4, z7);
    }

    public static /* synthetic */ void setEnableInstanceRiggingRetargeterBreathPalm$default(ProcessorConfig processorConfig, boolean z4, boolean z7, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z7 = true;
        }
        processorConfig.setEnableInstanceRiggingRetargeterBreathPalm(z4, z7);
    }

    public static /* synthetic */ void setInstanceEnableHumanAnimDriver$default(ProcessorConfig processorConfig, boolean z4, boolean z7, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z7 = true;
        }
        processorConfig.setInstanceEnableHumanAnimDriver(z4, z7);
    }

    public static /* synthetic */ void setInstanceEyeRotationRange$default(ProcessorConfig processorConfig, float f10, float f11, float f12, float f13, float f14, float f15, boolean z4, int i10, Object obj) {
        processorConfig.setInstanceEyeRotationRange(f10, f11, f12, f13, f14, f15, (i10 & 64) != 0 ? true : z4);
    }

    public static /* synthetic */ void setInstanceFaceProcessorFaceId$default(ProcessorConfig processorConfig, int i10, boolean z4, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z4 = true;
        }
        processorConfig.setInstanceFaceProcessorFaceId(i10, z4);
    }

    public static /* synthetic */ void setInstanceFaceProcessorOuterResultPtr$default(ProcessorConfig processorConfig, float[] fArr, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        processorConfig.setInstanceFaceProcessorOuterResultPtr(fArr, z4);
    }

    public static /* synthetic */ void setInstanceFaceProcessorType$default(ProcessorConfig processorConfig, FUAIFaceProcessorTypeEnum fUAIFaceProcessorTypeEnum, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        processorConfig.setInstanceFaceProcessorType(fUAIFaceProcessorTypeEnum, z4);
    }

    public static /* synthetic */ void setInstanceHeadRotationZRange$default(ProcessorConfig processorConfig, float f10, float f11, boolean z4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z4 = true;
        }
        processorConfig.setInstanceHeadRotationZRange(f10, f11, z4);
    }

    public static /* synthetic */ void setInstanceHumanProcessorFaceProcessorRotationWeight$default(ProcessorConfig processorConfig, float f10, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        processorConfig.setInstanceHumanProcessorFaceProcessorRotationWeight(f10, z4);
    }

    public static /* synthetic */ void setInstanceHumanProcessorType$default(ProcessorConfig processorConfig, FUAIHumanProcessorTypeEnum fUAIHumanProcessorTypeEnum, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        processorConfig.setInstanceHumanProcessorType(fUAIHumanProcessorTypeEnum, z4);
    }

    public static /* synthetic */ void setInstanceRiggingRetargeterAvatarFixModeTransScale$default(ProcessorConfig processorConfig, FUAvatarFixModeTransScale fUAvatarFixModeTransScale, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        processorConfig.setInstanceRiggingRetargeterAvatarFixModeTransScale(fUAvatarFixModeTransScale, z4);
    }

    public static /* synthetic */ void setInstanceRiggingRetargeterAvatarFollowMode$default(ProcessorConfig processorConfig, FUAIHumanAvatarFollowModeEnum fUAIHumanAvatarFollowModeEnum, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        processorConfig.setInstanceRiggingRetargeterAvatarFollowMode(fUAIHumanAvatarFollowModeEnum, z4);
    }

    public final void clone$lib_core_release(ProcessorConfig processorConfig) {
        l.f(processorConfig, "processorConfig");
        float[] fArr = processorConfig.mHeadRotationZRange;
        if (fArr != null) {
            this.mHeadRotationZRange = FUDecimalUtils.copyArray(fArr);
        }
        float[] fArr2 = processorConfig.mEyeRotationRange;
        if (fArr2 != null) {
            this.mEyeRotationRange = FUDecimalUtils.copyArray(fArr2);
        }
        this.mInstanceFaceProcessorFaceId = processorConfig.mInstanceFaceProcessorFaceId;
        this.mInstanceEnableHumanAnimDriver = processorConfig.mInstanceEnableHumanAnimDriver;
        this.mFUAIHumanProcessorTypeEnum = processorConfig.mFUAIHumanProcessorTypeEnum;
        this.mFUAIHumanAvatarFollowModeEnum = processorConfig.mFUAIHumanAvatarFollowModeEnum;
        this.mFUAvatarFixModeTransScale = processorConfig.mFUAvatarFixModeTransScale;
        this.mFaceProcessorType = processorConfig.mFaceProcessorType;
        this.mEnableFaceProcessorRotateByHeadCenter = processorConfig.mEnableFaceProcessorRotateByHeadCenter;
        this.mInstanceHumanProcessorFaceProcessorRotationWeight = processorConfig.mInstanceHumanProcessorFaceProcessorRotationWeight;
        float[] fArr3 = processorConfig.mFaceProcessorOuterResultPtr;
        if (fArr3 != null) {
            this.mFaceProcessorOuterResultPtr = FUDecimalUtils.copyArray(fArr3);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: getEnableFaceProcessorRotateByHeadCenter, reason: from getter */
    public final Boolean getMEnableFaceProcessorRotateByHeadCenter() {
        return this.mEnableFaceProcessorRotateByHeadCenter;
    }

    @Nullable
    /* JADX INFO: renamed from: getEnableInstanceRiggingRetargeterBreathPalm, reason: from getter */
    public final Boolean getMEnableInstanceRiggingRetargeterBreathPalm() {
        return this.mEnableInstanceRiggingRetargeterBreathPalm;
    }

    @Nullable
    public final float[] getInstanceBoundingBoxScreenCoordinateWithOffset(float xMinOffset, float yMinOffset, float zMinOffset, float xMaxOffset, float yMaxOffset, float zMaxOffset) {
        return getMFUAvatarController$lib_core_release().getInstanceBoundingBoxScreenCoordinateWithOffset(getMAvatarId(), xMinOffset, yMinOffset, zMinOffset, xMaxOffset, yMaxOffset, zMaxOffset);
    }

    @Nullable
    public final float[] getInstanceBoundingBoxScreenCoordinateWithOffsetNoLimit(float xMinOffset, float yMinOffset, float zMinOffset, float xMaxOffset, float yMaxOffset, float zMaxOffset) {
        return getMFUAvatarController$lib_core_release().getInstanceBoundingBoxScreenCoordinateWithOffsetNoLimit(getMAvatarId(), xMinOffset, yMinOffset, zMinOffset, xMaxOffset, yMaxOffset, zMaxOffset);
    }

    @Nullable
    /* JADX INFO: renamed from: getInstanceEnableHumanAnimDriver, reason: from getter */
    public final Boolean getMInstanceEnableHumanAnimDriver() {
        return this.mInstanceEnableHumanAnimDriver;
    }

    @Nullable
    /* JADX INFO: renamed from: getInstanceEyeRotationRange, reason: from getter */
    public final float[] getMEyeRotationRange() {
        return this.mEyeRotationRange;
    }

    @Nullable
    /* JADX INFO: renamed from: getInstanceFaceProcessorFaceId, reason: from getter */
    public final Integer getMInstanceFaceProcessorFaceId() {
        return this.mInstanceFaceProcessorFaceId;
    }

    @Nullable
    /* JADX INFO: renamed from: getInstanceFaceProcessorOuterResultPtr, reason: from getter */
    public final float[] getMFaceProcessorOuterResultPtr() {
        return this.mFaceProcessorOuterResultPtr;
    }

    @Nullable
    /* JADX INFO: renamed from: getInstanceFaceProcessorType, reason: from getter */
    public final FUAIFaceProcessorTypeEnum getMFaceProcessorType() {
        return this.mFaceProcessorType;
    }

    @Nullable
    public final FUCoordinate2DData getInstanceFaceVertexScreenCoordinate(int index) {
        return getMFUAvatarController$lib_core_release().getInstanceFaceVertexScreenCoordinate(getMAvatarId(), index);
    }

    @Nullable
    /* JADX INFO: renamed from: getInstanceHeadRotationZRange, reason: from getter */
    public final float[] getMHeadRotationZRange() {
        return this.mHeadRotationZRange;
    }

    @Nullable
    /* JADX INFO: renamed from: getInstanceHumanProcessorFaceProcessorRotationWeight, reason: from getter */
    public final Float getMInstanceHumanProcessorFaceProcessorRotationWeight() {
        return this.mInstanceHumanProcessorFaceProcessorRotationWeight;
    }

    @Nullable
    /* JADX INFO: renamed from: getInstanceHumanProcessorType, reason: from getter */
    public final FUAIHumanProcessorTypeEnum getMFUAIHumanProcessorTypeEnum() {
        return this.mFUAIHumanProcessorTypeEnum;
    }

    @Nullable
    /* JADX INFO: renamed from: getInstanceRiggingRetargeterAvatarFixModeTransScale, reason: from getter */
    public final FUAvatarFixModeTransScale getMFUAvatarFixModeTransScale() {
        return this.mFUAvatarFixModeTransScale;
    }

    @Nullable
    /* JADX INFO: renamed from: getInstanceRiggingRetargeterAvatarFollowMode, reason: from getter */
    public final FUAIHumanAvatarFollowModeEnum getMFUAIHumanAvatarFollowModeEnum() {
        return this.mFUAIHumanAvatarFollowModeEnum;
    }

    public final Boolean getMEnableFaceProcessorRotateByHeadCenter$lib_core_release() {
        return this.mEnableFaceProcessorRotateByHeadCenter;
    }

    public final Boolean getMEnableInstanceRiggingRetargeterBreathPalm$lib_core_release() {
        return this.mEnableInstanceRiggingRetargeterBreathPalm;
    }

    public final float[] getMEyeRotationRange$lib_core_release() {
        return this.mEyeRotationRange;
    }

    public final FUAIHumanAvatarFollowModeEnum getMFUAIHumanAvatarFollowModeEnum$lib_core_release() {
        return this.mFUAIHumanAvatarFollowModeEnum;
    }

    public final FUAIHumanProcessorTypeEnum getMFUAIHumanProcessorTypeEnum$lib_core_release() {
        return this.mFUAIHumanProcessorTypeEnum;
    }

    public final FUAvatarFixModeTransScale getMFUAvatarFixModeTransScale$lib_core_release() {
        return this.mFUAvatarFixModeTransScale;
    }

    public final float[] getMFaceProcessorOuterResultPtr$lib_core_release() {
        return this.mFaceProcessorOuterResultPtr;
    }

    public final FUAIFaceProcessorTypeEnum getMFaceProcessorType$lib_core_release() {
        return this.mFaceProcessorType;
    }

    public final float[] getMHeadRotationZRange$lib_core_release() {
        return this.mHeadRotationZRange;
    }

    public final Boolean getMInstanceEnableHumanAnimDriver$lib_core_release() {
        return this.mInstanceEnableHumanAnimDriver;
    }

    public final Integer getMInstanceFaceProcessorFaceId$lib_core_release() {
        return this.mInstanceFaceProcessorFaceId;
    }

    public final Float getMInstanceHumanProcessorFaceProcessorRotationWeight$lib_core_release() {
        return this.mInstanceHumanProcessorFaceProcessorRotationWeight;
    }

    public final void loadParams$lib_core_release(LinkedHashMap<String, InterfaceC2906a<s>> params) {
        l.f(params, "params");
        float[] fArr = this.mHeadRotationZRange;
        if (fArr != null) {
            params.put(getMAvatarId() + "_setInstanceHeadRotationZRange", new ProcessorConfig$loadParams$$inlined$let$lambda$1(fArr, this, params));
        }
        float[] fArr2 = this.mEyeRotationRange;
        if (fArr2 != null) {
            params.put(getMAvatarId() + "_setInstanceEyeRotationRange", new ProcessorConfig$loadParams$$inlined$let$lambda$2(fArr2, this, params));
        }
        Integer num = this.mInstanceFaceProcessorFaceId;
        if (num != null) {
            params.put(getMAvatarId() + "_setInstanceFaceProcessorFaceId", new ProcessorConfig$loadParams$$inlined$let$lambda$3(num.intValue(), this, params));
        }
        Boolean bool = this.mInstanceEnableHumanAnimDriver;
        if (bool != null) {
            params.put(getMAvatarId() + "_setInstanceEnableHumanAnimDriver", new ProcessorConfig$loadParams$$inlined$let$lambda$4(bool.booleanValue(), this, params));
        }
        FUAIHumanProcessorTypeEnum fUAIHumanProcessorTypeEnum = this.mFUAIHumanProcessorTypeEnum;
        if (fUAIHumanProcessorTypeEnum != null) {
            params.put(getMAvatarId() + "_setInstanceHumanProcessorType", new ProcessorConfig$loadParams$$inlined$let$lambda$5(fUAIHumanProcessorTypeEnum, this, params));
        }
        FUAIHumanAvatarFollowModeEnum fUAIHumanAvatarFollowModeEnum = this.mFUAIHumanAvatarFollowModeEnum;
        if (fUAIHumanAvatarFollowModeEnum != null) {
            params.put(getMAvatarId() + "_setInstanceRiggingRetargeterAvatarFollowMode", new ProcessorConfig$loadParams$$inlined$let$lambda$6(fUAIHumanAvatarFollowModeEnum, this, params));
        }
        FUAvatarFixModeTransScale fUAvatarFixModeTransScale = this.mFUAvatarFixModeTransScale;
        if (fUAvatarFixModeTransScale != null) {
            params.put(getMAvatarId() + "_setInstanceRiggingRetargeterAvatarFixModeTransScale", new ProcessorConfig$loadParams$$inlined$let$lambda$7(fUAvatarFixModeTransScale, this, params));
        }
        FUAIFaceProcessorTypeEnum fUAIFaceProcessorTypeEnum = this.mFaceProcessorType;
        if (fUAIFaceProcessorTypeEnum != null) {
            params.put(getMAvatarId() + "_setInstanceFaceProcessorType", new ProcessorConfig$loadParams$$inlined$let$lambda$8(fUAIFaceProcessorTypeEnum, this, params));
        }
        float[] fArr3 = this.mFaceProcessorOuterResultPtr;
        if (fArr3 != null) {
            params.put(getMAvatarId() + "_setInstanceFaceProcessorOuterResultPtr", new ProcessorConfig$loadParams$$inlined$let$lambda$9(fArr3, this, params));
        }
        Boolean bool2 = this.mEnableFaceProcessorRotateByHeadCenter;
        if (bool2 != null) {
            params.put(getMAvatarId() + "_enableInstanceFaceProcessorRotateByHeadCenter", new ProcessorConfig$loadParams$$inlined$let$lambda$10(bool2.booleanValue(), this, params));
        }
        Boolean bool3 = this.mEnableInstanceRiggingRetargeterBreathPalm;
        if (bool3 != null) {
            params.put(getMAvatarId() + "_enableInstanceRiggingRetargeterBreathPalm", new ProcessorConfig$loadParams$$inlined$let$lambda$11(bool3.booleanValue(), this, params));
        }
        Float f10 = this.mInstanceHumanProcessorFaceProcessorRotationWeight;
        if (f10 != null) {
            params.put(getMAvatarId() + "_setInstanceHumanProcessorFaceProcessorRotationWeight", new ProcessorConfig$loadParams$$inlined$let$lambda$12(f10.floatValue(), this, params));
        }
        setHasLoaded$lib_core_release(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setEnableFaceProcessorRotateByHeadCenter(boolean z4) {
        setEnableFaceProcessorRotateByHeadCenter$default(this, z4, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setEnableInstanceRiggingRetargeterBreathPalm(boolean z4) {
        setEnableInstanceRiggingRetargeterBreathPalm$default(this, z4, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setInstanceEnableHumanAnimDriver(boolean z4) {
        setInstanceEnableHumanAnimDriver$default(this, z4, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setInstanceEyeRotationRange(float f10, float f11, float f12, float f13, float f14, float f15) {
        setInstanceEyeRotationRange$default(this, f10, f11, f12, f13, f14, f15, false, 64, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setInstanceFaceProcessorFaceId(int i10) {
        setInstanceFaceProcessorFaceId$default(this, i10, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setInstanceFaceProcessorOuterResultPtr(float[] fArr) {
        setInstanceFaceProcessorOuterResultPtr$default(this, fArr, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setInstanceFaceProcessorType(FUAIFaceProcessorTypeEnum fUAIFaceProcessorTypeEnum) {
        setInstanceFaceProcessorType$default(this, fUAIFaceProcessorTypeEnum, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setInstanceHeadRotationZRange(float f10, float f11) {
        setInstanceHeadRotationZRange$default(this, f10, f11, false, 4, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setInstanceHumanProcessorFaceProcessorRotationWeight(float f10) {
        setInstanceHumanProcessorFaceProcessorRotationWeight$default(this, f10, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setInstanceHumanProcessorType(FUAIHumanProcessorTypeEnum fUAIHumanProcessorTypeEnum) {
        setInstanceHumanProcessorType$default(this, fUAIHumanProcessorTypeEnum, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setInstanceRiggingRetargeterAvatarFixModeTransScale(FUAvatarFixModeTransScale fUAvatarFixModeTransScale) {
        setInstanceRiggingRetargeterAvatarFixModeTransScale$default(this, fUAvatarFixModeTransScale, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setInstanceRiggingRetargeterAvatarFollowMode(FUAIHumanAvatarFollowModeEnum fUAIHumanAvatarFollowModeEnum) {
        setInstanceRiggingRetargeterAvatarFollowMode$default(this, fUAIHumanAvatarFollowModeEnum, false, 2, null);
    }

    public final void setMEnableFaceProcessorRotateByHeadCenter$lib_core_release(Boolean bool) {
        this.mEnableFaceProcessorRotateByHeadCenter = bool;
    }

    public final void setMEnableInstanceRiggingRetargeterBreathPalm$lib_core_release(Boolean bool) {
        this.mEnableInstanceRiggingRetargeterBreathPalm = bool;
    }

    public final void setMEyeRotationRange$lib_core_release(float[] fArr) {
        this.mEyeRotationRange = fArr;
    }

    public final void setMFUAIHumanAvatarFollowModeEnum$lib_core_release(FUAIHumanAvatarFollowModeEnum fUAIHumanAvatarFollowModeEnum) {
        this.mFUAIHumanAvatarFollowModeEnum = fUAIHumanAvatarFollowModeEnum;
    }

    public final void setMFUAIHumanProcessorTypeEnum$lib_core_release(FUAIHumanProcessorTypeEnum fUAIHumanProcessorTypeEnum) {
        this.mFUAIHumanProcessorTypeEnum = fUAIHumanProcessorTypeEnum;
    }

    public final void setMFUAvatarFixModeTransScale$lib_core_release(FUAvatarFixModeTransScale fUAvatarFixModeTransScale) {
        this.mFUAvatarFixModeTransScale = fUAvatarFixModeTransScale;
    }

    public final void setMFaceProcessorOuterResultPtr$lib_core_release(float[] fArr) {
        this.mFaceProcessorOuterResultPtr = fArr;
    }

    public final void setMFaceProcessorType$lib_core_release(FUAIFaceProcessorTypeEnum fUAIFaceProcessorTypeEnum) {
        this.mFaceProcessorType = fUAIFaceProcessorTypeEnum;
    }

    public final void setMHeadRotationZRange$lib_core_release(float[] fArr) {
        this.mHeadRotationZRange = fArr;
    }

    public final void setMInstanceEnableHumanAnimDriver$lib_core_release(Boolean bool) {
        this.mInstanceEnableHumanAnimDriver = bool;
    }

    public final void setMInstanceFaceProcessorFaceId$lib_core_release(Integer num) {
        this.mInstanceFaceProcessorFaceId = num;
    }

    public final void setMInstanceHumanProcessorFaceProcessorRotationWeight$lib_core_release(Float f10) {
        this.mInstanceHumanProcessorFaceProcessorRotationWeight = f10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setEnableFaceProcessorRotateByHeadCenter(boolean enable, boolean needBackgroundThread) {
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().enableInstanceFaceProcessorRotateByHeadCenter(getMAvatarId(), enable, needBackgroundThread);
        }
        this.mEnableFaceProcessorRotateByHeadCenter = Boolean.valueOf(enable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setEnableInstanceRiggingRetargeterBreathPalm(boolean enable, boolean needBackgroundThread) {
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().enableInstanceRiggingRetargeterBreathPalm(getMAvatarId(), enable, needBackgroundThread);
        }
        this.mEnableInstanceRiggingRetargeterBreathPalm = Boolean.valueOf(enable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setInstanceEnableHumanAnimDriver(boolean enable, boolean needBackgroundThread) {
        this.mInstanceEnableHumanAnimDriver = Boolean.valueOf(enable);
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceEnableHumanAnimDriver(getMAvatarId(), enable, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setInstanceEyeRotationRange(float minPitchRange, float minYawRange, float minRollRange, float maxPitchRange, float maxYawRange, float maxRollRange, boolean needBackgroundThread) {
        this.mEyeRotationRange = new float[]{minPitchRange, minYawRange, minRollRange, maxPitchRange, maxYawRange, maxRollRange};
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceEyeRotationRange(getMAvatarId(), minPitchRange, minYawRange, minRollRange, maxPitchRange, maxYawRange, maxRollRange, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setInstanceFaceProcessorFaceId(int faceId, boolean needBackgroundThread) {
        this.mInstanceFaceProcessorFaceId = Integer.valueOf(faceId);
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceFaceProcessorFaceId(getMAvatarId(), faceId, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setInstanceFaceProcessorOuterResultPtr(float[] bsData, boolean needBackgroundThread) {
        l.f(bsData, "bsData");
        this.mFaceProcessorOuterResultPtr = bsData;
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceFaceProcessorOuterResultPtr(getMAvatarId(), bsData, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setInstanceFaceProcessorType(FUAIFaceProcessorTypeEnum type, boolean needBackgroundThread) {
        l.f(type, "type");
        this.mFaceProcessorType = type;
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceFaceProcessorType(getMAvatarId(), type, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setInstanceHeadRotationZRange(float minRange, float maxRange, boolean needBackgroundThread) {
        this.mHeadRotationZRange = new float[]{minRange, maxRange};
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceHeadRotationZRange(getMAvatarId(), minRange, maxRange, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setInstanceHumanProcessorFaceProcessorRotationWeight(float weight, boolean needBackgroundThread) {
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceHumanProcessorFaceProcessorRotationWeight(getMAvatarId(), weight, needBackgroundThread);
        }
        this.mInstanceHumanProcessorFaceProcessorRotationWeight = Float.valueOf(weight);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setInstanceHumanProcessorType(FUAIHumanProcessorTypeEnum processType, boolean needBackgroundThread) {
        l.f(processType, "processType");
        this.mFUAIHumanProcessorTypeEnum = processType;
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceHumanProcessorType(getMAvatarId(), processType, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setInstanceRiggingRetargeterAvatarFixModeTransScale(FUAvatarFixModeTransScale transScale, boolean needBackgroundThread) {
        l.f(transScale, "transScale");
        this.mFUAvatarFixModeTransScale = transScale;
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceRiggingRetargeterAvatarFixModeTransScale(getMAvatarId(), transScale, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setInstanceRiggingRetargeterAvatarFollowMode(FUAIHumanAvatarFollowModeEnum followMode, boolean needBackgroundThread) {
        l.f(followMode, "followMode");
        this.mFUAIHumanAvatarFollowModeEnum = followMode;
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceRiggingRetargeterAvatarFollowMode(getMAvatarId(), followMode, needBackgroundThread);
        }
    }
}
