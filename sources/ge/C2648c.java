package ge;

import A.C0589l2;
import A3.n2;
import E2.q;
import F3.h;
import com.xiaomi.renderengine.log.LogRE;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import o5.C3093i;

/* JADX INFO: renamed from: ge.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2648c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22282a;
    public final LinkedList<C2646a> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22283c;
    public final LinkedList<C2646a> d;
    public Disposable e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Disposable f22284f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C3093i f22285g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C2648c() {
        this.b = new LinkedList<>();
        this.f22282a = "ReceivePreviewFrameRateMonitor";
    }

    public final void a() {
        final C2646a c2646a = new C2646a();
        c2646a.b = System.currentTimeMillis();
        c2646a.f22280a = this.f22283c;
        Disposable disposable = this.f22284f;
        if (disposable != null && !disposable.isDisposed()) {
            this.f22284f.dispose();
        }
        this.e = Observable.just(Boolean.TRUE).observeOn(Schedulers.trampoline()).subscribe(new Consumer() { // from class: ge.b
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                C2648c c2648c = this.f22281a;
                LinkedList<C2646a> linkedList = c2648c.d;
                C2646a c2646a2 = c2646a;
                if (linkedList != null && c2648c.f22285g != null) {
                    linkedList.add(c2646a2);
                }
                LinkedList<C2646a> linkedList2 = c2648c.b;
                linkedList2.add(c2646a2);
                if (c2646a2.b - linkedList2.getFirst().b >= 5000) {
                    if (linkedList2.size() > 1) {
                        long size = (linkedList2.getLast().b - linkedList2.getFirst().b) / ((long) (linkedList2.size() - 1));
                        Iterator<C2646a> it = linkedList2.iterator();
                        C2646a next = it.next();
                        long j10 = 0;
                        long j11 = Long.MIN_VALUE;
                        long j12 = Long.MAX_VALUE;
                        while (it.hasNext()) {
                            C2646a next2 = it.next();
                            long j13 = size;
                            long j14 = next2.b - next.b;
                            if (j14 > j11) {
                                j11 = j14;
                            }
                            if (j14 < j12) {
                                j12 = j14;
                            }
                            long j15 = j14 - j13;
                            j10 += j15 * j15;
                            next = next2;
                            size = j13;
                        }
                        long size2 = j10 / ((long) (linkedList2.size() - 1));
                        String str = c2648c.f22282a;
                        if (size2 > 15) {
                            Locale locale = Locale.ENGLISH;
                            int i10 = linkedList2.getFirst().f22280a;
                            int i11 = linkedList2.getLast().f22280a;
                            int size3 = linkedList2.size();
                            StringBuilder sbC = C0589l2.c(size2, "preview monitor not pass: variance = ", ", max = ");
                            sbC.append(j11);
                            sbC.append(", min = ");
                            sbC.append(j12);
                            sbC.append(", first frame = ");
                            androidx.concurrent.futures.a.h(sbC, i10, ", last frame = ", i11, ", frame num = ");
                            sbC.append(size3);
                            LogRE.d(str, sbC.toString());
                        } else {
                            LogRE.d(str, "preview monitor pass");
                        }
                        linkedList2.clear();
                    }
                    linkedList2.add(c2646a2);
                }
            }
        }, new q(this, 6));
    }

    public final void b() {
        this.f22283c = 0;
        Disposable disposable = this.e;
        if (disposable != null && !disposable.isDisposed()) {
            this.e.dispose();
        }
        this.f22284f = Observable.just(Boolean.TRUE).observeOn(Schedulers.trampoline()).subscribe(new n2(this, 7), new h(this, 6));
    }

    public C2648c(C3093i c3093i) {
        this.b = new LinkedList<>();
        this.d = new LinkedList<>();
        this.f22285g = c3093i;
        this.f22282a = "RenderPreviewFrameRateMonitor";
    }
}
