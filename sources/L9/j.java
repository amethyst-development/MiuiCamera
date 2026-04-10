package L9;

import A.W;
import L9.i;
import com.android.camera.log.Log;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements i.b<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i.a f4840a;

    public j(i.a aVar) {
        this.f4840a = aVar;
    }

    @Override // L9.i.b
    public final void a(Serializable serializable) {
        Integer num = (Integer) serializable;
        Log.d("CloudWmUtils", W.e("onSuccess: ", num), new Object[0]);
        if (num.intValue() == 0) {
            this.f4840a.a(Boolean.valueOf(!i.e.get()));
        }
    }
}
