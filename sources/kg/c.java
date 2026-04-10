package kg;

import kg.d;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c {

    public static final class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f23344a = new a();
        public static final int b;

        static {
            d.a aVar = d.f23346c;
            aVar.getClass();
            int i10 = d.f23352k;
            aVar.getClass();
            int i11 = d.f23350i;
            aVar.getClass();
            b = (~(d.f23351j | i11)) & i10;
        }

        @Override // kg.c
        public final int a() {
            return b;
        }
    }

    public static final class b extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f23345a = new b();

        @Override // kg.c
        public final int a() {
            return 0;
        }
    }

    public abstract int a();

    public final String toString() {
        return getClass().getSimpleName();
    }
}
