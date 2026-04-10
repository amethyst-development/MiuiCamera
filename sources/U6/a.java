package U6;

import J6.i;
import U6.c;
import java.io.Closeable;
import java.io.Serializable;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends c {

    /* JADX INFO: renamed from: U6.a$a, reason: collision with other inner class name */
    public static final class C0109a {
        public static final C0109a b = new C0109a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashSet f8773a;

        public C0109a() {
            HashSet hashSet = new HashSet();
            this.f8773a = hashSet;
            hashSet.add(Object.class.getName());
            hashSet.add(Closeable.class.getName());
            hashSet.add(Serializable.class.getName());
            hashSet.add(AutoCloseable.class.getName());
            hashSet.add(Cloneable.class.getName());
            hashSet.add("java.util.logging.Handler");
            hashSet.add("javax.naming.Referenceable");
            hashSet.add("javax.sql.DataSource");
        }
    }

    @Override // U6.c
    public final c.b a(i iVar) {
        return C0109a.b.f8773a.contains(iVar.f3983a.getName()) ? c.b.b : c.b.f8777c;
    }

    @Override // U6.c
    public final c.b b() {
        return c.b.f8777c;
    }
}
