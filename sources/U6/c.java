package U6;

import J6.i;
import J6.k;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c implements Serializable {

    public static abstract class a extends c {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f8776a;
        public static final b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f8777c;
        public static final /* synthetic */ b[] d;

        static {
            b bVar = new b("ALLOWED", 0);
            f8776a = bVar;
            b bVar2 = new b("DENIED", 1);
            b = bVar2;
            b bVar3 = new b("INDETERMINATE", 2);
            f8777c = bVar3;
            d = new b[]{bVar, bVar2, bVar3};
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) d.clone();
        }
    }

    public abstract b a(i iVar);

    public abstract b b() throws k;
}
