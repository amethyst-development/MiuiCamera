package com.faceunity.core.model.prop.animoji;

import com.faceunity.core.controller.prop.PropParam;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.model.prop.Prop;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J$\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010j\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012`\u0013H\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R&\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/faceunity/core/model/prop/animoji/Animoji;", "Lcom/faceunity/core/model/prop/Prop;", "controlBundle", "Lcom/faceunity/core/entity/FUBundleData;", "(Lcom/faceunity/core/entity/FUBundleData;)V", "getControlBundle", "()Lcom/faceunity/core/entity/FUBundleData;", "value", "", "enableFaceFollow", "getEnableFaceFollow", "()Z", "setEnableFaceFollow", "(Z)V", "mEnableFaceFollow", "buildPropParam", "Ljava/util/LinkedHashMap;", "", "", "Lkotlin/collections/LinkedHashMap;", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class Animoji extends Prop {
    private final FUBundleData controlBundle;
    private boolean enableFaceFollow;
    private boolean mEnableFaceFollow;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Animoji(FUBundleData controlBundle) {
        super(controlBundle);
        l.f(controlBundle, "controlBundle");
        this.controlBundle = controlBundle;
        this.mEnableFaceFollow = true;
        this.enableFaceFollow = true;
    }

    @Override // com.faceunity.core.model.prop.Prop
    public LinkedHashMap<String, Object> buildPropParam() {
        LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("is3DFlipH", 1);
        linkedHashMap.put(PropParam.FLIP_TRACK, 1);
        linkedHashMap.put(PropParam.FLIP_LIGHT, 1);
        linkedHashMap.put(PropParam.FACE_FOLLOW, Double.valueOf(this.mEnableFaceFollow ? 1.0d : 0.0d));
        linkedHashMap.put(PropParam.IS_FIX_X, Double.valueOf(this.mEnableFaceFollow ? 0.0d : 1.0d));
        linkedHashMap.put(PropParam.IS_FIX_Y, Double.valueOf(this.mEnableFaceFollow ? 0.0d : 1.0d));
        linkedHashMap.put(PropParam.IS_FIX_Z, Double.valueOf(this.mEnableFaceFollow ? 0.0d : 1.0d));
        linkedHashMap.put(PropParam.FIX_ROTATION, Double.valueOf(this.mEnableFaceFollow ? 0.0d : 1.0d));
        return linkedHashMap;
    }

    public final FUBundleData getControlBundle() {
        return this.controlBundle;
    }

    /* JADX INFO: renamed from: getEnableFaceFollow, reason: from getter */
    public final boolean getMEnableFaceFollow() {
        return this.mEnableFaceFollow;
    }

    public final void setEnableFaceFollow(boolean z4) {
        this.enableFaceFollow = z4;
        setItemParam(PropParam.FACE_FOLLOW, Double.valueOf(z4 ? 1.0d : 0.0d));
        setItemParam(PropParam.IS_FIX_X, Double.valueOf(z4 ? 0.0d : 1.0d));
        setItemParam(PropParam.IS_FIX_Y, Double.valueOf(z4 ? 0.0d : 1.0d));
        setItemParam(PropParam.IS_FIX_Z, Double.valueOf(z4 ? 0.0d : 1.0d));
        setItemParam(PropParam.FIX_ROTATION, Double.valueOf(z4 ? 0.0d : 1.0d));
    }
}
