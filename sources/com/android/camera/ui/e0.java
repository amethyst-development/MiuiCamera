package com.android.camera.ui;

import A.J2;
import android.graphics.Rect;
import androidx.annotation.Nullable;
import com.android.camera.jacoco.JacocoIgnore;
import f6.C2341f;

/* JADX INFO: loaded from: classes2.dex */
public interface e0 {
    J2 B();

    void G(boolean z4);

    Rect a();

    @Nullable
    @JacocoIgnore(ignore = false, key = "isSupportRenderEngineV2", type = 0)
    default Me.t b(De.d dVar) {
        return null;
    }

    float[] c();

    @JacocoIgnore(ignore = false, key = "isSupportRenderEngineV2", type = 0)
    default void d(De.d dVar, Object... objArr) {
    }

    boolean e();

    void f();

    @JacocoIgnore(ignore = false, key = "isSupportRenderEngineV2", type = 0)
    default void g(De.d dVar) {
    }

    Oe.a getSurfaceTexture();

    C2341f h();

    @JacocoIgnore(ignore = false, key = "isSupportRenderEngineV2", type = 0)
    default void i(De.d dVar, boolean z4) {
    }

    O5.d j();

    void requestRender();
}
