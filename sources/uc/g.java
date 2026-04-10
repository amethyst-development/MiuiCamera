package uc;

import kotlin.jvm.internal.Lambda;
import zc.C3777f;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends Lambda implements lf.l<Ac.a, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f28795a;
    public final /* synthetic */ String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(String str, String str2) {
        super(1);
        this.f28795a = str;
        this.b = str2;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final Boolean invoke(Ac.a aVar) {
        Ac.a view = aVar;
        kotlin.jvm.internal.l.f(view, "view");
        return Boolean.valueOf(((view instanceof C3777f) && view.getId().equals(this.f28795a)) || kotlin.jvm.internal.l.a(view.b(), this.b));
    }
}
