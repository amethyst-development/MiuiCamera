package Dg;

import Jg.i;
import java.util.concurrent.TimeUnit;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class c {
    public static final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f1987c;
    public static final c d;
    public static final c e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f1988f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f1989g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ c[] f1990h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TimeUnit f1991a;

    static {
        c cVar = new c("NANOSECONDS", 0, TimeUnit.NANOSECONDS);
        b = cVar;
        c cVar2 = new c("MICROSECONDS", 1, TimeUnit.MICROSECONDS);
        c cVar3 = new c("MILLISECONDS", 2, TimeUnit.MILLISECONDS);
        f1987c = cVar3;
        c cVar4 = new c("SECONDS", 3, TimeUnit.SECONDS);
        d = cVar4;
        c cVar5 = new c("MINUTES", 4, TimeUnit.MINUTES);
        e = cVar5;
        c cVar6 = new c("HOURS", 5, TimeUnit.HOURS);
        f1988f = cVar6;
        c cVar7 = new c("DAYS", 6, TimeUnit.DAYS);
        f1989g = cVar7;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7};
        f1990h = cVarArr;
        i.l(cVarArr);
    }

    public c(String str, int i10, TimeUnit timeUnit) {
        this.f1991a = timeUnit;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f1990h.clone();
    }
}
