package com.google.firebase.platforminfo;

import We.e;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class KotlinDetector {
    private KotlinDetector() {
    }

    @Nullable
    public static String detectVersion() {
        try {
            return e.e.toString();
        } catch (NoClassDefFoundError unused) {
            return null;
        }
    }
}
