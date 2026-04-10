package com.android.camera.features.mode.video;

import P1.a;
import P1.b;
import P1.e;
import android.content.Context;
import c1.l;
import c1.m;
import com.android.camera.R;
import com.android.camera.data.data.d;
import com.android.camera.data.data.v;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.J;
import com.android.camera.module.VideoModule;
import com.android.camera.module.entry.BaseModuleEntry;
import com.android.camera.module.video.SuperNightVideoModule;
import com.android.camera.module.video.VideoCastModule;
import o2.C3077a;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class VideoModuleEntry extends BaseModuleEntry {
    public VideoModuleEntry(Context context) {
        super(context);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry
    @JacocoForceIgnore
    public String getEntryName() {
        return VideoModuleEntry.class.getName();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public C3077a getModeItem() {
        d dVarCreateComponentDataItem = createComponentDataItem(new int[]{R.drawable.ic_mode_video_cv, -1, -1, -1}, R.string.fys);
        C3077a.C0368a c0368a = new C3077a.C0368a();
        c0368a.f27051a = dVarCreateComponentDataItem;
        return c0368a.a();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public l getModeUI() {
        return C3290b.Y() ? new a(this.mContext) : C3290b.Z() ? new b(this.mContext) : new P1.d(this.mContext);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public J getModule() {
        return Z.a.f().T() ? new VideoCastModule() : v.T() ? new SuperNightVideoModule() : new VideoModule();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public m getModuleDevice() {
        return new e();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, c1.k
    public int getModuleId() {
        return 162;
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public int[] getSupportIntentType() {
        return new int[]{0, 2, 7, 8};
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public boolean support() {
        return true;
    }
}
