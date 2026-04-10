package com.faceunity.core.entity;

import com.faceunity.core.enumeration.FUSceneCustomTextureModeEnum;
import com.faceunity.core.faceunity.FUSceneKit;
import com.xiaomi.onetrack.api.al;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0017\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0019\u001a\u00020\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/faceunity/core/entity/FUSceneCustomTextureBundleData;", "Lcom/faceunity/core/entity/FUBundleData;", "", al.f19770I, "Lcom/faceunity/core/entity/FUCustomTexture;", "texture", "Lcom/faceunity/core/enumeration/FUSceneCustomTextureModeEnum;", "mode", "<init>", "(Ljava/lang/String;Lcom/faceunity/core/entity/FUCustomTexture;Lcom/faceunity/core/enumeration/FUSceneCustomTextureModeEnum;)V", "customTexture", "", "needBackgroundThread", "LWe/s;", "setCustomTexture", "(Lcom/faceunity/core/entity/FUCustomTexture;Z)V", "clone", "()Lcom/faceunity/core/entity/FUBundleData;", "", "mSceneId", "J", "getMSceneId$lib_core_release", "()J", "setMSceneId$lib_core_release", "(J)V", "isForeground", "Z", "isForeground$lib_core_release", "()Z", "setForeground$lib_core_release", "(Z)V", "Lcom/faceunity/core/entity/FUCustomTexture;", "getTexture", "()Lcom/faceunity/core/entity/FUCustomTexture;", "setTexture", "(Lcom/faceunity/core/entity/FUCustomTexture;)V", "Lcom/faceunity/core/enumeration/FUSceneCustomTextureModeEnum;", "getMode", "()Lcom/faceunity/core/enumeration/FUSceneCustomTextureModeEnum;", "setMode", "(Lcom/faceunity/core/enumeration/FUSceneCustomTextureModeEnum;)V", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class FUSceneCustomTextureBundleData extends FUBundleData {
    private boolean isForeground;
    private long mSceneId;
    private FUSceneCustomTextureModeEnum mode;
    private FUCustomTexture texture;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public FUSceneCustomTextureBundleData(String str) {
        this(str, null, null, 6, null);
    }

    public static /* synthetic */ void setCustomTexture$default(FUSceneCustomTextureBundleData fUSceneCustomTextureBundleData, FUCustomTexture fUCustomTexture, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        fUSceneCustomTextureBundleData.setCustomTexture(fUCustomTexture, z4);
    }

    @Override // com.faceunity.core.entity.FUBundleData
    public FUBundleData clone() {
        String path = getPath();
        FUCustomTexture fUCustomTexture = this.texture;
        return new FUSceneCustomTextureBundleData(path, fUCustomTexture != null ? fUCustomTexture.clone() : null, this.mode);
    }

    /* JADX INFO: renamed from: getMSceneId$lib_core_release, reason: from getter */
    public final long getMSceneId() {
        return this.mSceneId;
    }

    public final FUSceneCustomTextureModeEnum getMode() {
        return this.mode;
    }

    public final FUCustomTexture getTexture() {
        return this.texture;
    }

    /* JADX INFO: renamed from: isForeground$lib_core_release, reason: from getter */
    public final boolean getIsForeground() {
        return this.isForeground;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setCustomTexture(FUCustomTexture fUCustomTexture) {
        setCustomTexture$default(this, fUCustomTexture, false, 2, null);
    }

    public final void setForeground$lib_core_release(boolean z4) {
        this.isForeground = z4;
    }

    public final void setMSceneId$lib_core_release(long j10) {
        this.mSceneId = j10;
    }

    public final void setMode(FUSceneCustomTextureModeEnum fUSceneCustomTextureModeEnum) {
        l.f(fUSceneCustomTextureModeEnum, "<set-?>");
        this.mode = fUSceneCustomTextureModeEnum;
    }

    public final void setTexture(FUCustomTexture fUCustomTexture) {
        this.texture = fUCustomTexture;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public FUSceneCustomTextureBundleData(String str, FUCustomTexture fUCustomTexture) {
        this(str, fUCustomTexture, null, 4, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setCustomTexture(FUCustomTexture customTexture, boolean needBackgroundThread) {
        l.f(customTexture, "customTexture");
        this.texture = customTexture;
        FUSceneKit.INSTANCE.getInstance().getMFUAvatarController$lib_core_release().setCustomTexture(this.mSceneId, this, needBackgroundThread);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FUSceneCustomTextureBundleData(String path, FUCustomTexture fUCustomTexture, FUSceneCustomTextureModeEnum mode) {
        super(path, null, null, null, 14, null);
        l.f(path, "path");
        l.f(mode, "mode");
        this.texture = fUCustomTexture;
        this.mode = mode;
        this.mSceneId = -1L;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000b: CONSTRUCTOR 
      (r1v0 java.lang.String)
      (wrap:com.faceunity.core.entity.FUCustomTexture:?: TERNARY null = ((wrap:int:0x0000: ARITH (r4v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (null com.faceunity.core.entity.FUCustomTexture) : (r2v0 com.faceunity.core.entity.FUCustomTexture))
      (wrap:com.faceunity.core.enumeration.FUSceneCustomTextureModeEnum:?: TERNARY null = ((wrap:int:0x0005: ARITH (r4v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (wrap:com.faceunity.core.enumeration.FUSceneCustomTextureModeEnum:0x0009: SGET  A[WRAPPED] (LINE:5) com.faceunity.core.enumeration.FUSceneCustomTextureModeEnum.STRETCH com.faceunity.core.enumeration.FUSceneCustomTextureModeEnum) : (r3v0 com.faceunity.core.enumeration.FUSceneCustomTextureModeEnum))
     A[MD:(java.lang.String, com.faceunity.core.entity.FUCustomTexture, com.faceunity.core.enumeration.FUSceneCustomTextureModeEnum):void (m)] (LINE:5) call: com.faceunity.core.entity.FUSceneCustomTextureBundleData.<init>(java.lang.String, com.faceunity.core.entity.FUCustomTexture, com.faceunity.core.enumeration.FUSceneCustomTextureModeEnum):void type: THIS */
    public /* synthetic */ FUSceneCustomTextureBundleData(String str, FUCustomTexture fUCustomTexture, FUSceneCustomTextureModeEnum fUSceneCustomTextureModeEnum, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : fUCustomTexture, (i10 & 4) != 0 ? FUSceneCustomTextureModeEnum.STRETCH : fUSceneCustomTextureModeEnum);
    }
}
