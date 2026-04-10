package lc;

import android.os.Binder;
import android.os.IInterface;
import android.os.ResultReceiver;
import com.xiaomi.continuity.netbus.NetBusManager;
import com.xiaomi.continuity.netbus.StartDiscoveryOptions;
import com.xiaomi.continuity.netbus.StartDiscoveryOptionsV2;
import com.xiaomi.continuity.netbus.d;
import java.util.Objects;
import rb.b;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class p implements d.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23857a;
    public final /* synthetic */ NetBusManager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ResultReceiver f23858c;
    public final /* synthetic */ Object d;

    public /* synthetic */ p(NetBusManager netBusManager, Object obj, ResultReceiver resultReceiver, int i10) {
        this.f23857a = i10;
        this.b = netBusManager;
        this.d = obj;
        this.f23858c = resultReceiver;
    }

    @Override // com.xiaomi.continuity.netbus.d.e
    public final void a(IInterface iInterface) {
        com.xiaomi.continuity.netbus.c cVar = (com.xiaomi.continuity.netbus.c) iInterface;
        switch (this.f23857a) {
            case 0:
                NetBusManager netBusManager = this.b;
                Binder binder = netBusManager.f18635c;
                StartDiscoveryOptionsV2 startDiscoveryOptionsV2 = (StartDiscoveryOptionsV2) this.d;
                StartDiscoveryOptions startDiscoveryOptions = new StartDiscoveryOptions();
                startDiscoveryOptions.b = 1;
                startDiscoveryOptions.f18647a = startDiscoveryOptionsV2.f18651a | startDiscoveryOptions.f18647a;
                j jVar = j.values()[startDiscoveryOptionsV2.b];
                Objects.requireNonNull(jVar);
                startDiscoveryOptions.b = jVar.ordinal();
                k kVar = k.values()[startDiscoveryOptionsV2.f18652c];
                Objects.requireNonNull(kVar);
                startDiscoveryOptions.f18648c = kVar.ordinal();
                startDiscoveryOptions.d = startDiscoveryOptionsV2.d;
                startDiscoveryOptions.e = startDiscoveryOptionsV2.e;
                startDiscoveryOptions.f18649f = startDiscoveryOptionsV2.f18653f;
                startDiscoveryOptions.f18650g = startDiscoveryOptionsV2.f18654g;
                cVar.l(binder, netBusManager.d, startDiscoveryOptions, this.f23858c);
                break;
            default:
                cVar.o(this.b.f18635c, new NetBusManager.a((b.f) this.d), this.f23858c);
                break;
        }
    }
}
