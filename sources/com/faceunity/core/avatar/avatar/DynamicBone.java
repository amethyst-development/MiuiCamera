package com.faceunity.core.avatar.avatar;

import We.s;
import androidx.annotation.Nullable;
import com.faceunity.core.avatar.base.BaseAvatarAttribute;
import com.faceunity.core.entity.FUBundleData;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\f\u0010\u0006J!\u0010\r\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000bJ)\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u000bJ#\u0010\u0014\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0014\u0010\u000bJ?\u0010\u001c\u001a\u00020\t2.\u0010\u0019\u001a*\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00170\u0015j\u0014\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0017`\u0018H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010 \u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u001e\u0010\u001fR$\u0010!\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0006\"\u0004\b$\u0010%R$\u0010&\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b&\u0010\"\u001a\u0004\b'\u0010\u0006\"\u0004\b(\u0010%¨\u0006)"}, d2 = {"Lcom/faceunity/core/avatar/avatar/DynamicBone;", "Lcom/faceunity/core/avatar/base/BaseAvatarAttribute;", "<init>", "()V", "", "getEnableModelMatToBone", "()Ljava/lang/Boolean;", "enable", "needBackgroundThread", "LWe/s;", "setEnableModelMatToBone", "(ZZ)V", "getEnableTeleportMode", "setEnableTeleportMode", "Lcom/faceunity/core/entity/FUBundleData;", "bundle", "setEnableSingleDynamicBone", "(Lcom/faceunity/core/entity/FUBundleData;ZZ)V", "isImmediate", "refresh", "reset", "Ljava/util/LinkedHashMap;", "", "Lkotlin/Function0;", "Lkotlin/collections/LinkedHashMap;", "params", "loadParams$lib_core_release", "(Ljava/util/LinkedHashMap;)V", "loadParams", "dynamicBone", "clone$lib_core_release", "(Lcom/faceunity/core/avatar/avatar/DynamicBone;)V", "clone", "mEnableModelMatToBone", "Ljava/lang/Boolean;", "getMEnableModelMatToBone$lib_core_release", "setMEnableModelMatToBone$lib_core_release", "(Ljava/lang/Boolean;)V", "mEnableTeleportMode", "getMEnableTeleportMode$lib_core_release", "setMEnableTeleportMode$lib_core_release", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class DynamicBone extends BaseAvatarAttribute {
    private Boolean mEnableModelMatToBone;
    private Boolean mEnableTeleportMode;

    public static /* synthetic */ void refresh$default(DynamicBone dynamicBone, boolean z4, boolean z7, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z4 = true;
        }
        if ((i10 & 2) != 0) {
            z7 = true;
        }
        dynamicBone.refresh(z4, z7);
    }

    public static /* synthetic */ void reset$default(DynamicBone dynamicBone, boolean z4, boolean z7, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z4 = true;
        }
        if ((i10 & 2) != 0) {
            z7 = true;
        }
        dynamicBone.reset(z4, z7);
    }

    public static /* synthetic */ void setEnableModelMatToBone$default(DynamicBone dynamicBone, boolean z4, boolean z7, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z7 = true;
        }
        dynamicBone.setEnableModelMatToBone(z4, z7);
    }

    public static /* synthetic */ void setEnableSingleDynamicBone$default(DynamicBone dynamicBone, FUBundleData fUBundleData, boolean z4, boolean z7, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z7 = true;
        }
        dynamicBone.setEnableSingleDynamicBone(fUBundleData, z4, z7);
    }

    public static /* synthetic */ void setEnableTeleportMode$default(DynamicBone dynamicBone, boolean z4, boolean z7, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z7 = true;
        }
        dynamicBone.setEnableTeleportMode(z4, z7);
    }

    public final void clone$lib_core_release(DynamicBone dynamicBone) {
        l.f(dynamicBone, "dynamicBone");
        this.mEnableModelMatToBone = dynamicBone.mEnableModelMatToBone;
        this.mEnableTeleportMode = dynamicBone.mEnableTeleportMode;
    }

    @Nullable
    /* JADX INFO: renamed from: getEnableModelMatToBone, reason: from getter */
    public final Boolean getMEnableModelMatToBone() {
        return this.mEnableModelMatToBone;
    }

    @Nullable
    /* JADX INFO: renamed from: getEnableTeleportMode, reason: from getter */
    public final Boolean getMEnableTeleportMode() {
        return this.mEnableTeleportMode;
    }

    public final Boolean getMEnableModelMatToBone$lib_core_release() {
        return this.mEnableModelMatToBone;
    }

    public final Boolean getMEnableTeleportMode$lib_core_release() {
        return this.mEnableTeleportMode;
    }

    public final void loadParams$lib_core_release(LinkedHashMap<String, InterfaceC2906a<s>> params) {
        l.f(params, "params");
        Boolean bool = this.mEnableModelMatToBone;
        if (bool != null) {
            params.put(getMAvatarId() + "_enableInstanceModelMatToBone", new DynamicBone$loadParams$$inlined$let$lambda$1(bool.booleanValue(), this, params));
        }
        Boolean bool2 = this.mEnableTeleportMode;
        if (bool2 != null) {
            params.put(getMAvatarId() + "_enableInstanceDynamicBoneTeleportMode", new DynamicBone$loadParams$$inlined$let$lambda$2(bool2.booleanValue(), this, params));
        }
        setHasLoaded$lib_core_release(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void refresh() {
        refresh$default(this, false, false, 3, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void reset() {
        reset$default(this, false, false, 3, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setEnableModelMatToBone(boolean z4) {
        setEnableModelMatToBone$default(this, z4, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setEnableSingleDynamicBone(FUBundleData fUBundleData, boolean z4) {
        setEnableSingleDynamicBone$default(this, fUBundleData, z4, false, 4, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setEnableTeleportMode(boolean z4) {
        setEnableTeleportMode$default(this, z4, false, 2, null);
    }

    public final void setMEnableModelMatToBone$lib_core_release(Boolean bool) {
        this.mEnableModelMatToBone = bool;
    }

    public final void setMEnableTeleportMode$lib_core_release(Boolean bool) {
        this.mEnableTeleportMode = bool;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void refresh(boolean z4) {
        refresh$default(this, z4, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void reset(boolean z4) {
        reset$default(this, z4, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setEnableModelMatToBone(boolean enable, boolean needBackgroundThread) {
        this.mEnableModelMatToBone = Boolean.valueOf(enable);
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().enableInstanceModelMatToBone(getMAvatarId(), enable, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setEnableSingleDynamicBone(FUBundleData bundle, boolean enable, boolean needBackgroundThread) {
        l.f(bundle, "bundle");
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().enableInstanceSingleDynamicBone(getMAvatarId(), bundle, enable, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setEnableTeleportMode(boolean enable, boolean needBackgroundThread) {
        this.mEnableTeleportMode = Boolean.valueOf(enable);
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().enableInstanceDynamicBoneTeleportMode(getMAvatarId(), enable, needBackgroundThread);
        }
    }

    public final void refresh(boolean isImmediate, boolean needBackgroundThread) {
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().refreshInstanceDynamicBone(getMAvatarId(), isImmediate, needBackgroundThread);
        }
    }

    public final void reset(boolean isImmediate, boolean needBackgroundThread) {
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().resetInstanceDynamicBone(getMAvatarId(), isImmediate, needBackgroundThread);
        }
    }
}
