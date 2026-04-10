package vb;

import A.C0644w3;
import A3.J2;
import android.os.Handler;
import android.os.Looper;
import com.android.camera.log.Log;

/* JADX INFO: renamed from: vb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3502a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC0418a f29252a;
    public b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f29253c = new Handler(Looper.getMainLooper());
    public Pd.a d;
    public q e;

    /* JADX INFO: renamed from: vb.a$a, reason: collision with other inner class name */
    public interface InterfaceC0418a {
        void onError(int i10);
    }

    /* JADX INFO: renamed from: vb.a$b */
    public interface b {
        void a(int i10);
    }

    public final void a(int i10) {
        Log.d("CED_AbstractMediaCodecRecorder", C0644w3.i("notifyError what = 1, extra = ", i10), new Object[0]);
        this.f29253c.post(new J2(this, i10, 2));
    }

    public void b(q qVar) {
        Log.d("CED_AbstractMediaCodecRecorder", "setParameter " + qVar, new Object[0]);
        this.e = qVar;
    }
}
