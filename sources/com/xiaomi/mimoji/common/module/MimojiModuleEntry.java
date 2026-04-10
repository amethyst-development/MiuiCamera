package com.xiaomi.mimoji.common.module;

import android.content.Context;
import androidx.annotation.Keep;
import c1.l;
import c1.m;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.J;
import com.android.camera.module.entry.BaseModuleEntry;
import o2.C3077a;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class MimojiModuleEntry extends BaseModuleEntry {
    public MimojiModuleEntry(Context context) {
        super(context);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry
    @JacocoForceIgnore
    public String getEntryName() {
        return MimojiModuleEntry.class.getName();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public C3077a getModeItem() {
        com.android.camera.data.data.d dVarCreateComponentDataItem = createComponentDataItem(new int[]{R.drawable.ic_mode_mimoji_cv, R.drawable.mode_icon_mimoji_mm, R.drawable.mode_icon_mimoji_kino, R.drawable.mode_icon_mimoji_coast}, R.string.fyg);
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
        return new MimojiModule();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public m getModuleDevice() {
        return new c();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, c1.k
    public int getModuleId() {
        return 184;
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public boolean support() {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.E0();
    }
}
