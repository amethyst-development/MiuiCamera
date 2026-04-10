package com.android.camera.ui;

import android.app.Activity;
import android.content.res.Configuration;
import com.android.camera.Camera;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: renamed from: com.android.camera.ui.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1576g extends Yg.b {
    public int e;

    public final boolean a() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        c3593b.getClass();
        return (C3594c.c() || C3594c.f29859c) && (getContext() instanceof Camera);
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (a()) {
            this.e = C3294f.f((Activity) getContext());
        }
    }

    @Override // android.view.View
    @JacocoIgnore(ignore = false, key = "isFlipPhone", type = 0)
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (a()) {
            Camera camera = (Camera) getContext();
            int iF = C3294f.f(camera);
            if (Math.abs(iF - this.e) == 180) {
                Log.d("CamSurfaceView", A.O.c(new StringBuilder("rotation "), this.e, iF, "->"), new Object[0]);
                camera.Si().f18264g.g(k3.l.e);
            }
            this.e = iF;
        }
    }
}
