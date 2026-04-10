package A3;

import Ab.a;
import android.animation.TimeInterpolator;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.HardwareBuffer;
import android.hardware.camera2.CameraDevice;
import android.net.Uri;
import android.opengl.GLES20;
import android.text.TextUtils;
import android.util.Size;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.Data;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.android.camera.module.DollyZoomModule;
import com.android.camera.module.FilmDreamModule;
import com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.dollyzoomprocess.MediaEffectCamera;
import com.xiaomi.gl.MIGL;
import com.xiaomi.milab.filtersdk.CandySDK;
import com.xiaomi.milive.data.MusicItem;
import com.xiaomi.milive.music.FragmentLiveBaseMusic;
import com.xiaomi.onetrack.OneTrack;
import com.xiaomi.renderengine.log.LogRE;
import com.xiaomi.texture.jni.JniGraphicBuffer;
import ec.C2266a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import miuix.miuixbasewidget.widget.FilterSortView;
import miuix.recyclerview.widget.TileItemAnimator;
import o5.C3090f;
import o5.InterfaceC3094j;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class R0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f568a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f569c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ R0(int i10, Object obj, Object obj2) {
        this.f568a = i10;
        this.b = obj;
        this.f569c = obj2;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView.b(com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView, android.graphics.SurfaceTexture):void */
    /* JADX WARN: Removed duplicated region for block: B:100:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02e7  */
    /* JADX WARN: Type inference failed for: r0v34, types: [com.android.camera.module.BaseModule, o5.j] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i10;
        Ce.b bVar;
        V0.g gVar;
        int i11;
        int i12;
        C2266a c2266a;
        V0.g gVar2;
        int i13;
        com.android.camera.effect.renders.p lVar;
        int i14;
        int i15;
        int[] iArr;
        int i16;
        switch (this.f568a) {
            case 0:
                V0 v02 = (V0) this.b;
                v02.getClass();
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.f569c;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                    v02.f605q = null;
                }
                break;
            case 1:
                Be.k kVar = (Be.k) this.b;
                kVar.getClass();
                StringBuilder sb2 = new StringBuilder("Add inner global renderer ");
                Me.t tVar = (Me.t) this.f569c;
                sb2.append(tVar);
                sb2.append(" isFirst false");
                LogRE.d("PreviewRenderEngine", sb2.toString());
                ArrayList arrayList = kVar.f1125C;
                if (!arrayList.contains(tVar)) {
                    arrayList.add(tVar);
                    tVar.b(kVar);
                }
                break;
            case 2:
                TimeInterpolator timeInterpolator = TileItemAnimator.f26455l;
                TileItemAnimator tileItemAnimator = (TileItemAnimator) this.b;
                tileItemAnimator.getClass();
                ArrayList arrayList2 = (ArrayList) this.f569c;
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    RecyclerView.ViewHolder viewHolder = ((TileItemAnimator.b) it.next()).f26468a;
                    View view = viewHolder.itemView;
                    ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                    tileItemAnimator.f26462i.add(viewHolder);
                    viewPropertyAnimatorAnimate.translationX(0.0f);
                    viewPropertyAnimatorAnimate.translationY(0.0f);
                    viewPropertyAnimatorAnimate.setInterpolator(TileItemAnimator.f26456m);
                    viewPropertyAnimatorAnimate.scaleX(1.0f).scaleY(1.0f).setDuration(tileItemAnimator.getMoveDuration()).setListener(new Bi.d(view, viewPropertyAnimatorAnimate, viewHolder, tileItemAnimator)).start();
                }
                arrayList2.clear();
                tileItemAnimator.f26459f.remove(arrayList2);
                break;
            case 3:
                String str = (String) this.b;
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.f569c;
                if (Fb.b.d != null && str != null) {
                    OneTrack oneTrack = Fb.b.d;
                    kotlin.jvm.internal.l.c(oneTrack);
                    oneTrack.track(str, linkedHashMap);
                    break;
                }
                break;
            case 4:
                FragmentLiveBaseMusic fragmentLiveBaseMusic = (FragmentLiveBaseMusic) this.b;
                if (fragmentLiveBaseMusic.f19197k.f8094j == 11) {
                    long j10 = fragmentLiveBaseMusic.f19198l;
                    MusicItem musicItem = (MusicItem) this.f569c;
                    fragmentLiveBaseMusic.Td(musicItem, j10);
                    fragmentLiveBaseMusic.mf(musicItem);
                } else {
                    fragmentLiveBaseMusic.e.removeCallbacksAndMessages(null);
                }
                break;
            case 5:
                V0.h hVar = (V0.h) this.b;
                V0.e eVar = (V0.e) this.f569c;
                if (eVar.f8877g.getWidth() == 0 || eVar.f8877g.getHeight() == 0) {
                    Locale locale = Locale.ENGLISH;
                    Log.e("YuvProcessor", A.B2.e(eVar.f8877g.getWidth(), eVar.f8877g.getHeight(), "yuv image is broken width ", " height "), new Object[0]);
                } else {
                    HardwareBuffer hardwareBuffer = eVar.f8875c;
                    Oe.b bVar2 = new Oe.b();
                    bVar2.b = 0;
                    Qe.a aVar = new Qe.a();
                    aVar.b = 0;
                    aVar.f8101a = hardwareBuffer;
                    bVar2.f6270c = aVar;
                    eVar.e = bVar2;
                    int iGlGenTextures = MIGL.glGenTextures("ProgramUtil");
                    GLES20.glBindTexture(36197, iGlGenTextures);
                    GLES20.glTexParameteri(36197, 10241, 9728);
                    GLES20.glTexParameteri(36197, Data.MAX_DATA_BYTES, 9728);
                    GLES20.glTexParameteri(36197, 10242, 33071);
                    GLES20.glTexParameteri(36197, 10243, 33071);
                    aVar.b = iGlGenTextures;
                    aVar.f8102c = JniGraphicBuffer.bindTexId(aVar.f8101a, iGlGenTextures, 36197);
                    int i17 = ((Qe.a) bVar2.f6270c).b;
                    int[] iArr2 = new int[1];
                    GLES20.glGenFramebuffers(1, iArr2, 0);
                    GLES20.glBindFramebuffer(36160, iArr2[0]);
                    GLES20.glFramebufferTexture2D(36160, 36064, 36197, i17, 0);
                    GLES20.glBindFramebuffer(36160, 0);
                    bVar2.b = iArr2[0];
                    V0.b bVar3 = eVar.f8874a;
                    boolean z4 = bVar3.b == P0.d.f6481y && bVar3.f8856c == P0.d.f6479w && bVar3.e == P0.d.f6464V && bVar3.f8858g == P0.d.f6465W && bVar3.f8860i == P0.d.f6466Y;
                    boolean z7 = bVar3.f8855a == null;
                    if (!z4 || !z7) {
                        ArrayList<String> arrayList3 = eVar.f8885o;
                        ArrayList<Bitmap> arrayList4 = eVar.f8883m;
                        boolean z10 = eVar.d;
                        if (arrayList4 != null && !arrayList4.isEmpty()) {
                            CandySDK candySDK = new CandySDK(z10 ? 9 : 10);
                            String str2 = "CopyInput@" + arrayList3.get(0);
                            candySDK.i(str2);
                            int[] iArrB = candySDK.b(str2);
                            for (int i18 = 0; i18 < arrayList4.size(); i18++) {
                                candySDK.f(iArrB[i18], arrayList4.get(i18));
                            }
                            candySDK.c(eVar.f8875c, new float[]{0.0f, 0.0f, eVar.f8877g.getWidth(), eVar.f8877g.getHeight()});
                            candySDK.e();
                        }
                        if (arrayList3 != null && arrayList3.size() > 1) {
                            CandySDK candySDK2 = new CandySDK(z10 ? 9 : 10);
                            candySDK2.a((String) H2.f(1, arrayList3));
                            candySDK2.c(eVar.f8875c, new float[]{0.0f, 0.0f, eVar.f8877g.getWidth(), eVar.f8877g.getHeight()});
                            candySDK2.e();
                        }
                    }
                    new V0.a(hVar).a(eVar, false);
                    new V0.a(hVar).a(eVar, true);
                    V0.g gVar3 = new V0.g();
                    gVar3.f8904a = eVar;
                    V0.f fVar = eVar.b;
                    if (fVar.f8895m) {
                        boolean z11 = fVar.e;
                        int i19 = eVar.f8880j;
                        if (z11) {
                            com.android.camera.effect.renders.p pVar = hVar.d;
                            if (z11) {
                                H.m mVar = fVar.f8898p;
                                if (mVar == null) {
                                    Log.d("WaterMarkUtil", "punchInWaterMark WatermarkItem is null", new Object[0]);
                                } else {
                                    Bitmap bitmap = mVar.f3234m;
                                    if (bitmap == null || bitmap.isRecycled()) {
                                        gVar2 = gVar3;
                                        i13 = i19;
                                        Log.d("WaterMarkUtil", "punchInWaterMark bitmap is null", new Object[0]);
                                        lVar = null;
                                        hVar.d = lVar;
                                        if (lVar != null) {
                                            ec.b bVar4 = fVar.f8891i;
                                            V0.g.b(eVar);
                                            bVar4.getClass();
                                            fVar.f8891i.getClass();
                                            Size size = eVar.f8877g;
                                            com.android.camera.effect.renders.p pVar2 = hVar.d;
                                            boolean zA = eVar.a();
                                            int iAbs = Math.abs(size.getWidth() - size.getHeight());
                                            int width = size.getWidth();
                                            int height = size.getHeight();
                                            if (pVar2 != null) {
                                                boolean z12 = pVar2.d;
                                                iArr = new int[]{pVar2.d(), pVar2.a(), pVar2.b(), pVar2.c()};
                                                StringBuilder sb3 = new StringBuilder("PunchInWatermarkLocation: rotation = ");
                                                i14 = i13;
                                                sb3.append(i14);
                                                sb3.append(", isLTR = ");
                                                sb3.append(z12);
                                                sb3.append(", watermarkRange = ");
                                                Log.d("WaterMarkUtil", V1.A.g(sb3, iArr), new Object[0]);
                                                i15 = 4;
                                            } else {
                                                i14 = i13;
                                                i15 = 4;
                                                iArr = null;
                                            }
                                            int[] iArr3 = new int[i15];
                                            if (i14 == 0) {
                                                if (iArr != null) {
                                                    i16 = 0;
                                                    iArr3[0] = iArr[2];
                                                    iArr3[1] = (height - iArr[1]) - iArr[3];
                                                    iArr3[2] = iArr[0];
                                                    iArr3[3] = iArr[1];
                                                }
                                                Log.d("WaterMarkUtil", V1.A.g(new StringBuilder("getWatermarkPunchInRange before watermarkRange = "), iArr3), new Object[i16]);
                                                iArr3[i16] = Math.max(iArr3[i16], i16);
                                                iArr3[1] = Math.max(iArr3[1], i16);
                                                D5.f.a(width, height, iArr3);
                                                iArr3[i16] = (iArr3[i16] / 2) * 2;
                                                iArr3[1] = (iArr3[1] / 2) * 2;
                                                iArr3[2] = (iArr3[2] / 4) * 4;
                                                iArr3[3] = (iArr3[3] / 4) * 4;
                                                Log.d("WaterMarkUtil", V1.A.g(new StringBuilder("getWatermarkPunchInRange after watermarkRange = "), iArr3), new Object[0]);
                                                Rect rectI = Ec.a.i(iArr3);
                                                if (zA) {
                                                }
                                                gVar2.d(rectI);
                                                V0.g.c(eVar, hVar.d, rectI);
                                            } else if (i14 != 90) {
                                                if (i14 == 180) {
                                                    i16 = 0;
                                                    if (iArr != null) {
                                                        iArr3[0] = (width - iArr[0]) - iArr[2];
                                                        iArr3[1] = iArr[3];
                                                        iArr3[2] = iArr[0];
                                                        iArr3[3] = iArr[1];
                                                    }
                                                } else if (i14 == 270 && iArr != null) {
                                                    i16 = 0;
                                                    iArr3[0] = iArr[3];
                                                    iArr3[1] = iArr[2];
                                                    iArr3[2] = iArr[1];
                                                    iArr3[3] = iArr[0];
                                                } else {
                                                    i16 = 0;
                                                }
                                                Log.d("WaterMarkUtil", V1.A.g(new StringBuilder("getWatermarkPunchInRange before watermarkRange = "), iArr3), new Object[i16]);
                                                iArr3[i16] = Math.max(iArr3[i16], i16);
                                                iArr3[1] = Math.max(iArr3[1], i16);
                                                D5.f.a(width, height, iArr3);
                                                iArr3[i16] = (iArr3[i16] / 2) * 2;
                                                iArr3[1] = (iArr3[1] / 2) * 2;
                                                iArr3[2] = (iArr3[2] / 4) * 4;
                                                iArr3[3] = (iArr3[3] / 4) * 4;
                                                Log.d("WaterMarkUtil", V1.A.g(new StringBuilder("getWatermarkPunchInRange after watermarkRange = "), iArr3), new Object[0]);
                                                Rect rectI2 = Ec.a.i(iArr3);
                                                if (zA) {
                                                    if (i14 == 0 || i14 == 90) {
                                                        rectI2.offset((-iAbs) / 2, 0);
                                                    } else if (i14 == 180 || i14 == 270) {
                                                        rectI2.offset(iAbs / 2, 0);
                                                    }
                                                }
                                                gVar2.d(rectI2);
                                                V0.g.c(eVar, hVar.d, rectI2);
                                            } else {
                                                i16 = 0;
                                                if (iArr != null) {
                                                    iArr3[0] = (width - iArr[1]) - iArr[3];
                                                    int i20 = iArr[0];
                                                    iArr3[1] = (height - i20) - iArr[2];
                                                    iArr3[2] = iArr[1];
                                                    iArr3[3] = i20;
                                                    i16 = 0;
                                                }
                                                Log.d("WaterMarkUtil", V1.A.g(new StringBuilder("getWatermarkPunchInRange before watermarkRange = "), iArr3), new Object[i16]);
                                                iArr3[i16] = Math.max(iArr3[i16], i16);
                                                iArr3[1] = Math.max(iArr3[1], i16);
                                                D5.f.a(width, height, iArr3);
                                                iArr3[i16] = (iArr3[i16] / 2) * 2;
                                                iArr3[1] = (iArr3[1] / 2) * 2;
                                                iArr3[2] = (iArr3[2] / 4) * 4;
                                                iArr3[3] = (iArr3[3] / 4) * 4;
                                                Log.d("WaterMarkUtil", V1.A.g(new StringBuilder("getWatermarkPunchInRange after watermarkRange = "), iArr3), new Object[0]);
                                                Rect rectI22 = Ec.a.i(iArr3);
                                                if (zA) {
                                                }
                                                gVar2.d(rectI22);
                                                V0.g.c(eVar, hVar.d, rectI22);
                                            }
                                        }
                                    } else {
                                        int[] iArrB2 = D5.f.b(fVar.f8886a, mVar);
                                        if (Arrays.stream(iArrB2).allMatch(new D5.e(0))) {
                                            Log.d("WaterMarkUtil", V1.A.g(new StringBuilder("punchInWaterMark location is "), iArrB2), new Object[0]);
                                        } else {
                                            int width2 = eVar.f8877g.getWidth();
                                            int height2 = eVar.f8877g.getHeight();
                                            float[] fArrD = D5.f.d(width2, height2, eVar.f8884n);
                                            ec.b bVar5 = fVar.f8891i;
                                            ec.e eVar2 = bVar5.f21666g;
                                            int iHashCode = bitmap.hashCode();
                                            int i21 = eVar.f8880j;
                                            C2266a c2266a2 = new C2266a(iHashCode, i21);
                                            if (pVar == null || !c2266a2.equals(pVar.e)) {
                                                gVar2 = gVar3;
                                                i13 = i19;
                                                lVar = new com.android.camera.effect.renders.l(bitmap, width2, height2, i21, eVar2, fArrD, bVar5.b, bVar5.f21664c, iArrB2, fVar.f8899q, fVar.f8900r);
                                                lVar.e = c2266a2;
                                            } else {
                                                Log.d("WaterMarkUtil", "getPunchInWaterMark: from cache...", new Object[0]);
                                                gVar2 = gVar3;
                                                i13 = i19;
                                                lVar = pVar;
                                            }
                                            hVar.d = lVar;
                                            if (lVar != null) {
                                            }
                                        }
                                    }
                                }
                            } else {
                                Log.d("WaterMarkUtil", "punchInWaterMark not show", new Object[0]);
                            }
                            gVar2 = gVar3;
                            i13 = i19;
                            lVar = null;
                            hVar.d = lVar;
                            if (lVar != null) {
                            }
                        } else {
                            com.android.camera.effect.renders.p aVar2 = hVar.b;
                            boolean z13 = fVar.d;
                            int i22 = eVar.f8881k;
                            if (z13 || fVar.f8888f) {
                                ec.b bVar6 = fVar.f8891i;
                                E5.c cVar = fVar.f8892j;
                                int width3 = eVar.f8877g.getWidth();
                                int height3 = eVar.f8877g.getHeight();
                                if (eVar.a()) {
                                    width3 = Math.min(width3, height3);
                                    height3 = width3;
                                }
                                ec.e eVar3 = bVar6.e;
                                if (eVar3 == null) {
                                    eVar3 = ec.e.f21672f;
                                }
                                int i23 = ((360 - i22) + i19) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
                                if (fVar.f8889g) {
                                    gVar = gVar3;
                                    i12 = i19;
                                    i11 = i22;
                                    c2266a = new C2266a(width3, height3, i23, bVar6.d, bVar6.b, bVar6.f21664c, eVar.a(), fVar.f8890h, eVar3);
                                } else {
                                    gVar = gVar3;
                                    i11 = i22;
                                    i12 = i19;
                                    c2266a = new C2266a(width3, height3, i23, eVar3, bVar6.d, bVar6.b, bVar6.f21664c, eVar.a());
                                }
                                if (aVar2 == null || !c2266a.equals(aVar2.e)) {
                                    Log.i("WaterMarkUtil", "getDeviceWaterMark: create new, mHasFrontWaterMark=" + fVar.f8888f + ", mHasDualWaterMark=" + fVar.d, new Object[0]);
                                    boolean z14 = fVar.d;
                                    aVar2 = ((z14 || fVar.f8888f) && fVar.f8889g) ? new G5.a(width3, height3, i23, bVar6.b, bVar6.f21664c, fVar.f8890h, cVar) : z14 ? new E5.a(width3, height3, i23, bVar6.d, bVar6.b, bVar6.f21664c, eVar3, cVar, fVar.f8902t) : fVar.f8888f ? new E5.a(width3, height3, i23, "", bVar6.b, bVar6.f21664c, eVar3, cVar, fVar.f8902t) : null;
                                    if (aVar2 != null) {
                                        aVar2.e = c2266a;
                                    }
                                } else {
                                    Log.d("WaterMarkUtil", "getDeviceWaterMark: from cache, mHasFrontWaterMark=" + fVar.f8888f + ", mHasDualWaterMark=" + fVar.d, new Object[0]);
                                }
                            } else {
                                gVar = gVar3;
                                i11 = i22;
                                i12 = i19;
                                aVar2 = null;
                            }
                            hVar.b = aVar2;
                            com.android.camera.effect.renders.p bVar7 = hVar.f8906c;
                            String str3 = fVar.f8887c;
                            if (TextUtils.isEmpty(str3) || fVar.f8889g) {
                                bVar7 = null;
                            } else {
                                ec.b bVar8 = fVar.f8891i;
                                int width4 = eVar.f8877g.getWidth();
                                int height4 = eVar.f8877g.getHeight();
                                if (eVar.a()) {
                                    width4 = Math.min(width4, height4);
                                    height4 = width4;
                                }
                                ec.e eVar4 = bVar8.f21665f;
                                if (eVar4 == null) {
                                    eVar4 = ec.e.f21674h;
                                }
                                int i24 = ((360 - i11) + i12) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
                                C2266a c2266a3 = new C2266a(width4, height4, i24, eVar4, fVar.f8887c, bVar8.b, bVar8.f21664c, eVar.a());
                                if (bVar7 == null || !c2266a3.equals(bVar7.e)) {
                                    bVar7 = new E5.b(width4, height4, i24, eVar4, str3, bVar8.b, bVar8.f21664c, fVar.f8902t);
                                    bVar7.e = c2266a3;
                                } else {
                                    Log.d("WaterMarkUtil", "getTimeWaterMark: from cache...", new Object[0]);
                                }
                            }
                            hVar.f8906c = bVar7;
                            ec.b bVar9 = fVar.f8891i;
                            V0.g.b(eVar);
                            bVar9.getClass();
                            fVar.f8891i.getClass();
                            fVar.f8891i.getClass();
                            Size size2 = eVar.f8877g;
                            gVar.d(V0.g.a(size2, hVar.b, hVar.f8906c, eVar.f8880j, eVar.a(), fVar.f8889g));
                            V0.g.c(eVar, hVar.f8906c, V0.g.a(size2, null, hVar.f8906c, eVar.f8880j, eVar.a(), false));
                            V0.g.c(eVar, hVar.b, V0.g.a(size2, hVar.b, null, eVar.f8880j, eVar.a(), fVar.f8889g));
                        }
                    }
                    Oe.b bVar10 = eVar.e;
                    Qe.a aVar3 = (Qe.a) bVar10.f6270c;
                    if (aVar3 != null) {
                        long j11 = aVar3.f8102c;
                        if (j11 != 0) {
                            JniGraphicBuffer.releaseEglImageKHR(j11);
                        }
                        aVar3.f8101a = null;
                        int i25 = aVar3.b;
                        if (i25 > 0) {
                            MIGL.glDeleteTexture(i25, "MiTexture2D release");
                            i10 = 0;
                            aVar3.b = 0;
                        } else {
                            i10 = 0;
                        }
                        bVar10.f6270c = null;
                    } else {
                        i10 = 0;
                    }
                    int i26 = bVar10.b;
                    if (i26 > 0) {
                        GLES20.glDeleteFramebuffers(1, new int[]{i26}, i10);
                    }
                    bVar10.b = i10;
                    Ie.b bVarA = hVar.a();
                    Ce.c cVar2 = bVarA.f3757c;
                    if (cVar2 != null) {
                        cVar2.e();
                        bVar = null;
                        bVarA.f3757c = null;
                    } else {
                        bVar = null;
                    }
                    Ce.b bVar11 = hVar.e;
                    if (bVar11 != null) {
                        bVar11.e();
                        hVar.e = bVar;
                    }
                }
                break;
            case 6:
                a.C0001a c0001a = ((ca.f) this.b).f11757a;
                Log.d("CameraOpenObservable", "onDisconnected: cid = " + c0001a.f900c + ", listener = " + c0001a.hashCode(), new Object[0]);
                F3.k.c().getClass();
                CameraSchedulers.assertCameraSetupThread();
                Log.i("Camera2OpenManager", "onDisconnected: cid = " + ((CameraDevice) this.f569c).getId(), new Object[0]);
                break;
            case 7:
                ((DollyZoomModule) this.b).lambda$onInactive$8((MediaEffectCamera) this.f569c);
                break;
            case 8:
                FilmDreamModule.lambda$onNewUriArrived$7((String) this.b, (Uri) this.f569c);
                break;
            case 9:
                ((SphericalGLSurfaceView) this.b).lambda$onSurfaceTextureAvailable$1((SurfaceTexture) this.f569c);
                break;
            case 10:
                ((FilterSortView) this.b).f25768c.setLayoutParams((ConstraintLayout.LayoutParams) this.f569c);
                break;
            default:
                C3090f c3090f = (C3090f) this.b;
                ((BaseModule) this.f569c).onSurfaceChanged(c3090f.f27134r.getWidth(), c3090f.f27134r.getHeight());
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: o5.j */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ R0(C3090f c3090f, InterfaceC3094j interfaceC3094j) {
        this.f568a = 11;
        this.b = c3090f;
        this.f569c = (BaseModule) interfaceC3094j;
    }
}
