package B9;

import Eg.C0833f;
import Eg.F;
import Eg.J;
import We.k;
import We.l;
import We.n;
import We.s;
import af.C1192i;
import af.InterfaceC1188e;
import android.app.Application;
import android.content.Context;
import androidx.startup.AppInitializer;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import com.android.camera.log.Log;
import com.xiaomi.camera.data.repos.DataRepoInitializer;
import hf.C2712j;
import java.io.File;
import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;
import lf.p;
import z9.C3766a;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f1083a = Ag.a.w(new B9.a(0));
    public final n b = Ag.a.w(new b(0));

    @InterfaceC1448e(c = "com.xiaomi.camera.cloudconfig.dynamic.CameraDynamicRepository$getDynamicInfo$1$1", f = "CameraDynamicRepository.kt", l = {32}, m = "invokeSuspend")
    public static final class a extends AbstractC1452i implements p<F, InterfaceC1188e<? super String>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1084a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Context f1085c;

        /* JADX INFO: renamed from: B9.c$a$a, reason: collision with other inner class name */
        @InterfaceC1448e(c = "com.xiaomi.camera.cloudconfig.dynamic.CameraDynamicRepository$getDynamicInfo$1$1$1", f = "CameraDynamicRepository.kt", l = {}, m = "invokeSuspend")
        public static final class C0010a extends AbstractC1452i implements p<F, InterfaceC1188e<? super String>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ c f1086a;
            public final /* synthetic */ Context b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0010a(c cVar, Context context, InterfaceC1188e<? super C0010a> interfaceC1188e) {
                super(2, interfaceC1188e);
                this.f1086a = cVar;
                this.b = context;
            }

            @Override // cf.AbstractC1444a
            public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
                return new C0010a(this.f1086a, this.b, interfaceC1188e);
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // lf.p
            /* JADX INFO: renamed from: invoke */
            public final Object mo1invoke(F f10, InterfaceC1188e<? super String> interfaceC1188e) {
                return ((C0010a) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
            }

            @Override // cf.AbstractC1444a
            public final Object invokeSuspend(Object obj) {
                Object objA;
                EnumC1371a enumC1371a = EnumC1371a.f11494a;
                l.b(obj);
                C9.b bVar = (C9.b) this.f1086a.f1083a.getValue();
                Context context = this.b;
                bVar.getClass();
                kotlin.jvm.internal.l.f(context, "context");
                Context applicationContext = context.getApplicationContext();
                kotlin.jvm.internal.l.e(applicationContext, "getApplicationContext(...)");
                bVar.f1703a = applicationContext;
                Context applicationContext2 = context.getApplicationContext();
                kotlin.jvm.internal.l.d(applicationContext2, "null cannot be cast to non-null type android.app.Application");
                ConcurrentHashMap concurrentHashMap = com.xiaomi.camera.cta.requester.c.f18356a;
                AppInitializer.getInstance((Application) applicationContext2).initializeComponent(DataRepoInitializer.class);
                com.xiaomi.camera.cta.requester.c.d(bVar.b);
                ((C9.b) this.f1086a.f1083a.getValue()).getClass();
                C3766a.f30664a.getClass();
                if (!((Boolean) C3766a.e.getValue()).booleanValue()) {
                    return null;
                }
                try {
                    objA = (String) D7.b.d("camera_dynamic", "dynamic_config", false);
                } catch (Throwable th2) {
                    objA = l.a(th2);
                }
                Throwable thA = k.a(objA);
                if (thA != null) {
                    C3766a.f30664a.getClass();
                    if (!C3766a.b()) {
                        thA = null;
                    }
                    Log.e("CloudDynamicInfoDataSource", "get dynamic info failed\n", thA);
                }
                return (String) (objA instanceof k.a ? null : objA);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, InterfaceC1188e<? super a> interfaceC1188e) {
            super(2, interfaceC1188e);
            this.f1085c = context;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            return c.this.new a(this.f1085c, interfaceC1188e);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke */
        public final Object mo1invoke(F f10, InterfaceC1188e<? super String> interfaceC1188e) {
            return ((a) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) throws Throwable {
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            int i10 = this.f1084a;
            if (i10 == 0) {
                l.b(obj);
                C0010a c0010a = new C0010a(c.this, this.f1085c, null);
                this.f1084a = 1;
                obj = J.j(350L, c0010a, this);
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

    public final String a(Context context) {
        Object objA;
        Object objA2;
        String str;
        kotlin.jvm.internal.l.f(context, "context");
        String str2 = null;
        try {
            objA = (String) C0833f.c(C1192i.f10857a, new a(context, null));
        } catch (Throwable th2) {
            objA = l.a(th2);
        }
        Throwable thA = k.a(objA);
        if (thA != null) {
            C3766a.f30664a.getClass();
            if (!C3766a.b()) {
                thA = null;
            }
            Log.w("CameraDynamicRepository", "get cloud config failed\n", thA);
        }
        if (objA instanceof k.a) {
            objA = null;
        }
        String str3 = (String) objA;
        if (str3 != null) {
            return str3;
        }
        C9.c cVar = (C9.c) this.b.getValue();
        cVar.getClass();
        File file = new File("/odm/etc/camera/xiaomi/", "EcoInfoDynamic.json");
        if (file.exists()) {
            try {
                synchronized (cVar.f1705a) {
                    String str4 = cVar.b;
                    str = str4;
                    if (str4 == null) {
                        Charset charsetDefaultCharset = Charset.defaultCharset();
                        kotlin.jvm.internal.l.e(charsetDefaultCharset, "defaultCharset(...)");
                        String strM = C2712j.M(file, charsetDefaultCharset);
                        cVar.b = strM;
                        str = strM;
                    }
                }
                objA2 = str;
            } catch (Throwable th3) {
                objA2 = l.a(th3);
            }
            Throwable thA2 = k.a(objA2);
            if (thA2 != null) {
                Log.e("CloudDynamicInfoDataSource", "get local dynamic failed\n", thA2);
            }
            str2 = (String) (objA2 instanceof k.a ? null : objA2);
        } else {
            Log.w("CloudDynamicInfoDataSource", "Local configuration does not exist.", new Object[0]);
        }
        return str2;
    }
}
