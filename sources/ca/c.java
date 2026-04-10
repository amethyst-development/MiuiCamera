package ca;

import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11752a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f11752a = i10;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i10 = this.f11752a;
        Object obj = this.b;
        switch (i10) {
            case 0:
                return ((da.f) obj).a();
            default:
                return ((CrashlyticsCore) obj).lambda$checkForPreviousCrash$10();
        }
    }
}
