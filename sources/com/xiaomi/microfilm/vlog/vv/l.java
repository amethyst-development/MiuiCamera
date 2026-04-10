package com.xiaomi.microfilm.vlog.vv;

import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public final class l implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentVVProcess f18996a;

    public l(FragmentVVProcess fragmentVVProcess) {
        this.f18996a = fragmentVVProcess;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FragmentVVProcess fragmentVVProcess = this.f18996a;
        if (fragmentVVProcess.f18940t0) {
            return;
        }
        fragmentVVProcess.zh(false, true);
    }
}
