package kotlin.jvm.internal;

import sf.InterfaceC3332d;
import sf.InterfaceC3334f;
import sf.InterfaceC3335g;
import sf.InterfaceC3337i;
import sf.InterfaceC3340l;
import sf.InterfaceC3341m;
import sf.InterfaceC3342n;

/* JADX INFO: loaded from: classes6.dex */
public class E {
    public InterfaceC3335g a(j jVar) {
        return jVar;
    }

    public InterfaceC3332d b(Class cls) {
        return new C2858f(cls);
    }

    public InterfaceC3334f c(Class cls, String str) {
        return new r(cls, str);
    }

    public InterfaceC3337i d(o oVar) {
        return oVar;
    }

    public InterfaceC3340l e(s sVar) {
        return sVar;
    }

    public InterfaceC3341m f(u uVar) {
        return uVar;
    }

    public InterfaceC3342n g(w wVar) {
        return wVar;
    }

    public String h(i iVar) {
        String string = iVar.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    public String i(Lambda lambda) {
        return h(lambda);
    }
}
