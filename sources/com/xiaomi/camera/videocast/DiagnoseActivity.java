package com.xiaomi.camera.videocast;

import A.U3;
import Xb.p;
import android.os.Bundle;
import com.android.camera.R;
import com.xiaomi.microfilm.vlog.vv.s;
import miuix.appcompat.app.AlertDialog;
import miuix.appcompat.app.AppCompatActivity;
import w7.C3594c;

/* JADX INFO: loaded from: classes5.dex */
public class DiagnoseActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f18591f = 0;
    public AlertDialog e;

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setShowWhenLocked(true);
        AlertDialog alertDialog = this.e;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.e = null;
        }
        this.e = p.c(this, getString(R.string.gus), getString(C3594c.f29867m ? R.string.g27 : R.string.g28), getString(R.string.ffs), new s(this, 2), null, null, null, null, null, false, new U3(this, 17));
    }
}
