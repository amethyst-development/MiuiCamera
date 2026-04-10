package com.android.camera.fragment.dialog;

import A.J2;
import A.RunnableC0553e1;
import V3.InterfaceC1072h;
import V3.Y;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import j6.C2796a;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class HibernationFragment extends DialogFragment implements DialogInterface.OnKeyListener, View.OnClickListener, Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinearLayout f14022a;

    public final void Ma(View view) {
        int i10 = getResources().getDisplayMetrics().widthPixels;
        int i11 = getResources().getDisplayMetrics().heightPixels;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams.width == i10 && layoutParams.height == i11) {
            return;
        }
        layoutParams.width = i10;
        layoutParams.height = i11;
    }

    @JacocoForceIgnore
    public final void hb() {
        InterfaceC1072h.a().v3(this);
        if (isAdded()) {
            Camera camera = (Camera) getActivity();
            if (camera.f11991m || camera.f11987k) {
                return;
            }
            Log.d(camera.f12097W0, "onAwaken", new Object[0]);
            camera.f12015y0.post(new RunnableC0553e1(0));
            J2 j2B = camera.B();
            synchronized (j2B.f82x) {
                try {
                    if (j2B.f60E == 14) {
                        j2B.f60E = 0;
                        j2B.f57B = false;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            camera.ac(camera.f12120p1);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        Window window = getDialog().getWindow();
        super.onActivityCreated(bundle);
        window.setLayout(-1, -1);
        if (C3294f.r()) {
            C2796a.e(window);
        }
    }

    @Override // V3.Y
    @JacocoForceIgnore
    public final boolean onBackEvent(int i10) {
        dismissAllowingStateLoss();
        hb();
        return i10 == 1 || i10 == 2;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    @JacocoForceIgnore
    public final void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        hb();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.getId() != R.id.hibernation_cover) {
            return;
        }
        onBackEvent(5);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    @JacocoIgnore(ignore = false, key = "supportMultiWindow", type = 0)
    public final void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Ma(this.f14022a);
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.getWindow().setGravity(48);
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.w();
        View viewInflate = layoutInflater.inflate(R.layout.ea6, viewGroup, false);
        viewInflate.findViewById(R.id.hibernation_cover).setOnClickListener(this);
        this.f14022a = (LinearLayout) viewInflate.findViewById(R.id.hibernation_layout);
        if (!C3290b.Z()) {
            Ma(this.f14022a);
        }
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

    @Override // android.content.DialogInterface.OnKeyListener
    @JacocoForceIgnore
    public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1) {
            return false;
        }
        if (i10 != 4 && i10 != 259) {
            return false;
        }
        onBackEvent(5);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        getDialog().setOnKeyListener(this);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        InterfaceC1072h interfaceC1072hA = InterfaceC1072h.a();
        if (interfaceC1072hA != null) {
            interfaceC1072hA.U5(this);
        }
    }
}
