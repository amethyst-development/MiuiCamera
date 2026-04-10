package Gd;

import A.N2;
import A.X;
import com.android.camera.log.Log;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3089a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [Gd.d.a(id.d):void] */
    public /* synthetic */ b(int i10) {
        this.f3089a = i10;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.f3089a) {
            case 0:
                Log.e("FUDataCenter", X.j((Throwable) obj, new StringBuilder("downVersionJson error: ")), new Object[0]);
                break;
            case 1:
                Log.e("VIEW_", "seekbar change too fast :" + ((Integer) obj).toString(), new Object[0]);
                break;
            default:
                Log.e("SeekBarStateContainer", N2.g("seekbar change too fast :", (String) obj), new Object[0]);
                break;
        }
    }
}
