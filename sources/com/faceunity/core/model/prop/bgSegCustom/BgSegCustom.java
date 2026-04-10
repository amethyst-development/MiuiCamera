package com.faceunity.core.model.prop.bgSegCustom;

import com.faceunity.core.controller.prop.PropParam;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.model.prop.Prop;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/faceunity/core/model/prop/bgSegCustom/BgSegCustom;", "Lcom/faceunity/core/model/prop/Prop;", "Lcom/faceunity/core/entity/FUBundleData;", "controlBundle", "<init>", "(Lcom/faceunity/core/entity/FUBundleData;)V", "", "rgba", "", "width", "height", "LWe/s;", "createBgSegment", "([BII)V", "removeBgSegment", "()V", "Lcom/faceunity/core/entity/FUBundleData;", "getControlBundle", "()Lcom/faceunity/core/entity/FUBundleData;", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class BgSegCustom extends Prop {
    private final FUBundleData controlBundle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BgSegCustom(FUBundleData controlBundle) {
        super(controlBundle);
        l.f(controlBundle, "controlBundle");
        this.controlBundle = controlBundle;
    }

    public final void createBgSegment(byte[] rgba, int width, int height) {
        l.f(rgba, "rgba");
        createTexForItem(PropParam.TAX_BG, rgba, width, height);
    }

    public final FUBundleData getControlBundle() {
        return this.controlBundle;
    }

    public final void removeBgSegment() {
        deleteTexForItem(PropParam.TAX_BG);
    }
}
