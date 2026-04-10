package l5;

import android.content.Context;
import android.graphics.Canvas;
import androidx.annotation.DrawableRes;
import h5.AbstractC2686c;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class v extends AbstractC2686c {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public s f23776I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public s f23777J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public ArrayList f23778K;
    public String L;

    @Override // h5.AbstractC2686c
    public final void a(Canvas canvas) {
        ArrayList arrayList = this.f23778K;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((s) it.next()).c(canvas);
            }
            return;
        }
        s sVar = this.f23777J;
        if (sVar != null) {
            sVar.c(canvas);
        }
        s sVar2 = this.f23776I;
        if (sVar2 != null) {
            sVar2.c(canvas);
        }
    }

    @Override // h5.AbstractC2686c
    public final void c(Context context) {
    }

    @Override // h5.AbstractC2686c
    public final void g(float f10, float f11, float f12) {
        super.g(f10, f11, f12);
        ArrayList arrayList = this.f23778K;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((s) it.next()).i(f10, f11);
            }
            return;
        }
        s sVar = this.f23776I;
        if (sVar != null) {
            sVar.i(f10, f11);
        }
        s sVar2 = this.f23777J;
        if (sVar2 != null) {
            sVar2.i(f10, f11);
        }
    }

    @Override // h5.AbstractC2686c
    public final void h() {
        super.h();
        r();
    }

    @Override // h5.AbstractC2686c
    public final void n(float f10) {
        super.n(f10);
        ArrayList arrayList = this.f23778K;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((s) it.next()).f(f10);
            }
            return;
        }
        s sVar = this.f23776I;
        if (sVar != null) {
            sVar.f(f10);
        }
        s sVar2 = this.f23777J;
        if (sVar2 != null) {
            sVar2.f(f10);
        }
    }

    public final void o(Context context, @DrawableRes int i10) {
        if (this.f23778K == null) {
            this.f23778K = new ArrayList();
        }
        s sVar = new s(this);
        sVar.g(context, i10, null);
        sVar.i(this.f22366y, this.f22367z);
        this.f23778K.add(sVar);
    }

    public final s p(int i10) {
        return (s) this.f23778K.get(i10);
    }

    public final boolean q() {
        return this.f23778K != null;
    }

    public final void r() {
        ArrayList arrayList = this.f23778K;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((s) it.next()).b();
            }
            return;
        }
        s sVar = this.f23776I;
        if (sVar != null) {
            sVar.b();
        }
        s sVar2 = this.f23777J;
        if (sVar2 != null) {
            sVar2.b();
        }
    }
}
