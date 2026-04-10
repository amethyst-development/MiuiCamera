package O5;

import android.content.res.Resources;
import android.graphics.Rect;
import android.util.Size;
import android.view.View;
import com.android.camera.log.Log;
import f0.u0;
import miuix.animation.utils.VelocityMonitor;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f5979m = C3294f.b(14.55f);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f5980n = C3294f.b(15.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5981a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5982c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5983f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Size f5985h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f5986i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Rect f5987j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f5988k;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5984g = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final VelocityMonitor f5989l = new VelocityMonitor();

    public c(View view, Size size, boolean z4) {
        this.f5986i = view;
        this.f5985h = size;
        this.f5988k = z4;
        c();
        a();
    }

    public final void a() {
        int iWidth = this.f5987j.width();
        Size size = this.f5985h;
        int width = iWidth - size.getWidth();
        int i10 = f5979m;
        int i11 = -(width - (i10 * 2));
        this.b = i11;
        if (this.f5988k) {
            this.b = (C3290b.m(false) * 2) + i11;
        }
        this.f5982c = this.b / 2;
        int iHeight = ((this.f5987j.height() - i10) - size.getHeight()) - i10;
        this.e = iHeight;
        this.f5983f = iHeight / 2;
    }

    public final Rect b() {
        Rect rect = this.f5987j;
        int i10 = rect.left;
        int iWidth = rect.width();
        int i11 = f5979m;
        Size size = this.f5985h;
        int width = ((iWidth - i11) - size.getWidth()) + i10;
        int i12 = this.f5987j.top + i11;
        if (this.f5988k) {
            width -= C3290b.m(false);
        }
        if (Z.a.g().f20609l) {
            i12 += f5980n;
        }
        return new Rect(width, i12, size.getWidth() + width, size.getHeight() + i12);
    }

    public final void c() {
        int iB = ((u0) Z.a.i().v(u0.class)).b();
        if (com.android.camera.data.data.j.T()) {
            iB = 4;
        }
        if (C3290b.Z()) {
            this.f5987j = C3290b.p(0);
        } else if (C3290b.S() || C3290b.L()) {
            if (iB != 4) {
                iB = 0;
            }
            this.f5987j = C3290b.p(iB);
        } else {
            boolean zU = C3290b.U();
            View view = this.f5986i;
            if (zU && !C3294f.f28108n) {
                Rect rectP = C3290b.p(1);
                this.f5987j = rectP;
                rectP.top = view.getResources().getDimensionPixelSize(Ba.a.pad_portrait_zoom_map_drag_rect_margin) + rectP.top;
                this.f5987j.bottom -= view.getResources().getDimensionPixelSize(Ba.a.pad_portrait_zoom_map_drag_rect_bottom_margin);
            } else if (C3290b.U() && C3294f.f28108n) {
                Rect rectP2 = C3290b.p(1);
                if (iB == 1) {
                    this.f5987j = rectP2;
                } else {
                    Rect rectP3 = C3290b.p(0);
                    this.f5987j = rectP3;
                    rectP3.top = rectP2.top;
                }
                if (iB == 3) {
                    Rect rect = this.f5987j;
                    rect.left = view.getResources().getDimensionPixelSize(Ba.a.pad_landscape_zoom_map_full_drag_rect_left_margin) + rect.left;
                    this.f5987j.right -= view.getResources().getDimensionPixelSize(Ba.a.pad_landscape_zoom_map_full_drag_rect_right_margin);
                } else {
                    Rect rect2 = this.f5987j;
                    int i10 = rect2.left;
                    Resources resources = view.getResources();
                    int i11 = Ba.a.pad_landscape_zoom_map_drag_rect_left_margin;
                    rect2.left = resources.getDimensionPixelSize(i11) + i10;
                    this.f5987j.right -= view.getResources().getDimensionPixelSize(i11);
                }
            } else if (C3290b.P() || C3290b.N()) {
                if (iB != 4) {
                    iB = 0;
                }
                this.f5987j = C3294f.h(iB);
            }
        }
        Log.d("RegionHelper", "zoom map drag range is " + this.f5987j, new Object[0]);
    }
}
