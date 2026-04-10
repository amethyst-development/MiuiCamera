package P5;

import A.D1;
import A.O1;
import A.P1;
import A.R2;
import A.RunnableC0567h0;
import A.RunnableC0615q3;
import A.S3;
import P5.AbstractC0984a;
import Xb.C1115e;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.location.Location;
import android.media.Image;
import android.os.Looper;
import android.util.Size;
import androidx.annotation.Nullable;
import com.android.camera.Camera;
import com.android.camera.effect.EffectController;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import com.xiaomi.camera.mivi.ImagePoolAdapter;
import com.xiaomi.camera.mivi.MIVICaptureManager;
import com.xiaomi.camera.mivi.qcom.bean.ResultOutputData;
import com.xiaomi.camera.mivi.util.LogPrefixUtil;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.onetrack.util.ab;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.IntFunction;
import org.json.JSONException;
import org.json.JSONObject;
import v9.C3497a;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: renamed from: P5.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0985a0 extends AbstractC1013o0<P9.o> {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final int f6963U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final int f6964V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final int f6965W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final int f6966X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final int f6967Y;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public volatile P9.o f6968B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public TotalCaptureResult f6969C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public volatile Image f6970D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final Object f6971E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public P9.o f6972F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public volatile boolean f6973G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public volatile boolean f6974H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public volatile boolean f6975I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public volatile boolean f6976J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public volatile boolean f6977K;
    public final AtomicInteger L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final Object f6978M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public String f6979N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public volatile boolean f6980O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public ResultOutputData f6981P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final a1 f6982Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public String f6983R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public final int f6984S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final a f6985T;

    /* JADX INFO: renamed from: P5.a0$a */
    public class a implements MIVICaptureManager.FinalPictureListener {
        public a() {
        }

        @Override // com.xiaomi.camera.mivi.MIVICaptureManager.FinalPictureListener
        public final void onCaptureCompleted() {
            String str = AbstractC0985a0.this.f7441a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(AbstractC0985a0.this.f6983R);
            sb2.append("onAllHalFrameReceived: timestamp: " + AbstractC0985a0.this.B());
            Log.d(str, sb2.toString(), new Object[0]);
            AbstractC0985a0.this.w(AbstractC0985a0.f6963U);
            synchronized (AbstractC0985a0.this.f6971E) {
                AbstractC0985a0.this.D();
            }
        }

        @Override // com.xiaomi.camera.mivi.MIVICaptureManager.FinalPictureListener
        @JacocoForceIgnore
        public final void onCaptureFailed(String str) {
            G g2 = AbstractC0985a0.this.b.f6871F;
            if (g2.f6521a.f6734r1) {
                g2.i(false);
            }
            AbstractC0985a0 abstractC0985a0 = AbstractC0985a0.this;
            abstractC0985a0.b.C2(abstractC0985a0, false);
            AbstractC0985a0.this.f6976J = true;
            Optional.ofNullable(AbstractC0985a0.this.f7444g).ifPresent(new P1(this, 7));
            Log.e(AbstractC0985a0.this.f7441a, AbstractC0985a0.this.f6983R + "onCaptureFailed: delete task with path: " + AbstractC0985a0.this.f7449l, new Object[0]);
            Bg.l.u(CameraSchedulers.sImageProcessScheduler, new RunnableC0615q3(2, this, str));
        }

        @Override // com.xiaomi.camera.mivi.MIVICaptureManager.FinalPictureListener
        public final void onImageReceived(ResultOutputData resultOutputData) {
            AbstractC0985a0 abstractC0985a0 = AbstractC0985a0.this;
            String str = abstractC0985a0.f7441a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(LogPrefixUtil.getPrefix("CAPTURE", 16, abstractC0985a0.f6979N));
            sb2.append("onImageReceived: final image timestamp: " + resultOutputData.getTimestamp());
            Log.i(str, sb2.toString(), new Object[0]);
            abstractC0985a0.f6981P = resultOutputData;
            P9.o oVar = abstractC0985a0.f6972F;
            if (oVar != null) {
                oVar.f7779m0 = true;
            }
            if (abstractC0985a0.f7455r != null) {
                abstractC0985a0.f7455r.a(new I.a(3, this, resultOutputData), new D1(this, 5), (Looper.myLooper() == null || Looper.getMainLooper() == Looper.myLooper()) ? null : AndroidSchedulers.from(Looper.myLooper()));
            } else {
                abstractC0985a0.L(resultOutputData);
            }
        }
    }

    /* JADX INFO: renamed from: P5.a0$b */
    public class b implements Runnable {
        public b() {
        }

        /* JADX WARN: Removed duplicated region for block: B:62:0x031c  */
        /* JADX WARN: Removed duplicated region for block: B:93:0x04d6  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void run() {
            boolean z4;
            boolean z7;
            AbstractC0985a0 abstractC0985a0;
            long j10;
            boolean z10;
            int i10;
            Bitmap bitmapCreateScaledBitmap;
            AbstractC0985a0 abstractC0985a02;
            P9.p pVar;
            Size size;
            if (AbstractC0985a0.this.f6970D == null) {
                Log.w(AbstractC0985a0.this.f7441a, A.W.h(new StringBuilder(), AbstractC0985a0.this.f6983R, "handleEarlyImageIfNeed: running: mEarlyImage has been closed for some reason"), new Object[0]);
                return;
            }
            if (AbstractC0985a0.this.f6968B.f7779m0) {
                Log.i(AbstractC0985a0.this.f7441a, A.W.h(new StringBuilder(), AbstractC0985a0.this.f6983R, "handleEarlyImageIfNeed: running: final image received"), new Object[0]);
                AbstractC0985a0.this.y();
                return;
            }
            AbstractC0985a0 abstractC0985a03 = AbstractC0985a0.this;
            P9.o oVar = new P9.o(abstractC0985a03.f6968B);
            oVar.f7772j = null;
            oVar.f7736E = false;
            P9.p pVar2 = abstractC0985a03.f6968B.f7788r;
            P9.p pVar3 = new P9.p();
            pVar3.f7806C = "";
            R2 r22 = R2.NORMAL;
            pVar3.f7819Q = 87;
            pVar3.f7828Z = false;
            pVar3.f7830a0 = (byte) 0;
            pVar3.f7831b0 = false;
            pVar3.f7829a = pVar2.f7829a;
            pVar3.b = pVar2.b;
            pVar3.f7832c = pVar2.f7832c;
            pVar3.d = pVar2.d;
            pVar3.e = pVar2.e;
            pVar3.f7836f = pVar2.f7836f;
            pVar3.f7838g = pVar2.f7838g;
            pVar3.f7840h = pVar2.f7840h;
            Size size2 = pVar2.f7842i;
            if (size2 != null) {
                pVar3.f7842i = new Size(size2.getWidth(), size2.getHeight());
            }
            if (pVar2.f7844j != null) {
                pVar3.f7844j = new Size(pVar2.f7844j.getWidth(), pVar2.f7844j.getHeight());
            }
            if (pVar2.f7846k != null) {
                pVar3.f7846k = new Size(pVar2.f7846k.getWidth(), pVar2.f7846k.getHeight());
            }
            pVar3.f7852n = pVar2.f7852n;
            pVar3.f7854o = pVar2.f7854o;
            pVar3.f7855p = pVar2.f7855p;
            pVar3.f7856q = pVar2.f7856q;
            pVar3.f7857r = pVar2.f7857r;
            pVar3.f7858s = pVar2.f7858s;
            pVar3.f7859t = pVar2.f7859t;
            pVar3.f7848l = pVar2.f7848l;
            pVar3.f7850m = pVar2.f7850m;
            pVar3.f7860u = pVar2.f7860u;
            pVar3.f7861v = pVar2.f7861v;
            pVar3.f7862w = pVar2.f7862w;
            pVar3.f7863x = pVar2.f7863x;
            pVar3.f7851m0 = pVar2.f7851m0;
            pVar3.f7864y = pVar2.f7864y;
            pVar3.f7865z = pVar2.f7865z;
            pVar3.f7804A = pVar2.f7804A;
            pVar3.f7806C = pVar2.f7806C;
            if (pVar2.f7805B != null) {
                pVar3.f7805B = new Location(pVar2.f7805B);
            }
            pVar3.f7807D = pVar2.f7807D;
            pVar3.f7808E = pVar2.f7808E;
            pVar3.f7809F = pVar2.f7809F;
            pVar3.f7810G = pVar2.f7810G;
            if (pVar2.f7812I != null) {
                pVar3.f7812I = new Size(pVar2.f7812I.getWidth(), pVar2.f7812I.getHeight());
            }
            pVar3.f7813J = pVar2.f7813J;
            pVar3.f7814K = pVar2.f7814K;
            pVar3.L = pVar2.L;
            pVar3.f7815M = pVar2.f7815M;
            pVar3.f7816N = pVar2.f7816N;
            pVar3.f7817O = pVar2.f7817O;
            pVar3.f7818P = pVar2.f7818P;
            pVar3.f7819Q = pVar2.f7819Q;
            pVar3.f7826X = pVar2.f7826X;
            pVar3.f7828Z = pVar2.f7828Z;
            pVar3.f7830a0 = pVar2.f7830a0;
            pVar3.f7822T = pVar2.f7822T;
            pVar3.f7823U = pVar2.f7823U;
            pVar3.f7824V = pVar2.f7824V;
            pVar3.f7827Y = pVar2.f7827Y;
            pVar3.f7831b0 = pVar2.f7831b0;
            pVar3.f7833c0 = pVar2.f7833c0;
            pVar3.f7834d0 = pVar2.f7834d0;
            pVar3.f7835e0 = pVar2.f7835e0;
            pVar3.f7843i0 = pVar2.f7843i0;
            pVar3.f7853n0 = pVar2.f7853n0;
            Size size3 = abstractC0985a03.f6968B.f7788r.f7844j;
            if (size3 != null) {
                int iMin = Math.min(size3.getWidth(), size3.getHeight());
                pVar3.f7812I = abstractC0985a03.f6968B.f7755Y ? new Size(iMin, iMin) : new Size(size3.getWidth(), size3.getHeight());
            }
            int i11 = oVar.f7788r.f7862w;
            int i12 = C0998h.a2(abstractC0985a03.b.f6870E) ? 0 : oVar.f7788r.f7838g ? (i11 + 180) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY : i11;
            int iH = EffectController.q().h();
            int iK = EffectController.q().k();
            int iN = EffectController.q().n();
            int iU = EffectController.q().u();
            EffectController.z(EffectController.q().d);
            a6.e eVar = new a6.e(oVar.f7788r.f7842i.getWidth(), oVar.f7788r.f7842i.getHeight(), oVar.f7788r.f7861v, i11);
            pVar3.f7862w = i12;
            pVar3.f7863x = !Xb.I.b(Global.getContext());
            pVar3.f7832c = false;
            pVar3.e = false;
            pVar3.f7809F = "";
            pVar3.f7826X = true;
            v9.f fVar = pVar3.f7815M;
            v9.f fVar2 = new v9.f();
            fVar2.f29207a = "rear";
            fVar2.f29194A = null;
            fVar2.f29195B = null;
            fVar2.f29196C = "false";
            fVar2.f29203J = (byte) 0;
            fVar2.f29204K = 0L;
            fVar2.L = 0L;
            fVar2.f29205M = 0L;
            if (fVar == null || fVar.f29210g == null) {
                fVar2.b = new JSONObject();
            } else {
                try {
                    fVar2.b = new JSONObject(fVar.f29210g);
                } catch (JSONException e) {
                    Log.e("PictureInfo", "PictureInfo: " + e.getMessage(), new Object[0]);
                }
            }
            try {
                fVar2.b.put("smallPicture", true);
            } catch (JSONException e2) {
                Log.e("PictureInfo", "setThumbnail JSONException occurs ", e2);
            }
            fVar2.a();
            pVar3.f7815M = fVar2;
            pVar3.f7860u = i12;
            pVar3.f7852n = iH;
            pVar3.f7848l = iK;
            pVar3.f7850m = iN;
            pVar3.f7854o = iU;
            pVar3.f7857r = EffectController.q().j(iU);
            pVar3.f7845j0 = eVar.f10707c;
            pVar3.f7849l0 = eVar.d;
            pVar3.f7853n0 = r9.d.b();
            oVar.f7754X = false;
            oVar.f7788r = pVar3;
            oVar.l(EffectController.q().c());
            oVar.f7756Z = oVar.f7788r.a();
            C0996g c0996g = abstractC0985a03.b.f6870E;
            if (c0996g == null || C0998h.a2(c0996g)) {
                z4 = false;
            } else {
                int i13 = !Z.a.f().I() ? 1 : 0;
                if (abstractC0985a03.F()) {
                    z4 = !C0998h.A0(i13, 6, c0996g);
                    Log.d(abstractC0985a03.f7441a, A.W.h(new StringBuilder(), abstractC0985a03.f6983R, "isNeedGaussian: true"), new Object[0]);
                }
            }
            oVar.f7743M = !z4;
            Log.d(abstractC0985a03.f7441a, abstractC0985a03.f6983R + "generateEarlyPictureData: filter id > " + oVar.f7788r.f7848l, new Object[0]);
            Log.d(abstractC0985a03.f7441a, abstractC0985a03.f6983R + "generateEarlyPictureData: outputSize > " + oVar.f7788r.f7812I, new Object[0]);
            oVar.f7760c = -1;
            oVar.f7735D = false;
            oVar.f7792t = abstractC0985a03.f6984S;
            boolean z11 = abstractC0985a03.b.f6871F.f6521a.f6566D3;
            oVar.f7796v = z11;
            oVar.f7798w = z11 ? Jg.i.k() : null;
            oVar.f7779m0 = abstractC0985a03.f6968B.f7779m0;
            abstractC0985a03.f6972F = oVar;
            Log.d(AbstractC0985a0.this.f7441a, AbstractC0985a0.this.f6983R + "handleEarlyImageIfNeed: running: " + AbstractC0985a0.this.f6970D + ", mCurrentParallelTaskData timestamp = " + AbstractC0985a0.this.f6968B.e, new Object[0]);
            Log.d(AbstractC0985a0.this.f7441a, AbstractC0985a0.this.f6983R + "handleEarlyImageIfNeed: mCurrentParallelTaskData timestamp:" + AbstractC0985a0.this.f6968B.e + " image timestamp:" + AbstractC0985a0.this.f6970D.getTimestamp() + " | image size > " + AbstractC0985a0.this.f6970D.getWidth() + "x" + AbstractC0985a0.this.f6970D.getHeight(), new Object[0]);
            if (AbstractC0985a0.this.f6970D.getFormat() != 35) {
                AbstractC0985a0 abstractC0985a04 = AbstractC0985a0.this;
                if (!abstractC0985a04.f6968B.f7769h0 || !abstractC0985a04.G()) {
                    Log.i(abstractC0985a04.f7441a, LogPrefixUtil.getPrefix("CAPTURE", 16, abstractC0985a04.f6979N) + "handleJpegQuickView: final image timestamp " + abstractC0985a04.f6970D.getTimestamp(), new Object[0]);
                    abstractC0985a04.w(AbstractC0985a0.f6963U);
                    byte[] bArrH = r9.e.h(abstractC0985a04.f6970D);
                    abstractC0985a04.y();
                    abstractC0985a04.f6968B.a(0, bArrH);
                    Log.i(abstractC0985a04.f7441a, LogPrefixUtil.getPrefix("CAPTURE", 17, abstractC0985a04.f6979N) + "handleJpegQuickView: saving", new Object[0]);
                    P9.o oVar2 = abstractC0985a04.f6968B;
                    C0996g c0996g2 = abstractC0985a04.b.f6870E;
                    abstractC0985a04.I(oVar2, null, c0996g2 == null ? null : c0996g2.d, "JPEG");
                    abstractC0985a04.w(AbstractC0985a0.f6966X);
                    abstractC0985a04.P();
                    abstractC0985a04.O();
                    return;
                }
                Log.d(abstractC0985a04.f7441a, abstractC0985a04.f6983R + "handleJpegQuickView receivced: w*h=" + abstractC0985a04.f6970D.getWidth() + CloudFilterItem.FILTER_TYPE_ALL + abstractC0985a04.f6970D.getHeight(), new Object[0]);
                byte[] bArrH2 = r9.e.h(abstractC0985a04.f6970D);
                StringBuilder sb2 = new StringBuilder("handleJpegQuickView : dataLen = ");
                sb2.append(bArrH2 == null ? "null" : Integer.valueOf(bArrH2.length));
                sb2.append(", holder = ");
                sb2.append(abstractC0985a04.hashCode());
                sb2.append(", frameNumber = ");
                sb2.append(abstractC0985a04.f6968B.f7759b0);
                Log.d(abstractC0985a04.f7441a, A.W.h(new StringBuilder(), abstractC0985a04.f6983R, sb2.toString()), new Object[0]);
                if (r9.e.b && r9.e.i()) {
                    r9.e.m("early_image_" + abstractC0985a04.f6970D.getWidth() + CloudFilterItem.FILTER_TYPE_ALL + abstractC0985a04.f6970D.getHeight() + "_" + abstractC0985a04.f6979N, bArrH2);
                }
                abstractC0985a04.y();
                if (bArrH2 == null) {
                    Log.w(abstractC0985a04.f7441a, A.W.h(new StringBuilder(), abstractC0985a04.f6983R, "handleJpegQuickView: with null jpeg data"), new Object[0]);
                    return;
                } else {
                    abstractC0985a04.J(bArrH2, false);
                    return;
                }
            }
            AbstractC0985a0 abstractC0985a05 = AbstractC0985a0.this;
            abstractC0985a05.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (r9.e.b && r9.e.i()) {
                r9.e.d(abstractC0985a05.f6970D, Xb.t.g(new File(abstractC0985a05.f7449l)), "early_image");
            }
            if (abstractC0985a05.f6968B.f7788r.f7831b0) {
                Log.w(abstractC0985a05.f7441a, A.W.h(new StringBuilder(), abstractC0985a05.f6983R, "handleYuvQuickView: return because IsImageCaptureIntent"), new Object[0]);
                abstractC0985a05.y();
                return;
            }
            Log.d(abstractC0985a05.f7441a, abstractC0985a05.f6983R + "handleYuvQuickView: YUV E, frameNumber: " + abstractC0985a05.f6968B.f7759b0, new Object[0]);
            byte[] bArrE = r9.e.e(abstractC0985a05.f6970D);
            if (bArrE == null) {
                Log.w(abstractC0985a05.f7441a, A.W.h(new StringBuilder(), abstractC0985a05.f6983R, "handleYuvQuickView: return because encodeEarlyImageToJpeg occure error"), new Object[0]);
                abstractC0985a05.y();
                return;
            }
            P9.p pVar4 = abstractC0985a05.f6972F.f7788r;
            boolean z12 = !abstractC0985a05.f6968B.f7788r.f7829a && abstractC0985a05.f6968B.f7796v;
            int i14 = abstractC0985a05.f6972F.f7788r.f7862w;
            if (com.android.camera.data.data.j.v()) {
                P9.o oVar3 = abstractC0985a05.f6972F;
                z7 = (oVar3.f7781n0 == null || oVar3.f7783o0 == null) ? false : true;
            }
            P9.o oVar4 = abstractC0985a05.f6972F;
            if (oVar4.f7788r.f7838g || oVar4.f7755Y || oVar4.f7756Z || z7 || (i14 != 0 && r9.d.d())) {
                Log.d(abstractC0985a05.f7441a, A.W.h(new StringBuilder(), abstractC0985a05.f6983R, "handleYuvQuickView: cropBitmap"), new Object[0]);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrE, 0, bArrE.length);
                if (bitmapDecodeByteArray == null) {
                    Log.w(abstractC0985a05.f7441a, A.W.h(new StringBuilder(), abstractC0985a05.f6983R, "handleYuvQuickView: bitmap is null"), new Object[0]);
                    return;
                }
                P9.o oVar5 = abstractC0985a05.f6972F;
                Bitmap bitmapB = r9.e.b(bitmapDecodeByteArray, oVar5.f7788r.f7838g, pVar4.f7861v, oVar5.f7755Y, oVar5.f7756Z, true);
                if (bitmapB == null) {
                    Log.w(abstractC0985a05.f7441a, A.W.h(new StringBuilder(), abstractC0985a05.f6983R, "handleYuvQuickView: bitmap is null after crop"), new Object[0]);
                    return;
                }
                if (z7) {
                    Log.d(abstractC0985a05.f7441a, A.W.h(new StringBuilder(), abstractC0985a05.f6983R, "handleYuvQuickView: cropViewfinder"), new Object[0]);
                    P9.o oVar6 = abstractC0985a05.f6972F;
                    RectF rectF = oVar6.f7783o0;
                    Rect rect = oVar6.f7781n0;
                    if (bitmapB.isRecycled()) {
                        Log.w("ImageUtil", "viewfinderCropBitmap: bitmap is invalid!", new Object[0]);
                        abstractC0985a0 = abstractC0985a05;
                        j10 = jCurrentTimeMillis;
                        z10 = z12;
                        i10 = i14;
                        bitmapCreateScaledBitmap = null;
                    } else {
                        if (rectF == null || rectF.isEmpty() || rect == null || rect.isEmpty()) {
                            abstractC0985a0 = abstractC0985a05;
                            j10 = jCurrentTimeMillis;
                            z10 = z12;
                            i10 = i14;
                            Log.w("ImageUtil", "viewfinderCropBitmap: pass crop " + rectF + " " + rect, new Object[0]);
                        } else {
                            int width = bitmapB.getWidth();
                            int height = bitmapB.getHeight();
                            Matrix matrix = new Matrix();
                            float width2 = bitmapB.getWidth() / rect.height();
                            int i15 = (int) (rectF.top * width2);
                            int i16 = (int) (rectF.left * width2);
                            j10 = jCurrentTimeMillis;
                            int iHeight = (int) (rectF.height() * width2);
                            int iWidth = (int) (rectF.width() * width2);
                            z10 = z12;
                            abstractC0985a0 = abstractC0985a05;
                            i10 = i14;
                            Log.i("ImageUtil", "viewfinderCropBitmap: " + bitmapB.getHeight() + ab.b + bitmapB.getWidth() + " target: " + rectF + " displayRect: " + rect + " scale: " + width2, new Object[0]);
                            matrix.postScale(bitmapB.getWidth() / iHeight, bitmapB.getHeight() / iWidth);
                            if (i15 + iHeight > bitmapB.getWidth() || i16 + iWidth > bitmapB.getHeight()) {
                                Log.w("ImageUtil", "viewfinderCropBitmap: out of range", new Object[0]);
                            } else {
                                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapB, i15, i16, iHeight, iWidth, matrix, true);
                                if (bitmapCreateBitmap.getWidth() == width && bitmapCreateBitmap.getHeight() == height) {
                                    bitmapCreateScaledBitmap = bitmapCreateBitmap;
                                } else {
                                    Log.w("ImageUtil", "viewfinderCropBitmap: w*h = " + bitmapCreateBitmap.getWidth() + CloudFilterItem.FILTER_TYPE_ALL + bitmapCreateBitmap.getHeight(), new Object[0]);
                                    bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap, width, height, true);
                                }
                            }
                        }
                        bitmapCreateScaledBitmap = bitmapB;
                    }
                    bitmapB.recycle();
                    bitmapB = bitmapCreateScaledBitmap;
                } else {
                    abstractC0985a0 = abstractC0985a05;
                    j10 = jCurrentTimeMillis;
                    z10 = z12;
                    i10 = i14;
                }
                if (!r9.d.d() || i10 == 0) {
                    abstractC0985a02 = abstractC0985a0;
                } else {
                    abstractC0985a02 = abstractC0985a0;
                    String str = abstractC0985a02.f7441a;
                    Log.d(str, A.W.h(new StringBuilder(), abstractC0985a02.f6983R, "handleYuvQuickView: rotateBitmap"), new Object[0]);
                    Matrix matrix2 = new Matrix();
                    int i17 = i10;
                    matrix2.postRotate(i17);
                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapB, 0, 0, bitmapB.getWidth(), bitmapB.getHeight(), matrix2, true);
                    if (bitmapCreateBitmap2 == null) {
                        Log.w(str, A.W.h(new StringBuilder(), abstractC0985a02.f6983R, "handleYuvQuickView: rotateBitmap failed, return bitmap"), new Object[0]);
                    } else {
                        if (i17 % 180 != 0 && (size = (pVar = abstractC0985a02.f6972F.f7788r).f7812I) != null) {
                            pVar.f7812I = new Size(size.getHeight(), size.getWidth());
                        }
                        P9.p pVar5 = abstractC0985a02.f6972F.f7788r;
                        pVar5.f7862w = 0;
                        pVar5.f7860u = 0;
                        bitmapB.recycle();
                        bitmapB = bitmapCreateBitmap2;
                    }
                }
                R2 r23 = R2.NORMAL;
                byte[] bArrF = C1115e.f(87, bitmapB);
                bitmapB.recycle();
                bArrE = bArrF;
            } else {
                abstractC0985a02 = abstractC0985a05;
                j10 = jCurrentTimeMillis;
                z10 = z12;
            }
            String str2 = abstractC0985a02.f7441a;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(abstractC0985a02.f6983R);
            sb3.append("handleYuvQuickView: YUV X ,needIcc: ");
            boolean z13 = z10;
            sb3.append(z13);
            sb3.append(" ,hasCvWaterMark: ");
            sb3.append(abstractC0985a02.f6968B.f7788r.f7829a);
            Log.d(str2, sb3.toString(), new Object[0]);
            abstractC0985a02.y();
            Log.d(abstractC0985a02.f7441a, A.W.a(j10, " ms", new StringBuilder("handleYuvQuickView: handle quickview cost ")), new Object[0]);
            abstractC0985a02.J(bArrE, z13);
        }
    }

    /* JADX INFO: renamed from: P5.a0$c */
    public class c implements IntFunction {
        public c() {
        }

        @Override // java.util.function.IntFunction
        public final Object apply(int i10) {
            AbstractC0985a0.this.M();
            return null;
        }
    }

    static {
        int i10 = 1 << 1;
        f6963U = i10;
        f6964V = i10 << 1;
        f6965W = i10 << 2;
        f6966X = i10 << 3;
        f6967Y = i10 << 4;
    }

    public AbstractC0985a0(Z z4, C3497a c3497a, a1 a1Var) {
        super(z4, c3497a);
        this.f6971E = new Object();
        this.f6973G = false;
        this.f6974H = false;
        this.f6975I = false;
        this.f6976J = false;
        this.f6977K = false;
        this.L = new AtomicInteger(0);
        this.f6978M = new Object();
        this.f6980O = false;
        this.f6981P = null;
        this.f6983R = "";
        this.f6984S = 160;
        this.f6985T = new a();
        this.f6982Q = a1Var;
        e0.q qVarF = Z.a.f();
        this.f6984S = qVarF.B(qVarF.f21573r);
    }

    public int A() {
        return 1 | f6963U;
    }

    public final long B() {
        if (this.f6968B == null) {
            return 0L;
        }
        return this.f6968B.e;
    }

    @JacocoForceIgnore
    public void C() {
    }

    public final void D() {
        if (this.f6970D == null) {
            Log.w(this.f7441a, this.f6983R + "handleEarlyImageIfNeed: with null image, this: " + this, new Object[0]);
            return;
        }
        if (this.f6968B == null || this.f6968B.f7788r == null) {
            Log.w(this.f7441a, this.f6983R + "handleEarlyImageIfNeed: with null mCurrentParallelTaskData , this: " + this, new Object[0]);
            y();
            return;
        }
        if (this.f7444g == null) {
            Log.w(this.f7441a, A.W.h(new StringBuilder(), this.f6983R, "handleEarlyImageIfNeed : something wrong happened when image received:callback = null."), new Object[0]);
            y();
            return;
        }
        if (C3594c.f29863i) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.h7() && this.f6968B.f7765f0) {
                Log.i(this.f7441a, LogPrefixUtil.getPrefix("CAPTURE", 8, this.f6979N) + "handleEarlyImageIfNeed: flash disable quickview", new Object[0]);
                y();
                return;
            }
        }
        if (!this.f6968B.f7734C) {
            Log.i(this.f7441a, LogPrefixUtil.getPrefix("CAPTURE", 8, this.f6979N) + "handleEarlyImageIfNeed: discard early picture in case of no need thumbnail, mPictureName: " + this.f6979N + ", mEarlyImage's timestamp = " + this.f6970D.getTimestamp(), new Object[0]);
            if (r9.e.f27883h && this.b.f6871F.f6521a.f6556B3 == 186) {
                r9.e.d(this.f6970D, Xb.t.g(new File(this.f7449l)), "doc_origin_early_image");
            }
            y();
            return;
        }
        if (this.f6968B.f7788r != null && this.f6968B.f7788r.f7831b0) {
            Log.i(this.f7441a, LogPrefixUtil.getPrefix("CAPTURE", 8, this.f6979N) + "handleEarlyImageIfNeed: discard early picture in case of imageCaptureIntent, mEarlyImage's timestamp = " + this.f6970D.getTimestamp(), new Object[0]);
            y();
            return;
        }
        if (this.f6968B.f7738G) {
            Log.i(this.f7441a, LogPrefixUtil.getPrefix("CAPTURE", 8, this.f6979N) + "handleEarlyImageIfNeed: return because the task is abandoned", new Object[0]);
            y();
            return;
        }
        if (this.f6968B.f7779m0) {
            Log.i(this.f7441a, LogPrefixUtil.getPrefix("CAPTURE", 8, this.f6979N) + "handleEarlyImageIfNeed: final image received", new Object[0]);
            y();
            return;
        }
        WeakReference<Activity> weakReferenceB = u9.a.b();
        if ((weakReferenceB == null || !(weakReferenceB.get() instanceof Camera)) && F()) {
            int i10 = this.L.get();
            int i11 = f6963U;
            if ((i10 & i11) != i11) {
                Log.w(this.f7441a, A.W.h(new StringBuilder(), this.f6983R, "handleEarlyImageIfNeed: super night shot and in background must wait for all hal frame received."), new Object[0]);
                return;
            }
        }
        this.f6974H = true;
        if (0 == this.f6968B.e) {
            Log.w(this.f7441a, A.W.h(new StringBuilder(), this.f6983R, "handleEarlyImageIfNeed : image arrived first"), new Object[0]);
            this.f6968B.e = this.f6970D.getTimestamp();
        }
        Log.d(this.f7441a, A.W.h(new StringBuilder(), this.f6983R, "handleEarlyImageIfNeed: start schedule"), new Object[0]);
        b bVar = new b();
        if (this.f7455r == null) {
            Bg.l.u(CameraSchedulers.sImageProcessScheduler, bVar);
            return;
        }
        Log.d(this.f7441a, this.f6983R + "handleEarlyImageIfNeed: checkStatus, runnable " + bVar, new Object[0]);
        this.f7455r.a(bVar, new S3(this, 12), CameraSchedulers.sImageProcessScheduler);
    }

    public final boolean E() {
        if (F()) {
            long jCurrentTimeMillis = this.f6982Q.b().f7010R - (System.currentTimeMillis() - this.f6982Q.b().f7011S);
            boolean z4 = C3593b.f29847h;
            return !C3593b.C0436b.f29857a.e.W3() || jCurrentTimeMillis > 0;
        }
        if (this.f6984S == 191) {
            return true;
        }
        if (this.f6968B != null && this.f6968B.f7767g0) {
            return true;
        }
        Log.d(this.f7441a, "isDelayEarlyPictureSave:false", new Object[0]);
        return false;
    }

    public final boolean F() {
        boolean z4 = this.f6982Q.f6992g.f6999F;
        boolean z7 = 32778 == this.d;
        Log.d(this.f7441a, this.f6983R + "isSuperNightEnable: isSuperNight: " + z7 + ", isSuperNightSE: " + z4, new Object[0]);
        return z7 || z4;
    }

    public final boolean G() {
        b0.H h10 = (b0.H) Z.a.a().v(b0.H.class);
        int i10 = this.f6984S;
        return i10 != 191 || com.android.camera.data.data.j.U(Integer.valueOf(h10.getComponentValue(i10)).intValue());
    }

    public final void H() {
        if (this.f6976J) {
            Log.w(this.f7441a, A.W.h(new StringBuilder(), this.f6983R, "final image failed,save quickview"), new Object[0]);
            this.f6972F.f7799w0 = true;
        }
        P9.o oVar = this.f6972F;
        TotalCaptureResult totalCaptureResult = this.f6969C;
        C0996g c0996g = this.b.f6870E;
        I(oVar, totalCaptureResult, c0996g == null ? null : c0996g.d, null);
    }

    public final void I(P9.o oVar, @Nullable CaptureResult captureResult, @Nullable CameraCharacteristics cameraCharacteristics, String str) {
        l4.j jVar = this.f7445h;
        if (jVar == null) {
            Log.w(this.f7441a, A.W.h(new StringBuilder(), this.f6983R, "notifyResultData: null parallel callback"), new Object[0]);
            return;
        }
        oVar.f7790s = this.f7446i;
        if (this.f6968B.f7735D && this.f6968B.f7788r.f7831b0) {
            jVar.p(oVar, captureResult, cameraCharacteristics, str, new c());
        } else {
            jVar.p(oVar, captureResult, cameraCharacteristics, str, null);
            M();
        }
    }

    public final void J(byte[] bArr, boolean z4) {
        if (this.f7444g == null) {
            return;
        }
        this.f6972F.j(bArr);
        P9.o oVar = this.f6972F;
        oVar.f7789r0.f7705a = z4;
        TotalCaptureResult totalCaptureResult = this.f6969C;
        oVar.f7768h = totalCaptureResult;
        if (!oVar.f7769h0 && oVar.f7788r.f7829a && (oVar.f7772j == null || totalCaptureResult == null)) {
            return;
        }
        K();
    }

    public final void K() {
        if (!E() || (this.L.get() & A()) == A()) {
            int i10 = this.L.get();
            int i11 = f6966X;
            if ((i10 & i11) == i11) {
                Log.w(this.f7441a, this.f6983R + "onEarlyJpegImageSave: discard the early image because the final image is receive, mEarlyImage's timestamp: " + this.f6972F.e, new Object[0]);
                this.f6972F = null;
                return;
            }
            if (this.f6975I) {
                Log.w(this.f7441a, A.W.h(new StringBuilder(), this.f6983R, "onEarlyJpegImageSave: early image has saved."), new Object[0]);
                return;
            }
            this.f6975I = true;
            Log.i(this.f7441a, LogPrefixUtil.getPrefix("CAPTURE", 7, this.f6979N) + "quickview start saving", new Object[0]);
            H();
            this.f6968B.f7788r.f7815M.f29205M = L3.l.g().c("shot_create_thumbnail");
        }
    }

    public void L(ResultOutputData resultOutputData) {
    }

    public final void M() {
        if (this.f6968B.f7788r == null || !this.f6968B.f7788r.f7831b0) {
            return;
        }
        AbstractC0984a.i iVar = this.f7444g;
        if (iVar == null) {
            Log.w(this.f7441a, A.W.h(new StringBuilder(), this.f6983R, "notifyResultData: return for intent capture,"), new Object[0]);
        } else {
            Log.d(this.f7441a, A.W.h(new StringBuilder(), this.f6983R, "notifyResultData: finished for intent capture"), new Object[0]);
            iVar.onPictureTakenFinished(true, B(), 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean N() {
        boolean z4;
        a1 a1Var = this.f6982Q;
        if (a1Var.b().f7025l) {
            boolean z7 = C3593b.f29847h;
            z4 = (C3593b.C0436b.f29857a.w0() || C3593b.x0()) ? false : true;
        }
        boolean z10 = a1Var.b().f7006N;
        boolean zF0 = com.android.camera.data.data.v.f0();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f6983R);
        sb2.append("shouldForceSingleFrame: isLivePhoto: " + z4 + ", isTimerBurstEnable: " + zF0 + ", isSuperNightTurnOff: " + z10);
        Log.d(this.f7441a, sb2.toString(), new Object[0]);
        return zF0 || z4 || z10;
    }

    public final void O() {
        Log.d(this.f7441a, A.W.h(new StringBuilder(), this.f6983R, "tryHandleCaptureFinished:"), new Object[0]);
        Bg.l.u(CameraSchedulers.sImageProcessScheduler, new O1(this, 9));
    }

    public final void P() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f6983R);
        sb2.append("tryReleaseShotInstance: mCallbackState.get(): ");
        AtomicInteger atomicInteger = this.L;
        sb2.append(atomicInteger.get());
        String str = this.f7441a;
        Log.d(str, sb2.toString(), new Object[0]);
        int i10 = atomicInteger.get();
        int i11 = f6964V;
        boolean z4 = (i10 & i11) == i11;
        int i12 = atomicInteger.get();
        int i13 = f6966X;
        boolean z7 = (i12 & i13) == i13;
        int i14 = this.f6984S;
        Z z10 = this.b;
        if (i14 != 167 || z10.f6871F.f6521a.f6635V0 != 20) {
            if (z4 || z7) {
                Log.d(str, A.W.h(new StringBuilder(), this.f6983R, "tryReleaseShotInstance: start remove shot instance"), new Object[0]);
                z10.C2(this, true);
                return;
            }
            return;
        }
        int i15 = atomicInteger.get();
        int i16 = f6965W;
        boolean z11 = (i15 & i16) == i16;
        if ((z4 || z7) && z11) {
            Log.d(str, A.W.h(new StringBuilder(), this.f6983R, "tryReleaseShotInstance: start remove shot instance for raw"), new Object[0]);
            z10.C2(this, true);
        }
    }

    public final void Q(ResultOutputData resultOutputData, P9.o oVar) {
        String metadata;
        if (oVar == null || resultOutputData == null) {
            return;
        }
        v9.f fVar = oVar.f7788r.f7815M;
        TotalCaptureResult captureResult = resultOutputData.getCaptureResult();
        oVar.f7768h = captureResult;
        if (captureResult != null) {
            Boolean bool = (Boolean) d6.K.j(captureResult, d6.I.f20825o0, 47806);
            Boolean bool2 = (Boolean) d6.K.j(captureResult, d6.I.f20829p0, 47806);
            Boolean bool3 = (Boolean) d6.K.j(captureResult, d6.I.f20833q0, 47806);
            Boolean bool4 = (Boolean) d6.K.j(captureResult, d6.I.f20837r0, 47806);
            fVar.f29199F = (bool != null && bool.booleanValue()) || (bool3 != null && bool3.booleanValue()) || ((bool4 != null && bool4.booleanValue()) || (bool2 != null && bool2.booleanValue()));
            Float f10 = (Float) captureResult.get(CaptureResult.LENS_APERTURE);
            if (f10 == null) {
                Log.w(this.f7441a, A.W.h(new StringBuilder(), this.f6983R, "updatePictureInfoIfNeed: aperture is null"), new Object[0]);
            } else {
                fVar.f29223t = f10.floatValue();
            }
            fVar.f29201H = (String) d6.K.j(captureResult, d6.I.f20736N0, 47806);
        }
        if (!resultOutputData.needWriteExif() || (metadata = resultOutputData.getMetadata()) == null) {
            return;
        }
        fVar.f29197D = metadata;
    }

    @Override // P5.AbstractC1013o0, P5.AbstractC1001i0
    public void j(Image image, int i10) {
        if (i10 == 0) {
            Log.i(this.f7441a, LogPrefixUtil.getPrefix("CAPTURE", 6, this.f6979N) + "onImageReceived: quickView", new Object[0]);
            w(f6964V);
            int i11 = this.L.get();
            int i12 = f6966X;
            if ((i11 & i12) == i12) {
                Log.w(this.f7441a, this.f6983R + "onImageReceived: discard the early image because the final image is received, mEarlyImage's timestamp: " + image.getTimestamp(), new Object[0]);
                image.close();
                return;
            }
            if (this.f6974H) {
                Log.w(this.f7441a, A.W.h(new StringBuilder(), this.f6983R, "onImageReceived: has already handle early image"), new Object[0]);
                image.close();
                return;
            }
            Image imageQueueImageToHalPool = null;
            try {
                Log.d(this.f7441a, this.f6983R + "onImageReceived, queueImageToPool E", new Object[0]);
                imageQueueImageToHalPool = ImagePoolAdapter.queueImageToHalPool(image, 0, true);
                Log.d(this.f7441a, this.f6983R + "onImageReceived, queueImageToPool X", new Object[0]);
            } catch (Exception e) {
                Log.e(this.f7441a, this.f6983R + "onImageReceived, queueImageToPool X, error: " + e.getLocalizedMessage(), new Object[0]);
            }
            image.close();
            if (imageQueueImageToHalPool != null) {
                synchronized (this.f6971E) {
                    this.f6970D = imageQueueImageToHalPool;
                    Log.d(this.f7441a, this.f6983R + "onImageReceived: start handle early image, mEarlyImage's timestamp: " + this.f6970D.getTimestamp() + ", mCurrentParallelTaskData: " + this.f6968B, new Object[0]);
                    D();
                }
            }
        }
    }

    public final void w(int i10) {
        synchronized (this.f6978M) {
            AtomicInteger atomicInteger = this.L;
            atomicInteger.set(atomicInteger.get() | i10);
            int i11 = this.L.get();
            String str = this.f7441a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f6983R);
            Locale locale = Locale.ENGLISH;
            sb2.append("changeCallbackState: state: " + i10 + ", after change: " + i11);
            Log.d(str, sb2.toString(), new Object[0]);
            O();
            P();
            Bg.l.u(CameraSchedulers.sImageProcessScheduler, new RunnableC0567h0(this, 7));
        }
    }

    public final void x(long j10) {
        Image pendingEarlyImage = MIVICaptureManager.getPendingEarlyImage(j10);
        if (pendingEarlyImage != null) {
            this.f6970D = pendingEarlyImage;
            Log.i(this.f7441a, LogPrefixUtil.getPrefix("CAPTURE", 6, this.f6979N) + "onImageReceived: quickView", new Object[0]);
            w(f6964V);
            Log.d(this.f7441a, V1.A.c(j10, "checkEarlyImageIfNeed: "), new Object[0]);
            MIVICaptureManager.removePendingEarlyImage(j10);
        }
    }

    public final void y() {
        synchronized (this.f6971E) {
            try {
                if (this.f6970D != null) {
                    Log.d(this.f7441a, this.f6983R + "closeEarlyImage", new Object[0]);
                    this.f6970D.close();
                    ImagePoolAdapter.releaseHalPoolImage(this.f6970D);
                    this.f6970D = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void z() {
        this.f7449l = this.b.f6871F.f6521a.a();
        this.f6979N = b();
        Log.d(this.f7441a, A.W.h(new StringBuilder(), this.f6983R, "generatePictureName"), new Object[0]);
    }
}
