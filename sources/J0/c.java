package J0;

import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import com.android.camera.dualvideo.remote.setupwizard.SetupWizardFragment;
import com.android.camera.jacoco.JacocoForceIgnore;
import miuix.appcompat.app.AlertDialog;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements I0.a, I0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @StringRes
    public final int f3858a;
    public final SetupWizardFragment b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f3859c;

    public c(SetupWizardFragment setupWizardFragment, View view) {
        this.b = setupWizardFragment;
        this.f3859c = view;
        this.f3858a = setupWizardFragment.b;
    }

    public final Button a(int i10) {
        return ((AlertDialog) this.b.getDialog()).getButton(i10);
    }

    public abstract void b();

    public abstract void c();

    @JacocoForceIgnore
    public void d(@NonNull int i10) {
    }

    public final void e(@StringRes int i10) {
        ((AlertDialog) this.b.getDialog()).setTitle(i10);
    }

    public final void f(int i10) {
        this.f3859c.setVisibility(i10);
    }

    public abstract void g();

    @Override // I0.a
    @JacocoForceIgnore
    public void onAvailabilityStateChanged(@NonNull I0.c cVar) {
    }

    @Override // I0.b
    @JacocoForceIgnore
    public void onConnectivityStateChanged(@NonNull I0.c cVar) {
    }
}
