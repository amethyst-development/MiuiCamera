package com.android.camera.fragment.dialog;

import A.P;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: loaded from: classes2.dex */
public class VideoBeautyGuideNewbieDialogFragment extends AiSceneNewbieDialogFragment implements View.OnClickListener {
    @Override // androidx.fragment.app.DialogFragment
    @JacocoForceIgnore
    public final void dismiss() {
        super.dismiss();
        P.i("pref_camera_first_video_beauty_use_hint_shown_key", false);
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment
    public final int getBgColor() {
        return Color.argb(166, 0, 0, 0);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        super.dismiss();
        onBackEvent(5);
    }

    @Override // com.android.camera.fragment.dialog.AiSceneNewbieDialogFragment, androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = LayoutInflater.from(getActivity()).inflate(R.layout.ead, viewGroup, false);
        viewInflate.findViewById(R.id.btn_cancel).setOnClickListener(this);
        ((TextView) viewInflate.findViewById(R.id.video_beauty_hint_original)).setText(R.string.fgh);
        ((TextView) viewInflate.findViewById(R.id.video_beauty_hint_processed)).setText(R.string.g6c);
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        P.i("pref_camera_first_video_beauty_use_hint_shown_key", false);
    }
}
