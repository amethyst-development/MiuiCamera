package com.android.camera.features.mode.slow;

import M1.a;
import M1.b;
import android.content.Context;
import c1.l;
import c1.m;
import com.android.camera.R;
import com.android.camera.data.data.d;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.J;
import com.android.camera.module.entry.BaseModuleEntry;
import com.android.camera.module.video.SlowMotionModule;
import o2.C3077a;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class SlowMotionModuleEntry extends BaseModuleEntry {
    public SlowMotionModuleEntry(Context context) {
        super(context);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry
    @JacocoForceIgnore
    public String getEntryName() {
        return SlowMotionModuleEntry.class.getName();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public C3077a getModeItem() {
        d dVarCreateComponentDataItem = createComponentDataItem(new int[]{R.drawable.ic_mode_slow_motion_cv, R.drawable.mode_icon_slow_motion_mm, R.drawable.mode_icon_slow_motion_kino, R.drawable.mode_icon_slow_motion_coast}, R.string.fyk);
        C3077a.C0368a c0368a = new C3077a.C0368a();
        c0368a.f27051a = dVarCreateComponentDataItem;
        return c0368a.a();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public l getModeUI() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.b1(getModule().getCameraManager().G0());
        return new a(this.mContext);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public J getModule() {
        return new SlowMotionModule();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public m getModuleDevice() {
        return new b(1);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, c1.k
    public int getModuleId() {
        return 172;
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public boolean support() {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.O1();
    }
}
