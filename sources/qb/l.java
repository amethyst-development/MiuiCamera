package qb;

import Wb.e;
import android.util.Log;
import com.xiaomi.mi_connect_sdk.api.AppConfig;
import com.xiaomi.mi_connect_sdk.api.MiApp;
import qb.c;
import tb.C3377a;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends c {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f27719v = C3377a.a("Client");

    @Override // pb.c
    public final int k() {
        return 1;
    }

    @Override // pb.c
    public final void m() {
        this.d = new c.j();
        this.e = new c.d();
        this.f27678f = new c.C0388c();
        this.f27679g = new c.b(this);
        this.f27682j = new c.f();
        this.f27683k = new c.e();
        c.j jVar = this.d;
        e.c cVar = this.b;
        Object obj = e.c.f9871q;
        cVar.a(jVar, null);
        a(this.e, this.d);
        a(this.f27678f, this.d);
        a(this.f27679g, this.f27678f);
        a(this.f27682j, this.f27679g);
        a(this.f27683k, this.f27679g);
    }

    @Override // qb.c
    public final void s() {
        String str = f27719v;
        Log.println(3, str, "startAdvertising: E");
        if (this.f27689q == null) {
            Log.println(3, str, "startAdvertising: not started yet");
            return;
        }
        this.f27689q.startAdvertising(new AppConfig.Builder().discType(this.f27686n).commType(this.f27687o).commDataType(this.f27688p).build());
        Log.println(3, str, "startAdvertising: X");
    }

    @Override // qb.c
    public final void v() {
        String str = f27719v;
        Log.println(3, str, "stopAdvertising: E");
        MiApp miApp = this.f27689q;
        if (miApp == null) {
            Log.println(3, str, "stopAdvertising: not started yet");
        } else {
            miApp.stopAdvertising();
            Log.println(3, str, "stopAdvertising: X");
        }
    }
}
