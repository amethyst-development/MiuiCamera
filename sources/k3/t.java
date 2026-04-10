package k3;

import A3.C0665b0;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import com.android.camera.ActivityBase;
import com.android.camera.log.Log;
import f0.C2322y;
import java.util.HashMap;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public class t extends a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Rect f23242m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Rect f23243n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Rect f23244o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Rect f23245p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Rect f23246q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int[] f23247r;

    public t(i iVar) {
        super(iVar);
        this.e = new int[]{2, 1, 7, 6, 4, 21, 22};
        this.f23247r = new int[]{13, 32};
        this.f23244o = new Rect(this.f23163a);
        this.f23242m = new Rect(this.f23163a);
        this.f23243n = new Rect(this.f23163a);
        o(iVar);
    }

    @Override // k3.a, k3.g
    public final Rect a() {
        return this.f23246q;
    }

    @Override // k3.g
    public final Rect b() {
        return this.f23243n;
    }

    @Override // k3.g
    public final Rect d() {
        return this.f23244o;
    }

    @Override // k3.g
    public final Rect f() {
        return this.f23242m;
    }

    @Override // k3.a
    public final Rect h() {
        return this.f23244o;
    }

    @Override // k3.a
    @NonNull
    public final HashMap j() {
        HashMap mapJ = super.j();
        for (int i10 : this.f23247r) {
            mapJ.put(Integer.valueOf(i10), this.f23245p);
        }
        return mapJ;
    }

    @Override // k3.a
    public final void l(ActivityBase activityBase) {
        super.l(activityBase);
        n(activityBase, this.f23247r, this.f23245p);
    }

    public void o(i iVar) {
        Optional.ofNullable(iVar.f23196a.getDisplay()).flatMap(new C0665b0(24)).ifPresent(new C2322y(this, 2));
        Log.d("SimpleLayout", "initSimpleLayout " + this.f23246q, new Object[0]);
        Rect rect = this.f23163a;
        this.f23245p = new Rect(rect.left + this.f23246q.right, rect.top, rect.right, rect.bottom);
    }

    @Override // k3.g
    public k s() {
        return k.f23210k;
    }
}
