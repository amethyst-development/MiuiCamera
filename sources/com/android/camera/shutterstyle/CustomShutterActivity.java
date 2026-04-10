package com.android.camera.shutterstyle;

import Xb.C1116f;
import Xb.u;
import android.os.Bundle;
import com.android.camera.R;
import miuix.appcompat.app.ActionBar;
import miuix.appcompat.app.AppCompatActivity;
import miuix.appcompat.app.x;
import r5.c;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class CustomShutterActivity extends AppCompatActivity {
    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.e6o);
        if (c.f(this)) {
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.G()) {
                C3290b.I(this);
            }
            if (C1116f.n(getIntent())) {
                setShowWhenLocked(true);
            }
            ActionBar actionBar = this.b.getActionBar();
            if (actionBar != null) {
                actionBar.setTitle(R.string.gg1);
            }
            ShutterStyleFragment shutterStyleFragment = new ShutterStyleFragment();
            u.b(getSupportFragmentManager(), R.id.custom_shutter_layout, shutterStyleFragment, shutterStyleFragment.getFragmentTag());
            x.a(this);
        }
    }
}
