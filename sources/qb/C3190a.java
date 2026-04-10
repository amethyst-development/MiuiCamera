package qb;

import Wb.e;
import android.util.Log;
import com.xiaomi.mi_connect_sdk.api.AppConfig;
import com.xiaomi.mi_connect_sdk.api.ConnectionConfig;
import com.xiaomi.mi_connect_sdk.api.MiApp;
import qb.c;
import tb.C3377a;

/* JADX INFO: renamed from: qb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3190a extends c {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f27676v = C3377a.a("Client");

    @Override // pb.c
    public final int k() {
        return 2;
    }

    @Override // pb.c
    public final void m() {
        this.d = new c.j();
        this.e = new c.d();
        this.f27678f = new c.C0388c();
        this.f27680h = new c.g(this);
        this.f27681i = new c.h(this);
        this.f27682j = new c.f();
        this.f27683k = new c.e();
        c.j jVar = this.d;
        e.c cVar = this.b;
        Object obj = e.c.f9871q;
        cVar.a(jVar, null);
        a(this.e, this.d);
        a(this.f27678f, this.d);
        a(this.f27680h, this.f27678f);
        a(this.f27681i, this.f27680h);
        a(this.f27682j, this.f27681i);
        a(this.f27683k, this.f27681i);
    }

    @Override // qb.c
    public final void p(int i10) {
        String str = f27676v;
        Log.println(3, str, "connectTo(" + i10 + "): E");
        if (this.f27689q == null) {
            Log.println(3, str, "connectTo: not started yet");
            return;
        }
        ConnectionConfig connectionConfig = new ConnectionConfig();
        connectionConfig.setEndPointId(i10);
        connectionConfig.setRoleType(2);
        this.f27689q.requestConnection(connectionConfig);
        Log.println(3, str, "connectTo(" + i10 + "): X");
    }

    @Override // qb.c
    public final void t() {
        String str = f27676v;
        Log.println(3, str, "startDiscovery: E");
        if (this.f27689q == null) {
            Log.println(3, str, "startDiscovery: not started yet");
            return;
        }
        this.f27689q.startDiscovery(new AppConfig.Builder().discType(this.f27686n).commType(this.f27687o).commDataType(this.f27688p).build());
        Log.println(3, str, "startDiscovery: X");
    }

    @Override // qb.c
    public final void w() {
        String str = f27676v;
        Log.println(3, str, "stopDiscovery: E");
        MiApp miApp = this.f27689q;
        if (miApp == null) {
            Log.println(3, str, "stopDiscovery: not started yet");
        } else {
            miApp.stopDiscovery();
            Log.println(3, str, "stopDiscovery: X");
        }
    }
}
