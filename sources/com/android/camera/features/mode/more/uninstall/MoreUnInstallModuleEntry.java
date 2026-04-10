package com.android.camera.features.mode.more.uninstall;

import android.content.Context;
import c1.l;
import c1.m;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.FakerModule;
import com.android.camera.module.J;
import com.android.camera.module.entry.BaseModuleEntry;
import y1.C3653a;
import y1.C3654b;

/* JADX INFO: loaded from: classes2.dex */
public class MoreUnInstallModuleEntry extends BaseModuleEntry {
    public MoreUnInstallModuleEntry(Context context) {
        super(context);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry
    @JacocoForceIgnore
    public String getEntryName() {
        return MoreUnInstallModuleEntry.class.getName();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public l getModeUI() {
        return new C3653a(this.mContext);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public J getModule() {
        return new FakerModule();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public m getModuleDevice() {
        return new C3654b();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, c1.k
    public int getModuleId() {
        return FragmentTopAlert.FRAGMENT_INFO;
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public boolean support() {
        return true;
    }
}
