package com.faceunity.core.controller.prop;

import We.s;
import com.faceunity.core.bundle.FUBundleManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
public final class PropController$setBundleEnable$unit$1 extends Lambda implements InterfaceC2906a<s> {
    final /* synthetic */ boolean $enable;
    final /* synthetic */ long $modelId;
    final /* synthetic */ PropController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PropController$setBundleEnable$unit$1(PropController propController, long j10, boolean z4) {
        super(0);
        this.this$0 = propController;
        this.$modelId = j10;
        this.$enable = z4;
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
        Integer num = this.this$0.getMPropIdMap().get(Long.valueOf(this.$modelId));
        if (num != null) {
            if (this.$enable) {
                FUBundleManager.bindControllerBundle$default(this.this$0.getMBundleManager(), num.intValue(), false, 2, null);
            } else {
                this.this$0.getMBundleManager().unbindControllerBundle(num.intValue());
            }
        }
    }
}
