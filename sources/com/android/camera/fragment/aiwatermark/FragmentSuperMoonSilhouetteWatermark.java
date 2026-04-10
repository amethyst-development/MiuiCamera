package com.android.camera.fragment.aiwatermark;

import H.j;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentSuperMoonSilhouetteWatermark extends FragmentBaseWatermark {
    public FragmentSuperMoonSilhouetteWatermark() {
        this.f13508j = true;
    }

    @Override // com.android.camera.fragment.aiwatermark.FragmentBaseWatermark
    public final ArrayList Cf() {
        if (this.b == null) {
            this.b = new j();
        }
        return this.b.b();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentSuperMoonSilhouetteWatermark";
    }
}
