package E2;

import A.G0;
import A.H;
import A3.C0714o0;
import cc.C1439d;
import com.android.camera.fragment.videoprompter.FragmentVideoPrompterAdjust;
import f0.o0;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends bc.f {
    @Override // bc.f, p5.InterfaceC3135a
    public final void a() {
        S3.j.impl().ifPresent(new G0(14));
    }

    @Override // p5.InterfaceC3135a
    public final void c() {
        C1439d.f().a();
    }

    @Override // bc.f, p5.InterfaceC3135a
    public final void d() {
        S3.j.impl().ifPresent(new H(17));
        FragmentVideoPrompterAdjust.wc("prompter_text_size", String.valueOf(((o0) Z.a.i().v(o0.class)).d), (String) S3.j.impl().map(new C0714o0(4)).orElse("false"));
    }
}
