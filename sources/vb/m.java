package vb;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
public final class m implements Callable<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f29314a;
    public final /* synthetic */ k b;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public m(k kVar, long j10) {
        this.b = kVar;
        this.f29314a = j10;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.concurrent.Callable
    public final Boolean call() throws Exception {
        yb.h hVar = this.b.f29294k;
        if (hVar != null) {
            hVar.m(this.f29314a);
        }
        return Boolean.TRUE;
    }
}
