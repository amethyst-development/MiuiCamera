package c9;

import Ef.F;
import J6.l;
import Y8.h;
import Z8.j;
import android.text.TextUtils;
import h9.C2693b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ScheduledFuture;
import k9.C2841a;

/* JADX INFO: renamed from: c9.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1432b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11732a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F f11733c;
    public ScheduledFuture<?> d;
    public ScheduledFuture<?> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Class f11734f = getClass();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f11735g = true;

    /* JADX INFO: renamed from: c9.b$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (AbstractC1432b.this.f11734f) {
                try {
                    AbstractC1432b abstractC1432b = AbstractC1432b.this;
                    ScheduledFuture<?> scheduledFuture = abstractC1432b.d;
                    if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
                        C2841a.b("BaseTrackStrategy", "cancel Cache task");
                        abstractC1432b.d.cancel(false);
                    }
                    C1433c c1433c = (C1433c) AbstractC1432b.this;
                    if (c1433c.f11738h.d() == 0 && c1433c.f11739i.b.size() == 0) {
                        return;
                    }
                    if (AbstractC1432b.this.b()) {
                        C1433c c1433c2 = (C1433c) AbstractC1432b.this;
                        W6.a aVarF = c1433c2.f();
                        h hVar = (h) c1433c2.f11740j.a(h.class);
                        if (hVar != null ? hVar.c("track_cached_info", null, aVarF) : false) {
                            AbstractC1432b.this.f11735g = true;
                        }
                        AbstractC1432b abstractC1432b2 = AbstractC1432b.this;
                        int i10 = abstractC1432b2.b;
                        ScheduledFuture<?> scheduledFuture2 = abstractC1432b2.e;
                        if (scheduledFuture2 == null || scheduledFuture2.isCancelled() || abstractC1432b2.e.isDone()) {
                            abstractC1432b2.e = C2693b.a(abstractC1432b2.new RunnableC0196b(), ((long) abstractC1432b2.b) * 1000);
                        }
                        AbstractC1432b.this.e();
                    } else {
                        AbstractC1432b.this.c(false);
                    }
                } finally {
                }
            }
        }
    }

    /* JADX INFO: renamed from: c9.b$b, reason: collision with other inner class name */
    public class RunnableC0196b implements Runnable {
        public RunnableC0196b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbstractC1432b abstractC1432b = AbstractC1432b.this;
            abstractC1432b.getClass();
            C2841a.b("BaseTrackStrategy", "DiskCheckRunnable run");
            abstractC1432b.a(false);
        }
    }

    public AbstractC1432b(int i10, int i11, F f10) {
        this.f11733c = f10;
        this.f11732a = i10;
        this.b = i11;
    }

    public final boolean a(boolean z4) {
        boolean zC;
        synchronized (this.f11734f) {
            try {
                try {
                    if (this.f11735g) {
                        d();
                        this.f11735g = false;
                    }
                    zC = c(z4);
                } catch (Exception e) {
                    C2841a.d("BaseTrackStrategy", "postTrackData error :" + C2841a.e(e));
                    return false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zC;
    }

    public abstract boolean b();

    public final boolean c(boolean z4) {
        Boolean boolValueOf;
        C1433c c1433c = (C1433c) this;
        boolean z7 = true;
        if (c1433c.f11738h.d() == 0 && c1433c.f11739i.b.size() == 0) {
            return false;
        }
        if (z4 && b()) {
            ScheduledFuture<?> scheduledFuture = this.d;
            if (scheduledFuture == null || scheduledFuture.isCancelled() || this.d.isDone()) {
                C2841a.b("BaseTrackStrategy", "start CacheCheck task");
                this.d = C2693b.a(new a(), ((long) this.f11732a) * 1000);
            }
            return true;
        }
        ScheduledFuture<?> scheduledFuture2 = this.d;
        if (scheduledFuture2 != null && !scheduledFuture2.isCancelled()) {
            C2841a.b("BaseTrackStrategy", "cancel Cache task");
            this.d.cancel(false);
        }
        ScheduledFuture<?> scheduledFuture3 = this.e;
        if (scheduledFuture3 != null && !scheduledFuture3.isCancelled()) {
            this.e.cancel(false);
        }
        C2841a.b("BaseTrackStrategy", "postTrackInfo:start to post");
        ArrayList<l> arrayList = c1433c.f().b;
        if (arrayList.size() != 0) {
            loop0: while (true) {
                boolean z10 = true;
                for (l lVar : arrayList) {
                    if (z10) {
                        if (lVar == null || TextUtils.isEmpty(lVar.B())) {
                            boolValueOf = Boolean.TRUE;
                        } else {
                            C2841a.b("InternalTrackStrategy", "sendTrackInfo: ");
                            h hVar = (h) c1433c.f11740j.a(h.class);
                            if (hVar != null) {
                                boolValueOf = Boolean.valueOf(hVar.e(lVar.B()));
                            } else {
                                C2841a.d("InternalTrackStrategy", "TrackCapability was not registered");
                                boolValueOf = Boolean.FALSE;
                            }
                        }
                        if (boolValueOf.booleanValue()) {
                            break;
                        }
                    }
                    z10 = false;
                }
            }
            z7 = false;
        }
        e();
        return z7;
    }

    public abstract void d();

    public final void e() {
        j jVar = (j) this.f11733c.f2255a;
        CopyOnWriteArraySet copyOnWriteArraySet = jVar.f10539g;
        if (copyOnWriteArraySet == null || copyOnWriteArraySet.size() <= 0) {
            return;
        }
        CopyOnWriteArraySet copyOnWriteArraySet2 = jVar.f10539g;
        Iterator it = copyOnWriteArraySet2.iterator();
        while (it.hasNext()) {
            jVar.f10538f.remove((String) it.next());
        }
        copyOnWriteArraySet2.clear();
    }
}
