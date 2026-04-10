package com.android.camera.module.video;

import A.C0644w3;
import com.android.camera.ActivityBase;
import com.android.camera.Camera;
import com.android.camera.log.Log;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public final class t {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final t f15791g = new t();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ExecutorService f15792a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i f15793c;
    public s d;
    public final Object b = new Object();
    public boolean e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap<Integer, Integer> f15794f = new LinkedHashMap<>(2);

    public static class a implements Callable<p> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<x> f15795a;
        public final WeakReference<C1560b> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final WeakReference<ActivityBase> f15796c;
        public final int d;

        public a(x xVar, C1560b c1560b, Camera camera, int i10) {
            this.f15795a = new WeakReference<>(xVar);
            this.b = new WeakReference<>(c1560b);
            this.f15796c = new WeakReference<>(camera);
            this.d = i10;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.concurrent.Callable
        public final p call() throws Exception {
            Log.d("MediaRecorderCreator", "prepare media recorder: E", new Object[0]);
            x xVar = this.f15795a.get();
            C1560b c1560b = this.b.get();
            ActivityBase activityBase = this.f15796c.get();
            p pVarH = (xVar == null || c1560b == null || activityBase == null) ? null : xVar.h(false, c1560b, activityBase, this.d, true);
            StringBuilder sb2 = new StringBuilder("prepare media recorder: X. result = ");
            sb2.append(pVarH == null ? "null" : Boolean.toString(pVarH.f15785c));
            Log.d("MediaRecorderCreator", sb2.toString(), new Object[0]);
            return pVarH;
        }
    }

    public static t a() {
        t tVar = f15791g;
        if (tVar.d == null) {
            tVar.d = new s(tVar);
            Q1.e.c().f7980a.c(tVar.d);
        }
        return tVar;
    }

    public final void b(int i10) {
        Log.d("MediaRecorderCreator", C0644w3.i("releaseMediaRecorder: camera , = ", i10), new Object[0]);
        synchronized (this.b) {
            try {
                i iVar = this.f15793c;
                if (iVar != null) {
                    boolean z4 = iVar.b.f15813f.f15801h;
                    Log.d("MediaRecorderCreator", "releaseMediaRecorder: isStop , = " + z4, new Object[0]);
                    this.f15793c.f15765a.cancel(true);
                    if (z4) {
                        this.f15793c.b.j();
                    }
                }
                if (!this.f15794f.isEmpty() && this.f15794f.containsKey(Integer.valueOf(i10))) {
                    Log.d("MediaRecorderCreator", "releaseMediaRecorder: remove hash map", new Object[0]);
                    this.f15794f.remove(Integer.valueOf(i10));
                }
                this.f15793c = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
