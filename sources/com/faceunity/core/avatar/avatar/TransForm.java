package com.faceunity.core.avatar.avatar;

import We.s;
import androidx.annotation.Nullable;
import com.faceunity.core.avatar.base.BaseAvatarAttribute;
import com.faceunity.core.entity.FUCoordinate3DData;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b-\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0014\u0010\u0016J!\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00102\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0018\u0010\u0015J!\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00102\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0019\u0010\u0015J!\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00102\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u001a\u0010\u0015J)\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00102\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJI\u0010#\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u00102\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b#\u0010$JA\u0010&\u001a\u00020\n2\u0006\u0010%\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u00102\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b&\u0010'J!\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b)\u0010*J\u0011\u0010+\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b+\u0010,JE\u00103\u001a\u00020\n2\u0006\u0010-\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u00102\u0006\u0010/\u001a\u00020\u00102\u0006\u00100\u001a\u00020\u00102\u0006\u00101\u001a\u00020\u00102\u0006\u00102\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b3\u0010$J?\u0010;\u001a\u00020\n2.\u00108\u001a*\u0012\u0004\u0012\u000205\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0604j\u0014\u0012\u0004\u0012\u000205\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n06`7H\u0000¢\u0006\u0004\b9\u0010:J\u0017\u0010?\u001a\u00020\n2\u0006\u0010<\u001a\u00020\u0000H\u0000¢\u0006\u0004\b=\u0010>R$\u0010@\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010\u0006\"\u0004\bC\u0010DR\"\u0010E\u001a\u00020\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010\u0012\"\u0004\bH\u0010IR$\u0010J\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010,\"\u0004\bM\u0010NR$\u0010O\u001a\u0004\u0018\u00010\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR$\u0010U\u001a\u0004\u0018\u00010\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bU\u0010P\u001a\u0004\bV\u0010R\"\u0004\bW\u0010TR$\u0010X\u001a\u0004\u0018\u00010\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bX\u0010P\u001a\u0004\bY\u0010R\"\u0004\bZ\u0010TR$\u0010[\u001a\u0004\u0018\u00010\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b[\u0010P\u001a\u0004\b\\\u0010R\"\u0004\b]\u0010TR$\u0010^\u001a\u0004\u0018\u00010\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b^\u0010P\u001a\u0004\b_\u0010R\"\u0004\b`\u0010TR$\u0010a\u001a\u0004\u0018\u00010\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\ba\u0010P\u001a\u0004\bb\u0010R\"\u0004\bc\u0010T¨\u0006d"}, d2 = {"Lcom/faceunity/core/avatar/avatar/TransForm;", "Lcom/faceunity/core/avatar/base/BaseAvatarAttribute;", "<init>", "()V", "Lcom/faceunity/core/entity/FUCoordinate3DData;", "getPosition", "()Lcom/faceunity/core/entity/FUCoordinate3DData;", "position", "", "needBackgroundThread", "LWe/s;", "setPosition", "(Lcom/faceunity/core/entity/FUCoordinate3DData;Z)V", "", "frameCount", "(Lcom/faceunity/core/entity/FUCoordinate3DData;IZ)V", "", "getRotate", "()F", "rotate", "setRotate", "(FZ)V", "(FIZ)V", "delta", "setRotDelta", "setScaleDelta", "setTranslateDelta", "deltaX", "deltaY", "setDelatTranslationFromDeltaScreenCoord", "(FFZ)V", "xMinOffset", "yMinOffset", "xMaxOffset", "yMaxOffset", "setDelatTranslationFromDeltaScreenCoordWithLimit", "(FFFFFFZ)V", "value", "setInstanceTranslationZWithLimit", "(FFFFFZ)V", "enable", "setEnableRotateWithoutAnimationTranslation", "(ZZ)V", "getEnableRotateWithoutAnimationTranslation", "()Ljava/lang/Boolean;", "minX", "minY", "minZ", "maxX", "maxY", "maxZ", "setTargetPositionRange", "Ljava/util/LinkedHashMap;", "", "Lkotlin/Function0;", "Lkotlin/collections/LinkedHashMap;", "params", "loadParams$lib_core_release", "(Ljava/util/LinkedHashMap;)V", "loadParams", "transForm", "clone$lib_core_release", "(Lcom/faceunity/core/avatar/avatar/TransForm;)V", "clone", "mPosition", "Lcom/faceunity/core/entity/FUCoordinate3DData;", "getMPosition$lib_core_release", "setMPosition$lib_core_release", "(Lcom/faceunity/core/entity/FUCoordinate3DData;)V", "mRotate", "F", "getMRotate$lib_core_release", "setMRotate$lib_core_release", "(F)V", "mEnableInstanceRotateWithoutAnimationTranslation", "Ljava/lang/Boolean;", "getMEnableInstanceRotateWithoutAnimationTranslation$lib_core_release", "setMEnableInstanceRotateWithoutAnimationTranslation$lib_core_release", "(Ljava/lang/Boolean;)V", "mPositionRangeMinX", "Ljava/lang/Float;", "getMPositionRangeMinX$lib_core_release", "()Ljava/lang/Float;", "setMPositionRangeMinX$lib_core_release", "(Ljava/lang/Float;)V", "mPositionRangeMinY", "getMPositionRangeMinY$lib_core_release", "setMPositionRangeMinY$lib_core_release", "mPositionRangeMinZ", "getMPositionRangeMinZ$lib_core_release", "setMPositionRangeMinZ$lib_core_release", "mPositionRangeMaxX", "getMPositionRangeMaxX$lib_core_release", "setMPositionRangeMaxX$lib_core_release", "mPositionRangeMaxY", "getMPositionRangeMaxY$lib_core_release", "setMPositionRangeMaxY$lib_core_release", "mPositionRangeMaxZ", "getMPositionRangeMaxZ$lib_core_release", "setMPositionRangeMaxZ$lib_core_release", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class TransForm extends BaseAvatarAttribute {
    private Boolean mEnableInstanceRotateWithoutAnimationTranslation;
    private FUCoordinate3DData mPosition;
    private Float mPositionRangeMaxX;
    private Float mPositionRangeMaxY;
    private Float mPositionRangeMaxZ;
    private Float mPositionRangeMinX;
    private Float mPositionRangeMinY;
    private Float mPositionRangeMinZ;
    private float mRotate;

    public static /* synthetic */ void setDelatTranslationFromDeltaScreenCoord$default(TransForm transForm, float f10, float f11, boolean z4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z4 = true;
        }
        transForm.setDelatTranslationFromDeltaScreenCoord(f10, f11, z4);
    }

    public static /* synthetic */ void setDelatTranslationFromDeltaScreenCoordWithLimit$default(TransForm transForm, float f10, float f11, float f12, float f13, float f14, float f15, boolean z4, int i10, Object obj) {
        transForm.setDelatTranslationFromDeltaScreenCoordWithLimit(f10, f11, f12, f13, f14, f15, (i10 & 64) != 0 ? true : z4);
    }

    public static /* synthetic */ void setEnableRotateWithoutAnimationTranslation$default(TransForm transForm, boolean z4, boolean z7, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z7 = true;
        }
        transForm.setEnableRotateWithoutAnimationTranslation(z4, z7);
    }

    public static /* synthetic */ void setInstanceTranslationZWithLimit$default(TransForm transForm, float f10, float f11, float f12, float f13, float f14, boolean z4, int i10, Object obj) {
        if ((i10 & 32) != 0) {
            z4 = true;
        }
        transForm.setInstanceTranslationZWithLimit(f10, f11, f12, f13, f14, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ void setPosition$default(TransForm transForm, FUCoordinate3DData fUCoordinate3DData, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        transForm.setPosition(fUCoordinate3DData, z4);
    }

    public static /* synthetic */ void setRotDelta$default(TransForm transForm, float f10, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        transForm.setRotDelta(f10, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ void setRotate$default(TransForm transForm, float f10, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        transForm.setRotate(f10, z4);
    }

    public static /* synthetic */ void setScaleDelta$default(TransForm transForm, float f10, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        transForm.setScaleDelta(f10, z4);
    }

    public static /* synthetic */ void setTranslateDelta$default(TransForm transForm, float f10, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        transForm.setTranslateDelta(f10, z4);
    }

    public final void clone$lib_core_release(TransForm transForm) {
        l.f(transForm, "transForm");
        this.mPosition = transForm.mPosition;
        this.mRotate = transForm.mRotate;
        this.mPositionRangeMinX = transForm.mPositionRangeMinX;
        this.mPositionRangeMinY = transForm.mPositionRangeMinY;
        this.mPositionRangeMinZ = transForm.mPositionRangeMinZ;
        this.mPositionRangeMaxX = transForm.mPositionRangeMaxX;
        this.mPositionRangeMaxY = transForm.mPositionRangeMaxY;
        this.mPositionRangeMaxZ = transForm.mPositionRangeMaxZ;
        this.mEnableInstanceRotateWithoutAnimationTranslation = transForm.mEnableInstanceRotateWithoutAnimationTranslation;
    }

    @Nullable
    /* JADX INFO: renamed from: getEnableRotateWithoutAnimationTranslation, reason: from getter */
    public final Boolean getMEnableInstanceRotateWithoutAnimationTranslation() {
        return this.mEnableInstanceRotateWithoutAnimationTranslation;
    }

    public final Boolean getMEnableInstanceRotateWithoutAnimationTranslation$lib_core_release() {
        return this.mEnableInstanceRotateWithoutAnimationTranslation;
    }

    /* JADX INFO: renamed from: getMPosition$lib_core_release, reason: from getter */
    public final FUCoordinate3DData getMPosition() {
        return this.mPosition;
    }

    /* JADX INFO: renamed from: getMPositionRangeMaxX$lib_core_release, reason: from getter */
    public final Float getMPositionRangeMaxX() {
        return this.mPositionRangeMaxX;
    }

    /* JADX INFO: renamed from: getMPositionRangeMaxY$lib_core_release, reason: from getter */
    public final Float getMPositionRangeMaxY() {
        return this.mPositionRangeMaxY;
    }

    /* JADX INFO: renamed from: getMPositionRangeMaxZ$lib_core_release, reason: from getter */
    public final Float getMPositionRangeMaxZ() {
        return this.mPositionRangeMaxZ;
    }

    /* JADX INFO: renamed from: getMPositionRangeMinX$lib_core_release, reason: from getter */
    public final Float getMPositionRangeMinX() {
        return this.mPositionRangeMinX;
    }

    /* JADX INFO: renamed from: getMPositionRangeMinY$lib_core_release, reason: from getter */
    public final Float getMPositionRangeMinY() {
        return this.mPositionRangeMinY;
    }

    /* JADX INFO: renamed from: getMPositionRangeMinZ$lib_core_release, reason: from getter */
    public final Float getMPositionRangeMinZ() {
        return this.mPositionRangeMinZ;
    }

    /* JADX INFO: renamed from: getMRotate$lib_core_release, reason: from getter */
    public final float getMRotate() {
        return this.mRotate;
    }

    @Nullable
    public final FUCoordinate3DData getPosition() {
        FUCoordinate3DData instanceTargetPosition = getMFUAvatarController$lib_core_release().getInstanceTargetPosition(getMAvatarId());
        return instanceTargetPosition == null ? this.mPosition : instanceTargetPosition;
    }

    @Nullable
    public final float getRotate() {
        return this.mRotate;
    }

    public final void loadParams$lib_core_release(LinkedHashMap<String, InterfaceC2906a<s>> params) {
        l.f(params, "params");
        FUCoordinate3DData fUCoordinate3DData = this.mPosition;
        if (fUCoordinate3DData != null) {
            params.put(getMAvatarId() + "_setInstanceTargetPosition", new TransForm$loadParams$$inlined$let$lambda$1(fUCoordinate3DData, this, params));
        }
        params.put(getMAvatarId() + "_setInstanceTargetAngle", new TransForm$loadParams$$inlined$let$lambda$2(this.mRotate, this, params));
        Boolean bool = this.mEnableInstanceRotateWithoutAnimationTranslation;
        if (bool != null) {
            params.put(getMAvatarId() + "_enableInstanceRotateWithoutAnimationTranslation", new TransForm$loadParams$$inlined$let$lambda$3(bool.booleanValue(), this, params));
        }
        Float f10 = this.mPositionRangeMinX;
        if (f10 != null) {
            params.put(getMAvatarId() + "_setInstanceTargetPositionRange", new TransForm$loadParams$$inlined$let$lambda$4(f10.floatValue(), this, params));
        }
        setHasLoaded$lib_core_release(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setDelatTranslationFromDeltaScreenCoord(float f10, float f11) {
        setDelatTranslationFromDeltaScreenCoord$default(this, f10, f11, false, 4, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setDelatTranslationFromDeltaScreenCoordWithLimit(float f10, float f11, float f12, float f13, float f14, float f15) {
        setDelatTranslationFromDeltaScreenCoordWithLimit$default(this, f10, f11, f12, f13, f14, f15, false, 64, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setEnableRotateWithoutAnimationTranslation(boolean z4) {
        setEnableRotateWithoutAnimationTranslation$default(this, z4, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setInstanceTranslationZWithLimit(float f10, float f11, float f12, float f13, float f14) {
        setInstanceTranslationZWithLimit$default(this, f10, f11, f12, f13, f14, false, 32, null);
    }

    public final void setMEnableInstanceRotateWithoutAnimationTranslation$lib_core_release(Boolean bool) {
        this.mEnableInstanceRotateWithoutAnimationTranslation = bool;
    }

    public final void setMPosition$lib_core_release(FUCoordinate3DData fUCoordinate3DData) {
        this.mPosition = fUCoordinate3DData;
    }

    public final void setMPositionRangeMaxX$lib_core_release(Float f10) {
        this.mPositionRangeMaxX = f10;
    }

    public final void setMPositionRangeMaxY$lib_core_release(Float f10) {
        this.mPositionRangeMaxY = f10;
    }

    public final void setMPositionRangeMaxZ$lib_core_release(Float f10) {
        this.mPositionRangeMaxZ = f10;
    }

    public final void setMPositionRangeMinX$lib_core_release(Float f10) {
        this.mPositionRangeMinX = f10;
    }

    public final void setMPositionRangeMinY$lib_core_release(Float f10) {
        this.mPositionRangeMinY = f10;
    }

    public final void setMPositionRangeMinZ$lib_core_release(Float f10) {
        this.mPositionRangeMinZ = f10;
    }

    public final void setMRotate$lib_core_release(float f10) {
        this.mRotate = f10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setPosition(FUCoordinate3DData fUCoordinate3DData) {
        setPosition$default(this, fUCoordinate3DData, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setRotDelta(float f10) {
        setRotDelta$default(this, f10, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setRotate(float f10) {
        setRotate$default(this, f10, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setScaleDelta(float f10) {
        setScaleDelta$default(this, f10, false, 2, null);
    }

    public final void setTargetPositionRange(float minX, float minY, float minZ, float maxX, float maxY, float maxZ, boolean needBackgroundThread) {
        this.mPositionRangeMinX = Float.valueOf(minX);
        this.mPositionRangeMinY = Float.valueOf(minY);
        this.mPositionRangeMinZ = Float.valueOf(minZ);
        this.mPositionRangeMaxX = Float.valueOf(maxX);
        this.mPositionRangeMaxY = Float.valueOf(maxY);
        this.mPositionRangeMaxZ = Float.valueOf(maxZ);
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceTargetPositionRange(getMAvatarId(), minX, minY, minZ, maxX, maxY, maxZ, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setTranslateDelta(float f10) {
        setTranslateDelta$default(this, f10, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static /* synthetic */ void setPosition$default(TransForm transForm, FUCoordinate3DData fUCoordinate3DData, int i10, boolean z4, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z4 = true;
        }
        transForm.setPosition(fUCoordinate3DData, i10, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static /* synthetic */ void setRotate$default(TransForm transForm, float f10, int i10, boolean z4, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z4 = true;
        }
        transForm.setRotate(f10, i10, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setDelatTranslationFromDeltaScreenCoord(float deltaX, float deltaY, boolean needBackgroundThread) {
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceDelatTranslationFromDeltaScreenCoord(getMAvatarId(), deltaX, deltaY, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setDelatTranslationFromDeltaScreenCoordWithLimit(float deltaX, float deltaY, float xMinOffset, float yMinOffset, float xMaxOffset, float yMaxOffset, boolean needBackgroundThread) {
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceDelatTranslationFromDeltaScreenCoordWithLimit(getMAvatarId(), deltaX, deltaY, xMinOffset, yMinOffset, xMaxOffset, yMaxOffset, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setEnableRotateWithoutAnimationTranslation(boolean enable, boolean needBackgroundThread) {
        this.mEnableInstanceRotateWithoutAnimationTranslation = Boolean.valueOf(enable);
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().enableInstanceRotateWithoutAnimationTranslation(getMAvatarId(), enable, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setInstanceTranslationZWithLimit(float value, float xMinOffset, float yMinOffset, float xMaxOffset, float yMaxOffset, boolean needBackgroundThread) {
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceTranslationZWithLimit(getMAvatarId(), value, xMinOffset, yMinOffset, xMaxOffset, yMaxOffset, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setPosition(FUCoordinate3DData fUCoordinate3DData, int i10) {
        setPosition$default(this, fUCoordinate3DData, i10, false, 4, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setRotDelta(float delta, boolean needBackgroundThread) {
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceRotDelta(getMAvatarId(), delta, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setRotate(float f10, int i10) {
        setRotate$default(this, f10, i10, false, 4, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setScaleDelta(float delta, boolean needBackgroundThread) {
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceScaleDelta(getMAvatarId(), delta, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setTranslateDelta(float delta, boolean needBackgroundThread) {
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceTranslateDelta(getMAvatarId(), delta, needBackgroundThread);
        }
    }

    public final void setPosition(FUCoordinate3DData position, boolean needBackgroundThread) {
        l.f(position, "position");
        this.mPosition = position;
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceTargetPosition(getMAvatarId(), position, needBackgroundThread);
        }
    }

    public final void setRotate(float rotate, boolean needBackgroundThread) {
        this.mRotate = rotate;
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceTargetAngle(getMAvatarId(), rotate, needBackgroundThread);
        }
    }

    public final void setPosition(FUCoordinate3DData position, int frameCount, boolean needBackgroundThread) {
        l.f(position, "position");
        this.mPosition = position;
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceTargetPositionGradually(getMAvatarId(), position, frameCount, needBackgroundThread);
        }
    }

    public final void setRotate(float rotate, int frameCount, boolean needBackgroundThread) {
        this.mRotate = rotate;
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceTargetAngleGradually(getMAvatarId(), rotate, frameCount, needBackgroundThread);
        }
    }
}
