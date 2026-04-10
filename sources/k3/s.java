package k3;

import A3.V;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import com.android.camera.ActivityBase;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.g1;
import java.util.HashMap;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public final class s extends a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Rect f23236m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Rect f23237n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Rect f23238o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Rect f23239p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Rect f23240q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int[] f23241r;

    public s(i iVar) {
        super(iVar);
        this.e = new int[]{2, 1, 7, 6, 4, 21, 22, 13};
        this.f23241r = new int[]{32};
        this.f23238o = new Rect(this.f23163a);
        this.f23236m = new Rect(this.f23163a);
        this.f23237n = new Rect(this.f23163a);
        Optional.ofNullable(iVar.f23196a.getDisplay()).flatMap(new V(19)).ifPresent(new g1(this, 6));
        Log.d("SecondScreenLayout", "initSimpleLayout " + this.f23240q, new Object[0]);
        Rect rect = this.f23240q;
        Rect rect2 = this.f23163a;
        if (rect == null) {
            this.f23239p = new Rect(rect2);
        } else {
            this.f23239p = new Rect(rect2.left + this.f23240q.right, rect2.top, rect2.right, rect2.bottom);
        }
    }

    @Override // k3.a, k3.g
    public final Rect a() {
        return this.f23240q;
    }

    @Override // k3.g
    public final Rect b() {
        return this.f23237n;
    }

    @Override // k3.g
    public final Rect d() {
        return this.f23238o;
    }

    @Override // k3.g
    public final Rect f() {
        return this.f23236m;
    }

    @Override // k3.a
    public final Rect h() {
        return this.f23238o;
    }

    @Override // k3.a
    @NonNull
    public final HashMap j() {
        HashMap mapJ = super.j();
        for (int i10 : this.f23241r) {
            mapJ.put(Integer.valueOf(i10), this.f23239p);
        }
        return mapJ;
    }

    @Override // k3.a
    public final void l(ActivityBase activityBase) {
        super.l(activityBase);
        n(activityBase, this.f23241r, this.f23239p);
    }

    @Override // k3.g
    public final k s() {
        return k.f23213n;
    }
}
