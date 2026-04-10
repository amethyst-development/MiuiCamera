package com.android.camera.features.mode.night.photo;

import A1.a;
import A1.c;
import android.content.Context;
import c1.l;
import c1.m;
import com.android.camera.R;
import com.android.camera.data.data.d;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.module.J;
import com.android.camera.module.entry.BaseModuleEntry;
import o2.C3077a;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class NightModuleEntry extends BaseModuleEntry {
    public NightModuleEntry(Context context) {
        super(context);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry
    @JacocoForceIgnore
    public String getEntryName() {
        return NightModuleEntry.class.getName();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public C3077a getModeItem() {
        d dVarCreateComponentDataItem = createComponentDataItem(new int[]{R.drawable.ic_mode_night_cv, R.drawable.mode_icon_night_mm, R.drawable.mode_icon_night_kino, R.drawable.mode_icon_night_coast}, R.string.gb7);
        C3077a.C0368a c0368a = new C3077a.C0368a();
        c0368a.f27051a = dVarCreateComponentDataItem;
        return c0368a.a();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public l getModeUI() {
        return new a(this.mContext);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public J getModule() {
        return new NightModule();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public m getModuleDevice() {
        return new c(0);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, c1.k
    public int getModuleId() {
        return 173;
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    @JacocoIgnore(ignore = false, key = "isSupportedSuperNightScene", type = 0)
    public boolean support() {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.a5();
    }
}
