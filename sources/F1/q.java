package F1;

import A.O1;
import A.Q;
import af.InterfaceC1188e;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import com.android.camera.features.mode.polaroid.ImagePrinterManger;
import com.android.camera.log.Log;
import com.xiaomi.camera.image_printer.hannto.bean.MixedStatusBean;
import com.xiaomi.camera.image_printer.hannto.bean.StatusBean;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1448e(c = "com.android.camera.features.mode.polaroid.ImagePrinterManger$printImage$1", f = "ImagePrinterManger.kt", l = {658, 274, 278, 281, 293}, m = "invokeSuspend")
public final class q extends AbstractC1452i implements lf.p<Eg.F, InterfaceC1188e<? super We.s>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f2612a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Ia.a f2613c;
    public Object d;
    public G e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public A f2614f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f2615g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2616h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2617i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2618j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2619k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2620l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2621m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2622n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ O1 f2623o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f2624p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(O1 o12, String str, InterfaceC1188e interfaceC1188e) {
        super(2, interfaceC1188e);
        this.f2623o = o12;
        this.f2624p = str;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<We.s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        return new q(this.f2623o, this.f2624p, interfaceC1188e);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo1invoke(Eg.F f10, InterfaceC1188e<? super We.s> interfaceC1188e) {
        return ((q) create(f10, interfaceC1188e)).invokeSuspend(We.s.f9920a);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:107:0x02bb */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:112:0x02c8 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:117:0x02d1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:152:0x0196 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:154:0x013c */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:75:0x01d8 */
    /* JADX WARN: Can't wrap try/catch for region: R(15:0|2|(1:143)|(1:(4:(2:(1:(1:(13:9|160|10|11|141|110|111|114|126|132|(1:134)|135|136)(2:16|17))(14:18|147|19|20|89|97|99|(6:101|(2:103|(1:105))|109|141|110|111)|114|126|132|(0)|135|136))(8:23|156|24|25|69|(4:139|71|(1:73)(1:74)|(4:76|(1:78)(1:81)|151|(4:83|84|85|(1:87)(9:88|89|97|99|(0)|114|126|132|(0)))(9:95|96|97|99|(0)|114|126|132|(0)))(0))(0)|135|136)|14)(12:28|137|29|30|59|60|149|61|62|145|63|(3:152|65|(1:67)(5:68|69|(0)(0)|135|136))(9:98|99|(0)|114|126|132|(0)|135|136))|15|129|130)(3:33|34|35))(4:38|(3:40|41|(1:43)(1:44))|135|136)|154|45|158|46|(9:48|49|50|51|52|53|54|55|(1:57)(9:58|59|60|149|61|62|145|63|(0)(0)))(8:123|124|114|126|132|(0)|135|136)|118|106|15|129|130|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x02d4, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x02d8, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0264 A[Catch: all -> 0x02bb, TryCatch #14 {all -> 0x02bb, blocks: (B:99:0x025a, B:101:0x0264, B:103:0x0286, B:124:0x02df), top: B:143:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0196 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ee A[PHI: r15
      0x01ee: PHI (r15v13 ??) = (r15v4 ??), (r15v7 ??), (r15v8 ??) binds: [B:70:0x01ca, B:75:0x01d8, B:77:0x01e4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0258  */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v28 */
    /* JADX WARN: Type inference failed for: r15v29 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v30 */
    /* JADX WARN: Type inference failed for: r15v31 */
    /* JADX WARN: Type inference failed for: r15v32 */
    /* JADX WARN: Type inference failed for: r15v33 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2, types: [Ng.a] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13, types: [Ng.a] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object] */
    @Override // cf.AbstractC1444a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String str;
        ?? r22;
        Object objA;
        Throwable thA;
        Runnable runnable;
        String str2;
        Ia.a aVar;
        int i10;
        int i11;
        Object objG;
        String str3;
        int i12;
        int i13;
        A a10;
        int i14;
        Runnable runnable2;
        A a11;
        String str4;
        String str5;
        G gB;
        Object objC;
        int i15;
        Ia.a aVar2;
        String str6;
        int i16;
        G g2;
        int i17;
        int i18;
        int i19;
        ?? r15;
        ?? r52;
        ?? IntValue;
        MixedStatusBean.Result result;
        boolean z4;
        ?? r152;
        String str7;
        int i20;
        Ia.a aVar3;
        int i21;
        int i22;
        int i23;
        A a12;
        int i24;
        int i25;
        ?? r53;
        G g10;
        boolean zA;
        G g11;
        ?? r54;
        G g12;
        int i26;
        int i27;
        ?? r55;
        ?? r56;
        Object obj2;
        G g13;
        String str8 = "printImage: resume with doOnFailure ";
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i28 = this.f2622n;
        ?? r57 = 1;
        try {
            try {
                try {
                } catch (Throwable th2) {
                    th = th2;
                    objA = We.l.a(th);
                    thA = We.k.a(objA);
                    if (thA != null) {
                    }
                    return We.s.f9920a;
                }
            } catch (Throwable th3) {
                th = th3;
                str = "";
                str8 = "ImagePrinterManger";
                objA = We.l.a(th);
                thA = We.k.a(objA);
                if (thA != null) {
                }
                return We.s.f9920a;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        if (i28 == 0) {
            We.l.b(obj);
            Ia.b bVar = ImagePrinterManger.d;
            if (bVar != null) {
                runnable = this.f2623o;
                str2 = this.f2624p;
                Ng.d dVar = ImagePrinterManger.f13165o;
                this.f2612a = runnable;
                this.b = str2;
                this.f2613c = bVar;
                this.d = dVar;
                this.e = null;
                this.f2616h = 0;
                this.f2617i = 0;
                this.f2622n = 1;
                if (dVar.b(this) == enumC1371a) {
                    return enumC1371a;
                }
                aVar = bVar;
                i10 = 0;
                i11 = 0;
                r57 = dVar;
            }
            return We.s.f9920a;
        }
        if (i28 != 1) {
            if (i28 == 2) {
                int i29 = this.f2619k;
                int i30 = this.f2618j;
                i11 = this.f2617i;
                int i31 = this.f2616h;
                a10 = (A) this.f2615g;
                a11 = this.f2614f;
                Ng.a aVar4 = (Ng.a) this.d;
                aVar = this.f2613c;
                str3 = (String) this.b;
                Runnable runnable3 = (Runnable) this.f2612a;
                try {
                    We.l.b(obj);
                    i12 = i29;
                    runnable2 = runnable3;
                    i13 = i30;
                    r57 = aVar4;
                    objG = obj;
                    i14 = i31;
                    str = "";
                    try {
                        str4 = "printImage: resume with doOnFailure ";
                        str5 = "ImagePrinterManger";
                        try {
                            gB = A.b(a10, ((StatusBean) objG).getResult(), true, new int[]{144}, 4);
                            if (kotlin.jvm.internal.l.a(gB.f2598a, Boolean.TRUE)) {
                                str8 = str5;
                                g10 = gB;
                                r53 = r57;
                                i25 = i14;
                                i24 = i13;
                                zA = kotlin.jvm.internal.l.a(g10.f2598a, Boolean.FALSE);
                                obj2 = g10;
                                r56 = r53;
                                if (zA) {
                                }
                                r56.c(null);
                                objA = obj2;
                                thA = We.k.a(objA);
                                if (thA != null) {
                                }
                                return We.s.f9920a;
                            }
                            try {
                                this.f2612a = runnable2;
                                this.b = str3;
                                this.f2613c = aVar;
                                this.d = r57;
                                this.e = null;
                                this.f2614f = a11;
                                this.f2615g = gB;
                                this.f2616h = i14;
                                this.f2617i = i11;
                                this.f2618j = i13;
                                this.f2619k = i12;
                                this.f2620l = 0;
                                this.f2621m = 0;
                                this.f2622n = 3;
                                objC = aVar.c(this);
                                if (objC == enumC1371a) {
                                    return enumC1371a;
                                }
                                i15 = i14;
                                aVar2 = aVar;
                                str6 = str3;
                                i16 = 0;
                                g2 = gB;
                                i17 = i11;
                                i18 = i13;
                                i19 = 0;
                                r57 = r57;
                                IntValue = i13;
                                result = ((MixedStatusBean) objC).getResult();
                                if (result == null) {
                                }
                                return We.s.f9920a;
                            } catch (Throwable th5) {
                                th = th5;
                                r15 = str5;
                                r52 = r57;
                                r22 = r52;
                                r22.c(null);
                                throw th;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            r22 = r57;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    r22 = aVar4;
                }
            } else if (i28 == 3) {
                int i32 = this.f2621m;
                int i33 = this.f2620l;
                i12 = this.f2619k;
                int i34 = this.f2618j;
                i17 = this.f2617i;
                int i35 = this.f2616h;
                G g14 = (G) this.f2615g;
                A a13 = this.f2614f;
                Ng.a aVar5 = (Ng.a) this.d;
                Ia.a aVar6 = this.f2613c;
                str6 = (String) this.b;
                runnable2 = (Runnable) this.f2612a;
                try {
                    We.l.b(obj);
                    str4 = "printImage: resume with doOnFailure ";
                    str = "";
                    str5 = "ImagePrinterManger";
                    i19 = i32;
                    objC = obj;
                    i16 = i33;
                    aVar2 = aVar6;
                    a11 = a13;
                    i15 = i35;
                    g2 = g14;
                    i18 = i34;
                    r57 = aVar5;
                    IntValue = i35;
                    result = ((MixedStatusBean) objC).getResult();
                    if (result == null) {
                        try {
                            Integer jobId = result.getJobId();
                            IntValue = jobId != null ? jobId.intValue() : 0;
                            if (IntValue > 0) {
                                String category = result.getCategory();
                                IntValue = IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR;
                                if (IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR.equals(category)) {
                                    z4 = true;
                                    r152 = IntValue;
                                } else {
                                    z4 = false;
                                    r152 = IntValue;
                                }
                                try {
                                    if (z4) {
                                        str7 = str5;
                                        Log.d(str7, "printImage: resume job", new Object[0]);
                                        this.f2612a = aVar2;
                                        this.b = r57;
                                        this.f2613c = null;
                                        this.d = a11;
                                        this.e = g2;
                                        this.f2614f = null;
                                        this.f2615g = null;
                                        this.f2616h = i15;
                                        this.f2617i = i17;
                                        this.f2618j = i18;
                                        this.f2619k = i12;
                                        this.f2620l = i16;
                                        this.f2621m = i19;
                                        this.f2622n = 4;
                                        if (aVar2.a(this) == enumC1371a) {
                                            return enumC1371a;
                                        }
                                        i22 = i12;
                                        i23 = i17;
                                        a12 = a11;
                                        r55 = r57;
                                        i27 = i18;
                                        i26 = i15;
                                        g12 = g2;
                                        aVar3 = aVar2;
                                        i21 = i26;
                                        a11 = a12;
                                        int i36 = i23;
                                        i12 = i22;
                                        i20 = i27;
                                        i11 = i36;
                                        r54 = r55;
                                        g11 = g12;
                                        g10 = g11;
                                        aVar = aVar3;
                                        str8 = str7;
                                        i24 = i20;
                                        r53 = r54;
                                        i25 = i21;
                                        zA = kotlin.jvm.internal.l.a(g10.f2598a, Boolean.FALSE);
                                        obj2 = g10;
                                        r56 = r53;
                                        if (zA) {
                                        }
                                        r56.c(null);
                                        objA = obj2;
                                        thA = We.k.a(objA);
                                        if (thA != null) {
                                        }
                                    } else {
                                        str7 = str5;
                                        a11.d.f2644h = 0;
                                        a11.f(2);
                                        a11.e.e = true;
                                        runnable2.run();
                                        aVar2.d(str6);
                                        We.s sVar = We.s.f9920a;
                                        i20 = i18;
                                        aVar3 = aVar2;
                                        i21 = i15;
                                        i11 = i17;
                                        r54 = r57;
                                        g11 = g2;
                                        g10 = g11;
                                        aVar = aVar3;
                                        str8 = str7;
                                        i24 = i20;
                                        r53 = r54;
                                        i25 = i21;
                                        zA = kotlin.jvm.internal.l.a(g10.f2598a, Boolean.FALSE);
                                        obj2 = g10;
                                        r56 = r53;
                                        if (zA) {
                                        }
                                        r56.c(null);
                                        objA = obj2;
                                        thA = We.k.a(objA);
                                        if (thA != null) {
                                        }
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                    r52 = r57;
                                    r15 = r152;
                                    r22 = r52;
                                }
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            r22 = r57;
                        }
                    }
                    return We.s.f9920a;
                } catch (Throwable th11) {
                    th = th11;
                    r22 = aVar5;
                }
            } else if (i28 == 4) {
                i22 = this.f2619k;
                int i37 = this.f2618j;
                i23 = this.f2617i;
                int i38 = this.f2616h;
                G g15 = this.e;
                a12 = (A) this.d;
                Ng.a aVar7 = (Ng.a) this.b;
                aVar2 = (Ia.a) this.f2612a;
                try {
                    We.l.b(obj);
                    str4 = "printImage: resume with doOnFailure ";
                    str = "";
                    r55 = aVar7;
                    str7 = "ImagePrinterManger";
                    i27 = i37;
                    i26 = i38;
                    g12 = g15;
                    aVar3 = aVar2;
                    i21 = i26;
                    a11 = a12;
                    int i362 = i23;
                    i12 = i22;
                    i20 = i27;
                    i11 = i362;
                    r54 = r55;
                    g11 = g12;
                    g10 = g11;
                    aVar = aVar3;
                    str8 = str7;
                    i24 = i20;
                    r53 = r54;
                    i25 = i21;
                    zA = kotlin.jvm.internal.l.a(g10.f2598a, Boolean.FALSE);
                    obj2 = g10;
                    r56 = r53;
                    if (zA) {
                        Log.d(str8, str4 + a11.c(), new Object[0]);
                        if (A.a(a11.c())) {
                            ImagePrinterManger.f13154a.getClass();
                            ImagePrinterManger.e().f2544l = true;
                            this.f2612a = null;
                            this.b = r53;
                            this.f2613c = null;
                            this.d = null;
                            this.e = g10;
                            this.f2614f = null;
                            this.f2615g = null;
                            this.f2616h = i25;
                            this.f2617i = i11;
                            this.f2618j = i24;
                            this.f2619k = i12;
                            this.f2620l = 0;
                            this.f2621m = 0;
                            this.f2622n = 5;
                            if (aVar.a(this) == enumC1371a) {
                                return enumC1371a;
                            }
                        }
                        r22 = r53;
                        g13 = g10;
                        ImagePrinterManger.f13154a.getClass();
                        ImagePrinterManger.f(str);
                        r56 = r22;
                        obj2 = g13;
                    }
                    r56.c(null);
                    objA = obj2;
                    thA = We.k.a(objA);
                    if (thA != null) {
                    }
                    return We.s.f9920a;
                } catch (Throwable th12) {
                    th = th12;
                    r22 = aVar7;
                }
            } else {
                if (i28 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                G g16 = this.e;
                Ng.a aVar8 = (Ng.a) this.b;
                try {
                    We.l.b(obj);
                    str = "";
                    g13 = g16;
                    str8 = "ImagePrinterManger";
                    r22 = aVar8;
                    try {
                        ImagePrinterManger.f13154a.getClass();
                        ImagePrinterManger.f(str);
                        r56 = r22;
                        obj2 = g13;
                        r56.c(null);
                        objA = obj2;
                        thA = We.k.a(objA);
                        if (thA != null) {
                            ImagePrinterManger.f13154a.getClass();
                            ImagePrinterManger.f(str);
                            Log.e(str8, Q.e("printImage error ", thA.getMessage(), " "), new Object[0]);
                        }
                        return We.s.f9920a;
                    } catch (Throwable th13) {
                        th = th13;
                    }
                } catch (Throwable th14) {
                    th = th14;
                    r22 = aVar8;
                }
            }
            r22.c(null);
            throw th;
        }
        int i39 = this.f2617i;
        int i40 = this.f2616h;
        Ng.a aVar9 = (Ng.a) this.d;
        Ia.a aVar10 = this.f2613c;
        str2 = (String) this.b;
        runnable = (Runnable) this.f2612a;
        We.l.b(obj);
        aVar = aVar10;
        i11 = i39;
        i10 = i40;
        r57 = aVar9;
        ImagePrinterManger.f13154a.getClass();
        if (!ImagePrinterManger.d()) {
            str = "";
            str8 = "ImagePrinterManger";
            aVar.b(ImagePrinterManger.f13163m);
            obj2 = We.s.f9920a;
            r56 = r57;
            r56.c(null);
            objA = obj2;
            thA = We.k.a(objA);
            if (thA != null) {
            }
            return We.s.f9920a;
        }
        A aE = ImagePrinterManger.e();
        this.f2612a = runnable;
        this.b = str2;
        this.f2613c = aVar;
        this.d = r57;
        this.e = null;
        this.f2614f = aE;
        this.f2615g = aE;
        this.f2616h = i10;
        this.f2617i = i11;
        this.f2618j = 0;
        this.f2619k = 0;
        this.f2622n = 2;
        objG = aVar.g(this);
        if (objG == enumC1371a) {
            return enumC1371a;
        }
        str3 = str2;
        i12 = 0;
        i13 = 0;
        a10 = aE;
        i14 = i10;
        runnable2 = runnable;
        a11 = a10;
        r57 = r57;
        str = "";
        str4 = "printImage: resume with doOnFailure ";
        str5 = "ImagePrinterManger";
        gB = A.b(a10, ((StatusBean) objG).getResult(), true, new int[]{144}, 4);
        if (kotlin.jvm.internal.l.a(gB.f2598a, Boolean.TRUE)) {
        }
        r22 = r57;
        r22.c(null);
        throw th;
    }
}
