package com.faceunity.core.model.prop.humanOutline;

import com.faceunity.core.controller.prop.PropParam;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUColorRGBData;
import com.faceunity.core.model.prop.Prop;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J$\u0010\u001a\u001a\u001e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001bj\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d`\u001eH\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R$\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\u000e\u0010\u0017\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/faceunity/core/model/prop/humanOutline/HumanOutline;", "Lcom/faceunity/core/model/prop/Prop;", "controlBundle", "Lcom/faceunity/core/entity/FUBundleData;", "(Lcom/faceunity/core/entity/FUBundleData;)V", "getControlBundle", "()Lcom/faceunity/core/entity/FUBundleData;", "value", "Lcom/faceunity/core/entity/FUColorRGBData;", PropParam.LINE_COLOR, "getLineColor", "()Lcom/faceunity/core/entity/FUColorRGBData;", "setLineColor", "(Lcom/faceunity/core/entity/FUColorRGBData;)V", "", PropParam.LINE_GAP, "getLineGap", "()D", "setLineGap", "(D)V", PropParam.LINE_SIZE, "getLineSize", "setLineSize", "mLineColor", "mLineGap", "mLineSize", "buildPropParam", "Ljava/util/LinkedHashMap;", "", "", "Lkotlin/collections/LinkedHashMap;", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class HumanOutline extends Prop {
    private final FUBundleData controlBundle;
    private FUColorRGBData mLineColor;
    private double mLineGap;
    private double mLineSize;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HumanOutline(FUBundleData controlBundle) {
        super(controlBundle);
        l.f(controlBundle, "controlBundle");
        this.controlBundle = controlBundle;
        this.mLineGap = 3.0d;
        this.mLineSize = 1.0d;
        this.mLineColor = new FUColorRGBData(0.0d, 0.0d, 255.0d, 0.0d, 8, null);
    }

    @Override // com.faceunity.core.model.prop.Prop
    public LinkedHashMap<String, Object> buildPropParam() {
        LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put(PropParam.LINE_GAP, Double.valueOf(this.mLineGap));
        linkedHashMap.put(PropParam.LINE_SIZE, Double.valueOf(this.mLineSize));
        linkedHashMap.put(PropParam.LINE_COLOR, this.mLineColor.toScaleRGBArray());
        return linkedHashMap;
    }

    public final FUBundleData getControlBundle() {
        return this.controlBundle;
    }

    /* JADX INFO: renamed from: getLineColor, reason: from getter */
    public final FUColorRGBData getMLineColor() {
        return this.mLineColor;
    }

    /* JADX INFO: renamed from: getLineGap, reason: from getter */
    public final double getMLineGap() {
        return this.mLineGap;
    }

    /* JADX INFO: renamed from: getLineSize, reason: from getter */
    public final double getMLineSize() {
        return this.mLineSize;
    }

    public final void setLineColor(FUColorRGBData value) {
        l.f(value, "value");
        this.mLineColor = value;
        setItemParam(PropParam.LINE_COLOR, value.toScaleRGBArray());
    }

    public final void setLineGap(double d) {
        this.mLineGap = d;
        setItemParam(PropParam.LINE_GAP, Double.valueOf(d));
    }

    public final void setLineSize(double d) {
        this.mLineSize = d;
        setItemParam(PropParam.LINE_SIZE, Double.valueOf(d));
    }
}
