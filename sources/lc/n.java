package lc;

import android.os.IInterface;
import android.os.ResultReceiver;
import com.xiaomi.continuity.netbus.NetBusManager;
import com.xiaomi.continuity.netbus.StartDiscoveryOptionsV2;
import com.xiaomi.continuity.netbus.d;
import rb.b;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class n implements d.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23853a;
    public final /* synthetic */ NetBusManager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ResultReceiver f23854c;
    public final /* synthetic */ Object d;

    public /* synthetic */ n(NetBusManager netBusManager, Object obj, ResultReceiver resultReceiver, int i10) {
        this.f23853a = i10;
        this.b = netBusManager;
        this.d = obj;
        this.f23854c = resultReceiver;
    }

    @Override // com.xiaomi.continuity.netbus.d.e
    public final void a(IInterface iInterface) {
        com.xiaomi.continuity.netbus.c cVar = (com.xiaomi.continuity.netbus.c) iInterface;
        switch (this.f23853a) {
            case 0:
                NetBusManager netBusManager = this.b;
                cVar.W(netBusManager.f18635c, netBusManager.d, (StartDiscoveryOptionsV2) this.d, this.f23854c);
                break;
            default:
                cVar.a0(this.b.f18635c, new NetBusManager.a((b.f) this.d), this.f23854c);
                break;
        }
    }
}
