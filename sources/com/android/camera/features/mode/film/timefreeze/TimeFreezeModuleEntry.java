package com.android.camera.features.mode.film.timefreeze;

import android.content.Context;
import c1.l;
import c1.m;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.J;
import com.android.camera.module.TimeFreezeModule;
import com.android.camera.module.entry.BaseModuleEntry;
import r1.C3209a;
import r1.C3210b;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class TimeFreezeModuleEntry extends BaseModuleEntry {
    public TimeFreezeModuleEntry(Context context) {
        super(context);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry
    @JacocoForceIgnore
    public String getEntryName() {
        return TimeFreezeModuleEntry.class.getName();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public l getModeUI() {
        return new C3209a(this.mContext);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public J getModule() {
        return new TimeFreezeModule();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public m getModuleDevice() {
        return new C3210b(0);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, c1.k
    public int getModuleId() {
        return 213;
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public boolean support() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        return false;
    }
}
