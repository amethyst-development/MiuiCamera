package A;

import A3.C0703k2;
import Rc.g;
import Te.a;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.location.Country;
import android.location.CountryDetector;
import android.media.MediaPlayer;
import android.telephony.TelephonyManager;
import android.view.View;
import com.android.camera.ThermalDetector;
import com.android.camera.features.mode.cinemaster.CinemasterModule;
import com.android.camera.features.mode.street.StreetModule;
import com.android.camera.fragment.film.FragmentFilmDreamProcess;
import com.android.camera.fragment.film.FragmentTimeBackflowProcess;
import com.android.camera.fragment.settings.common.OtherSettingFragments;
import com.android.camera.log.Log;
import com.android.camera.module.DollyZoomModule;
import com.android.camera.module.TimeFreezeModule;
import com.android.camera2.compat.theme.custom.mm.cinemaster.view.StreamTextureView;
import com.xiaomi.Video2GifEditer.EffectMediaPlayer;
import com.xiaomi.Video2GifEditer.PreViewStatus;
import com.xiaomi.camera.videocast.DiagnoseActivity;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.MIGLUtil;
import com.xiaomi.idm.api.IDMBase;
import com.xiaomi.idm.api.IDMBase$mConnection$1;
import com.xiaomi.microfilm.vlog.vv.FragmentVVProcess;
import com.xiaomi.microfilm.vlogpro.vp.FragmentVlogProProcess;
import com.xiaomi.milive.mode.MiLiveMasterModule;
import com.xiaomi.milive.music.FragmentLiveBaseMusic;
import com.xiaomi.onetrack.api.be;
import com.xiaomi.renderengine.log.LogRE;
import j6.C2796a;
import j6.C2797b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeoutException;
import kc.C2847b;
import miuix.appcompat.app.AlertDialog;
import y9.C3706c;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class U3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f175a;
    public final /* synthetic */ Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ U3(Qc.x xVar, MediaPlayer mediaPlayer, int i10, int i11) {
        this.f175a = 7;
        this.b = xVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EffectMediaPlayer effectMediaPlayer;
        switch (this.f175a) {
            case 0:
                ThermalDetector thermalDetector = (ThermalDetector) this.b;
                if (!thermalDetector.f12736g) {
                    thermalDetector.d.registerReceiver(thermalDetector.f12735f, thermalDetector.e, C2796a.d());
                    thermalDetector.f12736g = true;
                }
                break;
            case 1:
                A3.V0 v02 = (A3.V0) this.b;
                SurfaceTexture surfaceTexture = v02.f609u;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                if (v02.f604p != null) {
                    Log.d("FilmDreamImpl", "release render", new Object[0]);
                    C0703k2 c0703k2 = v02.f604p;
                    int[] iArr = c0703k2.f717F;
                    MIGL.glDeleteTextures(iArr, "MiFilmDreamGLSurfaceViewRender");
                    int[] iArr2 = c0703k2.f740y;
                    MIGL.glDeleteTextures(iArr2, "MiFilmDreamGLSurfaceViewRender");
                    MIGL.glDeleteTextures(c0703k2.f715D, "MiFilmDreamGLSurfaceViewRender");
                    MIGL.glDeleteFramebuffers(c0703k2.f714C, "MiFilmDreamGLSurfaceViewRender");
                    MIGLUtil.resetArray(iArr, iArr2, c0703k2.f715D, c0703k2.f714C);
                    MIGL.glDeleteProgram((List<Integer>) Arrays.asList(Integer.valueOf(c0703k2.e), Integer.valueOf(c0703k2.f721f), Integer.valueOf(c0703k2.f723h)), "MiFilmDreamGLSurfaceViewRender");
                    c0703k2.e = 0;
                    c0703k2.f721f = 0;
                    c0703k2.f723h = 0;
                }
                break;
            case 2:
                ((V3.c1) this.b).alertAmbientLightTip(false);
                break;
            case 3:
                ((Be.k) this.b).f1143c = Be.m.f1180a;
                break;
            case 4:
                Ge.k kVar = (Ge.k) this.b;
                Ge.d dVar = kVar.d;
                if (dVar != null) {
                    dVar.d();
                    kVar.d = null;
                }
                Ge.c cVar = kVar.f3147c;
                cVar.d = true;
                cVar.a();
                kVar.f3147c = null;
                LogRE.d("GlHandlerThread", "mEglOffscreenSurface and mEglCore release done");
                break;
            case 5:
                ((FragmentVlogProProcess) this.b).vi(true, false);
                break;
            case 6:
                Oc.c cVar2 = (Oc.c) this.b;
                cVar2.getClass();
                if (a.C0103a.f8632a.e != null) {
                    cVar2.m();
                }
                break;
            case 7:
                FragmentLiveBaseMusic.a aVar = ((Qc.x) this.b).f8090f;
                break;
            case 8:
                Rc.e eVar = (Rc.e) this.b;
                g.a aVar2 = eVar.f8271g;
                if (aVar2 != null && eVar.d != null) {
                    MiLiveMasterModule.this.getZoomManager().d1();
                    V3.e1.impl().ifPresent(new V3.i1(28));
                    break;
                }
                break;
            case 9:
                ((FragmentFilmDreamProcess) this.b).f14193h0 = false;
                break;
            case 10:
                ((FragmentTimeBackflowProcess) this.b).f14246e0 = false;
                break;
            case 11:
                ((StreetModule) this.b).lambda$onCaptureStart$5();
                break;
            case 12:
                ((DollyZoomModule) this.b).lambda$setOrientationParameter$12();
                break;
            case 13:
                ((TimeFreezeModule) this.b).onActionStop();
                break;
            case 14:
                ((View) this.b).sendAccessibilityEvent(128);
                break;
            case 15:
                IDMBase$mConnection$1.m40onBindingDied$lambda5((IDMBase) this.b);
                break;
            case 16:
                FragmentVVProcess.ie((FragmentVVProcess) this.b);
                break;
            case 17:
                int i10 = DiagnoseActivity.f18591f;
                DiagnoseActivity diagnoseActivity = (DiagnoseActivity) this.b;
                if (!diagnoseActivity.isFinishing()) {
                    diagnoseActivity.finish();
                }
                break;
            case 18:
                ((CinemasterModule) this.b).lambda$new$10();
                break;
            case 19:
                gd.g gVar = (gd.g) this.b;
                if (gVar.f22261u) {
                    gVar.k(true);
                    Hg.g.F(gVar.f22247g, true, false);
                    gVar.f22248h.setIsAllowInput(false);
                } else {
                    gVar.k(false);
                    gVar.f22261u = true;
                }
                if (!Tc.t.a(gVar.f22262w) || gVar.f22251k == null) {
                    gVar.h();
                } else if (!gVar.g() && ((effectMediaPlayer = gVar.f22251k) == null || effectMediaPlayer.GetPreViewStatus() != PreViewStatus.PreViewPaused)) {
                    gVar.f22251k.StartPreView();
                    gVar.f22251k.SetPlayLoop(true);
                } else {
                    Log.d("MIMOJI_GifMediaPlayer", "startPreview fail : ", new Object[0]);
                }
                break;
            case 20:
                Context context = (Context) this.b;
                if (((TelephonyManager) context.getSystemService(be.d)).getSimState() == 5) {
                    Country countryDetectCountry = ((CountryDetector) context.getApplicationContext().getSystemService("country_detector")).detectCountry();
                    C2797b.f22988d0 = countryDetectCountry != null ? countryDetectCountry.getCountryIso() : null;
                }
                break;
            case 21:
                C2847b c2847b = (C2847b) this.b;
                c2847b.d.removeCallbacksAndMessages(c2847b);
                if (!c2847b.isDone()) {
                    c2847b.completeExceptionally(new TimeoutException());
                }
                break;
            case 22:
                ArrayList arrayList = OtherSettingFragments.f14599f0;
                OtherSettingFragments otherSettingFragments = (OtherSettingFragments) this.b;
                AlertDialog alertDialog = otherSettingFragments.f14575a0;
                if (alertDialog != null) {
                    alertDialog.dismiss();
                    otherSettingFragments.f14575a0 = null;
                }
                break;
            default:
                StreamTextureView streamTextureView = ((C3706c) this.b).f30314o;
                if (streamTextureView != null) {
                    streamTextureView.onMaxConnectionsReached();
                }
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ U3(Object obj, int i10) {
        this.f175a = i10;
        this.b = obj;
    }
}
