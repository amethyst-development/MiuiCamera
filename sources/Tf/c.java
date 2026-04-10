package Tf;

import Tf.a;
import java.util.HashMap;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends Lambda implements lf.l<r, a.C0104a<Object, Object>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a<Object, Object> f8641a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(a<Object, Object> aVar) {
        super(1);
        this.f8641a = aVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final a.C0104a<Object, Object> invoke(r rVar) {
        r kotlinClass = rVar;
        kotlin.jvm.internal.l.f(kotlinClass, "kotlinClass");
        a<Object, Object> aVar = this.f8641a;
        aVar.getClass();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        kotlinClass.c(new b(aVar, map, kotlinClass, map2));
        return new a.C0104a<>(map, map2, map3);
    }
}
