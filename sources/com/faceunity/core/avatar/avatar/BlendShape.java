package com.faceunity.core.avatar.avatar;

import We.s;
import androidx.annotation.Nullable;
import com.faceunity.core.avatar.base.BaseAvatarAttribute;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u0012\u0010\u000eJ!\u0010\u0013\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u0011J!\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\f2\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0015\u0010\u0011J?\u0010\u001d\u001a\u00020\t2.\u0010\u001a\u001a*\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00180\u0016j\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0018`\u0019H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010!\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u001f\u0010 R$\u0010\"\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0006\"\u0004\b%\u0010&R$\u0010'\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u000e\"\u0004\b*\u0010+R$\u0010,\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b,\u0010(\u001a\u0004\b-\u0010\u000e\"\u0004\b.\u0010+¨\u0006/"}, d2 = {"Lcom/faceunity/core/avatar/avatar/BlendShape;", "Lcom/faceunity/core/avatar/base/BaseAvatarAttribute;", "<init>", "()V", "", "getEnableExpressionBlend", "()Ljava/lang/Boolean;", "enable", "needBackgroundThread", "LWe/s;", "setEnableExpressionBlend", "(ZZ)V", "", "getInputBlendShapeWeight", "()[F", "widgetArray", "setInputBlendShapeWeight", "([FZ)V", "getSystemBlendShapeWeight", "setSystemBlendShapeWeight", "expression", "setInputBlendShape", "Ljava/util/LinkedHashMap;", "", "Lkotlin/Function0;", "Lkotlin/collections/LinkedHashMap;", "params", "loadParams$lib_core_release", "(Ljava/util/LinkedHashMap;)V", "loadParams", "blendShape", "clone$lib_core_release", "(Lcom/faceunity/core/avatar/avatar/BlendShape;)V", "clone", "mEnableExpressionBlend", "Ljava/lang/Boolean;", "getMEnableExpressionBlend$lib_core_release", "setMEnableExpressionBlend$lib_core_release", "(Ljava/lang/Boolean;)V", "mInputBlendShapeWeight", "[F", "getMInputBlendShapeWeight$lib_core_release", "setMInputBlendShapeWeight$lib_core_release", "([F)V", "mSystemBlendShapeWeight", "getMSystemBlendShapeWeight$lib_core_release", "setMSystemBlendShapeWeight$lib_core_release", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class BlendShape extends BaseAvatarAttribute {
    private Boolean mEnableExpressionBlend;
    private float[] mInputBlendShapeWeight;
    private float[] mSystemBlendShapeWeight;

    public static /* synthetic */ void setEnableExpressionBlend$default(BlendShape blendShape, boolean z4, boolean z7, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z7 = true;
        }
        blendShape.setEnableExpressionBlend(z4, z7);
    }

    public static /* synthetic */ void setInputBlendShape$default(BlendShape blendShape, float[] fArr, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        blendShape.setInputBlendShape(fArr, z4);
    }

    public static /* synthetic */ void setInputBlendShapeWeight$default(BlendShape blendShape, float[] fArr, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        blendShape.setInputBlendShapeWeight(fArr, z4);
    }

    public static /* synthetic */ void setSystemBlendShapeWeight$default(BlendShape blendShape, float[] fArr, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        blendShape.setSystemBlendShapeWeight(fArr, z4);
    }

    public final void clone$lib_core_release(BlendShape blendShape) {
        l.f(blendShape, "blendShape");
        this.mEnableExpressionBlend = blendShape.mEnableExpressionBlend;
        this.mInputBlendShapeWeight = blendShape.mInputBlendShapeWeight;
        this.mSystemBlendShapeWeight = blendShape.mSystemBlendShapeWeight;
    }

    @Nullable
    /* JADX INFO: renamed from: getEnableExpressionBlend, reason: from getter */
    public final Boolean getMEnableExpressionBlend() {
        return this.mEnableExpressionBlend;
    }

    @Nullable
    /* JADX INFO: renamed from: getInputBlendShapeWeight, reason: from getter */
    public final float[] getMInputBlendShapeWeight() {
        return this.mInputBlendShapeWeight;
    }

    public final Boolean getMEnableExpressionBlend$lib_core_release() {
        return this.mEnableExpressionBlend;
    }

    public final float[] getMInputBlendShapeWeight$lib_core_release() {
        return this.mInputBlendShapeWeight;
    }

    /* JADX INFO: renamed from: getMSystemBlendShapeWeight$lib_core_release, reason: from getter */
    public final float[] getMSystemBlendShapeWeight() {
        return this.mSystemBlendShapeWeight;
    }

    @Nullable
    public final float[] getSystemBlendShapeWeight() {
        return this.mSystemBlendShapeWeight;
    }

    public final void loadParams$lib_core_release(LinkedHashMap<String, InterfaceC2906a<s>> params) {
        l.f(params, "params");
        Boolean bool = this.mEnableExpressionBlend;
        if (bool != null) {
            params.put(getMAvatarId() + "_enableInstanceExpressionBlend", new BlendShape$loadParams$$inlined$let$lambda$1(bool.booleanValue(), this, params));
        }
        float[] fArr = this.mInputBlendShapeWeight;
        if (fArr != null) {
            params.put(getMAvatarId() + "_setInstanceExpressionWeight0", new BlendShape$loadParams$$inlined$let$lambda$2(fArr, this, params));
        }
        float[] fArr2 = this.mSystemBlendShapeWeight;
        if (fArr2 != null) {
            params.put(getMAvatarId() + "_setInstanceExpressionWeight1", new BlendShape$loadParams$$inlined$let$lambda$3(fArr2, this, params));
        }
        setHasLoaded$lib_core_release(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setEnableExpressionBlend(boolean z4) {
        setEnableExpressionBlend$default(this, z4, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setInputBlendShape(float[] fArr) {
        setInputBlendShape$default(this, fArr, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setInputBlendShapeWeight(float[] fArr) {
        setInputBlendShapeWeight$default(this, fArr, false, 2, null);
    }

    public final void setMEnableExpressionBlend$lib_core_release(Boolean bool) {
        this.mEnableExpressionBlend = bool;
    }

    public final void setMInputBlendShapeWeight$lib_core_release(float[] fArr) {
        this.mInputBlendShapeWeight = fArr;
    }

    public final void setMSystemBlendShapeWeight$lib_core_release(float[] fArr) {
        this.mSystemBlendShapeWeight = fArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setSystemBlendShapeWeight(float[] fArr) {
        setSystemBlendShapeWeight$default(this, fArr, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setEnableExpressionBlend(boolean enable, boolean needBackgroundThread) {
        this.mEnableExpressionBlend = Boolean.valueOf(enable);
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().enableInstanceExpressionBlend(getMAvatarId(), enable, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setInputBlendShape(float[] expression, boolean needBackgroundThread) {
        l.f(expression, "expression");
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceBlendExpression(getMAvatarId(), expression, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setInputBlendShapeWeight(float[] widgetArray, boolean needBackgroundThread) {
        l.f(widgetArray, "widgetArray");
        this.mInputBlendShapeWeight = widgetArray;
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceExpressionWeight0(getMAvatarId(), widgetArray, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setSystemBlendShapeWeight(float[] widgetArray, boolean needBackgroundThread) {
        l.f(widgetArray, "widgetArray");
        this.mSystemBlendShapeWeight = widgetArray;
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceExpressionWeight1(getMAvatarId(), widgetArray, needBackgroundThread);
        }
    }
}
