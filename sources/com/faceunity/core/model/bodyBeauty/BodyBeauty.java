package com.faceunity.core.model.bodyBeauty;

import com.faceunity.core.controller.BaseSingleController;
import com.faceunity.core.controller.bodyBeauty.BodyBeautyParam;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUFeaturesData;
import com.faceunity.core.model.BaseSingleModel;
import com.faceunity.core.support.FURenderBridge;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\r\u00102\u001a\u000203H\u0010¢\u0006\u0002\b4R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR$\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\t\"\u0004\b\u0016\u0010\u000bR$\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\t\"\u0004\b\u0019\u0010\u000bR$\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\t\"\u0004\b\u001c\u0010\u000bR$\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\t\"\u0004\b\u001f\u0010\u000bR\u000e\u0010 \u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010&\u001a\u00020'X\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u000e\u0010*\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010,\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b-\u0010\t\"\u0004\b.\u0010\u000bR$\u0010/\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b0\u0010\t\"\u0004\b1\u0010\u000b¨\u00065"}, d2 = {"Lcom/faceunity/core/model/bodyBeauty/BodyBeauty;", "Lcom/faceunity/core/model/BaseSingleModel;", "controlBundle", "Lcom/faceunity/core/entity/FUBundleData;", "(Lcom/faceunity/core/entity/FUBundleData;)V", "value", "", "bodySlimIntensity", "getBodySlimIntensity", "()D", "setBodySlimIntensity", "(D)V", "getControlBundle", "()Lcom/faceunity/core/entity/FUBundleData;", "", "enableDebug", "getEnableDebug", "()Z", "setEnableDebug", "(Z)V", "headSlimIntensity", "getHeadSlimIntensity", "setHeadSlimIntensity", "hipSlimIntensity", "getHipSlimIntensity", "setHipSlimIntensity", "legSlimIntensity", "getLegSlimIntensity", "setLegSlimIntensity", "legStretchIntensity", "getLegStretchIntensity", "setLegStretchIntensity", "mBodySlimIntensity", "mEnableDebug", "mHeadSlimIntensity", "mHipSlimIntensity", "mLegSlimIntensity", "mLegStretchIntensity", "mModelController", "Lcom/faceunity/core/controller/BaseSingleController;", "getMModelController$lib_core_release", "()Lcom/faceunity/core/controller/BaseSingleController;", "mShoulderSlimIntensity", "mWaistSlimIntensity", "shoulderSlimIntensity", "getShoulderSlimIntensity", "setShoulderSlimIntensity", "waistSlimIntensity", "getWaistSlimIntensity", "setWaistSlimIntensity", "buildFUFeaturesData", "Lcom/faceunity/core/entity/FUFeaturesData;", "buildFUFeaturesData$lib_core_release", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class BodyBeauty extends BaseSingleModel {
    private final FUBundleData controlBundle;
    private double mBodySlimIntensity;
    private boolean mEnableDebug;
    private double mHeadSlimIntensity;
    private double mHipSlimIntensity;
    private double mLegSlimIntensity;
    private double mLegStretchIntensity;
    private final BaseSingleController mModelController;
    private double mShoulderSlimIntensity;
    private double mWaistSlimIntensity;

    public BodyBeauty(FUBundleData controlBundle) {
        l.f(controlBundle, "controlBundle");
        this.controlBundle = controlBundle;
        this.mModelController = FURenderBridge.INSTANCE.getInstance$lib_core_release().getMBodyBeautyController$lib_core_release();
        this.mShoulderSlimIntensity = 0.5d;
    }

    @Override // com.faceunity.core.model.BaseSingleModel
    public FUFeaturesData buildFUFeaturesData$lib_core_release() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(BodyBeautyParam.CLEAR_SLIM, 1);
        linkedHashMap.put(BodyBeautyParam.IS_DEBUG, Integer.valueOf(this.mEnableDebug ? 1 : 0));
        linkedHashMap.put(BodyBeautyParam.BODY_SLIM_INTENSITY, Double.valueOf(this.mBodySlimIntensity));
        linkedHashMap.put(BodyBeautyParam.LEG_STRETCH_INTENSITY, Double.valueOf(this.mLegStretchIntensity));
        linkedHashMap.put(BodyBeautyParam.WAIST_SLIM_INTENSITY, Double.valueOf(this.mWaistSlimIntensity));
        linkedHashMap.put(BodyBeautyParam.SHOULDER_SLIM_INTENSITY, Double.valueOf(this.mShoulderSlimIntensity));
        linkedHashMap.put(BodyBeautyParam.HIP_SLIM_INTENSITY, Double.valueOf(this.mHipSlimIntensity));
        linkedHashMap.put(BodyBeautyParam.HEAD_SLIM_INTENSITY, Double.valueOf(this.mHeadSlimIntensity));
        linkedHashMap.put(BodyBeautyParam.LEG_SLIM_INTENSITY, Double.valueOf(this.mLegSlimIntensity));
        setHasLoaded$lib_core_release(true);
        return new FUFeaturesData(getMModelId(), this.controlBundle, linkedHashMap, null, null, getMIsEnable$lib_core_release(), 24, null);
    }

    /* JADX INFO: renamed from: getBodySlimIntensity, reason: from getter */
    public final double getMBodySlimIntensity() {
        return this.mBodySlimIntensity;
    }

    public final FUBundleData getControlBundle() {
        return this.controlBundle;
    }

    /* JADX INFO: renamed from: getEnableDebug, reason: from getter */
    public final boolean getMEnableDebug() {
        return this.mEnableDebug;
    }

    /* JADX INFO: renamed from: getHeadSlimIntensity, reason: from getter */
    public final double getMHeadSlimIntensity() {
        return this.mHeadSlimIntensity;
    }

    /* JADX INFO: renamed from: getHipSlimIntensity, reason: from getter */
    public final double getMHipSlimIntensity() {
        return this.mHipSlimIntensity;
    }

    /* JADX INFO: renamed from: getLegSlimIntensity, reason: from getter */
    public final double getMLegSlimIntensity() {
        return this.mLegSlimIntensity;
    }

    /* JADX INFO: renamed from: getLegStretchIntensity, reason: from getter */
    public final double getMLegStretchIntensity() {
        return this.mLegStretchIntensity;
    }

    @Override // com.faceunity.core.model.BaseSingleModel
    /* JADX INFO: renamed from: getMModelController$lib_core_release, reason: from getter */
    public BaseSingleController getMModelController() {
        return this.mModelController;
    }

    /* JADX INFO: renamed from: getShoulderSlimIntensity, reason: from getter */
    public final double getMShoulderSlimIntensity() {
        return this.mShoulderSlimIntensity;
    }

    /* JADX INFO: renamed from: getWaistSlimIntensity, reason: from getter */
    public final double getMWaistSlimIntensity() {
        return this.mWaistSlimIntensity;
    }

    public final void setBodySlimIntensity(double d) {
        this.mBodySlimIntensity = d;
        setItemParam(BodyBeautyParam.BODY_SLIM_INTENSITY, Double.valueOf(d));
    }

    public final void setEnableDebug(boolean z4) {
        this.mEnableDebug = z4;
        setItemParam(BodyBeautyParam.IS_DEBUG, Integer.valueOf(z4 ? 1 : 0));
    }

    public final void setHeadSlimIntensity(double d) {
        this.mHeadSlimIntensity = d;
        setItemParam(BodyBeautyParam.HEAD_SLIM_INTENSITY, Double.valueOf(d));
    }

    public final void setHipSlimIntensity(double d) {
        this.mHipSlimIntensity = d;
        setItemParam(BodyBeautyParam.HIP_SLIM_INTENSITY, Double.valueOf(d));
    }

    public final void setLegSlimIntensity(double d) {
        this.mLegSlimIntensity = d;
        setItemParam(BodyBeautyParam.LEG_SLIM_INTENSITY, Double.valueOf(d));
    }

    public final void setLegStretchIntensity(double d) {
        this.mLegStretchIntensity = d;
        setItemParam(BodyBeautyParam.LEG_STRETCH_INTENSITY, Double.valueOf(d));
    }

    public final void setShoulderSlimIntensity(double d) {
        this.mShoulderSlimIntensity = d;
        setItemParam(BodyBeautyParam.SHOULDER_SLIM_INTENSITY, Double.valueOf(d));
    }

    public final void setWaistSlimIntensity(double d) {
        this.mWaistSlimIntensity = d;
        setItemParam(BodyBeautyParam.WAIST_SLIM_INTENSITY, Double.valueOf(d));
    }
}
