package Ib;

import A.RunnableC0568h1;
import Eg.B0;
import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantLock;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import okhttp3.ResponseBody;
import tc.C3378a;
import tc.C3380c;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements hj.a, Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f3741a;
    public Object b;

    @Override // hj.a
    public void a(int i10) {
    }

    @Override // hj.a
    public void b(Object obj, Object obj2) {
        ((HashMap) this.f3741a).put(obj, new WeakReference(obj2));
    }

    @Override // hj.a
    public Object c(Object obj) {
        Reference reference = (Reference) ((HashMap) this.f3741a).get(obj);
        if (reference != null) {
            return reference.get();
        }
        return null;
    }

    @Override // hj.a
    public void clear() {
        ReentrantLock reentrantLock = (ReentrantLock) this.b;
        reentrantLock.lock();
        try {
            ((HashMap) this.f3741a).clear();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // hj.a
    public Object get(Object obj) {
        ReentrantLock reentrantLock = (ReentrantLock) this.b;
        reentrantLock.lock();
        try {
            Reference reference = (Reference) ((HashMap) this.f3741a).get(obj);
            if (reference != null) {
                return reference.get();
            }
            return null;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // hj.a
    public void lock() {
        ((ReentrantLock) this.b).lock();
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        ((C3378a) this.b).f28535a.post(new B0(1, (C3380c) this.f3741a, iOException));
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        C3380c c3380c = (C3380c) this.f3741a;
        C3378a c3378a = (C3378a) this.b;
        try {
            ResponseBody responseBodyBody = response.body();
            if (response.code() == 200 && responseBodyBody != null) {
                c3378a.f28535a.post(new RunnableC0568h1(10, c3380c, responseBodyBody.string()));
            } else if (responseBodyBody != null) {
                c3378a.f28535a.post(new B0(1, c3380c, new IOException(responseBodyBody.string())));
            } else {
                c3378a.f28535a.post(new B0(1, c3380c, new IOException(response.message())));
            }
        } catch (IOException e) {
            c3378a.f28535a.post(new B0(1, c3380c, e));
        }
    }

    @Override // hj.a
    public void put(Object obj, Object obj2) {
        ReentrantLock reentrantLock = (ReentrantLock) this.b;
        reentrantLock.lock();
        try {
            ((HashMap) this.f3741a).put(obj, new WeakReference(obj2));
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // hj.a
    public void remove(Object obj) {
        ReentrantLock reentrantLock = (ReentrantLock) this.b;
        reentrantLock.lock();
        try {
            ((HashMap) this.f3741a).remove(obj);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // hj.a
    public void unlock() {
        ((ReentrantLock) this.b).unlock();
    }
}
