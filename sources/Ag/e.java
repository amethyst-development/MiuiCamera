package Ag;

import We.s;
import kotlin.jvm.internal.Lambda;
import lf.l;
import lf.p;
import lf.q;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f974a;
    public static final C0004e b;

    public static final class a extends Lambda implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f975a = 0;

        static {
            new a(1);
        }

        @Override // lf.l
        public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return null;
        }
    }

    public static final class b extends Lambda implements l<Object, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f976a = new b(1);

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final /* bridge */ /* synthetic */ Boolean invoke(Object obj) {
            return Boolean.TRUE;
        }
    }

    public static final class c extends Lambda implements l<Object, s> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f977a = 0;

        static {
            new c(1);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final /* bridge */ /* synthetic */ s invoke(Object obj) {
            return s.f9920a;
        }
    }

    public static final class d extends Lambda implements p<Object, Object, s> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f978a = 0;

        static {
            new d(2);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke */
        public final /* bridge */ /* synthetic */ s mo1invoke(Object obj, Object obj2) {
            return s.f9920a;
        }
    }

    /* JADX INFO: renamed from: Ag.e$e, reason: collision with other inner class name */
    public static final class C0004e extends Lambda implements q<Object, Object, Object, s> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0004e f979a = new C0004e(3);

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.q
        public final /* bridge */ /* synthetic */ s invoke(Object obj, Object obj2, Object obj3) {
            return s.f9920a;
        }
    }

    public static final class f extends Lambda implements l<Object, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f980a = 0;

        static {
            new f(1);
        }

        @Override // lf.l
        public final Object invoke(Object obj) {
            return obj;
        }
    }

    static {
        int i10 = f.f980a;
        f974a = b.f976a;
        int i11 = a.f975a;
        int i12 = c.f977a;
        int i13 = d.f978a;
        b = C0004e.f979a;
    }
}
