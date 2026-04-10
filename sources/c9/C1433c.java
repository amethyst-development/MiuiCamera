package c9;

import Ef.F;
import J6.l;
import J6.t;
import Nf.j;
import W6.s;
import Y8.h;
import g9.C2639a;
import java.util.ArrayList;
import java.util.Iterator;
import k9.C2841a;

/* JADX INFO: renamed from: c9.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C1433c extends AbstractC1432b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C1431a f11738h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final W6.a f11739i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Z8.e f11740j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f11741k;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1433c(Z8.e eVar, C1431a c1431a, F f10) {
        int iB = eVar.b.b("track.cache_period_check_interval", 10);
        j jVar = eVar.b;
        super(iB, jVar.b("track.disk_period_check_interval", 1200), f10);
        this.f11740j = eVar;
        this.f11738h = c1431a;
        this.f11739i = C2639a.f22223a.j();
        this.f11741k = jVar.b("track.max_track_data_size", 0);
    }

    @Override // c9.AbstractC1432b
    public final boolean b() {
        int iB = this.f11740j.b.b("track.max_track_internal_data_size", 0);
        C1431a c1431a = this.f11738h;
        int iD = c1431a.d();
        W6.a aVar = this.f11739i;
        if (iD >= iB) {
            aVar.D(((s) c1431a.b).p());
            c1431a.c();
        }
        return aVar.b.size() < this.f11741k;
    }

    @Override // c9.AbstractC1432b
    public final void d() {
        h hVar = (h) this.f11740j.a(h.class);
        if (hVar == null) {
            C2841a.b("InternalTrackStrategy", "readLocalCache error:empty TrackCapability ");
            throw new IllegalArgumentException("readLocalCache error: TrackCapability was not registered");
        }
        W6.a aVarA = hVar.a("track_cached_info");
        if (aVarA != null) {
            ArrayList arrayList = aVarA.b;
            if (arrayList.size() > 0) {
                this.f11739i.b.addAll(arrayList);
            }
        }
    }

    public final W6.a f() {
        W6.a aVarJ;
        String string;
        synchronized (this.f11739i) {
            try {
                if (this.f11738h.d() > 0) {
                    this.f11739i.D(((s) this.f11738h.b).p());
                    this.f11738h.c();
                }
                t tVar = C2639a.f22223a;
                aVarJ = tVar.j();
                if (this.f11739i.b.size() > this.f11741k) {
                    W6.a aVarJ2 = tVar.j();
                    Iterator it = this.f11739i.b.iterator();
                    while (it.hasNext()) {
                        aVarJ2.D((l) it.next());
                        if (aVarJ2.b.size() == this.f11741k) {
                            aVarJ.E(aVarJ2.toString());
                            aVarJ2.b.clear();
                        }
                    }
                    if (aVarJ2.b.size() > 0) {
                        string = aVarJ2.toString();
                    }
                    this.f11739i.b.clear();
                } else {
                    string = this.f11739i.toString();
                }
                aVarJ.E(string);
                this.f11739i.b.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return aVarJ;
    }
}
