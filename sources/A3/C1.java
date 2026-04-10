package A3;

import V3.InterfaceC1065d0;
import com.android.camera2.compat.theme.custom.mm.aid.FragmentFriendDisplay;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f448a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f449c;

    public /* synthetic */ C1(Object obj, boolean z4, int i10) {
        this.f448a = i10;
        this.f449c = obj;
        this.b = z4;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f448a) {
            case 0:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                boolean zWb = interfaceC1065d0.Wb(7, 254);
                b0.B0 b02 = (b0.B0) this.f449c;
                boolean z4 = this.b;
                if (!zWb) {
                    o3.o oVar = new o3.o();
                    if (interfaceC1065d0.Wb(13, 255)) {
                        oVar.d(13, 255, 3);
                    }
                    oVar.d(7, 254, 2);
                    oVar.f27103c = new o3.x();
                    oVar.d = new RunnableC0674d1(b02, z4, 0);
                    interfaceC1065d0.Bd(oVar);
                } else {
                    V3.N0.impl().ifPresent(new C0670c1(b02, z4, 0));
                }
                break;
            default:
                ((FragmentFriendDisplay) this.f449c).lambda$showErrorTips$9(this.b, (V3.c1) obj);
                break;
        }
    }
}
