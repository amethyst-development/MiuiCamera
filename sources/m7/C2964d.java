package m7;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: m7.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2964d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicInteger f24112a;
    public final HashSet b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PriorityBlockingQueue<AbstractC2963c> f24113c;
    public final Ue.a d;
    public final C2961a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C2962b[] f24114f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f24115g;

    /* JADX INFO: renamed from: m7.d$a */
    public interface a<T> {
        void a();
    }

    public C2964d(Ue.a aVar) {
        C2961a c2961a = new C2961a(new Handler(Looper.getMainLooper()));
        this.f24112a = new AtomicInteger();
        this.b = new HashSet();
        this.f24113c = new PriorityBlockingQueue<>();
        this.f24115g = new ArrayList();
        this.d = aVar;
        this.f24114f = new C2962b[4];
        this.e = c2961a;
    }

    public final void a(AbstractC2963c abstractC2963c) {
        abstractC2963c.e = this;
        synchronized (this.b) {
            this.b.add(abstractC2963c);
        }
        abstractC2963c.d = Integer.valueOf(this.f24112a.incrementAndGet());
        this.f24113c.add(abstractC2963c);
    }
}
