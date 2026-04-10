package com.xiaomi.camera.cta.requester;

import androidx.annotation.NonNull;
import bc.f;
import com.xiaomi.camera.basic.Global;
import j6.C2797b;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f18356a = new ConcurrentHashMap();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f18357a;
        public static final a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f18358c;
        public static final a d;
        public static final a e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ a[] f18359f;

        static {
            a aVar = new a("CN_QUIT", 0);
            f18357a = aVar;
            a aVar2 = new a("CN_QUIT_FROM_USER", 1);
            b = aVar2;
            a aVar3 = new a("AGREE", 2);
            f18358c = aVar3;
            a aVar4 = new a("ERROR", 3);
            d = aVar4;
            a aVar5 = new a("UNKNOWN", 4);
            e = aVar5;
            f18359f = new a[]{aVar, aVar2, aVar3, aVar4, aVar5};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f18359f.clone();
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final CopyOnWriteArraySet<Q9.b> f18360a = new CopyOnWriteArraySet<>();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.xiaomi.camera.cta.requester.c$c, reason: collision with other inner class name */
    public static final class EnumC0266c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final EnumC0266c f18361a;
        public static final EnumC0266c b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final EnumC0266c f18362c;
        public static final /* synthetic */ EnumC0266c[] d;

        static {
            EnumC0266c enumC0266c = new EnumC0266c("CN", 0);
            f18361a = enumC0266c;
            EnumC0266c enumC0266c2 = new EnumC0266c("KR", 1);
            b = enumC0266c2;
            EnumC0266c enumC0266c3 = new EnumC0266c("GLOBAL", 2);
            f18362c = enumC0266c3;
            d = new EnumC0266c[]{enumC0266c, enumC0266c2, enumC0266c3};
        }

        public EnumC0266c() {
            throw null;
        }

        public static EnumC0266c valueOf(String str) {
            return (EnumC0266c) Enum.valueOf(EnumC0266c.class, str);
        }

        public static EnumC0266c[] values() {
            return (EnumC0266c[]) d.clone();
        }
    }

    public static EnumC0266c a() {
        if (C2797b.f22987c0 == null) {
            C2797b.e(Global.getContext());
        }
        if (Ec.a.o() && "KR".equals(C2797b.f22987c0)) {
            if (C3594c.f29867m) {
                return EnumC0266c.b;
            }
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.w();
        }
        boolean z7 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.j0() ? EnumC0266c.f18361a : EnumC0266c.f18362c;
    }

    public static com.xiaomi.camera.cta.requester.b b() {
        EnumC0266c enumC0266cA = a();
        return new com.xiaomi.camera.cta.requester.b(EnumC0266c.f18361a == enumC0266cA ? new R9.a() : EnumC0266c.b == enumC0266cA ? new R9.c() : new f());
    }

    public static boolean c() {
        return b().g();
    }

    public static void d(@NonNull Q9.b bVar) {
        if (c()) {
            bVar.a();
        } else {
            b.f18360a.add(bVar);
        }
    }

    public static void e(Q9.b bVar) {
        b.f18360a.remove(bVar);
    }
}
