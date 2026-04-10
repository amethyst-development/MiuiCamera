package Mg;

import Jg.i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f5575a;
    public static final d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f5576c;
    public static final d d;
    public static final /* synthetic */ d[] e;

    static {
        d dVar = new d("SUCCESSFUL", 0);
        f5575a = dVar;
        d dVar2 = new d("REREGISTER", 1);
        b = dVar2;
        d dVar3 = new d("CANCELLED", 2);
        f5576c = dVar3;
        d dVar4 = new d("ALREADY_SELECTED", 3);
        d = dVar4;
        d[] dVarArr = {dVar, dVar2, dVar3, dVar4};
        e = dVarArr;
        i.l(dVarArr);
    }

    public d() {
        throw null;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) e.clone();
    }
}
