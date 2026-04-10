package com.faceunity.core.model.hairBeauty;

import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUColorLABData;
import com.faceunity.core.entity.FUFeaturesData;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0019\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\u000f\u001a\u00020\fH\u0010¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R$\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00108F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\"\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00108F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR*\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\u001a\u001a\u0004\u0018\u00010\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010\nR*\u0010(\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\u001a\u001a\u0004\u0018\u00010\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b&\u0010$\"\u0004\b'\u0010\n¨\u0006)"}, d2 = {"Lcom/faceunity/core/model/hairBeauty/HairBeautyGradient;", "Lcom/faceunity/core/model/hairBeauty/HairBeauty;", "Lcom/faceunity/core/entity/FUBundleData;", "controlBundle", "<init>", "(Lcom/faceunity/core/entity/FUBundleData;)V", "Lcom/faceunity/core/entity/FUColorLABData;", "hairColorLABData", "LWe/s;", "setHairColor1", "(Lcom/faceunity/core/entity/FUColorLABData;)V", "setHairColor2", "Lcom/faceunity/core/entity/FUFeaturesData;", "buildFUFeaturesData$lib_core_release", "()Lcom/faceunity/core/entity/FUFeaturesData;", "buildFUFeaturesData", "", "mHairShine", "D", "mHairShine2", "mHairColorLABData", "Lcom/faceunity/core/entity/FUColorLABData;", "mHairColorLABData2", "Lcom/faceunity/core/entity/FUBundleData;", "getControlBundle", "()Lcom/faceunity/core/entity/FUBundleData;", "value", "getHairShine", "()D", "setHairShine", "(D)V", "hairShine", "getHairShine2", "setHairShine2", "hairShine2", "getHairColorLABData", "()Lcom/faceunity/core/entity/FUColorLABData;", "setHairColorLABData", "getHairColorLABData2", "setHairColorLABData2", "hairColorLABData2", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class HairBeautyGradient extends HairBeauty {
    private final FUBundleData controlBundle;
    private FUColorLABData mHairColorLABData;
    private FUColorLABData mHairColorLABData2;
    private double mHairShine;
    private double mHairShine2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HairBeautyGradient(FUBundleData controlBundle) {
        super(controlBundle);
        l.f(controlBundle, "controlBundle");
        this.controlBundle = controlBundle;
    }

    private final void setHairColor1(FUColorLABData hairColorLABData) {
        setItemParam(HairBeautyParam.Col0_L, Double.valueOf(((double) hairColorLABData.getA()) / 100.0d));
        setItemParam(HairBeautyParam.Col0_A, Double.valueOf(((double) (hairColorLABData.getA() + 128)) / 255.0d));
        setItemParam(HairBeautyParam.Col0_B, Double.valueOf(((double) (hairColorLABData.getB() + 128)) / 255.0d));
    }

    private final void setHairColor2(FUColorLABData hairColorLABData) {
        setItemParam(HairBeautyParam.Col1_L, Double.valueOf(((double) hairColorLABData.getA()) / 100.0d));
        setItemParam(HairBeautyParam.Col1_A, Double.valueOf(((double) (hairColorLABData.getA() + 128)) / 255.0d));
        setItemParam(HairBeautyParam.Col1_B, Double.valueOf(((double) (hairColorLABData.getB() + 128)) / 255.0d));
    }

    @Override // com.faceunity.core.model.BaseSingleModel
    public FUFeaturesData buildFUFeaturesData$lib_core_release() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(HairBeautyParam.INDEX, Integer.valueOf(getMHairIndex$lib_core_release()));
        linkedHashMap.put(HairBeautyParam.INTENSITY, Double.valueOf(getMHairIntensity$lib_core_release()));
        linkedHashMap.put(HairBeautyParam.SHINE_0, Double.valueOf(this.mHairShine));
        linkedHashMap.put(HairBeautyParam.SHINE_1, Double.valueOf(this.mHairShine2));
        FUColorLABData mHairColorLABData = getMHairColorLABData();
        if (mHairColorLABData != null) {
            linkedHashMap.put(HairBeautyParam.Col0_L, Double.valueOf(((double) mHairColorLABData.getA()) / 100.0d));
            linkedHashMap.put(HairBeautyParam.Col0_A, Double.valueOf(((double) (mHairColorLABData.getA() + 128)) / 255.0d));
            linkedHashMap.put(HairBeautyParam.Col0_B, Double.valueOf(((double) (mHairColorLABData.getB() + 128)) / 255.0d));
        }
        FUColorLABData mHairColorLABData2 = getMHairColorLABData2();
        if (mHairColorLABData2 != null) {
            linkedHashMap.put(HairBeautyParam.Col1_L, Double.valueOf(((double) mHairColorLABData2.getA()) / 100.0d));
            linkedHashMap.put(HairBeautyParam.Col1_A, Double.valueOf(((double) (mHairColorLABData2.getA() + 128)) / 255.0d));
            linkedHashMap.put(HairBeautyParam.Col1_B, Double.valueOf(((double) (mHairColorLABData2.getB() + 128)) / 255.0d));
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

    /* JADX INFO: renamed from: getHairColorLABData2, reason: from getter */
    public final FUColorLABData getMHairColorLABData2() {
        return this.mHairColorLABData2;
    }

    /* JADX INFO: renamed from: getHairShine, reason: from getter */
    public final double getMHairShine() {
        return this.mHairShine;
    }

    /* JADX INFO: renamed from: getHairShine2, reason: from getter */
    public final double getMHairShine2() {
        return this.mHairShine2;
    }

    public final void setHairColorLABData(FUColorLABData fUColorLABData) {
        if (fUColorLABData == null) {
            return;
        }
        this.mHairColorLABData = fUColorLABData;
        if (getHasLoaded()) {
            setHairColor1(fUColorLABData);
        }
    }

    public final void setHairColorLABData2(FUColorLABData fUColorLABData) {
        if (fUColorLABData == null) {
            return;
        }
        this.mHairColorLABData2 = fUColorLABData;
        if (getHasLoaded()) {
            setHairColor2(fUColorLABData);
        }
    }

    public final void setHairShine(double d) {
        this.mHairShine = d;
        setItemParam(HairBeautyParam.SHINE_0, Double.valueOf(d));
    }

    public final void setHairShine2(double d) {
        this.mHairShine2 = d;
        setItemParam(HairBeautyParam.SHINE_1, Double.valueOf(d));
    }
}
