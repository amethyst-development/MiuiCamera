package r9;

import A.C0644w3;
import A.S;
import Bg.l;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.cam.watermark.WatermarkRemover;
import com.xiaomi.onetrack.util.ab;
import f8.C2347b;
import java.io.File;
import java.io.IOException;
import k6.C2838a;
import l6.InterfaceC2892e;
import o6.C3096b;
import p6.C3140b;
import p6.C3141c;
import q6.C3184a;
import r6.C3227a;
import s6.C3318a;
import v6.C3490c;
import v6.C3491d;
import v6.C3492e;
import v6.C3493f;
import v6.C3494g;
import w7.C3593b;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C2838a f27886a;
    public final byte[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2347b f27887c;
    public boolean d = false;
    public final boolean e;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f27888a;
        public final byte[] b;

        public a(byte[] bArr, boolean z4) {
            this.f27888a = z4;
            this.b = bArr;
        }
    }

    public f(C2347b c2347b, byte[] bArr) {
        this.e = false;
        this.b = bArr;
        this.f27887c = c2347b;
        if (bArr.length == 0) {
            Log.w("XmpMetaUtil", "composeLiveShotPicture(): The primary photo of LiveShot is empty", new Object[0]);
            this.e = false;
        } else if (c2347b == null || c2347b.d == 0) {
            Log.d("XmpMetaUtil", "create Exif error", new Object[0]);
            this.e = false;
        } else {
            Log.d("XmpMetaUtil", "jpeg is valid", new Object[0]);
            this.e = true;
        }
        if (this.e) {
            f();
            try {
                this.f27886a.b(bArr);
            } catch (Exception e) {
                Log.e("XmpMetaUtil", "parse jpeg error", e);
                this.e = false;
            }
        }
    }

    @Nullable
    public static C3490c d(boolean z4, WatermarkRemover.b bVar) {
        byte[] bArr;
        Rect rect;
        if (bVar == null || (bArr = bVar.d) == null || (rect = bVar.e) == null) {
            return null;
        }
        C3490c c3490c = new C3490c();
        c3490c.f29093c = bArr.length;
        c3490c.d = rect.right;
        c3490c.e = rect.bottom;
        c3490c.f29094f = rect.left;
        c3490c.f29095g = rect.top;
        c3490c.f29096h = z4;
        c3490c.f29093c = bArr.length;
        c3490c.f29097i.g(bArr);
        return c3490c;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0016  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C3491d e(int i10, Rect rect, boolean z4, boolean z7, boolean z10, boolean z11) {
        C3491d c3494g;
        if (rect == null) {
            return null;
        }
        if (z11) {
            boolean z12 = C3593b.f29847h;
            c3494g = C3593b.C0436b.f29857a.w0() ? new C3494g() : new C3491d();
        }
        c3494g.f29098a = i10;
        c3494g.f29099c = 0;
        c3494g.f29100f = rect.left;
        c3494g.f29101g = rect.top;
        c3494g.d = rect.right;
        c3494g.e = rect.bottom;
        c3494g.f29102h = z4 ? 1 : 0;
        c3494g.f29103i = z7 ? 1 : 0;
        c3494g.f29104j = z10 ? 1 : 0;
        return c3494g;
    }

    @Nullable
    public static C3492e g(byte[] bArr, Rect rect, int i10) {
        if (bArr == null || bArr.length == 0 || rect == null) {
            return null;
        }
        C3492e c3492e = new C3492e();
        c3492e.f29106f = rect.left;
        c3492e.f29107g = rect.top;
        c3492e.d = rect.right;
        c3492e.e = rect.bottom;
        c3492e.f29108h = i10;
        c3492e.f29105c = bArr.length;
        c3492e.f29109i.g(bArr);
        return c3492e;
    }

    @Nullable
    public static C3493f h(boolean z4, WatermarkRemover.b bVar) {
        byte[] bArr;
        Rect rect;
        if (bVar == null || (bArr = bVar.f18234f) == null || (rect = bVar.f18235g) == null) {
            return null;
        }
        C3493f c3493f = new C3493f();
        c3493f.f29093c = bArr.length;
        c3493f.d = rect.right;
        c3493f.e = rect.bottom;
        c3493f.f29094f = rect.left;
        c3493f.f29095g = rect.top;
        c3493f.f29096h = z4;
        c3493f.f29093c = bArr.length;
        c3493f.f29097i.g(bArr);
        return c3493f;
    }

    public final void a(byte[] bArr, byte[] bArr2, int i10, boolean z4, boolean z7, boolean z10, boolean z11, boolean z12, long j10, int i11, String str, boolean z13, int i12, int i13, String[] strArr) {
        int i14;
        int i15;
        if (this.e) {
            this.d = true;
            f();
            if (bArr == null || bArr.length <= 0) {
                return;
            }
            int iL = Ag.d.l(Ag.d.j(0, 4, bArr));
            if (iL != 128) {
                throw new IllegalArgumentException(C0644w3.i("Illegal depth format! 0x80 != ", iL));
            }
            byte[] bArrJ = Ag.d.j(0, Ag.d.l(Ag.d.j(4, 4, bArr)), bArr);
            if (Ag.d.l(Ag.d.j(148, 4, bArrJ)) == 0) {
                Log.e("XmpMetaUtil", "addDepthInfo， depth map length is 0.", new Object[0]);
                return;
            }
            int iL2 = Ag.d.l(Ag.d.j(28, 4, bArrJ));
            Point point = new Point(Ag.d.l(Ag.d.j(8, 4, bArrJ)), Ag.d.l(Ag.d.j(12, 4, bArrJ)));
            int iL3 = Ag.d.l(Ag.d.j(16, 4, bArrJ));
            Point point2 = new Point(Ag.d.l(Ag.d.j(20, 4, bArrJ)), Ag.d.l(Ag.d.j(24, 4, bArrJ)));
            int iL4 = Ag.d.l(Ag.d.j(40, 4, bArrJ));
            int iL5 = Ag.d.l(Ag.d.j(44, 4, bArrJ));
            int iL6 = Ag.d.l(Ag.d.j(36, 4, bArrJ));
            C3318a c3318a = new C3318a();
            c3318a.f28288p = new String[0];
            c3318a.f28291s = new C3184a("depthmap_raw");
            c3318a.f28292t = new C3184a("depthmap_depth");
            c3318a.b = String.valueOf(iL2);
            c3318a.f28277c = point.x + ab.b + point.y;
            c3318a.d = iL3;
            c3318a.e = point2.x + ab.b + point2.y;
            c3318a.f28278f = iL4;
            c3318a.f28279g = iL5;
            c3318a.f28280h = z13;
            c3318a.f28281i = i10;
            c3318a.f28282j = 1;
            c3318a.f28284l = i11;
            c3318a.f28285m = Build.PRODUCT;
            c3318a.f28287o = iL6;
            c3318a.f28286n = androidx.concurrent.futures.a.e(i13, "");
            if (strArr == null) {
                c3318a.f28288p = new String[0];
            } else {
                c3318a.f28288p = strArr;
            }
            byte[] bArrJ2 = Ag.d.j(152, Ag.d.l(Ag.d.j(148, 4, bArrJ)), bArr);
            C3184a c3184a = c3318a.f28291s;
            c3184a.g(bArr2);
            C3184a c3184a2 = c3318a.f28292t;
            c3184a2.g(bArrJ2);
            c3318a.f28289q = c3184a.b;
            int i16 = c3184a2.b;
            c3318a.f28290r = i16;
            c3184a.f27625c = i16;
            int iL7 = Ag.d.l(Ag.d.j(28, 4, bArrJ));
            Log.d("PortraitDepthMap", C0644w3.i("depth version:", iL7), new Object[0]);
            if (iL7 < 3) {
                if ((z4 ? 2 : i12) > 0) {
                    i15 = 5;
                    i14 = z11 ? z12 ? 70 : 40 : z12 ? 30 : 10;
                } else {
                    i14 = -1;
                    i15 = -1;
                }
                c3318a.b = null;
                c3318a.f28278f = i15;
                c3318a.f28279g = i14;
            }
            C3227a c3227a = new C3227a();
            String strValueOf = String.valueOf(j10);
            c3227a.b = new t6.b(strValueOf);
            c3227a.f27868c = new t6.d(strValueOf);
            c3227a.d = new t6.c(strValueOf);
            c3227a.f27867a = c3318a;
            this.f27886a.a(c3227a);
            String strValueOf2 = String.valueOf(Ag.d.l(Ag.d.j(28, 4, bArrJ)));
            C2347b c2347b = this.f27887c;
            c2347b.R("depthMapVersion", strValueOf2);
            c2347b.R("depthMapBlurLevel", String.valueOf(Ag.d.l(Ag.d.j(16, 4, bArrJ))));
            if (z10) {
                c2347b.R("frontMirror", z7 ? IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE : SessionDescription.SUPPORTED_SDP_VERSION);
            }
            if (!TextUtils.isEmpty(str) && TextUtils.equals(l.l(255, z11), str)) {
                c2347b.R("algorithmComment", l.l(Ag.d.l(Ag.d.j(32, 4, bArrJ)), z11));
            }
        }
    }

    public final void b(long j10, String str, boolean z4) {
        if (this.e) {
            this.d = true;
            f();
            boolean z7 = false;
            boolean z10 = Build.VERSION.SDK_INT >= 36;
            C2838a c2838a = this.f27886a;
            c2838a.getClass();
            C3096b c3096b = new C3096b();
            c3096b.f27146a = null;
            c3096b.e = false;
            c3096b.f27148f = "empty";
            c3096b.f27149g = true;
            c3096b.f27150h = null;
            c3096b.f27151i = null;
            if (str == null || str.equals("empty")) {
                Log.w("MiCameraProp", "composeLiveShotPicture(): The corresponding movie of LiveShot is empty", new Object[0]);
            } else {
                File file = new File(str);
                if (file.exists()) {
                    int length = (int) file.length();
                    if (length == 0) {
                        Log.w("MiCameraProp", "composeLiveShotPicture(): The corresponding movie of LiveShot length is 0", new Object[0]);
                    } else {
                        c3096b.f27147c = length;
                        z7 = true;
                    }
                } else {
                    Log.w("MiCameraProp", "composeLiveShotPicture(): not found LiveShot movie file ".concat(str), new Object[0]);
                }
            }
            c3096b.e = z7;
            c3096b.f27148f = "empty";
            c3096b.b = str;
            c3096b.d = j10;
            if (z10) {
                c3096b.f27150h = new C3141c(j10, c3096b.f27147c);
            } else {
                c3096b.f27150h = new C3140b(j10, c3096b.f27147c);
            }
            c2838a.f23277a = c3096b;
            C3096b c3096b2 = this.f27886a.f23277a;
            c3096b2.f27149g = z4;
            if (c3096b2.e) {
                this.f27887c.R("motionPhoto", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
            }
        }
    }

    public final void c(int i10, boolean z4, int i11, WatermarkRemover.b bVar, boolean z7, boolean z10, boolean z11, boolean z12) {
        if (!this.e) {
            Log.d("XmpMetaUtil", "jpegIsValid", new Object[0]);
            return;
        }
        if (bVar == null) {
            Log.i("XmpMetaUtil", S.g(4, new StringBuilder("addWaterInfo wmRemoverInfo == null | caller=")), new Object[0]);
            return;
        }
        this.d = true;
        f();
        C3492e c3492eG = g(bVar.b, bVar.f18233c, i10);
        C3490c c3490cD = d(z4, bVar);
        C3493f c3493fH = h(z4, bVar);
        C3491d c3491dE = e(i11, bVar.f18232a, z7, z10, z11, z12);
        this.f27886a.a(c3492eG);
        this.f27886a.a(c3490cD);
        this.f27886a.a(c3493fH);
        this.f27886a.a(c3491dE);
    }

    public final void f() {
        if (this.f27886a == null) {
            C2838a c2838a = new C2838a();
            this.f27886a = c2838a;
            c2838a.d = this.f27887c;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0049 A[Catch: IOException -> 0x0053, TryCatch #0 {IOException -> 0x0053, blocks: (B:22:0x003f, B:24:0x0049, B:25:0x004c), top: B:30:0x003f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final a i() {
        boolean z4;
        byte[] bArr;
        C2838a c2838a;
        InterfaceC2892e interfaceC2892e;
        C2838a c2838a2 = this.f27886a;
        if (c2838a2 == null || !(c2838a2.f23277a.e || c2838a2.b.f27155c)) {
            Log.d("XmpMetaUtil", "xmp is invalide reture origin jpeg", new Object[0]);
        } else {
            if (this.d) {
                z4 = this.e;
                bArr = this.b;
                if (!z4 && (c2838a = this.f27886a) != null) {
                    try {
                        byte[] bArrD = c2838a.d(bArr);
                        interfaceC2892e = this.f27886a.f23278c;
                        if (interfaceC2892e != null) {
                            interfaceC2892e.release();
                        }
                        return new a(bArrD, true);
                    } catch (IOException e) {
                        Log.e("XmpMetaUtil", "writeToJpeg error", e);
                        return new a(bArr, false);
                    }
                }
                return new a(bArr, false);
            }
            Log.d("XmpMetaUtil", "The data remains unmodified.", new Object[0]);
        }
        z4 = false;
        bArr = this.b;
        if (!z4) {
            return new a(bArr, false);
        }
        byte[] bArrD2 = c2838a.d(bArr);
        interfaceC2892e = this.f27886a.f23278c;
        if (interfaceC2892e != null) {
        }
        return new a(bArrD2, true);
    }
}
