package com.faceunity.core.model.action;

import android.graphics.Point;
import com.faceunity.core.FURenderConstants;
import com.faceunity.core.controller.BaseSingleController;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUFeaturesData;
import com.faceunity.core.model.BaseSingleModel;
import com.faceunity.core.support.FURenderBridge;
import com.faceunity.toolbox.utils.FUDensityUtils;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\r\u0010\u000b\u001a\u00020\fH\u0010¢\u0006\u0002\b\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/faceunity/core/model/action/ActionRecognition;", "Lcom/faceunity/core/model/BaseSingleModel;", "controlBundle", "Lcom/faceunity/core/entity/FUBundleData;", "(Lcom/faceunity/core/entity/FUBundleData;)V", "getControlBundle", "()Lcom/faceunity/core/entity/FUBundleData;", "mModelController", "Lcom/faceunity/core/controller/BaseSingleController;", "getMModelController$lib_core_release", "()Lcom/faceunity/core/controller/BaseSingleController;", "buildFUFeaturesData", "Lcom/faceunity/core/entity/FUFeaturesData;", "buildFUFeaturesData$lib_core_release", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class ActionRecognition extends BaseSingleModel {
    private final FUBundleData controlBundle;
    private final BaseSingleController mModelController;

    public ActionRecognition(FUBundleData controlBundle) {
        l.f(controlBundle, "controlBundle");
        this.controlBundle = controlBundle;
        this.mModelController = FURenderBridge.INSTANCE.getInstance$lib_core_release().getMActionRecognitionController$lib_core_release();
    }

    @Override // com.faceunity.core.model.BaseSingleModel
    public FUFeaturesData buildFUFeaturesData$lib_core_release() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Point screenMetrics = FUDensityUtils.getScreenMetrics(FURenderConstants.getApplication());
        if (screenMetrics.y / screenMetrics.x > 1.7777778f) {
            linkedHashMap.put(ActionRecognitionParam.EDGE_DISTANCE, Double.valueOf(0.1d));
        }
        setHasLoaded$lib_core_release(true);
        return new FUFeaturesData(getMModelId(), this.controlBundle, linkedHashMap, null, null, getMIsEnable$lib_core_release(), 24, null);
    }

    public final FUBundleData getControlBundle() {
        return this.controlBundle;
    }

    @Override // com.faceunity.core.model.BaseSingleModel
    /* JADX INFO: renamed from: getMModelController$lib_core_release, reason: from getter */
    public BaseSingleController getMModelController() {
        return this.mModelController;
    }
}
