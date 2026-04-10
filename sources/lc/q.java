package lc;

import com.xiaomi.continuity.netbus.NetBusManager;
import com.xiaomi.continuity.netbus.d;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class q implements d.InterfaceC0269d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23859a;
    public final /* synthetic */ NetBusManager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2901c f23860c;

    public /* synthetic */ q(NetBusManager netBusManager, C2901c c2901c, int i10) {
        this.f23859a = i10;
        this.b = netBusManager;
        this.f23860c = c2901c;
    }

    @Override // com.xiaomi.continuity.netbus.d.InterfaceC0269d
    public final void b(Exception exc) {
        switch (this.f23859a) {
            case 0:
                C2901c c2901c = this.f23860c;
                this.b.getClass();
                NetBusManager.b(exc, c2901c);
                break;
            default:
                C2901c c2901c2 = this.f23860c;
                this.b.getClass();
                NetBusManager.b(exc, c2901c2);
                break;
        }
    }
}
