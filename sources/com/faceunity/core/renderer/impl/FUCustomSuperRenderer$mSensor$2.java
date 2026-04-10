package com.faceunity.core.renderer.impl;

import android.hardware.Sensor;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/hardware/Sensor;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 4, 2})
public final class FUCustomSuperRenderer$mSensor$2 extends Lambda implements InterfaceC2906a<Sensor> {
    final /* synthetic */ FUCustomSuperRenderer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FUCustomSuperRenderer$mSensor$2(FUCustomSuperRenderer fUCustomSuperRenderer) {
        super(0);
        this.this$0 = fUCustomSuperRenderer;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: invoke()Ljava/lang/Object; */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // lf.InterfaceC2906a
    public final Sensor invoke() {
        return this.this$0.getMSensorManager().getDefaultSensor(1);
    }
}
