package Be;

import A.W;
import Me.t;
import V3.B;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.Surface;
import android.view.View;
import android.widget.HorizontalScrollView;
import com.android.camera.features.mode.pro.rec.ProRecModule;
import com.android.camera.fragment.top.FragmentTopConfig;
import com.android.camera.fragment.watermark.wmSettingV2.imageCrop.WmFragmentIconCrop;
import com.android.camera.log.Log;
import com.android.camera.log.LogP;
import com.android.camera2.compat.theme.custom.mm.top.MainTopBar;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.video.VideoRendererEventListener;
import com.google.android.exoplayer2.video.VideoSize;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import com.xiaomi.milive.ui.FragmentLiveMasterReview;
import com.xiaomi.renderengine.log.LogRE;
import tb.C3377a;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1107a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1108c;

    public /* synthetic */ d(int i10, Object obj, Object obj2) {
        this.f1107a = i10;
        this.b = obj;
        this.f1108c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1107a) {
            case 0:
                t tVar = (t) this.b;
                A5.a aVar = (A5.a) this.f1108c;
                tVar.c(aVar);
                LogRE.d("PreviewRenderEngine", "Set renderer " + tVar + " Attribute: " + aVar);
                break;
            case 1:
                ((HorizontalScrollView) this.f1108c).scrollTo(((I2.j) this.b).f3674a.f15110g.getLeft(), 0);
                break;
            case 2:
                ((WmFragmentIconCrop) this.b).Ma((Bitmap) this.f1108c);
                break;
            case 3:
                L3.l lVar = (L3.l) this.b;
                lVar.getClass();
                LogP.i("PerformanceManager", "traceDump");
                lVar.f4743k.a((L3.a) this.f1108c);
                break;
            case 4:
                FragmentLiveMasterReview fragmentLiveMasterReview = (FragmentLiveMasterReview) this.b;
                fragmentLiveMasterReview.getClass();
                ((Rc.a) this.f1108c).Q7();
                fragmentLiveMasterReview.f19290i0.countDown();
                break;
            case 5:
                ((ProRecModule) this.b).lambda$onCineMonitorStateChanged$7((Bundle) this.f1108c);
                break;
            case 6:
                if (((FragmentTopConfig) this.b).isAdded()) {
                    ((View) this.f1108c).sendAccessibilityEvent(128);
                }
                break;
            case 7:
                ((MainTopBar) this.b).lambda$onSlowMotionVideoFpsClick$13((View) this.f1108c);
                break;
            case 8:
                ((AudioRendererEventListener.EventDispatcher) this.b).lambda$enabled$0((DecoderCounters) this.f1108c);
                break;
            case 9:
                ((VideoRendererEventListener.EventDispatcher) this.b).lambda$videoSizeChanged$5((VideoSize) this.f1108c);
                break;
            case 10:
                ((CrashlyticsCore) this.b).lambda$logFatalException$8((Throwable) this.f1108c);
                break;
            case 11:
                ((y2.e) this.b).rh(false);
                B.impl().ifPresent(new com.android.camera.features.mode.capture.n((String) this.f1108c, 5));
                break;
            default:
                y9.h hVar = (y9.h) this.b;
                hVar.getClass();
                StringBuilder sb2 = new StringBuilder("prepare: ");
                String str = (String) this.f1108c;
                sb2.append(C3377a.d(str));
                String str2 = hVar.e;
                Log.d(str2, sb2.toString(), new Object[0]);
                IjkMediaPlayer ijkMediaPlayer = new IjkMediaPlayer();
                hVar.f30328f = ijkMediaPlayer;
                hVar.a(ijkMediaPlayer);
                hVar.f30328f.setOnPreparedListener(hVar);
                hVar.f30328f.setOnErrorListener(hVar);
                hVar.f30328f.setOnInfoListener(hVar);
                hVar.f30328f.setOnVideoSizeChangedListener(hVar);
                hVar.f30328f.setOnCompletionListener(hVar);
                try {
                    hVar.f30328f.setDataSource(str);
                    hVar.f30328f.prepareAsync();
                    Surface surface = hVar.d;
                    if (surface != null) {
                        hVar.f30328f.setSurface(surface);
                    }
                } catch (Exception e) {
                    Log.e(str2, W.d(e, "prepareAsync: "), new Object[0]);
                }
                break;
        }
    }
}
