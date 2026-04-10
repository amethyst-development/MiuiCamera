package com.android.camera.fragment.aiwatermark;

import H.a;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentASDWatermark extends FragmentBaseWatermark {
    @Override // com.android.camera.fragment.aiwatermark.FragmentBaseWatermark
    public final ArrayList Cf() {
        if (this.b == null) {
            this.b = new a();
        }
        return this.b.b();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentASDWatermark";
    }
}
