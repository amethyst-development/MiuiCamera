package com.faceunity.core.avatar.scene;

import We.s;
import com.faceunity.core.avatar.base.BaseSceneAttribute;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b(\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0014\u0010\u0006J!\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0015\u0010\u000bJ)\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\f2\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\f2\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001b\u0010\u0011J\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u001c\u0010\u0006J!\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001d\u0010\u000bJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u001e\u0010\u0006J!\u0010\u001f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001f\u0010\u000bJ\u0011\u0010 \u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b \u0010\u0006J!\u0010!\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b!\u0010\u000bJ?\u0010)\u001a\u00020\t2.\u0010&\u001a*\u0012\u0004\u0012\u00020#\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0$0\"j\u0014\u0012\u0004\u0012\u00020#\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0$`%H\u0000¢\u0006\u0004\b'\u0010(J\u0017\u0010-\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u0000H\u0000¢\u0006\u0004\b+\u0010,R$\u0010.\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u0010\u0006\"\u0004\b1\u00102R$\u00103\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u0010\u000e\"\u0004\b6\u00107R$\u00108\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b8\u0010/\u001a\u0004\b9\u0010\u0006\"\u0004\b:\u00102R$\u0010;\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b;\u00104\u001a\u0004\b<\u0010\u000e\"\u0004\b=\u00107R$\u0010>\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b>\u00104\u001a\u0004\b?\u0010\u000e\"\u0004\b@\u00107R$\u0010A\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bA\u00104\u001a\u0004\bB\u0010\u000e\"\u0004\bC\u00107R$\u0010D\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bD\u0010/\u001a\u0004\bE\u0010\u0006\"\u0004\bF\u00102R$\u0010G\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bG\u0010/\u001a\u0004\bH\u0010\u0006\"\u0004\bI\u00102R$\u0010J\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bJ\u0010/\u001a\u0004\bK\u0010\u0006\"\u0004\bL\u00102¨\u0006M"}, d2 = {"Lcom/faceunity/core/avatar/scene/BusinessSupport;", "Lcom/faceunity/core/avatar/base/BaseSceneAttribute;", "<init>", "()V", "", "getEnableSetAnimationTime", "()Ljava/lang/Boolean;", "enable", "needBackgroundThread", "LWe/s;", "setEnableSetAnimationTime", "(ZZ)V", "", "getAnimationDeltaTime", "()Ljava/lang/Float;", "time", "setAnimationDeltaTime", "(FZ)V", "resetAnimationTime", "(Z)V", "getEnableGroundReflection", "setEnableGroundReflection", "maxTransparency", "maxDistance", "setGroundReflectionParameters", "(FFZ)V", "height", "setGroundReflectionHeight", "getEnableHDRRGBA16F", "setEnableHDRRGBA16F", "getEnableTrigger", "setEnableTrigger", "getEnableRender", "setEnableRender", "Ljava/util/LinkedHashMap;", "", "Lkotlin/Function0;", "Lkotlin/collections/LinkedHashMap;", "params", "loadParams$lib_core_release", "(Ljava/util/LinkedHashMap;)V", "loadParams", "businessSupport", "clone$lib_core_release", "(Lcom/faceunity/core/avatar/scene/BusinessSupport;)V", "clone", "mEnableSetAnimationTime", "Ljava/lang/Boolean;", "getMEnableSetAnimationTime$lib_core_release", "setMEnableSetAnimationTime$lib_core_release", "(Ljava/lang/Boolean;)V", "mAnimationDeltaTime", "Ljava/lang/Float;", "getMAnimationDeltaTime$lib_core_release", "setMAnimationDeltaTime$lib_core_release", "(Ljava/lang/Float;)V", "mEnableGroundReflection", "getMEnableGroundReflection$lib_core_release", "setMEnableGroundReflection$lib_core_release", "mGroundReflectionMaxTransparency", "getMGroundReflectionMaxTransparency$lib_core_release", "setMGroundReflectionMaxTransparency$lib_core_release", "mGroundReflectionMaxDistance", "getMGroundReflectionMaxDistance$lib_core_release", "setMGroundReflectionMaxDistance$lib_core_release", "mGroundReflectionHeight", "getMGroundReflectionHeight$lib_core_release", "setMGroundReflectionHeight$lib_core_release", "mEnableHDRRGBA16F", "getMEnableHDRRGBA16F$lib_core_release", "setMEnableHDRRGBA16F$lib_core_release", "mEnableTrigger", "getMEnableTrigger$lib_core_release", "setMEnableTrigger$lib_core_release", "mEnableRender", "getMEnableRender$lib_core_release", "setMEnableRender$lib_core_release", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class BusinessSupport extends BaseSceneAttribute {
    private Float mAnimationDeltaTime;
    private Boolean mEnableGroundReflection;
    private Boolean mEnableHDRRGBA16F;
    private Boolean mEnableRender;
    private Boolean mEnableSetAnimationTime;
    private Boolean mEnableTrigger;
    private Float mGroundReflectionHeight;
    private Float mGroundReflectionMaxDistance;
    private Float mGroundReflectionMaxTransparency;

    public static /* synthetic */ void resetAnimationTime$default(BusinessSupport businessSupport, boolean z4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z4 = true;
        }
        businessSupport.resetAnimationTime(z4);
    }

    public static /* synthetic */ void setAnimationDeltaTime$default(BusinessSupport businessSupport, float f10, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        businessSupport.setAnimationDeltaTime(f10, z4);
    }

    public static /* synthetic */ void setEnableGroundReflection$default(BusinessSupport businessSupport, boolean z4, boolean z7, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z7 = true;
        }
        businessSupport.setEnableGroundReflection(z4, z7);
    }

    public static /* synthetic */ void setEnableHDRRGBA16F$default(BusinessSupport businessSupport, boolean z4, boolean z7, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z7 = true;
        }
        businessSupport.setEnableHDRRGBA16F(z4, z7);
    }

    public static /* synthetic */ void setEnableRender$default(BusinessSupport businessSupport, boolean z4, boolean z7, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z7 = true;
        }
        businessSupport.setEnableRender(z4, z7);
    }

    public static /* synthetic */ void setEnableSetAnimationTime$default(BusinessSupport businessSupport, boolean z4, boolean z7, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z7 = true;
        }
        businessSupport.setEnableSetAnimationTime(z4, z7);
    }

    public static /* synthetic */ void setEnableTrigger$default(BusinessSupport businessSupport, boolean z4, boolean z7, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z7 = true;
        }
        businessSupport.setEnableTrigger(z4, z7);
    }

    public static /* synthetic */ void setGroundReflectionHeight$default(BusinessSupport businessSupport, float f10, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        businessSupport.setGroundReflectionHeight(f10, z4);
    }

    public static /* synthetic */ void setGroundReflectionParameters$default(BusinessSupport businessSupport, float f10, float f11, boolean z4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z4 = true;
        }
        businessSupport.setGroundReflectionParameters(f10, f11, z4);
    }

    public final void clone$lib_core_release(BusinessSupport businessSupport) {
        l.f(businessSupport, "businessSupport");
        this.mEnableSetAnimationTime = businessSupport.mEnableSetAnimationTime;
        this.mAnimationDeltaTime = businessSupport.mAnimationDeltaTime;
        this.mEnableGroundReflection = businessSupport.mEnableGroundReflection;
        this.mGroundReflectionMaxTransparency = businessSupport.mGroundReflectionMaxTransparency;
        this.mGroundReflectionMaxDistance = businessSupport.mGroundReflectionMaxDistance;
        this.mEnableHDRRGBA16F = businessSupport.mEnableHDRRGBA16F;
        this.mEnableTrigger = businessSupport.mEnableTrigger;
        this.mEnableRender = businessSupport.mEnableRender;
    }

    /* JADX INFO: renamed from: getAnimationDeltaTime, reason: from getter */
    public final Float getMAnimationDeltaTime() {
        return this.mAnimationDeltaTime;
    }

    /* JADX INFO: renamed from: getEnableGroundReflection, reason: from getter */
    public final Boolean getMEnableGroundReflection() {
        return this.mEnableGroundReflection;
    }

    /* JADX INFO: renamed from: getEnableHDRRGBA16F, reason: from getter */
    public final Boolean getMEnableHDRRGBA16F() {
        return this.mEnableHDRRGBA16F;
    }

    /* JADX INFO: renamed from: getEnableRender, reason: from getter */
    public final Boolean getMEnableRender() {
        return this.mEnableRender;
    }

    /* JADX INFO: renamed from: getEnableSetAnimationTime, reason: from getter */
    public final Boolean getMEnableSetAnimationTime() {
        return this.mEnableSetAnimationTime;
    }

    /* JADX INFO: renamed from: getEnableTrigger, reason: from getter */
    public final Boolean getMEnableTrigger() {
        return this.mEnableTrigger;
    }

    public final Float getMAnimationDeltaTime$lib_core_release() {
        return this.mAnimationDeltaTime;
    }

    public final Boolean getMEnableGroundReflection$lib_core_release() {
        return this.mEnableGroundReflection;
    }

    public final Boolean getMEnableHDRRGBA16F$lib_core_release() {
        return this.mEnableHDRRGBA16F;
    }

    public final Boolean getMEnableRender$lib_core_release() {
        return this.mEnableRender;
    }

    public final Boolean getMEnableSetAnimationTime$lib_core_release() {
        return this.mEnableSetAnimationTime;
    }

    public final Boolean getMEnableTrigger$lib_core_release() {
        return this.mEnableTrigger;
    }

    /* JADX INFO: renamed from: getMGroundReflectionHeight$lib_core_release, reason: from getter */
    public final Float getMGroundReflectionHeight() {
        return this.mGroundReflectionHeight;
    }

    /* JADX INFO: renamed from: getMGroundReflectionMaxDistance$lib_core_release, reason: from getter */
    public final Float getMGroundReflectionMaxDistance() {
        return this.mGroundReflectionMaxDistance;
    }

    /* JADX INFO: renamed from: getMGroundReflectionMaxTransparency$lib_core_release, reason: from getter */
    public final Float getMGroundReflectionMaxTransparency() {
        return this.mGroundReflectionMaxTransparency;
    }

    public final void loadParams$lib_core_release(LinkedHashMap<String, InterfaceC2906a<s>> params) {
        l.f(params, "params");
        Boolean bool = this.mEnableSetAnimationTime;
        if (bool != null) {
            params.put(getMSceneId() + "_enableSetAnimationTime", new BusinessSupport$loadParams$$inlined$let$lambda$1(bool.booleanValue(), this, params));
        }
        Float f10 = this.mAnimationDeltaTime;
        if (f10 != null) {
            params.put(getMSceneId() + "_setAnimationDeltaTime", new BusinessSupport$loadParams$$inlined$let$lambda$2(f10.floatValue(), this, params));
        }
        Boolean bool2 = this.mEnableGroundReflection;
        if (bool2 != null) {
            params.put(getMSceneId() + "_enableGroundReflection", new BusinessSupport$loadParams$$inlined$let$lambda$3(bool2.booleanValue(), this, params));
        }
        Float f11 = this.mGroundReflectionMaxTransparency;
        if (f11 != null) {
            float fFloatValue = f11.floatValue();
            Float f12 = this.mGroundReflectionMaxDistance;
            if (f12 != null) {
                params.put(getMSceneId() + "_setGroundReflectionParameters", new BusinessSupport$loadParams$$inlined$let$lambda$4(f12.floatValue(), fFloatValue, this, params));
            }
        }
        Float f13 = this.mGroundReflectionHeight;
        if (f13 != null) {
            params.put(getMSceneId() + "_setGroundReflectionHeight", new BusinessSupport$loadParams$$inlined$let$lambda$5(f13.floatValue(), this, params));
        }
        Boolean bool3 = this.mEnableHDRRGBA16F;
        if (bool3 != null) {
            params.put(getMSceneId() + "_enableHDRRGBA16F", new BusinessSupport$loadParams$$inlined$let$lambda$6(bool3.booleanValue(), this, params));
        }
        Boolean bool4 = this.mEnableTrigger;
        if (bool4 != null) {
            params.put(getMSceneId() + "_enableTrigger", new BusinessSupport$loadParams$$inlined$let$lambda$7(bool4.booleanValue(), this, params));
        }
        Boolean bool5 = this.mEnableRender;
        if (bool5 != null) {
            params.put(getMSceneId() + "_enableRender", new BusinessSupport$loadParams$$inlined$let$lambda$8(bool5.booleanValue(), this, params));
        }
        setHasLoaded$lib_core_release(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void resetAnimationTime() {
        resetAnimationTime$default(this, false, 1, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setAnimationDeltaTime(float f10) {
        setAnimationDeltaTime$default(this, f10, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setEnableGroundReflection(boolean z4) {
        setEnableGroundReflection$default(this, z4, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setEnableHDRRGBA16F(boolean z4) {
        setEnableHDRRGBA16F$default(this, z4, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setEnableRender(boolean z4) {
        setEnableRender$default(this, z4, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setEnableSetAnimationTime(boolean z4) {
        setEnableSetAnimationTime$default(this, z4, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setEnableTrigger(boolean z4) {
        setEnableTrigger$default(this, z4, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setGroundReflectionHeight(float f10) {
        setGroundReflectionHeight$default(this, f10, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setGroundReflectionParameters(float f10, float f11) {
        setGroundReflectionParameters$default(this, f10, f11, false, 4, null);
    }

    public final void setMAnimationDeltaTime$lib_core_release(Float f10) {
        this.mAnimationDeltaTime = f10;
    }

    public final void setMEnableGroundReflection$lib_core_release(Boolean bool) {
        this.mEnableGroundReflection = bool;
    }

    public final void setMEnableHDRRGBA16F$lib_core_release(Boolean bool) {
        this.mEnableHDRRGBA16F = bool;
    }

    public final void setMEnableRender$lib_core_release(Boolean bool) {
        this.mEnableRender = bool;
    }

    public final void setMEnableSetAnimationTime$lib_core_release(Boolean bool) {
        this.mEnableSetAnimationTime = bool;
    }

    public final void setMEnableTrigger$lib_core_release(Boolean bool) {
        this.mEnableTrigger = bool;
    }

    public final void setMGroundReflectionHeight$lib_core_release(Float f10) {
        this.mGroundReflectionHeight = f10;
    }

    public final void setMGroundReflectionMaxDistance$lib_core_release(Float f10) {
        this.mGroundReflectionMaxDistance = f10;
    }

    public final void setMGroundReflectionMaxTransparency$lib_core_release(Float f10) {
        this.mGroundReflectionMaxTransparency = f10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void resetAnimationTime(boolean needBackgroundThread) {
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().resetAnimationTime(getMSceneId(), needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setAnimationDeltaTime(float time, boolean needBackgroundThread) {
        this.mAnimationDeltaTime = Float.valueOf(time);
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setAnimationDeltaTime(getMSceneId(), time, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setEnableGroundReflection(boolean enable, boolean needBackgroundThread) {
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().enableGroundReflection(getMSceneId(), enable, needBackgroundThread);
        }
        this.mEnableGroundReflection = Boolean.valueOf(enable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setEnableHDRRGBA16F(boolean enable, boolean needBackgroundThread) {
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().enableHDRRGBA16F(getMSceneId(), enable, needBackgroundThread);
        }
        this.mEnableHDRRGBA16F = Boolean.valueOf(enable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setEnableRender(boolean enable, boolean needBackgroundThread) {
        this.mEnableRender = Boolean.valueOf(enable);
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().enableRender(getMSceneId(), enable, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setEnableSetAnimationTime(boolean enable, boolean needBackgroundThread) {
        this.mEnableSetAnimationTime = Boolean.valueOf(enable);
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().enableSetAnimationTime(getMSceneId(), enable, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setEnableTrigger(boolean enable, boolean needBackgroundThread) {
        this.mEnableTrigger = Boolean.valueOf(enable);
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().enableTrigger(getMSceneId(), enable, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setGroundReflectionHeight(float height, boolean needBackgroundThread) {
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setGroundReflectionHeight(getMSceneId(), height, needBackgroundThread);
        }
        this.mGroundReflectionHeight = Float.valueOf(height);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setGroundReflectionParameters(float maxTransparency, float maxDistance, boolean needBackgroundThread) {
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setGroundReflectionParameters(getMSceneId(), maxTransparency, maxDistance, needBackgroundThread);
        }
        this.mGroundReflectionMaxTransparency = Float.valueOf(maxTransparency);
        this.mGroundReflectionMaxDistance = Float.valueOf(maxDistance);
    }
}
