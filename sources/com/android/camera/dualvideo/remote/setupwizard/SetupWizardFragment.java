package com.android.camera.dualvideo.remote.setupwizard;

import I0.a;
import I0.b;
import J0.c;
import android.app.Dialog;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.fragment.app.DialogFragment;
import com.android.camera.R;
import miuix.appcompat.app.AlertDialog;
import tb.C3377a;

/* JADX INFO: loaded from: classes.dex */
public class SetupWizardFragment extends DialogFragment implements a, b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f12913g = C3377a.a("SetupWizardFragment");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public J0.a f12914a;

    @StringRes
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f12915c;
    public K0.a d;
    public K0.c e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public K0.b f12916f;

    @Override // I0.a
    public final void onAvailabilityStateChanged(@NonNull I0.c cVar) {
        Log.println(3, f12913g, "onAvailabilityStateChanged");
        this.f12914a.f3854a.runOnUiThread(new J0.b(0, this, cVar));
    }

    @Override // I0.b
    public final void onConnectivityStateChanged(@NonNull I0.c cVar) {
        Log.println(3, f12913g, "onConnectivityStateChanged");
        this.f12914a.f3854a.runOnUiThread(new Dd.c(1, this, cVar));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Log.println(3, f12913g, "onCreate");
    }

    @Override // androidx.fragment.app.DialogFragment
    @NonNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        Log.println(3, f12913g, "onCreateDialog");
        AlertDialog.a aVar = new AlertDialog.a(this.f12914a.f3854a);
        aVar.H(this.b);
        aVar.s(R.string.ffo, null);
        aVar.B(R.string.ffp, null);
        View viewInflate = getLayoutInflater().inflate(R.layout.em_, (ViewGroup) null, false);
        aVar.K(viewInflate);
        K0.a aVar2 = new K0.a(this, viewInflate.findViewById(R.id.screen_home));
        this.d = aVar2;
        aVar2.f(8);
        K0.c cVar = new K0.c(this, viewInflate.findViewById(R.id.screen_scan));
        this.e = cVar;
        cVar.f(8);
        K0.b bVar = new K0.b(this, viewInflate.findViewById(R.id.screen_list));
        this.f12916f = bVar;
        bVar.f(8);
        AlertDialog alertDialogA = aVar.a();
        setCancelable(false);
        alertDialogA.setCanceledOnTouchOutside(false);
        return alertDialogA;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        Log.println(3, f12913g, "onPause");
        c cVar = this.f12915c;
        if (cVar != null) {
            cVar.b();
            this.f12915c = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        Log.println(3, f12913g, "onResume");
        K0.a aVar = this.d;
        this.f12915c = aVar;
        aVar.f(0);
        this.f12915c.g();
        this.f12915c.c();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        Log.println(3, f12913g, "onStart");
    }
}
