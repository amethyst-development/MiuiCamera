package com.android.camera;

import Xb.C1116f;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.android.camera.fragment.Fragment3DEffectComparision;
import com.google.android.material.internal.ViewUtils;

/* JADX INFO: loaded from: classes.dex */
public class EffectComparison3dDActivity extends AppCompatActivity {
    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.e6p);
        getWindow().getDecorView().setSystemUiVisibility(ViewUtils.EDGE_TO_EDGE_FLAGS);
        if (C1116f.n(getIntent())) {
            setShowWhenLocked(true);
        }
        getSupportFragmentManager().beginTransaction().replace(R.id.e8x, new Fragment3DEffectComparision()).commit();
    }
}
