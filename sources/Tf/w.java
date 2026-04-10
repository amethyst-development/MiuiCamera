package Tf;

import A.C0542c0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class w extends Lambda implements lf.l<String, CharSequence> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f8677a = new w(1);

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final CharSequence invoke(String str) {
        String it = str;
        kotlin.jvm.internal.l.f(it, "it");
        return it.length() > 1 ? C0542c0.h(';', "L", it) : it;
    }
}
