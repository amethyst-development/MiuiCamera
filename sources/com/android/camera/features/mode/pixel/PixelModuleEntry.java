package com.android.camera.features.mode.pixel;

import E1.c;
import O9.f;
import Z.a;
import android.content.Context;
import android.text.TextUtils;
import b0.C1293d0;
import c1.l;
import c1.m;
import com.android.camera.R;
import com.android.camera.data.data.d;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.J;
import com.android.camera.module.entry.BaseModuleEntry;
import o2.C3077a;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class PixelModuleEntry extends BaseModuleEntry {
    public PixelModuleEntry(Context context) {
        super(context);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry
    @JacocoForceIgnore
    public String getEntryName() {
        return PixelModuleEntry.class.getName();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public C3077a getModeItem() {
        int[] iArr = {R.drawable.ic_mode_pixel, R.drawable.mode_icon_piexl_mm, R.drawable.mode_icon_piexl_kino, R.drawable.mode_icon_piexl_coast};
        ((C1293d0) a.a().v(C1293d0.class)).getClass();
        d dVarCreateComponentDataItem = createComponentDataItem(iArr, f.module_name_pixel);
        C3077a.C0368a c0368a = new C3077a.C0368a();
        c0368a.f27051a = dVarCreateComponentDataItem;
        return c0368a.a();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public l getModeUI() {
        return new E1.a(this.mContext);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public J getModule() {
        return new PixelModule();
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    public m getModuleDevice() {
        return new c(0);
    }

    @Override // com.android.camera.module.entry.BaseModuleEntry, c1.k
    public int getModuleId() {
        return 175;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0024  */
    @Override // com.android.camera.module.entry.BaseModuleEntry, com.android.camera.module.entry.a
    @JacocoForceIgnore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean support() {
        int i10;
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        String strW0 = c3593b.e.w0();
        if (!TextUtils.isEmpty(strW0)) {
            char cCharAt = strW0.charAt(0);
            i10 = Character.isDigit(cCharAt) ? Integer.parseInt(String.valueOf(cCharAt)) : -1;
        }
        if (i10 <= 0) {
            return false;
        }
        c3593b.z();
        return true;
    }
}
