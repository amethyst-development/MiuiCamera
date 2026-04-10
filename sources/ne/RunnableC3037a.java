package ne;

import ie.C2772a;
import java.io.IOException;
import java.util.ArrayList;
import le.EnumC2904a;

/* JADX INFO: renamed from: ne.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC3037a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26778a;
    public final /* synthetic */ Object b;

    public /* synthetic */ RunnableC3037a(Object obj, int i10) {
        this.f26778a = i10;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f26778a) {
            case 0:
                for (C2772a c2772a : (ArrayList) this.b) {
                    c2772a.f22749m.j(c2772a, EnumC2904a.f23876c, null);
                }
                break;
            default:
                qe.e eVar = (qe.e) this.b;
                eVar.getClass();
                try {
                    eVar.g();
                } catch (IOException e) {
                    eVar.f27743s = e;
                    int i10 = eVar.f27734j.b;
                    e.toString();
                }
                break;
        }
    }
}
