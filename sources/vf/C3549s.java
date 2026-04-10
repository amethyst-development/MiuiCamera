package vf;

import Bf.C0764q;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: vf.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3549s extends Lambda implements lf.p<Bf.r, Bf.r, Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3549s f29580a = new C3549s(2);

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Integer mo1invoke(Bf.r rVar, Bf.r rVar2) {
        Integer numB = C0764q.b(rVar, rVar2);
        return Integer.valueOf(numB == null ? 0 : numB.intValue());
    }
}
