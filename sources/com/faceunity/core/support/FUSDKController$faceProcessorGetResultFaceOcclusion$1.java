package com.faceunity.core.support;

import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 2})
public final class FUSDKController$faceProcessorGetResultFaceOcclusion$1 extends Lambda implements InterfaceC2906a<Object> {
    final /* synthetic */ int $index;
    final /* synthetic */ int $res;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FUSDKController$faceProcessorGetResultFaceOcclusion$1(int i10, int i11) {
        super(0);
        this.$index = i10;
        this.$res = i11;
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        return "fuFaceProcessorGetResultFaceOcclusion   index:" + this.$index + "    res:" + this.$res;
    }
}
