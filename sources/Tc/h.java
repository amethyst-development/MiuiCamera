package Tc;

import android.app.Activity;
import android.content.Context;
import com.android.camera.data.observeable.VMResource;
import com.xiaomi.mimoji.common.bean.AvatarItem;
import com.xiaomi.mimoji.common.fragment.bottomlist.FragmentMimojiBottomList;
import miuix.appcompat.app.AlertDialog;
import miuix.appcompat.app.ProgressDialog;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f8544a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AvatarItem f8545c;

    public /* synthetic */ h(l lVar, boolean z4, AvatarItem avatarItem) {
        this.f8544a = lVar;
        this.b = z4;
        this.f8545c = avatarItem;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AlertDialog alertDialog;
        ProgressDialog progressDialog;
        l lVar = this.f8544a;
        FragmentMimojiBottomList.c cVar = lVar.f8553g;
        if (cVar != null) {
            boolean z4 = this.b;
            FragmentMimojiBottomList fragmentMimojiBottomList = FragmentMimojiBottomList.this;
            if (!z4 && !Eh.a.f()) {
                fragmentMimojiBottomList.zi();
            }
            fragmentMimojiBottomList.f19379d0.f8611l = false;
            Z.a.g().B(false);
            if (fragmentMimojiBottomList.isAdded()) {
                Context context = fragmentMimojiBottomList.f19374a;
                if (context != null && !((Activity) context).isFinishing() && (progressDialog = fragmentMimojiBottomList.f19370V) != null && progressDialog.isShowing()) {
                    fragmentMimojiBottomList.f19370V.dismiss();
                }
                Context context2 = fragmentMimojiBottomList.f19374a;
                if (context2 != null && !((Activity) context2).isFinishing() && (alertDialog = fragmentMimojiBottomList.f19372Y) != null && alertDialog.isShowing()) {
                    fragmentMimojiBottomList.f19372Y.dismiss();
                }
            } else {
                l lVar2 = fragmentMimojiBottomList.f19399x;
                if (lVar2 != null) {
                    lVar2.f8553g = null;
                    lVar2.f8552f = null;
                }
            }
        }
        if (lVar.e == null) {
            lVar.e = (VMResource) Z.a.d().a(VMResource.class);
        }
        VMResource vMResource = lVar.e;
        AvatarItem avatarItem = this.f8545c;
        vMResource.updateItemState(avatarItem, 4);
        lVar.e.updateItemState(avatarItem, 0);
    }
}
