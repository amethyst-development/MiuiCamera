package sf;

import vf.C3521M;

/* JADX INFO: renamed from: sf.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC3338j extends InterfaceC3330b {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: sf.j$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f28338a;
        public static final a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f28339c;
        public static final /* synthetic */ a[] d;

        static {
            a aVar = new a("INSTANCE", 0);
            f28338a = aVar;
            a aVar2 = new a("EXTENSION_RECEIVER", 1);
            b = aVar2;
            a aVar3 = new a("VALUE", 2);
            f28339c = aVar3;
            a[] aVarArr = {aVar, aVar2, aVar3};
            d = aVarArr;
            Jg.i.l(aVarArr);
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) d.clone();
        }
    }

    boolean a();

    boolean b();

    int getIndex();

    a getKind();

    String getName();

    C3521M getType();
}
