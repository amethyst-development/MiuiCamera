package com.android.camera.ui;

import V3.j1;
import android.view.View;
import com.android.camera.features.mode.cosmeticmirror.ui.FragmentCosmeticMirror;
import com.android.camera.log.LogU;

/* JADX INFO: renamed from: com.android.camera.ui.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC1579j implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16923a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ViewOnClickListenerC1579j(Object obj, int i10) {
        this.f16923a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.features.mode.cosmeticmirror.ui.FragmentCosmeticMirror.Gd(com.android.camera.features.mode.cosmeticmirror.ui.FragmentCosmeticMirror):void */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.b;
        switch (this.f16923a) {
            case 0:
                int i10 = ConfirmBar.e;
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    runnable.run();
                }
                LogU.i("ConfirmBar", "onClick: btn_confirm");
                break;
            case 1:
                FragmentCosmeticMirror.Gd((FragmentCosmeticMirror) obj);
                break;
            default:
                j1.impl().ifPresent(new com.android.camera2.compat.theme.custom.mm.cinemaster.l(4, (b0.U) obj, view));
                break;
        }
    }
}
