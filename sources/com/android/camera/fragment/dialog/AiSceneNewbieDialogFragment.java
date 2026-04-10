package com.android.camera.fragment.dialog;

import V3.InterfaceC1072h;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: loaded from: classes2.dex */
public class AiSceneNewbieDialogFragment extends CameraBaseDialogFragment {
    public static final String TAG = "AiSceneHint";

    @Override // com.android.camera.fragment.dialog.CameraBaseDialogFragment, androidx.fragment.app.Fragment, V3.Y
    @JacocoForceIgnore
    public final boolean canProvide() {
        return isAdded();
    }

    @Override // com.android.camera.fragment.dialog.CameraBaseDialogFragment, V3.Y
    @JacocoForceIgnore
    public boolean onBackEvent(int i10) {
        super.onBackEvent(i10);
        dismissAllowingStateLoss();
        return i10 == 1 || i10 == 2;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    @JacocoForceIgnore
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.e_v, viewGroup, false);
        initViewOnTouchListener(viewInflate);
        adjustViewHeight(viewInflate.findViewById(R.id.ai_scene_use_hint_layout));
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        InterfaceC1072h interfaceC1072hA = InterfaceC1072h.a();
        if (interfaceC1072hA != null) {
            interfaceC1072hA.v3(this);
        }
        super.onDestroyView();
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment, android.content.DialogInterface.OnKeyListener
    @JacocoForceIgnore
    public boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (i10 != 4 || keyEvent.getAction() != 1) {
            return i10 == 25 || i10 == 24;
        }
        onBackEvent(5);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getDialog().setOnKeyListener(this);
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        InterfaceC1072h interfaceC1072hA = InterfaceC1072h.a();
        if (interfaceC1072hA != null) {
            interfaceC1072hA.U5(this);
        }
    }
}
