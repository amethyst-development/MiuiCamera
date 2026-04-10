package com.android.camera.features.mode.cosmeticmirror;

import android.content.Context;
import c1.l;
import c1.m;
import com.android.camera.R;
import com.android.camera.data.data.d;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.J;
import com.android.camera.module.entry.BaseModuleEntry;
import g1.C2620a;
import g1.C2623d;
import g1.C2624e;
import o2.C3077a;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class CosmeticMirrorModuleEntry extends BaseModuleEntry {
    public CosmeticMirrorModuleEntry(Context context) {
        super(context);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry
    @JacocoForceIgnore
    public String getEntryName() {
        return CosmeticMirrorModuleEntry.class.getName();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public C3077a getModeItem() {
        d dVarCreateComponentDataItem = createComponentDataItem(new int[]{R.drawable.ic_mode_icon_cosmetic_mirror, R.drawable.mode_icon_cosmetic_mirror_mm, -1, R.drawable.mode_icon_cosmetic_mirror_coast}, R.string.fec);
        C3077a.C0368a c0368a = new C3077a.C0368a();
        c0368a.f27051a = dVarCreateComponentDataItem;
        return c0368a.a();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public l getModeUI() {
        return C3290b.Z() ? new C2624e(this.mContext) : new C2620a(this.mContext);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public J getModule() {
        return new CosmeticMirrorModule();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public m getModuleDevice() {
        return new C2623d(0);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, c1.k
    public int getModuleId() {
        return 224;
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public boolean support() {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.Z5();
    }
}
