package vb;

import java.util.concurrent.Callable;
import xb.C3631b;
import yb.C3713a;

/* JADX INFO: loaded from: classes4.dex */
public final class l implements Callable<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f29312a;
    public final /* synthetic */ com.android.camera.module.video.v b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f29313c;

    public l(k kVar, long j10, com.android.camera.module.video.v vVar) {
        this.f29313c = kVar;
        this.f29312a = j10;
        this.b = vVar;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.concurrent.Callable
    public final Boolean call() throws Exception {
        k kVar = this.f29313c;
        long j10 = this.f29312a;
        com.android.camera.module.video.v vVar = this.b;
        if (kVar.f29282T != null) {
            kVar.f29283U = true;
        }
        C3713a c3713a = kVar.f29295l;
        if (c3713a != null) {
            c3713a.m(j10);
        }
        C3631b c3631b = kVar.f29290g;
        if (c3631b != null) {
            c3631b.g();
        }
        if (vVar != null) {
            vVar.apply(0);
        }
        return Boolean.TRUE;
    }
}
