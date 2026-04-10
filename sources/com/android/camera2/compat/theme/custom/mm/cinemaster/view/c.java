package com.android.camera2.compat.theme.custom.mm.cinemaster.view;

import V1.A;
import android.widget.CompoundButton;
import com.xiaomi.microfilm.vlog.vv.FragmentVVProcess;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17295a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f17295a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.cinemaster.view.CinePopupConnectView.d(com.android.camera2.compat.theme.custom.mm.cinemaster.view.CinePopupConnectView, android.widget.CompoundButton, boolean):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.xiaomi.microfilm.vlog.vv.FragmentVVProcess.ud(com.xiaomi.microfilm.vlog.vv.FragmentVVProcess, boolean):void */
    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
        int i10 = this.f17295a;
        Object obj = this.b;
        switch (i10) {
            case 0:
                ((CinePopupConnectView) obj).lambda$initListener$4(compoundButton, z4);
                break;
            default:
                A.i("showExitConfirm onCheckedChanged ", ((FragmentVVProcess) obj).TAG, z4);
                break;
        }
    }
}
