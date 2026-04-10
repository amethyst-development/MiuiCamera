package com.android.camera;

import A.C0560f3;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.ActivityCompat;
import com.android.camera.log.Log;
import miuix.appcompat.app.AppCompatActivity;

/* JADX INFO: loaded from: classes.dex */
public class AssistantCamera extends AppCompatActivity implements ActivityCompat.OnRequestPermissionsResultCallback {
    @Override // miuix.appcompat.app.AppCompatActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Log.d("AssistantCamera", "onCreate E", new Object[0]);
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent.hasExtra("com.android.camera.FROM_VOICE_ROOT")) {
            intent.removeExtra("com.android.camera.FROM_VOICE_ROOT");
        }
        Log.d("AssistantCamera", "onCreate isVoiceRoot E", new Object[0]);
        boolean zIsVoiceInteractionRoot = isVoiceInteractionRoot();
        Log.d("AssistantCamera", "onCreate isVoiceRoot X", new Object[0]);
        if (zIsVoiceInteractionRoot) {
            intent.putExtra("com.android.camera.FROM_VOICE_ROOT", true);
        }
        int iHashCode = intent.hashCode();
        intent.putExtra("com.android.camera.ASSISTANT_HASH", iHashCode);
        C0560f3.a.f301a.f300a = iHashCode;
        Log.d("AssistantCamera", "onCreate startCamera E", new Object[0]);
        Intent intent2 = getIntent();
        intent2.setClass(this, Camera.class);
        startActivity(intent2);
        overridePendingTransition(0, 0);
        Log.d("AssistantCamera", "onCreate startCamera X", new Object[0]);
        finish();
        Log.d("AssistantCamera", "onCreate X", new Object[0]);
    }
}
