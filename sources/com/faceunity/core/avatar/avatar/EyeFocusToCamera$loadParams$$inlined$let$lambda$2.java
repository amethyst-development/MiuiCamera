package com.faceunity.core.avatar.avatar;

import We.s;
import com.faceunity.core.avatar.control.AvatarController;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"LWe/s;", "invoke", "()V", "com/faceunity/core/avatar/avatar/EyeFocusToCamera$loadParams$2$1", "<anonymous>"}, k = 3, mv = {1, 4, 2})
public final class EyeFocusToCamera$loadParams$$inlined$let$lambda$2 extends Lambda implements InterfaceC2906a<s> {
    final /* synthetic */ LinkedHashMap $params$inlined;
    final /* synthetic */ float $weight;
    final /* synthetic */ EyeFocusToCamera this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EyeFocusToCamera$loadParams$$inlined$let$lambda$2(float f10, EyeFocusToCamera eyeFocusToCamera, LinkedHashMap linkedHashMap) {
        super(0);
        this.$weight = f10;
        this.this$0 = eyeFocusToCamera;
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
        Float mHeight = this.this$0.getMHeight();
        l.c(mHeight);
        float fFloatValue = mHeight.floatValue();
        Float mDistance = this.this$0.getMDistance();
        l.c(mDistance);
        mFUAvatarController$lib_core_release.setInstanceFocusEyeToCameraParams(mAvatarId, fFloatValue, mDistance.floatValue(), this.$weight, false);
    }
}
