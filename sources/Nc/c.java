package Nc;

import android.content.Context;
import android.util.Size;
import android.view.View;
import com.android.camera.R;
import com.android.camera.log.Log;
import miuix.animation.utils.VelocityMonitor;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5753a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5754c;
    public final Context d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5755f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5756g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5757h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5758i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5759j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5760k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5761l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Size f5762m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5764o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f5765p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f5766q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Size f5768s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final View f5769t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Size f5770u;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f5763n = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f5767r = 1.0f;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final VelocityMonitor f5771v = new VelocityMonitor();

    public c(View view, Context context, boolean z4) {
        Log.d("DragHelper", "DragHelper", new Object[0]);
        this.f5769t = view;
        this.f5766q = z4;
        this.d = context;
        this.f5753a = context.getResources().getDimensionPixelSize(R.dimen.dtm);
    }

    public final synchronized void a(float f10, int i10, int i11) {
        try {
            Log.d("DragHelper", "setDragViewData scale: " + f10 + ", point: " + i10 + ", rotate: " + i11, new Object[0]);
            this.f5767r = f10;
            this.f5764o = i10;
            this.f5765p = i11;
            int width = this.f5770u.getWidth();
            int height = this.f5770u.getHeight();
            int width2 = this.f5768s.getWidth();
            int height2 = this.f5768s.getHeight();
            int i12 = this.f5765p;
            float f11 = i12 == 90 || i12 == 270 ? ((width2 - height2) * f10) / 2.0f : 0.0f;
            float f12 = width2;
            float f13 = f10 + 1.0f;
            int i13 = this.f5753a;
            int i14 = ((int) ((width - ((f12 * f13) / 2.0f)) + f11)) - i13;
            float f14 = f10 - 1.0f;
            int i15 = ((int) (((f14 * f12) / 2.0f) - f11)) + i13;
            float f15 = height2;
            int i16 = ((int) ((height - ((f13 * f15) / 2.0f)) - f11)) - i13;
            int i17 = ((int) (((f14 * f15) / 2.0f) + f11)) + i13;
            if (C3290b.b()) {
                int dimensionPixelSize = i15 + (C3294f.f28108n ? this.d.getResources().getDimensionPixelSize(R.dimen.dtr) : 0);
                int i18 = (int) (((width + dimensionPixelSize) - (f12 * f10)) + f11);
                boolean z4 = this.f5766q;
                this.f5755f = z4 ? -i18 : dimensionPixelSize;
                if (z4) {
                    i18 = -dimensionPixelSize;
                }
                this.f5756g = i18;
                this.f5759j = i17 + (C3294f.f28108n ? this.d.getResources().getDimensionPixelSize(R.dimen.dts) : C3290b.G());
                this.f5760k = (int) (((height + r10) - (f15 * f10)) - f11);
            } else {
                boolean z7 = this.f5766q;
                this.f5755f = z7 ? -i14 : i15;
                if (z7) {
                    i14 = -i15;
                }
                this.f5756g = i14;
                this.f5760k = i16;
                this.f5759j = i17;
            }
            this.f5757h = (this.f5755f + this.f5756g) / 2;
            this.f5761l = (this.f5759j + this.f5760k) / 2;
            Log.d("DragHelper", "setDragViewData mTranslationXMin = " + this.f5755f + ", mTranslationXMax " + this.f5756g, new Object[0]);
            Log.d("DragHelper", "setDragViewData mTranslationYMin = " + this.f5759j + ", mTranslationYMax " + this.f5760k, new Object[0]);
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
