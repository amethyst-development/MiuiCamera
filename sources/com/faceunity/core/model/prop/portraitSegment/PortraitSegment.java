package com.faceunity.core.model.prop.portraitSegment;

import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.model.prop.Prop;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/faceunity/core/model/prop/portraitSegment/PortraitSegment;", "Lcom/faceunity/core/model/prop/Prop;", "controlBundle", "Lcom/faceunity/core/entity/FUBundleData;", "(Lcom/faceunity/core/entity/FUBundleData;)V", "getControlBundle", "()Lcom/faceunity/core/entity/FUBundleData;", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class PortraitSegment extends Prop {
    private final FUBundleData controlBundle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortraitSegment(FUBundleData controlBundle) {
        super(controlBundle);
        l.f(controlBundle, "controlBundle");
        this.controlBundle = controlBundle;
    }

    public final FUBundleData getControlBundle() {
        return this.controlBundle;
    }
}
