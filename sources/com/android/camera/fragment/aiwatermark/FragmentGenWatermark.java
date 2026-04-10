package com.android.camera.fragment.aiwatermark;

import H.g;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentGenWatermark extends FragmentBaseWatermark {
    @Override // com.android.camera.fragment.aiwatermark.FragmentBaseWatermark
    public final ArrayList Cf() {
        if (this.b == null) {
            this.b = new g();
        }
        return this.b.b();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentGenWatermark";
    }
}
