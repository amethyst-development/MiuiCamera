package com.xiaomi.continuity.netbus;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import lc.f;
import lc.x;
import lc.y;
import mc.C2974a;

/* JADX INFO: loaded from: classes5.dex */
public final class d<T extends IInterface> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ThreadPoolExecutor f18665j = new ThreadPoolExecutor(1, 1, 10, TimeUnit.SECONDS, new ArrayBlockingQueue(256, true), new ThreadPoolExecutor.DiscardOldestPolicy());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Long f18666k = 20L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f18667a;
    public final Intent b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18668c;
    public final b<T> d;
    public final f e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f18669f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public T f18670g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f18671h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final y f18672i = new IBinder.DeathRecipient() { // from class: lc.y
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            this.f23873a.a();
        }
    };

    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            d dVar = d.this;
            C2974a.a(dVar.f18668c, "onServiceConnected()", new Object[0]);
            dVar.e(iBinder);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            d dVar = d.this;
            C2974a.a(dVar.f18668c, "onServiceDisconnected()", new Object[0]);
            dVar.a();
        }
    }

    public interface b<T> {
        T asInterface(IBinder iBinder);
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ReentrantLock f18674a;
        public final Condition b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f18675c;

        public c() {
            ReentrantLock reentrantLock = new ReentrantLock();
            this.f18674a = reentrantLock;
            this.b = reentrantLock.newCondition();
            this.f18675c = false;
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.continuity.netbus.d$d, reason: collision with other inner class name */
    public interface InterfaceC0269d {
        void b(Exception exc);
    }

    public interface e<T> {
        void a(IInterface iInterface);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [lc.y] */
    public d(Context context, Intent intent, String str, b<T> bVar, f fVar) {
        Objects.requireNonNull(context);
        this.f18667a = context.getApplicationContext();
        this.b = intent;
        this.f18668c = str;
        this.d = bVar;
        this.e = fVar;
        this.f18669f = new c();
        this.f18671h = new a();
    }

    public final void a() {
        C2974a.c(this.f18668c, "binderDied()", new Object[0]);
        IInterface iInterfaceD = d();
        if (iInterfaceD != null) {
            try {
                iInterfaceD.asBinder().unlinkToDeath(this.f18672i, 0);
            } catch (NullPointerException | NoSuchElementException e2) {
                e2.printStackTrace();
            }
            e(null);
            this.e.binderDied();
        }
    }

    public final void b() {
        String str = this.f18668c;
        C2974a.a(str, "binderService()", new Object[0]);
        c cVar = this.f18669f;
        ReentrantLock reentrantLock = cVar.f18674a;
        ReentrantLock reentrantLock2 = cVar.f18674a;
        reentrantLock.lock();
        if (!cVar.f18675c) {
            cVar.f18675c = true;
            a aVar = this.f18671h;
            boolean z4 = x.f23872a;
            this.f18667a.bindService(this.b, aVar, 1);
        }
        try {
            C2974a.a(str, "bind service timeout:%s", Boolean.valueOf(!cVar.b.await(f18666k.longValue(), TimeUnit.SECONDS)));
        } finally {
            cVar.f18675c = false;
            reentrantLock2.unlock();
        }
    }

    public final void c(e<T> eVar, InterfaceC0269d interfaceC0269d) {
        f18665j.execute(new com.google.firebase.crashlytics.internal.common.f(1, this, interfaceC0269d, eVar));
    }

    public final T d() {
        c cVar = this.f18669f;
        cVar.f18674a.lock();
        try {
            return this.f18670g;
        } finally {
            cVar.f18674a.unlock();
        }
    }

    public final void e(IBinder iBinder) {
        c cVar = this.f18669f;
        cVar.f18674a.lock();
        ReentrantLock reentrantLock = cVar.f18674a;
        Condition condition = cVar.b;
        try {
            try {
                if (iBinder != null) {
                    iBinder.linkToDeath(this.f18672i, 0);
                    this.f18670g = this.d.asInterface(iBinder);
                } else {
                    this.f18670g = null;
                }
            } catch (Exception e2) {
                C2974a.b(this.f18668c, e2, e2.getMessage(), new Object[0]);
                a();
            }
            condition.signalAll();
            reentrantLock.unlock();
        } catch (Throwable th2) {
            condition.signalAll();
            reentrantLock.unlock();
            throw th2;
        }
    }
}
