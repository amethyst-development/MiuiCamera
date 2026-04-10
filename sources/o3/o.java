package o3;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.util.ArrayList;
import java.util.Iterator;
import o3.m;

/* JADX INFO: loaded from: classes2.dex */
public final class o implements Iterable<n> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AbstractC3082e f27103c;
    public Runnable d;
    public boolean e;
    public final Pools.SynchronizedPool<n> b = new Pools.SynchronizedPool<>(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f27102a = new ArrayList(0);

    public final n b(m mVar) {
        int i10 = mVar.b;
        int iA = X.f.a(i10);
        n nVarAcquire = this.b.acquire();
        if (nVarAcquire == null) {
            nVarAcquire = iA == 8 ? new i() : new j();
        }
        this.f27102a.add(nVarAcquire);
        nVarAcquire.f27098a = mVar.f27092a;
        n nVarF = nVarAcquire.c(mVar.f27093c).b(mVar.d).d().g(PsExtractor.VIDEO_STREAM_MASK).f(i10);
        nVarF.f27100f = mVar.f27094f;
        nVarF.e(mVar.e).h().f27101g = new androidx.core.content.o(1);
        return nVarAcquire;
    }

    public final n c(int i10, int i11, int i12) {
        m.a aVar = new m.a(i10, i12);
        aVar.d = i11;
        aVar.e = i11;
        return b(new m(aVar));
    }

    public final n d(int i10, int i11, int i12) {
        m.a aVar = new m.a(i10, i12);
        aVar.f27096c = i11;
        return b(new m(aVar));
    }

    public final void f(n nVar) {
        nVar.f27098a = -1;
        nVar.b = PsExtractor.VIDEO_STREAM_MASK;
        nVar.f(-1);
        nVar.f27099c = PsExtractor.VIDEO_STREAM_MASK;
        nVar.d = PsExtractor.VIDEO_STREAM_MASK;
        nVar.f27101g = null;
        this.b.release(nVar);
    }

    @Override // java.lang.Iterable
    @NonNull
    public final Iterator<n> iterator() {
        return this.f27102a.iterator();
    }
}
