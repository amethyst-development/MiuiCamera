package com.faceunity.core.controller.prop;

import We.s;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
public final class PropController$createItemTex$unit$1 extends Lambda implements InterfaceC2906a<s> {
    final /* synthetic */ int $height;
    final /* synthetic */ String $name;
    final /* synthetic */ long $propId;
    final /* synthetic */ byte[] $rgba;
    final /* synthetic */ int $width;
    final /* synthetic */ PropController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PropController$createItemTex$unit$1(PropController propController, long j10, String str, byte[] bArr, int i10, int i11) {
        super(0);
        this.this$0 = propController;
        this.$propId = j10;
        this.$name = str;
        this.$rgba = bArr;
        this.$width = i10;
        this.$height = i11;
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
        Integer num = this.this$0.getMPropIdMap().get(Long.valueOf(this.$propId));
        if (num != null) {
            this.this$0.doGLThreadAction(new PropController$createItemTex$unit$1$$special$$inlined$let$lambda$1(this, num));
        }
    }
}
