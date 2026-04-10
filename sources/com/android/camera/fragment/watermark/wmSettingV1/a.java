package com.android.camera.fragment.watermark.wmSettingV1;

import A.P;
import F2.g;
import android.view.View;
import b0.G;
import b0.W0;
import com.android.camera.data.data.c;
import com.android.camera.data.data.h;
import com.android.camera.data.data.j;
import com.android.camera.log.LogU;
import j0.C2784a;
import n9.C3012E;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f15079a;
    public final /* synthetic */ WatermarkTopSimpleAdapter b;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public a(WatermarkTopSimpleAdapter watermarkTopSimpleAdapter, g gVar) {
        this.b = watermarkTopSimpleAdapter;
        this.f15079a = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        g gVar = this.f15079a;
        boolean zEquals = gVar.f2660g.equals("watermark_off");
        C3012E c3012e = C3012E.f26691a;
        C3012E.b(!zEquals);
        if (!zEquals) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.Y1()) {
                j.r0(false);
                W0 w0B = ((C2784a.C0314a) Z.a.h()).b(Z.a.f().z() != 0 ? 0 : 1);
                w0B.f();
                ((G) Z.a.a().v(G.class)).g(w0B, c.VALUE_OFF);
                w0B.b();
            }
        }
        if (!zEquals && h.j0()) {
            P.i("pref_camera_crop_preferred_key", false);
        }
        LogU.i("WatermarkTopAdapter", "onClick watermark type > : " + gVar.d);
        if (C3012E.f()) {
            C3012E.q(gVar.f2661h);
        }
        this.b.notifyDataSetChanged();
    }
}
