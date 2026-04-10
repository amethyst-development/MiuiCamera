package P5;

import A.N2;
import A.R2;
import A.RunnableC0532a0;
import A.RunnableC0567h0;
import P5.AbstractC0984a;
import Xb.C1115e;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.location.Location;
import android.media.Image;
import android.media.ImageReader;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Size;
import androidx.annotation.Nullable;
import com.android.camera.effect.EffectController;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.google.android.play.core.splitinstall.model.SplitInstallErrorCode;
import com.iqiyi.android.qigsaw.core.splitreport.SplitInstallError;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import com.xiaomi.camera.imagecodec.ImagePool;
import com.xiaomi.camera.mivi.MIVICaptureManager;
import com.xiaomi.camera.mivi.mtk.OfflineImageDataZipper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.io.File;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.IntFunction;
import l0.C2862b;
import o0.C3074b;
import r9.C3232c;
import v9.C3497a;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class J0 extends AbstractC1013o0<P9.o> {

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final int f6779R = 1 << 1;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public volatile P9.o f6780B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public volatile Image f6781C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f6782D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public P9.o f6783E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f6784F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public String f6785G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public volatile boolean f6786H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public volatile long f6787I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public TotalCaptureResult f6788J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public volatile boolean f6789K;
    public int L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final int f6790M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final Object f6791N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final AtomicInteger f6792O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final a f6793P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final b f6794Q;

    public class a implements MIVICaptureManager.BgCallBackListener {
        public a() {
        }

        @Override // com.xiaomi.camera.mivi.MIVICaptureManager.BgCallBackListener
        public final void onCaptureCompleted(String str, long j10) {
            J0 j02 = J0.this;
            LogK.d(j02.f7441a, "onCaptureCompleted: 1 mPictureName: " + j02.f6785G + ", timestamp: " + j02.B());
            J0.this.y(J0.f6779R);
            J0 j03 = J0.this;
            AbstractC0984a.i iVar = j03.f7444g;
            if (iVar != null && j03.f6780B != null && !J0.this.f6780B.f7788r.f7831b0) {
                iVar.onAllHalFrameReceived();
            }
            J0.this.C();
        }

        @Override // com.xiaomi.camera.mivi.MIVICaptureManager.BgCallBackListener
        @JacocoForceIgnore
        public final void onCaptureFailed(String str, long j10, String str2) {
            G g2 = J0.this.b.f6871F;
            if (g2.f6521a.f6734r1) {
                g2.i(false);
            }
            if (J0.this.f6780B != null && J0.this.f6780B.e != -1) {
                long j11 = J0.this.f6780B.e;
                J0.x(J0.this, j11);
                OfflineImageDataZipper.getInstance().removeParallelTaskData(j11);
                J0 j02 = J0.this;
                j02.H(j02.b.f6887W, j11);
                J0 j03 = J0.this;
                j03.H(j03.b.f6886V, j11);
                Log.d(J0.this.f7441a, "onCaptureFailed:mMiCamera2QuickViewShotQueue.size = " + J0.this.b.f6887W.size(), new Object[0]);
                Log.d(J0.this.f7441a, "onCaptureFailed:mMiCamera2ShotQueue.size = " + J0.this.b.f6886V.size(), new Object[0]);
            }
            J0 j04 = J0.this;
            if (!j04.f6786H) {
                j04.f6786H = true;
                j04.b.z2(j04, false);
            }
            LogK.d(J0.this.f7441a, "onCaptureFailed: delete task with path: " + J0.this.f7449l);
            J0.this.z();
            C3074b c3074bB = C2862b.b();
            String str3 = J0.this.f7449l;
            int iB = r9.d.b();
            c3074bB.getClass();
            C3074b.C(iB, str3, str2);
            MIVICaptureManager.removeListener(str);
            MIVICaptureManager.removeJpegListener(j10, str);
        }
    }

    public class b implements MIVICaptureManager.JpegListener {
        public b() {
        }

        @Override // com.xiaomi.camera.mivi.MIVICaptureManager.JpegListener
        public final void onDataReady(long j10) {
            LogK.d(J0.this.f7441a, "onDataReady: timestamp=" + j10);
            J0.x(J0.this, j10);
            if (J0.this.f6780B != null) {
                J0 j02 = J0.this;
                j02.H(j02.b.f6886V, j02.f6780B.e);
                J0 j03 = J0.this;
                j03.H(j03.b.f6887W, j03.f6780B.e);
                LogK.d(J0.this.f7441a, "onDataReady:mMiCamera2QuickViewQueue.size = " + J0.this.b.f6887W.size() + " ,mMiCamera2ShotQueue.size = " + J0.this.b.f6886V.size());
            }
        }

        @Override // com.xiaomi.camera.mivi.MIVICaptureManager.JpegListener
        public final void onImageReceived(P9.o oVar, final byte[] bArr, final String str) {
            J0.this.f6787I = oVar.e;
            J0 j02 = J0.this;
            LogK.d(j02.f7441a, "Final picture onImageReceived: timestamp: " + j02.f6787I + ",type:" + str);
            if (str.equals("JPEG")) {
                MIVICaptureManager.removeJpegListener(oVar.f7759b0, oVar.f7753W);
                MIVICaptureManager.removeListener(oVar.f7753W);
            }
            J0 j03 = J0.this;
            if (j03.f7455r != null) {
                J0.this.f7455r.a(new Runnable() { // from class: P5.K0
                    @Override // java.lang.Runnable
                    public final void run() {
                        J0.w(J0.this, bArr, str);
                    }
                }, new RunnableC0567h0(this, 8), (Looper.myLooper() == null || Looper.getMainLooper() == Looper.myLooper()) ? null : AndroidSchedulers.from(Looper.myLooper()));
            } else {
                J0.w(j03, bArr, str);
            }
            J0 j04 = J0.this;
            int i10 = j04.L + 1;
            j04.L = i10;
            if (oVar.f7733B <= 1 && i10 % 7 != 0) {
                return;
            }
            Z z4 = j04.b;
            ImageReader imageReader = z4.f6868D.f6525a;
            if (imageReader != null) {
                imageReader.discardFreeBuffers();
            }
            ImageReader imageReader2 = z4.f6868D.e;
            if (imageReader2 != null) {
                imageReader2.discardFreeBuffers();
            }
            ImageReader imageReader3 = z4.f6868D.d;
            if (imageReader3 != null) {
                imageReader3.discardFreeBuffers();
            }
            ImageReader imageReader4 = z4.f6868D.f6537p;
            if (imageReader4 != null) {
                imageReader4.discardFreeBuffers();
            }
            ImageReader imageReader5 = z4.f6868D.f6533l;
            if (imageReader5 != null) {
                imageReader5.discardFreeBuffers();
            }
            G0 g02 = z4.f6868D;
            Iterator<Map.Entry<Integer, ImageReader>> it = g02.f6530i.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().discardFreeBuffers();
            }
            Iterator<Map.Entry<Integer, ImageReader>> it2 = g02.f6531j.entrySet().iterator();
            while (it2.hasNext()) {
                it2.next().getValue().discardFreeBuffers();
            }
            ImagePool.getInstance().trimPoolBuffer();
            ImagePool.getHalPoolInstance().trimPoolBuffer();
            J0.this.L = 0;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x0247  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void run() {
            boolean z4;
            if (J0.this.f6781C == null) {
                return;
            }
            LogK.d(J0.this.f7441a, "handleQuickViewImageIfNeed: mCurrentParallelTaskData timestamp:" + J0.this.f6780B.e + " image timestamp:" + J0.this.f6781C.getTimestamp());
            J0 j02 = J0.this;
            j02.f6783E = new P9.o(j02.f6780B);
            P9.p pVar = j02.f6780B.f7788r;
            P9.p pVar2 = new P9.p();
            pVar2.f7806C = "";
            R2 r22 = R2.NORMAL;
            pVar2.f7819Q = 87;
            pVar2.f7828Z = false;
            pVar2.f7830a0 = (byte) 0;
            pVar2.f7831b0 = false;
            pVar2.f7829a = pVar.f7829a;
            pVar2.b = pVar.b;
            pVar2.f7832c = pVar.f7832c;
            pVar2.d = pVar.d;
            pVar2.e = pVar.e;
            pVar2.f7836f = pVar.f7836f;
            pVar2.f7838g = pVar.f7838g;
            pVar2.f7840h = pVar.f7840h;
            Size size = pVar.f7842i;
            if (size != null) {
                pVar2.f7842i = new Size(size.getWidth(), size.getHeight());
            }
            if (pVar.f7844j != null) {
                pVar2.f7844j = new Size(pVar.f7844j.getWidth(), pVar.f7844j.getHeight());
            }
            if (pVar.f7846k != null) {
                pVar2.f7846k = new Size(pVar.f7846k.getWidth(), pVar.f7846k.getHeight());
            }
            pVar2.f7852n = pVar.f7852n;
            pVar2.f7854o = pVar.f7854o;
            pVar2.f7855p = pVar.f7855p;
            pVar2.f7856q = pVar.f7856q;
            pVar2.f7857r = pVar.f7857r;
            pVar2.f7858s = pVar.f7858s;
            pVar2.f7859t = pVar.f7859t;
            pVar2.f7848l = pVar.f7848l;
            pVar2.f7850m = pVar.f7850m;
            pVar2.f7860u = pVar.f7860u;
            pVar2.f7861v = pVar.f7861v;
            pVar2.f7862w = pVar.f7862w;
            pVar2.f7863x = pVar.f7863x;
            pVar2.f7851m0 = pVar.f7851m0;
            pVar2.f7864y = pVar.f7864y;
            pVar2.f7865z = pVar.f7865z;
            pVar2.f7804A = pVar.f7804A;
            pVar2.f7806C = pVar.f7806C;
            if (pVar.f7805B != null) {
                pVar2.f7805B = new Location(pVar.f7805B);
            }
            pVar2.f7807D = pVar.f7807D;
            pVar2.f7808E = pVar.f7808E;
            pVar2.f7809F = pVar.f7809F;
            pVar2.f7810G = pVar.f7810G;
            if (pVar.f7812I != null) {
                pVar2.f7812I = new Size(pVar.f7812I.getWidth(), pVar.f7812I.getHeight());
            }
            pVar2.f7813J = pVar.f7813J;
            pVar2.f7814K = pVar.f7814K;
            pVar2.L = pVar.L;
            pVar2.f7815M = pVar.f7815M;
            pVar2.f7816N = pVar.f7816N;
            pVar2.f7817O = pVar.f7817O;
            pVar2.f7818P = pVar.f7818P;
            pVar2.f7819Q = pVar.f7819Q;
            pVar2.f7826X = pVar.f7826X;
            pVar2.f7828Z = pVar.f7828Z;
            pVar2.f7830a0 = pVar.f7830a0;
            pVar2.f7822T = pVar.f7822T;
            pVar2.f7823U = pVar.f7823U;
            pVar2.f7824V = pVar.f7824V;
            pVar2.f7827Y = pVar.f7827Y;
            pVar2.f7831b0 = pVar.f7831b0;
            pVar2.f7833c0 = pVar.f7833c0;
            pVar2.f7834d0 = pVar.f7834d0;
            pVar2.f7835e0 = pVar.f7835e0;
            pVar2.f7843i0 = pVar.f7843i0;
            pVar2.f7853n0 = pVar.f7853n0;
            pVar2.f7812I = new Size(j02.b.f6868D.f6528g.getWidth(), j02.b.f6868D.f6528g.getHeight());
            P9.p pVar3 = j02.f6783E.f7788r;
            int i10 = pVar3.f7862w;
            int i11 = pVar3.f7838g ? (i10 + 180) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY : i10;
            int iK = EffectController.q().k();
            int iN = EffectController.q().n();
            int iH = EffectController.q().h();
            int iU = EffectController.q().u();
            EffectController.z(EffectController.q().d);
            a6.e eVar = new a6.e(j02.f6783E.f7788r.f7842i.getWidth(), j02.f6783E.f7788r.f7842i.getHeight(), j02.f6783E.f7788r.f7861v, i10);
            pVar2.f7862w = i11;
            pVar2.f7863x = !Xb.I.b(Global.getContext());
            pVar2.f7832c = false;
            pVar2.e = false;
            pVar2.f7809F = "";
            pVar2.f7826X = true;
            pVar2.f7860u = i11;
            pVar2.f7852n = iH;
            pVar2.f7848l = iK;
            pVar2.f7850m = iN;
            pVar2.f7854o = iU;
            pVar2.f7857r = EffectController.q().j(iU);
            pVar2.f7845j0 = eVar.f10707c;
            pVar2.f7849l0 = eVar.d;
            pVar2.f7853n0 = r9.d.b();
            P9.o oVar = j02.f6783E;
            oVar.f7754X = false;
            oVar.f7788r = pVar2;
            oVar.f7756Z = pVar2.a();
            P9.o oVar2 = j02.f6783E;
            C0996g c0996g = j02.b.f6870E;
            if (c0996g == null) {
                z4 = false;
            } else {
                int i12 = !Z.a.f().I() ? 1 : 0;
                if (j02.E()) {
                    z4 = !C0998h.A0(i12, 6, c0996g);
                    Log.d(j02.f7441a, "isNeedGaussian: true", new Object[0]);
                }
            }
            oVar2.f7743M = !z4;
            Log.d(j02.f7441a, "generateQuickViewPictureData: filter id > " + j02.f6783E.f7788r.f7848l, new Object[0]);
            Log.d(j02.f7441a, "generateQuickViewPictureData: outputSize > " + j02.f6783E.f7788r.f7812I, new Object[0]);
            P9.o oVar3 = j02.f6783E;
            oVar3.f7760c = -1;
            oVar3.l(EffectController.q().c());
            P9.o oVar4 = j02.f6783E;
            oVar4.f7734C = true;
            oVar4.f7735D = false;
            J0 j03 = J0.this;
            j03.f6783E.f7770i = j03.f7488w;
            if (j03.f6781C.getFormat() == 35) {
                if (Wb.f.c("dump_quickview", false)) {
                    r9.e.c(J0.this.f6781C, Xb.t.g(new File(J0.this.f7449l)));
                }
                if (J0.this.f6780B.f7788r.f7831b0) {
                    Log.d(J0.this.f7441a, "handleQuickViewImage: return because IsImageCaptureIntent, mPictureName: " + J0.this.f6785G, new Object[0]);
                    J0.this.z();
                    return;
                }
                LogK.d(J0.this.f7441a, "handleQuickViewImage: YUV E, frameNumber: " + J0.this.f6780B.f7759b0 + ",mPictureName: " + J0.this.f6785G);
                byte[] bArrE = r9.e.e(J0.this.f6781C);
                if (bArrE == null) {
                    Log.w(J0.this.f7441a, "handleQuickViewImage: return because encodeEarlyImageToJpeg occure error", new Object[0]);
                    J0.this.z();
                    return;
                }
                P9.p pVar4 = J0.this.f6783E.f7788r;
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrE, 0, bArrE.length);
                if (bitmapDecodeByteArray == null) {
                    LogK.w(J0.this.f7441a, "handleQuickViewImage: bitmap is null, mPictureName: " + J0.this.f6785G);
                    return;
                }
                P9.o oVar5 = J0.this.f6783E;
                Bitmap bitmapB = r9.e.b(bitmapDecodeByteArray, oVar5.f7788r.f7838g, pVar4.f7861v, oVar5.f7755Y, oVar5.f7756Z, true);
                boolean z7 = !J0.this.f6780B.f7788r.f7829a && J0.this.f6780B.f7796v;
                byte[] bArrF = C1115e.f(87, bitmapB);
                LogK.d(J0.this.f7441a, "handleQuickViewImage: YUV X , mPictureName: " + J0.this.f6785G + ", needIcc: " + z7);
                J0.this.z();
                J0 j04 = J0.this;
                int i13 = j04.f6782D;
                if (j04.f7444g == null) {
                    return;
                }
                j04.f6783E.a(i13, bArrF);
                j04.f6783E.f7789r0.f7705a = z7;
                if (j04.E()) {
                    StringBuilder sb2 = new StringBuilder("onQuickViewJpegImageReady: superNightExposeTime: ");
                    Z z10 = j04.b;
                    sb2.append(z10.f6903m0.b().f7010R);
                    String str = j04.f7441a;
                    Log.d(str, sb2.toString(), new Object[0]);
                    long jCurrentTimeMillis = z10.f6903m0.b().f7010R - (System.currentTimeMillis() - z10.f6903m0.b().f7011S);
                    Log.d(str, V1.A.c(jCurrentTimeMillis, "onQuickViewJpegImageReady: durationWait: "), new Object[0]);
                    if (jCurrentTimeMillis > 0) {
                        j04.f6784F = true;
                        return;
                    }
                }
                j04.F(j04.f6783E, null, null, null);
            }
        }
    }

    public class d implements IntFunction {
        public d() {
        }

        @Override // java.util.function.IntFunction
        public final Object apply(int i10) {
            J0.this.G();
            return null;
        }
    }

    public J0(Z z4, C3497a c3497a) {
        super(z4, c3497a);
        this.f6786H = false;
        this.f6789K = false;
        this.L = 0;
        this.f6790M = 160;
        this.f6791N = new Object();
        this.f6792O = new AtomicInteger(0);
        this.f6793P = new a();
        this.f6794Q = new b();
        hashCode();
        e0.q qVarF = Z.a.f();
        this.f6790M = qVarF.B(qVarF.f21573r);
    }

    public static void w(J0 j02, byte[] bArr, String str) {
        AbstractC0984a.i iVar = j02.f7444g;
        if (iVar == null || j02.f6780B == null) {
            Log.w(j02.f7441a, "onFinalImageReceived: something wrong happened when image received, mPictureName: " + j02.f6785G + ", callback: " + iVar + ", mCurrentParallelTaskData: " + j02.f6780B, new Object[0]);
            return;
        }
        if (j02.f6780B.f7738G) {
            Log.d(j02.f7441a, "onFinalImageReceived: return because the task is abandoned", new Object[0]);
            return;
        }
        L3.l.g().m("algo_image_save_" + j02.f6780B.e);
        if (str.equals("JPEG")) {
            j02.f6780B.i(0, bArr);
        } else {
            j02.f6780B.i(3, bArr);
        }
        j02.f6780B.f7734C = false;
        LogK.d(j02.f7441a, "onFinalImageReceived: dataLength =" + bArr.length + " timestamp =" + j02.f6780B.e + " type =" + str);
        boolean z4 = (j02.b.f6874I & 1) != 0;
        if ((z4 && j02.f6780B.f7772j != null && j02.f6780B.f7774k != null) || !z4) {
            OfflineImageDataZipper.getInstance().removeParallelTaskData(j02.f6780B.e);
        }
        P9.o oVar = j02.f6780B;
        TotalCaptureResult totalCaptureResult = j02.f6788J;
        C0996g c0996g = j02.b.f6870E;
        j02.F(oVar, totalCaptureResult, c0996g == null ? null : c0996g.d, str);
    }

    public static void x(J0 j02, long j10) {
        AbstractC1001i0 next;
        ConcurrentLinkedDeque<AbstractC1001i0> concurrentLinkedDeque = j02.b.f6886V;
        boolean zIsEmpty = concurrentLinkedDeque.isEmpty();
        String str = j02.f7441a;
        if (zIsEmpty) {
            Log.w(str, "tryCloseOfflineSession: miCamera2ShotQueue is empty", new Object[0]);
            return;
        }
        Iterator<AbstractC1001i0> it = concurrentLinkedDeque.iterator();
        while (true) {
            if (!it.hasNext()) {
                Log.e(str, V1.A.c(j10, "getOfflineBaseShot: null timestamp ="), new Object[0]);
                next = null;
                break;
            }
            next = it.next();
            if ((next instanceof J0) && ((J0) next).c() == j10) {
                Log.d(str, "getOfflineBaseShot:" + next, new Object[0]);
                break;
            }
        }
        if (next == null) {
            Log.w(str, "tryCloseOfflineSession: miCamera2Shot is null", new Object[0]);
        } else {
            j02.f7442c.post(new RunnableC0532a0((J0) next, 9));
        }
    }

    public final void A() {
        this.f6785G = b();
        Log.d(this.f7441a, "generatePictureName: mPictureName: " + this.f6785G, new Object[0]);
    }

    public final long B() {
        if (this.f6780B == null) {
            return 0L;
        }
        return this.f6780B.e;
    }

    @JacocoForceIgnore
    public final void C() {
        boolean z4;
        P9.o oVar;
        int i10 = this.f6792O.get();
        int i11 = f6779R | 1;
        boolean z7 = (i10 & i11) == i11;
        String str = this.f7441a;
        Log.d(str, A.O.b("shouldHandleCaptureFinished: ", z7), new Object[0]);
        if (!z7) {
            Log.w(str, "handleCaptureFinished: onCaptureStarted and BgService OnCaptueCompleted should all come back", new Object[0]);
            return;
        }
        AbstractC0984a.i iVar = this.f7444g;
        if (iVar == null) {
            Log.w(str, "handleCaptureFinished: something wrong: callback is null, mPictureName: " + this.f6785G, new Object[0]);
            return;
        }
        LogK.i(str, "handleCaptureFinished: mPictureName: " + this.f6785G);
        Z z10 = this.b;
        int i12 = z10.f6871F.f6521a.f6635V0;
        int i13 = C3232c.f27877a;
        switch (i12) {
            case SplitInstallError.APK_FILE_ILLEGAL /* -11 */:
            case -10:
            case SplitInstallErrorCode.SERVICE_DIED /* -9 */:
            case -7:
            case -6:
            case -5:
            case -3:
            case -2:
                z4 = true;
                break;
            case -8:
            case -4:
            default:
                z4 = false;
                break;
        }
        z10.z2(this, true);
        if (z4) {
            return;
        }
        Log.d(str, "handleCaptureFinished: -> onPictureTakenFinished, mPictureName: " + this.f6785G, new Object[0]);
        if (this.f6784F && (oVar = this.f6783E) != null) {
            F(oVar, null, null, null);
        }
        iVar.onPictureTakenFinished(true, B(), 0);
    }

    public final void D() {
        if (this.f6781C == null) {
            Log.w(this.f7441a, "handleQuickViewImageIfNeed: with null image, mPictureName: " + this.f6785G + ", this: " + this, new Object[0]);
            return;
        }
        if (this.f6789K) {
            Log.d(this.f7441a, N2.g("handleQuickViewImageIfNeed: has already handle quickview image, mPictureName： ", this.f6785G), new Object[0]);
            return;
        }
        if (this.f6780B == null) {
            Log.w(this.f7441a, "handleQuickViewImageIfNeed: with null mCurrentParallelTaskData , mPictureName: " + this.f6785G + ", this: " + this, new Object[0]);
            return;
        }
        if (this.f6780B.f7765f0) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.h7()) {
                Log.w(this.f7441a, "handleQuickViewImageIfNeed: flash disable quickview", new Object[0]);
                z();
                return;
            }
        }
        if (!this.f6780B.f7734C) {
            Log.i(this.f7441a, "handleQuickViewImageIfNeed: discard quickview picture in case of no need thumbnail, mPictureName: " + this.f6785G + ", mQuickViewImage's timestamp = " + this.f6781C.getTimestamp(), new Object[0]);
            z();
            return;
        }
        this.f6789K = true;
        LogK.d(this.f7441a, "handleQuickViewImageIfNeed: start schedule: mPictureName: " + this.f6785G);
        c cVar = new c();
        if (this.f7455r == null) {
            cVar.run();
            return;
        }
        Log.d(this.f7441a, "handleQuickViewImage: checkStatus, runnable " + cVar, new Object[0]);
        this.f7455r.a(cVar, new A.Z(this, 8), AndroidSchedulers.from(Looper.myLooper()));
    }

    public final boolean E() {
        Z z4 = this.b;
        boolean z7 = z4.f6871F.f6521a.f6734r1 && !z4.W();
        boolean z10 = 32778 == this.d;
        Log.d(this.f7441a, A.M.f("isSuperNightEnable: isSuperNight: ", ", isSuperNightSE: ", z10, z7), new Object[0]);
        return z10 || z7;
    }

    public final void F(P9.o oVar, @Nullable CaptureResult captureResult, @Nullable CameraCharacteristics cameraCharacteristics, String str) {
        l4.j jVar = this.f7445h;
        if (jVar == null) {
            Log.w(this.f7441a, "notifyResultData: null parallel callback, mPictureName: " + this.f6785G, new Object[0]);
            return;
        }
        oVar.f7790s = this.f7446i;
        if (this.f6780B.f7735D && this.f6780B.f7788r.f7831b0) {
            jVar.p(oVar, captureResult, cameraCharacteristics, str, new d());
        } else {
            jVar.p(oVar, captureResult, cameraCharacteristics, str, null);
            G();
        }
    }

    public final void G() {
        if (this.f6780B.f7788r.f7831b0) {
            AbstractC0984a.i iVar = this.f7444g;
            if (iVar == null) {
                Log.w(this.f7441a, "notifyResultData: return for intent capture, mPictureName: " + this.f6785G, new Object[0]);
                return;
            }
            LogK.d(this.f7441a, "notifyResultData: finished for intent capture, mPictureName: " + this.f6785G);
            iVar.onPictureTakenFinished(true, B(), 0);
        }
    }

    public final void H(ConcurrentLinkedDeque<AbstractC1001i0> concurrentLinkedDeque, long j10) {
        for (AbstractC1001i0 abstractC1001i0 : concurrentLinkedDeque) {
            if ((abstractC1001i0 instanceof J0) && ((J0) abstractC1001i0).B() == j10) {
                Log.d(this.f7441a, "removeOfflineBaseShot:" + abstractC1001i0, new Object[0]);
                concurrentLinkedDeque.remove(abstractC1001i0);
            }
        }
    }

    public final void I(TotalCaptureResult totalCaptureResult, P9.o oVar) {
        boolean z4;
        Z z7;
        a1 a1Var;
        String str = this.f7441a;
        if (oVar == null) {
            Log.e(str, "updatePictureInfoIfNeed parallelTaskData is null ", new Object[0]);
            return;
        }
        v9.f fVar = oVar.f7788r.f7815M;
        d6.J[] jArr = {d6.I.f20825o0, d6.I.f20829p0, d6.I.f20833q0, d6.I.f20837r0};
        int i10 = 0;
        while (true) {
            if (i10 >= 4) {
                z4 = false;
                break;
            }
            Boolean bool = (Boolean) d6.K.j(totalCaptureResult, jArr[i10], 47806);
            if (bool != null && bool.booleanValue()) {
                z4 = true;
                break;
            }
            i10++;
        }
        fVar.f29199F = z4;
        String str2 = (String) d6.K.j(totalCaptureResult, d6.I.f20736N0, 47806);
        if (TextUtils.isEmpty(str2) && (a1Var = (z7 = this.b).f6903m0) != null && a1Var.b().f7005M != null) {
            str2 = z7.f6903m0.b().f7005M.f21628h;
            Log.d(str, N2.g("updatePictureInfoIfNeed: asdExifInfo: ", str2), new Object[0]);
        }
        fVar.f29201H = str2;
        Log.d(str, A.O.b("updatePictureInfoIfNeed: hdrEnable: ", z4), new Object[0]);
        String str3 = (String) d6.K.j(totalCaptureResult, d6.I.f20777a2, 47806);
        if (TextUtils.isEmpty(str3)) {
            return;
        }
        Log.d(str, N2.g("<CaptureResult.Key<Boolean>> :add mtk mivi2 exif ", str3), new Object[0]);
        fVar.f29197D = str3;
    }

    @Override // P5.AbstractC1013o0, P5.AbstractC1001i0
    public void j(Image image, int i10) {
        long j10 = this.f6780B == null ? -1L : this.f6780B.e;
        LogK.d(this.f7441a, "onImageReceived = " + image.getWidth() + CloudFilterItem.FILTER_TYPE_ALL + image.getHeight() + " resultType = " + i10 + " timestamp = " + image.getTimestamp() + " task.imageStamp = " + j10 + " shot = " + this);
        Image imageK = null;
        if (i10 != 6) {
            Log.i(this.f7441a, "onImageReceived, queueImageToPool E", new Object[0]);
            try {
                imageK = r9.e.k(ImagePool.getHalPoolInstance(), image, 4, true);
                Log.i(this.f7441a, "onImageReceived, queueImageToPool X: image " + imageK, new Object[0]);
            } catch (Exception e) {
                Log.e(this.f7441a, A.W.d(e, "onImageReceived, queueImageToPool X: "), new Object[0]);
                if (this.f6780B != null && this.f6785G != null) {
                    OfflineImageDataZipper.getInstance().releaseCaptureData(image.getTimestamp());
                    this.f6793P.onCaptureFailed(this.f6785G, this.f6780B.f7759b0, MIVICaptureManager.SMALL_REASON_IMAGE_POOL);
                }
            }
            image.close();
            if (imageK != null) {
                if (r9.e.f27880c && r9.e.i()) {
                    r9.e.c(imageK, "hal");
                }
                OfflineImageDataZipper.getInstance().join(imageK, i10, this.f6785G, this.f6780B == null ? -1L : this.f6780B.f7759b0, this.b.f6871F.f6521a.f6635V0 == 102);
                return;
            }
            return;
        }
        this.f6780B.e = image.getTimestamp();
        if (this.f6787I == image.getTimestamp()) {
            Log.i(this.f7441a, "onImageReceived: discard the quickview image because the final image is received, mPictureName: " + this.f6785G + ", mQuickView's timestamp: " + image.getTimestamp(), new Object[0]);
            image.close();
            return;
        }
        try {
            Log.i(this.f7441a, "onImageReceived, queueImageToPool E, mPictureName: " + this.f6785G, new Object[0]);
            imageK = r9.e.k(ImagePool.getHalPoolInstance(), image, 0, true);
            Log.i(this.f7441a, "onImageReceived, queueImageToPool X, mPictureName: " + this.f6785G, new Object[0]);
        } catch (Exception e2) {
            Log.e(this.f7441a, "onImageReceived, queueImageToPool X, mPictureName: " + this.f6785G + ", error: " + e2.getLocalizedMessage(), new Object[0]);
        }
        image.close();
        if (imageK != null) {
            this.f6781C = imageK;
            Log.d(this.f7441a, "onImageReceived: start handle quickview image, mPictureName: " + this.f6785G + ", mQuickViewImage's timestamp: " + this.f6781C.getTimestamp() + ", mCurrentParallelTaskData: " + this.f6780B, new Object[0]);
            this.f6782D = i10;
            D();
        }
    }

    public final void y(int i10) {
        synchronized (this.f6791N) {
            AtomicInteger atomicInteger = this.f6792O;
            atomicInteger.set(atomicInteger.get() | i10);
            int i11 = this.f6792O.get();
            String str = this.f7441a;
            Locale locale = Locale.ENGLISH;
            Log.d(str, "changeCallbackState: state: " + i10 + ", after change: " + i11, new Object[0]);
        }
    }

    public final void z() {
        if (this.f6781C != null) {
            Log.d(this.f7441a, N2.g("closeQuickViewImage: mPictureName： ", this.f6785G), new Object[0]);
            this.f6781C.close();
            ImagePool.getHalPoolInstance().releaseImage(this.f6781C);
            this.f6781C = null;
        }
    }
}
