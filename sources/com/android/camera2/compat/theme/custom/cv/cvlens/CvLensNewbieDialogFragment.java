package com.android.camera2.compat.theme.custom.cv.cvlens;

import A.P;
import X.c;
import Z.a;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.data.data.d;
import com.android.camera.fragment.dialog.AiSceneNewbieDialogFragment;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.xiaomi.onetrack.util.ab;
import f0.C2321x;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
@JacocoIgnore(ignore = false, key = "!isSupportCvLens3", type = 0)
public class CvLensNewbieDialogFragment extends AiSceneNewbieDialogFragment implements View.OnClickListener {
    public static final String TAG = "CvLensNewbieDialogFragment";

    private void hideLayout(String str, View view) {
        str.getClass();
        switch (str) {
            case "1":
                view.findViewById(R.id.cv_lens_50).setVisibility(8);
                break;
            case "2":
                view.findViewById(R.id.cv_lens_90).setVisibility(8);
                break;
            case "3":
                view.findViewById(R.id.cv_lens_35).setVisibility(8);
                break;
            case "4":
                view.findViewById(R.id.cv_lens_75).setVisibility(8);
                break;
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    @JacocoForceIgnore
    public void dismiss() {
        super.dismiss();
        P.i("pref_camera_first_cv_lens_use_hint_shown_key", false);
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment
    public int getBgColor() {
        return Color.argb(166, 0, 0, 0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        super.dismiss();
        onBackEvent(5);
    }

    @Override // com.android.camera.fragment.dialog.AiSceneNewbieDialogFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate;
        List<d> items = ((C2321x) a.i().v(C2321x.class)).getItems();
        int i10 = 0;
        if (items.size() > 4) {
            viewInflate = layoutInflater.inflate(R.layout.ea3, viewGroup, false);
        } else {
            viewInflate = layoutInflater.inflate(R.layout.ea2, viewGroup, false);
            int i11 = 0;
            while (i10 < 5) {
                String[] strArr = c.f9966a;
                if (!Objects.equals(strArr[i10], items.get(i11).f12804p)) {
                    hideLayout(strArr[i10], viewInflate);
                    i11--;
                }
                i10++;
                i11++;
            }
        }
        viewInflate.findViewById(R.id.btn_cancel).setOnClickListener(this);
        TextView textView = (TextView) viewInflate.findViewById(R.id.cv_lens_hint_35mm);
        textView.setText(String.format(getContext().getString(R.string.feq), 35));
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.cv_lens_hint_50mm);
        textView2.setText(String.format(getContext().getString(R.string.fer), 50));
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.cv_lens_hint_75mm);
        textView3.setText(String.format(getContext().getString(R.string.feq), 75));
        TextView textView4 = (TextView) viewInflate.findViewById(R.id.cv_lens_hint_90mm);
        textView4.setText(String.format(getContext().getString(R.string.fes), 90));
        ((FrameLayout) viewInflate.findViewById(R.id.cv_lens_35)).setContentDescription(getString(R.string.feu) + ab.b + ((Object) textView.getText()));
        ((FrameLayout) viewInflate.findViewById(R.id.cv_lens_50)).setContentDescription(getString(R.string.fey) + ab.b + ((Object) textView2.getText()));
        ((FrameLayout) viewInflate.findViewById(R.id.cv_lens_75)).setContentDescription(getString(R.string.fex) + ab.b + ((Object) textView3.getText()));
        ((FrameLayout) viewInflate.findViewById(R.id.cv_lens_90)).setContentDescription(getString(R.string.fez) + ab.b + ((Object) textView4.getText()));
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        P.i("pref_camera_first_cv_lens_use_hint_shown_key", false);
    }
}
