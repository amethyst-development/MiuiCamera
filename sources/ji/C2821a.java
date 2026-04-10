package ji;

import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import android.util.ArrayMap;
import android.util.Log;
import android.view.Choreographer;
import android.view.Choreographer$VsyncCallback;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: renamed from: ji.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2821a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f23076f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ThreadLocal<C2821a> f23077g;
    public c d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayMap<b, Long> f23078a = new ArrayMap<>();
    public final ArrayList<b> b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0319a f23079c = new C0319a();
    public boolean e = false;

    /* JADX INFO: renamed from: ji.a$a, reason: collision with other inner class name */
    public class C0319a {
        public C0319a() {
        }

        public final void a(long j10) {
            ArrayList<b> arrayList;
            C2821a c2821a = C2821a.this;
            c2821a.getClass();
            long jUptimeMillis = SystemClock.uptimeMillis();
            int i10 = 0;
            while (true) {
                arrayList = c2821a.b;
                if (i10 >= arrayList.size()) {
                    break;
                }
                b bVar = arrayList.get(i10);
                if (bVar != null) {
                    ArrayMap<b, Long> arrayMap = c2821a.f23078a;
                    Long l8 = arrayMap.get(bVar);
                    if (l8 == null) {
                        bVar.doAnimationFrame(j10);
                    } else if (l8.longValue() < jUptimeMillis) {
                        arrayMap.remove(bVar);
                        bVar.doAnimationFrame(j10);
                    }
                }
                i10++;
            }
            if (c2821a.e) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    if (arrayList.get(size) == null) {
                        arrayList.remove(size);
                    }
                }
                c2821a.e = false;
            }
            if (arrayList.size() > 0) {
                c2821a.b().d();
            }
        }
    }

    /* JADX INFO: renamed from: ji.a$b */
    public interface b {
        boolean doAnimationFrame(long j10);
    }

    /* JADX INFO: renamed from: ji.a$c */
    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C0319a f23081a;

        public c(C0319a c0319a) {
            this.f23081a = c0319a;
        }

        public long a() {
            return 0L;
        }

        public boolean b() {
            return false;
        }

        public abstract boolean c();

        public abstract void d();

        public void e() {
        }
    }

    /* JADX INFO: renamed from: ji.a$d */
    public static class d extends c {
        public final Choreographer b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Looper f23082c;
        public final ChoreographerFrameCallbackC0320a d;

        /* JADX INFO: renamed from: ji.a$d$a, reason: collision with other inner class name */
        public class ChoreographerFrameCallbackC0320a implements Choreographer.FrameCallback {
            public ChoreographerFrameCallbackC0320a() {
            }

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j10) {
                d.this.f23081a.a(j10);
            }
        }

        public d(C0319a c0319a) {
            super(c0319a);
            this.b = Choreographer.getInstance();
            this.f23082c = Looper.myLooper();
            this.d = new ChoreographerFrameCallbackC0320a();
        }

        @Override // ji.C2821a.c
        public final boolean c() {
            return Thread.currentThread() == this.f23082c.getThread();
        }

        @Override // ji.C2821a.c
        public final void d() {
            this.b.postFrameCallback(this.d);
        }
    }

    /* JADX INFO: renamed from: ji.a$e */
    @RequiresApi(api = 33)
    public static class e extends c {
        public final Choreographer b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Method f23084c;
        public final Looper d;
        public long e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final ChoreographerVsyncCallbackC0321a f23085f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final b f23086g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f23087h;

        /* JADX INFO: renamed from: ji.a$e$a, reason: collision with other inner class name */
        public class ChoreographerVsyncCallbackC0321a implements Choreographer$VsyncCallback {
            public ChoreographerVsyncCallbackC0321a() {
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onVsync(@NonNull Choreographer.FrameData frameData) {
                boolean z4;
                Choreographer.FrameTimeline[] frameTimelines;
                int length;
                e eVar = e.this;
                Method method = eVar.f23084c;
                if (method != null) {
                    try {
                        long jLongValue = ((Long) method.invoke(eVar.b, null)).longValue();
                        if (jLongValue != -1) {
                            e eVar2 = e.this;
                            eVar2.e = jLongValue;
                            try {
                                eVar2.f23087h = true;
                                z4 = true;
                            } catch (Exception unused) {
                                z4 = true;
                                Log.w("OverScroller Animation", "onVsync getFramePeriodNSec failed");
                            }
                        } else {
                            z4 = false;
                        }
                    } catch (Exception unused2) {
                        z4 = false;
                    }
                }
                if (z4 || (length = (frameTimelines = frameData.getFrameTimelines()).length) <= 1) {
                    return;
                }
                e.this.e = Math.round(((frameTimelines[r0].getExpectedPresentationTimeNanos() - frameTimelines[0].getExpectedPresentationTimeNanos()) * 1.0d) / ((double) (length - 1)));
            }
        }

        /* JADX INFO: renamed from: ji.a$e$b */
        public class b implements Choreographer.FrameCallback {
            public b() {
            }

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j10) {
                e.this.f23081a.a(j10);
            }
        }

        public e(C0319a c0319a) {
            super(c0319a);
            this.b = Choreographer.getInstance();
            this.f23084c = null;
            this.d = Looper.myLooper();
            this.e = 0L;
            this.f23087h = false;
            if (C2821a.f23076f) {
                try {
                    Method declaredMethod = Choreographer.class.getDeclaredMethod("getFramePeriodNsecs", null);
                    this.f23084c = declaredMethod;
                    declaredMethod.setAccessible(true);
                } catch (Exception unused) {
                    Log.w("OverScroller Animation", "get getFramePeriodNSec failed ");
                }
            }
            this.f23085f = new ChoreographerVsyncCallbackC0321a();
            this.f23086g = new b();
        }

        @Override // ji.C2821a.c
        public final long a() {
            return this.e;
        }

        @Override // ji.C2821a.c
        public final boolean b() {
            return this.f23087h;
        }

        @Override // ji.C2821a.c
        public final boolean c() {
            return Thread.currentThread() == this.d.getThread();
        }

        @Override // ji.C2821a.c
        public final void d() {
            Choreographer choreographer = this.b;
            choreographer.postVsyncCallback(this.f23085f);
            choreographer.postFrameCallback(this.f23086g);
        }

        @Override // ji.C2821a.c
        public final void e() {
            this.b.postVsyncCallback(this.f23085f);
        }
    }

    static {
        Method method = ji.e.b;
        String str = "false";
        if (method != null) {
            try {
                str = (String) method.invoke(null, "ro.display.mimotion", "false");
            } catch (Exception e2) {
                Log.e("LiteSystemProperties", "key: ro.display.mimotion detail:" + e2);
            }
        }
        f23076f = Boolean.parseBoolean(str);
        f23077g = new ThreadLocal<>();
    }

    public static C2821a a() {
        ThreadLocal<C2821a> threadLocal = f23077g;
        if (threadLocal.get() == null) {
            threadLocal.set(new C2821a());
        }
        return threadLocal.get();
    }

    public final c b() {
        if (this.d == null) {
            int i10 = Build.VERSION.SDK_INT;
            C0319a c0319a = this.f23079c;
            if (i10 >= 33) {
                this.d = new e(c0319a);
            } else {
                this.d = new d(c0319a);
            }
        }
        return this.d;
    }
}
