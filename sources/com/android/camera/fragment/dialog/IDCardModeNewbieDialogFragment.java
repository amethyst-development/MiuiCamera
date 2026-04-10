package com.android.camera.fragment.dialog;

import X1.f;
import Xb.I;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.log.LogU;

/* JADX INFO: loaded from: classes2.dex */
public class IDCardModeNewbieDialogFragment extends AiSceneNewbieDialogFragment {
    @Override // com.android.camera.fragment.dialog.BaseDialogFragment
    public final int getBgColor() {
        return Color.argb(166, 0, 0, 0);
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment
    public final boolean needBlackPreview() {
        return false;
    }

    @Override // com.android.camera.fragment.dialog.AiSceneNewbieDialogFragment, com.android.camera.fragment.dialog.CameraBaseDialogFragment, V3.Y
    public final boolean onBackEvent(int i10) {
        LogU.i("IDCardModeNewbieDialogFragment", "onBackEvent");
        return super.onBackEvent(i10);
    }

    @Override // com.android.camera.fragment.dialog.AiSceneNewbieDialogFragment, androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.ea7, viewGroup, false);
        Context context = getContext();
        if (context != null && I.c(context)) {
            viewInflate = layoutInflater.inflate(R.layout.ea8, viewGroup, false);
        }
        viewInflate.findViewById(R.id.btn_cancel).setOnClickListener(new f(this, 0));
        return viewInflate;
    }
}
