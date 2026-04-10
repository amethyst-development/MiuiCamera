package R;

import Hg.InterfaceC0883f;
import We.s;
import af.InterfaceC1188e;
import android.app.Application;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import l4.C;
import lf.p;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1448e(c = "com.android.camera.base.activity.BaseActivityViewModel$checkStorageState$2", f = "BaseActivityViewModel.kt", l = {77}, m = "invokeSuspend")
public final class i extends AbstractC1452i implements p<InterfaceC0883f<? super String>, InterfaceC1188e<? super s>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8115a;
    public /* synthetic */ Object b;

    public i() {
        throw null;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        i iVar = new i(2, interfaceC1188e);
        iVar.b = obj;
        return iVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo1invoke(InterfaceC0883f<? super String> interfaceC0883f, InterfaceC1188e<? super s> interfaceC1188e) {
        return ((i) create(interfaceC0883f, interfaceC1188e)).invokeSuspend(s.f9920a);
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) {
        l4.m mVar;
        boolean z4;
        InterfaceC0883f interfaceC0883f = (InterfaceC0883f) this.b;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i10 = this.f8115a;
        if (i10 == 0) {
            We.l.b(obj);
            Application application = Global.getApplication();
            boolean z7 = false;
            if (C.l()) {
                String str = C.d;
                String str2 = C.b;
                if (str.equals(str2)) {
                    str2 = C.f23450a;
                }
                String str3 = C.e;
                if (C.r(application, str.concat("/DCIM/Camera"))) {
                    if (!C.r(application, str2 + "/DCIM/Camera")) {
                        C.e = str2;
                    }
                } else {
                    C.e = str;
                }
                if (C.e.equals(str3)) {
                    z4 = false;
                } else {
                    C.A();
                    z4 = true;
                }
                Log.d("Storage", "Storage path is switched path = " + C.f23452f + ", FIRST_CONSIDER_STORAGE_PATH = " + C.d + ", SECONDARY_STORAGE_PATH = " + C.b, new Object[0]);
                z7 = z4;
            }
            if (z7 && (mVar = l4.j.j().f23567c) != null) {
                mVar.a();
            }
            long jF = C.f(Global.getApplication(), C.f23452f);
            boolean z10 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.m()) {
                jF = C.f(Global.getApplication(), C.f23453g);
            }
            int i11 = jF == -1 ? t9.c.no_storage : jF == -2 ? t9.c.preparing_sd : jF == -3 ? t9.c.access_sd_fail : jF < 209715200 ? C.f23450a.equals(C.d) ? t9.c.spaceIsLow_content_primary_storage_priority : t9.c.spaceIsLow_content_external_storage_priority : -1;
            String string = i11 != -1 ? Global.getApplication().getString(i11) : "";
            kotlin.jvm.internal.l.c(string);
            this.b = null;
            this.f8115a = 1;
            if (interfaceC0883f.emit(string, this) == enumC1371a) {
                return enumC1371a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            We.l.b(obj);
        }
        return s.f9920a;
    }
}
