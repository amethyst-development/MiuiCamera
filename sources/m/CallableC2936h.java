package m;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: m.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class CallableC2936h implements Callable<q<C2932d>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeakReference f23924a;
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f23925c;

    public CallableC2936h(WeakReference weakReference, Context context, int i10) {
        this.f23924a = weakReference;
        this.b = context;
        this.f23925c = i10;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.concurrent.Callable
    public final q<C2932d> call() throws Exception {
        Context context = (Context) this.f23924a.get();
        if (context == null) {
            context = this.b;
        }
        return C2933e.d(context, this.f23925c);
    }
}
