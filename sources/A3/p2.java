package A3;

import A.b4;
import android.content.Context;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f786a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f787c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ p2(int i10, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f786a = i10;
        this.b = obj;
        this.f787c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f786a) {
            case 0:
                r2 r2Var = (r2) this.b;
                r2Var.getClass();
                if (!Eh.a.d()) {
                    Log.d("FML", "check networkError", new Object[0]);
                    b4.c((Context) this.f787c, R.string.fhb, false);
                } else {
                    r2.T("attr_feature_install_cellular_confirm");
                    StringBuilder sb2 = new StringBuilder("check confirm:");
                    String str = (String) this.d;
                    sb2.append(str);
                    sb2.append("_");
                    if (r2Var.f802h == null) {
                        r2Var.f802h = new ConcurrentHashMap<>();
                    }
                    sb2.append(r2Var.f802h.get(str));
                    Log.d("FML", sb2.toString(), new Object[0]);
                    if (r2Var.S(str)) {
                        ((Runnable) this.e).run();
                    }
                }
                break;
            default:
                ((MediaSourceEventListener.EventDispatcher) this.b).lambda$loadCanceled$2((MediaSourceEventListener) this.f787c, (LoadEventInfo) this.d, (MediaLoadData) this.e);
                break;
        }
    }
}
