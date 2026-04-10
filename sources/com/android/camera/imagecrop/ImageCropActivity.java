package com.android.camera.imagecrop;

import M9.b;
import Xb.C1116f;
import Xb.u;
import android.os.Bundle;
import f3.C2331d;
import f3.C2332e;
import miuix.appcompat.app.AppCompatActivity;

/* JADX INFO: loaded from: classes2.dex */
public class ImageCropActivity extends AppCompatActivity {
    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C2332e.activity_image_crop);
        if (!b.a(this)) {
            finish();
            return;
        }
        if (C1116f.n(getIntent())) {
            setShowWhenLocked(true);
        }
        FragmentCropCircle fragmentCropCircle = new FragmentCropCircle();
        u.b(getSupportFragmentManager(), C2331d.crop_layout_root, fragmentCropCircle, fragmentCropCircle.getFragmentTag());
    }
}
