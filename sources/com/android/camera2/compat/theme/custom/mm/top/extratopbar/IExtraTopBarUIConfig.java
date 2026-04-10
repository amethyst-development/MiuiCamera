package com.android.camera2.compat.theme.custom.mm.top.extratopbar;

import android.content.Context;
import android.graphics.Rect;
import com.android.camera.R;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public interface IExtraTopBarUIConfig {
    default int getEndSnapCount() {
        return 2;
    }

    default Rect getExtraTopBarItemOffsets(Context context) {
        return new Rect(0, (C3290b.E() - context.getResources().getDimensionPixelSize(R.dimen.dn9)) / 2, 0, 0);
    }

    default int getStartSnapCount() {
        return 1;
    }
}
