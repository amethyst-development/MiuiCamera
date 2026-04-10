package com.android.camera2.compat;

import com.android.camera.jacoco.JacocoForceIgnore;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class MiCameraCompat {

    public static class Singleton {
        private static final MiCameraCompatBaseImpl IMPL;

        static {
            if (C3594c.f29866l) {
                IMPL = new MiCameraCompatUnisocImpl();
                return;
            }
            if (C3594c.f29864j) {
                IMPL = new MiCameraCompatQcomImpl();
                return;
            }
            if (C3594c.f29863i) {
                IMPL = new MiCameraCompatMtkImpl();
            } else if (C3594c.f29865k) {
                IMPL = new MiCameraCompatFranklinImpl();
            } else {
                IMPL = new MiCameraCompatBaseImpl();
            }
        }

        private Singleton() {
        }
    }

    @JacocoForceIgnore
    private MiCameraCompat() {
    }

    public static MiCameraCompatBaseImpl instance() {
        return Singleton.IMPL;
    }
}
