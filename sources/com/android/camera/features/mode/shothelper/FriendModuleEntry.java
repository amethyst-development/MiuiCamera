package com.android.camera.features.mode.shothelper;

import L1.c;
import android.content.Context;
import c1.l;
import c1.m;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.FriendModule;
import com.android.camera.module.J;
import com.android.camera.module.entry.BaseModuleEntry;
import v1.C3448b;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FriendModuleEntry extends BaseModuleEntry {
    public FriendModuleEntry(Context context) {
        super(context);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry
    public String getEntryName() {
        return FriendModuleEntry.class.getName();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    @JacocoForceIgnore
    public l getModeUI() {
        return new c(this.mContext);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    @JacocoForceIgnore
    public J getModule() {
        return new FriendModule();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    @JacocoForceIgnore
    public m getModuleDevice() {
        return new C3448b();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, c1.k
    public int getModuleId() {
        return 226;
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public boolean support() {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.q3();
    }
}
