package com.android.camera.module.video;

import Me.C0938e;
import com.android.camera.ui.e0;
import com.xiaomi.gl.MIGL;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class h {
    public static final int[] d = {12344};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f15763a = true;
    public Ge.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15764c;

    public final void a(e0 e0Var) {
        e0Var.g(De.d.f1962m);
        synchronized (this) {
            Ge.f fVar = this.b;
            if (fVar != null) {
                MIGL.eglMakeNoCurrent(fVar.f3132a.f3130a);
            }
        }
    }

    public final void b(e0 e0Var, int i10) {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.t1()) {
            if (com.android.camera.data.data.o.V(i10) || Z.a.f().g("pref_camera_pro_video_waveform_graph", true) || i10 == 164) {
                this.f15764c = i10;
                De.d dVar = De.d.f1962m;
                C0938e c0938e = (C0938e) e0Var.b(dVar);
                if (c0938e != null) {
                    c0938e.f5414g = this;
                    c0938e.f5424q.f5425a = this;
                }
                e0Var.i(dVar, true);
            }
        }
    }
}
