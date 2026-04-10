package E9;

import A3.C0671c2;
import android.content.Context;
import com.android.camera.CameraWorkExecutor;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements Q9.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f2213a;
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0671c2 f2214c;

    public c(d dVar, Context context, C0671c2 c0671c2) {
        this.f2213a = dVar;
        this.b = context;
        this.f2214c = c0671c2;
    }

    @Override // Q9.b
    public final void a() {
        d dVar = this.f2213a;
        CameraWorkExecutor.NORMAL_WORK_EXECUTOR.execute(new a(0, this.b, this.f2214c, dVar));
        com.xiaomi.camera.cta.requester.c.e(this);
    }
}
