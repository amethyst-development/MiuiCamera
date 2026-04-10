package g9;

import g9.i;

/* JADX INFO: loaded from: classes4.dex */
public abstract class i<T extends i<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22228a;
    public final String b;

    public i(String str, String str2) {
        this.f22228a = str;
        this.b = str2;
    }

    public final String a() {
        return this.f22228a + "." + this.b;
    }

    public final String toString() {
        return getClass().getName() + "(" + this.f22228a + ", " + this.b + ")";
    }
}
