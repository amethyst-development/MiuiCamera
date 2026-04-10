package com.android.camera.fragment.dialog;

import A.P0;
import V3.InterfaceC1065d0;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.litegallery.GalleryContainerManager;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem;
import com.android.camera2.compat.theme.custom.mm.manually.WorkSpaceDetailManager;
import j6.C2796a;
import miuix.recyclerview.widget.RecyclerView;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public class DetailWorkSpaceDialogFragment extends BaseDialogFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BaseWorkspaceItem f14010a;
    public View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f14011c;
    public View d;
    public View e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14012f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f14013g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public BaseWorkspaceFragment f14014h;

    public static void Ma() {
        if (C3290b.W() && GalleryContainerManager.d().f15487a.size() == 0) {
            InterfaceC1065d0.impl().ifPresent(new P0(27));
        }
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment
    public final int getBgColor() {
        return 0;
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment
    public final void notifyLayoutChange() {
        Ma();
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        updateView(getView(), null);
        Ma();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        BaseWorkspaceFragment baseWorkspaceFragment = this.f14014h;
        if (baseWorkspaceFragment != null) {
            baseWorkspaceFragment.onClick(view);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Bundle arguments = getArguments();
        this.f14010a = (BaseWorkspaceItem) arguments.get(WorkSpaceDetailManager.WORKSPACE_SELECTITEM);
        this.f14012f = ((Integer) arguments.get(WorkSpaceDetailManager.WORKSPACE_CURRENTMODE)).intValue();
        View viewInflate = layoutInflater.inflate(R.layout.eev, viewGroup, false);
        this.f14011c = viewInflate.findViewById(R.id.style_item_menu_rename_layout);
        this.d = viewInflate.findViewById(R.id.style_item_menu_share_layout);
        this.e = viewInflate.findViewById(R.id.style_item_menu_delete_layout);
        this.b = viewInflate.findViewById(R.id.style_item_menu_close_layout);
        this.f14011c.setTag(186);
        this.d.setTag(187);
        this.e.setTag(188);
        this.b.setTag(189);
        this.f14011c.setOnClickListener(this);
        this.d.setOnClickListener(this);
        this.e.setOnClickListener(this);
        this.b.setOnClickListener(this);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.workspace_parameters_layout);
        this.f14013g = viewInflate.findViewById(R.id.detail_layout);
        WorkSpaceDetailManager.fillDetail(this.f14012f, this.f14010a, recyclerView, false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.dialog_input_area);
        textView.setText(this.f14010a.mDisplayName);
        textView.setContentDescription(textView.getText());
        return viewInflate;
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        Dialog dialog = getDialog();
        if (dialog == null || dialog.getWindow() == null) {
            return;
        }
        Window window = dialog.getWindow();
        if (C3294f.r()) {
            C2796a.e(window);
        }
        window.setBackgroundDrawable(new ColorDrawable(0));
        WindowManager.LayoutParams attributes = window.getAttributes();
        MiThemeCompat.getImpl().getOperationManual().supportLCDetail();
        this.f14013g.setBackgroundResource(MiThemeCompat.getImpl().getOperationManual().getWorkSpaceDetailLayoutBg(R.drawable.makeup_item_bg));
        if (C3290b.P() || C3290b.L()) {
            this.f14013g.setBackgroundResource(R.drawable.detail_content_bg);
            attributes.gravity = 49;
            attributes.width = getResources().getDimensionPixelSize(R.dimen.c1q);
            attributes.height = -2;
            attributes.x = 0;
            attributes.y = getResources().getDimensionPixelSize(R.dimen.c1p);
        } else if (C3290b.U()) {
            attributes.x = 0;
            attributes.y = 0;
            attributes.gravity = 17;
            attributes.width = C3294f.f28101g / 2;
            attributes.height = -2;
        } else if (C3290b.N()) {
            attributes.gravity = 8388691;
            attributes.width = C3290b.g(7).width();
            attributes.height = -2;
            attributes.x = C3290b.g(7).left;
            attributes.y = (getResources().getDimensionPixelSize(R.dimen.bcq) * 2) + getResources().getDimensionPixelSize(R.dimen.djs) + getResources().getDimensionPixelSize(R.dimen.bvd) + C3290b.i();
        } else {
            attributes.gravity = 8388691;
            attributes.width = C3290b.l();
            attributes.height = -2;
            attributes.x = 0;
            attributes.y = getResources().getDimensionPixelSize(R.dimen.d7v) + C3290b.A() + C3290b.i();
        }
        attributes.type = 1;
        attributes.dimAmount = 0.0f;
        window.setAttributes(attributes);
    }
}
