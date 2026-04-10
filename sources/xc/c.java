package xc;

import java.util.Set;
import kotlin.jvm.internal.Lambda;
import lf.l;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends Lambda implements l<String, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Set<String> f30049a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Set<String> set) {
        super(1);
        this.f30049a = set;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final Boolean invoke(String str) {
        return Boolean.valueOf(this.f30049a.contains(str));
    }
}
