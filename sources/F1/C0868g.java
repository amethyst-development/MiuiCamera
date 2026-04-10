package F1;

import A.C0594m2;
import A.P;
import A.W;
import Ae.a;
import V0.b;
import V0.c;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.hardware.HardwareBuffer;
import android.location.Location;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Size;
import android.view.Surface;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import b3.C1345e;
import com.android.camera.R;
import com.android.camera.effect.EffectController;
import com.android.camera.log.DumpTrace;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.texture.CameraNativeTool;
import f8.C2347b;
import ja.C2811d;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import la.C2897b;
import ma.C2972a;
import n9.C3012E;
import rf.C3247e;
import vc.EnumC3506b;
import ve.C3508a;
import w7.C3593b;
import ye.C3724b;
import ye.EnumC3723a;
import ze.C3786a;
import ze.C3787b;

/* JADX INFO: renamed from: F1.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0868g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f2605a;
    public Object b = EGL14.EGL_NO_SURFACE;

    public C0868g(Ma.a aVar) {
        this.f2605a = aVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:114:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x01c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap b(A a10, u uVar, boolean z4) throws Throwable {
        Bitmap bitmap;
        Bitmap bitmapCopy;
        EnumC3723a enumC3723a;
        String str;
        Drawable drawable;
        int i10;
        boolean z7;
        EnumC3723a enumC3723a2;
        EnumC3723a enumC3723a3 = EnumC3723a.b;
        if (!z4 || (bitmap = a10.f2537c.f2643g) == null) {
            bitmap = a10.f2545m.f2635h;
        }
        if (bitmap == null || bitmap.isRecycled()) {
            bitmapCopy = null;
        } else {
            Bitmap.Config config = bitmap.getConfig();
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            bitmapCopy = bitmap.copy(config, true);
        }
        int iK = com.android.camera.data.data.h.K();
        if (iK == P0.d.f6479w) {
            enumC3723a = enumC3723a3;
            str = "TypefaceUtil.FONT_MIPRO_PATH";
        } else {
            int iU = EffectController.q().u();
            int iF = EffectController.q().f();
            int iE = EffectController.q().e();
            int iH = EffectController.q().h();
            v9.f fVar = new v9.f();
            fVar.b(com.android.camera.data.data.o.J());
            fVar.f29228y = 228;
            a6.e eVar = new a6.e(bitmapCopy.getWidth(), bitmapCopy.getHeight(), 0, 0);
            P9.p pVar = new P9.p();
            pVar.f7852n = iH;
            pVar.f7854o = iU;
            pVar.f7855p = iF;
            pVar.f7856q = iE;
            pVar.f7857r = EffectController.q().j(iU);
            pVar.f7858s = EffectController.q().v(iF);
            pVar.f7859t = EffectController.q().r(iE);
            pVar.f7848l = EffectController.q().l();
            pVar.f7850m = EffectController.q().n();
            EffectController.z(EffectController.q().d);
            pVar.f7845j0 = eVar.f10707c;
            pVar.f7849l0 = eVar.d;
            pVar.f7815M = fVar;
            P0.c cVarC = EffectController.q().c();
            pVar.f7827Y = cVarC;
            int i11 = pVar.f7850m;
            int i12 = pVar.f7852n;
            int i13 = pVar.f7854o;
            int i14 = pVar.f7855p;
            int i15 = pVar.f7856q;
            int i16 = pVar.f7857r;
            int i17 = pVar.f7858s;
            int i18 = pVar.f7859t;
            enumC3723a = enumC3723a3;
            ArrayList<Bitmap> arrayList = pVar.f7845j0;
            str = "TypefaceUtil.FONT_MIPRO_PATH";
            Rect rect = pVar.f7847k0;
            ArrayList<String> arrayList2 = pVar.f7849l0;
            b.a aVar = new b.a();
            aVar.f8864c = iK;
            aVar.d = i11;
            aVar.b = i12;
            aVar.e = i13;
            aVar.f8865f = i16;
            aVar.f8866g = i14;
            aVar.f8867h = i17;
            aVar.f8868i = i15;
            aVar.f8869j = i18;
            aVar.f8870k = cVarC;
            V0.e eVar2 = new V0.e(new V0.f(), new V0.b(aVar), null, false, new Size(bitmapCopy.getWidth(), bitmapCopy.getHeight()), new Size(bitmapCopy.getWidth(), bitmapCopy.getHeight()), 0, 0, 0, 0, arrayList, rect, arrayList2);
            V0.h hVarA = c.a.f8872a.a();
            Log.d("JpegProcessUtil", "processorJpegSync size : " + eVar2.f8877g + " from: " + DumpTrace.getCallers(3), new Object[0]);
            HardwareBuffer hardwareBufferBitmapToHardwareBuffer = CameraNativeTool.bitmapToHardwareBuffer(bitmapCopy);
            eVar2.f8875c = hardwareBufferBitmapToHardwareBuffer;
            if (hardwareBufferBitmapToHardwareBuffer == null) {
                Log.d("BitmapProcessorRequest", "bitmapToYuvHardwareBuffer: failed", new Object[0]);
            } else {
                Log.d("BitmapProcessorRequest", "bitmapToYuvHardwareBuffer: success", new Object[0]);
            }
            hVarA.b(eVar2);
            HardwareBuffer hardwareBuffer = eVar2.f8875c;
            if (hardwareBuffer == null) {
                Log.d("BitmapProcessorRequest", "hardwareBufferToBitmap: is null", new Object[0]);
            } else {
                CameraNativeTool.hardwareBufferToBitmap(hardwareBuffer, bitmapCopy);
                eVar2.f8875c.close();
                Log.d("BitmapProcessorRequest", "hardwareBufferToBitmap: success", new Object[0]);
            }
            Log.d("JpegProcessUtil", "processSync: done", new Object[0]);
        }
        String str2 = a10.f2547o.b;
        uVar.getClass();
        str2.getClass();
        switch (str2) {
            case "0":
                int i19 = uVar.d;
                int i20 = uVar.e;
                int width = bitmapCopy.getWidth();
                int height = bitmapCopy.getHeight();
                float f10 = width;
                float f11 = height;
                float f12 = i19;
                float f13 = i20;
                float f14 = f10 / f11 > f12 / f13 ? f13 / f11 : f12 / f10;
                Matrix matrix = new Matrix();
                matrix.postScale(f14, f14);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCopy, 0, 0, width, height, matrix, true);
                return Bitmap.createBitmap(bitmapCreateBitmap, (bitmapCreateBitmap.getWidth() - i19) / 2, (bitmapCreateBitmap.getHeight() - i20) / 2, i19, i20);
            case "1":
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(uVar.d, uVar.e, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap2);
                float f15 = uVar.d;
                float f16 = uVar.e;
                Paint paint = new Paint();
                if (uVar.f2639g.f2549q.d) {
                    paint.setColor(ViewCompat.MEASURED_STATE_MASK);
                } else {
                    paint.setColor(-1);
                }
                canvas.drawRect(f15, f16, 0.0f, 0.0f, paint);
                Bitmap bitmapC = G1.b.c(bitmapCopy, uVar.f2636a, uVar.b);
                float f17 = uVar.f2637c;
                canvas.drawBitmap(bitmapC, f17, f17, (Paint) null);
                return bitmapCreateBitmap2;
            case "2":
                Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(uVar.d, uVar.e, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap3);
                float f18 = uVar.d;
                float f19 = uVar.e;
                Paint paint2 = new Paint();
                if (uVar.f2639g.f2549q.d) {
                    paint2.setColor(ViewCompat.MEASURED_STATE_MASK);
                } else {
                    paint2.setColor(-1);
                }
                canvas2.drawRect(f18, f19, 0.0f, 0.0f, paint2);
                Bitmap bitmapC2 = G1.b.c(bitmapCopy, uVar.f2636a, uVar.b);
                float f20 = uVar.f2637c;
                canvas2.drawBitmap(bitmapC2, f20, f20, (Paint) null);
                int iC = androidx.appcompat.widget.a.c(R.dimen.d9i, uVar.f2638f, uVar.b + uVar.f2637c);
                Bitmap bitmapC3 = G1.b.c(bitmapC2, uVar.d, uVar.e);
                A a11 = uVar.f2639g;
                C2347b c2347b = a11.f2545m.f2634g;
                Location locationB = q3.b.j().f27599a.b();
                double[] dArrL = c2347b.l();
                if (locationB != null && dArrL != null) {
                    locationB.setLatitude(dArrL[0]);
                    locationB.setLongitude(dArrL[1]);
                }
                double dF = c2347b.f(ExifInterface.TAG_EXPOSURE_TIME);
                C1345e.e(Global.getApplication());
                C1345e.b(Global.getApplication(), locationB);
                EnumC3506b enumC3506b = EnumC3506b.e;
                long jLongValue = c2347b.h().longValue();
                int iG = c2347b.g(ExifInterface.TAG_PHOTOGRAPHIC_SENSITIVITY, 0);
                C3012E c3012e = C3012E.f26691a;
                C3012E.d();
                boolean z10 = C2972a.f24138a;
                long j10 = (long) (dF * 1000000000);
                float f21 = (float) c2347b.f(ExifInterface.TAG_APERTURE_VALUE);
                short sF = (short) c2347b.f(ExifInterface.TAG_FOCAL_LENGTH_IN_35MM_FILM);
                boolean z11 = a11.f2551s.f2633f;
                boolean z12 = a11.f2550r.e;
                boolean z13 = C3593b.f29847h;
                C3593b.C0436b.f29857a.o();
                boolean z14 = a11.f2549q.d;
                boolean z15 = !z14;
                C2897b c2897b = D5.b.a().b;
                c2897b.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i21 = C2811d.ic_cv_logo;
                String str3 = new SimpleDateFormat(Global.getContext().getResources().getString(ja.e.time_stamp_date_format_minute), Locale.ENGLISH).format(new Date(jLongValue));
                String strD = C2972a.d(locationB);
                StringBuilder sb2 = new StringBuilder();
                if (sF > 0) {
                    sb2.append((int) sF);
                    sb2.append("mm  ");
                }
                if (f21 > 0.0f) {
                    sb2.append("f/");
                    sb2.append(f21);
                    sb2.append("  ");
                }
                if (j10 > 0) {
                    sb2.append(C2972a.b(j10));
                    sb2.append("s  ");
                }
                if (iG >= 0) {
                    sb2.append(ExifInterface.TAG_RW2_ISO);
                    sb2.append(iG);
                }
                String string = sb2.toString();
                Drawable drawable2 = ContextCompat.getDrawable(Global.getApplication(), i21);
                if (j10 == 0 || iG == 0 || sF == 0 || f21 == 0.0f) {
                    Log.w("CloudWatermark", "processPictureEditWatermark use sample style:  type " + enumC3506b + ",et:" + j10 + ",iso:" + iG + ",35mmLens:" + ((int) sF) + ",aperture:" + f21, new Object[0]);
                    str3 = "2022.07.04  12:17";
                    strD = "33°35'16\"N  7°36'50\"W";
                    string = "23mm  f/1.9  1/1102s  ISO200";
                    drawable = ContextCompat.getDrawable(Global.getApplication(), i21);
                } else {
                    drawable = drawable2;
                }
                Drawable drawable3 = ContextCompat.getDrawable(Global.getApplication(), !z14 ? C2811d.ic_cv_xiaomi_logo : C2811d.ic_cv_xiaomi_logo_black_bg);
                C3787b c3787b = new C3787b();
                c3787b.f30788a = new C3724b();
                int width2 = bitmapC3.getWidth();
                int width3 = bitmapC3.getWidth();
                String str4 = c2897b.f23840a.b;
                if (TextUtils.isEmpty(str4)) {
                    int i22 = Ae.a.f918a;
                    str4 = "XIAOMI";
                }
                String str5 = c2897b.f23840a.f23045c;
                if (TextUtils.isEmpty(str5)) {
                    str5 = "PHONE";
                }
                float fMin = ((((z11 && strD != null && strD.length() != 0) || (z12 && str3 != null && str3.length() != 0)) ? 168.0f : 138.0f) * Integer.min(width2, width3)) / 1080;
                Size size = new Size(width2, P9.B.m(C3247e.q(fMin - (fMin % Math.max(1.0f, 2 * 1.0f)), 1.0f)));
                int i23 = Ae.a.f918a;
                float fB = a.C0002a.b(width2, width3);
                int width4 = size.getWidth();
                int height2 = size.getHeight();
                new Size(0, 0);
                String str6 = Ae.c.f920a;
                String str7 = Ae.c.f920a;
                String str8 = str;
                kotlin.jvm.internal.l.e(str7, str8);
                TextPaint textPaintD = a.C0002a.d(Ae.c.a(1, str7, "'wght' 500", "sans-serif-medium"), 30 * fB, ViewCompat.MEASURED_STATE_MASK, null, 0.0f, 24);
                String str9 = Ae.c.f920a;
                kotlin.jvm.internal.l.e(str9, str8);
                TextPaint textPaintD2 = a.C0002a.d(Ae.c.c(92, str9, "'wght' 300", com.google.android.exoplayer2.C.SANS_SERIF_NAME), 22 * fB, C3787b.b, null, 0.0f, 24);
                textPaintD2.setLetterSpacing(0.05f);
                if (z14) {
                    textPaintD.setColor(a.C0002a.e(textPaintD.getColor()));
                    textPaintD2.setColor(a.C0002a.e(textPaintD2.getColor()));
                    i10 = ViewCompat.MEASURED_STATE_MASK;
                } else {
                    i10 = -1;
                }
                C3724b c3724b = c3787b.f30788a;
                c3724b.b = 20;
                c3724b.f30416a = 26;
                String content = C3724b.a(str4, str5);
                c3724b.getClass();
                kotlin.jvm.internal.l.f(content, "content");
                Locale locale = Locale.ROOT;
                String lowerCase = content.toLowerCase(locale);
                kotlin.jvm.internal.l.e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                if (!Cg.p.Q(lowerCase, "17 ultra by leica", false)) {
                    String lowerCase2 = content.toLowerCase(locale);
                    kotlin.jvm.internal.l.e(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    z7 = Cg.p.Q(lowerCase2, "leitzphone powered by xiaomi", false);
                }
                int length = content.length();
                int i24 = c3724b.b;
                if (length <= i24) {
                    enumC3723a2 = EnumC3723a.f30414a;
                } else {
                    int i25 = i24 + 1;
                    int i26 = c3724b.f30416a;
                    int length2 = content.length();
                    enumC3723a2 = ((i25 > length2 || length2 > i26) && !z7) ? EnumC3723a.f30415c : enumC3723a;
                }
                StringBuilder sbG = P.g("logo: ", str4, " brand: ", str5, " deviceNameLengthType: ");
                sbG.append(enumC3723a2);
                android.util.Log.d("WaterMakerLeica", sbG.toString());
                if (enumC3723a2 == enumC3723a) {
                    textPaintD.setTextSize(25 * fB);
                }
                Bitmap bitmapJ = C3508a.j(C3508a.l(new C3786a(fB, (str5 == null || str5.length() == 0) ? null : new ve.p(str5, textPaintD), (string == null || string.length() == 0) ? null : new ve.p(string, textPaintD), (!z12 || str3 == null || str3.length() == 0) ? null : new ve.p(str3, textPaintD2), (!z11 || strD == null || strD.length() == 0) ? null : new ve.p(strD, textPaintD2), drawable, drawable3, enumC3723a2, z15), width4, height2, 0, 0, 0, 28).m(i10), null, null, 0, 0, 31);
                Log.w("CloudWatermark", W.a(jCurrentTimeMillis, "ms", new StringBuilder("processPictureEditWatermark: addPreviewWatermark cost=")), new Object[0]);
                canvas2.drawBitmap(bitmapJ, 0.0f, iC, (Paint) null);
                return bitmapCreateBitmap3;
            default:
                return bitmapCopy;
        }
    }

    public void a(Object obj) {
        if (((EGLSurface) this.b) != EGL14.EGL_NO_SURFACE) {
            throw new IllegalStateException("surface already created");
        }
        Ma.a aVar = (Ma.a) this.f2605a;
        aVar.getClass();
        if (!(obj instanceof Surface) && !(obj instanceof SurfaceTexture)) {
            throw new RuntimeException(C0594m2.e(obj, "invalid surface: "));
        }
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(aVar.f5203a, aVar.f5204c, obj, new int[]{12344}, 0);
        Ma.a.a("eglCreateWindowSurface");
        if (eGLSurfaceEglCreateWindowSurface == null) {
            throw new RuntimeException("surface was null");
        }
        this.b = eGLSurfaceEglCreateWindowSurface;
    }

    public void c() {
        EGLSurface eGLSurface = (EGLSurface) this.b;
        Ma.a aVar = (Ma.a) this.f2605a;
        MIGL.eglMakeCurrent(aVar.f5203a, eGLSurface, eGLSurface, aVar.b);
    }

    public void d() {
        if (EGL14.eglSwapBuffers(((Ma.a) this.f2605a).f5203a, (EGLSurface) this.b)) {
            return;
        }
        Log.d("EglSurfaceBase", "WARNING: swapBuffers() failed", new Object[0]);
    }
}
