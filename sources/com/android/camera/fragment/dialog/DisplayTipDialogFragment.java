package com.android.camera.fragment.dialog;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.R;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class DisplayTipDialogFragment extends BaseDialogFragment implements View.OnClickListener {
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.getId() != R.id.exit_view) {
            return;
        }
        dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.e84, viewGroup, false);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.G()) {
            viewInflate = layoutInflater.inflate(R.layout.e8l, viewGroup, false);
        }
        ((FrameLayout) viewInflate.findViewById(R.id.exit_view)).setOnClickListener(this);
        if (getDialog() != null) {
            getDialog().setOnKeyListener(this);
        }
        return viewInflate;
    }
}
