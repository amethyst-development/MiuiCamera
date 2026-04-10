package com.faceunity.core.avatar.scene;

import We.s;
import androidx.annotation.Nullable;
import com.faceunity.core.avatar.base.BaseSceneAttribute;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u0012\u0010\u000eJ!\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\f2\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0014\u0010\u0011J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u0015\u0010\u000eJ!\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\f2\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0017\u0010\u0011J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u0018\u0010\u000eJ!\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\f2\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001a\u0010\u0011J?\u0010\"\u001a\u00020\t2.\u0010\u001f\u001a*\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001d0\u001bj\u0014\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001d`\u001eH\u0000¢\u0006\u0004\b \u0010!J\u0017\u0010&\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u0000H\u0000¢\u0006\u0004\b$\u0010%R$\u0010'\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u0006\"\u0004\b*\u0010+R$\u0010,\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u000e\"\u0004\b/\u00100R$\u00101\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b1\u0010-\u001a\u0004\b2\u0010\u000e\"\u0004\b3\u00100R$\u00104\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b4\u0010-\u001a\u0004\b5\u0010\u000e\"\u0004\b6\u00100R$\u00107\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b7\u0010-\u001a\u0004\b8\u0010\u000e\"\u0004\b9\u00100¨\u0006:"}, d2 = {"Lcom/faceunity/core/avatar/scene/Camera;", "Lcom/faceunity/core/avatar/base/BaseSceneAttribute;", "<init>", "()V", "", "getEnableRenderCamera", "()Ljava/lang/Boolean;", "enable", "needBackgroundThread", "LWe/s;", "setEnableRenderCamera", "(ZZ)V", "", "getRenderFov", "()Ljava/lang/Float;", "renderFov", "setRenderFov", "(FZ)V", "getRenderOrthSize", "renderOrthSize", "setRenderOrthSize", "getZNear", "zNear", "setZNear", "getZFar", "zFar", "setZFar", "Ljava/util/LinkedHashMap;", "", "Lkotlin/Function0;", "Lkotlin/collections/LinkedHashMap;", "params", "loadParams$lib_core_release", "(Ljava/util/LinkedHashMap;)V", "loadParams", "camera", "clone$lib_core_release", "(Lcom/faceunity/core/avatar/scene/Camera;)V", "clone", "mEnableRenderCamera", "Ljava/lang/Boolean;", "getMEnableRenderCamera$lib_core_release", "setMEnableRenderCamera$lib_core_release", "(Ljava/lang/Boolean;)V", "mRenderFov", "Ljava/lang/Float;", "getMRenderFov$lib_core_release", "setMRenderFov$lib_core_release", "(Ljava/lang/Float;)V", "mRenderOrthSize", "getMRenderOrthSize$lib_core_release", "setMRenderOrthSize$lib_core_release", "mZNear", "getMZNear$lib_core_release", "setMZNear$lib_core_release", "mZFar", "getMZFar$lib_core_release", "setMZFar$lib_core_release", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class Camera extends BaseSceneAttribute {
    private Boolean mEnableRenderCamera;
    private Float mRenderFov;
    private Float mRenderOrthSize;
    private Float mZFar;
    private Float mZNear;

    public static /* synthetic */ void setEnableRenderCamera$default(Camera camera, boolean z4, boolean z7, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z7 = true;
        }
        camera.setEnableRenderCamera(z4, z7);
    }

    public static /* synthetic */ void setRenderFov$default(Camera camera, float f10, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        camera.setRenderFov(f10, z4);
    }

    public static /* synthetic */ void setRenderOrthSize$default(Camera camera, float f10, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        camera.setRenderOrthSize(f10, z4);
    }

    public static /* synthetic */ void setZFar$default(Camera camera, float f10, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        camera.setZFar(f10, z4);
    }

    public static /* synthetic */ void setZNear$default(Camera camera, float f10, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        camera.setZNear(f10, z4);
    }

    public final void clone$lib_core_release(Camera camera) {
        l.f(camera, "camera");
        this.mEnableRenderCamera = camera.mEnableRenderCamera;
        this.mRenderFov = camera.mRenderFov;
        this.mRenderOrthSize = camera.mRenderOrthSize;
        this.mZNear = camera.mZNear;
        this.mZFar = camera.mZFar;
    }

    @Nullable
    /* JADX INFO: renamed from: getEnableRenderCamera, reason: from getter */
    public final Boolean getMEnableRenderCamera() {
        return this.mEnableRenderCamera;
    }

    public final Boolean getMEnableRenderCamera$lib_core_release() {
        return this.mEnableRenderCamera;
    }

    /* JADX INFO: renamed from: getMRenderFov$lib_core_release, reason: from getter */
    public final Float getMRenderFov() {
        return this.mRenderFov;
    }

    /* JADX INFO: renamed from: getMRenderOrthSize$lib_core_release, reason: from getter */
    public final Float getMRenderOrthSize() {
        return this.mRenderOrthSize;
    }

    /* JADX INFO: renamed from: getMZFar$lib_core_release, reason: from getter */
    public final Float getMZFar() {
        return this.mZFar;
    }

    /* JADX INFO: renamed from: getMZNear$lib_core_release, reason: from getter */
    public final Float getMZNear() {
        return this.mZNear;
    }

    @Nullable
    public final Float getRenderFov() {
        return this.mRenderFov;
    }

    @Nullable
    public final Float getRenderOrthSize() {
        return this.mRenderOrthSize;
    }

    @Nullable
    public final Float getZFar() {
        return this.mZFar;
    }

    @Nullable
    public final Float getZNear() {
        return this.mZNear;
    }

    public final void loadParams$lib_core_release(LinkedHashMap<String, InterfaceC2906a<s>> params) {
        l.f(params, "params");
        Boolean bool = this.mEnableRenderCamera;
        if (bool != null) {
            params.put(getMSceneId() + "_enableRenderCamera", new Camera$loadParams$$inlined$let$lambda$1(bool.booleanValue(), this, params));
        }
        Float f10 = this.mRenderFov;
        if (f10 != null) {
            params.put(getMSceneId() + "_setProjectionMatrixFov", new Camera$loadParams$$inlined$let$lambda$2(f10.floatValue(), this, params));
        }
        Float f11 = this.mRenderOrthSize;
        if (f11 != null) {
            params.put(getMSceneId() + "_setProjectionMatrixOrthoSize", new Camera$loadParams$$inlined$let$lambda$3(f11.floatValue(), this, params));
        }
        Float f12 = this.mZNear;
        if (f12 != null) {
            params.put(getMSceneId() + "_setProjectionMatrixZnear", new Camera$loadParams$$inlined$let$lambda$4(f12.floatValue(), this, params));
        }
        Float f13 = this.mZFar;
        if (f13 != null) {
            params.put(getMSceneId() + "_setProjectionMatrixZfar", new Camera$loadParams$$inlined$let$lambda$5(f13.floatValue(), this, params));
        }
        setHasLoaded$lib_core_release(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setEnableRenderCamera(boolean z4) {
        setEnableRenderCamera$default(this, z4, false, 2, null);
    }

    public final void setMEnableRenderCamera$lib_core_release(Boolean bool) {
        this.mEnableRenderCamera = bool;
    }

    public final void setMRenderFov$lib_core_release(Float f10) {
        this.mRenderFov = f10;
    }

    public final void setMRenderOrthSize$lib_core_release(Float f10) {
        this.mRenderOrthSize = f10;
    }

    public final void setMZFar$lib_core_release(Float f10) {
        this.mZFar = f10;
    }

    public final void setMZNear$lib_core_release(Float f10) {
        this.mZNear = f10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setRenderFov(float f10) {
        setRenderFov$default(this, f10, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setRenderOrthSize(float f10) {
        setRenderOrthSize$default(this, f10, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setZFar(float f10) {
        setZFar$default(this, f10, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setZNear(float f10) {
        setZNear$default(this, f10, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setEnableRenderCamera(boolean enable, boolean needBackgroundThread) {
        this.mEnableRenderCamera = Boolean.valueOf(enable);
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().enableRenderCamera(getMSceneId(), enable, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setRenderFov(float renderFov, boolean needBackgroundThread) {
        this.mRenderFov = Float.valueOf(renderFov);
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setProjectionMatrixFov(getMSceneId(), renderFov, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setRenderOrthSize(float renderOrthSize, boolean needBackgroundThread) {
        this.mRenderOrthSize = Float.valueOf(renderOrthSize);
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setProjectionMatrixOrthoSize(getMSceneId(), renderOrthSize, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setZFar(float zFar, boolean needBackgroundThread) {
        this.mZFar = Float.valueOf(zFar);
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setProjectionMatrixZfar(getMSceneId(), zFar, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setZNear(float zNear, boolean needBackgroundThread) {
        this.mZNear = Float.valueOf(zNear);
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setProjectionMatrixZnear(getMSceneId(), zNear, needBackgroundThread);
        }
    }
}
