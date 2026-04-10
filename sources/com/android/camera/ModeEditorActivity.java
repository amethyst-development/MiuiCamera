package com.android.camera;

import Xb.C1116f;
import android.annotation.SuppressLint;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.android.camera.fragment.mode.FragmentMoreModeBase;
import com.android.camera.fragment.mode.more.FragmentMoreModeTab;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.LogU;
import miuix.appcompat.app.x;
import r5.c;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public class ModeEditorActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FragmentMoreModeBase f12148a;
    public boolean b = false;

    @Override // androidx.view.ComponentActivity, android.app.Activity
    @JacocoForceIgnore
    @SuppressLint({"MissingSuperCall"})
    public final void onBackPressed() {
        if (this.f12148a.onBackEvent(1)) {
            return;
        }
        LogU.i("ModeEditor", "onBackPressed");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(@NonNull Configuration configuration) {
        C3290b.I(this);
        super.onConfigurationChanged(configuration);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        getWindow().getDecorView().setSystemUiVisibility(1280);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.T()) {
            C3290b.I(this);
        }
        if (c.f(this)) {
            boolean zN = C1116f.n(getIntent());
            this.b = zN;
            if (zN) {
                setShowWhenLocked(true);
            }
            setContentView(R.layout.e6u);
            FragmentMoreModeBase fragmentMoreModeBase = (FragmentMoreModeBase) Fragment.instantiate(this, FragmentMoreModeTab.class.getName());
            this.f12148a = fragmentMoreModeBase;
            fragmentMoreModeBase.f14390n = true;
            int intExtra = getIntent().getIntExtra("from_where", 0);
            this.f12148a.f14391o = intExtra == 0;
            getSupportFragmentManager().beginTransaction().add(R.id.mode_edit_root, this.f12148a).commit();
            x.a(this);
            getWindow().setNavigationBarColor(0);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (!this.b || isFinishing()) {
            return;
        }
        finish();
    }
}
