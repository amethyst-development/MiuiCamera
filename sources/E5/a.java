package E5;

import A.B2;
import A.N2;
import A.O;
import A.Q;
import A.W;
import A3.H2;
import D5.f;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Pair;
import androidx.core.content.ContextCompat;
import com.android.camera.effect.renders.p;
import com.android.camera.log.Log;
import ec.e;
import f6.AbstractC2337b;
import f6.AbstractC2339d;
import f6.C2340e;
import p9.C3148b;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2177g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2178h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2179i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f2180j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f2181k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f2182l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final AbstractC2339d f2183m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f2184n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final e f2185o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f2186p;

    public a(int i10, int i11, int i12, String str, boolean z4, boolean z7, e eVar, c cVar, boolean z10) {
        int iE;
        float f10;
        String str2;
        long j10;
        F5.a aVar;
        Pair pair;
        int i13;
        int iE2;
        super(i10, i11, i12);
        this.f2184n = z4;
        this.d = z7;
        this.f2185o = eVar;
        this.f2186p = z10;
        float fMin = Math.min(i10, i11) / 3000.0f;
        boolean z11 = cVar.f2199c;
        String str3 = cVar.b;
        if (z11 || cVar.d) {
            boolean z12 = F5.a.f2742A;
            long jCurrentTimeMillis = System.currentTimeMillis();
            float f11 = 76.0f * fMin;
            boolean z13 = C2340e.f22009x;
            String str4 = Ae.c.f920a;
            TextPaint textPaintO = F5.a.o(Ae.c.a(1, Ae.c.f920a, "'wght' 630", "sans-serif-medium"), f11);
            Paint.FontMetricsInt fontMetricsInt = textPaintO.getFontMetricsInt();
            String str5 = cVar.f2198a;
            int iCeil = (int) Math.ceil(textPaintO.measureText(str5));
            int i14 = fontMetricsInt.descent - fontMetricsInt.ascent;
            Log.i("WestCoastDeviceWaterMarkTexture", "newInstance: logoSize=" + f11 + ", " + iCeil + "x" + i14, new Object[0]);
            StringBuilder sb2 = new StringBuilder(" ");
            sb2.append(str3);
            String string = sb2.toString();
            string = string.endsWith(" | ") ? string : string.concat(" | ");
            TextPaint textPaintO2 = F5.a.o(C2340e.q(), f11);
            Paint.FontMetricsInt fontMetricsInt2 = textPaintO2.getFontMetricsInt();
            int iCeil2 = (int) Math.ceil(textPaintO2.measureText(string));
            Log.i("WestCoastDeviceWaterMarkTexture", B2.e(iCeil2, fontMetricsInt2.descent - fontMetricsInt2.ascent, "newInstance: productSize = ", "x"), new Object[0]);
            int iRound = Math.round(8.0f * fMin);
            Drawable drawable = ContextCompat.getDrawable(C3148b.f27472a, zb.b.ic_west_coast);
            int iRound2 = Math.round(404.0f * fMin);
            int iRound3 = Math.round(112.0f * fMin);
            int i15 = iCeil + iCeil2 + iRound + iRound2;
            int iMax = Math.max(i14, iRound3);
            StringBuilder sb3 = new StringBuilder("newInstance: ratio=");
            sb3.append(fMin);
            sb3.append(", logoWidth=");
            sb3.append(iCeil);
            sb3.append(", productWidth=");
            androidx.concurrent.futures.a.h(sb3, iCeil2, ", iconPadding=", iRound, ", iconSize=");
            androidx.concurrent.futures.a.h(sb3, iRound2, "x", iRound3, ", size = ");
            iE = 0;
            Log.i("WestCoastDeviceWaterMarkTexture", O.c(sb3, i15, iMax, "x"), new Object[0]);
            if (TextUtils.isEmpty(str)) {
                j10 = jCurrentTimeMillis;
                f10 = fMin;
                str2 = "WestCoastDeviceWaterMarkTexture";
                aVar = new F5.a(i15, iMax, true, z7, fMin, str5, textPaintO, iRound, drawable, iRound2, iRound3, string, textPaintO2, str, textPaintO2);
            } else {
                f10 = fMin;
                str2 = "WestCoastDeviceWaterMarkTexture";
                j10 = jCurrentTimeMillis;
                TextPaint textPaintO3 = F5.a.o(C2340e.q(), f10 * 74.0f);
                Paint.FontMetricsInt fontMetricsInt3 = textPaintO3.getFontMetricsInt();
                int iCeil3 = (int) Math.ceil(textPaintO3.measureText(str));
                int i16 = fontMetricsInt3.descent - fontMetricsInt3.ascent;
                int iMax2 = Math.max(i15, iCeil3);
                int i17 = F5.a.f2742A ? 12 : 28;
                Log.i(str2, B2.e(iCeil3, i16, "newInstance: secondLineSize = ", "x"), new Object[0]);
                aVar = new F5.a(iMax2, iMax + ((int) (i17 * f10)) + i16, false, z7, f10, str5, textPaintO, iRound, drawable, iRound2, iRound3, string, textPaintO2, str, textPaintO3);
            }
            Log.d(str2, W.a(j10, "ms", new StringBuilder("newInstance: cost=")), new Object[0]);
            this.f2183m = aVar;
        } else {
            String str6 = cVar.f2198a;
            this.f2183m = C2340e.r(f.c(str6), str, fMin, z7, str6, N2.g(" ", str3));
            f10 = fMin;
            iE = 0;
        }
        int iD = this.f2183m.d();
        this.f2181k = iD;
        int iA = this.f2183m.a();
        this.f2182l = iA;
        if (z10) {
            int iRound4 = Math.round(130.0f * f10) & (-2);
            int iRound5 = Math.round(108.0f * f10) & (-2);
            if (z4) {
                iE2 = f.e(i10, i11);
                i13 = i10;
            } else {
                i13 = i10;
                iE2 = iE;
            }
            if (i13 > i11) {
                int iOrdinal = eVar.ordinal();
                if (iOrdinal == 2) {
                    iRound5 = H2.a(i11, iRound5, iA, iE2);
                } else if (iOrdinal == 3) {
                    iRound5 += iE2;
                } else if (iOrdinal == 4) {
                    iRound4 = (i13 - iRound4) - iD;
                    iRound5 = H2.a(i11, iRound5, iA, iE2);
                } else if (iOrdinal == 6) {
                    iRound4 = (i13 - iD) / 2;
                    iRound5 = H2.a(i11, iRound5, iA, iE2);
                } else if (iOrdinal != 7) {
                    iRound4 = iOrdinal != 8 ? (i13 - iRound4) - iD : (i13 - iD) / 2;
                    iRound5 += iE2;
                } else {
                    iRound4 = (i13 - iD) / 2;
                    iRound5 = (i11 - iA) / 2;
                }
            } else {
                int iOrdinal2 = eVar.ordinal();
                if (iOrdinal2 == 2) {
                    iRound4 += iE2;
                } else if (iOrdinal2 == 3) {
                    iRound4 += iE2;
                } else if (iOrdinal2 == 4) {
                    iRound4 = H2.a(i13, iRound4, iD, iE2);
                } else if (iOrdinal2 == 6) {
                    iRound4 = (i13 - iD) / 2;
                } else if (iOrdinal2 != 7) {
                    iRound4 = iOrdinal2 != 8 ? H2.a(i13, iRound4, iD, iE2) : (i13 - iD) / 2;
                } else {
                    iRound4 = (i13 - iD) / 2;
                    iRound5 = (i11 - iA) / 2;
                }
                iRound5 = (i11 - iRound5) - iA;
            }
            pair = new Pair(Integer.valueOf(iRound4), Integer.valueOf(iRound5));
        } else {
            int iRound6 = Math.round(130.0f * f10) & (-2);
            int iRound7 = Math.round(108.0f * f10) & (-2);
            int iMin = Math.min(i10, i11);
            int iMax3 = Math.max(i10, i11);
            iE = z4 ? f.e(i10, i11) : iE;
            if (i12 == 90 || i12 == 270) {
                int iOrdinal3 = eVar.ordinal();
                if (iOrdinal3 == 2) {
                    iRound6 += iE;
                } else if (iOrdinal3 == 3) {
                    iRound6 += iE;
                } else if (iOrdinal3 == 4) {
                    iRound6 = H2.a(iMin, iRound6, iD, iE);
                } else if (iOrdinal3 == 6) {
                    iRound6 = (iMin - iD) / 2;
                } else if (iOrdinal3 != 7) {
                    iRound6 = iOrdinal3 != 8 ? H2.a(iMin, iRound6, iD, iE) : (iMin - iD) / 2;
                } else {
                    iRound6 = (iMin - iD) / 2;
                    iRound7 = (iMax3 - iA) / 2;
                }
                iRound7 = (iMax3 - iRound7) - iA;
            } else {
                int iOrdinal4 = eVar.ordinal();
                if (iOrdinal4 == 2) {
                    iRound7 = H2.a(iMin, iRound7, iA, iE);
                } else if (iOrdinal4 == 3) {
                    iRound7 += iE;
                } else if (iOrdinal4 == 4) {
                    iRound6 = (iMax3 - iRound6) - iD;
                    iRound7 = H2.a(iMin, iRound7, iA, iE);
                } else if (iOrdinal4 == 6) {
                    iRound6 = (iMax3 - iD) / 2;
                    iRound7 = H2.a(iMin, iRound7, iA, iE);
                } else if (iOrdinal4 != 7) {
                    iRound6 = iOrdinal4 != 8 ? (iMax3 - iRound6) - iD : (iMax3 - iD) / 2;
                    iRound7 += iE;
                } else {
                    iRound6 = (iMax3 - iD) / 2;
                    iRound7 = (iMin - iA) / 2;
                }
            }
            pair = new Pair(Integer.valueOf(iRound6), Integer.valueOf(iRound7));
        }
        int iIntValue = ((Integer) pair.first).intValue();
        this.f2179i = iIntValue;
        int iIntValue2 = ((Integer) pair.second).intValue();
        this.f2180j = iIntValue2;
        boolean z14 = this.d;
        int i18 = this.f21668c;
        int i19 = this.b;
        int i20 = this.f21667a;
        if (z14) {
            if (i18 == 0) {
                this.f2177g = (iD / 2) + iIntValue;
                this.f2178h = (i19 - iIntValue2) - (iA / 2);
            } else if (i18 == 90) {
                this.f2177g = (i20 - iIntValue2) - (iA / 2);
                this.f2178h = (i19 - iIntValue) - (iD / 2);
            } else if (i18 == 180) {
                this.f2177g = (i20 - iIntValue) - (iD / 2);
                this.f2178h = (iA / 2) + iIntValue2;
            } else if (i18 == 270) {
                this.f2177g = (iA / 2) + iIntValue2;
                this.f2178h = (iD / 2) + iIntValue;
            }
        } else if (i18 == 0) {
            this.f2177g = (i20 - iIntValue) - (iD / 2);
            this.f2178h = (i19 - iIntValue2) - (iA / 2);
        } else if (i18 == 90) {
            this.f2177g = (i20 - iIntValue2) - (iA / 2);
            this.f2178h = (iD / 2) + iIntValue;
        } else if (i18 == 180) {
            this.f2177g = (iD / 2) + iIntValue;
            this.f2178h = (iA / 2) + iIntValue2;
        } else if (i18 == 270) {
            this.f2177g = (iA / 2) + iIntValue2;
            this.f2178h = (i19 - iIntValue) - (iD / 2);
        }
        Log.v("DeviceWaterMark", toString());
    }

    @Override // ec.c
    public final int a() {
        return this.f2182l;
    }

    @Override // ec.c
    public final int b() {
        return this.f2179i;
    }

    @Override // ec.c
    public final int c() {
        return this.f2180j;
    }

    @Override // ec.c
    public final int d() {
        return this.f2181k;
    }

    @Override // ec.c
    public final void e() {
        AbstractC2339d abstractC2339d = this.f2183m;
        if (abstractC2339d != null) {
            abstractC2339d.h();
        }
    }

    @Override // com.android.camera.effect.renders.p
    public final AbstractC2337b f() {
        return this.f2183m;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DeviceWaterMark{pictureWidth=");
        sb2.append(this.f21667a);
        sb2.append(", pictureHeight=");
        sb2.append(this.b);
        sb2.append(", orientation=");
        sb2.append(this.f21668c);
        sb2.append(", mCenterX=");
        sb2.append(this.f2177g);
        sb2.append(", mCenterY=");
        sb2.append(this.f2178h);
        sb2.append(", mPaddingX=");
        sb2.append(this.f2179i);
        sb2.append(", mPaddingY=");
        sb2.append(this.f2180j);
        sb2.append(", mWaterWidth=");
        sb2.append(this.f2181k);
        sb2.append(", mWaterHeight=");
        sb2.append(this.f2182l);
        sb2.append(", mIsLTR=");
        sb2.append(this.d);
        sb2.append(", mWaterTexture=");
        sb2.append(this.f2183m);
        sb2.append(", mIsCinematicAspectRatio=");
        sb2.append(this.f2184n);
        sb2.append(", mDevicePosition=");
        sb2.append(this.f2185o);
        sb2.append(", mJpegDataIsRotated=");
        return Q.g(sb2, this.f2186p, '}');
    }
}
