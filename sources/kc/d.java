package kc;

import A.W2;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import jc.InterfaceC2815b;
import jc.d;
import jc.g;
import mc.C2974a;

/* JADX INFO: loaded from: classes5.dex */
public class d<I extends IInterface> extends ArrayDeque<e<I, ?>> implements ServiceConnection, IBinder.DeathRecipient, Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f23308f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Intent f23309g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Handler f23310h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f23311i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f23306a = this;
    public final ArrayList b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f23307c = new Handler(Looper.getMainLooper());
    public final d d = this;
    public final d e = this;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile d.a f23312j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile g f23313k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f23314l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f23315m = false;

    public class a<II, R> extends C2847b<R> implements e<II, R>, BiConsumer<R, Throwable> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public jc.c f23316g;

        public a() {
            d(30000L, TimeUnit.MILLISECONDS);
        }

        @Override // kc.e
        public final Object a(g gVar) {
            this.f23316g.getClass();
            return gVar.d();
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Throwable th2) {
            Throwable th3 = th2;
            if (th3 != null) {
                completeExceptionally(th3);
            } else {
                complete(obj);
            }
        }

        @Override // kc.C2847b
        public final void c(R r10, Throwable th2) {
            super.c(r10, th2);
            d dVar = d.this;
            ArrayList arrayList = dVar.b;
            if (arrayList.remove(this) && arrayList.isEmpty()) {
                dVar.f23306a.isEmpty();
            }
        }

        @Override // kc.C2847b, java.util.concurrent.CompletableFuture, java.util.concurrent.Future
        public final boolean cancel(boolean z4) {
            if (z4) {
                C2974a.d(5, "ServiceConnector.Impl", null, "mayInterruptIfRunning not supported - ignoring", new Object[0]);
            }
            return super.cancel(z4) || d.this.f23306a.remove(this);
        }

        @Override // java.util.concurrent.CompletableFuture
        public final String toString() {
            return this.f23316g + " wrapped into " + super.toString();
        }
    }

    public d(Context context, Intent intent) {
        this.f23308f = context;
        this.f23309g = intent;
        if (jc.e.f23064n == null) {
            synchronized (jc.e.class) {
                try {
                    if (jc.e.f23064n == null) {
                        jc.e.f23064n = new HandlerThread("continuity-service-manager-connector", 0);
                        jc.e.f23064n.start();
                    }
                } finally {
                }
            }
        }
        Handler handler = new Handler(jc.e.f23064n.getLooper());
        this.f23310h = handler;
        this.f23311i = new c(handler);
    }

    public static void b(e eVar, Throwable th2) {
        a aVar = (a) (a.class.isInstance(eVar) ? eVar : null);
        if (aVar != null) {
            aVar.completeExceptionally(th2);
        }
        if (aVar != null) {
            return;
        }
        C2974a.b("ServiceConnector.Impl", th2, "Job failed: " + eVar, new Object[0]);
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        C2974a.c("ServiceConnector.Impl", "binderDied.", new Object[0]);
        this.f23313k = null;
        this.f23315m = true;
        this.f23310h.post(new W2(this, 26));
        d.a aVar = this.f23312j;
        if (aVar != null) {
            C2974a.c("ContinuityServiceManager", "onBinderDied.", new Object[0]);
            Iterator<InterfaceC2815b> it = jc.d.this.f23062c.iterator();
            while (it.hasNext()) {
                it.next().onBinderDied();
            }
        }
    }

    public final void d(g gVar, boolean z4) {
        d.a aVar = this.f23312j;
        if (aVar != null) {
            if (z4) {
                Iterator<InterfaceC2815b> it = jc.d.this.f23062c.iterator();
                while (it.hasNext()) {
                    it.next().getClass();
                }
            } else {
                Iterator<InterfaceC2815b> it2 = jc.d.this.f23062c.iterator();
                while (it2.hasNext()) {
                    it2.next().onDisconnected();
                }
            }
        }
    }

    public final a g(jc.c cVar) {
        a aVar = new a();
        aVar.f23316g = cVar;
        this.f23307c.removeCallbacks(this.e);
        Handler handler = this.f23310h;
        if (!handler.post(new M3.a(7, this, aVar))) {
            aVar.completeExceptionally(new IllegalStateException("Failed to post a job to handler. Likely " + handler.getLooper() + " is exiting"));
        }
        return aVar;
    }

    public final void l() {
        g gVar;
        while (true) {
            e eVarPoll = this.f23306a.poll();
            if (eVarPoll == null) {
                if (this.b.isEmpty()) {
                    this.f23306a.isEmpty();
                    return;
                }
                return;
            }
            a aVar = (a) (a.class.isInstance(eVarPoll) ? eVarPoll : null);
            try {
                gVar = this.f23313k;
            } catch (Throwable th2) {
                b(eVarPoll, th2);
            }
            if (gVar == null) {
                return;
            }
            Object objA = eVarPoll.a(gVar);
            if (aVar != null) {
                aVar.complete(objA);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        C2974a.c("ServiceConnector.Impl", "onBindingDied " + componentName.getPackageName(), new Object[0]);
        binderDied();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        g gVar;
        if (this.f23315m) {
            C2974a.c("ServiceConnector.Impl", "Ignoring onServiceConnected due to ongoing unbinding: " + this, new Object[0]);
            return;
        }
        int i10 = g.a.f23067a;
        if (iBinder == null) {
            gVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.xiaomi.continuity.IContinuityServiceManager");
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof g)) {
                g.a.C0318a c0318a = new g.a.C0318a();
                c0318a.f23068a = iBinder;
                gVar = c0318a;
            } else {
                gVar = (g) iInterfaceQueryLocalInterface;
            }
        }
        this.f23313k = gVar;
        this.f23314l = false;
        try {
            iBinder.linkToDeath(this, 0);
        } catch (RemoteException e) {
            C2974a.b("ServiceConnector.Impl", e, "onServiceConnected " + componentName + ": ", new Object[0]);
        }
        d(gVar, true);
        l();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f23314l = true;
        g gVar = this.f23313k;
        if (gVar != null) {
            d(gVar, false);
            this.f23313k = null;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f23315m = true;
        this.f23310h.post(new W2(this, 26));
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ServiceConnector@");
        sb2.append(System.identityHashCode(this) % 1000);
        sb2.append("()[");
        sb2.append(this.f23314l ? "Binding..." : this.f23315m ? "Unbinding..." : this.f23313k != null ? "Bound" : "Unbound");
        d dVar = this.f23306a;
        if (!dVar.isEmpty()) {
            sb2.append(", ");
            sb2.append(dVar.size());
            sb2.append(" pending job(s)");
        }
        ArrayList arrayList = this.b;
        if (!arrayList.isEmpty()) {
            sb2.append(", ");
            sb2.append(arrayList.size());
            sb2.append(" unfinished async job(s)");
        }
        sb2.append("]");
        return sb2.toString();
    }
}
