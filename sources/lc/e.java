package lc;

import A.T1;
import A3.s2;
import android.content.Context;
import com.android.camera.fragment.C1481b;
import com.xiaomi.continuity.netbus.NetBusManager;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class e {
    public static e b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NetBusManager f23847a;

    public e(Context context) {
        NetBusManager netBusManager;
        synchronized (NetBusManager.class) {
            try {
                Objects.requireNonNull(context);
                if (NetBusManager.f18633h == null) {
                    NetBusManager.f18633h = new NetBusManager(context.getApplicationContext());
                }
                netBusManager = NetBusManager.f18633h;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f23847a = netBusManager;
    }

    public static synchronized e a(Context context) {
        try {
            Objects.requireNonNull(context);
            if (b == null) {
                b = new e(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return b;
    }

    public final void b(InterfaceC2902d interfaceC2902d) {
        NetBusManager netBusManager = this.f23847a;
        netBusManager.getClass();
        C2901c c2901cA = s2.a("registerService %s", new Object[]{"00070B2B"});
        netBusManager.f18634a.c(new C1481b(netBusManager, netBusManager.a(c2901cA)), new com.android.camera.module.pano.a(4, netBusManager, c2901cA));
        c2901cA.d(new T1(interfaceC2902d));
        c2901cA.c(new com.google.android.material.search.d(interfaceC2902d));
    }

    public final synchronized void c(f fVar) {
        Objects.requireNonNull(fVar);
        NetBusManager netBusManager = this.f23847a;
        synchronized (netBusManager) {
            netBusManager.f18637g.removeIf(new m(fVar, 0));
        }
    }
}
