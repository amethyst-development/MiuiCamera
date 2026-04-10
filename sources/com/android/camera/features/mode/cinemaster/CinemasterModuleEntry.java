package com.android.camera.features.mode.cinemaster;

import android.content.Context;
import c1.l;
import c1.m;
import com.android.camera.R;
import com.android.camera.data.data.d;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.J;
import com.android.camera.module.entry.BaseModuleEntry;
import e1.C2251a;
import e1.C2252b;
import o2.C3077a;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class CinemasterModuleEntry extends BaseModuleEntry {
    public CinemasterModuleEntry(Context context) {
        super(context);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry
    @JacocoForceIgnore
    public String getEntryName() {
        return CinemasterModuleEntry.class.getName();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public C3077a getModeItem() {
        d dVarCreateComponentDataItem = createComponentDataItem(new int[]{R.drawable.ic_mode_mishot, R.drawable.mode_icon_mishot_mm, R.drawable.mode_icon_dual_video_kino, -1}, R.string.f9y);
        C3077a.C0368a c0368a = new C3077a.C0368a();
        c0368a.f27051a = dVarCreateComponentDataItem;
        return c0368a.a();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public l getModeUI() {
        return new C2251a(this.mContext);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public J getModule() {
        return new CinemasterModule();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public m getModuleDevice() {
        return new C2252b(1);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, c1.k
    public int getModuleId() {
        return 164;
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public int[] getSupportIntentType() {
        return new int[]{0};
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public boolean support() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        return c3593b.e.A1() && !c3593b.D1();
    }
}
