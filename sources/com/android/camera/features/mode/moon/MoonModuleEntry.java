package com.android.camera.features.mode.moon;

import android.content.Context;
import c1.l;
import c1.m;
import com.android.camera.R;
import com.android.camera.data.data.d;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.J;
import com.android.camera.module.SuperMoonModule;
import com.android.camera.module.entry.BaseModuleEntry;
import o2.C3077a;
import r1.C3210b;
import u1.C3404a;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class MoonModuleEntry extends BaseModuleEntry {
    public MoonModuleEntry(Context context) {
        super(context);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry
    @JacocoForceIgnore
    public String getEntryName() {
        return MoonModuleEntry.class.getName();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public C3077a getModeItem() {
        d dVarCreateComponentDataItem = createComponentDataItem(new int[]{R.drawable.ic_mode_super_moon_cv, R.drawable.mode_icon_super_moon_mm, R.drawable.mode_icon_super_moon_kino, R.drawable.mode_icon_super_moon_coast}, R.string.fyr);
        C3077a.C0368a c0368a = new C3077a.C0368a();
        c0368a.f27051a = dVarCreateComponentDataItem;
        return c0368a.a();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public l getModeUI() {
        return new C3404a(this.mContext);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public J getModule() {
        return new SuperMoonModule();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public m getModuleDevice() {
        return new C3210b(1);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, c1.k
    public int getModuleId() {
        return 188;
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public boolean support() {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.B4();
    }
}
