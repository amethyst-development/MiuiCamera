package miuix.util;

import Th.c;
import Xh.a;
import Xh.b;
import android.os.Process;
import android.util.Log;

/* JADX INFO: loaded from: classes7.dex */
public final class Log$Facade {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f26587a;

    public static class PrintLogRunnable extends a implements Runnable {
        public Th.a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f26588c;
        public String d;
        public Throwable e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public c f26589f;

        @Override // Xh.a
        public final void a() {
            this.f26589f = null;
            this.b = null;
            this.f26588c = null;
            this.d = null;
            this.e = null;
        }

        @Override // java.lang.Runnable
        public final void run() {
            c cVar = this.f26589f;
            if (cVar == null) {
                Log.e("LogcatFacade", "mLogger is null");
            } else {
                cVar.a(this.b, 0L, this.f26588c, this.d, this.e);
            }
            if (this.f10214a) {
                Log.w("AbstractMessage", "Recycle message twice");
                return;
            }
            a();
            this.f10214a = true;
            b.a<?> aVar = b.f10215a.get(getClass());
            if (aVar == null) {
                return;
            }
            synchronized (aVar) {
                throw null;
            }
        }
    }

    public final void a(Th.a aVar, String str, String str2, Throwable th2) {
        this.f26587a.a(aVar, Process.myTid(), str, str2, th2);
    }
}
