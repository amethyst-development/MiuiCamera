package com.faceunity.core.model.hairBeauty;

import com.faceunity.core.controller.BaseSingleController;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.model.BaseSingleModel;
import com.faceunity.core.support.FURenderBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u000bR\u001a\u0010\u0015\u001a\u00020\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u0019X\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/faceunity/core/model/hairBeauty/HairBeauty;", "Lcom/faceunity/core/model/BaseSingleModel;", "controlBundle", "Lcom/faceunity/core/entity/FUBundleData;", "(Lcom/faceunity/core/entity/FUBundleData;)V", "value", "", "hairIndex", "getHairIndex", "()I", "setHairIndex", "(I)V", "", "hairIntensity", "getHairIntensity", "()D", "setHairIntensity", "(D)V", "mHairIndex", "getMHairIndex$lib_core_release", "setMHairIndex$lib_core_release", "mHairIntensity", "getMHairIntensity$lib_core_release", "setMHairIntensity$lib_core_release", "mModelController", "Lcom/faceunity/core/controller/BaseSingleController;", "getMModelController$lib_core_release", "()Lcom/faceunity/core/controller/BaseSingleController;", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public abstract class HairBeauty extends BaseSingleModel {
    private int mHairIndex;
    private double mHairIntensity;
    private final BaseSingleController mModelController;

    public HairBeauty(FUBundleData controlBundle) {
        l.f(controlBundle, "controlBundle");
        this.mModelController = FURenderBridge.INSTANCE.getInstance$lib_core_release().getMHairBeautyController$lib_core_release();
        this.mHairIntensity = 1.0d;
    }

    /* JADX INFO: renamed from: getHairIndex, reason: from getter */
    public final int getMHairIndex() {
        return this.mHairIndex;
    }

    /* JADX INFO: renamed from: getHairIntensity, reason: from getter */
    public final double getMHairIntensity() {
        return this.mHairIntensity;
    }

    public final int getMHairIndex$lib_core_release() {
        return this.mHairIndex;
    }

    public final double getMHairIntensity$lib_core_release() {
        return this.mHairIntensity;
    }

    @Override // com.faceunity.core.model.BaseSingleModel
    /* JADX INFO: renamed from: getMModelController$lib_core_release, reason: from getter */
    public BaseSingleController getMModelController() {
        return this.mModelController;
    }

    public final void setHairIndex(int i10) {
        this.mHairIndex = i10;
        setItemParam(HairBeautyParam.INDEX, Integer.valueOf(i10));
    }

    public final void setHairIntensity(double d) {
        this.mHairIntensity = d;
        setItemParam(HairBeautyParam.INTENSITY, Double.valueOf(d));
    }

    public final void setMHairIndex$lib_core_release(int i10) {
        this.mHairIndex = i10;
    }

    public final void setMHairIntensity$lib_core_release(double d) {
        this.mHairIntensity = d;
    }
}
