package S0;

import A.N2;
import Eg.C0833f;
import Eg.F;
import Eg.X;
import We.s;
import af.InterfaceC1188e;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import com.android.camera.log.Log;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1448e(c = "com.android.camera.effect.filtercloud.FilterConfigManager$judgeDownloadStatus$1", f = "FilterConfigManager.kt", l = {289}, m = "invokeSuspend")
public final class o extends AbstractC1452i implements lf.p<F, InterfaceC1188e<? super s>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8360a;
    public final /* synthetic */ HashMap b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(HashMap map, InterfaceC1188e interfaceC1188e) {
        super(2, interfaceC1188e);
        this.b = map;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        return new o(this.b, interfaceC1188e);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo1invoke(F f10, InterfaceC1188e<? super s> interfaceC1188e) {
        return ((o) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) {
        Object obj2 = EnumC1371a.f11494a;
        int i10 = this.f8360a;
        try {
            if (i10 == 0) {
                We.l.b(obj);
                We.n nVar = r.f8364a;
                HashMap map = this.b;
                this.f8360a = 1;
                Lg.c cVar = X.f2441a;
                Object objE = C0833f.e(new l(map, null), Lg.b.f5006a, this);
                if (objE != obj2) {
                    objE = s.f9920a;
                }
                if (objE == obj2) {
                    return obj2;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                We.l.b(obj);
            }
        } catch (SQLiteCantOpenDatabaseException e) {
            Log.e("FilterConfigManager", N2.g("initDownloadStatus fail, e = ", e.getMessage()), new Object[0]);
        }
        return s.f9920a;
    }
}
