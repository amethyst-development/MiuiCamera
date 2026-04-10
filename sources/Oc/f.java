package Oc;

import A.S3;
import Rc.e;
import android.os.CountDownTimer;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends CountDownTimer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e.a f6223a;
    public final /* synthetic */ h b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar, long j10, long j11, e.a aVar) {
        super(j10, j11);
        this.b = hVar;
        this.f6223a = aVar;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        h hVar = this.b;
        if (hVar.f6252r != null) {
            Log.d(hVar.f6230a, "OnNeedStopRecording", new Object[0]);
            hVar.f6252r.post(new S3(this, 11));
        }
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j10) {
        e.a aVar = this.f6223a;
        if (aVar != null) {
            aVar.a(j10, this.b.f6248n);
        }
    }
}
