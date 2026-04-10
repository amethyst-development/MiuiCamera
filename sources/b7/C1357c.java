package b7;

import java.lang.reflect.Array;

/* JADX INFO: renamed from: b7.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1357c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Class f11424a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11425c;

    public C1357c(Class cls, int i10, Object obj) {
        this.f11424a = cls;
        this.b = i10;
        this.f11425c = obj;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!i.s(this.f11424a, obj)) {
            return false;
        }
        int length = Array.getLength(obj);
        int i10 = this.b;
        if (length != i10) {
            return false;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj2 = Array.get(this.f11425c, i11);
            Object obj3 = Array.get(obj, i11);
            if (obj2 != obj3 && obj2 != null && !obj2.equals(obj3)) {
                return false;
            }
        }
        return true;
    }
}
