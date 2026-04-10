package fe;

import android.content.DialogInterface;
import com.xiaomi.mimoji.common.mvp.base.BaseFragmentMimoji;
import com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Edit;
import miuix.appcompat.app.AlertDialog;

/* JADX INFO: renamed from: fe.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2595f extends BaseFragmentMimoji.a {
    public final /* synthetic */ FragmentFu2Edit b;

    public C2595f(FragmentFu2Edit fragmentFu2Edit) {
        this.b = fragmentFu2Edit;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        FragmentFu2Edit fragmentFu2Edit;
        AlertDialog alertDialog;
        if (a() || (alertDialog = (fragmentFu2Edit = this.b).f19550w) == null) {
            return;
        }
        alertDialog.dismiss();
        fragmentFu2Edit.f19550w = null;
    }
}
