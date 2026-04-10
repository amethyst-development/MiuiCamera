package com.android.camera.fragment.top;

import V3.InterfaceC1065d0;
import android.view.View;
import k1.C2826a;

/* JADX INFO: renamed from: com.android.camera.fragment.top.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC1516c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14922a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ViewOnClickListenerC1516c(Object obj, int i10) {
        this.f14922a = i10;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i10 = this.f14922a;
        Object obj = this.b;
        switch (i10) {
            case 0:
                ((FragmentTopAlert) obj).lambda$getLiveMusicHintLayout$2(view);
                break;
            case 1:
                ((com.xiaomi.mimoji.common.module.e) obj).getClass();
                V3.B bA = V3.B.a();
                if (bA != null) {
                    bA.x5(3);
                }
                break;
            default:
                ((C2826a) obj).getClass();
                InterfaceC1065d0.impl().ifPresent(new com.android.camera2.compat.theme.custom.mm.top.M(11));
                G4.a.d("M_fastMotion_", "VALUE_FN_manual_adjust", Boolean.TRUE);
                break;
        }
    }
}
