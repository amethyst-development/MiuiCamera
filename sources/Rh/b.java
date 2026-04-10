package Rh;

import Ih.h;
import Ih.k;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8295a;
    public a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8296c;
    public boolean d;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8302k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public boolean[] f8304m;
    public float e = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f8297f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f8298g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f8299h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f8300i = new RectF();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Paint f8301j = new Paint();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f8303l = false;

    public b(Context context, a aVar, boolean z4) {
        boolean z7 = false;
        this.f8295a = context;
        this.b = aVar;
        this.d = z4;
        if (Ec.a.j() >= 2 && h.f3821a) {
            z7 = true;
        }
        this.f8296c = z7;
        d(z4, context.getResources().getDisplayMetrics().density, aVar);
    }

    public final void a(View view, boolean z4) {
        this.f8303l = z4;
        c(view);
        if (this.f8303l) {
            this.f8304m = new boolean[2];
            for (int i10 = 0; i10 < 2; i10++) {
                Object parent = view.getParent();
                if (parent == null) {
                    return;
                }
                ViewGroup viewGroup = (ViewGroup) parent;
                this.f8304m[i10] = viewGroup.getClipChildren();
                viewGroup.setClipChildren(false);
                view = (View) parent;
            }
            return;
        }
        boolean[] zArr = this.f8304m;
        if (zArr != null && zArr.length >= 2) {
            for (int i11 = 0; i11 < 2; i11++) {
                Object parent2 = view.getParent();
                if (parent2 == null) {
                    break;
                }
                ((ViewGroup) parent2).setClipChildren(this.f8304m[i11]);
                view = (View) parent2;
            }
        }
        this.f8304m = null;
    }

    public void b(float f10, a aVar) {
        this.e = k.b(f10, aVar.d);
        this.f8297f = k.b(f10, aVar.e);
        this.f8298g = k.b(f10, aVar.f8292c);
    }

    public final void c(View view) {
        if (!this.f8296c) {
            view.invalidate();
            return;
        }
        if (!this.f8303l) {
            h.a(view, 0, 0.0f, 0.0f, 0.0f, 1.0f);
            return;
        }
        int i10 = this.f8302k;
        float f10 = this.e;
        float f11 = this.f8297f;
        float f12 = this.f8298g;
        a aVar = this.b;
        h.b(view, i10, f10, f11, f12, aVar.f8293f, aVar.f8294g);
    }

    public final void d(boolean z4, float f10, a aVar) {
        int i10 = z4 ? aVar.f8291a : aVar.b;
        this.f8302k = i10;
        Paint paint = this.f8301j;
        paint.setColor(i10);
        if (this.f8299h != f10) {
            this.f8299h = f10;
        }
        b(f10, aVar);
        paint.setShadowLayer(this.f8298g, this.e, this.f8297f, this.f8302k);
    }
}
