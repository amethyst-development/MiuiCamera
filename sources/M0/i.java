package M0;

import A.S;
import L0.A;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public A f5079a;
    public A b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h f5080c;

    public i(h hVar, A a10, A a11) {
        this.f5080c = hVar;
        this.f5079a = a10;
        this.b = a11;
    }

    public final void a(h hVar) {
        if (hVar == h.f5077a) {
            Log.d("UserSelectData", S.g(3, new StringBuilder("setSelectIndex: ")), new Object[0]);
        }
        this.f5080c = hVar;
    }

    public final String toString() {
        return "UserSelectData{mGridWindowLayoutType=" + this.f5079a + ", mRenderLayoutType=" + this.b + ", mSelectIndex=" + this.f5080c + '}';
    }
}
