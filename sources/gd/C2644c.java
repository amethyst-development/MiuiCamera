package gd;

import Xb.t;
import com.xiaomi.mimoji.common.mvp.base.BaseFragmentMimoji;
import com.xiaomi.mimoji.gif.FragmentGifEdit;

/* JADX INFO: renamed from: gd.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2644c extends BaseFragmentMimoji.b {
    public final /* synthetic */ FragmentGifEdit b;

    public C2644c(FragmentGifEdit fragmentGifEdit) {
        this.b = fragmentGifEdit;
    }

    @Override // com.xiaomi.mimoji.common.mvp.base.BaseFragmentMimoji.b, java.lang.Runnable
    public final void run() {
        super.run();
        if (a()) {
            return;
        }
        t.b(Tc.t.f8595k);
        FragmentGifEdit fragmentGifEdit = this.b;
        fragmentGifEdit.f19466n = false;
        fragmentGifEdit.Td();
    }
}
