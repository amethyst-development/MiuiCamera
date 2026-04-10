package com.android.camera.fragment.music;

import Xb.C1116f;
import Xb.u;
import Z.a;
import android.os.Bundle;
import com.android.camera.R;
import miuix.appcompat.app.ActionBar;
import miuix.appcompat.app.AppCompatActivity;
import miuix.appcompat.app.x;
import r5.c;
import s0.C3290b;
import s2.e;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class LiveMusicActivity extends AppCompatActivity {
    public int e;

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.e6s);
        if (c.f(this)) {
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.G()) {
                C3290b.I(this);
            }
            this.e = getVolumeControlStream();
            setVolumeControlStream(3);
            if (C1116f.n(getIntent())) {
                setShowWhenLocked(true);
            }
            ActionBar actionBar = this.b.getActionBar();
            if (actionBar != null) {
                actionBar.setTitle(R.string.fpu);
                String string = getString(R.string.fqa);
                FragmentLiveMusicLocal fragmentLiveMusicLocal = new FragmentLiveMusicLocal();
                fragmentLiveMusicLocal.f14494s = string;
                u.b(getSupportFragmentManager(), R.id.layout_root, fragmentLiveMusicLocal, FragmentLiveMusicLocal.class.getName());
                actionBar.a(new e(fragmentLiveMusicLocal));
            }
            x.a(this);
        }
    }

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        setVolumeControlStream(this.e);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        a.f().V();
    }
}
