package com.android.camera.fragment.dialog;

import A.P;
import Dh.d;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: loaded from: classes2.dex */
public class CloseFocusNewbieDialogFragment extends AiSceneNewbieDialogFragment {
    @Override // androidx.fragment.app.DialogFragment
    @JacocoForceIgnore
    public final void dismiss() {
        super.dismiss();
        P.i("pref_camera_first_close_focus_shown_key", false);
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment
    public final int getBgColor() {
        return Color.argb(166, 0, 0, 0);
    }

    @Override // com.android.camera.fragment.dialog.AiSceneNewbieDialogFragment, androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.ea1, viewGroup, false);
        viewInflate.findViewById(R.id.btn_cancel).setOnClickListener(new d(this, 4));
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        P.i("pref_camera_first_close_focus_shown_key", false);
    }
}
