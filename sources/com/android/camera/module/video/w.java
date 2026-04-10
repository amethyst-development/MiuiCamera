package com.android.camera.module.video;

import com.android.camera.log.Log;
import com.android.camera.module.video.x;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes2.dex */
public final class w implements SingleOnSubscribe<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15809a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f15810c;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public w(x xVar, int i10, boolean z4) {
        this.f15810c = xVar;
        this.f15809a = i10;
        this.b = z4;
    }

    @Override // io.reactivex.SingleOnSubscribe
    public final void subscribe(SingleEmitter<Boolean> singleEmitter) {
        Log.d("RecorderController", "stopRecorder E", new Object[0]);
        this.f15810c.b = new CountDownLatch(1);
        x.a aVar = this.f15810c.f15814g.get();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (F3.f.T().b0(this.f15809a)) {
            L3.l.g().n(L3.a.f4672c0);
        } else {
            L3.l.g().n(L3.a.f4670b0);
        }
        L3.l.g().m("stop_record_media_recorder");
        D4.i.f1850a.put("stop_videorecord_cost", Long.valueOf(System.currentTimeMillis()));
        try {
            synchronized (this.f15810c.d) {
                try {
                    Log.d("RecorderController", "stopRecorder enter lock", new Object[0]);
                    vb.p pVar = this.f15810c.f15811a;
                    if (pVar != null) {
                        pVar.m(null);
                        this.f15810c.f15811a.b(null);
                        Log.d("RecorderController", "stop E", new Object[0]);
                        this.f15810c.f15811a.a(new v(this));
                        Log.d("RecorderController", "stop X", new Object[0]);
                        L3.l.g().c("stop_record_media_recorder");
                    }
                    Log.d("RecorderController", "stopRecorder exit lock", new Object[0]);
                } finally {
                }
            }
        } catch (RuntimeException e) {
            Log.e("RecorderController", "failed to stop media recorder: " + e.getMessage(), e);
            this.f15810c.e.c();
            if (aVar != null) {
                aVar.enableCameraControls(true);
            }
            L3.l.g().a(L3.a.f4661R0, 2000L, new String[0]);
        }
        this.f15810c.f15813f.f15801h = true;
        L3.l.g().p(L3.a.f4672c0, L3.a.f4670b0);
        L3.l.g().m("stop_record_recorder_release");
        if (aVar != null) {
            aVar.playCameraSound(3);
        }
        this.f15810c.b.countDown();
        boolean z4 = this.b && this.f15810c.f15817j.e();
        Log.d("RecorderController", "releaseTime=" + (System.currentTimeMillis() - jCurrentTimeMillis) + ", retVal=" + z4, new Object[0]);
        this.f15810c.j();
        com.android.camera.data.data.j.u0(false);
        singleEmitter.onSuccess(Boolean.valueOf(z4));
        Log.d("RecorderController", "stopRecorder X", new Object[0]);
    }
}
