package com.android.camera.fragment;

import com.android.camera.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14953a;
    public final /* synthetic */ com.android.camera.data.data.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.z f14954c;

    public /* synthetic */ u(int i10, com.android.camera.data.data.c cVar, kotlin.jvm.internal.z zVar) {
        this.f14953a = i10;
        this.b = cVar;
        this.f14954c = zVar;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        X3.c it = (X3.c) obj;
        kotlin.jvm.internal.l.f(it, "it");
        it.updateEVState(this.f14953a);
        it.notifySpecifyDataSetChange(R.string.gl9);
        it.notifySpecifyDataSetChange(this.b.getDisplayTitleString());
        if (this.f14954c.f23421a) {
            it.notifySpecifyDataSetChange(O9.f.pref_camera_manually_exposure_value_abbr);
        }
        return We.s.f9920a;
    }
}
