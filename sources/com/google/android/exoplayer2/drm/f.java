package com.google.android.exoplayer2.drm;

import com.android.camera.log.FileLogger;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17655a = 0;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17656c;
    public final /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ f(DrmSessionEventListener.EventDispatcher eventDispatcher, DrmSessionEventListener drmSessionEventListener, int i10) {
        this.f17656c = eventDispatcher;
        this.d = drmSessionEventListener;
        this.b = i10;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.log.FileLogger.k(java.lang.String, int, java.lang.Throwable):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.drm.DrmSessionEventListener.EventDispatcher.d(com.google.android.exoplayer2.drm.DrmSessionEventListener$EventDispatcher, com.google.android.exoplayer2.drm.DrmSessionEventListener, int):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17655a) {
            case 0:
                ((DrmSessionEventListener.EventDispatcher) this.f17656c).lambda$drmSessionAcquired$0((DrmSessionEventListener) this.d, this.b);
                break;
            default:
                FileLogger.lambda$w$11((String) this.f17656c, this.b, (Throwable) this.d);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ f(String str, int i10, Throwable th2) {
        this.f17656c = str;
        this.b = i10;
        this.d = th2;
    }
}
