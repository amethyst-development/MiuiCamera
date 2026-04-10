package Pf;

import kotlin.jvm.internal.Lambda;
import lf.l;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends Lambda implements l<String, CharSequence> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f7947a = new g(1);

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final CharSequence invoke(String str) {
        String it = str;
        kotlin.jvm.internal.l.f(it, "it");
        return "(raw) ".concat(it);
    }
}
