package com.android.camera.fragment.settings;

/* JADX INFO: loaded from: classes2.dex */
public class PreferenceExtraActivity extends BasePreferenceActivity {
    @Override // com.android.camera.fragment.settings.BasePreferenceActivity
    public final String Ji() {
        return getIntent().getStringExtra("target_tag");
    }
}
