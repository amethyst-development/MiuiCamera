package com.android.camera.features.mode.portrait;

import H1.h;
import H1.k;
import H1.m;
import android.content.Context;
import c1.l;
import com.android.camera.R;
import com.android.camera.data.data.d;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.J;
import com.android.camera.module.entry.BaseModuleEntry;
import defpackage.C0491;
import o2.C3077a;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class PortraitModuleEntry extends BaseModuleEntry {
    public PortraitModuleEntry(Context context) {
        super(context);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry
    @JacocoForceIgnore
    public String getEntryName() {
        return PortraitModuleEntry.class.getName();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public C3077a getModeItem() {
        d dVarCreateComponentDataItem = createComponentDataItem(new int[]{R.drawable.ic_mode_portrait_cv, R.drawable.mode_icon_portrait_mm, R.drawable.mode_icon_portrait_kino, R.drawable.mode_icon_portrait_coast}, R.string.fyn);
        C3077a.C0368a c0368a = new C3077a.C0368a();
        c0368a.f27051a = dVarCreateComponentDataItem;
        return c0368a.a();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public l getModeUI() {
        return C3290b.Y() ? new H1.l(this.mContext) : C3290b.Z() ? new m(this.mContext) : new h(this.mContext);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public J getModule() {
        return new PortraitModule();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public c1.m getModuleDevice() {
        return new k(0);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, c1.k
    public int getModuleId() {
        return 171;
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public boolean support() {
        boolean z4 = C3593b.f29847h;
        C0491 c0491 = C3593b.C0436b.f29857a.e;
        c0491.getClass();
        return c0491.S4();
    }
}
