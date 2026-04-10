package C3;

import V9.a;
import com.android.camera.fragment.fullscreen.FragmentFullScreen;
import com.android.camera.log.Log;
import io.reactivex.functions.Action;
import v3.C3468l;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Y implements Action {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1418a;
    public final /* synthetic */ Object b;

    public /* synthetic */ Y(Object obj, int i10) {
        this.f1418a = i10;
        this.b = obj;
    }

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.f1418a) {
            case 0:
                ((Z) this.b).getClass();
                a.c.f9018o.b(false);
                break;
            case 1:
                ((FragmentFullScreen) this.b).f14274a.setVisibility(8);
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.H();
                break;
            default:
                C3468l c3468l = (C3468l) this.b;
                if (c3468l.f28972j) {
                    Log.d("LiveMediaManager", "forceDispose", new Object[0]);
                    c3468l.b(true);
                }
                break;
        }
    }
}
