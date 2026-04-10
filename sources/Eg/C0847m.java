package Eg;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: Eg.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0847m extends C0856u {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f2472c = AtomicIntegerFieldUpdater.newUpdater(C0847m.class, "_resumed$volatile");
    private volatile /* synthetic */ int _resumed$volatile;

    public C0847m(C0843k c0843k, Throwable th2, boolean z4) {
        if (th2 == null) {
            th2 = new CancellationException("Continuation " + c0843k + " was cancelled normally");
        }
        super(th2, z4);
        this._resumed$volatile = 0;
    }
}
