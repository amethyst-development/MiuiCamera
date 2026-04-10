package com.faceunity.core.avatar.base;

import Ag.a;
import We.f;
import com.faceunity.core.avatar.control.AvatarController;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\"\u0010\u000b\u001a\u00020\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0012\u001a\u00020\u00118\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/faceunity/core/avatar/base/BaseAvatarAttribute;", "", "<init>", "()V", "Lcom/faceunity/core/avatar/control/AvatarController;", "mFUAvatarController$delegate", "LWe/f;", "getMFUAvatarController$lib_core_release", "()Lcom/faceunity/core/avatar/control/AvatarController;", "mFUAvatarController", "", "mAvatarId", "J", "getMAvatarId$lib_core_release", "()J", "setMAvatarId$lib_core_release", "(J)V", "", "hasLoaded", "Z", "getHasLoaded$lib_core_release", "()Z", "setHasLoaded$lib_core_release", "(Z)V", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public abstract class BaseAvatarAttribute {
    private boolean hasLoaded;

    /* JADX INFO: renamed from: mFUAvatarController$delegate, reason: from kotlin metadata */
    private final f mFUAvatarController = a.w(BaseAvatarAttribute$mFUAvatarController$2.INSTANCE);
    private long mAvatarId = -1;

    /* JADX INFO: renamed from: getHasLoaded$lib_core_release, reason: from getter */
    public final boolean getHasLoaded() {
        return this.hasLoaded;
    }

    /* JADX INFO: renamed from: getMAvatarId$lib_core_release, reason: from getter */
    public final long getMAvatarId() {
        return this.mAvatarId;
    }

    public final AvatarController getMFUAvatarController$lib_core_release() {
        return (AvatarController) this.mFUAvatarController.getValue();
    }

    public final void setHasLoaded$lib_core_release(boolean z4) {
        this.hasLoaded = z4;
    }

    public final void setMAvatarId$lib_core_release(long j10) {
        this.mAvatarId = j10;
    }
}
