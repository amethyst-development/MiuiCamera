package miuix.preference;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import miuix.appcompat.app.AlertDialog;
import vi.C3561a;
import vi.InterfaceC3564d;
import vi.h;

/* JADX INFO: loaded from: classes6.dex */
public class MultiSelectListPreferenceDialogFragmentCompat extends androidx.preference.MultiSelectListPreferenceDialogFragmentCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f26291a = new h(new a(), this);

    public class a implements InterfaceC3564d {
        public a() {
        }

        @Override // vi.InterfaceC3564d
        public final View a(Context context) {
            return MultiSelectListPreferenceDialogFragmentCompat.this.onCreateDialogView(context);
        }

        @Override // vi.InterfaceC3564d
        public final void b(View view) {
            MultiSelectListPreferenceDialogFragmentCompat.this.onBindDialogView(view);
        }

        @Override // vi.InterfaceC3564d
        public final void c(AlertDialog.a aVar) {
            MultiSelectListPreferenceDialogFragmentCompat.this.Ma(aVar);
        }

        @Override // vi.InterfaceC3564d
        public final boolean d() {
            return false;
        }
    }

    public final void Ma(AlertDialog.a aVar) {
        super.onPrepareDialogBuilder(new C3561a(getContext(), aVar));
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment
    @NonNull
    public final Dialog onCreateDialog(Bundle bundle) {
        return this.f26291a.a();
    }

    @Override // androidx.preference.MultiSelectListPreferenceDialogFragmentCompat, androidx.preference.PreferenceDialogFragmentCompat
    public final void onPrepareDialogBuilder(AlertDialog.Builder builder) {
        throw new UnsupportedOperationException("using miuix builder instead");
    }
}
