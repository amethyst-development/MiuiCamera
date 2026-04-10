package Bf;

import java.util.Collection;

/* JADX INFO: renamed from: Bf.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC0749b extends InterfaceC0748a, InterfaceC0772z {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Bf.b$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f1208a;
        public static final a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f1209c;
        public static final a d;
        public static final /* synthetic */ a[] e;

        static {
            a aVar = new a("DECLARATION", 0);
            f1208a = aVar;
            a aVar2 = new a("FAKE_OVERRIDE", 1);
            b = aVar2;
            a aVar3 = new a("DELEGATION", 2);
            f1209c = aVar3;
            a aVar4 = new a("SYNTHESIZED", 3);
            d = aVar4;
            e = new a[]{aVar, aVar2, aVar3, aVar4};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) e.clone();
        }
    }

    InterfaceC0749b I(InterfaceC0752e interfaceC0752e, A a10, AbstractC0763p abstractC0763p);

    void N(Collection<? extends InterfaceC0749b> collection);

    @Override // Bf.InterfaceC0748a, Bf.InterfaceC0758k
    InterfaceC0749b a();

    a getKind();

    @Override // Bf.InterfaceC0748a
    Collection<? extends InterfaceC0749b> k();
}
