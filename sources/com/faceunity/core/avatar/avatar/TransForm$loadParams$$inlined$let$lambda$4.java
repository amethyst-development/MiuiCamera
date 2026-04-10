package com.faceunity.core.avatar.avatar;

import We.s;
import com.faceunity.core.avatar.control.AvatarController;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"LWe/s;", "invoke", "()V", "com/faceunity/core/avatar/avatar/TransForm$loadParams$4$1", "<anonymous>"}, k = 3, mv = {1, 4, 2})
public final class TransForm$loadParams$$inlined$let$lambda$4 extends Lambda implements InterfaceC2906a<s> {
    final /* synthetic */ float $minX;
    final /* synthetic */ LinkedHashMap $params$inlined;
    final /* synthetic */ TransForm this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransForm$loadParams$$inlined$let$lambda$4(float f10, TransForm transForm, LinkedHashMap linkedHashMap) {
        super(0);
        this.$minX = f10;
        this.this$0 = transForm;
        this.$params$inlined = linkedHashMap;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public /* bridge */ /* synthetic */ s invoke() {
        invoke2();
        return s.f9920a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Possible override for method lf.a.invoke()Ljava/lang/Object; */
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        AvatarController mFUAvatarController$lib_core_release = this.this$0.getMFUAvatarController$lib_core_release();
        long mAvatarId = this.this$0.getMAvatarId();
        float f10 = this.$minX;
        Float mPositionRangeMinY = this.this$0.getMPositionRangeMinY();
        l.c(mPositionRangeMinY);
        float fFloatValue = mPositionRangeMinY.floatValue();
        Float mPositionRangeMinZ = this.this$0.getMPositionRangeMinZ();
        l.c(mPositionRangeMinZ);
        float fFloatValue2 = mPositionRangeMinZ.floatValue();
        Float mPositionRangeMaxX = this.this$0.getMPositionRangeMaxX();
        l.c(mPositionRangeMaxX);
        float fFloatValue3 = mPositionRangeMaxX.floatValue();
        Float mPositionRangeMaxY = this.this$0.getMPositionRangeMaxY();
        l.c(mPositionRangeMaxY);
        float fFloatValue4 = mPositionRangeMaxY.floatValue();
        Float mPositionRangeMaxZ = this.this$0.getMPositionRangeMaxZ();
        l.c(mPositionRangeMaxZ);
        mFUAvatarController$lib_core_release.setInstanceTargetPositionRange(mAvatarId, f10, fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4, mPositionRangeMaxZ.floatValue(), false);
    }
}
