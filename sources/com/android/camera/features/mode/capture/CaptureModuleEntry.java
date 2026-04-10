package com.android.camera.features.mode.capture;

import android.content.Context;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.J;
import com.android.camera.module.entry.BaseModuleEntry;
import o2.C3077a;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class CaptureModuleEntry extends BaseModuleEntry {
    public CaptureModuleEntry(Context context) {
        super(context);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry
    @JacocoForceIgnore
    public String getEntryName() {
        return CaptureModuleEntry.class.getName();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public C3077a getModeItem() {
        com.android.camera.data.data.d dVarCreateComponentDataItem = createComponentDataItem(new int[]{R.drawable.ic_mode_capture_cv, -1, -1, -1}, R.string.fy_);
        C3077a.C0368a c0368a = new C3077a.C0368a();
        c0368a.f27051a = dVarCreateComponentDataItem;
        return c0368a.a();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public c1.l getModeUI() {
        return C3290b.Y() ? new B(this.mContext) : C3290b.Z() ? new C(this.mContext) : new C1477a(this.mContext);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public J getModule() {
        return new CaptureModule();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public c1.m getModuleDevice() {
        return new e();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, c1.k
    public int getModuleId() {
        return 163;
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public int[] getSupportIntentType() {
        return new int[]{0, 3, 1, 9, 5, 7, 8};
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public boolean support() {
        return true;
    }
}
