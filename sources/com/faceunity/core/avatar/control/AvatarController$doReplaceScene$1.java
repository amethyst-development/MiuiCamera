package com.faceunity.core.avatar.control;

import We.s;
import com.faceunity.core.avatar.entity.FUACompareData;
import com.faceunity.core.avatar.entity.FUASceneData;
import com.faceunity.core.listener.OnExecuteListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
public final class AvatarController$doReplaceScene$1 extends Lambda implements InterfaceC2906a<s> {
    final /* synthetic */ FUACompareData $compareData;
    final /* synthetic */ OnExecuteListener $listener;
    final /* synthetic */ FUASceneData $newSceneData;
    final /* synthetic */ FUASceneData $oldSceneData;
    final /* synthetic */ AvatarController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvatarController$doReplaceScene$1(AvatarController avatarController, FUASceneData fUASceneData, FUASceneData fUASceneData2, FUACompareData fUACompareData, OnExecuteListener onExecuteListener) {
        super(0);
        this.this$0 = avatarController;
        this.$oldSceneData = fUASceneData;
        this.$newSceneData = fUASceneData2;
        this.$compareData = fUACompareData;
        this.$listener = onExecuteListener;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public /* bridge */ /* synthetic */ s invoke() throws InterruptedException {
        invoke2();
        return s.f9920a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Possible override for method lf.a.invoke()Ljava/lang/Object; */
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() throws InterruptedException {
        this.this$0.getMFUAvatarDataConverter().converterReplaceScene(this.$oldSceneData, this.$newSceneData, this.$compareData);
        this.this$0.applyCompData(this.$compareData, this.$listener);
    }
}
