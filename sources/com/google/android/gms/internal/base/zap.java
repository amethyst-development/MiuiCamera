package com.google.android.gms.internal.base;

import android.os.Build;
import com.faceunity.wrapper.faceunity;

/* JADX INFO: loaded from: classes3.dex */
public final class zap {
    public static final int zaa;

    static {
        zaa = Build.VERSION.SDK_INT >= 31 ? faceunity.FUAITYPE_HUMAN_PROCESSOR_3D_DANCE : 0;
    }
}
