package com.android.camera2.compat.theme.custom.mm.manually;

import android.content.DialogInterface;
import com.android.camera.fragment.BaseFragment;
import com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Emoticon;
import io.reactivex.disposables.CompositeDisposable;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17305a;
    public final /* synthetic */ BaseFragment b;

    public /* synthetic */ c(BaseFragment baseFragment, int i10) {
        this.f17305a = i10;
        this.b = baseFragment;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        BaseFragment baseFragment = this.b;
        switch (this.f17305a) {
            case 0:
                ((BaseWorkspaceFragment) baseFragment).lambda$showImportTipDialog$3(dialogInterface, i10);
                break;
            default:
                CompositeDisposable compositeDisposable = FragmentFu2Emoticon.f19555W;
                ((FragmentFu2Emoticon) baseFragment).Gd();
                break;
        }
    }
}
