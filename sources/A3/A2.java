package A3;

import A.N2;
import Te.a;
import android.content.res.Resources;
import android.text.TextUtils;
import com.android.camera.ActivityBase;
import com.android.camera.log.Log;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import com.miui.camerainfra.rl.xx.ResourceLoader;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.microfilm.vlogpro.vp.FragmentVlogProProcess;
import com.xiaomi.milab.videosdk.XmsTextureView;
import com.xiaomi.milab.videosdk.XmsTimeline;
import com.xiaomi.milab.videosdk.XmsVideoClip;
import com.xiaomi.milab.videosdk.XmsVideoFilter;
import com.xiaomi.milab.videosdk.XmsVideoTrack;
import com.xiaomi.milive.data.EffectItem;
import com.xiaomi.utils.OpenGl3dUtils;
import java.io.File;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import s8.C3320a;
import w7.C3593b;
import w8.C3595a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class A2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f438a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f439c;
    public final /* synthetic */ Object d;

    public /* synthetic */ A2(int i10, Object obj, Object obj2, Object obj3) {
        this.f438a = i10;
        this.b = obj;
        this.f439c = obj2;
        this.d = obj3;
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // java.lang.Runnable
    public final void run() {
        XmsVideoTrack xmsVideoTrack;
        XmsTimeline xmsTimeline;
        int i10;
        Object obj = this.f439c;
        Object obj2 = this.b;
        Object obj3 = this.d;
        switch (this.f438a) {
            case 0:
                G2 g2 = (G2) obj2;
                g2.a1();
                Bg.l.u(CameraSchedulers.sMainThreadScheduler, new A.D(1, g2, (XmsTextureView) obj, (FragmentVlogProProcess) obj3));
                return;
            case 1:
                Oc.h hVar = (Oc.h) obj2;
                hVar.getClass();
                Te.a aVar = a.C0103a.f8632a;
                XmsTimeline xmsTimeline2 = aVar.d;
                String str = hVar.f6230a;
                if (xmsTimeline2 == null || (xmsVideoTrack = hVar.f6232b0) == null || xmsVideoTrack.getVideoClip(0) == null || !((xmsTimeline = aVar.e) == null || xmsTimeline.getStatus() == 0)) {
                    Log.w(str, "onEffectChanged:skip", new Object[0]);
                    return;
                }
                XmsVideoClip videoClip = hVar.f6232b0.getVideoClip(0);
                xmsTimeline2.stopPreview();
                videoClip.removeAllEffect();
                int trackIndex = hVar.f6232b0.getTrackIndex();
                hVar.f6236e0.removeAllClips();
                xmsTimeline2.removeVideoTrack(hVar.f6236e0);
                int iU = com.android.camera.data.data.h.U();
                int i11 = P0.d.f6467j;
                int i12 = iU & 65535;
                ActivityBase activityBase = (ActivityBase) obj;
                File file = null;
                if (i12 > 0 && i12 < W0.y.values().length) {
                    String str2 = W0.y.values()[i12].f9752c[0];
                    if (TextUtils.isEmpty(str2)) {
                        Log.w(str, "getCameraLutPath: empty", new Object[0]);
                    }
                    Log.d(str, N2.g("onCamera filter change: ", str2), new Object[0]);
                    int identifier = activityBase.getResources().getIdentifier(str2, "raw", activityBase.getPackageName());
                    if (identifier != 0) {
                        Resources resources = activityBase.getResources();
                        kotlin.jvm.internal.l.f(resources, "resources");
                        if (resources instanceof s8.d) {
                            resources = ((s8.d) resources).f28297a;
                        }
                        InputStream inputStreamOpenRawResource = resources.openRawResource(identifier);
                        try {
                            int iAvailable = inputStreamOpenRawResource.available();
                            InputStream inputStreamA = C3320a.a(resources).contains(Integer.valueOf(identifier)) ? ResourceLoader.a(inputStreamOpenRawResource) : inputStreamOpenRawResource;
                            String resourceEntryName = resources.getResourceEntryName(identifier);
                            kotlin.jvm.internal.l.c(resourceEntryName);
                            File fileB = C3595a.b(inputStreamA, resourceEntryName, iAvailable);
                            Eg.J.b(inputStreamOpenRawResource, null);
                            file = fileB;
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                Eg.J.b(inputStreamOpenRawResource, th2);
                                throw th3;
                            }
                        }
                    }
                }
                int iU2 = com.android.camera.data.data.h.U();
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.C1();
                File file2 = new File(OpenGl3dUtils.b(activityBase, Integer.valueOf((((f0.d0) Z.a.i().v(f0.d0.class)).A() == "18" ? P9.B.d(18, iU2) : P9.B.d(7, iU2)) & 4095)));
                if (file2.exists()) {
                    file = file2;
                }
                if (file != null && file.exists()) {
                    videoClip.appendVideoEffect("movit.filter.sdk.lut", file.getAbsolutePath());
                }
                EffectItem effectItem = (EffectItem) obj3;
                if (effectItem == null) {
                    xmsTimeline2.startPreview();
                    return;
                }
                if (effectItem.getType() != 3) {
                    String lut = effectItem.getLut();
                    if ((file == null || !file.exists()) && !TextUtils.isEmpty(lut) && H2.l(lut)) {
                        videoClip.appendVideoEffect("movit.filter.sdk.lut", lut);
                    }
                    String background = effectItem.getBackground();
                    String filter = effectItem.getFilter();
                    String bgParam = effectItem.getBgParam();
                    if (!TextUtils.isEmpty(filter)) {
                        videoClip.appendVideoEffect(filter, bgParam);
                    }
                    if (!TextUtils.isEmpty(background) && H2.l(background)) {
                        XmsVideoTrack xmsVideoTrackAppendVideoTrack = xmsTimeline2.appendVideoTrack();
                        hVar.f6236e0 = xmsVideoTrackAppendVideoTrack;
                        int trackIndex2 = xmsVideoTrackAppendVideoTrack.getTrackIndex();
                        XmsVideoClip xmsVideoClipAppendVideoClip = hVar.f6236e0.appendVideoClip(background, 0L, 60000L);
                        String bgLayout = effectItem.getBgLayout();
                        if (!TextUtils.isEmpty(bgLayout)) {
                            try {
                                xmsVideoClipAppendVideoClip.appendVideoEffect("movit.filter.sticker_anim", URLDecoder.decode(bgLayout, "utf-8"));
                            } catch (UnsupportedEncodingException e) {
                                Log.e(str, "onEffectChanged:error " + e.getMessage(), new Object[0]);
                            }
                        }
                        xmsVideoClipAppendVideoClip.setMute();
                        xmsVideoClipAppendVideoClip.setLoop(true);
                        xmsTimeline2.mixVideoTrack(trackIndex, trackIndex2, "movit.transition.blending", effectItem.getMixMode());
                        break;
                    }
                    xmsTimeline2.startPreview();
                    return;
                }
                XmsVideoFilter xmsVideoFilterAppendVideoEffect = videoClip.appendVideoEffect("movit.filter.kaleidoscope", "");
                String filter2 = effectItem.getFilter();
                String str3 = Oc.a.f6183a;
                filter2.getClass();
                switch (filter2) {
                    case "1":
                        i10 = 5;
                        break;
                    case "2":
                        i10 = 4;
                        break;
                    case "3":
                        i10 = 3;
                        break;
                    case "4":
                        i10 = 2;
                        break;
                    case "5":
                        i10 = 1;
                        break;
                    case "6":
                        i10 = 6;
                        break;
                    default:
                        i10 = 0;
                        break;
                }
                xmsVideoFilterAppendVideoEffect.setIntParam("kaleidoscope.mode", i10);
                xmsTimeline2.startPreview();
                return;
            default:
                ((CrashlyticsCore) obj2).lambda$setInternalKey$7((String) obj, (String) obj3);
                return;
        }
    }
}
