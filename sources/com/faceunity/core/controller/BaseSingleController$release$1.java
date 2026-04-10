package com.faceunity.core.controller;

import We.s;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
public final class BaseSingleController$release$1 extends Lambda implements InterfaceC2906a<s> {
    final /* synthetic */ CountDownLatch $countDownLatch;
    final /* synthetic */ BaseSingleController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSingleController$release$1(BaseSingleController baseSingleController, CountDownLatch countDownLatch) {
        super(0);
        this.this$0 = baseSingleController;
        this.$countDownLatch = countDownLatch;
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
        if (!this.this$0.getMModelIdMap().isEmpty()) {
            Iterator<Map.Entry<Long, Integer>> it = this.this$0.getMModelIdMap().entrySet().iterator();
            while (it.hasNext()) {
                this.this$0.unbindAndDestroyControllerBundle(it.next().getValue().intValue());
            }
        }
        this.this$0.getMModelIdMap().clear();
        this.this$0.mFUTextureImageDataMap.clear();
        this.$countDownLatch.countDown();
    }
}
