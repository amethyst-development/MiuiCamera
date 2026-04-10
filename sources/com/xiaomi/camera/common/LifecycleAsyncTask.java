package com.xiaomi.camera.common;

import A.I;
import A.RunnableC0615q3;
import A.X3;
import Bg.l;
import androidx.annotation.MainThread;
import androidx.view.DefaultLifecycleObserver;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import com.android.camera.log.Log;
import com.xiaomi.camera.rx.CameraSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LifecycleAsyncTask<Params, Progress, Result> implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AtomicInteger f18344g = new AtomicInteger(1);
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f18346c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile a f18345a = a.f18348a;
    public CompositeDisposable d = new CompositeDisposable();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashSet f18347f = new HashSet();
    public final AtomicBoolean e = new AtomicBoolean(false);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f18348a;
        public static final a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f18349c;
        public static final a d;
        public static final /* synthetic */ a[] e;

        static {
            a aVar = new a("PENDING", 0);
            f18348a = aVar;
            a aVar2 = new a("RUNNABLE", 1);
            b = aVar2;
            a aVar3 = new a("RUNNING", 2);
            f18349c = aVar3;
            a aVar4 = new a("FINISHED", 3);
            d = aVar4;
            e = new a[]{aVar, aVar2, aVar3, aVar4};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) e.clone();
        }
    }

    public static void a(LifecycleAsyncTask lifecycleAsyncTask, Object obj) {
        a aVar = a.d;
        lifecycleAsyncTask.getClass();
        try {
            if (!lifecycleAsyncTask.e.get()) {
                lifecycleAsyncTask.h(obj);
                l.u(CameraSchedulers.sMainThreadScheduler, new X3(lifecycleAsyncTask, 3));
            }
        } finally {
            lifecycleAsyncTask.f18345a = aVar;
            lifecycleAsyncTask.d = null;
        }
    }

    public final void b(Lifecycle lifecycle) {
        if (lifecycle != null) {
            WeakReference weakReference = new WeakReference(lifecycle);
            this.f18347f.add(weakReference);
            l.u(CameraSchedulers.sMainThreadScheduler, new RunnableC0615q3(1, this, weakReference));
        }
    }

    public final void c() {
        if (this.b != null) {
            this.f18346c = Thread.currentThread().getName();
            Thread.currentThread().setName(this.b + "# " + f18344g.getAndIncrement());
        }
    }

    public final void d() {
        if (this.e.get()) {
            return;
        }
        a aVar = this.f18345a;
        a aVar2 = a.d;
        if (aVar == aVar2) {
            return;
        }
        this.e.set(true);
        CompositeDisposable compositeDisposable = this.d;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        l.u(CameraSchedulers.sMainThreadScheduler, new X3(this, 3));
        if (this.f18345a != a.f18349c) {
            this.f18345a = aVar2;
            this.d = null;
        }
    }

    @MainThread
    public abstract Result e(Params... paramsArr);

    public final void f(String str, Object... objArr) {
        if (this.e.get()) {
            Log.e("LifecycleAsyncTask", "Cannot execute task: the task had already been canceled.", new Object[0]);
            return;
        }
        if (this.f18345a == a.f18348a) {
            this.f18345a = a.b;
            this.b = str;
            this.d.add(l.u(CameraSchedulers.sCameraWorkScheduler, new I(1, this, str, objArr)));
            return;
        }
        int iOrdinal = this.f18345a.ordinal();
        if (iOrdinal == 1 || iOrdinal == 2) {
            Log.e("LifecycleAsyncTask", "Cannot execute task: the task is already running.", new Object[0]);
        } else {
            if (iOrdinal != 3) {
                return;
            }
            Log.e("LifecycleAsyncTask", "Cannot execute task: the task has already been executed.", new Object[0]);
        }
    }

    public final boolean g() {
        if (this.e.get()) {
            Log.d("LifecycleAsyncTask", "checkTaskNeedContinue -> 任务已被取消", new Object[0]);
            return true;
        }
        if (!Thread.currentThread().isInterrupted()) {
            return false;
        }
        Log.d("LifecycleAsyncTask", "checkTaskNeedContinue -> 线程已被中断", new Object[0]);
        return true;
    }

    @MainThread
    public void h(Result result) {
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner lifecycleOwner) {
        Log.d("LifecycleAsyncTask", "DefaultLifecycleObserver#onDestroy -> start", new Object[0]);
        d();
    }
}
