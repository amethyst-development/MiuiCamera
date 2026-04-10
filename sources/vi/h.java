package vi;

import android.content.Context;
import android.util.Log;
import android.view.View;
import androidx.preference.DialogPreference;
import androidx.preference.PreferenceDialogFragmentCompat;
import miuix.appcompat.app.AlertDialog;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC3564d f29630a;
    public final PreferenceDialogFragmentCompat b;

    public h(InterfaceC3564d interfaceC3564d, PreferenceDialogFragmentCompat preferenceDialogFragmentCompat) {
        this.f29630a = interfaceC3564d;
        this.b = preferenceDialogFragmentCompat;
    }

    public final AlertDialog a() {
        PreferenceDialogFragmentCompat preferenceDialogFragmentCompat = this.b;
        Context context = preferenceDialogFragmentCompat.getContext();
        DialogPreference preference = preferenceDialogFragmentCompat.getPreference();
        AlertDialog.a aVar = new AlertDialog.a(context);
        InterfaceC3564d interfaceC3564d = this.f29630a;
        if (preference == null) {
            Log.w("PreferenceDialogFragmentCompatDelegate", "Associated preference is null. Cannot create a valid dialog.");
        } else {
            C3561a c3561a = new C3561a(context, aVar);
            c3561a.setTitle(preference.getDialogTitle());
            c3561a.setIcon(preference.getDialogIcon());
            c3561a.setPositiveButton(preference.getPositiveButtonText(), preferenceDialogFragmentCompat);
            c3561a.setNegativeButton(preference.getNegativeButtonText(), preferenceDialogFragmentCompat);
            View viewA = interfaceC3564d.a(context);
            if (viewA != null) {
                interfaceC3564d.b(viewA);
                c3561a.setView(viewA);
            } else {
                c3561a.setMessage(preference.getDialogMessage());
            }
            interfaceC3564d.c(aVar);
        }
        AlertDialog alertDialogA = aVar.a();
        if (interfaceC3564d.d()) {
            alertDialogA.getWindow().setSoftInputMode(5);
        }
        return alertDialogA;
    }
}
