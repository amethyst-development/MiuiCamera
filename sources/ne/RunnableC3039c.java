package ne;

import ie.C2772a;
import java.io.IOException;
import le.EnumC2904a;

/* JADX INFO: renamed from: ne.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC3039c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2772a f26793a;
    public final /* synthetic */ EnumC2904a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ IOException f26794c;

    public RunnableC3039c(C2772a c2772a, EnumC2904a enumC2904a, IOException iOException) {
        this.f26793a = c2772a;
        this.b = enumC2904a;
        this.f26794c = iOException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f26793a.f22749m.j(this.f26793a, this.b, this.f26794c);
    }
}
