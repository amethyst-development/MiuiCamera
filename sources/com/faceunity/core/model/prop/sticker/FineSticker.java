package com.faceunity.core.model.prop.sticker;

import com.faceunity.core.controller.prop.PropParam;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.model.prop.Prop;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0016\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rj\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f`\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u0005\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u0006\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u0007\u0010\u001aR$\u0010 \u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00138F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/faceunity/core/model/prop/sticker/FineSticker;", "Lcom/faceunity/core/model/prop/Prop;", "Lcom/faceunity/core/entity/FUBundleData;", "controlBundle", "", "isFlipPoints", "is3DFlipH", "isClick", "<init>", "(Lcom/faceunity/core/entity/FUBundleData;ZZZ)V", "LWe/s;", "onClick", "()V", "Ljava/util/LinkedHashMap;", "", "", "Lkotlin/collections/LinkedHashMap;", "buildPropParam", "()Ljava/util/LinkedHashMap;", "", "mForcePortrait", "I", "Lcom/faceunity/core/entity/FUBundleData;", "getControlBundle", "()Lcom/faceunity/core/entity/FUBundleData;", "Z", "()Z", "value", "getForcePortrait", "()I", "setForcePortrait", "(I)V", "forcePortrait", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public class FineSticker extends Prop {
    private final FUBundleData controlBundle;
    private final boolean is3DFlipH;
    private final boolean isClick;
    private final boolean isFlipPoints;
    private int mForcePortrait;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public FineSticker(FUBundleData fUBundleData) {
        this(fUBundleData, false, false, false, 14, null);
    }

    @Override // com.faceunity.core.model.prop.Prop
    public LinkedHashMap<String, Object> buildPropParam() {
        LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<>();
        if (this.isFlipPoints) {
            linkedHashMap.put("is_flip_points", 1);
        }
        if (this.is3DFlipH) {
            linkedHashMap.put("is3DFlipH", 1);
        }
        linkedHashMap.put(PropParam.FORCE_PORTRAIT, Integer.valueOf(getMForcePortrait()));
        return linkedHashMap;
    }

    public final FUBundleData getControlBundle() {
        return this.controlBundle;
    }

    /* JADX INFO: renamed from: getForcePortrait, reason: from getter */
    public final int getMForcePortrait() {
        return this.mForcePortrait;
    }

    /* JADX INFO: renamed from: is3DFlipH, reason: from getter */
    public final boolean getIs3DFlipH() {
        return this.is3DFlipH;
    }

    /* JADX INFO: renamed from: isClick, reason: from getter */
    public final boolean getIsClick() {
        return this.isClick;
    }

    /* JADX INFO: renamed from: isFlipPoints, reason: from getter */
    public final boolean getIsFlipPoints() {
        return this.isFlipPoints;
    }

    public final void onClick() {
        if (this.isClick) {
            setItemParam(PropParam.MOUSE_DOWN, Double.valueOf(1.0d));
        }
    }

    public final void setForcePortrait(int i10) {
        this.mForcePortrait = i10;
        setItemParam(PropParam.FORCE_PORTRAIT, Integer.valueOf(i10));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public FineSticker(FUBundleData fUBundleData, boolean z4) {
        this(fUBundleData, z4, false, false, 12, null);
    }

    public FineSticker(FUBundleData fUBundleData, boolean z4, boolean z7) {
        this(fUBundleData, z4, z7, false, 8, null);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0010: CONSTRUCTOR 
      (r2v0 com.faceunity.core.entity.FUBundleData)
      (wrap:boolean:?: TERNARY null = ((wrap:int:0x0000: ARITH (r6v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? false : (r3v0 boolean))
      (wrap:boolean:?: TERNARY null = ((wrap:int:0x0006: ARITH (r6v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? false : (r4v0 boolean))
      (wrap:boolean:?: TERNARY null = ((wrap:int:0x000b: ARITH (r6v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? false : (r5v0 boolean))
     A[MD:(com.faceunity.core.entity.FUBundleData, boolean, boolean, boolean):void (m)] (LINE:4) call: com.faceunity.core.model.prop.sticker.FineSticker.<init>(com.faceunity.core.entity.FUBundleData, boolean, boolean, boolean):void type: THIS */
    public /* synthetic */ FineSticker(FUBundleData fUBundleData, boolean z4, boolean z7, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fUBundleData, (i10 & 2) != 0 ? false : z4, (i10 & 4) != 0 ? false : z7, (i10 & 8) != 0 ? false : z10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FineSticker(FUBundleData controlBundle, boolean z4, boolean z7, boolean z10) {
        super(controlBundle);
        l.f(controlBundle, "controlBundle");
        this.controlBundle = controlBundle;
        this.isFlipPoints = z4;
        this.is3DFlipH = z7;
        this.isClick = z10;
    }
}
