package com.android.camera.fragment.settings;

import Xb.C1116f;

/* JADX INFO: loaded from: classes2.dex */
public class CustomizationExtraActivity extends PreferenceExtraActivity {
    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (!C1116f.n(getIntent()) || isFinishing()) {
            return;
        }
        finish();
    }
}
