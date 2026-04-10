package com.android.camera2.compat.theme.custom.mm.top;

import A.C0644w3;
import android.app.Activity;
import android.view.View;
import com.android.camera.log.Log;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public class TopBarLayoutCompat {
    private static final String TAG = "TopBarLayoutCompat";
    private ITopBarLayoutManager mTopBarLayoutManager = new TopBarLayoutManager();

    private int getTopBarLayoutMode(int i10) {
        int i11 = C3290b.P() ? 2 : C3290b.N() ? 3 : (i10 == 164 && C3290b.c()) ? C3294f.f28108n ? 5 : 9 : (C3290b.c() && C3290b.U()) ? 7 : (C3290b.e() && C3290b.U()) ? 6 : (C3290b.T() || C3290b.X()) ? 8 : C3290b.Q() ? 4 : C3290b.Y() ? 16 : 1;
        Log.d(TAG, C0644w3.i("getTopBarLayoutMode layoutMode: ", i11), new Object[0]);
        return i11;
    }

    public void initView(Activity activity, View view) {
        this.mTopBarLayoutManager.initView(activity, view);
    }

    public void updateLayout(int i10) {
        this.mTopBarLayoutManager.updateLayout(getTopBarLayoutMode(i10));
    }
}
