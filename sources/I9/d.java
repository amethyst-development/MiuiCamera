package I9;

import Eg.F;
import We.k;
import We.l;
import We.s;
import af.C1193j;
import af.InterfaceC1188e;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import com.android.camera.log.Log;
import com.xiaomi.camera.cloudconfig.mivi.data.entity.MiviInfo4Entity;
import hf.C2712j;
import java.io.File;
import lf.p;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC1448e(c = "com.xiaomi.camera.cloudconfig.mivi.data.LocalMivi4InfoDataSource$loadLocalConfigInternal$1", f = "LocalMivi4InfoDataSource.kt", l = {46}, m = "invokeSuspend")
public final class d extends AbstractC1452i implements p<F, InterfaceC1188e<? super MiviInfo4Entity>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3736a;

    public d() {
        throw null;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        return new d(2, interfaceC1188e);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo1invoke(F f10, InterfaceC1188e<? super MiviInfo4Entity> interfaceC1188e) {
        return ((d) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) throws Throwable {
        MiviInfo4Entity miviInfo4EntityA;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i10 = this.f3736a;
        if (i10 == 0) {
            l.b(obj);
            this.f3736a = 1;
            C1193j c1193j = new C1193j(Ae.b.m(this));
            File file = new File("/odm/etc/camera/xiaomi/", "EcoInfo.json");
            if (file.exists()) {
                try {
                    miviInfo4EntityA = ((f) H9.b.f3326a.getValue()).fromJson(C2712j.M(file, Cg.a.b));
                } catch (Throwable th2) {
                    miviInfo4EntityA = l.a(th2);
                }
                Throwable thA = k.a(miviInfo4EntityA);
                if (thA != null) {
                    Log.e("LocalMivi4InfoDataSource", "get local mivi info failed\n", thA);
                    c1193j.resumeWith(null);
                }
                if (!(miviInfo4EntityA instanceof k.a)) {
                    c1193j.resumeWith((MiviInfo4Entity) miviInfo4EntityA);
                }
            } else {
                Log.e("LocalMivi4InfoDataSource", "local config file is not exists!!!", new Object[0]);
                c1193j.resumeWith(null);
            }
            obj = c1193j.a();
            EnumC1371a enumC1371a2 = EnumC1371a.f11494a;
            if (obj == enumC1371a) {
                return enumC1371a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l.b(obj);
        }
        return obj;
    }
}
