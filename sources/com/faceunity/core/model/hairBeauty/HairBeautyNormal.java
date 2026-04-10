package com.faceunity.core.model.hairBeauty;

import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUColorLABData;
import com.faceunity.core.entity.FUFeaturesData;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0010¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R$\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR*\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010\n¨\u0006 "}, d2 = {"Lcom/faceunity/core/model/hairBeauty/HairBeautyNormal;", "Lcom/faceunity/core/model/hairBeauty/HairBeauty;", "Lcom/faceunity/core/entity/FUBundleData;", "controlBundle", "<init>", "(Lcom/faceunity/core/entity/FUBundleData;)V", "Lcom/faceunity/core/entity/FUColorLABData;", "hairColorLABData", "LWe/s;", "setHairColor", "(Lcom/faceunity/core/entity/FUColorLABData;)V", "Lcom/faceunity/core/entity/FUFeaturesData;", "buildFUFeaturesData$lib_core_release", "()Lcom/faceunity/core/entity/FUFeaturesData;", "buildFUFeaturesData", "", "mHairShine", "D", "mHairColorLABData", "Lcom/faceunity/core/entity/FUColorLABData;", "Lcom/faceunity/core/entity/FUBundleData;", "getControlBundle", "()Lcom/faceunity/core/entity/FUBundleData;", "value", "getHairShine", "()D", "setHairShine", "(D)V", "hairShine", "getHairColorLABData", "()Lcom/faceunity/core/entity/FUColorLABData;", "setHairColorLABData", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class HairBeautyNormal extends HairBeauty {
    private final FUBundleData controlBundle;
    private FUColorLABData mHairColorLABData;
    private double mHairShine;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HairBeautyNormal(FUBundleData controlBundle) {
        super(controlBundle);
        l.f(controlBundle, "controlBundle");
        this.controlBundle = controlBundle;
    }

    private final void setHairColor(FUColorLABData hairColorLABData) {
        setItemParam(HairBeautyParam.Col_L, Double.valueOf(((double) hairColorLABData.getA()) / 100.0d));
        setItemParam(HairBeautyParam.Col_A, Double.valueOf(((double) (hairColorLABData.getA() + 128)) / 255.0d));
        setItemParam(HairBeautyParam.Col_B, Double.valueOf(((double) (hairColorLABData.getB() + 128)) / 255.0d));
    }

    @Override // com.faceunity.core.model.BaseSingleModel
    public FUFeaturesData buildFUFeaturesData$lib_core_release() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(HairBeautyParam.INDEX, Integer.valueOf(getMHairIndex$lib_core_release()));
        linkedHashMap.put(HairBeautyParam.INTENSITY, Double.valueOf(getMHairIntensity$lib_core_release()));
        linkedHashMap.put(HairBeautyParam.SHINE, Double.valueOf(this.mHairShine));
        linkedHashMap.put("INDEX", new HairBeautyNormal$buildFUFeaturesData$1(this));
        linkedHashMap.put("INTENSITY", new HairBeautyNormal$buildFUFeaturesData$2(this));
        linkedHashMap.put("SHINE", new HairBeautyNormal$buildFUFeaturesData$3(this));
        FUColorLABData fUColorLABData = this.mHairColorLABData;
        if (fUColorLABData != null) {
            linkedHashMap.put(HairBeautyParam.Col_L, Double.valueOf(((double) fUColorLABData.getA()) / 100.0d));
            linkedHashMap.put(HairBeautyParam.Col_A, Double.valueOf(((double) (fUColorLABData.getA() + 128)) / 255.0d));
            linkedHashMap.put(HairBeautyParam.Col_B, Double.valueOf(((double) (fUColorLABData.getB() + 128)) / 255.0d));
        }
        setHasLoaded$lib_core_release(true);
        return new FUFeaturesData(getMModelId(), this.controlBundle, linkedHashMap, null, null, getMIsEnable$lib_core_release(), 24, null);
    }

    public final FUBundleData getControlBundle() {
        return this.controlBundle;
    }

    /* JADX INFO: renamed from: getHairColorLABData, reason: from getter */
    public final FUColorLABData getMHairColorLABData() {
        return this.mHairColorLABData;
    }

    /* JADX INFO: renamed from: getHairShine, reason: from getter */
    public final double getMHairShine() {
        return this.mHairShine;
    }

    public final void setHairColorLABData(FUColorLABData fUColorLABData) {
        if (fUColorLABData == null) {
            return;
        }
        this.mHairColorLABData = fUColorLABData;
        if (getHasLoaded()) {
            setHairColor(fUColorLABData);
        }
    }

    public final void setHairShine(double d) {
        this.mHairShine = d;
        setItemParam(HairBeautyParam.SHINE, Double.valueOf(d));
    }
}
