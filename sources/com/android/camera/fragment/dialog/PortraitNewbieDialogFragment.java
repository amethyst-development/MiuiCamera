package com.android.camera.fragment.dialog;

import V3.InterfaceC1072h;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.android.camera.R;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class PortraitNewbieDialogFragment extends CameraBaseDialogFragment {
    @Override // com.android.camera.fragment.dialog.CameraBaseDialogFragment, androidx.fragment.app.Fragment, V3.Y
    public final boolean canProvide() {
        return isAdded();
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment
    public final boolean needBlackPreview() {
        return true;
    }

    @Override // com.android.camera.fragment.dialog.CameraBaseDialogFragment, V3.Y
    public final boolean onBackEvent(int i10) {
        super.onBackEvent(i10);
        dismissAllowingStateLoss();
        return i10 == 1 || i10 == 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0040  */
    @Override // androidx.fragment.app.Fragment
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.ea9, viewGroup, false);
        adjustViewHeight(viewInflate.findViewById(R.id.portrait_use_hint_layout));
        Rect rectP = C3290b.p(0);
        float dimension = getResources().getDimension(R.dimen.c0k);
        if (C3290b.b()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.T()) {
                ((LinearLayout) viewInflate.findViewById(R.id.portrait_use_hint_layout)).setGravity(17);
            } else {
                ((LinearLayout.LayoutParams) viewInflate.findViewById(R.id.portrait_use_drawable_layout).getLayoutParams()).topMargin = (int) (dimension - rectP.top);
            }
        }
        initViewOnTouchListener(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        InterfaceC1072h interfaceC1072hA = InterfaceC1072h.a();
        if (interfaceC1072hA != null) {
            interfaceC1072hA.v3(this);
        }
        super.onDestroyView();
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment, android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (i10 != 4 || keyEvent.getAction() != 1) {
            return i10 == 25 || i10 == 24;
        }
        onBackEvent(5);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        getDialog().setOnKeyListener(this);
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        InterfaceC1072h interfaceC1072hA = InterfaceC1072h.a();
        if (interfaceC1072hA != null) {
            interfaceC1072hA.U5(this);
        }
    }
}
