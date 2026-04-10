package com.faceunity.core.model.prop;

import com.faceunity.core.controller.prop.PropController;
import com.faceunity.core.controller.prop.PropParam;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUFeaturesData;
import com.faceunity.core.model.prop.animoji.Animoji;
import com.faceunity.core.model.prop.arMask.ARMask;
import com.faceunity.core.model.prop.bgSegCustom.BgSegCustom;
import com.faceunity.core.model.prop.bigHead.BigHead;
import com.faceunity.core.model.prop.expression.ExpressionRecognition;
import com.faceunity.core.model.prop.faceWarp.FaceWarp;
import com.faceunity.core.model.prop.gesture.GestureRecognition;
import com.faceunity.core.model.prop.humanOutline.HumanOutline;
import com.faceunity.core.model.prop.portraitSegment.PortraitSegment;
import com.faceunity.core.model.prop.sticker.FineSticker;
import com.faceunity.core.model.prop.sticker.Sticker;
import com.faceunity.core.support.FURenderBridge;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000f\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0010\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u0011j\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0001`\u0013H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0001H\u0004¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010 \u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001dH\u0004¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0012H\u0004¢\u0006\u0004\b\"\u0010#R\u001a\u0010%\u001a\u00020$8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\"\u0010*\u001a\u00020)8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00100\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u0010\f\"\u0004\b3\u0010\nR\"\u00104\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b4\u00101\u001a\u0004\b5\u0010\f\"\u0004\b6\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00107¨\u00068"}, d2 = {"Lcom/faceunity/core/model/prop/Prop;", "", "Lcom/faceunity/core/entity/FUBundleData;", "controlBundle", "<init>", "(Lcom/faceunity/core/entity/FUBundleData;)V", "", "enable", "LWe/s;", "setEnable", "(Z)V", "getEnable", "()Z", "Lcom/faceunity/core/entity/FUFeaturesData;", "buildFUFeaturesData$lib_core_release", "()Lcom/faceunity/core/entity/FUFeaturesData;", "buildFUFeaturesData", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "buildPropParam", "()Ljava/util/LinkedHashMap;", "key", "value", "setItemParam", "(Ljava/lang/String;Ljava/lang/Object;)V", "name", "", "rgba", "", "width", "height", "createTexForItem", "(Ljava/lang/String;[BII)V", "deleteTexForItem", "(Ljava/lang/String;)V", "Lcom/faceunity/core/controller/prop/PropController;", "mModelController", "Lcom/faceunity/core/controller/prop/PropController;", "getMModelController$lib_core_release", "()Lcom/faceunity/core/controller/prop/PropController;", "", "mModelId", "J", "getMModelId$lib_core_release", "()J", "setMModelId$lib_core_release", "(J)V", "hasLoaded", "Z", "getHasLoaded$lib_core_release", "setHasLoaded$lib_core_release", "mIsEnable", "getMIsEnable$lib_core_release", "setMIsEnable$lib_core_release", "Lcom/faceunity/core/entity/FUBundleData;", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public abstract class Prop {
    private final FUBundleData controlBundle;
    private boolean hasLoaded;
    private boolean mIsEnable;
    private final PropController mModelController;
    private long mModelId;

    public Prop(FUBundleData controlBundle) {
        l.f(controlBundle, "controlBundle");
        this.controlBundle = controlBundle;
        this.mModelController = FURenderBridge.INSTANCE.getInstance$lib_core_release().getMPropContainerController$lib_core_release();
        this.mModelId = System.nanoTime();
        this.mIsEnable = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final FUFeaturesData buildFUFeaturesData$lib_core_release() {
        int i10;
        this.hasLoaded = true;
        LinkedHashMap<String, Object> linkedHashMapBuildPropParam = buildPropParam();
        if (!(this instanceof Sticker)) {
            i10 = this instanceof Animoji ? 1 : this instanceof ARMask ? 2 : this instanceof HumanOutline ? 4 : this instanceof PortraitSegment ? 3 : this instanceof BgSegCustom ? 5 : this instanceof BigHead ? 6 : this instanceof ExpressionRecognition ? 7 : this instanceof FaceWarp ? 8 : this instanceof GestureRecognition ? 9 : this instanceof FineSticker ? 10 : 0;
        }
        linkedHashMapBuildPropParam.put(PropParam.PROP_TYPE, Integer.valueOf(i10));
        return new FUFeaturesData(this.mModelId, this.controlBundle, linkedHashMapBuildPropParam, null, null, this.mIsEnable, 24, null);
    }

    public LinkedHashMap<String, Object> buildPropParam() {
        return new LinkedHashMap<>();
    }

    public final void createTexForItem(String name, byte[] rgba, int width, int height) {
        l.f(name, "name");
        l.f(rgba, "rgba");
        this.mModelController.createItemTex$lib_core_release(this.mModelId, name, rgba, width, height);
    }

    public final void deleteTexForItem(String name) {
        l.f(name, "name");
        this.mModelController.deleteItemTex$lib_core_release(this.mModelId, name);
    }

    /* JADX INFO: renamed from: getEnable, reason: from getter */
    public final boolean getMIsEnable() {
        return this.mIsEnable;
    }

    /* JADX INFO: renamed from: getHasLoaded$lib_core_release, reason: from getter */
    public final boolean getHasLoaded() {
        return this.hasLoaded;
    }

    public final boolean getMIsEnable$lib_core_release() {
        return this.mIsEnable;
    }

    /* JADX INFO: renamed from: getMModelController$lib_core_release, reason: from getter */
    public final PropController getMModelController() {
        return this.mModelController;
    }

    /* JADX INFO: renamed from: getMModelId$lib_core_release, reason: from getter */
    public final long getMModelId() {
        return this.mModelId;
    }

    public final void setEnable(boolean enable) {
        this.mIsEnable = enable;
        if (this.hasLoaded) {
            this.mModelController.setBundleEnable(this.mModelId, enable);
        }
    }

    public final void setHasLoaded$lib_core_release(boolean z4) {
        this.hasLoaded = z4;
    }

    public final void setItemParam(String key, Object value) {
        l.f(key, "key");
        l.f(value, "value");
        if (this.hasLoaded) {
            this.mModelController.setItemParam$lib_core_release(this.mModelId, key, value);
        }
    }

    public final void setMIsEnable$lib_core_release(boolean z4) {
        this.mIsEnable = z4;
    }

    public final void setMModelId$lib_core_release(long j10) {
        this.mModelId = j10;
    }
}
