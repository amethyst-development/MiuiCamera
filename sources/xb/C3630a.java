package xb;

import com.android.camera.log.Log;
import gd.C2643b;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.TimeUnit;
import yb.C3718f;

/* JADX INFO: renamed from: xb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3630a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayBlockingQueue<C3718f> f30018a;

    public final void a() {
        ArrayBlockingQueue<C3718f> arrayBlockingQueue = this.f30018a;
        arrayBlockingQueue.forEach(new C2643b(8));
        arrayBlockingQueue.clear();
    }

    public final C3718f b() {
        try {
            return this.f30018a.poll(100L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Log.w("CED_AudioInputBufferQueue", "getLastAudioBuffer poll failed", new Object[0]);
            Thread.currentThread().interrupt();
            return null;
        }
    }
}
