package gd;

import S3.g;
import V3.InterfaceC1086o;
import android.os.SystemClock;
import android.widget.TextView;
import com.android.camera.features.mode.doc.DocModule;
import com.android.camera.fragment.settings.camcorder.SoundSettingFragment;
import com.android.camera.fragment.softlight.FragmentSoftlight;
import com.android.camera.log.Log;
import com.xiaomi.camera.features.ocr.ui.fragments.FragmentOCRContent;
import com.xiaomi.ocr.sdk_ocr.OCREngine;
import f0.C2309k;
import gb.C2641a;
import miuix.appcompat.app.AlertController;
import ob.C3107a;
import ob.r;
import qa.C3189a;
import sa.C3323c;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22268a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h(Object obj, int i10) {
        this.f22268a = i10;
        this.b = obj;
    }

    /* JADX WARN: Type inference failed for: r6v25, types: [android.widget.RelativeLayout, y9.h$b] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22268a) {
            case 0:
                g gVar = g.this;
                if (gVar.f22261u) {
                    gVar.f22261u = false;
                    gVar.k(false);
                    return;
                }
                return;
            case 1:
                hd.f fVar = (hd.f) this.b;
                fVar.getClass();
                Yc.a aVar = (Yc.a) g.a.f8386a.c(Yc.a.class);
                ((C2309k) Z.a.i().v(C2309k.class)).reset(184);
                Gd.d dVar = Gd.d.f3091h;
                int iH = dVar.h();
                fVar.f22474s.i(iH != 0 ? dVar.g().get(iH) : null, 1);
                InterfaceC1086o.impl().ifPresent(new Vc.a(10));
                if (aVar != null) {
                    Log.d("MIMOJI_MimojiFu2ControlImpl", "initializeUI showLoadProgress : false", new Object[0]);
                    aVar.Z0();
                    aVar.s5(false);
                    return;
                }
                return;
            case 2:
                ((DocModule) this.b).onTransitionDone();
                return;
            case 3:
                ((AlertController) this.b).getClass();
                return;
            case 4:
                C3107a c3107a = (C3107a) this.b;
                c3107a.d = C3107a.EnumC0371a.f27163a;
                c3107a.b = new r(c3107a.f27160a, c3107a, "0.0.0.0");
                return;
            case 5:
                C3323c c3323c = (C3323c) this.b;
                C3189a c3189a = C3189a.f27673g;
                c3189a.b.getClass();
                synchronized (V9.a.f9004a) {
                    V9.a.f9005c.removeIf(new O1.i(new O1.h(1), 1));
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                C2641a c2641a = c3189a.f27674a;
                OCREngine oCREngine = c2641a.f22232a.get();
                if (oCREngine != null && c2641a.a()) {
                    oCREngine.stopOCRRegionDetect();
                }
                OCREngine andSet = c2641a.f22232a.getAndSet(null);
                if (andSet != null) {
                    andSet.release();
                }
                c3189a.b.getClass();
                V9.a.d = null;
                Log.d("OCRManager", "releaseEngine: cost time " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms", new Object[0]);
                Log.d(c3323c.f28307p, "quit: OCREngine released", new Object[0]);
                return;
            case 6:
                ((FragmentOCRContent) this.b).jc();
                return;
            case 7:
                ((SoundSettingFragment) this.b).ri();
                return;
            case 8:
                ?? r62 = ((y9.e) this.b).f30333k;
                if (r62 != 0) {
                    r62.onPrepared();
                    return;
                }
                return;
            default:
                FragmentSoftlight fragmentSoftlight = (FragmentSoftlight) this.b;
                fragmentSoftlight.b.removeCallbacks(fragmentSoftlight.f14642i);
                TextView textView = fragmentSoftlight.f14641h;
                if (textView != null) {
                    textView.setVisibility(8);
                    fragmentSoftlight.f14641h.setText("");
                    return;
                }
                return;
        }
    }
}
