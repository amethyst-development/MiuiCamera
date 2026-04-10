package com.faceunity.core.model.makeup;

import com.faceunity.core.controller.makeup.MakeupController;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUFeaturesData;
import com.faceunity.core.model.BaseSingleModel;
import com.faceunity.core.support.FURenderBridge;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0010¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\u00020\u000f8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R$\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\n\"\u0004\b\u0017\u0010\u0005R\"\u0010\u0019\u001a\u00020\u00188\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R$\u0010\"\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u00188F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001e¨\u0006#"}, d2 = {"Lcom/faceunity/core/model/makeup/SimpleMakeup;", "Lcom/faceunity/core/model/BaseSingleModel;", "Lcom/faceunity/core/entity/FUBundleData;", "controlBundle", "<init>", "(Lcom/faceunity/core/entity/FUBundleData;)V", "combinedBundle", "LWe/s;", "setCombinedConfig", "getCombinedConfig", "()Lcom/faceunity/core/entity/FUBundleData;", "Lcom/faceunity/core/entity/FUFeaturesData;", "buildFUFeaturesData$lib_core_release", "()Lcom/faceunity/core/entity/FUFeaturesData;", "buildFUFeaturesData", "Lcom/faceunity/core/controller/makeup/MakeupController;", "mModelController", "Lcom/faceunity/core/controller/makeup/MakeupController;", "getMModelController$lib_core_release", "()Lcom/faceunity/core/controller/makeup/MakeupController;", "mCombinedBundle", "Lcom/faceunity/core/entity/FUBundleData;", "getMCombinedBundle$lib_core_release", "setMCombinedBundle$lib_core_release", "", "mMakeupIntensity", "D", "getMMakeupIntensity$lib_core_release", "()D", "setMMakeupIntensity$lib_core_release", "(D)V", "value", "getMakeupIntensity", "setMakeupIntensity", "makeupIntensity", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public class SimpleMakeup extends BaseSingleModel {
    private final FUBundleData controlBundle;
    private FUBundleData mCombinedBundle;
    private double mMakeupIntensity;
    private final MakeupController mModelController;

    public SimpleMakeup(FUBundleData controlBundle) {
        l.f(controlBundle, "controlBundle");
        this.controlBundle = controlBundle;
        this.mModelController = FURenderBridge.INSTANCE.getInstance$lib_core_release().getMMakeupController$lib_core_release();
        this.mMakeupIntensity = 1.0d;
    }

    @Override // com.faceunity.core.model.BaseSingleModel
    public FUFeaturesData buildFUFeaturesData$lib_core_release() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        FUBundleData fUBundleData = this.mCombinedBundle;
        if (fUBundleData != null) {
            arrayList.add(fUBundleData);
        }
        linkedHashMap.put("makeup_intensity", Double.valueOf(this.mMakeupIntensity));
        setHasLoaded$lib_core_release(true);
        return new FUFeaturesData(getMModelId(), this.controlBundle, linkedHashMap, null, arrayList, getMIsEnable$lib_core_release(), 8, null);
    }

    /* JADX INFO: renamed from: getCombinedConfig, reason: from getter */
    public final FUBundleData getMCombinedBundle() {
        return this.mCombinedBundle;
    }

    public final FUBundleData getMCombinedBundle$lib_core_release() {
        return this.mCombinedBundle;
    }

    /* JADX INFO: renamed from: getMMakeupIntensity$lib_core_release, reason: from getter */
    public final double getMMakeupIntensity() {
        return this.mMakeupIntensity;
    }

    public final double getMakeupIntensity() {
        return this.mMakeupIntensity;
    }

    public void setCombinedConfig(FUBundleData combinedBundle) {
        replaceItemBundle(this.mCombinedBundle, combinedBundle);
        this.mCombinedBundle = combinedBundle;
    }

    public final void setMCombinedBundle$lib_core_release(FUBundleData fUBundleData) {
        this.mCombinedBundle = fUBundleData;
    }

    public final void setMMakeupIntensity$lib_core_release(double d) {
        this.mMakeupIntensity = d;
    }

    public final void setMakeupIntensity(double d) {
        this.mMakeupIntensity = d;
        setItemParam("makeup_intensity", Double.valueOf(d));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getMModelController$lib_core_release()Lcom/faceunity/core/controller/BaseSingleController; */
    @Override // com.faceunity.core.model.BaseSingleModel
    /* JADX INFO: renamed from: getMModelController$lib_core_release, reason: from getter */
    public MakeupController getMModelController() {
        return this.mModelController;
    }
}
