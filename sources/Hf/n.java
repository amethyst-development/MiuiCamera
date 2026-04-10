package Hf;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends Lambda implements lf.l<Class<?>, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f3555a = new n(1);

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final Boolean invoke(Class<?> cls) {
        return Boolean.valueOf(cls.getSimpleName().length() == 0);
    }
}
