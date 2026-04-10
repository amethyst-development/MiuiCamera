package v3;

import A.P;
import A.R2;
import A3.C2;
import P5.AbstractC0984a;
import P5.C0998h;
import V3.a1;
import Xb.C1115e;
import Xb.I;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.hardware.camera2.TotalCaptureResult;
import android.location.Location;
import android.util.Size;
import b3.C1345e;
import com.android.camera.b;
import com.android.camera.effect.EffectController;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.K;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.bean.CloudWmAttribute;
import com.xiaomi.camera.rx.CameraSchedulers;
import f8.C2346a;
import f8.C2347b;
import j6.C2796a;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Optional;
import l4.C2877d;
import ma.C2972a;
import n9.C3012E;
import s0.C3294f;
import s3.C3305a;
import s3.InterfaceC3314j;
import v9.C3497a;
import w7.C3593b;

/* JADX INFO: renamed from: v3.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3459c implements AbstractC0984a.InterfaceC0086a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference<Camera2Module> f28946a;

    /* JADX INFO: renamed from: v3.c$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f28947a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f28948c;
        public final boolean d;

        public a(byte[] bArr, int i10, int i11, boolean z4) {
            this.f28947a = bArr;
            this.b = i10;
            this.f28948c = i11;
            this.d = z4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Log.d("Camera2Module", "JpegThumbnailRunnable run", new Object[0]);
            C3459c.this.d(this.f28947a, this.b, this.f28948c, true, this.d);
        }
    }

    @Override // P5.AbstractC0984a.InterfaceC0086a
    public final void a(long j10) {
        Log.d("Camera2Module", V1.A.c(j10, "anchor frame as thumbnail success "), new Object[0]);
    }

    @Override // P5.AbstractC0984a.InterfaceC0086a
    public final void b(byte[] bArr, int i10, int i11, boolean z4, C3497a c3497a) {
        if (bArr == null) {
            LogK.i("Camera2Module", "saveJpegAsThumbnail: jpeg data is null");
            return;
        }
        Camera2Module camera2Module = this.f28946a.get();
        if (camera2Module == null) {
            return;
        }
        if (c3497a != null) {
            c3497a.a(new a(bArr, i10, i11, z4), new C2(camera2Module, 20), CameraSchedulers.sCameraWorkScheduler);
        } else {
            d(bArr, i10, i11, true, z4);
        }
    }

    @Override // P5.AbstractC0984a.InterfaceC0086a
    public final void c(Bitmap bitmap, int i10, int i11, boolean z4) {
        d(bitmap, i10, i11, false, z4);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r42v0, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0586  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0220  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <T> void d(T t10, int i10, int i11, boolean z4, boolean z7) {
        P9.o oVar;
        int i12;
        int i13;
        int iU;
        a6.e eVar;
        boolean z10;
        int i14;
        boolean z11;
        int i15;
        int i16;
        int i17;
        String str;
        int i18;
        boolean z12;
        int i19;
        byte[] bArrF;
        int i20;
        int i21;
        byte[] bArr;
        int i22;
        boolean z13;
        byte[] bArr2;
        CloudWmAttribute cloudWmAttribute;
        K moduleCallback;
        boolean z14;
        P9.p pVar;
        P9.o value;
        Log.d("Camera2Module", "E: do save thumbnail", new Object[0]);
        Camera2Module camera2Module = this.f28946a.get();
        if (camera2Module == null) {
            Log.w("Camera2Module", "Module is NULL when save thumbnail", new Object[0]);
            return;
        }
        InterfaceC3314j cameraManager = camera2Module.getCameraManager();
        if (cameraManager.r() == null) {
            Log.w("Camera2Module", "Camera2Device is NULL when save thumbnail", new Object[0]);
            return;
        }
        Optional<a1> optionalImpl = a1.impl();
        if (!optionalImpl.isPresent()) {
            Log.w("Camera2Module", "TimeBurstProtocol is NULL when save thumbnail", new Object[0]);
            return;
        }
        boolean z15 = (cameraManager.x0() || C3294f.t() || C3294f.w()) && z4 == camera2Module.isFrontMirror();
        boolean zT = com.android.camera.data.data.j.T();
        String strB = cameraManager.N().f6521a.b();
        com.android.camera.b bVar = b.c.f12763a;
        if (bVar.a() != null) {
            P9.r rVarC = bVar.a().c();
            if (rVarC != null) {
                synchronized (rVarC.f7882m) {
                    try {
                        for (Map.Entry<Long, P9.o> entry : rVarC.f7880k.entrySet()) {
                            String str2 = entry.getValue().f7786q;
                            if (str2 != null && str2.equals(strB)) {
                                value = entry.getValue();
                            }
                        }
                    } finally {
                    }
                }
                oVar = value;
            } else {
                Log.w("LocalParallelService", "getParallelTaskData: null processor", new Object[0]);
            }
            value = null;
            oVar = value;
        } else {
            oVar = null;
        }
        int i23 = (oVar == null || (pVar = oVar.f7788r) == null) ? -1 : pVar.f7861v;
        a1 a1Var = optionalImpl.get();
        boolean z16 = cameraManager.N().f6521a.f6549A1;
        if (i23 == -1) {
            i23 = ((C3305a) camera2Module.getAppStateMgr()).f28147c;
        }
        int iSg = a1Var.Sg(i23, z16);
        int iH = EffectController.q().h();
        int iK = EffectController.q().k();
        int iN = EffectController.q().n();
        EffectController.z(EffectController.q().d);
        int iU2 = EffectController.q().u();
        P9.o oVar2 = oVar;
        int iF = EffectController.q().f();
        int iE = EffectController.q().e();
        boolean zX = com.android.camera.data.data.v.x(camera2Module.getModuleIndex());
        if (z4 && zX) {
            i12 = iU2;
            i13 = iK;
            boolean z17 = camera2Module.mLightFilterId != P0.d.f6479w;
            iU = Ag.c.u(cameraManager.G0(), iSg, 90);
            if (z15 && z4) {
                iU = (iU + 180) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
            }
            int i24 = iU;
            a6.e eVar2 = new a6.e(cameraManager.N().f6521a.f6679g.getWidth(), cameraManager.N().f6521a.f6679g.getHeight(), iSg, i24);
            if (t10 instanceof byte[]) {
                eVar = eVar2;
                z10 = z17;
                i14 = i24;
                z11 = zT;
                boolean z18 = z15;
                i15 = iN;
                i16 = i12;
                int i25 = i13;
                i17 = iH;
                str = strB;
                if (t10 instanceof Bitmap) {
                    int priority = Thread.currentThread().getPriority();
                    Thread.currentThread().setPriority(10);
                    Bitmap bitmapB = (Bitmap) t10;
                    Camera2Module camera2Module2 = this.f28946a.get();
                    if (camera2Module2 == null) {
                        i20 = priority;
                        i18 = i25;
                    } else {
                        if (z10) {
                            i20 = priority;
                            i18 = i25;
                        } else {
                            LogK.i("Camera2Module", "saveBitmapAsThumbnail: crop bitmap now");
                            boolean zX2 = com.android.camera.data.data.v.x(camera2Module2.getModuleIndex());
                            i20 = priority;
                            i18 = i25;
                            bitmapB = r9.e.b(bitmapB, z18, iSg, z11, zX2, z4);
                        }
                        if (bitmapB == null) {
                            LogK.w("Camera2Module", "saveBitmapAsThumbnail: bitmap is null");
                        } else {
                            R2 r22 = R2.NORMAL;
                            byte[] bArrF2 = C1115e.f(87, bitmapB);
                            if (bArrF2.length == 0) {
                                LogK.w("Camera2Module", "saveBitmapAsThumbnail: jpeg data is null");
                            } else {
                                bArrF = bArrF2;
                                if (C3294f.f28108n) {
                                    z12 = z18;
                                } else {
                                    z12 = z18;
                                    if (z12) {
                                        i21 = iSg + 180;
                                    }
                                    Thread.currentThread().setPriority(i20);
                                    i19 = iSg;
                                    iSg = i21;
                                }
                                i21 = iSg;
                                Thread.currentThread().setPriority(i20);
                                i19 = iSg;
                                iSg = i21;
                            }
                        }
                    }
                    bArrF = null;
                    if (C3294f.f28108n) {
                    }
                    i21 = iSg;
                    Thread.currentThread().setPriority(i20);
                    i19 = iSg;
                    iSg = i21;
                } else {
                    i18 = i25;
                    z12 = z18;
                    i19 = iSg;
                    bArrF = null;
                }
            } else {
                bArrF = (byte[]) t10;
                if (!z17 && (z15 || zT || zX)) {
                    LogK.v("Camera2Module", "saveJpegAsThumbnail: decode bitmap now");
                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrF, 0, bArrF.length);
                    if (bitmapDecodeByteArray == null) {
                        LogK.w("Camera2Module", "saveJpegAsThumbnail: failed to decode bitmap");
                    } else if (this.f28946a.get() != null) {
                        i15 = iN;
                        eVar = eVar2;
                        i16 = i12;
                        z10 = z17;
                        i14 = i24;
                        i17 = iH;
                        i18 = i13;
                        str = strB;
                        z11 = zT;
                        z14 = z15;
                        Bitmap bitmapB2 = r9.e.b(bitmapDecodeByteArray, z15, iSg, zT, zX, z4);
                        if (bitmapB2 != null) {
                            R2 r23 = R2.NORMAL;
                            bArrF = C1115e.f(87, bitmapB2);
                        }
                    }
                    z10 = z17;
                    i14 = i24;
                    z11 = zT;
                    z14 = z15;
                    i15 = iN;
                    i16 = i12;
                    i18 = i13;
                    i17 = iH;
                    str = strB;
                    eVar = eVar2;
                    bArrF = null;
                } else {
                    eVar = eVar2;
                    z10 = z17;
                    i14 = i24;
                    z11 = zT;
                    z14 = z15;
                    i15 = iN;
                    i16 = i12;
                    i18 = i13;
                    i17 = iH;
                    str = strB;
                }
                i19 = i14;
                z12 = z14;
            }
            AbstractC0984a abstractC0984aR = cameraManager.r();
            if (bArrF != null || abstractC0984aR == null) {
            }
            D5.b.a().getClass();
            boolean z19 = !D5.b.b() && camera2Module.isWCGOn();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z19) {
                try {
                    C2347b c2347bC = C2346a.c(bArrF);
                    i22 = i19;
                    try {
                        C2877d.c(c2347bC, Jg.i.k());
                        byte[] bArrF3 = C2346a.f(c2347bC, bArrF);
                        if (bArrF3 != null) {
                            bArr2 = bArrF3;
                        } else {
                            bArr = bArrF;
                            try {
                                Log.e("ExifToolBuild", "write exif error, exifJpegData is null", new Object[0]);
                                bArr2 = bArr;
                            } catch (Exception unused) {
                                z13 = z12;
                                Log.d("Camera2Module", "writeImageWithExif error, return original jpeg", new Object[0]);
                                bArr2 = bArr;
                            }
                        }
                        z13 = z12;
                    } catch (Exception unused2) {
                        bArr = bArrF;
                    }
                } catch (Exception unused3) {
                    bArr = bArrF;
                    i22 = i19;
                }
                StringBuilder sbH = P.h("AnchorPreviewCallbackImpl#doSave, needIcc: ", " ,mode: ", z19);
                sbH.append(camera2Module.getModuleIndex());
                sbH.append(" ,isCvWaterMarkEnabled: ");
                D5.b.a().getClass();
                sbH.append(D5.b.b());
                sbH.append(" ,cost: ");
                sbH.append(System.currentTimeMillis() - jCurrentTimeMillis);
                Log.d("Camera2Module", sbH.toString(), new Object[0]);
                int pictureFormatSuitableForShot = camera2Module.getPictureFormatSuitableForShot(abstractC0984aR.s().f6635V0);
                StringBuilder sb2 = new StringBuilder("saveJpegOrBitmapAsThumbnail: isParallel = ");
                sb2.append(camera2Module.mParalManager.e);
                sb2.append(", shot2Gallery = ");
                sb2.append(camera2Module.mEnableShot2Gallery);
                sb2.append(", format = ");
                sb2.append(!C2796a.c(pictureFormatSuitableForShot) ? "HEIC" : "JPEG");
                sb2.append(", data = ");
                sb2.append(bArr2);
                sb2.append(", anchorFrame= ");
                sb2.append(z4);
                sb2.append(", noGaussian= ");
                sb2.append(z7);
                sb2.append(", filterId= ");
                sb2.append(i18);
                LogK.i("Camera2Module", sb2.toString());
                P9.o oVar3 = new P9.o(str, System.currentTimeMillis(), camera2Module.getImageModuleState().f28959y, abstractC0984aR.f6950a, -1);
                oVar3.f7734C = !camera2Module.mParalManager.e || camera2Module.mEnableShot2Gallery || camera2Module.mSupportAnchorFrame;
                oVar3.a(0, bArr2);
                oVar3.f7743M = z7;
                oVar3.f7755Y = z11;
                oVar3.f7768h = (TotalCaptureResult) abstractC0984aR.A();
                oVar3.f7754X = z10;
                Size size = new Size(i10, i11);
                Size size2 = new Size(i10, i11);
                Size size3 = new Size(i10, i11);
                P9.p pVar2 = new P9.p();
                pVar2.f7806C = "";
                R2 r24 = R2.NORMAL;
                pVar2.f7819Q = 87;
                pVar2.f7828Z = false;
                pVar2.f7830a0 = (byte) 0;
                pVar2.f7831b0 = false;
                pVar2.f7842i = size;
                pVar2.f7844j = size2;
                pVar2.f7812I = size3;
                pVar2.f7813J = pictureFormatSuitableForShot;
                boolean z20 = (C0998h.n3(cameraManager.getCapabilities()) || (C2796a.c(pictureFormatSuitableForShot) && com.android.camera.data.data.j.X() && C0998h.G0(cameraManager.getCapabilities()))) ? false : true;
                Location location = ((C3305a) camera2Module.getAppStateMgr()).f28160r;
                String strB2 = C1345e.b(Global.getApplication(), location);
                boolean zE = C1345e.e(Global.getApplication());
                pVar2.f7804A = z20;
                com.xiaomi.cam.watermark.b bVarA = C3012E.f26691a.a();
                C1345e.f(C2972a.d(location), strB2, zE);
                cloudWmAttribute = bVarA == null ? new CloudWmAttribute(bVarA.z(), bVarA.w()) : null;
                if (cloudWmAttribute == null) {
                    Log.d("Camera2Module", "item is null", new Object[0]);
                }
                pVar2.f7819Q = 87;
                pVar2.f7861v = iSg;
                pVar2.f7862w = i14;
                pVar2.f7863x = !I.b(Global.getContext());
                float f10 = ((C3305a) camera2Module.getAppStateMgr()).f28158p;
                pVar2.f7865z = ((C3305a) camera2Module.getAppStateMgr()).f28159q;
                pVar2.f7806C = C3012E.d();
                pVar2.f7805B = ((C3305a) camera2Module.getAppStateMgr()).f28160r;
                pVar2.f7807D = strB2;
                pVar2.f7808E = zE;
                pVar2.f7852n = i17;
                int i26 = i16;
                pVar2.f7854o = i26;
                pVar2.f7855p = iF;
                pVar2.f7856q = iE;
                pVar2.f7857r = EffectController.q().j(i26);
                pVar2.f7858s = EffectController.q().v(iF);
                pVar2.f7859t = EffectController.q().r(iE);
                pVar2.f7848l = i18;
                pVar2.f7850m = i15;
                a6.e eVar3 = eVar;
                pVar2.f7845j0 = eVar3.f10707c;
                pVar2.f7849l0 = eVar3.d;
                pVar2.f7826X = z4;
                pVar2.f7815M = camera2Module.getPictureInfo(true);
                pVar2.f7838g = z13;
                pVar2.f7840h = C3294f.z();
                pVar2.f7817O = Camera2Module.getTiltShiftMode();
                pVar2.f7810G = cameraManager.x0();
                pVar2.f7818P = camera2Module.mParalManager.c();
                D5.b.a().getClass();
                pVar2.f7829a = D5.b.b();
                pVar2.b = L9.r.a();
                pVar2.f7851m0 = cloudWmAttribute;
                pVar2.f7860u = i22;
                D5.b.a().getClass();
                pVar2.f7833c0 = D5.b.c();
                pVar2.f7834d0 = com.android.camera.data.data.o.G();
                pVar2.f7835e0 = Integer.parseInt(com.android.camera.data.data.v.e());
                pVar2.f7843i0 = camera2Module.getCaptureStartTime();
                pVar2.f7853n0 = r9.d.b();
                oVar3.f7788r = pVar2;
                oVar3.l(EffectController.q().c());
                if (oVar2 != null) {
                    oVar3.f7770i = oVar2.f7770i;
                }
                if (C3593b.C0436b.f29857a.B1()) {
                    oVar3.f7741J = true;
                }
                moduleCallback = camera2Module.getModuleCallback();
                if (moduleCallback != null) {
                    moduleCallback.L2().p(oVar3, null, null, null, null);
                }
                camera2Module.getImageModuleState().f28958C = L3.l.g().c("shot_create_thumbnail");
                Log.d("Camera2Module", "X: do save thumbnail", new Object[0]);
                return;
            }
            bArr = bArrF;
            i22 = i19;
            z13 = z12;
            bArr2 = bArr;
            StringBuilder sbH2 = P.h("AnchorPreviewCallbackImpl#doSave, needIcc: ", " ,mode: ", z19);
            sbH2.append(camera2Module.getModuleIndex());
            sbH2.append(" ,isCvWaterMarkEnabled: ");
            D5.b.a().getClass();
            sbH2.append(D5.b.b());
            sbH2.append(" ,cost: ");
            sbH2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            Log.d("Camera2Module", sbH2.toString(), new Object[0]);
            int pictureFormatSuitableForShot2 = camera2Module.getPictureFormatSuitableForShot(abstractC0984aR.s().f6635V0);
            StringBuilder sb22 = new StringBuilder("saveJpegOrBitmapAsThumbnail: isParallel = ");
            sb22.append(camera2Module.mParalManager.e);
            sb22.append(", shot2Gallery = ");
            sb22.append(camera2Module.mEnableShot2Gallery);
            sb22.append(", format = ");
            sb22.append(!C2796a.c(pictureFormatSuitableForShot2) ? "HEIC" : "JPEG");
            sb22.append(", data = ");
            sb22.append(bArr2);
            sb22.append(", anchorFrame= ");
            sb22.append(z4);
            sb22.append(", noGaussian= ");
            sb22.append(z7);
            sb22.append(", filterId= ");
            sb22.append(i18);
            LogK.i("Camera2Module", sb22.toString());
            P9.o oVar32 = new P9.o(str, System.currentTimeMillis(), camera2Module.getImageModuleState().f28959y, abstractC0984aR.f6950a, -1);
            oVar32.f7734C = !camera2Module.mParalManager.e || camera2Module.mEnableShot2Gallery || camera2Module.mSupportAnchorFrame;
            oVar32.a(0, bArr2);
            oVar32.f7743M = z7;
            oVar32.f7755Y = z11;
            oVar32.f7768h = (TotalCaptureResult) abstractC0984aR.A();
            oVar32.f7754X = z10;
            Size size4 = new Size(i10, i11);
            Size size22 = new Size(i10, i11);
            Size size32 = new Size(i10, i11);
            P9.p pVar22 = new P9.p();
            pVar22.f7806C = "";
            R2 r242 = R2.NORMAL;
            pVar22.f7819Q = 87;
            pVar22.f7828Z = false;
            pVar22.f7830a0 = (byte) 0;
            pVar22.f7831b0 = false;
            pVar22.f7842i = size4;
            pVar22.f7844j = size22;
            pVar22.f7812I = size32;
            pVar22.f7813J = pictureFormatSuitableForShot2;
            if (C0998h.n3(cameraManager.getCapabilities())) {
            }
            Location location2 = ((C3305a) camera2Module.getAppStateMgr()).f28160r;
            String strB22 = C1345e.b(Global.getApplication(), location2);
            boolean zE2 = C1345e.e(Global.getApplication());
            pVar22.f7804A = z20;
            com.xiaomi.cam.watermark.b bVarA2 = C3012E.f26691a.a();
            C1345e.f(C2972a.d(location2), strB22, zE2);
            if (bVarA2 == null) {
            }
            if (cloudWmAttribute == null) {
            }
            pVar22.f7819Q = 87;
            pVar22.f7861v = iSg;
            pVar22.f7862w = i14;
            pVar22.f7863x = !I.b(Global.getContext());
            float f102 = ((C3305a) camera2Module.getAppStateMgr()).f28158p;
            pVar22.f7865z = ((C3305a) camera2Module.getAppStateMgr()).f28159q;
            pVar22.f7806C = C3012E.d();
            pVar22.f7805B = ((C3305a) camera2Module.getAppStateMgr()).f28160r;
            pVar22.f7807D = strB22;
            pVar22.f7808E = zE2;
            pVar22.f7852n = i17;
            int i262 = i16;
            pVar22.f7854o = i262;
            pVar22.f7855p = iF;
            pVar22.f7856q = iE;
            pVar22.f7857r = EffectController.q().j(i262);
            pVar22.f7858s = EffectController.q().v(iF);
            pVar22.f7859t = EffectController.q().r(iE);
            pVar22.f7848l = i18;
            pVar22.f7850m = i15;
            a6.e eVar32 = eVar;
            pVar22.f7845j0 = eVar32.f10707c;
            pVar22.f7849l0 = eVar32.d;
            pVar22.f7826X = z4;
            pVar22.f7815M = camera2Module.getPictureInfo(true);
            pVar22.f7838g = z13;
            pVar22.f7840h = C3294f.z();
            pVar22.f7817O = Camera2Module.getTiltShiftMode();
            pVar22.f7810G = cameraManager.x0();
            pVar22.f7818P = camera2Module.mParalManager.c();
            D5.b.a().getClass();
            pVar22.f7829a = D5.b.b();
            pVar22.b = L9.r.a();
            pVar22.f7851m0 = cloudWmAttribute;
            pVar22.f7860u = i22;
            D5.b.a().getClass();
            pVar22.f7833c0 = D5.b.c();
            pVar22.f7834d0 = com.android.camera.data.data.o.G();
            pVar22.f7835e0 = Integer.parseInt(com.android.camera.data.data.v.e());
            pVar22.f7843i0 = camera2Module.getCaptureStartTime();
            pVar22.f7853n0 = r9.d.b();
            oVar32.f7788r = pVar22;
            oVar32.l(EffectController.q().c());
            if (oVar2 != null) {
            }
            if (C3593b.C0436b.f29857a.B1()) {
            }
            moduleCallback = camera2Module.getModuleCallback();
            if (moduleCallback != null) {
            }
            camera2Module.getImageModuleState().f28958C = L3.l.g().c("shot_create_thumbnail");
            Log.d("Camera2Module", "X: do save thumbnail", new Object[0]);
            return;
        }
        i12 = iU2;
        i13 = iK;
        iU = Ag.c.u(cameraManager.G0(), iSg, 90);
        if (z15) {
            iU = (iU + 180) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
        }
        int i242 = iU;
        a6.e eVar22 = new a6.e(cameraManager.N().f6521a.f6679g.getWidth(), cameraManager.N().f6521a.f6679g.getHeight(), iSg, i242);
        if (t10 instanceof byte[]) {
        }
        AbstractC0984a abstractC0984aR2 = cameraManager.r();
        if (bArrF != null) {
        }
    }
}
