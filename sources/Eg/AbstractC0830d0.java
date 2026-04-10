package Eg;

import Xe.C1128h;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: renamed from: Eg.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC0830d0 extends C {
    public static final /* synthetic */ int d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f2452a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C1128h<U<?>> f2453c;

    public final void k(boolean z4) {
        long j10 = this.f2452a - (z4 ? IjkMediaMeta.AV_CH_WIDE_RIGHT : 1L);
        this.f2452a = j10;
        if (j10 <= 0 && this.b) {
            shutdown();
        }
    }

    @Override // Eg.C
    public final C limitedParallelism(int i10, String str) {
        Jg.i.d(i10);
        return str != null ? new Jg.q(this, str) : this;
    }

    public final void n(boolean z4) {
        this.f2452a = (z4 ? IjkMediaMeta.AV_CH_WIDE_RIGHT : 1L) + this.f2452a;
        if (z4) {
            return;
        }
        this.b = true;
    }

    public long o() {
        return !q() ? Long.MAX_VALUE : 0L;
    }

    public final boolean q() {
        C1128h<U<?>> c1128h = this.f2453c;
        if (c1128h == null) {
            return false;
        }
        U<?> uRemoveFirst = c1128h.isEmpty() ? null : c1128h.removeFirst();
        if (uRemoveFirst == null) {
            return false;
        }
        uRemoveFirst.run();
        return true;
    }

    public void shutdown() {
    }
}
