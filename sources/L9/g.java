package L9;

import A.W;
import L9.i;
import android.content.Context;
import com.android.camera.log.Log;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements i.b<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f4833a;
    public final /* synthetic */ p b;

    public g(Context context, p pVar) {
        this.f4833a = context;
        this.b = pVar;
    }

    @Override // L9.i.b
    public final void a(Serializable serializable) {
        Integer num = (Integer) serializable;
        Log.d("CloudWmUtils", W.e("onSuccess: ", num), new Object[0]);
        if (num.intValue() == 0 && i.c(this.f4833a, "watermarks/", "")) {
            this.b.a(String.format("%.2f", Double.valueOf(i.f4836c.get() / 1048576.0d)));
        }
    }
}
