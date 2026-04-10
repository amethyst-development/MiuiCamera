package hf;

import We.s;
import java.io.File;
import java.io.IOException;
import lf.p;

/* JADX INFO: renamed from: hf.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class C2710h implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f22499a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [Xb.t.a(java.io.File, java.io.File, boolean):void] */
    public /* synthetic */ C2710h(p pVar) {
        this.f22499a = pVar;
    }

    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo1invoke(Object obj, Object obj2) throws C2716n {
        File f10 = (File) obj;
        IOException e = (IOException) obj2;
        kotlin.jvm.internal.l.f(f10, "f");
        kotlin.jvm.internal.l.f(e, "e");
        if (this.f22499a.mo1invoke(f10, e) != EnumC2715m.f22504a) {
            return s.f9920a;
        }
        throw new C2716n(f10, null, null);
    }
}
