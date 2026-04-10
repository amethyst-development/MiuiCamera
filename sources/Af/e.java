package Af;

import Bf.B;
import Bf.E;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends Lambda implements lf.l<B, yf.b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f936a = new e(1);

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final yf.b invoke(B b) {
        B module = b;
        kotlin.jvm.internal.l.f(module, "module");
        List<E> listH = module.x(f.f937f).H();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listH) {
            if (obj instanceof yf.b) {
                arrayList.add(obj);
            }
        }
        return (yf.b) Xe.u.U(arrayList);
    }
}
