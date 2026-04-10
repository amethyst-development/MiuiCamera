package com.faceunity.core.avatar.scene;

import androidx.annotation.Nullable;
import com.faceunity.core.avatar.base.BaseSceneAttribute;
import com.faceunity.core.entity.FUAnimationBundleData;
import com.faceunity.toolbox.utils.FULogger;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 *2\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0012\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0012\u0010\u000eJ\u0019\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0015\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\t2\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0016\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\t2\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0017\u0010\u0014J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010 \u001a\u00020\t2\u0016\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u001bj\b\u0012\u0004\u0012\u00020\u0004`\u001cH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010$\u001a\u00020\t2\u0006\u0010!\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\"\u0010#R$\u0010%\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0010\"\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/faceunity/core/avatar/scene/CameraAnimation;", "Lcom/faceunity/core/avatar/base/BaseSceneAttribute;", "<init>", "()V", "Lcom/faceunity/core/entity/FUAnimationBundleData;", "oldBundle", "newBundle", "", "needBackgroundThread", "LWe/s;", "doCameraAnimationReplace", "(Lcom/faceunity/core/entity/FUAnimationBundleData;Lcom/faceunity/core/entity/FUAnimationBundleData;Z)V", "data", "doPlayAnimation", "(Lcom/faceunity/core/entity/FUAnimationBundleData;Z)V", "getAnimation", "()Lcom/faceunity/core/entity/FUAnimationBundleData;", "animation", "setAnimation", "playAnimation", "(Z)V", "startCurrentAnimation", "pauseCurrentAnimation", "resetCurrentAnimation", "", "getAnimationFrameNumber", "(Lcom/faceunity/core/entity/FUAnimationBundleData;)I", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "bundles", "loadParams$lib_core_release", "(Ljava/util/ArrayList;)V", "loadParams", "cameraAnimation", "clone$lib_core_release", "(Lcom/faceunity/core/avatar/scene/CameraAnimation;)V", "clone", "mAnimationBundleData", "Lcom/faceunity/core/entity/FUAnimationBundleData;", "getMAnimationBundleData$lib_core_release", "setMAnimationBundleData$lib_core_release", "(Lcom/faceunity/core/entity/FUAnimationBundleData;)V", "Companion", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class CameraAnimation extends BaseSceneAttribute {
    public static final String TAG = "KIT_SceneCameraAnimation";
    private volatile FUAnimationBundleData mAnimationBundleData;

    private final void doCameraAnimationReplace(FUAnimationBundleData oldBundle, FUAnimationBundleData newBundle, boolean needBackgroundThread) {
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().replaceCameraAnimationData(getMSceneId(), oldBundle, newBundle, needBackgroundThread);
        }
    }

    private final void doPlayAnimation(FUAnimationBundleData data, boolean needBackgroundThread) {
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().playCameraAnimation(getMSceneId(), data, needBackgroundThread);
        }
    }

    public static /* synthetic */ void pauseCurrentAnimation$default(CameraAnimation cameraAnimation, boolean z4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z4 = true;
        }
        cameraAnimation.pauseCurrentAnimation(z4);
    }

    public static /* synthetic */ void playAnimation$default(CameraAnimation cameraAnimation, boolean z4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z4 = true;
        }
        cameraAnimation.playAnimation(z4);
    }

    public static /* synthetic */ void resetCurrentAnimation$default(CameraAnimation cameraAnimation, boolean z4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z4 = true;
        }
        cameraAnimation.resetCurrentAnimation(z4);
    }

    public static /* synthetic */ void setAnimation$default(CameraAnimation cameraAnimation, FUAnimationBundleData fUAnimationBundleData, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        cameraAnimation.setAnimation(fUAnimationBundleData, z4);
    }

    public static /* synthetic */ void startCurrentAnimation$default(CameraAnimation cameraAnimation, boolean z4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z4 = true;
        }
        cameraAnimation.startCurrentAnimation(z4);
    }

    public final void clone$lib_core_release(CameraAnimation cameraAnimation) {
        l.f(cameraAnimation, "cameraAnimation");
        FUAnimationBundleData fUAnimationBundleData = cameraAnimation.mAnimationBundleData;
        this.mAnimationBundleData = fUAnimationBundleData != null ? fUAnimationBundleData.clone() : null;
    }

    @Nullable
    /* JADX INFO: renamed from: getAnimation, reason: from getter */
    public final FUAnimationBundleData getMAnimationBundleData() {
        return this.mAnimationBundleData;
    }

    public final int getAnimationFrameNumber(FUAnimationBundleData animation) {
        l.f(animation, "animation");
        return getMFUAvatarController$lib_core_release().getCameraAnimationFrameNumber(animation);
    }

    public final FUAnimationBundleData getMAnimationBundleData$lib_core_release() {
        return this.mAnimationBundleData;
    }

    public final void loadParams$lib_core_release(ArrayList<FUAnimationBundleData> bundles) {
        l.f(bundles, "bundles");
        FUAnimationBundleData fUAnimationBundleData = this.mAnimationBundleData;
        if (fUAnimationBundleData != null) {
            bundles.add(fUAnimationBundleData);
        }
        setHasLoaded$lib_core_release(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void pauseCurrentAnimation() {
        pauseCurrentAnimation$default(this, false, 1, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void playAnimation() {
        playAnimation$default(this, false, 1, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void resetCurrentAnimation() {
        resetCurrentAnimation$default(this, false, 1, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setAnimation(FUAnimationBundleData fUAnimationBundleData) {
        setAnimation$default(this, fUAnimationBundleData, false, 2, null);
    }

    public final void setMAnimationBundleData$lib_core_release(FUAnimationBundleData fUAnimationBundleData) {
        this.mAnimationBundleData = fUAnimationBundleData;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void startCurrentAnimation() {
        startCurrentAnimation$default(this, false, 1, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void pauseCurrentAnimation(boolean needBackgroundThread) {
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().pauseCameraAnimation(getMSceneId(), needBackgroundThread);
        } else {
            FULogger.w(TAG, "scene should be loaded to controller first");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void playAnimation(boolean needBackgroundThread) {
        FUAnimationBundleData fUAnimationBundleData = this.mAnimationBundleData;
        if (fUAnimationBundleData != null) {
            doPlayAnimation(fUAnimationBundleData, needBackgroundThread);
        } else {
            FULogger.w(TAG, "animation bundle has not added");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void resetCurrentAnimation(boolean needBackgroundThread) {
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().resetCameraAnimation(getMSceneId(), needBackgroundThread);
        } else {
            FULogger.w(TAG, "scene should be loaded to controller first");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setAnimation(FUAnimationBundleData animation, boolean needBackgroundThread) {
        FUAnimationBundleData fUAnimationBundleData = this.mAnimationBundleData;
        if (l.a(fUAnimationBundleData, animation) || !(animation == null || fUAnimationBundleData == null || !l.a(animation.getPath(), fUAnimationBundleData.getPath()))) {
            FULogger.w(TAG, "animation has same set");
        } else {
            doCameraAnimationReplace(fUAnimationBundleData, animation, needBackgroundThread);
            this.mAnimationBundleData = animation;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void startCurrentAnimation(boolean needBackgroundThread) {
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().startCameraAnimation(getMSceneId(), needBackgroundThread);
        } else {
            FULogger.w(TAG, "scene should be loaded to controller first");
        }
    }
}
