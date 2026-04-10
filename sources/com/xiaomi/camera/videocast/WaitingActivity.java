package com.xiaomi.camera.videocast;

import Xb.p;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import dc.c;
import j6.C2796a;
import miuix.appcompat.app.AppCompatActivity;
import miuix.appcompat.app.ProgressDialog;

/* JADX INFO: loaded from: classes5.dex */
public class WaitingActivity extends AppCompatActivity {
    public ProgressDialog e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f18615f;

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        @JacocoForceIgnore
        public final void onReceive(Context context, Intent intent) {
            if ("com.xiaomi.camera.videocast.action.DISMISS_ACTIVITIES".equals(intent == null ? null : intent.getAction())) {
                WaitingActivity waitingActivity = WaitingActivity.this;
                ProgressDialog progressDialog = waitingActivity.e;
                if (progressDialog != null) {
                    progressDialog.dismiss();
                }
                if (waitingActivity.isFinishing()) {
                    return;
                }
                waitingActivity.finish();
            }
        }
    }

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ProgressDialog progressDialog = this.e;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.e = null;
        }
        ProgressDialog progressDialogA = p.a(this, 0, true, getString(R.string.gul));
        this.e = progressDialogA;
        progressDialogA.setOnCancelListener(new c(this));
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        Bundle bundle = new Bundle();
        String str = VideoCastService.f18592l;
        Intent intent = new Intent(this, (Class<?>) VideoCastService.class);
        intent.setAction("com.xiaomi.camera.videocast.action.FORCE_DISCONNECT");
        intent.putExtra("args", bundle);
        startForegroundService(intent);
        a aVar = this.f18615f;
        if (aVar != null) {
            unregisterReceiver(aVar);
            this.f18615f = null;
        }
        ProgressDialog progressDialog = this.e;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        if (isFinishing()) {
            return;
        }
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (this.f18615f == null) {
            this.f18615f = new a();
            registerReceiver(this.f18615f, new IntentFilter("com.xiaomi.camera.videocast.action.DISMISS_ACTIVITIES"), C2796a.d());
        }
    }
}
