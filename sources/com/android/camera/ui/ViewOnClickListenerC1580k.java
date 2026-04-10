package com.android.camera.ui;

import A.RunnableC0650y;
import P5.RunnableC1011n0;
import android.content.Context;
import android.view.View;
import com.android.camera.R;
import com.android.camera.log.LogU;
import lf.InterfaceC2906a;
import miuix.appcompat.app.AlertDialog;

/* JADX INFO: renamed from: com.android.camera.ui.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC1580k implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2906a f16924a;
    public final /* synthetic */ Runnable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ConfirmBar f16925c;

    public /* synthetic */ ViewOnClickListenerC1580k(InterfaceC2906a interfaceC2906a, Runnable runnable, ConfirmBar confirmBar) {
        this.f16924a = interfaceC2906a;
        this.b = runnable;
        this.f16925c = confirmBar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i10 = ConfirmBar.e;
        boolean zBooleanValue = ((Boolean) this.f16924a.invoke()).booleanValue();
        Runnable runnable = this.b;
        if (zBooleanValue) {
            ConfirmBar confirmBar = this.f16925c;
            if (confirmBar.d == null) {
                String string = confirmBar.getContext().getString(R.string.fy6);
                kotlin.jvm.internal.l.e(string, "getString(...)");
                String string2 = confirmBar.getContext().getString(R.string.fuk);
                kotlin.jvm.internal.l.e(string2, "getString(...)");
                String string3 = confirmBar.getContext().getString(R.string.fy4);
                kotlin.jvm.internal.l.e(string3, "getString(...)");
                Context context = confirmBar.getContext();
                kotlin.jvm.internal.l.e(context, "getContext(...)");
                AlertDialog alertDialogB = Xb.p.b(context, null, string, string2, new RunnableC1011n0(4, runnable, confirmBar), string3, new RunnableC0650y(confirmBar, 22), null, null);
                confirmBar.d = alertDialogB;
                alertDialogB.setOnDismissListener(new G1.c(confirmBar, 2));
                We.s sVar = We.s.f9920a;
            }
        } else {
            runnable.run();
            We.s sVar2 = We.s.f9920a;
        }
        LogU.i("ConfirmBar", "onClick: btn_cancel");
    }
}
