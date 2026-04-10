package com.faceunity.core.model.prop.expression;

import androidx.annotation.NonNull;
import com.faceunity.core.controller.prop.PropParam;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.enumeration.FUAITypeEnum;
import com.faceunity.core.model.prop.Prop;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J$\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014j\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016`\u0017H\u0014R*\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR*\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\t\"\u0004\b\u0010\u0010\u000bR\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/faceunity/core/model/prop/expression/ExpressionRecognition;", "Lcom/faceunity/core/model/prop/Prop;", "controlBundle", "Lcom/faceunity/core/entity/FUBundleData;", "(Lcom/faceunity/core/entity/FUBundleData;)V", "value", "Lcom/faceunity/core/enumeration/FUAITypeEnum;", "aiType", "getAiType", "()Lcom/faceunity/core/enumeration/FUAITypeEnum;", "setAiType", "(Lcom/faceunity/core/enumeration/FUAITypeEnum;)V", "getControlBundle", "()Lcom/faceunity/core/entity/FUBundleData;", "landmarksType", "getLandmarksType", "setLandmarksType", "mAIType", "mLandmarksType", "buildPropParam", "Ljava/util/LinkedHashMap;", "", "", "Lkotlin/collections/LinkedHashMap;", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class ExpressionRecognition extends Prop {
    private final FUBundleData controlBundle;
    private FUAITypeEnum mAIType;
    private FUAITypeEnum mLandmarksType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpressionRecognition(FUBundleData controlBundle) {
        super(controlBundle);
        l.f(controlBundle, "controlBundle");
        this.controlBundle = controlBundle;
    }

    @Override // com.faceunity.core.model.prop.Prop
    public LinkedHashMap<String, Object> buildPropParam() {
        LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<>();
        FUAITypeEnum fUAITypeEnum = this.mAIType;
        if (fUAITypeEnum != null) {
            linkedHashMap.put(PropParam.KEY_AI_TYPE, Integer.valueOf(fUAITypeEnum.getType()));
        }
        FUAITypeEnum fUAITypeEnum2 = this.mLandmarksType;
        if (fUAITypeEnum2 != null) {
            linkedHashMap.put(PropParam.KEY_LANDMARKS_TYPE, Integer.valueOf(fUAITypeEnum2.getType()));
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: getAiType, reason: from getter */
    public final FUAITypeEnum getMAIType() {
        return this.mAIType;
    }

    public final FUBundleData getControlBundle() {
        return this.controlBundle;
    }

    /* JADX INFO: renamed from: getLandmarksType, reason: from getter */
    public final FUAITypeEnum getMLandmarksType() {
        return this.mLandmarksType;
    }

    public final void setAiType(@NonNull FUAITypeEnum fUAITypeEnum) {
        this.mAIType = fUAITypeEnum;
        if (fUAITypeEnum != null) {
            setItemParam(PropParam.KEY_AI_TYPE, Integer.valueOf(fUAITypeEnum.getType()));
        }
    }

    public final void setLandmarksType(@NonNull FUAITypeEnum fUAITypeEnum) {
        this.mLandmarksType = fUAITypeEnum;
        if (fUAITypeEnum != null) {
            setItemParam(PropParam.KEY_LANDMARKS_TYPE, Integer.valueOf(fUAITypeEnum.getType()));
        }
    }
}
