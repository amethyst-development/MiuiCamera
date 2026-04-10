package m7;

import androidx.annotation.Nullable;
import f.f;
import g.C2615a;
import g.C2616b;
import m7.C2965e;

/* JADX INFO: renamed from: m7.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2963c<T> implements Comparable<AbstractC2963c<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f24108a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final C2965e.a f24109c;
    public Integer d;
    public C2964d e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C2615a f24110f;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: m7.c$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f24111a;
        public static final /* synthetic */ a[] b;

        /* JADX INFO: Fake field, exist only in values array */
        a EF0;

        static {
            a aVar = new a("LOW", 0);
            a aVar2 = new a("NORMAL", 1);
            f24111a = aVar2;
            b = new a[]{aVar, aVar2, new a("HIGH", 2), new a("IMMEDIATE", 3)};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) b.clone();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AbstractC2963c(@Nullable f fVar) {
        this.b = new Object();
        this.f24108a = null;
        this.f24109c = fVar;
        this.f24110f = new C2615a();
    }

    public abstract C2965e<T> a(C2616b c2616b);

    public abstract void b(T t10);

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        AbstractC2963c abstractC2963c = (AbstractC2963c) obj;
        abstractC2963c.getClass();
        return this.d.intValue() - abstractC2963c.d.intValue();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        synchronized (this.b) {
        }
        sb2.append("[ ] ");
        sb2.append(a.f24111a);
        sb2.append(" ");
        sb2.append(this.d);
        return sb2.toString();
    }

    public AbstractC2963c(byte[] bArr, @Nullable f.e eVar) {
        this.b = new Object();
        this.f24108a = bArr;
        this.f24109c = eVar;
        this.f24110f = new C2615a();
    }
}
