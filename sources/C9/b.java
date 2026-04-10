package C9;

import A.RunnableC0648x2;
import Xb.G;
import android.content.Context;
import com.android.camera.CameraWorkExecutor;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Context f1703a;
    public final a b = new a();

    public static final class a implements Q9.b {
        public a() {
        }

        @Override // Q9.b
        public final void a() {
            com.xiaomi.camera.cta.requester.c.e(this);
            b bVar = b.this;
            C9.a aVar = new C9.a(bVar, 0);
            bVar.getClass();
            if (G.c()) {
                CameraWorkExecutor.NORMAL_WORK_EXECUTOR.execute(new RunnableC0648x2(aVar, 1));
            } else {
                aVar.invoke();
            }
        }
    }
}
