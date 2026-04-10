package J9;

import Eg.F;
import We.s;
import af.InterfaceC1188e;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import com.xiaomi.camera.cloudwatermark.entity.CloudWatermarkData;
import lf.p;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC1448e(c = "com.xiaomi.camera.cloudwatermark.WMDataSource$loadWatermark$2", f = "WMDataSource.kt", l = {30, 32}, m = "invokeSuspend")
public final class d extends AbstractC1452i implements p<F, InterfaceC1188e<? super CloudWatermarkData>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4048a;
    public final /* synthetic */ f b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar, InterfaceC1188e<? super d> interfaceC1188e) {
        super(2, interfaceC1188e);
        this.b = fVar;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        return new d(this.b, interfaceC1188e);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo1invoke(F f10, InterfaceC1188e<? super CloudWatermarkData> interfaceC1188e) {
        return ((d) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) {
        f fVar = this.b;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i10 = this.f4048a;
        try {
            if (i10 != 0) {
                if (i10 == 1) {
                    We.l.b(obj);
                    return (CloudWatermarkData) obj;
                }
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                We.l.b(obj);
                return (CloudWatermarkData) obj;
            }
            We.l.b(obj);
            if (((Boolean) fVar.f4050a.getValue()).booleanValue()) {
                this.f4048a = 1;
                obj = f.a(fVar, "watermark_config_for_dev", this);
                if (obj == enumC1371a) {
                    return enumC1371a;
                }
                return (CloudWatermarkData) obj;
            }
            this.f4048a = 2;
            obj = f.a(fVar, "watermark_config", this);
            if (obj == enumC1371a) {
                return enumC1371a;
            }
            return (CloudWatermarkData) obj;
        } catch (Exception unused) {
            return null;
        }
    }
}
