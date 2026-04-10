package com.android.camera.fragment.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import com.android.camera.R;
import miuix.appcompat.app.AlertDialog;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class RemoteOnlineTipsDialogFragment extends DialogFragment {

    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            RemoteOnlineTipsDialogFragment.this.dismiss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    @NonNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        AlertDialog.a aVar = new AlertDialog.a(requireActivity());
        aVar.H(R.string.gl0);
        aVar.n(C3594c.f29867m ? R.string.g27 : R.string.g28);
        aVar.B(R.string.ffs, new a());
        aVar.d(true);
        return aVar.a();
    }
}
