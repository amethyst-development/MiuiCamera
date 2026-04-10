package wj;

import io.reactivex.BackpressureStrategy;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.plugins.RxJavaPlugins;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import vj.m;

/* JADX INFO: loaded from: classes8.dex */
public final class f<R> implements vj.c<R, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type f29967a;

    @Nullable
    public final Scheduler b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f29968c;
    public final boolean d;
    public final boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f29969f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f29970g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f29971h;

    public f(Type type, @Nullable Scheduler scheduler, boolean z4, boolean z7, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f29967a = type;
        this.b = scheduler;
        this.f29968c = z4;
        this.d = z7;
        this.e = z10;
        this.f29969f = z11;
        this.f29970g = z12;
        this.f29971h = z13;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002d  */
    @Override // vj.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(m mVar) {
        Observable aVar;
        Scheduler scheduler;
        Observable bVar = new b(mVar);
        if (!this.f29968c) {
            if (this.d) {
                aVar = new a(bVar);
            }
            scheduler = this.b;
            if (scheduler != null) {
                bVar = bVar.subscribeOn(scheduler);
            }
            return !this.e ? bVar.toFlowable(BackpressureStrategy.LATEST) : this.f29969f ? bVar.singleOrError() : this.f29970g ? bVar.singleElement() : this.f29971h ? bVar.ignoreElements() : RxJavaPlugins.onAssembly(bVar);
        }
        aVar = new e(bVar);
        bVar = aVar;
        scheduler = this.b;
        if (scheduler != null) {
        }
        if (!this.e) {
        }
    }

    @Override // vj.c
    public final Type b() {
        return this.f29967a;
    }
}
