package com.android.camera.module.entry;

import P9.B;
import android.app.Activity;
import android.content.Context;
import c1.l;
import c1.m;
import com.android.camera.data.data.d;
import com.android.camera.module.J;
import o2.C3077a;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseModuleEntry implements a {
    protected Context mContext;

    public BaseModuleEntry(Context context) {
        if (this.mContext instanceof Activity) {
            this.mContext = context.getApplicationContext();
        } else {
            this.mContext = context;
        }
    }

    public final d createComponentDataItem(int[] iArr, int i10) {
        String strG;
        int i11;
        if (iArr.length != 4) {
            throw new IllegalArgumentException("invalid resource array.");
        }
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        if (C3593b.i1()) {
            strG = "coast";
        } else {
            c3593b.e.getClass();
            strG = B.g(-1898253120, "\uf4a4\uf4a5\uf4a6\uf4a1\uf4b5\uf4ac\uf4b4");
        }
        strG.getClass();
        switch (strG) {
            case "kino":
                i11 = iArr[2];
                break;
            case "coast":
                i11 = iArr[3];
                break;
            case "default":
                i11 = iArr[1];
                break;
            default:
                i11 = -1;
                break;
        }
        String strValueOf = String.valueOf(getModuleId());
        d dVar = new d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = strValueOf;
        dVar.f12793c = iArr[0];
        dVar.d = i11;
        dVar.f12799k = i10;
        return dVar;
    }

    public abstract /* synthetic */ String getEntryName();

    @Override // com.android.camera.module.entry.a
    public C3077a getModeItem() {
        return null;
    }

    @Override // com.android.camera.module.entry.a
    public abstract /* synthetic */ l getModeUI();

    @Override // com.android.camera.module.entry.a
    public abstract /* synthetic */ J getModule();

    @Override // com.android.camera.module.entry.a
    public /* bridge */ /* synthetic */ m getModuleDevice() {
        return null;
    }

    @Override // c1.k
    public abstract /* synthetic */ int getModuleId();

    @Override // com.android.camera.module.entry.a
    public int[] getSupportIntentType() {
        return new int[]{0, 7};
    }

    @Override // com.android.camera.module.entry.a
    public abstract /* synthetic */ boolean support();
}
