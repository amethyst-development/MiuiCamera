package com.faceunity.core.controller.prop;

import com.faceunity.core.support.FURenderBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/faceunity/core/support/FURenderBridge;", "invoke"}, k = 3, mv = {1, 4, 2})
public final class BasePropController$mFURenderBridge$2 extends Lambda implements InterfaceC2906a<FURenderBridge> {
    public static final BasePropController$mFURenderBridge$2 INSTANCE = new BasePropController$mFURenderBridge$2();

    public BasePropController$mFURenderBridge$2() {
        super(0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: invoke()Ljava/lang/Object; */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // lf.InterfaceC2906a
    public final FURenderBridge invoke() {
        return FURenderBridge.INSTANCE.getInstance$lib_core_release();
    }
}
