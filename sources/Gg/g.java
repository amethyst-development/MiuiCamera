package Gg;

import Eg.InterfaceC0839i;
import af.InterfaceC1191h;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m<Object> f3171a = new m<>(-1, null, null, 0);
    public static final int b = bc.f.r("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f3172c = bc.f.r("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12);
    public static final Ja.a d = new Ja.a("BUFFERED", 1);
    public static final Ja.a e = new Ja.a("SHOULD_BUFFER", 1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Ja.a f3173f = new Ja.a("S_RESUMING_BY_RCV", 1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Ja.a f3174g = new Ja.a("RESUMING_BY_EB", 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Ja.a f3175h = new Ja.a("POISONED", 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Ja.a f3176i = new Ja.a("DONE_RCV", 1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Ja.a f3177j = new Ja.a("INTERRUPTED_SEND", 1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Ja.a f3178k = new Ja.a("INTERRUPTED_RCV", 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Ja.a f3179l = new Ja.a("CHANNEL_CLOSED", 1);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Ja.a f3180m = new Ja.a("SUSPEND", 1);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Ja.a f3181n = new Ja.a("SUSPEND_NO_WAITER", 1);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Ja.a f3182o = new Ja.a("FAILED", 1);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Ja.a f3183p = new Ja.a("NO_RECEIVE_RESULT", 1);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Ja.a f3184q = new Ja.a("CLOSE_HANDLER_CLOSED", 1);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Ja.a f3185r = new Ja.a("CLOSE_HANDLER_INVOKED", 1);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Ja.a f3186s = new Ja.a("NO_CLOSE_CAUSE", 1);

    public static final <T> boolean a(InterfaceC0839i<? super T> interfaceC0839i, T t10, lf.q<? super Throwable, ? super T, ? super InterfaceC1191h, We.s> qVar) {
        Ja.a aVarR = interfaceC0839i.r(t10, qVar);
        if (aVarR == null) {
            return false;
        }
        interfaceC0839i.o(aVarR);
        return true;
    }
}
