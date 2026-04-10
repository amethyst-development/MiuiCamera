package com.faceunity.core.model.bgSegGreen;

import com.faceunity.core.controller.bgSegGreen.BgSegGreenController;
import com.faceunity.core.controller.bgSegGreen.BgSegGreenParam;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUColorRGBData;
import com.faceunity.core.entity.FUCoordinate2DData;
import com.faceunity.core.entity.FUFeaturesData;
import com.faceunity.core.model.BaseSingleModel;
import com.faceunity.core.support.FURenderBridge;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b(\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0016\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0013J\r\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u001b\u001a\u00020\u0018H\u0010¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001d\u001a\u00020\u001c8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010(\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010)R\u0016\u0010+\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010)R\u0016\u0010,\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010#R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00100\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u00104R$\u00106\u001a\u00020!2\u0006\u00105\u001a\u00020!8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010>\u001a\u00020$2\u0006\u00105\u001a\u00020$8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R$\u0010C\u001a\u00020'2\u0006\u00105\u001a\u00020'8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR$\u0010F\u001a\u00020'2\u0006\u00105\u001a\u00020'8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bD\u0010@\"\u0004\bE\u0010BR$\u0010I\u001a\u00020'2\u0006\u00105\u001a\u00020'8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bG\u0010@\"\u0004\bH\u0010BR$\u0010J\u001a\u00020!2\u0006\u00105\u001a\u00020!8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bJ\u00107\"\u0004\bK\u00109R$\u0010P\u001a\u00020-2\u0006\u00105\u001a\u00020-8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR$\u0010\u0007\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010T¨\u0006U"}, d2 = {"Lcom/faceunity/core/model/bgSegGreen/BgSegGreen;", "Lcom/faceunity/core/model/BaseSingleModel;", "Lcom/faceunity/core/entity/FUBundleData;", "controlBundle", "<init>", "(Lcom/faceunity/core/entity/FUBundleData;)V", "", "zoom", "centerX", "centerY", "LWe/s;", "setScale", "(FFF)V", "", "rgba", "", "width", "height", "createBgSegment", "([BII)V", "removeBgSegment", "()V", "createSafeAreaSegment", "removeSafeAreaSegment", "Lcom/faceunity/core/entity/FUFeaturesData;", "buildFUFeaturesData$lib_core_release", "()Lcom/faceunity/core/entity/FUFeaturesData;", "buildFUFeaturesData", "Lcom/faceunity/core/controller/bgSegGreen/BgSegGreenController;", "mModelController", "Lcom/faceunity/core/controller/bgSegGreen/BgSegGreenController;", "getMModelController$lib_core_release", "()Lcom/faceunity/core/controller/bgSegGreen/BgSegGreenController;", "", "mIsBGRA", "Z", "Lcom/faceunity/core/entity/FUColorRGBData;", "mColorRGB", "Lcom/faceunity/core/entity/FUColorRGBData;", "", "mSimilarity", "D", "mSmoothness", "mTransparency", "mIsUseTemplate", "Lcom/faceunity/core/entity/FUCoordinate2DData;", "mCenterPoint", "Lcom/faceunity/core/entity/FUCoordinate2DData;", "mZoom", "F", "Lcom/faceunity/core/entity/FUBundleData;", "getControlBundle", "()Lcom/faceunity/core/entity/FUBundleData;", "value", "isBGRA", "()Z", "setBGRA", "(Z)V", "getColorRGB", "()Lcom/faceunity/core/entity/FUColorRGBData;", "setColorRGB", "(Lcom/faceunity/core/entity/FUColorRGBData;)V", "colorRGB", "getSimilarity", "()D", "setSimilarity", "(D)V", "similarity", "getSmoothness", "setSmoothness", "smoothness", "getTransparency", "setTransparency", "transparency", "isUseTemplate", "setUseTemplate", "getCenterPoint", "()Lcom/faceunity/core/entity/FUCoordinate2DData;", "setCenterPoint", "(Lcom/faceunity/core/entity/FUCoordinate2DData;)V", "centerPoint", "getZoom", "()F", "setZoom", "(F)V", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class BgSegGreen extends BaseSingleModel {
    private final FUBundleData controlBundle;
    private FUCoordinate2DData mCenterPoint;
    private FUColorRGBData mColorRGB;
    private boolean mIsBGRA;
    private boolean mIsUseTemplate;
    private final BgSegGreenController mModelController;
    private double mSimilarity;
    private double mSmoothness;
    private double mTransparency;
    private float mZoom;

    public BgSegGreen(FUBundleData controlBundle) {
        l.f(controlBundle, "controlBundle");
        this.controlBundle = controlBundle;
        this.mModelController = FURenderBridge.INSTANCE.getInstance$lib_core_release().getMBgSegGreenController$lib_core_release();
        this.mColorRGB = new FUColorRGBData(0.0d, 255.0d, 0.0d, 0.0d, 8, null);
        this.mSimilarity = 0.518d;
        this.mSmoothness = 0.22d;
        this.mCenterPoint = new FUCoordinate2DData(0.5f, 0.5f);
        this.mZoom = 1.0f;
    }

    private final void setScale(float zoom, float centerX, float centerY) {
        if (getHasLoaded()) {
            getMModelController().setScale(getMModelId(), zoom, centerX, centerY);
        }
    }

    @Override // com.faceunity.core.model.BaseSingleModel
    public FUFeaturesData buildFUFeaturesData$lib_core_release() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(BgSegGreenParam.IS_BGRA, Double.valueOf(this.mIsBGRA ? 1.0d : 0.0d));
        linkedHashMap.put(BgSegGreenParam.RGB_COLOR, this.mColorRGB.toRGBArray());
        linkedHashMap.put(BgSegGreenParam.SIMILARITY, Double.valueOf(this.mSimilarity));
        linkedHashMap.put(BgSegGreenParam.SMOOTHNESS, Double.valueOf(this.mSmoothness));
        linkedHashMap.put(BgSegGreenParam.TRANSPARENCY, Double.valueOf(this.mTransparency));
        linkedHashMap.put(BgSegGreenParam.IS_USE_TEMPLATE, Double.valueOf(this.mIsUseTemplate ? 1.0d : 0.0d));
        linkedHashMap.put("setScale", new BgSegGreen$buildFUFeaturesData$1(this));
        setHasLoaded$lib_core_release(true);
        return new FUFeaturesData(getMModelId(), this.controlBundle, linkedHashMap, null, null, getMIsEnable$lib_core_release(), 24, null);
    }

    public final void createBgSegment(byte[] rgba, int width, int height) {
        l.f(rgba, "rgba");
        if (getHasLoaded()) {
            getMModelController().createBgSegment(getMModelId(), rgba, width, height);
        }
    }

    public final void createSafeAreaSegment(byte[] rgba, int width, int height) {
        l.f(rgba, "rgba");
        setUseTemplate(true);
        if (getHasLoaded()) {
            getMModelController().createSafeAreaSegment(getMModelId(), rgba, width, height);
        }
    }

    /* JADX INFO: renamed from: getCenterPoint, reason: from getter */
    public final FUCoordinate2DData getMCenterPoint() {
        return this.mCenterPoint;
    }

    /* JADX INFO: renamed from: getColorRGB, reason: from getter */
    public final FUColorRGBData getMColorRGB() {
        return this.mColorRGB;
    }

    public final FUBundleData getControlBundle() {
        return this.controlBundle;
    }

    /* JADX INFO: renamed from: getSimilarity, reason: from getter */
    public final double getMSimilarity() {
        return this.mSimilarity;
    }

    /* JADX INFO: renamed from: getSmoothness, reason: from getter */
    public final double getMSmoothness() {
        return this.mSmoothness;
    }

    /* JADX INFO: renamed from: getTransparency, reason: from getter */
    public final double getMTransparency() {
        return this.mTransparency;
    }

    /* JADX INFO: renamed from: getZoom, reason: from getter */
    public final float getMZoom() {
        return this.mZoom;
    }

    /* JADX INFO: renamed from: isBGRA, reason: from getter */
    public final boolean getMIsBGRA() {
        return this.mIsBGRA;
    }

    /* JADX INFO: renamed from: isUseTemplate, reason: from getter */
    public final boolean getMIsUseTemplate() {
        return this.mIsUseTemplate;
    }

    public final void removeBgSegment() {
        if (getHasLoaded()) {
            getMModelController().removeBgSegment(getMModelId());
        }
    }

    public final void removeSafeAreaSegment() {
        setUseTemplate(false);
        if (getHasLoaded()) {
            getMModelController().removeSafeAreaSegment(getMModelId());
        }
    }

    public final void setBGRA(boolean z4) {
        this.mIsBGRA = z4;
        setItemParam(BgSegGreenParam.IS_BGRA, Double.valueOf(z4 ? 1.0d : 0.0d));
    }

    public final void setCenterPoint(FUCoordinate2DData value) {
        l.f(value, "value");
        this.mCenterPoint = value;
        setScale(this.mZoom, value.getX(), value.getY());
    }

    public final void setColorRGB(FUColorRGBData value) {
        l.f(value, "value");
        this.mColorRGB = value;
        setItemParam(BgSegGreenParam.RGB_COLOR, value.toRGBArray());
    }

    public final void setSimilarity(double d) {
        this.mSimilarity = d;
        setItemParam(BgSegGreenParam.SIMILARITY, Double.valueOf(d));
    }

    public final void setSmoothness(double d) {
        this.mSmoothness = d;
        setItemParam(BgSegGreenParam.SMOOTHNESS, Double.valueOf(d));
    }

    public final void setTransparency(double d) {
        this.mTransparency = d;
        setItemParam(BgSegGreenParam.TRANSPARENCY, Double.valueOf(d));
    }

    public final void setUseTemplate(boolean z4) {
        this.mIsUseTemplate = z4;
        setItemParam(BgSegGreenParam.IS_USE_TEMPLATE, Double.valueOf(z4 ? 1.0d : 0.0d));
    }

    public final void setZoom(float f10) {
        this.mZoom = f10;
        setScale(f10, this.mCenterPoint.getX(), this.mCenterPoint.getY());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getMModelController$lib_core_release()Lcom/faceunity/core/controller/BaseSingleController; */
    @Override // com.faceunity.core.model.BaseSingleModel
    /* JADX INFO: renamed from: getMModelController$lib_core_release, reason: from getter */
    public BgSegGreenController getMModelController() {
        return this.mModelController;
    }
}
