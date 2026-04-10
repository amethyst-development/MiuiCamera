package Hf;

import ag.C1199f;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends Lambda implements lf.l<Class<?>, C1199f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f3556a = new o(1);

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final C1199f invoke(Class<?> cls) {
        String simpleName = cls.getSimpleName();
        if (!C1199f.h(simpleName)) {
            simpleName = null;
        }
        if (simpleName != null) {
            return C1199f.f(simpleName);
        }
        return null;
    }
}
