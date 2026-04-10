package com.android.camera.fragment.aiwatermark;

import H.e;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentCityWatermark extends FragmentBaseWatermark {
    @Override // com.android.camera.fragment.aiwatermark.FragmentBaseWatermark
    public final ArrayList Cf() {
        if (this.b == null) {
            this.b = new e();
        }
        return this.b.b();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentCityWatermark";
    }
}
