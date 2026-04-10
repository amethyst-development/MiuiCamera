package com.android.camera.fragment.top;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import b3.C1344d;
import com.android.camera.fragment.watermark.wmSettingV1.WatermarkTopAdapter;
import com.android.camera.fragment.watermark.wmSettingV1.WatermarkTopSimpleAdapter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import n9.C3009B;
import n9.C3012E;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FragmentTopMenu f14883a;
    public WatermarkTopAdapter b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WatermarkTopSimpleAdapter f14884c;
    public final C1344d.a d = C1344d.a();
    public final String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f14885f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f14886g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f14887h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f14888i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f14889j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f14890k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Handler f14891l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public a f14892m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f14893n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f14894o;

    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<X> f14895a;
        public final WeakReference<Context> b;

        public a(X x2, Context context) {
            this.f14895a = new WeakReference<>(x2);
            this.b = new WeakReference<>(context);
        }

        @Override // java.lang.Runnable
        @SuppressLint({"NotifyDataSetChanged"})
        public final void run() {
            final X x2 = this.f14895a.get();
            final Context context = this.b.get();
            if (x2 == null || context == null) {
                return;
            }
            final int i10 = Calendar.getInstance().get(13);
            final int i11 = Calendar.getInstance().get(12);
            final AtomicInteger atomicInteger = new AtomicInteger(0);
            ((ArrayList) C3012E.f26691a.h()).forEach(new Consumer() { // from class: com.android.camera.fragment.top.W
                /* JADX WARN: Removed duplicated region for block: B:15:0x004d  */
                @Override // java.util.function.Consumer
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void accept(Object obj) {
                    for (final com.xiaomi.cam.watermark.b bVar : ((C3009B) obj).b) {
                        if (bVar.l().f28812c.f30042h && L9.r.d(bVar)) {
                            TimeUnit timeUnitV = bVar.v();
                            final X x6 = x2;
                            final Context context2 = context;
                            AtomicInteger atomicInteger2 = atomicInteger;
                            final int i12 = i10;
                            final int i13 = i11;
                            if (timeUnitV != null) {
                                TimeUnit timeUnitV2 = bVar.v();
                                TimeUnit timeUnit = TimeUnit.SECONDS;
                                if (timeUnitV2.equals(timeUnit)) {
                                    X.a(x6, context2, atomicInteger2.get(), bVar, i12, timeUnit);
                                } else if (bVar.v() != null) {
                                    TimeUnit timeUnitV3 = bVar.v();
                                    TimeUnit timeUnit2 = TimeUnit.MINUTES;
                                    if (timeUnitV3.equals(timeUnit2)) {
                                        X.a(x6, context2, atomicInteger2.get(), bVar, i13, timeUnit2);
                                    }
                                }
                                final int i14 = atomicInteger2.get();
                                bVar.f18248f.o().forEach(new BiConsumer() { // from class: com.android.camera.fragment.top.V
                                    @Override // java.util.function.BiConsumer
                                    public final void accept(Object obj2, Object obj3) {
                                        String str = (String) obj2;
                                        String str2 = (String) obj3;
                                        X x10 = x6;
                                        String strSubstring = str.substring(str.lastIndexOf(95) + 1);
                                        if (str2 == null || !str2.equals("time")) {
                                            return;
                                        }
                                        com.xiaomi.cam.watermark.b bVar2 = bVar;
                                        if (bVar2.u(strSubstring) != null) {
                                            TimeUnit timeUnitU = bVar2.u(strSubstring);
                                            Context context3 = context2;
                                            int i15 = i14;
                                            if (timeUnitU != null && bVar2.u(strSubstring).equals(TimeUnit.SECONDS)) {
                                                if (x10.f14893n != i12) {
                                                    x10.f14890k = true;
                                                    bVar2.X(System.currentTimeMillis(), strSubstring);
                                                    x10.b.h(i15, bVar2.t(context3));
                                                    return;
                                                }
                                                return;
                                            }
                                            if (bVar2.u(strSubstring) == null || !bVar2.u(strSubstring).equals(TimeUnit.MINUTES) || x10.f14894o == i13) {
                                                return;
                                            }
                                            x10.f14890k = true;
                                            bVar2.X(System.currentTimeMillis(), strSubstring);
                                            x10.b.h(i15, bVar2.t(context3));
                                        }
                                    }
                                });
                                atomicInteger2.getAndIncrement();
                            }
                        }
                    }
                }
            });
            if (x2.f14890k) {
                x2.b.notifyDataSetChanged();
                x2.f14890k = false;
            }
            x2.f14893n = i10;
            x2.f14894o = i11;
            Handler handler = x2.f14891l;
            if (handler != null) {
                handler.postDelayed(this, 1000L);
            }
        }
    }

    public X() {
        C3593b c3593b = C3593b.C0436b.f29857a;
        this.e = c3593b.p();
        this.f14885f = c3593b.q();
        this.f14886g = System.currentTimeMillis();
        this.f14887h = "";
        this.f14888i = "";
        this.f14891l = new Handler(Looper.getMainLooper());
        this.f14893n = -1;
        this.f14894o = -1;
    }

    public static void a(X x2, Context context, int i10, com.xiaomi.cam.watermark.b bVar, int i11, TimeUnit timeUnit) {
        if (timeUnit.equals(TimeUnit.SECONDS)) {
            if (x2.f14893n != i11) {
                x2.f14890k = true;
                bVar.a0(System.currentTimeMillis());
                x2.b.h(i10, bVar.t(context));
                return;
            }
            return;
        }
        if (!timeUnit.equals(TimeUnit.MINUTES) || x2.f14894o == i11) {
            return;
        }
        x2.f14890k = true;
        bVar.a0(System.currentTimeMillis());
        x2.b.h(i10, bVar.t(context));
    }

    public final void b() {
        a aVar = this.f14892m;
        if (aVar != null) {
            this.f14891l.removeCallbacks(aVar);
            this.f14892m = null;
        }
    }
}
