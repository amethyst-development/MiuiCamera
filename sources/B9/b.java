package B9;

import com.android.camera.data.data.o;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1082a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers.Companion.checkBlockingThread():void] */
    public /* synthetic */ b(int i10) {
        this.f1082a = i10;
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        switch (this.f1082a) {
            case 0:
                return new C9.c();
            case 1:
                return new I9.b();
            case 2:
                return Boolean.valueOf(o.A(162));
            case 3:
                return o.u();
            case 4:
                return o.b();
            default:
                return CrashlyticsWorkers.Companion.checkBlockingThread$lambda$1();
        }
    }
}
