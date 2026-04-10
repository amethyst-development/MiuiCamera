package com.android.camera.features.mode.clone;

import android.content.Context;
import c1.l;
import c1.m;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.CloneModule;
import com.android.camera.module.J;
import com.android.camera.module.entry.BaseModuleEntry;
import f1.C2324a;
import f1.C2325b;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class CloneModuleEntry extends BaseModuleEntry {
    public CloneModuleEntry(Context context) {
        super(context);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry
    @JacocoForceIgnore
    public String getEntryName() {
        return CloneModuleEntry.class.getName();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public l getModeUI() {
        return new C2324a(this.mContext);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public J getModule() {
        return new CloneModule();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public m getModuleDevice() {
        return new C2325b();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, c1.k
    public int getModuleId() {
        return 185;
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public boolean support() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        return C3593b.f29847h;
    }
}
