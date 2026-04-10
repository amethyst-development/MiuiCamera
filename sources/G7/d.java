package G7;

import D7.b;
import D7.c;
import D7.i;
import Eg.F;
import N7.a;
import P8.y;
import We.n;
import We.s;
import Xe.m;
import Xe.w;
import af.C1193j;
import af.InterfaceC1188e;
import android.content.Context;
import android.content.SharedPreferences;
import android.provider.Settings;
import android.util.Log;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.miui.camerainfra.cloudconfig.data.http.bean.BizCloudConfigBean;
import com.miui.camerainfra.cloudconfig.data.http.bean.CloudConfigBean;
import com.miui.camerainfra.cloudconfig.data.http.bean.Data;
import com.miui.camerainfra.cloudconfig.data.http.bean.Rule;
import com.xiaomi.onetrack.api.al;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.Functions;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Lambda;
import lf.l;
import lf.p;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONObject;
import z8.C3763c;
import z8.C3764d;
import z8.C3765e;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC1448e(c = "com.miui.camerainfra.cloudconfig.data.DataManager$requestNetwork$1", f = "DataManager.kt", l = {99}, m = "invokeSuspend")
public final class d extends AbstractC1452i implements p<F, InterfaceC1188e<? super Collection<? extends BizCloudConfigBean>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3068a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f3069c;
    public final /* synthetic */ boolean d;

    public static final class a extends Lambda implements l<D7.i<? extends Data>, s> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C1193j f3070a;
        public final /* synthetic */ f b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f3071c;
        public final /* synthetic */ boolean d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C1193j c1193j, f fVar, String str, boolean z4) {
            super(1);
            this.f3070a = c1193j;
            this.b = fVar;
            this.f3071c = str;
            this.d = z4;
        }

        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:30:0x00ac */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // lf.l
        public final s invoke(D7.i<? extends Data> iVar) {
            int i10;
            List<Rule> list;
            D7.i<? extends Data> httpData = iVar;
            kotlin.jvm.internal.l.f(httpData, "httpData");
            boolean zA = httpData.a();
            Object obj = w.f10168a;
            C1193j c1193j = this.f3070a;
            arrayList = null;
            ArrayList arrayList = null;
            Object obj2 = httpData.f1905a;
            if (zA) {
                if (!httpData.a()) {
                    obj2 = null;
                }
                Data data = (Data) obj2;
                if (data != null && (list = data.b) != null) {
                    List<Rule> list2 = list;
                    final ArrayList arrayList2 = new ArrayList(m.y(list2, 10));
                    for (Rule rule : list2) {
                        String str = rule.f18078c;
                        String str2 = rule.f18077a;
                        if (str2 == null) {
                            str2 = "";
                        }
                        I7.a aVar = new I7.a(str, rule.b, str2, rule.e);
                        String str3 = rule.d;
                        kotlin.jvm.internal.l.f(str3, "<set-?>");
                        aVar.f3732f = str3;
                        arrayList2.add(aVar);
                    }
                    if (!arrayList2.isEmpty()) {
                        final f fVar = this.b;
                        fVar.getClass();
                        ExecutorService executorService = (ExecutorService) W7.b.b.getValue();
                        final boolean z4 = this.d;
                        final String str4 = this.f3071c;
                        executorService.execute(new Runnable() { // from class: G7.a
                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean z7 = z4;
                                f this$0 = fVar;
                                String module = str4;
                                ArrayList arrayList3 = arrayList2;
                                kotlin.jvm.internal.l.f(this$0, "this$0");
                                kotlin.jvm.internal.l.f(module, "$module");
                                synchronized ("CloudDataLock") {
                                    try {
                                        if (z7) {
                                            S7.a aVar2 = g.f3076a;
                                            H7.b bVar = g.b;
                                            bVar.getClass();
                                            K7.a aVar3 = (K7.a) bVar.d.getValue();
                                            aVar3.getClass();
                                            J7.a aVar4 = K7.a.f4256c;
                                            if (aVar4 == null) {
                                                aVar4 = (J7.a) aVar3.b.getValue();
                                            }
                                            if (K7.a.f4256c == null) {
                                                K7.a.f4256c = aVar4;
                                            }
                                            J7.a aVar5 = K7.a.f4256c;
                                            kotlin.jvm.internal.l.c(aVar5);
                                            aVar5.d(module);
                                            I7.a[] aVarArr = (I7.a[]) arrayList3.toArray(new I7.a[0]);
                                            g.c((I7.a[]) Arrays.copyOf(aVarArr, aVarArr.length));
                                        } else {
                                            S7.a aVar6 = g.f3076a;
                                            I7.a[] aVarArr2 = (I7.a[]) arrayList3.toArray(new I7.a[0]);
                                            g.c((I7.a[]) Arrays.copyOf(aVarArr2, aVarArr2.length));
                                        }
                                        s sVar = s.f9920a;
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                            }
                        });
                    }
                    arrayList = new ArrayList();
                    for (Object obj3 : arrayList2) {
                        I7.a aVar2 = (I7.a) obj3;
                        if (kotlin.jvm.internal.l.a(aVar2.f3732f, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) && aVar2.d.length() > 0) {
                            arrayList.add(obj3);
                        }
                    }
                }
                if (arrayList != null) {
                    obj = arrayList;
                }
                c1193j.resumeWith(obj);
            } else {
                Throwable th2 = obj2 instanceof i.a ? ((i.a) obj2).f1906a : null;
                if (!(th2 instanceof M7.d) || (i10 = ((M7.d) th2).f5183a) == 3 || i10 == 4 || i10 == 5 || i10 == 6) {
                    kotlin.jvm.internal.l.c(th2);
                    c1193j.resumeWith(We.l.a(th2));
                } else {
                    c1193j.resumeWith(obj);
                }
            }
            return s.f9920a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar, String str, boolean z4, InterfaceC1188e<? super d> interfaceC1188e) {
        super(2, interfaceC1188e);
        this.b = fVar;
        this.f3069c = str;
        this.d = z4;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        return new d(this.b, this.f3069c, this.d, interfaceC1188e);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo1invoke(F f10, InterfaceC1188e<? super Collection<? extends BizCloudConfigBean>> interfaceC1188e) {
        return ((d) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
    }

    /* JADX DEBUG: Type inference failed for r3v29. Raw type applied. Possible types: io.reactivex.Observable<com.miui.camerainfra.cloudconfig.data.http.bean.CloudConfigBean>, java.lang.Object, io.reactivex.Observable<T> */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0437 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0466  */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // cf.AbstractC1444a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str;
        String str2;
        C1193j c1193j;
        String str3;
        O7.a aVar;
        Method method;
        EnumC1371a enumC1371a;
        f fVar;
        String str4;
        boolean z4;
        a.b bVar;
        RequestBody.Companion companion;
        String string;
        String str5;
        C3763c c3763c;
        Object objA;
        EnumC1371a enumC1371a2;
        List<I7.a> list;
        EnumC1371a enumC1371a3 = EnumC1371a.f11494a;
        int i10 = this.f3068a;
        if (i10 == 0) {
            We.l.b(obj);
            f fVar2 = this.b;
            String str6 = this.f3069c;
            boolean z7 = this.d;
            this.f3068a = 1;
            C1193j c1193j2 = new C1193j(Ae.b.m(this));
            String str7 = X7.a.f10075a;
            Context context = fVar2.f3074a;
            String str8 = X7.a.f10075a;
            if (str8 == null) {
                String string2 = Settings.System.getString(context.getContentResolver(), al.f19765D);
                X7.a.f10075a = string2;
                str = string2;
            } else {
                str = str8;
            }
            Ti.b bVar2 = D7.b.f1877a;
            b.a aVar2 = D7.b.f1880g;
            boolean z10 = aVar2 != null ? aVar2.f1882c : false;
            if (((Boolean) X7.a.f10080i.getValue()).booleanValue()) {
                Context context2 = fVar2.f3074a;
                try {
                    if (X7.a.b == null) {
                        X7.a.b = AdvertisingIdClient.getAdvertisingIdInfo(context2).getId();
                    }
                } catch (Throwable unused) {
                }
                String str9 = X7.a.b;
                String str10 = fVar2.b;
                if (str9 == null) {
                    str9 = "";
                }
                str2 = "";
                c1193j = c1193j2;
                aVar = new O7.a(str10, str6, z10, z7, null, str9, str, 16);
            } else {
                str2 = "";
                c1193j = c1193j2;
                Context context3 = fVar2.f3074a;
                Object obj2 = X7.b.f10093a;
                if (obj2 == null || (method = X7.b.b) == null) {
                    str3 = str2;
                    aVar = new O7.a(fVar2.b, str6, z10, z7, str3, null, str, 32);
                } else {
                    try {
                        Object objInvoke = method.invoke(obj2, context3);
                        if (objInvoke != null) {
                            str3 = (String) objInvoke;
                        }
                    } catch (Exception e) {
                        Log.e("IdentifierManager", "invoke exception!", e);
                    }
                    aVar = new O7.a(fVar2.b, str6, z10, z7, str3, null, str, 32);
                }
            }
            T7.b networkMonitor = (T7.b) fVar2.f3075c.getValue();
            kotlin.jvm.internal.l.f(networkMonitor, "networkMonitor");
            N7.a aVar3 = new N7.a();
            Q7.a aVar4 = N7.a.f5691i;
            boolean z11 = aVar.f6160c;
            if (aVar4 == null) {
                N7.a.f5691i = (Q7.a) C3764d.a(new C3764d.a((String) N7.a.f5689g.invoke(Boolean.valueOf(z11)), null, N7.a.f5690h, new yj.a(new y(new y.a())), Bg.l.q(new P7.a(networkMonitor)), 350)).b(Q7.a.class);
            }
            D7.c cVar = c.a.f1888a;
            SharedPreferences sharedPreferences = cVar.f1887a;
            String str11 = aVar.f6159a;
            String str12 = aVar.b;
            long j10 = sharedPreferences.getLong(N7.a.a("pref_last_request_time", str11, str12), 0L);
            a.b bVar3 = N7.a.f5690h;
            boolean z12 = aVar.d;
            if (z12 || System.currentTimeMillis() - j10 >= 43200000) {
                enumC1371a = enumC1371a3;
                fVar = fVar2;
                long j11 = cVar.f1887a.getLong(N7.a.a("pref_last_max_version", str11, str12), 0L);
                String str13 = str2;
                String string3 = cVar.f1887a.getString("pref_device_hash", str13);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(X7.a.a());
                n nVar = X7.a.f10076c;
                sb2.append((String) nVar.getValue());
                sb2.append(X7.a.c());
                sb2.append(X7.a.b());
                n nVar2 = X7.a.f10079h;
                sb2.append((String) nVar2.getValue());
                n nVar3 = X7.a.f10078g;
                sb2.append((String) nVar3.getValue());
                long j12 = (!kotlin.jvm.internal.l.a(string3, sb2.toString()) || z12) ? 0L : j11;
                RequestBody.Companion companion2 = RequestBody.INSTANCE;
                String str14 = aVar.f6162g;
                str4 = str6;
                if (str14 == null) {
                    str14 = str13;
                }
                JSONObject jSONObject = new JSONObject();
                z4 = z7;
                jSONObject.put(com.xiaomi.onetrack.b.l.f20007g, X7.a.a());
                jSONObject.put("bv", (String) nVar.getValue());
                jSONObject.put("v", X7.a.c());
                jSONObject.put("d", X7.a.b());
                jSONObject.put(com.xiaomi.onetrack.b.e.f19985a, (String) nVar2.getValue());
                jSONObject.put("r", (String) nVar3.getValue());
                jSONObject.put("t", !((Boolean) X7.a.f10083l.getValue()).booleanValue() ? "development" : "stable");
                jSONObject.put("uid", UUID.randomUUID());
                jSONObject.put("ihash", str14);
                Long lValueOf = Long.valueOf(j12);
                String string4 = jSONObject.toString();
                HashMap map = new HashMap();
                map.put("packageName", str11);
                map.put("version", lValueOf.toString());
                map.put("deviceInfo", string4);
                map.put("channel", str12);
                ArrayList arrayList = new ArrayList(map.entrySet());
                Collections.sort(arrayList, new Q7.b());
                StringBuilder sb3 = new StringBuilder();
                for (Iterator it = arrayList.iterator(); it.hasNext(); it = it) {
                    Map.Entry entry = (Map.Entry) it.next();
                    sb3.append((String) entry.getKey());
                    sb3.append("=");
                    sb3.append(entry.getValue());
                    sb3.append("&");
                }
                sb3.append(str11);
                try {
                    byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(new String(Base64.getEncoder().encode(sb3.toString().getBytes())).getBytes(StandardCharsets.UTF_8));
                    StringBuilder sb4 = new StringBuilder();
                    int length = bArrDigest.length;
                    companion = companion2;
                    int i11 = 0;
                    while (i11 < length) {
                        int i12 = length;
                        try {
                            String hexString = Integer.toHexString(bArrDigest[i11] & 255);
                            byte[] bArr = bArrDigest;
                            bVar = bVar3;
                            if (hexString.length() == 1) {
                                try {
                                    sb4.append(SessionDescription.SUPPORTED_SDP_VERSION);
                                    sb4.append(hexString);
                                } catch (NoSuchAlgorithmException e2) {
                                    e = e2;
                                    e.printStackTrace();
                                    string = str13;
                                    String upperCase = string.toUpperCase();
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put("sign", upperCase);
                                    jSONObject2.put("version", j12);
                                    jSONObject2.put("packageName", str11);
                                    jSONObject2.put("channel", str12);
                                    jSONObject2.put("deviceInfo", jSONObject);
                                    jSONObject2.put("oaid", aVar.e);
                                    jSONObject2.put("gaid", aVar.f6161f);
                                    if (z11) {
                                    }
                                    String string5 = jSONObject2.toString();
                                    kotlin.jvm.internal.l.e(string5, "buildRequestBody(debug, …id, androidId).toString()");
                                    RequestBody requestBodyCreate = companion.create(string5, MediaType.INSTANCE.parse("application/json"));
                                    Q7.a aVar5 = N7.a.f5691i;
                                    kotlin.jvm.internal.l.c(aVar5);
                                    C3763c<CloudConfigBean> c3763cA = aVar5.a(requestBodyCreate);
                                    Observable observableRetryWhen = c3763cA.f30651a.retryWhen(new C3765e(1, 5000L));
                                    kotlin.jvm.internal.l.e(observableRetryWhen, "defaultObservable.retryW…yTimes, retryDelayMills))");
                                    c3763cA.f30651a = observableRetryWhen;
                                    final N7.c cVar2 = new N7.c(str12, j12);
                                    Observable<R> map2 = c3763cA.f30651a.map(new Function(cVar2) { // from class: z8.a

                                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                                        public final /* synthetic */ Lambda f30649a;

                                        /* JADX DEBUG: Marked for inline */
                                        /* JADX DEBUG: Method not inlined, still used in: [G7.d.invokeSuspend(java.lang.Object):java.lang.Object] */
                                        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: lf.l */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            this.f30649a = (Lambda) cVar2;
                                        }

                                        /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.internal.n, lf.l] */
                                        @Override // io.reactivex.functions.Function
                                        public final Object apply(Object obj3) {
                                            return this.f30649a.invoke(obj3);
                                        }
                                    });
                                    str5 = "newObservable";
                                    kotlin.jvm.internal.l.e(map2, str5);
                                    final N7.d next = N7.d.f5695a;
                                    kotlin.jvm.internal.l.f(next, "next");
                                    Observable observableOnErrorResumeNext = map2.onErrorResumeNext((Function<? super Throwable, ? extends ObservableSource<? extends R>>) new Function() { // from class: z8.b
                                        @Override // io.reactivex.functions.Function
                                        public final Object apply(Object obj3) {
                                            Throwable throwable = (Throwable) obj3;
                                            N7.d next2 = next;
                                            kotlin.jvm.internal.l.f(next2, "$next");
                                            kotlin.jvm.internal.l.f(throwable, "throwable");
                                            return next2.invoke(throwable);
                                        }
                                    });
                                    kotlin.jvm.internal.l.e(observableOnErrorResumeNext, "defaultObservable.onErro…ext(throwable)\n        })");
                                    Observable observableDoOnNext = observableOnErrorResumeNext.doOnNext(new G3.d(aVar3, aVar));
                                    kotlin.jvm.internal.l.e(observableDoOnNext, "defaultObservable.doOnNext(onNext)");
                                    c3763c = new C3763c(observableDoOnNext);
                                    C1193j c1193j3 = c1193j;
                                    final a aVar6 = new a(c1193j3, fVar, str4, z4);
                                    Observable map3 = c3763c.f30651a.map((Function<? super T, ? extends R>) new Function(aVar6) { // from class: z8.a

                                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                                        public final /* synthetic */ Lambda f30649a;

                                        /* JADX DEBUG: Marked for inline */
                                        /* JADX DEBUG: Method not inlined, still used in: [G7.d.invokeSuspend(java.lang.Object):java.lang.Object] */
                                        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: lf.l */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            this.f30649a = (Lambda) aVar6;
                                        }

                                        /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.internal.n, lf.l] */
                                        @Override // io.reactivex.functions.Function
                                        public final Object apply(Object obj3) {
                                            return this.f30649a.invoke(obj3);
                                        }
                                    });
                                    kotlin.jvm.internal.l.e(map3, str5);
                                    kotlin.jvm.internal.l.e(map3.subscribe(Functions.emptyConsumer(), new F0.e(2)), "defaultObservable.subscr…(), defaultErrorConsumer)");
                                    objA = c1193j3.a();
                                    EnumC1371a enumC1371a4 = EnumC1371a.f11494a;
                                    enumC1371a2 = enumC1371a;
                                    if (objA == enumC1371a2) {
                                    }
                                    list = (List) objA;
                                    if (list.isEmpty()) {
                                    }
                                }
                            } else {
                                sb4.append(hexString);
                            }
                            i11++;
                            length = i12;
                            bArrDigest = bArr;
                            bVar3 = bVar;
                        } catch (NoSuchAlgorithmException e4) {
                            e = e4;
                            bVar = bVar3;
                            e.printStackTrace();
                            string = str13;
                            String upperCase2 = string.toUpperCase();
                            JSONObject jSONObject22 = new JSONObject();
                            jSONObject22.put("sign", upperCase2);
                            jSONObject22.put("version", j12);
                            jSONObject22.put("packageName", str11);
                            jSONObject22.put("channel", str12);
                            jSONObject22.put("deviceInfo", jSONObject);
                            jSONObject22.put("oaid", aVar.e);
                            jSONObject22.put("gaid", aVar.f6161f);
                            if (z11) {
                            }
                            String string52 = jSONObject22.toString();
                            kotlin.jvm.internal.l.e(string52, "buildRequestBody(debug, …id, androidId).toString()");
                            RequestBody requestBodyCreate2 = companion.create(string52, MediaType.INSTANCE.parse("application/json"));
                            Q7.a aVar52 = N7.a.f5691i;
                            kotlin.jvm.internal.l.c(aVar52);
                            C3763c<CloudConfigBean> c3763cA2 = aVar52.a(requestBodyCreate2);
                            Observable observableRetryWhen2 = c3763cA2.f30651a.retryWhen(new C3765e(1, 5000L));
                            kotlin.jvm.internal.l.e(observableRetryWhen2, "defaultObservable.retryW…yTimes, retryDelayMills))");
                            c3763cA2.f30651a = observableRetryWhen2;
                            final l cVar22 = new N7.c(str12, j12);
                            Observable<R> map22 = c3763cA2.f30651a.map(new Function(cVar22) { // from class: z8.a

                                /* JADX INFO: renamed from: a, reason: collision with root package name */
                                public final /* synthetic */ Lambda f30649a;

                                /* JADX DEBUG: Marked for inline */
                                /* JADX DEBUG: Method not inlined, still used in: [G7.d.invokeSuspend(java.lang.Object):java.lang.Object] */
                                /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: lf.l */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    this.f30649a = (Lambda) cVar22;
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.internal.n, lf.l] */
                                @Override // io.reactivex.functions.Function
                                public final Object apply(Object obj3) {
                                    return this.f30649a.invoke(obj3);
                                }
                            });
                            str5 = "newObservable";
                            kotlin.jvm.internal.l.e(map22, str5);
                            final N7.d next2 = N7.d.f5695a;
                            kotlin.jvm.internal.l.f(next2, "next");
                            Observable observableOnErrorResumeNext2 = map22.onErrorResumeNext((Function<? super Throwable, ? extends ObservableSource<? extends R>>) new Function() { // from class: z8.b
                                @Override // io.reactivex.functions.Function
                                public final Object apply(Object obj3) {
                                    Throwable throwable = (Throwable) obj3;
                                    N7.d next22 = next2;
                                    kotlin.jvm.internal.l.f(next22, "$next");
                                    kotlin.jvm.internal.l.f(throwable, "throwable");
                                    return next22.invoke(throwable);
                                }
                            });
                            kotlin.jvm.internal.l.e(observableOnErrorResumeNext2, "defaultObservable.onErro…ext(throwable)\n        })");
                            Observable observableDoOnNext2 = observableOnErrorResumeNext2.doOnNext(new G3.d(aVar3, aVar));
                            kotlin.jvm.internal.l.e(observableDoOnNext2, "defaultObservable.doOnNext(onNext)");
                            c3763c = new C3763c(observableDoOnNext2);
                            C1193j c1193j32 = c1193j;
                            final l aVar62 = new a(c1193j32, fVar, str4, z4);
                            Observable map32 = c3763c.f30651a.map((Function<? super T, ? extends R>) new Function(aVar62) { // from class: z8.a

                                /* JADX INFO: renamed from: a, reason: collision with root package name */
                                public final /* synthetic */ Lambda f30649a;

                                /* JADX DEBUG: Marked for inline */
                                /* JADX DEBUG: Method not inlined, still used in: [G7.d.invokeSuspend(java.lang.Object):java.lang.Object] */
                                /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: lf.l */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    this.f30649a = (Lambda) aVar62;
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.internal.n, lf.l] */
                                @Override // io.reactivex.functions.Function
                                public final Object apply(Object obj3) {
                                    return this.f30649a.invoke(obj3);
                                }
                            });
                            kotlin.jvm.internal.l.e(map32, str5);
                            kotlin.jvm.internal.l.e(map32.subscribe(Functions.emptyConsumer(), new F0.e(2)), "defaultObservable.subscr…(), defaultErrorConsumer)");
                            objA = c1193j32.a();
                            EnumC1371a enumC1371a42 = EnumC1371a.f11494a;
                            enumC1371a2 = enumC1371a;
                            if (objA == enumC1371a2) {
                            }
                            list = (List) objA;
                            if (list.isEmpty()) {
                            }
                        }
                    }
                    bVar = bVar3;
                    string = sb4.toString();
                } catch (NoSuchAlgorithmException e7) {
                    e = e7;
                    bVar = bVar3;
                    companion = companion2;
                }
                String upperCase22 = string.toUpperCase();
                JSONObject jSONObject222 = new JSONObject();
                jSONObject222.put("sign", upperCase22);
                jSONObject222.put("version", j12);
                jSONObject222.put("packageName", str11);
                jSONObject222.put("channel", str12);
                jSONObject222.put("deviceInfo", jSONObject);
                jSONObject222.put("oaid", aVar.e);
                jSONObject222.put("gaid", aVar.f6161f);
                if (z11) {
                    bVar.log("[CloudConfig]buildRequestBody: " + jSONObject222);
                }
                String string522 = jSONObject222.toString();
                kotlin.jvm.internal.l.e(string522, "buildRequestBody(debug, …id, androidId).toString()");
                RequestBody requestBodyCreate22 = companion.create(string522, MediaType.INSTANCE.parse("application/json"));
                Q7.a aVar522 = N7.a.f5691i;
                kotlin.jvm.internal.l.c(aVar522);
                C3763c<CloudConfigBean> c3763cA22 = aVar522.a(requestBodyCreate22);
                Observable observableRetryWhen22 = c3763cA22.f30651a.retryWhen(new C3765e(1, 5000L));
                kotlin.jvm.internal.l.e(observableRetryWhen22, "defaultObservable.retryW…yTimes, retryDelayMills))");
                c3763cA22.f30651a = observableRetryWhen22;
                final l cVar222 = new N7.c(str12, j12);
                Observable<R> map222 = c3763cA22.f30651a.map(new Function(cVar222) { // from class: z8.a

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ Lambda f30649a;

                    /* JADX DEBUG: Marked for inline */
                    /* JADX DEBUG: Method not inlined, still used in: [G7.d.invokeSuspend(java.lang.Object):java.lang.Object] */
                    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: lf.l */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        this.f30649a = (Lambda) cVar222;
                    }

                    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.internal.n, lf.l] */
                    @Override // io.reactivex.functions.Function
                    public final Object apply(Object obj3) {
                        return this.f30649a.invoke(obj3);
                    }
                });
                str5 = "newObservable";
                kotlin.jvm.internal.l.e(map222, str5);
                final N7.d next22 = N7.d.f5695a;
                kotlin.jvm.internal.l.f(next22, "next");
                Observable observableOnErrorResumeNext22 = map222.onErrorResumeNext((Function<? super Throwable, ? extends ObservableSource<? extends R>>) new Function() { // from class: z8.b
                    @Override // io.reactivex.functions.Function
                    public final Object apply(Object obj3) {
                        Throwable throwable = (Throwable) obj3;
                        N7.d next222 = next22;
                        kotlin.jvm.internal.l.f(next222, "$next");
                        kotlin.jvm.internal.l.f(throwable, "throwable");
                        return next222.invoke(throwable);
                    }
                });
                kotlin.jvm.internal.l.e(observableOnErrorResumeNext22, "defaultObservable.onErro…ext(throwable)\n        })");
                Observable observableDoOnNext22 = observableOnErrorResumeNext22.doOnNext(new G3.d(aVar3, aVar));
                kotlin.jvm.internal.l.e(observableDoOnNext22, "defaultObservable.doOnNext(onNext)");
                c3763c = new C3763c(observableDoOnNext22);
            } else {
                bVar3.log("[CloudConfig] channel[" + str12 + "] request not time yet");
                Observable observableJust = Observable.just(new D7.i(new i.a(new M7.d(1, null))));
                kotlin.jvm.internal.l.e(observableJust, "just(httpResult)");
                c3763c = new C3763c(observableJust);
                enumC1371a = enumC1371a3;
                fVar = fVar2;
                str5 = "newObservable";
                str4 = str6;
                z4 = z7;
            }
            C1193j c1193j322 = c1193j;
            final l aVar622 = new a(c1193j322, fVar, str4, z4);
            Observable map322 = c3763c.f30651a.map((Function<? super T, ? extends R>) new Function(aVar622) { // from class: z8.a

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ Lambda f30649a;

                /* JADX DEBUG: Marked for inline */
                /* JADX DEBUG: Method not inlined, still used in: [G7.d.invokeSuspend(java.lang.Object):java.lang.Object] */
                /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: lf.l */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.f30649a = (Lambda) aVar622;
                }

                /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.internal.n, lf.l] */
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj3) {
                    return this.f30649a.invoke(obj3);
                }
            });
            kotlin.jvm.internal.l.e(map322, str5);
            kotlin.jvm.internal.l.e(map322.subscribe(Functions.emptyConsumer(), new F0.e(2)), "defaultObservable.subscr…(), defaultErrorConsumer)");
            objA = c1193j322.a();
            EnumC1371a enumC1371a422 = EnumC1371a.f11494a;
            enumC1371a2 = enumC1371a;
            if (objA == enumC1371a2) {
                return enumC1371a2;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            We.l.b(obj);
            objA = obj;
        }
        list = (List) objA;
        if (list.isEmpty()) {
            return w.f10168a;
        }
        Collection<BizCloudConfigBean> collectionC = this.b.c(list);
        this.b.getClass();
        Iterator<D7.d> it2 = D7.b.b.iterator();
        while (it2.hasNext()) {
            it2.next().onDataChanged();
        }
        return collectionC;
    }
}
