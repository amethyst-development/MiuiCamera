package F1;

import A.B2;
import A.C0644w3;
import Xb.C1115e;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import com.android.camera.data.observeable.RxData;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.google.android.apps.photos.api.PhotosOemApi;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.xiaomi.camera.image_printer.hannto.bean.StatusBean;
import h0.AbstractC2668c;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.io.Serializable;
import java.util.Arrays;
import s0.C3294f;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class A extends AbstractC2668c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2536a = "PrintProcessManager";
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x f2537c;
    public final x d;
    public final x e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final x f2538f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final x f2539g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final x f2540h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final x f2541i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f2542j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2543k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2544l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final t f2545m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final t f2546n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final t f2547o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final t f2548p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final t f2549q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final t f2550r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final t f2551s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final RxData<Integer> f2552t;

    public A() {
        x xVar = new x(0);
        this.f2537c = xVar;
        this.d = xVar;
        this.e = xVar;
        this.f2538f = xVar;
        this.f2539g = xVar;
        this.f2540h = xVar;
        this.f2541i = xVar;
        this.f2542j = "idle";
        this.f2543k = 1;
        t tVar = new t(0);
        this.f2545m = tVar;
        this.f2546n = tVar;
        this.f2547o = tVar;
        this.f2548p = tVar;
        this.f2549q = tVar;
        this.f2550r = tVar;
        this.f2551s = tVar;
        RxData<Integer> rxData = new RxData<>(1);
        rxData.a(null).observeOn(AndroidSchedulers.mainThread()).subscribe(new z(new y(this, 0), 0));
        this.f2552t = rxData;
    }

    public static boolean a(int i10) {
        return ((i10 & 112) > 1) | ((i10 & 48) > 1 || (i10 & 144) > 1 || (i10 & 224) > 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static G b(A a10, StatusBean.Result result, boolean z4, int[] iArr, int i10) {
        int i11;
        Integer battery;
        if ((i10 & 2) != 0) {
            z4 = false;
        }
        boolean z7 = (i10 & 4) != 0;
        if ((i10 & 8) != 0) {
            iArr = null;
        }
        String str = a10.f2536a;
        if (z4) {
            String string = Arrays.toString(iArr);
            kotlin.jvm.internal.l.e(string, "toString(...)");
            Log.d(str, "checkPrinterStatusValid: " + result + ", ignore: " + string, new Object[0]);
        } else {
            String string2 = Arrays.toString(iArr);
            kotlin.jvm.internal.l.e(string2, "toString(...)");
            LogC.v(str, "checkPrinterStatusValid: " + result + ", ignore: " + string2, new Object[0]);
        }
        if (result == null) {
            i11 = 0;
        } else {
            Integer battery2 = result.getBattery();
            if ((battery2 != null && battery2.intValue() == 0) || ((battery = result.getBattery()) != null && 16 == battery.intValue())) {
                i11 = 32;
            } else if (PhotosOemApi.PATH_PROCESSING_DATA.equals(result.getCategory())) {
                if (!z4) {
                    String subCategory = result.getSubCategory();
                    a10.f2542j = String.valueOf(subCategory);
                    if ("cool_down".equals(subCategory)) {
                        a10.h(160, (a10.c() & 160) == 0);
                    }
                    a10.h(2, true);
                    return new G(Boolean.TRUE);
                }
                i11 = 96;
            } else if (IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR.equals(result.getCategory())) {
                Log.e(str, "printerStatusError: " + result, new Object[0]);
                Integer error = result.getError();
                kotlin.jvm.internal.l.e(error, "getError(...)");
                int iIntValue = error.intValue();
                if (iIntValue == -7208) {
                    i11 = 224;
                } else if (iIntValue == -7201) {
                    i11 = 208;
                } else if (iIntValue == -7107 || iIntValue == -7110) {
                    i11 = 128;
                } else if (iIntValue == -7109) {
                    i11 = 144;
                } else if (iIntValue == -7002) {
                    i11 = 80;
                } else if (iIntValue != -7001) {
                    switch (iIntValue) {
                        case -7205:
                        case -7203:
                            break;
                        case -7204:
                            i11 = PsExtractor.VIDEO_STREAM_MASK;
                            break;
                        default:
                            switch (iIntValue) {
                                case -7104:
                                    i11 = 176;
                                    break;
                                case -7103:
                                    i11 = 192;
                                    break;
                                case -7102:
                                    i11 = 64;
                                    break;
                                case -7101:
                                    i11 = 48;
                                    break;
                                default:
                                    if (iIntValue / 10 != -710 || iIntValue >= -7102) {
                                        i11 = 256;
                                        break;
                                    }
                                    break;
                            }
                            break;
                    }
                } else {
                    i11 = 112;
                }
            } else {
                if ("idle".equals(result.getCategory())) {
                    a10.f(1);
                    return new G(Boolean.TRUE);
                }
                i11 = 0;
            }
        }
        Log.d(str, C0644w3.i("checkPrinterStatusValid: ", i11), new Object[0]);
        if (iArr != null && Xe.k.D(iArr, i11)) {
            Log.d(str, C0644w3.i("checkPrinterStatusValid: ignore error ", i11), new Object[0]);
            return new G(Boolean.TRUE);
        }
        if (i11 == 0) {
            return new G(null);
        }
        boolean z10 = !z7;
        if ((a10.c() & 65520) == i11) {
            z10 = !z4;
        }
        a10.h(i11, z10);
        return new G(Boolean.FALSE);
    }

    public static boolean d(int i10) {
        int i11 = i10 & 65520;
        return 16 <= i11 && i11 < 257;
    }

    @Override // h0.AbstractC2668c
    public final boolean achieveEndOfCycle() {
        return false;
    }

    public final int c() {
        Serializable serializable = this.f2552t.b;
        kotlin.jvm.internal.l.e(serializable, "get(...)");
        return ((Number) serializable).intValue();
    }

    public final void e() {
        f(1);
        this.f2542j = "idle";
        this.f2544l = false;
    }

    public final void f(int i10) {
        int i11 = (this.f2543k & 15) | i10;
        this.f2543k = i11;
        this.f2552t.b(Integer.valueOf(i11));
        Log.d(this.f2536a, B2.e(this.f2543k, i10, "update state ", ",  value:"), new Object[0]);
    }

    public final void g(Bitmap bitmap) {
        Bitmap bitmap2;
        int i10 = this.f2537c.f2640a;
        t tVar = this.f2545m;
        tVar.f2635h = bitmap != null ? C1115e.h(C3294f.k(i10), bitmap) : null;
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.W0() || (bitmap2 = tVar.f2635h) == null) {
            return;
        }
        ColorSpace colorSpace = ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        kotlin.jvm.internal.l.e(colorSpace, "get(...)");
        C1115e.m(bitmap2, colorSpace);
    }

    public final void h(int i10, boolean z4) {
        if (!z4) {
            f(i10);
            return;
        }
        this.f2552t.c(Integer.valueOf(i10));
        Log.d(this.f2536a, C0644w3.i("update state silently: ", c()), new Object[0]);
    }

    @Override // h0.AbstractC2668c
    public final void rollbackData() {
        e();
    }
}
