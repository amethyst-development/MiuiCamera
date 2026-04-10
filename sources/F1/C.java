package F1;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes2.dex */
public final class C extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E f2555a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(E e, Looper looper) {
        super(looper);
        this.f2555a = e;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i10 = message.what;
        E e = this.f2555a;
        if (i10 == 101) {
            E.c(e, 1);
            return;
        }
        if (i10 == 102) {
            E.c(e, 2);
            return;
        }
        if (i10 == 103) {
            E.c(e, 3);
            return;
        }
        if (i10 == 104) {
            E.c(e, 4);
        } else if (i10 == 105) {
            E.c(e, 5);
        } else if (i10 == 106) {
            E.c(e, 6);
        }
    }
}
