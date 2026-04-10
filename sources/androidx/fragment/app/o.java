package androidx.fragment.app;

import androidx.core.app.MultiWindowModeChangedInfo;
import androidx.core.util.Consumer;
import androidx.work.InitializationExceptionHandler;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11115a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o(Object obj, int i10) {
        this.f11115a = i10;
        this.b = obj;
    }

    @Override // androidx.core.util.Consumer
    public final void accept(Object obj) {
        int i10 = this.f11115a;
        Object obj2 = this.b;
        switch (i10) {
            case 0:
                ((FragmentManager) obj2).lambda$new$2((MultiWindowModeChangedInfo) obj);
                break;
            default:
                ((InitializationExceptionHandler) obj2).handleException((Throwable) obj);
                break;
        }
    }
}
