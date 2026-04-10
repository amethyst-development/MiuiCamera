package t;

import androidx.annotation.Nullable;
import m.C2938j;
import o.InterfaceC3066b;
import y.C3648c;

/* JADX INFO: loaded from: classes.dex */
public final class h implements InterfaceC3359b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f28403a;
    public final boolean b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f28404a;
        public static final a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f28405c;
        public static final a d;
        public static final a e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ a[] f28406f;

        static {
            a aVar = new a("MERGE", 0);
            f28404a = aVar;
            a aVar2 = new a(com.android.camera.data.data.c.VALUE_SELECT_ADD, 1);
            b = aVar2;
            a aVar3 = new a("SUBTRACT", 2);
            f28405c = aVar3;
            a aVar4 = new a("INTERSECT", 3);
            d = aVar4;
            a aVar5 = new a("EXCLUDE_INTERSECTIONS", 4);
            e = aVar5;
            f28406f = new a[]{aVar, aVar2, aVar3, aVar4, aVar5};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f28406f.clone();
        }
    }

    public h(String str, a aVar, boolean z4) {
        this.f28403a = aVar;
        this.b = z4;
    }

    @Override // t.InterfaceC3359b
    @Nullable
    public final InterfaceC3066b a(C2938j c2938j, u.b bVar) {
        if (c2938j.f23936m) {
            return new o.k(this);
        }
        C3648c.b("Animation contains merge paths but they are disabled.");
        return null;
    }

    public final String toString() {
        return "MergePaths{mode=" + this.f28403a + '}';
    }
}
