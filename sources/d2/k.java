package d2;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f20642g;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            k.this.f20642g.removeMessages(1);
        }
    }

    public k(Context context, LinearLayout linearLayout, int i10) {
        super(context, linearLayout, i10);
        this.f20642g = new a(Looper.getMainLooper());
    }

    @Override // d2.j
    public final void c() {
        a aVar = this.f20642g;
        aVar.removeMessages(1);
        aVar.sendEmptyMessageDelayed(1, 1000L);
    }

    @Override // d2.j, d2.h
    public final boolean d() {
        if (!super.d()) {
            return false;
        }
        this.f20642g.removeMessages(1);
        return true;
    }

    @Override // d2.j, d2.h
    public final void l() {
        this.f20642g.removeMessages(1);
    }
}
