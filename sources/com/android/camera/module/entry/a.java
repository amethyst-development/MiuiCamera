package com.android.camera.module.entry;

import c1.k;
import c1.l;
import c1.m;
import com.android.camera.module.J;
import o2.C3077a;

/* JADX INFO: loaded from: classes2.dex */
public interface a extends k {
    C3077a getModeItem();

    l getModeUI();

    J getModule();

    default m getModuleDevice() {
        return null;
    }

    int[] getSupportIntentType();

    boolean support();
}
