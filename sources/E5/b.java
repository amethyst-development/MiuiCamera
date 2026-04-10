package E5;

import A.Q;
import A3.H2;
import D5.f;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.Pair;
import com.android.camera.effect.renders.p;
import com.android.camera.log.Log;
import ec.e;
import f6.AbstractC2337b;
import f6.C2340e;
import f6.m;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2187g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2188h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2189i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f2190j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f2191k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f2192l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f2193m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final m f2194n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f2195o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final e f2196p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f2197q;

    public b(int i10, int i11, int i12, e eVar, String str, boolean z4, boolean z7, boolean z10) {
        Pair pair;
        super(i10, i11, i12);
        this.f2195o = z4;
        this.d = z7;
        this.f2196p = eVar;
        this.f2193m = str;
        this.f2197q = z10;
        float fMin = Math.min(i10, i11) / 3000.0f;
        int i13 = m.f22029p;
        TextPaint textPaintP = C2340e.p(C2340e.q(), 78.0f * fMin, 0.09f);
        Paint.FontMetricsInt fontMetricsInt = textPaintP.getFontMetricsInt();
        m mVar = new m(str, textPaintP, (int) Math.ceil(textPaintP.measureText(str)), fontMetricsInt.descent - fontMetricsInt.ascent);
        this.f2194n = mVar;
        int iD = mVar.d();
        this.f2191k = iD;
        int iA = mVar.a();
        this.f2192l = iA;
        if (z10) {
            int iRound = Math.round(130.0f * fMin) & (-2);
            int iRound2 = Math.round(108.0f * fMin) & (-2);
            int iE = z4 ? f.e(i10, i11) : 0;
            if (i10 > i11) {
                int iOrdinal = eVar.ordinal();
                if (iOrdinal != 2) {
                    if (iOrdinal == 3) {
                        iRound = (i10 - iRound) - iD;
                    } else if (iOrdinal == 4) {
                        iRound2 = H2.a(i11, iRound2, iA, iE);
                    } else if (iOrdinal == 6) {
                        iRound = (i10 - iD) / 2;
                        iRound2 = H2.a(i11, iRound2, iA, iE);
                    } else if (iOrdinal == 7) {
                        iRound = (i10 - iD) / 2;
                        iRound2 = (i11 - iA) / 2;
                    } else if (iOrdinal == 8) {
                        iRound = (i10 - iD) / 2;
                    }
                    iRound2 += iE;
                } else {
                    iRound = (i10 - iRound) - iD;
                    iRound2 = H2.a(i11, iRound2, iA, iE);
                }
            } else {
                int iOrdinal2 = eVar.ordinal();
                if (iOrdinal2 == 2) {
                    iRound = H2.a(i10, iRound, iD, iE);
                } else if (iOrdinal2 == 3) {
                    iRound = H2.a(i10, iRound, iD, iE);
                } else if (iOrdinal2 == 4) {
                    iRound += iE;
                } else if (iOrdinal2 == 6) {
                    iRound = (i10 - iD) / 2;
                } else if (iOrdinal2 != 7) {
                    iRound = iOrdinal2 != 8 ? iRound + iE : (i10 - iD) / 2;
                } else {
                    iRound = (i10 - iD) / 2;
                    iRound2 = (i11 - iA) / 2;
                }
                iRound2 = (i11 - iRound2) - iA;
            }
            pair = new Pair(Integer.valueOf(iRound), Integer.valueOf(iRound2));
        } else {
            int iRound3 = Math.round(130.0f * fMin) & (-2);
            int iRound4 = Math.round(108.0f * fMin) & (-2);
            int iMin = Math.min(i10, i11);
            int iMax = Math.max(i10, i11);
            int iE2 = z4 ? f.e(i10, i11) : 0;
            if (i12 == 90 || i12 == 270) {
                int iOrdinal3 = eVar.ordinal();
                if (iOrdinal3 == 2) {
                    iRound3 = H2.a(iMin, iRound3, iD, iE2);
                } else if (iOrdinal3 == 3) {
                    iRound3 = H2.a(iMin, iRound3, iD, iE2);
                } else if (iOrdinal3 == 4) {
                    iRound3 += iE2;
                } else if (iOrdinal3 == 6) {
                    iRound3 = (iMin - iD) / 2;
                } else if (iOrdinal3 != 7) {
                    iRound3 = iOrdinal3 != 8 ? iRound3 + iE2 : (iMin - iD) / 2;
                } else {
                    iRound3 = (iMin - iD) / 2;
                    iRound4 = (iMax - iA) / 2;
                }
                iRound4 = (iMax - iRound4) - iA;
            } else {
                int iOrdinal4 = eVar.ordinal();
                if (iOrdinal4 != 2) {
                    if (iOrdinal4 == 3) {
                        iRound3 = (iMax - iRound3) - iD;
                    } else if (iOrdinal4 == 4) {
                        iRound4 = H2.a(iMin, iRound4, iA, iE2);
                    } else if (iOrdinal4 == 6) {
                        iRound3 = (iMax - iD) / 2;
                        iRound4 = H2.a(iMin, iRound4, iA, iE2);
                    } else if (iOrdinal4 == 7) {
                        iRound3 = (iMax - iD) / 2;
                        iRound4 = (iMin - iA) / 2;
                    } else if (iOrdinal4 == 8) {
                        iRound3 = (iMax - iD) / 2;
                    }
                    iRound4 += iE2;
                } else {
                    iRound3 = (iMax - iRound3) - iD;
                    iRound4 = H2.a(iMin, iRound4, iA, iE2);
                }
            }
            pair = new Pair(Integer.valueOf(iRound3), Integer.valueOf(iRound4));
        }
        int iIntValue = ((Integer) pair.first).intValue();
        this.f2189i = iIntValue;
        int iIntValue2 = ((Integer) pair.second).intValue();
        this.f2190j = iIntValue2;
        boolean z11 = this.d;
        int i14 = this.f21668c;
        int i15 = this.f21667a;
        int i16 = this.b;
        if (z11) {
            if (i14 == 0) {
                this.f2187g = (i15 - iIntValue) - (iD / 2);
                this.f2188h = (i16 - iIntValue2) - (iA / 2);
            } else if (i14 == 90) {
                this.f2187g = (i15 - iIntValue2) - (iA / 2);
                this.f2188h = (iD / 2) + iIntValue;
            } else if (i14 == 180) {
                this.f2187g = (iD / 2) + iIntValue;
                this.f2188h = (iA / 2) + iIntValue2;
            } else if (i14 == 270) {
                this.f2187g = (iA / 2) + iIntValue2;
                this.f2188h = (i16 - iIntValue) - (iD / 2);
            }
        } else if (i14 == 0) {
            this.f2187g = (iD / 2) + iIntValue;
            this.f2188h = (i16 - iIntValue2) - (iA / 2);
        } else if (i14 == 90) {
            this.f2187g = (i15 - iIntValue2) - (iA / 2);
            this.f2188h = (i16 - iIntValue) - (iD / 2);
        } else if (i14 == 180) {
            this.f2187g = (i15 - iIntValue) - (iD / 2);
            this.f2188h = (iA / 2) + iIntValue2;
        } else if (i14 == 270) {
            this.f2187g = (iA / 2) + iIntValue2;
            this.f2188h = (iD / 2) + iIntValue;
        }
        Log.v("TimeWaterMark", toString());
    }

    @Override // ec.c
    public final int a() {
        return this.f2192l;
    }

    @Override // ec.c
    public final int b() {
        return this.f2189i;
    }

    @Override // ec.c
    public final int c() {
        return this.f2190j;
    }

    @Override // ec.c
    public final int d() {
        return this.f2191k;
    }

    @Override // ec.c
    public final void e() {
        m mVar = this.f2194n;
        if (mVar != null) {
            mVar.h();
        }
    }

    @Override // com.android.camera.effect.renders.p
    public final AbstractC2337b f() {
        return this.f2194n;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TimeWaterMark{pictureWidth=");
        sb2.append(this.f21667a);
        sb2.append(", pictureHeight=");
        sb2.append(this.b);
        sb2.append(", orientation=");
        sb2.append(this.f21668c);
        sb2.append(", mCenterX=");
        sb2.append(this.f2187g);
        sb2.append(", mCenterY=");
        sb2.append(this.f2188h);
        sb2.append(", mPaddingX=");
        sb2.append(this.f2189i);
        sb2.append(", mPaddingY=");
        sb2.append(this.f2190j);
        sb2.append(", mWaterWidth=");
        sb2.append(this.f2191k);
        sb2.append(", mWaterHeight=");
        sb2.append(this.f2192l);
        sb2.append(", mWaterText='");
        sb2.append(this.f2193m);
        sb2.append("', mWaterTexture=");
        sb2.append(this.f2194n);
        sb2.append(", mIsCinematicAspectRatio=");
        sb2.append(this.f2195o);
        sb2.append(", mTimePosition=");
        sb2.append(this.f2196p);
        sb2.append(", mJpegDataIsRotated=");
        return Q.g(sb2, this.f2197q, '}');
    }
}
