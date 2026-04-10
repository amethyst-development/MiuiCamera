package L9;

import A.A1;
import A.C0628t2;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.log.Log;
import com.xiaomi.milive.mode.MiLiveMasterModule;
import io.reactivex.schedulers.Schedulers;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4831a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4832c;
    public final /* synthetic */ Object d;

    public /* synthetic */ f(int i10, Object obj, Object obj2, Object obj3) {
        this.f4831a = i10;
        this.b = obj;
        this.f4832c = obj2;
        this.d = obj3;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Af.m mVar;
        switch (this.f4831a) {
            case 0:
                K9.a aVar = (K9.a) obj;
                ((h) this.b).getClass();
                final Context context = (Context) this.f4832c;
                final g gVar = new g(context, (p) this.d);
                Log.d("CloudWmUtils", "downloadGroupNeedSize: ", new Object[0]);
                final String str = aVar.f4259a;
                if (!i.c(context, "watermarks/", str)) {
                    Bg.l.u(Schedulers.io(), new A1(2, aVar.b, new k(gVar)));
                }
                aVar.e.forEach(new Consumer() { // from class: L9.d
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj2) {
                        K9.b bVar = (K9.b) obj2;
                        if (i.c(context, "watermarks/" + str, bVar.f4261a)) {
                            return;
                        }
                        Bg.l.u(Schedulers.io(), new A1(2, bVar.f4264g, new l(gVar)));
                    }
                });
                break;
            case 1:
                View.OnClickListener onClickListener = (View.OnClickListener) obj;
                V1.m mVar2 = (V1.m) this.b;
                mVar2.getClass();
                boolean z4 = C0628t2.f402f.d;
                View view = (View) this.d;
                if (z4 && ((r2.g) this.f4832c).f27820c != 164 && (mVar = mVar2.e) != null && ((FragmentBottomAction) mVar.b).isAdded()) {
                    view.postDelayed(new V1.l(view, 0), 100L);
                }
                onClickListener.onClick(view);
                break;
            default:
                ((MiLiveMasterModule) this.b).lambda$onNewUriArrived$13((String) this.f4832c, (Uri) this.d, (Rc.j) obj);
                break;
        }
    }
}
