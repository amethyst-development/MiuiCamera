package J9;

import Eg.C0833f;
import Eg.F;
import Eg.X;
import We.s;
import af.InterfaceC1188e;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import com.xiaomi.camera.basic.Global;
import java.util.List;
import lf.p;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC1448e(c = "com.xiaomi.camera.cloudwatermark.WatermarkRepository$loadWatermarkData$1", f = "WatermarkRepository.kt", l = {58}, m = "invokeSuspend")
public final class m extends AbstractC1452i implements p<F, InterfaceC1188e<? super s>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4059a;
    public final /* synthetic */ n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f4060c;

    @InterfaceC1448e(c = "com.xiaomi.camera.cloudwatermark.WatermarkRepository$loadWatermarkData$1$1", f = "WatermarkRepository.kt", l = {62}, m = "invokeSuspend")
    public static final class a extends AbstractC1452i implements p<F, InterfaceC1188e<? super s>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4061a;
        public final /* synthetic */ n b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f4062c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(n nVar, float f10, InterfaceC1188e<? super a> interfaceC1188e) {
            super(2, interfaceC1188e);
            this.b = nVar;
            this.f4062c = f10;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            return new a(this.b, this.f4062c, interfaceC1188e);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke */
        public final Object mo1invoke(F f10, InterfaceC1188e<? super s> interfaceC1188e) {
            return ((a) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
        @Override // cf.AbstractC1444a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            List<K9.a> list;
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            int i10 = this.f4061a;
            n nVar = this.b;
            if (i10 == 0) {
                We.l.b(obj);
                Object systemService = Global.getApplication().getSystemService(ConnectivityManager.class);
                kotlin.jvm.internal.l.e(systemService, "getSystemService(...)");
                ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                if (!(networkCapabilities != null ? networkCapabilities.hasCapability(12) : false)) {
                    list = null;
                    if (list != null) {
                        nVar.b.postValue(list);
                    }
                    return s.f9920a;
                }
                this.f4061a = 1;
                obj = n.a(nVar, this.f4062c, this);
                if (obj == enumC1371a) {
                    return enumC1371a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                We.l.b(obj);
            }
            list = (List) obj;
            if (list != null) {
            }
            return s.f9920a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar, float f10, InterfaceC1188e<? super m> interfaceC1188e) {
        super(2, interfaceC1188e);
        this.b = nVar;
        this.f4060c = f10;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        return new m(this.b, this.f4060c, interfaceC1188e);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo1invoke(F f10, InterfaceC1188e<? super s> interfaceC1188e) {
        return ((m) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) {
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i10 = this.f4059a;
        if (i10 == 0) {
            We.l.b(obj);
            Lg.c cVar = X.f2441a;
            Lg.b bVar = Lg.b.f5006a;
            a aVar = new a(this.b, this.f4060c, null);
            this.f4059a = 1;
            if (C0833f.e(aVar, bVar, this) == enumC1371a) {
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
