package Xb;

import io.reactivex.Completable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f10103a = new LinkedHashMap();

    public final synchronized void a(Object id2) {
        kotlin.jvm.internal.l.f(id2, "id");
        Disposable disposable = (Disposable) this.f10103a.remove(id2);
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final synchronized void b() {
        try {
            Iterator it = this.f10103a.values().iterator();
            while (it.hasNext()) {
                ((Disposable) it.next()).dispose();
            }
            this.f10103a.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void c(Action action, Scheduler scheduler, long j10) {
        kotlin.jvm.internal.l.f(action, "action");
        kotlin.jvm.internal.l.f(scheduler, "scheduler");
        d(action, action, scheduler, j10);
    }

    public final synchronized void d(final Object id2, final Action action, Scheduler scheduler, long j10) {
        try {
            kotlin.jvm.internal.l.f(id2, "id");
            kotlin.jvm.internal.l.f(action, "action");
            kotlin.jvm.internal.l.f(scheduler, "scheduler");
            a(id2);
            this.f10103a.put(id2, j10 > 0 ? Completable.timer(j10, TimeUnit.MILLISECONDS, scheduler).subscribe(new Action() { // from class: Xb.y
                @Override // io.reactivex.functions.Action
                public final void run() throws Exception {
                    action.run();
                    this.a(id2);
                }
            }) : Completable.fromAction(action).subscribeOn(scheduler).subscribe(new Action() { // from class: Xb.z
                @Override // io.reactivex.functions.Action
                public final void run() {
                    this.f10144a.a(id2);
                }
            }));
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
