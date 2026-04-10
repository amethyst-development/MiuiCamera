package com.android.camera.effect.renders;

import android.graphics.Bitmap;
import android.util.Pair;
import com.android.camera.log.Log;
import f6.AbstractC2337b;
import f6.C2338c;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class l extends p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ec.e f13005g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f13006h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f13007i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f13008j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f13009k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f13010l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f13011m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f13012n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C2338c f13013o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f13014p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f13015q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f13016r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f13017s;

    public l(Bitmap bitmap, int i10, int i11, int i12, ec.e eVar, float[] fArr, boolean z4, boolean z7, int[] iArr, boolean z10, boolean z11) {
        int i13;
        int i14;
        super(i10, i11, i12);
        this.f13005g = eVar;
        this.f13006h = fArr;
        this.f13007i = z4;
        this.d = z7;
        this.f13008j = iArr;
        this.f13009k = z10;
        this.f13010l = z11;
        float fMin = Math.min(fArr[0], fArr[1]);
        int iCeil = (int) Math.ceil((iArr[3] - iArr[1]) * fMin);
        int iCeil2 = (int) Math.ceil((iArr[2] - iArr[0]) * fMin);
        int iMax = Math.max(iCeil, iCeil2);
        this.f13011m = iMax;
        int iMin = Math.min(iCeil, iCeil2);
        this.f13012n = iMin;
        int iMin2 = Math.min(i10, i11);
        int iMax2 = Math.max(i10, i11);
        int iE = z4 ? D5.f.e(i10, i11) : 0;
        if (i12 == 90 || i12 == 270) {
            int iOrdinal = eVar.ordinal();
            if (iOrdinal == 2) {
                i13 = iMax2 - iMin;
            } else if (iOrdinal == 3) {
                i13 = 0;
            } else {
                if (iOrdinal == 4) {
                    iE = (iMin2 - iMax) - iE;
                } else if (iOrdinal == 6) {
                    iE = (iMin2 - iMax) / 2;
                } else if (iOrdinal != 7) {
                    iE = iOrdinal != 8 ? (iMin2 - iMax) - iE : (iMin2 - iMax) / 2;
                    i13 = 0;
                } else {
                    iE = (iMin2 - iMax) / 2;
                    i13 = (iMax2 - iMin) / 2;
                }
                i13 = iMax2 - iMin;
            }
        } else {
            int iOrdinal2 = eVar.ordinal();
            if (iOrdinal2 == 2) {
                iE = (iMin2 - iMin) - iE;
            } else if (iOrdinal2 != 3) {
                if (iOrdinal2 == 4) {
                    i14 = iMax2 - iMax;
                } else if (iOrdinal2 == 6) {
                    i14 = (iMax2 - iMax) / 2;
                } else if (iOrdinal2 != 7) {
                    i14 = iOrdinal2 != 8 ? iMax2 - iMax : (iMax2 - iMax) / 2;
                    i13 = iE;
                    iE = i14;
                } else {
                    iE = (iMax2 - iMax) / 2;
                    i13 = (iMin2 - iMin) / 2;
                }
                iE = (iMin2 - iMin) - iE;
                i13 = iE;
                iE = i14;
            }
            i13 = iE;
            iE = 0;
        }
        Pair pair = new Pair(Integer.valueOf(iE), Integer.valueOf(i13));
        int iIntValue = ((Integer) pair.first).intValue();
        this.f13014p = iIntValue;
        int iIntValue2 = ((Integer) pair.second).intValue();
        this.f13015q = iIntValue2;
        C2338c c2338c = new C2338c(bitmap);
        this.f13013o = c2338c;
        c2338c.f22035h = false;
        int i15 = this.b;
        int i16 = this.f21668c;
        if (i16 != 0) {
            int i17 = this.f21667a;
            if (i16 == 90) {
                this.f13016r = (i17 - iIntValue2) - (iMin / 2);
                this.f13017s = (i15 - iIntValue) - (iMax / 2);
            } else if (i16 == 180) {
                this.f13016r = (i17 - iIntValue) - (iMax / 2);
                this.f13017s = (iMin / 2) + iIntValue2;
            } else if (i16 == 270) {
                this.f13016r = (iMin / 2) + iIntValue2;
                this.f13017s = (iMax / 2) + iIntValue;
            }
        } else {
            this.f13016r = (iMax / 2) + iIntValue;
            this.f13017s = (i15 - iIntValue2) - (iMin / 2);
        }
        Log.v("PunchInWaterMark", toString());
    }

    @Override // ec.c
    public final int a() {
        return this.f13012n;
    }

    @Override // ec.c
    public final int b() {
        return this.f13014p;
    }

    @Override // ec.c
    public final int c() {
        return this.f13015q;
    }

    @Override // ec.c
    public final int d() {
        return this.f13011m;
    }

    @Override // ec.c
    public final void e() {
        C2338c c2338c = this.f13013o;
        if (c2338c != null) {
            c2338c.h();
        }
    }

    @Override // com.android.camera.effect.renders.p
    public final AbstractC2337b f() {
        return this.f13013o;
    }

    public final String toString() {
        return "PunchInWaterMark{pictureWidth=" + this.f21667a + ", pictureHeight=" + this.b + ", orientation=" + this.f21668c + ", mPunchInPosition=" + this.f13005g + ", mScale=" + Arrays.toString(this.f13006h) + ", mIsCinematicAspectRatio=" + this.f13007i + ", mIsLTR=" + this.d + ", mLocation=" + Arrays.toString(this.f13008j) + ", mMirror=" + this.f13009k + ", mSupportLandscape=" + this.f13010l + ", mCenterX=" + this.f13016r + ", mCenterY=" + this.f13017s + ", mPaddingX=" + this.f13014p + ", mPaddingY=" + this.f13015q + ", mWaterWidth=" + this.f13011m + ", mWaterHeight=" + this.f13012n + ", mWaterTexture=" + this.f13013o + '}';
    }
}
