package com.faceunity.core.controller.prop;

import We.s;
import com.faceunity.core.support.FUSDKController;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"LWe/s;", "invoke", "()V", "com/faceunity/core/controller/prop/PropController$createItemTex$unit$1$1$1", "<anonymous>"}, k = 3, mv = {1, 4, 2})
public final class PropController$createItemTex$unit$1$$special$$inlined$let$lambda$1 extends Lambda implements InterfaceC2906a<s> {
    final /* synthetic */ Integer $handle$inlined;
    final /* synthetic */ PropController$createItemTex$unit$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PropController$createItemTex$unit$1$$special$$inlined$let$lambda$1(PropController$createItemTex$unit$1 propController$createItemTex$unit$1, Integer num) {
        super(0);
        this.this$0 = propController$createItemTex$unit$1;
        this.$handle$inlined = num;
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
        FUSDKController fUSDKController = FUSDKController.INSTANCE;
        fUSDKController.deleteTexForItem$lib_core_release(this.$handle$inlined.intValue(), this.this$0.$name);
        int iIntValue = this.$handle$inlined.intValue();
        PropController$createItemTex$unit$1 propController$createItemTex$unit$1 = this.this$0;
        fUSDKController.createTexForItem$lib_core_release(iIntValue, propController$createItemTex$unit$1.$name, propController$createItemTex$unit$1.$rgba, propController$createItemTex$unit$1.$width, propController$createItemTex$unit$1.$height);
    }
}
