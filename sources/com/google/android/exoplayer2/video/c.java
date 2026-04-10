package com.google.android.exoplayer2.video;

import com.google.android.exoplayer2.video.VideoRendererEventListener;
import com.xiaomi.camera.mivi.mtk.MIVICaptureManagerMtkImpl;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17791a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f17792c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;

    public /* synthetic */ c(Object obj, String str, long j10, long j11, int i10) {
        this.f17791a = i10;
        this.e = obj;
        this.b = str;
        this.f17792c = j10;
        this.d = j11;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.video.VideoRendererEventListener.EventDispatcher.h(com.google.android.exoplayer2.video.VideoRendererEventListener$EventDispatcher, java.lang.String, long, long):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.xiaomi.camera.mivi.mtk.MIVICaptureManagerMtkImpl.a(com.xiaomi.camera.mivi.mtk.MIVICaptureManagerMtkImpl, java.lang.String, long, long):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17791a) {
            case 0:
                ((VideoRendererEventListener.EventDispatcher) this.e).lambda$decoderInitialized$1(this.b, this.f17792c, this.d);
                break;
            default:
                ((MIVICaptureManagerMtkImpl) this.e).lambda$notifyDataReady$2(this.b, this.f17792c, this.d);
                break;
        }
    }
}
