package com.faceunity.core.avatar.avatar;

import We.s;
import androidx.annotation.Nullable;
import com.faceunity.core.avatar.base.BaseAvatarAttribute;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J?\u0010\u0019\u001a\u00020\t2.\u0010\u0016\u001a*\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00140\u0012j\u0014\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0014`\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u001b\u0010\u001cR$\u0010\u001e\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0006\"\u0004\b!\u0010\"R$\u0010#\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010)\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b)\u0010$\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(R$\u0010,\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b,\u0010$\u001a\u0004\b-\u0010&\"\u0004\b.\u0010(¨\u0006/"}, d2 = {"Lcom/faceunity/core/avatar/avatar/EyeFocusToCamera;", "Lcom/faceunity/core/avatar/base/BaseAvatarAttribute;", "<init>", "()V", "", "getEnableEyeFocusToCamera", "()Ljava/lang/Boolean;", "enable", "needBackgroundThread", "LWe/s;", "setEnableEyeFocusToCamera", "(ZZ)V", "", "height", "distance", "weight", "setInstanceFocusEyeToCameraParams", "(FFFZ)V", "Ljava/util/LinkedHashMap;", "", "Lkotlin/Function0;", "Lkotlin/collections/LinkedHashMap;", "params", "loadParams$lib_core_release", "(Ljava/util/LinkedHashMap;)V", "loadParams", "eyeFocusToCamera", "clone$lib_core_release", "(Lcom/faceunity/core/avatar/avatar/EyeFocusToCamera;)V", "clone", "mEnableEyeFocusToCamera", "Ljava/lang/Boolean;", "getMEnableEyeFocusToCamera$lib_core_release", "setMEnableEyeFocusToCamera$lib_core_release", "(Ljava/lang/Boolean;)V", "mHeight", "Ljava/lang/Float;", "getMHeight$lib_core_release", "()Ljava/lang/Float;", "setMHeight$lib_core_release", "(Ljava/lang/Float;)V", "mDistance", "getMDistance$lib_core_release", "setMDistance$lib_core_release", "mWeight", "getMWeight$lib_core_release", "setMWeight$lib_core_release", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class EyeFocusToCamera extends BaseAvatarAttribute {
    private Float mDistance;
    private Boolean mEnableEyeFocusToCamera;
    private Float mHeight;
    private Float mWeight;

    public static /* synthetic */ void setEnableEyeFocusToCamera$default(EyeFocusToCamera eyeFocusToCamera, boolean z4, boolean z7, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z7 = true;
        }
        eyeFocusToCamera.setEnableEyeFocusToCamera(z4, z7);
    }

    public static /* synthetic */ void setInstanceFocusEyeToCameraParams$default(EyeFocusToCamera eyeFocusToCamera, float f10, float f11, float f12, boolean z4, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z4 = true;
        }
        eyeFocusToCamera.setInstanceFocusEyeToCameraParams(f10, f11, f12, z4);
    }

    public final void clone$lib_core_release(EyeFocusToCamera eyeFocusToCamera) {
        l.f(eyeFocusToCamera, "eyeFocusToCamera");
        this.mEnableEyeFocusToCamera = eyeFocusToCamera.mEnableEyeFocusToCamera;
        this.mHeight = eyeFocusToCamera.mHeight;
        this.mDistance = eyeFocusToCamera.mDistance;
        this.mWeight = eyeFocusToCamera.mWeight;
    }

    @Nullable
    /* JADX INFO: renamed from: getEnableEyeFocusToCamera, reason: from getter */
    public final Boolean getMEnableEyeFocusToCamera() {
        return this.mEnableEyeFocusToCamera;
    }

    /* JADX INFO: renamed from: getMDistance$lib_core_release, reason: from getter */
    public final Float getMDistance() {
        return this.mDistance;
    }

    public final Boolean getMEnableEyeFocusToCamera$lib_core_release() {
        return this.mEnableEyeFocusToCamera;
    }

    /* JADX INFO: renamed from: getMHeight$lib_core_release, reason: from getter */
    public final Float getMHeight() {
        return this.mHeight;
    }

    /* JADX INFO: renamed from: getMWeight$lib_core_release, reason: from getter */
    public final Float getMWeight() {
        return this.mWeight;
    }

    public final void loadParams$lib_core_release(LinkedHashMap<String, InterfaceC2906a<s>> params) {
        l.f(params, "params");
        Boolean bool = this.mEnableEyeFocusToCamera;
        if (bool != null) {
            params.put(getMAvatarId() + "_enableInstanceFocusEyeToCamera", new EyeFocusToCamera$loadParams$$inlined$let$lambda$1(bool.booleanValue(), this, params));
        }
        Float f10 = this.mWeight;
        if (f10 != null) {
            params.put(getMAvatarId() + "_setInstanceFocusEyeToCameraParams", new EyeFocusToCamera$loadParams$$inlined$let$lambda$2(f10.floatValue(), this, params));
        }
        setHasLoaded$lib_core_release(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setEnableEyeFocusToCamera(boolean z4) {
        setEnableEyeFocusToCamera$default(this, z4, false, 2, null);
    }

    public final void setInstanceFocusEyeToCameraParams(float height, float distance, float weight, boolean needBackgroundThread) {
        this.mHeight = Float.valueOf(height);
        this.mDistance = Float.valueOf(distance);
        this.mWeight = Float.valueOf(weight);
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceFocusEyeToCameraParams(getMAvatarId(), height, distance, weight, needBackgroundThread);
        }
    }

    public final void setMDistance$lib_core_release(Float f10) {
        this.mDistance = f10;
    }

    public final void setMEnableEyeFocusToCamera$lib_core_release(Boolean bool) {
        this.mEnableEyeFocusToCamera = bool;
    }

    public final void setMHeight$lib_core_release(Float f10) {
        this.mHeight = f10;
    }

    public final void setMWeight$lib_core_release(Float f10) {
        this.mWeight = f10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setEnableEyeFocusToCamera(boolean enable, boolean needBackgroundThread) {
        this.mEnableEyeFocusToCamera = Boolean.valueOf(enable);
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().enableInstanceFocusEyeToCamera(getMAvatarId(), enable, needBackgroundThread);
        }
    }
}
