package A;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.core.math.MathUtils;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import t9.C3371a;

/* JADX INFO: loaded from: classes.dex */
public abstract class T2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Rect f156c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f157f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f158g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f159h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f160i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f164m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f155a = new Matrix();
    public boolean b = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f161j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f162k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f163l = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f165n = Global.getApplication().getResources().getDimensionPixelSize(C3371a.focus_area_width);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f166o = Global.getApplication().getResources().getDimensionPixelSize(C3371a.focus_area_height);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public L0.A f167p = L0.A.FULL;

    public final void C0(L0.A a10) {
        this.f167p = a10;
    }

    public final void b(int i10, int i11, float f10, int i12, int i13, int i14, int i15, Rect rect) {
        int i16;
        int i17;
        int i18;
        int i19;
        int iOrdinal;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25 = this.f164m;
        L0.A a10 = this.f167p;
        if (i25 == 90) {
            int iOrdinal2 = a10.ordinal();
            if (iOrdinal2 == 2 || iOrdinal2 == 3) {
                i16 = i14 / 4;
                i19 = (i12 - i16) * 2;
            }
            i19 = i12;
        } else if (i25 == 270) {
            int iOrdinal3 = a10.ordinal();
            if (iOrdinal3 == 2 || iOrdinal3 == 3) {
                i16 = i14 / 4;
                i19 = (i12 - i16) * 2;
            }
            i19 = i12;
        } else if (i25 == 0) {
            int iOrdinal4 = a10.ordinal();
            if (iOrdinal4 != 2) {
                if (iOrdinal4 != 3) {
                    if (iOrdinal4 != 4) {
                        if (iOrdinal4 == 5) {
                            i17 = i14 / 4;
                            i19 = i12 - i17;
                        }
                        i19 = i12;
                    } else {
                        i18 = i14 / 4;
                        i19 = i18 + i12;
                    }
                }
                i19 = i12 * 2;
            } else {
                i16 = i14 / 2;
                i19 = (i12 - i16) * 2;
            }
        } else {
            if (i25 == 180) {
                int iOrdinal5 = a10.ordinal();
                if (iOrdinal5 != 2) {
                    if (iOrdinal5 == 3) {
                        i16 = i14 / 2;
                        i19 = (i12 - i16) * 2;
                    } else if (iOrdinal5 == 4) {
                        i17 = i14 / 4;
                        i19 = i12 - i17;
                    } else if (iOrdinal5 == 5) {
                        i18 = i14 / 4;
                        i19 = i18 + i12;
                    }
                }
                i19 = i12 * 2;
            }
            i19 = i12;
        }
        int i26 = this.f164m;
        L0.A a11 = this.f167p;
        if (i26 == 90) {
            int iOrdinal6 = a11.ordinal();
            if (iOrdinal6 != 2) {
                if (iOrdinal6 != 3) {
                    if (iOrdinal6 != 4) {
                        if (iOrdinal6 == 5) {
                            i21 = i15 / 4;
                            i23 = i13 - i21;
                            i24 = i10;
                        }
                        i24 = i10;
                        i23 = i13;
                    } else {
                        i22 = i15 / 4;
                        i23 = i22 + i13;
                        i24 = i10;
                    }
                }
                i23 = i13 * 2;
                i24 = i10;
            } else {
                i20 = i15 / 2;
                i23 = (i13 - i20) * 2;
                i24 = i10;
            }
        } else if (i26 == 270) {
            int iOrdinal7 = a11.ordinal();
            if (iOrdinal7 != 2) {
                if (iOrdinal7 == 3) {
                    i20 = i15 / 2;
                    i23 = (i13 - i20) * 2;
                    i24 = i10;
                } else if (iOrdinal7 != 4) {
                    if (iOrdinal7 == 5) {
                        i22 = i15 / 4;
                        i23 = i22 + i13;
                        i24 = i10;
                    }
                    i24 = i10;
                    i23 = i13;
                } else {
                    i21 = i15 / 4;
                    i23 = i13 - i21;
                    i24 = i10;
                }
            }
            i23 = i13 * 2;
            i24 = i10;
        } else if (i26 == 0) {
            int iOrdinal8 = a11.ordinal();
            if (iOrdinal8 == 2 || iOrdinal8 == 3) {
                i20 = i15 / 4;
                i23 = (i13 - i20) * 2;
                i24 = i10;
            }
            i24 = i10;
            i23 = i13;
        } else {
            if (i26 == 180 && ((iOrdinal = a11.ordinal()) == 2 || iOrdinal == 3)) {
                i20 = i15 / 4;
                i23 = (i13 - i20) * 2;
                i24 = i10;
            }
            i24 = i10;
            i23 = i13;
        }
        int i27 = (int) (i24 * f10);
        int i28 = (int) (i11 * f10);
        RectF rectF = new RectF(MathUtils.clamp(i19 - (i27 / 2), 0, i14 - i27), MathUtils.clamp(i23 - (i28 / 2), 0, i15 - i28), r1 + i27, r0 + i28);
        Rect rect2 = new Rect();
        rectF.round(rect2);
        rect.set(rect2);
    }

    public final void c() {
        Rect rect;
        if (this.d == 0 || this.e == 0 || (rect = this.f156c) == null || rect.width() == 0 || this.f156c.height() == 0) {
            return;
        }
        Matrix matrix = new Matrix();
        C0535a3.z(matrix, this.f159h, this.f164m, this.f157f, this.f158g, Math.round(this.d / 2.0f), Math.round(this.e / 2.0f), this.f156c.width(), this.f156c.height());
        matrix.invert(this.f155a);
        this.b = true;
    }

    public final void f0(int i10) {
        this.f164m = i10;
        c();
    }

    public final void q0(int i10, int i11) {
        if (i10 == this.f157f && i11 == this.f158g) {
            return;
        }
        this.f157f = i10;
        this.f158g = i11;
        Log.e("FocusManagerAbstract", "setRenderSize: " + this.f157f + " | " + this.f158g, new Object[0]);
        c();
    }
}
