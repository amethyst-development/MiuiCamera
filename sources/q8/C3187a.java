package q8;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import androidx.core.util.Pools;
import java.util.concurrent.ArrayBlockingQueue;

/* JADX INFO: renamed from: q8.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3187a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LayoutInflater f27665a;
    public final Handler b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f27666c;

    /* JADX INFO: renamed from: q8.a$a, reason: collision with other inner class name */
    public class C0387a implements Handler.Callback {
        public C0387a() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            b bVar = (b) message.obj;
            View view = bVar.d;
            C3187a c3187a = C3187a.this;
            if (view == null) {
                bVar.d = c3187a.f27665a.inflate(bVar.f27669c, bVar.b, false);
            }
            bVar.e.onInflateFinished(bVar.d, bVar.f27669c, bVar.b);
            c cVar = c3187a.f27666c;
            cVar.getClass();
            bVar.e = null;
            bVar.f27668a = null;
            bVar.b = null;
            bVar.f27669c = 0;
            bVar.d = null;
            cVar.b.release(bVar);
            return true;
        }
    }

    /* JADX INFO: renamed from: q8.a$b */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public C3187a f27668a;
        public ViewGroup b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f27669c;
        public View d;
        public d e;
    }

    /* JADX INFO: renamed from: q8.a$c */
    public static class c extends Thread {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f27670c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ArrayBlockingQueue<b> f27671a;
        public Pools.SynchronizedPool<b> b;

        static {
            c cVar = new c();
            cVar.f27671a = new ArrayBlockingQueue<>(10);
            cVar.b = new Pools.SynchronizedPool<>(10);
            f27670c = cVar;
            cVar.start();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            while (true) {
                try {
                    b bVarTake = this.f27671a.take();
                    try {
                        bVarTake.d = bVarTake.f27668a.f27665a.inflate(bVarTake.f27669c, bVarTake.b, false);
                    } catch (RuntimeException e) {
                        Log.w("AsyncLayoutInflater", "Failed to inflate resource in the background! Retrying on the UI thread", e);
                    }
                    Message.obtain(bVarTake.f27668a.b, 0, bVarTake).sendToTarget();
                } catch (InterruptedException e2) {
                    Log.w("AsyncLayoutInflater", e2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: q8.a$d */
    public interface d {
        void onInflateFinished(@NonNull View view, @LayoutRes int i10, @Nullable ViewGroup viewGroup);
    }

    public C3187a(@NonNull Context context) {
        C0387a c0387a = new C0387a();
        this.f27665a = LayoutInflater.from(context);
        this.b = new Handler(c0387a);
        this.f27666c = c.f27670c;
    }

    @UiThread
    public final void a(@LayoutRes int i10, @Nullable ViewGroup viewGroup, @NonNull d dVar) {
        c cVar = this.f27666c;
        b bVarAcquire = cVar.b.acquire();
        if (bVarAcquire == null) {
            bVarAcquire = new b();
        }
        bVarAcquire.f27668a = this;
        bVarAcquire.f27669c = i10;
        bVarAcquire.b = viewGroup;
        bVarAcquire.e = dVar;
        try {
            cVar.f27671a.put(bVarAcquire);
        } catch (InterruptedException e) {
            throw new RuntimeException("Failed to enqueue async inflate request", e);
        }
    }
}
