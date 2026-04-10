package com.faceunity.core.avatar.control;

import We.s;
import com.faceunity.core.entity.FUBundleData;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"LWe/s;", "invoke", "()V", "com/faceunity/core/avatar/control/BaseAvatarController$applyCreateAnimationBundle$2$1", "<anonymous>"}, k = 3, mv = {1, 4, 2})
public final class BaseAvatarController$applyCreateAnimationBundle$$inlined$forEach$lambda$1 extends Lambda implements InterfaceC2906a<s> {
    final /* synthetic */ FUBundleData $bundle;
    final /* synthetic */ CountDownLatch $countDownLatch$inlined;
    final /* synthetic */ BaseAvatarController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseAvatarController$applyCreateAnimationBundle$$inlined$forEach$lambda$1(FUBundleData fUBundleData, BaseAvatarController baseAvatarController, CountDownLatch countDownLatch) {
        super(0);
        this.$bundle = fUBundleData;
        this.this$0 = baseAvatarController;
        this.$countDownLatch$inlined = countDownLatch;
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
        this.this$0.createBundle(this.$bundle);
        this.$countDownLatch$inlined.countDown();
    }
}
