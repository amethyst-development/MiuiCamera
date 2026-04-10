package com.xiaomi.microfilm.dualcam.mode;

import android.content.Context;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.J;
import com.android.camera.module.entry.BaseModuleEntry;
import o2.C3077a;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
public class DualCamModuleEntry extends BaseModuleEntry {
    public DualCamModuleEntry(Context context) {
        super(context);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry
    @JacocoForceIgnore
    public String getEntryName() {
        return DualCamModuleEntry.class.getName();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public C3077a getModeItem() {
        int[] iArr = {R.drawable.ic_mode_dual_video_cv, R.drawable.mode_icon_dual_video_mm, R.drawable.mode_icon_dual_video_kino, -1};
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.n0();
        com.android.camera.data.data.d dVarCreateComponentDataItem = createComponentDataItem(iArr, R.string.gdr);
        C3077a.C0368a c0368a = new C3077a.C0368a();
        c0368a.f27051a = dVarCreateComponentDataItem;
        return c0368a.a();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public c1.l getModeUI() {
        return new a(this.mContext);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public J getModule() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.n0();
        return new DualVideoRecordModule();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public c1.m getModuleDevice() {
        return new b();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, c1.k
    public int getModuleId() {
        return 204;
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public boolean support() {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.e3();
    }
}
