package V5;

import V3.InterfaceC1065d0;
import com.android.camera2.compat.theme.custom.mm.aid.FragmentFriendDisplay;
import com.android.camera2.compat.theme.custom.mm.friend.FragmentFriendHost;
import f0.l0;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8980a;
    public final /* synthetic */ l0 b;

    public /* synthetic */ d(l0 l0Var, int i10) {
        this.f8980a = i10;
        this.b = l0Var;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = this.f8980a;
        l0 l0Var = this.b;
        InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
        switch (i10) {
            case 0:
                FragmentFriendHost.lambda$loadTimerFragment$18(l0Var, interfaceC1065d0);
                break;
            default:
                FragmentFriendDisplay.lambda$onResume$0(l0Var, interfaceC1065d0);
                break;
        }
    }
}
