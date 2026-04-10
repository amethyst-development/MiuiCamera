package com.android.camera2.compat.theme.custom.mm.top.extratopbar;

import android.content.Context;
import android.graphics.Rect;
import com.android.camera.R;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public class PadUIConfig implements IExtraTopBarUIConfig {
    @Override // com.android.camera2.compat.theme.custom.mm.top.extratopbar.IExtraTopBarUIConfig
    public Rect getExtraTopBarItemOffsets(Context context) {
        return new Rect(0, 0, ((context.getResources().getDimensionPixelSize(R.dimen.e16) - context.getResources().getDimensionPixelSize(R.dimen.dn9)) / 2) + ((context.getResources().getDimensionPixelSize(R.dimen.cco) - context.getResources().getDimensionPixelSize(R.dimen.dn9)) - (((C3294f.f28101g - C3290b.F(context)) / 2) - (r5.c.i() + (C3294f.f28108n ? C3290b.p(4).left : C3290b.p(0).left)))), 0);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.extratopbar.IExtraTopBarUIConfig
    public int getStartSnapCount() {
        return 2;
    }
}
