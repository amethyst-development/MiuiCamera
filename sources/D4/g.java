package D4;

import We.s;
import java.util.LinkedHashMap;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f1848a;
    public final /* synthetic */ long b;

    public /* synthetic */ g(String str, long j10) {
        this.f1848a = str;
        this.b = j10;
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_camera_performance";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c(this.f1848a, "attr_capture_type");
        iVar.a(new a("take_picture_cost", Long.valueOf(this.b)));
        iVar.d();
        return s.f9920a;
    }
}
