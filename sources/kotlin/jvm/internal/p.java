package kotlin.jvm.internal;

import sf.InterfaceC3332d;
import sf.InterfaceC3334f;

/* JADX INFO: loaded from: classes6.dex */
public class p extends o {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public p(InterfaceC3334f interfaceC3334f, String str, String str2) {
        super(AbstractC2856d.NO_RECEIVER, ((InterfaceC2857e) interfaceC3334f).e(), str, str2, !(interfaceC3334f instanceof InterfaceC3332d) ? 1 : 0);
    }

    public Object get(Object obj) {
        return getGetter().call(obj);
    }

    public void set(Object obj, Object obj2) {
        getSetter().call(obj, obj2);
    }

    public p(Class cls, String str, String str2, int i10) {
        super(AbstractC2856d.NO_RECEIVER, cls, str, str2, i10);
    }

    public p(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }
}
