package Sc;

import android.content.DialogInterface;
import com.xiaomi.milive.ui.LiveWorkspaceActivity;
import com.xiaomi.mimoji.common.fragment.bottomlist.FragmentMimojiBottomList;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class i implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8411a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i(Object obj, int i10) {
        this.f8411a = i10;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.f8411a) {
            case 0:
                ((LiveWorkspaceActivity) this.b).f19339h = null;
                break;
            default:
                FragmentMimojiBottomList fragmentMimojiBottomList = (FragmentMimojiBottomList) this.b;
                if (!fragmentMimojiBottomList.f19379d0.f8611l) {
                    fragmentMimojiBottomList.f19370V = null;
                    fragmentMimojiBottomList.f19372Y = null;
                } else if (!fragmentMimojiBottomList.isAdded()) {
                    fragmentMimojiBottomList.f19379d0.f8611l = false;
                    fragmentMimojiBottomList.f19399x.a();
                    Tc.l lVar = fragmentMimojiBottomList.f19399x;
                    if (lVar != null) {
                        lVar.f8553g = null;
                        lVar.f8552f = null;
                    }
                    fragmentMimojiBottomList.f19372Y = null;
                    fragmentMimojiBottomList.f19370V = null;
                } else {
                    fragmentMimojiBottomList.yi(5);
                }
                break;
        }
    }
}
