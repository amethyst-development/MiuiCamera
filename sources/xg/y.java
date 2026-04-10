package xg;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Lambda;
import sf.InterfaceC3332d;

/* JADX INFO: loaded from: classes6.dex */
public abstract class y<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap<String, Integer> f30200a = new ConcurrentHashMap<>();
    public final AtomicInteger b = new AtomicInteger(0);

    public static final class a extends Lambda implements lf.l<String, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ y<K, V> f30201a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(y<K, V> yVar) {
            super(1);
            this.f30201a = yVar;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final Integer invoke(String str) {
            String it = str;
            kotlin.jvm.internal.l.f(it, "it");
            return Integer.valueOf(this.f30201a.b.getAndIncrement());
        }
    }

    public abstract int a(ConcurrentHashMap concurrentHashMap, String str, a aVar);

    public final <T extends K> int b(InterfaceC3332d<T> kClass) {
        kotlin.jvm.internal.l.f(kClass, "kClass");
        ConcurrentHashMap<String, Integer> concurrentHashMap = this.f30200a;
        String qualifiedName = kClass.getQualifiedName();
        kotlin.jvm.internal.l.c(qualifiedName);
        return a(concurrentHashMap, qualifiedName, new a(this));
    }
}
