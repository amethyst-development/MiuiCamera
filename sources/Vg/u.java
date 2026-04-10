package Vg;

import df.C2244b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class u {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u f9452c;
    public static final u d;
    public static final u e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final u f9453f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ u[] f9454g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ C2244b f9455h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char f9456a;
    public final char b;

    static {
        u uVar = new u("OBJ", 0, '{', '}');
        f9452c = uVar;
        u uVar2 = new u("LIST", 1, '[', ']');
        d = uVar2;
        u uVar3 = new u("MAP", 2, '{', '}');
        e = uVar3;
        u uVar4 = new u("POLY_OBJ", 3, '[', ']');
        f9453f = uVar4;
        u[] uVarArr = {uVar, uVar2, uVar3, uVar4};
        f9454g = uVarArr;
        f9455h = Jg.i.l(uVarArr);
    }

    public u(String str, int i10, char c6, char c10) {
        this.f9456a = c6;
        this.b = c10;
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) f9454g.clone();
    }
}
