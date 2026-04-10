package J5;

import J5.d;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.android.camera.log.Log;
import com.arcsoft.camera.wideselfie.WideSelfieEngine;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f3877a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, Looper looper) {
        super(looper);
        this.f3877a = dVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(@NonNull Message message) {
        super.handleMessage(message);
        if (message.what != 1) {
            return;
        }
        byte[] bArr = (byte[]) message.obj;
        d dVar = this.f3877a;
        if (!dVar.f3894s) {
            Log.w("WideSelfieEngine", "onBurstCapture mEngineInitialized false", new Object[0]);
            return;
        }
        int i10 = dVar.b == 90 ? dVar.f3880c % 180 == 90 ? WideSelfieEngine.VERT_FLIP : WideSelfieEngine.HORIZ_FLIP : 0;
        boolean z4 = i10 != 0;
        if (dVar.f3881f.get() == 8194) {
            Log.d("WideSelfieEngine", "onBurstCapture AWS_STATE_CAPTURING", new Object[0]);
            dVar.d = 0;
            WideSelfieEngine.getSingleInstance().process(0, bArr, z4, i10);
            if (dVar.f3895t) {
                return;
            }
            dVar.f3895t = true;
            return;
        }
        if (dVar.f3881f.compareAndSet(8195, 8193)) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Log.d("WideSelfieEngine", "onBurstCapture STITCHING E", new Object[0]);
            byte[] bArr2 = new byte[1];
            d.InterfaceC0053d interfaceC0053d = dVar.f3893r.get();
            if (interfaceC0053d != null) {
                interfaceC0053d.onWideSelfCompleted();
            }
            dVar.d = 1;
            dVar.e = WideSelfieEngine.getSingleInstance().process(1, bArr2, false, 0);
            Log.d("WideSelfieEngine", "onBurstCapture mStitchResult " + dVar.e, new Object[0]);
            dVar.d = 2;
            WideSelfieEngine.getSingleInstance().process(2, bArr2, false, 0);
            Log.d("WideSelfieEngine", "onBurstCapture STITCHING X", new Object[0]);
            WideSelfieEngine.getSingleInstance().uninit();
            WideSelfieEngine.getSingleInstance().setOnCallback(null);
            dVar.f3894s = false;
            Log.d("WideSelfieEngine", "WideSelfieEngine process duration %s ms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
            dVar.f3895t = false;
        }
    }
}
