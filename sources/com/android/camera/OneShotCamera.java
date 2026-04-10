package com.android.camera;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes.dex */
public class OneShotCamera extends Camera {
    @Override // com.android.camera.Camera, com.android.camera.base.activity.BaseActivity
    @NonNull
    public final String Li() {
        return "OneShotCamera";
    }

    @Override // com.android.camera.Camera, com.android.camera.ActivityBase
    public final void Pi(Bundle bundle) {
        Log.d("OneShotCamera", "createActivity", new Object[0]);
        super.Pi(bundle);
    }

    @Override // com.android.camera.Camera, com.android.camera.ActivityBase
    public final void Ri() {
        Log.d("OneShotCamera", "destroyActivity", new Object[0]);
        super.Ri();
    }

    @Override // com.android.camera.Camera, com.android.camera.ActivityBase
    public final void gj() {
        Log.d("OneShotCamera", "pauseActivity", new Object[0]);
        super.gj();
    }

    @Override // com.android.camera.Camera, com.android.camera.ActivityBase
    public final void lj() {
        Log.d("OneShotCamera", "resumeActivity", new Object[0]);
        super.lj();
    }

    @Override // com.android.camera.Camera, com.android.camera.ActivityBase
    public final void pj() {
        Log.d("OneShotCamera", "startActivity", new Object[0]);
        super.pj();
    }

    @Override // com.android.camera.Camera, com.android.camera.ActivityBase
    public final void rj() {
        Log.d("OneShotCamera", "stopActivity", new Object[0]);
        super.rj();
    }
}
