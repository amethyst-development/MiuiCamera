package fe;

import A.S;
import android.content.DialogInterface;
import com.xiaomi.mimoji.common.mvp.base.BaseFragmentMimoji;
import com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Edit;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: fe.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2596g extends BaseFragmentMimoji.a {
    public final /* synthetic */ FragmentFu2Edit b;

    public C2596g(FragmentFu2Edit fragmentFu2Edit) {
        this.b = fragmentFu2Edit;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        if (a()) {
            return;
        }
        FragmentFu2Edit fragmentFu2Edit = this.b;
        int i11 = fragmentFu2Edit.f19549u;
        String str = i11 != 1 ? i11 != 2 ? i11 != 3 ? null : "edit_cancel" : "preview_mid_soft_back" : "mimoji_click_preview_mid_back";
        if (str != null) {
            Ib.i iVar = new Ib.i();
            iVar.f3746a = "key_mimoji_click";
            Ib.g gVar = new Ib.g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            S.l(iVar, "attr_feature_name", str, "attr_operate_state", "preview_mid");
        }
        fragmentFu2Edit.Zc();
    }
}
