package miuix.preference;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import miuix.appcompat.app.AlertDialog;
import vi.C3561a;
import vi.InterfaceC3564d;
import vi.h;

/* JADX INFO: loaded from: classes6.dex */
public class ListPreferenceDialogFragmentCompat extends androidx.preference.ListPreferenceDialogFragmentCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f26278a = new h(new a(), this);

    public class a implements InterfaceC3564d {
        public a() {
        }

        @Override // vi.InterfaceC3564d
        public final View a(Context context) {
            return ListPreferenceDialogFragmentCompat.this.onCreateDialogView(context);
        }

        @Override // vi.InterfaceC3564d
        public final void b(View view) {
            ListPreferenceDialogFragmentCompat.this.onBindDialogView(view);
        }

        @Override // vi.InterfaceC3564d
        public final void c(AlertDialog.a aVar) {
            ListPreferenceDialogFragmentCompat.this.Ma(aVar);
        }

        @Override // vi.InterfaceC3564d
        public final boolean d() {
            return false;
        }
    }

    public final void Ma(AlertDialog.a aVar) {
        super.onPrepareDialogBuilder(new C3561a(getContext(), aVar));
    }

    @Override // androidx.preference.ListPreferenceDialogFragmentCompat, androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Log.d("ListPreferenceDialogFragmentCompat", "onCreate");
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment
    @NonNull
    public final Dialog onCreateDialog(Bundle bundle) {
        AlertDialog alertDialogA = this.f26278a.a();
        Log.d("ListPreferenceDialogFragmentCompat", "onCreateDialog");
        return alertDialogA;
    }

    @Override // androidx.preference.ListPreferenceDialogFragmentCompat, androidx.preference.PreferenceDialogFragmentCompat
    public final void onPrepareDialogBuilder(AlertDialog.Builder builder) {
        throw new UnsupportedOperationException("using miuix builder instead");
    }
}
