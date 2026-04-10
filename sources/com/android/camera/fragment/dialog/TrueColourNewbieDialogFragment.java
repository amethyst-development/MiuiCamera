package com.android.camera.fragment.dialog;

import A.C0617r1;
import A.H0;
import A.P;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.log.LogU;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public class TrueColourNewbieDialogFragment extends BaseDialogFragment implements View.OnClickListener {
    @Override // androidx.fragment.app.DialogFragment
    public final void dismiss() {
        super.dismiss();
        P.i("pref_camera_first_true_colour_use_hint_shown_key", false);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        super.dismiss();
        LogU.i("TrueColourNewbieDialogFragment", "onClick: ");
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.eab, viewGroup, false);
        Optional.of(viewInflate.findViewById(R.id.btn_goto_setting)).ifPresent(new H0(this, 10));
        viewInflate.findViewById(R.id.btn_cancel).setOnClickListener(new J2.a(this, 1));
        Optional.ofNullable(getDialog()).ifPresent(new C0617r1(27));
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        P.i("pref_camera_first_true_colour_use_hint_shown_key", false);
    }
}
