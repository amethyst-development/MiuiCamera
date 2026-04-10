package com.android.camera.ui;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.android.camera.effect.EffectController;

/* JADX INFO: loaded from: classes2.dex */
public final class v0 extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ V6EffectCropView f17079a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(V6EffectCropView v6EffectCropView, Looper looper) {
        super(looper);
        this.f17079a = v6EffectCropView;
    }

    @Override // android.os.Handler
    public final void dispatchMessage(Message message) {
        int i10 = message.what;
        V6EffectCropView v6EffectCropView = this.f17079a;
        if (i10 == 1) {
            v6EffectCropView.f16748m0.cancel();
            if (v6EffectCropView.f16744k0) {
                return;
            }
            v6EffectCropView.f16744k0 = true;
            v6EffectCropView.f16746l0.setupStartValues();
            v6EffectCropView.f16746l0.setTarget(EffectController.q());
            v6EffectCropView.f16746l0.start();
            return;
        }
        if (i10 != 2) {
            return;
        }
        if (v6EffectCropView.f16746l0.isRunning()) {
            v6EffectCropView.f16748m0.setStartDelay(v6EffectCropView.f16746l0.getDuration() - v6EffectCropView.f16746l0.getCurrentPlayTime());
        } else {
            v6EffectCropView.f16748m0.setStartDelay(0L);
        }
        if (v6EffectCropView.f16744k0) {
            v6EffectCropView.f16748m0.setTarget(EffectController.q());
            v6EffectCropView.f16748m0.start();
        }
    }
}
