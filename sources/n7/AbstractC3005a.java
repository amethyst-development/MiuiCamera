package n7;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.AsyncTask;
import android.os.Debug;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import q7.i;

/* JADX INFO: renamed from: n7.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3005a {
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Intent f26677c;
    public b d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f26678f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ThreadPoolExecutor f26680h;
    public final ServiceConnectionC0356a e = new ServiceConnectionC0356a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f26679g = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26676a = getClass().getSimpleName();

    /* JADX INFO: renamed from: n7.a$a, reason: collision with other inner class name */
    public class ServiceConnectionC0356a implements ServiceConnection {

        /* JADX INFO: renamed from: n7.a$a$a, reason: collision with other inner class name */
        public class AsyncTaskC0357a extends AsyncTask<Void, Void, Void> {
            public AsyncTaskC0357a() {
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object[]] */
            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // android.os.AsyncTask
            public final Void doInBackground(Void[] voidArr) {
                try {
                    AbstractC3005a.this.d.run();
                } catch (RemoteException unused) {
                }
                try {
                    AbstractC3005a abstractC3005a = AbstractC3005a.this;
                    abstractC3005a.b.unbindService(abstractC3005a.e);
                } catch (RuntimeException e) {
                    Log.e(AbstractC3005a.this.f26676a, "RuntimeException when trying to unbind from service", e);
                }
                AbstractC3005a.this.getClass();
                synchronized (AbstractC3005a.this.e) {
                    AbstractC3005a.this.e.notify();
                }
                return null;
            }
        }

        public ServiceConnectionC0356a() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            AbstractC3005a abstractC3005a = AbstractC3005a.this;
            abstractC3005a.u0(iBinder);
            new AsyncTaskC0357a().executeOnExecutor(abstractC3005a.f26680h, new Void[0]);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            AbstractC3005a.this.getClass();
        }
    }

    /* JADX INFO: renamed from: n7.a$b */
    public interface b {
        void run() throws RemoteException;
    }

    public AbstractC3005a(Context context, Intent intent) {
        this.f26678f = 45;
        this.b = context;
        this.f26677c = intent;
        if (Debug.isDebuggerConnected()) {
            this.f26678f = 180;
        }
        if (this.f26680h == null) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 5, 60L, TimeUnit.SECONDS, new ArrayBlockingQueue(100), new i(), new ThreadPoolExecutor.DiscardOldestPolicy());
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            this.f26680h = threadPoolExecutor;
        }
    }

    public abstract void u0(IBinder iBinder);

    public final void v0(b bVar) throws IllegalStateException {
        if (this.f26679g) {
            throw new IllegalStateException("Cannot call setTask twice on the same ServiceProxy.");
        }
        this.f26679g = true;
        this.d = bVar;
        System.currentTimeMillis();
        System.currentTimeMillis();
        ServiceConnectionC0356a serviceConnectionC0356a = this.e;
        this.b.bindService(this.f26677c, serviceConnectionC0356a, 1);
    }

    public final void w0() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("This cannot be called on the main thread.");
        }
        synchronized (this.e) {
            System.currentTimeMillis();
            try {
                this.e.wait(((long) this.f26678f) * 1000);
            } catch (InterruptedException unused) {
            }
        }
    }
}
