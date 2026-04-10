package A3;

import C3.C0786n;
import V3.InterfaceC1087o0;
import com.android.camera.fragment.FragmentMainContent;
import com.android.camera.module.BaseModule;
import com.android.camera2.compat.theme.custom.mm.top.MainTopBar;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A3.f1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0682f1 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f685a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f686c;

    public /* synthetic */ C0682f1(Object obj, boolean z4, int i10) {
        this.f685a = i10;
        this.f686c = obj;
        this.b = z4;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0027  */
    @Override // java.util.function.Consumer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        boolean z4;
        switch (this.f685a) {
            case 0:
                V3.B b = (V3.B) obj;
                f0.d0 d0Var = (f0.d0) this.f686c;
                b.lh(d0Var.k(), d0Var.f21807j, this.b ? "16" : "7");
                break;
            case 1:
                InterfaceC1087o0 interfaceC1087o0 = (InterfaceC1087o0) obj;
                boolean z7 = this.b;
                C0786n c0786n = (C0786n) this.f686c;
                interfaceC1087o0.md(z7 ? c0786n.f1549o : null, c0786n.f1542h, c0786n.f1543i ? 1.0f : c0786n.f1067a.getZoomManager().F1(), c0786n.f1067a.getCameraManager().G0() == 1);
                break;
            case 2:
                BaseModule baseModule = (BaseModule) obj;
                boolean z10 = this.b;
                FragmentMainContent fragmentMainContent = (FragmentMainContent) this.f686c;
                if (!z10) {
                    fragmentMainContent.getClass();
                    z4 = baseModule.needSkipDrawFace();
                }
                fragmentMainContent.De(z4);
                break;
            default:
                ((MainTopBar) this.f686c).lambda$onEisClick$22(this.b, (V3.B) obj);
                break;
        }
    }
}
