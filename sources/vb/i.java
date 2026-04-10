package vb;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.android.camera.log.Log;
import yb.C3718f;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f29262a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar, Looper looper) {
        super(looper);
        this.f29262a = kVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(@NonNull Message message) {
        super.handleMessage(message);
        int i10 = message.what;
        k kVar = this.f29262a;
        if (i10 == 257) {
            try {
                C3718f c3718fTake = kVar.f29284V.take();
                if (c3718fTake != null) {
                    k.c(kVar, c3718fTake.f30381a, c3718fTake.d);
                } else {
                    Log.e(kVar.f29289f, "mHandlerMuxer take video mediaBuffer null", new Object[0]);
                }
                return;
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        if (i10 != 258) {
            return;
        }
        try {
            C3718f c3718fTake2 = kVar.f29285W.take();
            if (c3718fTake2 != null) {
                kVar.u(c3718fTake2.f30381a, c3718fTake2.d);
            } else {
                Log.e(kVar.f29289f, "mHandlerMuxer take audio mediaBuffer null", new Object[0]);
            }
        } catch (InterruptedException e) {
            Log.e(kVar.f29289f, "mHandlerMuxer take audio mediaBuffer err", e);
            Thread.currentThread().interrupt();
        }
    }
}
