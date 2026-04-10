package com.android.camera.fragment.dialog;

import A.C0591m;
import A.P;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.log.LogU;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public class TrackFocusGuideNewbieDialogFragment extends BaseDialogFragment implements View.OnClickListener {
    @Override // androidx.fragment.app.DialogFragment
    public final void dismiss() {
        super.dismiss();
        P.i("pref_camera_first_track_focus_use_hint_shown_key", false);
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment
    public final int getBgColor() {
        return Color.argb(166, 0, 0, 0);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        super.dismiss();
        LogU.i("TrackFocusGuideNewbieDialogFragment", "onClick: ");
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.eaa, viewGroup, false);
        Optional.of(viewInflate.findViewById(R.id.btn_goto_setting)).ifPresent(new C0591m(this, 9));
        viewInflate.findViewById(R.id.btn_cancel).setOnClickListener(new L2.a(this, 1));
        Optional.ofNullable(getDialog()).ifPresent(new Vc.a(2));
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        P.i("pref_camera_first_track_focus_use_hint_shown_key", false);
    }
}
