package A3;

import P5.AbstractC0984a;
import S3.g;
import V3.InterfaceC1083m0;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.Image;
import android.os.CountDownTimer;
import android.os.Handler;
import com.android.camera.ActivityBase;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.C1540c;
import java.util.List;
import p4.C3134a;

/* JADX INFO: loaded from: classes2.dex */
public final class Y0 implements V3.Q, SurfaceTexture.OnFrameAvailableListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f621a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f622c;
    public CountDownTimer d;
    public long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f623f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ActivityBase f624g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List<String> f625h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Handler f626i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.android.camera.data.observeable.b f627j;

    public class a extends CountDownTimer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ V3.c1 f628a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j10, V3.c1 c1Var) {
            super(j10, 1000L);
            this.f628a = c1Var;
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            Log.d("FilmTimeBackflowImpl", "count down onFinish~", new Object[0]);
            Y0.this.f626i.post(new A.D1(this, 1));
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j10) {
            this.f628a.updateRecordingTime(Ti.b.e(j10));
        }
    }

    static {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(X.g.f9968a);
        sb2.append("/film/");
    }

    @Override // Y3.b
    public final void W() {
        if (this.f627j == null) {
            this.f627j = (com.android.camera.data.observeable.b) Z.a.d().a(com.android.camera.data.observeable.b.class);
        }
        this.f627j.getClass();
    }

    @Override // V3.T
    public final void e() {
        this.f622c = true;
        CountDownTimer countDownTimer = this.d;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        V3.c1 c1VarA = V3.c1.a();
        if (c1VarA == null) {
            return;
        }
        this.d = new X0(this, c1VarA);
        this.e = System.currentTimeMillis();
        this.f621a = System.currentTimeMillis();
        this.d.start();
    }

    @Override // A.S2
    public final int getProcessorType() {
        return 2;
    }

    @Override // V3.InterfaceC1083m0
    public final float getRecordSpeed() {
        return 1.0f;
    }

    @Override // V3.InterfaceC1083m0
    public final long getStartRecordingTime() {
        return this.e;
    }

    @Override // V3.InterfaceC1083m0
    public final long getTotalRecordingTime() {
        return this.b;
    }

    @Override // A.S2
    public final boolean isProcessorReady() {
        return false;
    }

    @Override // V3.T
    public final void j() {
        CountDownTimer countDownTimer = this.d;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.b += System.currentTimeMillis() - this.f621a;
    }

    @Override // V3.T
    public final void m() {
        if (this.f623f == 0) {
            this.f623f = System.currentTimeMillis() - this.e;
        }
        this.f627j.getClass();
        CountDownTimer countDownTimer = this.d;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f622c = false;
        C1540c.a();
    }

    @Override // V3.T
    public final void n() {
        CountDownTimer countDownTimer = this.d;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        V3.c1 c1VarA = V3.c1.a();
        if (c1VarA == null) {
            return;
        }
        this.d = new a(10700 - this.b, c1VarA);
        this.e = System.currentTimeMillis();
        this.f621a = System.currentTimeMillis();
        this.d.start();
    }

    @Override // A.S2
    public final boolean onDrawFrame(Rect rect, int i10, int i11, boolean z4) {
        return false;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
    }

    @Override // P5.AbstractC0984a.j
    public final boolean onPreviewFrame(Image image, AbstractC0984a abstractC0984a, int i10) {
        return false;
    }

    @Override // Y3.f
    @JacocoForceIgnore
    public final void r(String str) {
        throw null;
    }

    @Override // S3.a
    public final void registerProtocol() {
        S3.g gVar = g.a.f8386a;
        gVar.a(V3.Q.class, this);
        gVar.a(InterfaceC1083m0.class, this);
    }

    @Override // A.S2
    public final void releaseRender() {
    }

    @Override // V3.InterfaceC1083m0
    public final void setMaxDuration(long j10) {
    }

    @Override // V3.InterfaceC1083m0
    public final void setRecordSpeed(int i10) {
    }

    @Override // Y3.f
    public final void u(C3134a c3134a) {
        throw null;
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        S3.g gVar = g.a.f8386a;
        gVar.a(V3.Q.class, this);
        gVar.a(InterfaceC1083m0.class, this);
        if (this.f622c) {
            this.f622c = false;
            m();
        }
        this.f626i.removeCallbacksAndMessages(null);
    }
}
