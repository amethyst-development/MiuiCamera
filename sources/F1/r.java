package F1;

import Eg.Q;
import Eg.p0;
import af.InterfaceC1188e;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import com.android.camera.features.mode.polaroid.ImagePrinterManger;
import com.xiaomi.camera.image_printer.hannto.bean.JobInfoBean;
import com.xiaomi.camera.image_printer.hannto.bean.StatusBean;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1448e(c = "com.android.camera.features.mode.polaroid.ImagePrinterManger$startLoopStatus$1", f = "ImagePrinterManger.kt", l = {327, 333, 345, 662, 350, 354}, m = "invokeSuspend")
public final class r extends AbstractC1452i implements lf.p<Eg.F, InterfaceC1188e<? super We.s>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f2625a;
    public Ia.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2626c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2627f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2628g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f2629h;

    public r() {
        throw null;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<We.s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        r rVar = new r(2, interfaceC1188e);
        rVar.f2629h = obj;
        return rVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo1invoke(Eg.F f10, InterfaceC1188e<? super We.s> interfaceC1188e) {
        return ((r) create(f10, interfaceC1188e)).invokeSuspend(We.s.f9920a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d1 A[Catch: all -> 0x0056, TryCatch #1 {all -> 0x0056, blocks: (B:38:0x009b, B:42:0x00b2, B:44:0x00d1, B:45:0x00d8, B:19:0x0052), top: B:83:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0116 A[Catch: all -> 0x0020, TRY_ENTER, TryCatch #0 {all -> 0x0020, blocks: (B:7:0x001b, B:67:0x0164, B:69:0x016e, B:70:0x0176, B:59:0x0116, B:63:0x0132), top: B:81:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0160 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x016e A[Catch: all -> 0x0020, TryCatch #0 {all -> 0x0020, blocks: (B:7:0x001b, B:67:0x0164, B:69:0x016e, B:70:0x0176, B:59:0x0116, B:63:0x0132), top: B:81:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0188 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x0114 -> B:76:0x017f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x0161 -> B:67:0x0164). Please report as a decompilation issue!!! */
    @Override // cf.AbstractC1444a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Ia.a aVar;
        Ng.a aVar2;
        int i10;
        int i11;
        int i12;
        Ia.a aVar3;
        int i13;
        Object objE;
        boolean z4;
        Ia.b bVar;
        Ng.d dVar;
        StatusBean.Result result;
        A aE;
        p0 p0Var;
        Eg.F f10 = (Eg.F) this.f2629h;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        try {
        } catch (Throwable th2) {
            We.l.a(th2);
        }
        switch (this.f2628g) {
            case 0:
            case 1:
                We.l.b(obj);
                do {
                    p0Var = (p0) f10.getCoroutineContext().get(p0.a.f2475a);
                    if (!(p0Var == null ? p0Var.isActive() : true)) {
                        ImagePrinterManger.f13154a.getClass();
                        if (ImagePrinterManger.e().d.f2644h == 0) {
                            this.f2629h = f10;
                            this.f2625a = null;
                            this.b = null;
                            this.f2628g = 1;
                        } else {
                            if (!ImagePrinterManger.b) {
                                Ia.b bVar2 = ImagePrinterManger.d;
                                if (bVar2 != null) {
                                    this.f2629h = null;
                                    this.f2625a = bVar2;
                                    this.b = null;
                                    this.f2626c = 0;
                                    this.f2628g = 2;
                                    Object objG = bVar2.f3739a.g(this);
                                    if (objG == enumC1371a) {
                                        return enumC1371a;
                                    }
                                    obj = objG;
                                    aVar = bVar2;
                                    result = ((StatusBean) obj).getResult();
                                    ImagePrinterManger.f13154a.getClass();
                                    aE = ImagePrinterManger.e();
                                    if (kotlin.jvm.internal.l.a(A.b(aE, result, false, null, 10).f2598a, Boolean.FALSE)) {
                                        aVar.f(aE.d.f2644h);
                                    }
                                    aE.e();
                                    We.s sVar = We.s.f9920a;
                                    break;
                                }
                                ImagePrinterManger.f13154a.getClass();
                                ImagePrinterManger.f("job abnormal, stop loop");
                                return We.s.f9920a;
                            }
                            this.f2629h = f10;
                            this.f2625a = null;
                            this.b = null;
                            this.f2628g = 3;
                            if (Q.b(500L, this) == enumC1371a) {
                                return enumC1371a;
                            }
                            dVar = ImagePrinterManger.f13165o;
                            this.f2629h = f10;
                            this.f2625a = dVar;
                            this.f2626c = 0;
                            this.f2628g = 4;
                            if (dVar.b(this) != enumC1371a) {
                                return enumC1371a;
                            }
                            aVar2 = dVar;
                            i10 = 0;
                            try {
                                bVar = ImagePrinterManger.d;
                                if (bVar != null) {
                                    this.f2629h = f10;
                                    this.f2625a = aVar2;
                                    this.b = bVar;
                                    this.f2626c = i10;
                                    this.d = 0;
                                    this.e = 0;
                                    this.f2628g = 5;
                                    obj = bVar.f3739a.g(this);
                                    if (obj == enumC1371a) {
                                        return enumC1371a;
                                    }
                                    i11 = 0;
                                    aVar3 = bVar;
                                    i13 = i10;
                                    i12 = 0;
                                    StatusBean.Result result2 = ((StatusBean) obj).getResult();
                                    ImagePrinterManger imagePrinterManger = ImagePrinterManger.f13154a;
                                    kotlin.jvm.internal.l.c(result2);
                                    boolean zB = ImagePrinterManger.b(imagePrinterManger, result2);
                                    int i14 = ImagePrinterManger.e().d.f2644h;
                                    this.f2629h = f10;
                                    this.f2625a = aVar2;
                                    this.b = null;
                                    this.f2626c = i13;
                                    this.d = i12;
                                    this.e = i11;
                                    this.f2627f = zB;
                                    this.f2628g = 6;
                                    objE = aVar3.e(i14, this);
                                    if (objE != enumC1371a) {
                                        return enumC1371a;
                                    }
                                    z4 = zB;
                                    obj = objE;
                                    if (ImagePrinterManger.a(ImagePrinterManger.f13154a, (JobInfoBean) obj, z4)) {
                                        ImagePrinterManger.e().d.f2644h = 0;
                                    }
                                    We.s sVar2 = We.s.f9920a;
                                }
                                p0Var = (p0) f10.getCoroutineContext().get(p0.a.f2475a);
                                if (!(p0Var == null ? p0Var.isActive() : true)) {
                                    return We.s.f9920a;
                                }
                            } finally {
                                aVar2.c(null);
                            }
                        }
                    }
                } while (Q.b(500L, this) != enumC1371a);
                return enumC1371a;
            case 2:
                aVar = (Ia.a) this.f2625a;
                We.l.b(obj);
                result = ((StatusBean) obj).getResult();
                ImagePrinterManger.f13154a.getClass();
                aE = ImagePrinterManger.e();
                if (kotlin.jvm.internal.l.a(A.b(aE, result, false, null, 10).f2598a, Boolean.FALSE)) {
                }
                aE.e();
                We.s sVar3 = We.s.f9920a;
                ImagePrinterManger.f13154a.getClass();
                ImagePrinterManger.f("job abnormal, stop loop");
                return We.s.f9920a;
            case 3:
                We.l.b(obj);
                dVar = ImagePrinterManger.f13165o;
                this.f2629h = f10;
                this.f2625a = dVar;
                this.f2626c = 0;
                this.f2628g = 4;
                if (dVar.b(this) != enumC1371a) {
                }
                break;
            case 4:
                int i15 = this.f2626c;
                aVar2 = (Ng.a) this.f2625a;
                We.l.b(obj);
                i10 = i15;
                bVar = ImagePrinterManger.d;
                if (bVar != null) {
                }
                do {
                    p0Var = (p0) f10.getCoroutineContext().get(p0.a.f2475a);
                    if (!(p0Var == null ? p0Var.isActive() : true)) {
                    }
                } while (Q.b(500L, this) != enumC1371a);
                return enumC1371a;
            case 5:
                i11 = this.e;
                int i16 = this.d;
                int i17 = this.f2626c;
                Ia.a aVar4 = this.b;
                Ng.a aVar5 = (Ng.a) this.f2625a;
                try {
                    We.l.b(obj);
                    i12 = i16;
                    aVar2 = aVar5;
                    aVar3 = aVar4;
                    i13 = i17;
                } catch (Throwable th3) {
                    th = th3;
                    aVar2 = aVar5;
                    We.l.a(th);
                    do {
                        p0Var = (p0) f10.getCoroutineContext().get(p0.a.f2475a);
                        if (!(p0Var == null ? p0Var.isActive() : true)) {
                        }
                    } while (Q.b(500L, this) != enumC1371a);
                    return enumC1371a;
                }
                StatusBean.Result result22 = ((StatusBean) obj).getResult();
                ImagePrinterManger imagePrinterManger2 = ImagePrinterManger.f13154a;
                kotlin.jvm.internal.l.c(result22);
                boolean zB2 = ImagePrinterManger.b(imagePrinterManger2, result22);
                int i142 = ImagePrinterManger.e().d.f2644h;
                this.f2629h = f10;
                this.f2625a = aVar2;
                this.b = null;
                this.f2626c = i13;
                this.d = i12;
                this.e = i11;
                this.f2627f = zB2;
                this.f2628g = 6;
                objE = aVar3.e(i142, this);
                if (objE != enumC1371a) {
                }
                break;
            case 6:
                z4 = this.f2627f;
                aVar2 = (Ng.a) this.f2625a;
                try {
                    We.l.b(obj);
                } catch (Throwable th4) {
                    th = th4;
                    We.l.a(th);
                    do {
                        p0Var = (p0) f10.getCoroutineContext().get(p0.a.f2475a);
                        if (!(p0Var == null ? p0Var.isActive() : true)) {
                        }
                    } while (Q.b(500L, this) != enumC1371a);
                    return enumC1371a;
                }
                if (ImagePrinterManger.a(ImagePrinterManger.f13154a, (JobInfoBean) obj, z4)) {
                }
                We.s sVar22 = We.s.f9920a;
                do {
                    p0Var = (p0) f10.getCoroutineContext().get(p0.a.f2475a);
                    if (!(p0Var == null ? p0Var.isActive() : true)) {
                    }
                } while (Q.b(500L, this) != enumC1371a);
                return enumC1371a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
