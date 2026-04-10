package Vc;

import Xb.t;
import com.xiaomi.mimoji.common.fragment.other.FragmentMimojiFullScreen;
import com.xiaomi.mimoji.common.mvp.base.BaseFragmentMimoji;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends BaseFragmentMimoji.b {
    public final /* synthetic */ FragmentMimojiFullScreen b;

    public d(FragmentMimojiFullScreen fragmentMimojiFullScreen) {
        this.b = fragmentMimojiFullScreen;
    }

    @Override // com.xiaomi.mimoji.common.mvp.base.BaseFragmentMimoji.b, java.lang.Runnable
    public final void run() {
        super.run();
        if (a()) {
            return;
        }
        t.b(Tc.t.f8591g);
        FragmentMimojiFullScreen fragmentMimojiFullScreen = this.b;
        fragmentMimojiFullScreen.f19408Z = false;
        fragmentMimojiFullScreen.fg();
    }
}
