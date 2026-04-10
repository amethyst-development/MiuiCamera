package G5;

import A.B2;
import A.Q;
import A.W;
import D5.f;
import E5.c;
import H5.d;
import androidx.core.content.ContextCompat;
import com.android.camera.effect.renders.p;
import com.android.camera.log.Log;
import f6.AbstractC2337b;
import p9.C3148b;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3017g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3018h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3019i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f3020j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f3021k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f3022l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b f3023m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f3024n;

    public a(int i10, int i11, int i12, boolean z4, boolean z7, int i13, c cVar) {
        H5.a dVar;
        int i14;
        int i15;
        super(i10, i11, i12);
        this.f3024n = z4;
        this.d = z7;
        float fMin = Math.min(i10, i11) / 3000.0f;
        boolean z10 = b.f3025u;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Log.d("WestCoastDeviceWaterMarkTexture", "westcoast watermark : E", new Object[0]);
        I5.b bVar = new I5.b(cVar.f2198a, fMin);
        Log.i("WestCoastDeviceWaterMarkTexture", "newInstance: logoSize=" + bVar.b.getTextSize() + ", " + bVar.f3699c + "x" + bVar.d, new Object[0]);
        StringBuilder sb2 = new StringBuilder(" ");
        sb2.append(cVar.b);
        String string = sb2.toString();
        I5.c cVar2 = new I5.c(string.endsWith("  | ") ? string : string.concat("  | "), fMin);
        Log.i("WestCoastDeviceWaterMarkTexture", "newInstance: productSize = " + cVar2.f3699c + "x" + cVar2.d, new Object[0]);
        H5.b bVar2 = new H5.b();
        bVar2.f3310a = ContextCompat.getDrawable(C3148b.f27472a, zb.b.ic_west_coast_icon);
        bVar2.b = Math.round(180.0f * fMin);
        bVar2.f3311c = Math.round(76.0f * fMin);
        float f10 = 13.0f * fMin;
        Math.round(f10);
        bVar2.d = Math.round(f10);
        Math.round(f10);
        Math.round(f10);
        bVar2.e = Math.round(f10);
        if (i13 == 1) {
            dVar = new H5.c();
            dVar.f3310a = ContextCompat.getDrawable(C3148b.f27472a, zb.b.ic_west_coast_icon_princess);
            dVar.b = Math.round(132.0f * fMin);
            dVar.f3311c = Math.round(130.0f * fMin);
            Math.round(0.0f * fMin);
            dVar.d = Math.round(60.0f * fMin);
        } else {
            dVar = new d();
            dVar.f3310a = ContextCompat.getDrawable(C3148b.f27472a, zb.b.ic_west_coast_icon_queen);
            dVar.b = Math.round(112.0f * fMin);
            dVar.f3311c = Math.round(188.0f * fMin);
            Math.round(0.0f * fMin);
            dVar.d = Math.round(78.0f * fMin);
        }
        H5.a aVar = dVar;
        int i16 = bVar.f3699c + cVar2.f3699c;
        int i17 = bVar2.e * 2;
        int i18 = i16 + i17 + bVar2.b;
        int iMax = Math.max(bVar.d, i17 + bVar2.f3311c) + aVar.f3311c;
        int i19 = aVar.d;
        int i20 = (i19 == 0 ? aVar.e : i19) + iMax;
        StringBuilder sb3 = new StringBuilder("newInstance: ratio=");
        sb3.append(fMin);
        sb3.append(", logoWidth=");
        sb3.append(bVar.f3699c);
        sb3.append(", productWidth=");
        androidx.concurrent.futures.a.h(sb3, cVar2.f3699c, ", size = ", i18, "x");
        sb3.append(i20);
        Log.i("WestCoastDeviceWaterMarkTexture", sb3.toString(), new Object[0]);
        I5.d dVar2 = new I5.d("SPECIAL EDITION", fMin);
        int i21 = dVar2.f3699c;
        int i22 = dVar2.d;
        int iMax2 = Math.max(i18, i21);
        int i23 = b.f3025u ? 12 : 28;
        Log.i("WestCoastDeviceWaterMarkTexture", B2.e(i21, i22, "newInstance: secondLineSize = ", "x"), new Object[0]);
        b bVar3 = new b(iMax2, i20 + ((int) (i23 * fMin)) + i22, z7, fMin, bVar, bVar2, cVar2, dVar2, aVar);
        Log.d("WestCoastDeviceWaterMarkTexture", W.a(jCurrentTimeMillis, "ms", new StringBuilder("westcoast watermark : X  cost=")), new Object[0]);
        this.f3023m = bVar3;
        int iD = bVar3.d();
        this.f3021k = iD;
        int iA = bVar3.a();
        this.f3022l = iA;
        if (i12 == 0 || i12 == 180) {
            this.f3019i = Math.round((this.f21667a / 2.0f) - (iD / 2.0f)) & (-2);
        } else {
            this.f3019i = Math.round((this.b / 2.0f) - (iD / 2.0f)) & (-2);
        }
        int iRound = Math.round(108.0f * fMin) & (-2);
        this.f3020j = iRound;
        if (z4) {
            if (i12 == 90 || i12 == 270) {
                i14 = i10;
                i15 = i11;
                if (i14 > i15) {
                    i15 = i14;
                    i14 = i15;
                }
            } else {
                i14 = i10;
                i15 = i11;
            }
            int iE = f.e(i14, i15);
            if (i14 > i15) {
                this.f3020j = iRound + iE;
            }
        }
        int i24 = this.f21667a;
        int i25 = this.b;
        int i26 = this.f3020j;
        int i27 = this.f21668c;
        if (i27 == 0) {
            this.f3017g = i24 / 2;
            this.f3018h = (i25 - i26) - (iA / 2);
        } else if (i27 == 90) {
            this.f3017g = (i24 - i26) - (iA / 2);
            this.f3018h = i25 / 2;
        } else if (i27 == 180) {
            this.f3017g = i24 / 2;
            this.f3018h = (iA / 2) + i26;
        } else if (i27 == 270) {
            this.f3017g = (iA / 2) + i26;
            this.f3018h = i25 / 2;
        }
        Log.v("WestCoastDeviceWaterMark", toString());
    }

    @Override // ec.c
    public final int a() {
        return this.f3022l;
    }

    @Override // ec.c
    public final int b() {
        return this.f3019i;
    }

    @Override // ec.c
    public final int c() {
        return this.f3020j;
    }

    @Override // ec.c
    public final int d() {
        return this.f3021k;
    }

    @Override // ec.c
    public final void e() {
        b bVar = this.f3023m;
        if (bVar != null) {
            bVar.h();
        }
    }

    @Override // com.android.camera.effect.renders.p
    public final AbstractC2337b f() {
        return this.f3023m;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("WestCoastDeviceWaterMark{pictureWidth=");
        sb2.append(this.f21667a);
        sb2.append(", pictureHeight=");
        sb2.append(this.b);
        sb2.append(", orientation=");
        sb2.append(this.f21668c);
        sb2.append(", mCenterX=");
        sb2.append(this.f3017g);
        sb2.append(", mCenterY=");
        sb2.append(this.f3018h);
        sb2.append(", mPaddingX=");
        sb2.append(this.f3019i);
        sb2.append(", mPaddingY=");
        sb2.append(this.f3020j);
        sb2.append(", mWaterWidth=");
        sb2.append(this.f3021k);
        sb2.append(", mWaterHeight=");
        sb2.append(this.f3022l);
        sb2.append(", mIsLTR=");
        sb2.append(this.d);
        sb2.append(", mWaterTexture=");
        sb2.append(this.f3023m);
        sb2.append(", mIsCinematicAspectRatio=");
        return Q.g(sb2, this.f3024n, '}');
    }
}
