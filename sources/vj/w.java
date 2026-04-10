package vj;

import A.Q;
import af.InterfaceC1188e;
import com.google.common.net.HttpHeaders;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.net.URI;
import java.util.Map;
import javax.annotation.Nullable;
import okhttp3.Call;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import vj.i;
import vj.q;
import vj.t;
import vj.z;

/* JADX INFO: loaded from: classes8.dex */
public abstract class w<T> {
    /* JADX WARN: Code restructure failed: missing block: B:117:0x01e2, code lost:
    
        throw vj.z.j(r9, r11, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x0857, code lost:
    
        throw vj.z.j(r9, r11, "@Body parameters cannot be used with form or multi-part encoding.", new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0107, code lost:
    
        throw vj.z.i(r9, null, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", r15);
     */
    /* JADX WARN: Removed duplicated region for block: B:387:0x08b5  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static i b(v vVar, Method method) {
        Type genericReturnType;
        boolean z4;
        Annotation[][] annotationArr;
        int i10;
        int i11;
        String str;
        q<?>[] qVarArr;
        boolean z7;
        q<?> qVar;
        String str2;
        q<?>[] qVarArr2;
        boolean z10;
        int i12;
        q<?> oVar;
        q<?> aVar;
        q<?> pVar;
        q<?> pVar2;
        int i13 = -1;
        boolean z11 = false;
        boolean z12 = true;
        t.a aVar2 = new t.a(vVar, method);
        Annotation[] annotationArr2 = aVar2.f29751c;
        int length = annotationArr2.length;
        int i14 = 0;
        loop0: while (true) {
            Method method2 = aVar2.b;
            String str3 = "HEAD";
            if (i14 >= length) {
                if (aVar2.f29760n == null) {
                    throw z.i(method2, null, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
                }
                if (!aVar2.f29761o) {
                    if (aVar2.f29763q) {
                        throw z.i(method2, null, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                    if (aVar2.f29762p) {
                        throw z.i(method2, null, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                }
                Annotation[][] annotationArr3 = aVar2.d;
                int length2 = annotationArr3.length;
                aVar2.f29768v = new q[length2];
                int i15 = length2 - 1;
                int i16 = 0;
                loop2: while (i16 < length2) {
                    q<?>[] qVarArr3 = aVar2.f29768v;
                    Type type = aVar2.e[i16];
                    Annotation[] annotationArr4 = annotationArr3[i16];
                    boolean z13 = i16 == i15 ? z12 : z11;
                    if (annotationArr4 != null) {
                        int length3 = annotationArr4.length;
                        int i17 = 0;
                        qVar = null;
                        while (true) {
                            annotationArr = annotationArr3;
                            if (i17 >= length3) {
                                i10 = length2;
                                i11 = i15;
                                str = str3;
                                qVarArr = qVarArr3;
                                z7 = z13;
                                break;
                            }
                            Annotation annotation = annotationArr4[i17];
                            int i18 = length3;
                            int i19 = length2;
                            int i20 = i15;
                            if (annotation instanceof zj.y) {
                                aVar2.c(i16, type);
                                if (aVar2.f29759m) {
                                    throw z.j(method2, i16, "Multiple @Url method annotations found.", new Object[0]);
                                }
                                if (aVar2.f29755i) {
                                    throw z.j(method2, i16, "@Path parameters may not be used with @Url.", new Object[0]);
                                }
                                if (aVar2.f29756j) {
                                    throw z.j(method2, i16, "A @Url parameter must not come after a @Query.", new Object[0]);
                                }
                                if (aVar2.f29757k) {
                                    throw z.j(method2, i16, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                                }
                                if (aVar2.f29758l) {
                                    throw z.j(method2, i16, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                                }
                                if (aVar2.f29764r != null) {
                                    throw z.j(method2, i16, "@Url cannot be used with @%s URL", aVar2.f29760n);
                                }
                                aVar2.f29759m = true;
                                if (type != HttpUrl.class && type != String.class && type != URI.class && (!(type instanceof Class) || !"android.net.Uri".equals(((Class) type).getName()))) {
                                    break loop2;
                                }
                                oVar = new q.n(method2, i16);
                            } else {
                                boolean z14 = annotation instanceof zj.s;
                                v vVar2 = aVar2.f29750a;
                                if (z14) {
                                    aVar2.c(i16, type);
                                    if (aVar2.f29756j) {
                                        throw z.j(method2, i16, "A @Path parameter must not come after a @Query.", new Object[0]);
                                    }
                                    if (aVar2.f29757k) {
                                        throw z.j(method2, i16, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                                    }
                                    if (aVar2.f29758l) {
                                        throw z.j(method2, i16, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                                    }
                                    if (aVar2.f29759m) {
                                        throw z.j(method2, i16, "@Path parameters may not be used with @Url.", new Object[0]);
                                    }
                                    if (aVar2.f29764r == null) {
                                        throw z.j(method2, i16, "@Path can only be used with relative url on @%s", aVar2.f29760n);
                                    }
                                    aVar2.f29755i = true;
                                    zj.s sVar = (zj.s) annotation;
                                    String strValue = sVar.value();
                                    if (!t.a.f29749y.matcher(strValue).matches()) {
                                        throw z.j(method2, i16, "@Path parameter name must match %s. Found: %s", t.a.f29748x.pattern(), strValue);
                                    }
                                    if (!aVar2.f29767u.contains(strValue)) {
                                        throw z.j(method2, i16, "URL \"%s\" does not contain \"{%s}\".", aVar2.f29764r, strValue);
                                    }
                                    vVar2.e(type, annotationArr4);
                                    oVar = new q.i(method2, i16, strValue, sVar.encoded());
                                } else {
                                    str2 = str3;
                                    if (annotation instanceof zj.t) {
                                        aVar2.c(i16, type);
                                        zj.t tVar = (zj.t) annotation;
                                        String strValue2 = tVar.value();
                                        boolean zEncoded = tVar.encoded();
                                        Class<?> clsE = z.e(type);
                                        qVarArr2 = qVarArr3;
                                        aVar2.f29756j = true;
                                        if (Iterable.class.isAssignableFrom(clsE)) {
                                            if (!(type instanceof ParameterizedType)) {
                                                throw z.j(method2, i16, clsE.getSimpleName() + " must include generic type (e.g., " + clsE.getSimpleName() + "<String>)", new Object[0]);
                                            }
                                            vVar2.e(z.d(0, (ParameterizedType) type), annotationArr4);
                                            pVar2 = new o(new q.j(strValue2, zEncoded));
                                        } else if (clsE.isArray()) {
                                            vVar2.e(t.a.a(clsE.getComponentType()), annotationArr4);
                                            pVar2 = new p(new q.j(strValue2, zEncoded));
                                        } else {
                                            vVar2.e(type, annotationArr4);
                                            oVar = new q.j<>(strValue2, zEncoded);
                                            i12 = i17;
                                            z10 = z13;
                                        }
                                        oVar = pVar2;
                                        i12 = i17;
                                        z10 = z13;
                                    } else {
                                        qVarArr2 = qVarArr3;
                                        if (annotation instanceof zj.v) {
                                            aVar2.c(i16, type);
                                            boolean zEncoded2 = ((zj.v) annotation).encoded();
                                            Class<?> clsE2 = z.e(type);
                                            aVar2.f29757k = true;
                                            if (Iterable.class.isAssignableFrom(clsE2)) {
                                                if (!(type instanceof ParameterizedType)) {
                                                    throw z.j(method2, i16, clsE2.getSimpleName() + " must include generic type (e.g., " + clsE2.getSimpleName() + "<String>)", new Object[0]);
                                                }
                                                vVar2.e(z.d(0, (ParameterizedType) type), annotationArr4);
                                                pVar2 = new o(new q.l(zEncoded2));
                                            } else if (clsE2.isArray()) {
                                                vVar2.e(t.a.a(clsE2.getComponentType()), annotationArr4);
                                                pVar2 = new p(new q.l(zEncoded2));
                                            } else {
                                                vVar2.e(type, annotationArr4);
                                                oVar = new q.l<>(zEncoded2);
                                                i12 = i17;
                                                z10 = z13;
                                            }
                                            oVar = pVar2;
                                            i12 = i17;
                                            z10 = z13;
                                        } else {
                                            z10 = z13;
                                            if (annotation instanceof zj.u) {
                                                aVar2.c(i16, type);
                                                Class<?> clsE3 = z.e(type);
                                                aVar2.f29758l = true;
                                                if (!Map.class.isAssignableFrom(clsE3)) {
                                                    throw z.j(method2, i16, "@QueryMap parameter type must be Map.", new Object[0]);
                                                }
                                                Type typeF = z.f(type, clsE3);
                                                if (!(typeF instanceof ParameterizedType)) {
                                                    throw z.j(method2, i16, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                }
                                                ParameterizedType parameterizedType = (ParameterizedType) typeF;
                                                Type typeD = z.d(0, parameterizedType);
                                                if (String.class != typeD) {
                                                    throw z.j(method2, i16, "@QueryMap keys must be of type String: " + typeD, new Object[0]);
                                                }
                                                vVar2.e(z.d(1, parameterizedType), annotationArr4);
                                                oVar = new q.k<>(i16, method2, ((zj.u) annotation).encoded());
                                            } else if (annotation instanceof zj.i) {
                                                aVar2.c(i16, type);
                                                String strValue3 = ((zj.i) annotation).value();
                                                Class<?> clsE4 = z.e(type);
                                                if (Iterable.class.isAssignableFrom(clsE4)) {
                                                    if (!(type instanceof ParameterizedType)) {
                                                        throw z.j(method2, i16, clsE4.getSimpleName() + " must include generic type (e.g., " + clsE4.getSimpleName() + "<String>)", new Object[0]);
                                                    }
                                                    vVar2.e(z.d(0, (ParameterizedType) type), annotationArr4);
                                                    pVar = new o(new q.d(strValue3));
                                                } else if (clsE4.isArray()) {
                                                    vVar2.e(t.a.a(clsE4.getComponentType()), annotationArr4);
                                                    pVar = new p(new q.d(strValue3));
                                                } else {
                                                    vVar2.e(type, annotationArr4);
                                                    oVar = new q.d<>(strValue3);
                                                }
                                                oVar = pVar;
                                            } else if (annotation instanceof zj.j) {
                                                if (type == Headers.class) {
                                                    oVar = new q.f(method2, i16);
                                                } else {
                                                    aVar2.c(i16, type);
                                                    Class<?> clsE5 = z.e(type);
                                                    if (!Map.class.isAssignableFrom(clsE5)) {
                                                        throw z.j(method2, i16, "@HeaderMap parameter type must be Map.", new Object[0]);
                                                    }
                                                    Type typeF2 = z.f(type, clsE5);
                                                    if (!(typeF2 instanceof ParameterizedType)) {
                                                        throw z.j(method2, i16, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                    }
                                                    ParameterizedType parameterizedType2 = (ParameterizedType) typeF2;
                                                    Type typeD2 = z.d(0, parameterizedType2);
                                                    if (String.class != typeD2) {
                                                        throw z.j(method2, i16, "@HeaderMap keys must be of type String: " + typeD2, new Object[0]);
                                                    }
                                                    vVar2.e(z.d(1, parameterizedType2), annotationArr4);
                                                    oVar = new q.e<>(method2, i16);
                                                }
                                            } else if (annotation instanceof zj.c) {
                                                aVar2.c(i16, type);
                                                if (!aVar2.f29762p) {
                                                    throw z.j(method2, i16, "@Field parameters can only be used with form encoding.", new Object[0]);
                                                }
                                                zj.c cVar = (zj.c) annotation;
                                                String strValue4 = cVar.value();
                                                boolean zEncoded3 = cVar.encoded();
                                                aVar2.f29752f = true;
                                                Class<?> clsE6 = z.e(type);
                                                if (Iterable.class.isAssignableFrom(clsE6)) {
                                                    if (!(type instanceof ParameterizedType)) {
                                                        throw z.j(method2, i16, clsE6.getSimpleName() + " must include generic type (e.g., " + clsE6.getSimpleName() + "<String>)", new Object[0]);
                                                    }
                                                    vVar2.e(z.d(0, (ParameterizedType) type), annotationArr4);
                                                    pVar = new o(new q.b(strValue4, zEncoded3));
                                                } else if (clsE6.isArray()) {
                                                    vVar2.e(t.a.a(clsE6.getComponentType()), annotationArr4);
                                                    pVar = new p(new q.b(strValue4, zEncoded3));
                                                } else {
                                                    vVar2.e(type, annotationArr4);
                                                    oVar = new q.b<>(strValue4, zEncoded3);
                                                }
                                                oVar = pVar;
                                            } else if (annotation instanceof zj.d) {
                                                aVar2.c(i16, type);
                                                if (!aVar2.f29762p) {
                                                    throw z.j(method2, i16, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                                                }
                                                Class<?> clsE7 = z.e(type);
                                                if (!Map.class.isAssignableFrom(clsE7)) {
                                                    throw z.j(method2, i16, "@FieldMap parameter type must be Map.", new Object[0]);
                                                }
                                                Type typeF3 = z.f(type, clsE7);
                                                if (!(typeF3 instanceof ParameterizedType)) {
                                                    throw z.j(method2, i16, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                }
                                                ParameterizedType parameterizedType3 = (ParameterizedType) typeF3;
                                                Type typeD3 = z.d(0, parameterizedType3);
                                                if (String.class != typeD3) {
                                                    throw z.j(method2, i16, "@FieldMap keys must be of type String: " + typeD3, new Object[0]);
                                                }
                                                vVar2.e(z.d(1, parameterizedType3), annotationArr4);
                                                aVar2.f29752f = true;
                                                oVar = new q.c<>(i16, method2, ((zj.d) annotation).encoded());
                                            } else {
                                                i12 = i17;
                                                if (annotation instanceof zj.q) {
                                                    aVar2.c(i16, type);
                                                    if (!aVar2.f29763q) {
                                                        throw z.j(method2, i16, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                                                    }
                                                    zj.q qVar2 = (zj.q) annotation;
                                                    aVar2.f29753g = true;
                                                    String strValue5 = qVar2.value();
                                                    Class<?> clsE8 = z.e(type);
                                                    if (strValue5.isEmpty()) {
                                                        boolean zIsAssignableFrom = Iterable.class.isAssignableFrom(clsE8);
                                                        aVar = q.m.f29724a;
                                                        if (zIsAssignableFrom) {
                                                            if (!(type instanceof ParameterizedType)) {
                                                                throw z.j(method2, i16, clsE8.getSimpleName() + " must include generic type (e.g., " + clsE8.getSimpleName() + "<String>)", new Object[0]);
                                                            }
                                                            if (!MultipartBody.Part.class.isAssignableFrom(z.e(z.d(0, (ParameterizedType) type)))) {
                                                                throw z.j(method2, i16, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                            }
                                                            oVar = new o(aVar);
                                                        } else if (clsE8.isArray()) {
                                                            if (!MultipartBody.Part.class.isAssignableFrom(clsE8.getComponentType())) {
                                                                throw z.j(method2, i16, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                            }
                                                            oVar = new p(aVar);
                                                        } else if (!MultipartBody.Part.class.isAssignableFrom(clsE8)) {
                                                            throw z.j(method2, i16, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                        }
                                                    } else {
                                                        Headers headersOf = Headers.of(HttpHeaders.CONTENT_DISPOSITION, Q.e("form-data; name=\"", strValue5, "\""), "Content-Transfer-Encoding", qVar2.encoding());
                                                        if (Iterable.class.isAssignableFrom(clsE8)) {
                                                            if (!(type instanceof ParameterizedType)) {
                                                                throw z.j(method2, i16, clsE8.getSimpleName() + " must include generic type (e.g., " + clsE8.getSimpleName() + "<String>)", new Object[0]);
                                                            }
                                                            Type typeD4 = z.d(0, (ParameterizedType) type);
                                                            if (MultipartBody.Part.class.isAssignableFrom(z.e(typeD4))) {
                                                                throw z.j(method2, i16, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                            }
                                                            oVar = new o(new q.g(method2, i16, headersOf, vVar2.c(typeD4, annotationArr4, annotationArr2)));
                                                        } else if (clsE8.isArray()) {
                                                            Class<?> clsA = t.a.a(clsE8.getComponentType());
                                                            if (MultipartBody.Part.class.isAssignableFrom(clsA)) {
                                                                throw z.j(method2, i16, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                            }
                                                            oVar = new p(new q.g(method2, i16, headersOf, vVar2.c(clsA, annotationArr4, annotationArr2)));
                                                        } else {
                                                            if (MultipartBody.Part.class.isAssignableFrom(clsE8)) {
                                                                throw z.j(method2, i16, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                            }
                                                            oVar = new q.g(method2, i16, headersOf, vVar2.c(type, annotationArr4, annotationArr2));
                                                        }
                                                    }
                                                } else if (annotation instanceof zj.r) {
                                                    aVar2.c(i16, type);
                                                    if (!aVar2.f29763q) {
                                                        throw z.j(method2, i16, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                                                    }
                                                    aVar2.f29753g = true;
                                                    Class<?> clsE9 = z.e(type);
                                                    if (!Map.class.isAssignableFrom(clsE9)) {
                                                        throw z.j(method2, i16, "@PartMap parameter type must be Map.", new Object[0]);
                                                    }
                                                    Type typeF4 = z.f(type, clsE9);
                                                    if (!(typeF4 instanceof ParameterizedType)) {
                                                        throw z.j(method2, i16, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                    }
                                                    ParameterizedType parameterizedType4 = (ParameterizedType) typeF4;
                                                    Type typeD5 = z.d(0, parameterizedType4);
                                                    if (String.class != typeD5) {
                                                        throw z.j(method2, i16, "@PartMap keys must be of type String: " + typeD5, new Object[0]);
                                                    }
                                                    Type typeD6 = z.d(1, parameterizedType4);
                                                    if (MultipartBody.Part.class.isAssignableFrom(z.e(typeD6))) {
                                                        throw z.j(method2, i16, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                                                    }
                                                    aVar = new q.h<>(method2, i16, vVar2.c(typeD6, annotationArr4, annotationArr2), ((zj.r) annotation).encoding());
                                                } else if (annotation instanceof zj.a) {
                                                    aVar2.c(i16, type);
                                                    if (aVar2.f29762p || aVar2.f29763q) {
                                                        break loop2;
                                                    }
                                                    if (aVar2.f29754h) {
                                                        throw z.j(method2, i16, "Multiple @Body method annotations found.", new Object[0]);
                                                    }
                                                    try {
                                                        f<T, RequestBody> fVarC = vVar2.c(type, annotationArr4, annotationArr2);
                                                        aVar2.f29754h = true;
                                                        aVar = new q.a<>(method2, i16, fVarC);
                                                    } catch (RuntimeException e) {
                                                        throw z.k(method2, e, i16, "Unable to create @Body converter for %s", type);
                                                    }
                                                } else if (annotation instanceof zj.x) {
                                                    aVar2.c(i16, type);
                                                    Class<?> clsE10 = z.e(type);
                                                    for (int i21 = i16 - 1; i21 >= 0; i21--) {
                                                        q<?> qVar3 = aVar2.f29768v[i21];
                                                        if ((qVar3 instanceof q.o) && ((q.o) qVar3).f29726a.equals(clsE10)) {
                                                            throw z.j(method2, i16, "@Tag type " + clsE10.getName() + " is duplicate of parameter #" + (i21 + 1) + " and would always overwrite its value.", new Object[0]);
                                                        }
                                                    }
                                                    oVar = new q.o(clsE10);
                                                } else {
                                                    oVar = null;
                                                }
                                                oVar = aVar;
                                            }
                                            i12 = i17;
                                        }
                                    }
                                    if (oVar != null) {
                                        if (qVar != null) {
                                            throw z.j(method2, i16, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                                        }
                                        qVar = oVar;
                                    }
                                    i17 = i12 + 1;
                                    annotationArr3 = annotationArr;
                                    length3 = i18;
                                    length2 = i19;
                                    i15 = i20;
                                    str3 = str2;
                                    qVarArr3 = qVarArr2;
                                    z13 = z10;
                                }
                            }
                            i12 = i17;
                            str2 = str3;
                            qVarArr2 = qVarArr3;
                            z10 = z13;
                            if (oVar != null) {
                            }
                            i17 = i12 + 1;
                            annotationArr3 = annotationArr;
                            length3 = i18;
                            length2 = i19;
                            i15 = i20;
                            str3 = str2;
                            qVarArr3 = qVarArr2;
                            z13 = z10;
                        }
                    } else {
                        annotationArr = annotationArr3;
                        i10 = length2;
                        i11 = i15;
                        str = str3;
                        qVarArr = qVarArr3;
                        z7 = z13;
                        qVar = null;
                    }
                    if (qVar == null) {
                        if (z7) {
                            try {
                                if (z.e(type) == InterfaceC1188e.class) {
                                    aVar2.f29769w = true;
                                    qVar = null;
                                }
                            } catch (NoClassDefFoundError unused) {
                            }
                        }
                        throw z.j(method2, i16, "No Retrofit annotation found.", new Object[0]);
                    }
                    qVarArr[i16] = qVar;
                    i16++;
                    z12 = true;
                    annotationArr3 = annotationArr;
                    length2 = i10;
                    i15 = i11;
                    str3 = str;
                    z11 = false;
                }
                String str4 = str3;
                if (aVar2.f29764r == null && !aVar2.f29759m) {
                    throw z.i(method2, null, "Missing either @%s URL or @Url parameter.", aVar2.f29760n);
                }
                boolean z15 = aVar2.f29762p;
                if (!z15 && !aVar2.f29763q && !aVar2.f29761o && aVar2.f29754h) {
                    throw z.i(method2, null, "Non-body HTTP method cannot contain @Body.", new Object[0]);
                }
                if (z15 && !aVar2.f29752f) {
                    throw z.i(method2, null, "Form-encoded method must contain at least one @Field.", new Object[0]);
                }
                if (aVar2.f29763q && !aVar2.f29753g) {
                    throw z.i(method2, null, "Multipart method must contain at least one @Part.", new Object[0]);
                }
                t tVar2 = new t(aVar2);
                Type genericReturnType2 = method.getGenericReturnType();
                if (z.g(genericReturnType2)) {
                    throw z.i(method, null, "Method return type must not include a type variable or wildcard: %s", genericReturnType2);
                }
                if (genericReturnType2 == Void.TYPE) {
                    throw z.i(method, null, "Service methods cannot return void.", new Object[0]);
                }
                Annotation[] annotations = method.getAnnotations();
                boolean z16 = tVar2.f29747k;
                if (z16) {
                    Type[] genericParameterTypes = method.getGenericParameterTypes();
                    Type typeD7 = ((ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]).getActualTypeArguments()[0];
                    if (typeD7 instanceof WildcardType) {
                        typeD7 = ((WildcardType) typeD7).getLowerBounds()[0];
                    }
                    if (z.e(typeD7) == u.class && (typeD7 instanceof ParameterizedType)) {
                        typeD7 = z.d(0, (ParameterizedType) typeD7);
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    genericReturnType = new z.b(null, b.class, typeD7);
                    if (!z.h(annotations, x.class)) {
                        Annotation[] annotationArr5 = new Annotation[annotations.length + 1];
                        annotationArr5[0] = y.b;
                        System.arraycopy(annotations, 0, annotationArr5, 1, annotations.length);
                        annotations = annotationArr5;
                    }
                } else {
                    genericReturnType = method.getGenericReturnType();
                    z4 = false;
                }
                try {
                    c<?, ?> cVarA = vVar.a(genericReturnType, annotations);
                    Type typeB = cVarA.b();
                    if (typeB == Response.class) {
                        throw z.i(method, null, "'" + z.e(typeB).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
                    }
                    if (typeB == u.class) {
                        throw z.i(method, null, "Response must include generic type (e.g., Response<String>)", new Object[0]);
                    }
                    if (tVar2.f29741c.equals(str4) && !Void.class.equals(typeB)) {
                        throw z.i(method, null, "HEAD method must use Void as response type.", new Object[0]);
                    }
                    try {
                        f<ResponseBody, T> fVarD = vVar.d(typeB, method.getAnnotations());
                        Call.Factory factory = vVar.b;
                        return !z16 ? new i.a(tVar2, factory, fVarD, cVarA) : z4 ? new i.c(tVar2, factory, fVarD, cVarA) : new i.b(tVar2, factory, fVarD, cVarA);
                    } catch (RuntimeException e2) {
                        throw z.i(method, e2, "Unable to create converter for %s", typeB);
                    }
                } catch (RuntimeException e4) {
                    throw z.i(method, e4, "Unable to create call adapter for %s", genericReturnType);
                }
            }
            Annotation annotation2 = annotationArr2[i14];
            if (annotation2 instanceof zj.b) {
                aVar2.b("DELETE", ((zj.b) annotation2).value(), false);
            } else if (annotation2 instanceof zj.f) {
                aVar2.b("GET", ((zj.f) annotation2).value(), false);
            } else if (annotation2 instanceof zj.g) {
                aVar2.b("HEAD", ((zj.g) annotation2).value(), false);
            } else if (annotation2 instanceof zj.n) {
                aVar2.b("PATCH", ((zj.n) annotation2).value(), true);
            } else if (annotation2 instanceof zj.o) {
                aVar2.b("POST", ((zj.o) annotation2).value(), true);
            } else if (annotation2 instanceof zj.p) {
                aVar2.b("PUT", ((zj.p) annotation2).value(), true);
            } else if (annotation2 instanceof zj.m) {
                aVar2.b("OPTIONS", ((zj.m) annotation2).value(), false);
            } else if (annotation2 instanceof zj.h) {
                zj.h hVar = (zj.h) annotation2;
                aVar2.b(hVar.method(), hVar.path(), hVar.hasBody());
            } else if (annotation2 instanceof zj.k) {
                String[] strArrValue = ((zj.k) annotation2).value();
                if (strArrValue.length == 0) {
                    throw z.i(method2, null, "@Headers annotation is empty.", new Object[0]);
                }
                Headers.Builder builder = new Headers.Builder();
                int length4 = strArrValue.length;
                int i22 = 0;
                while (i22 < length4) {
                    String str5 = strArrValue[i22];
                    int iIndexOf = str5.indexOf(58);
                    if (iIndexOf == i13 || iIndexOf == 0 || iIndexOf == str5.length() - 1) {
                        break loop0;
                    }
                    String strSubstring = str5.substring(0, iIndexOf);
                    String strTrim = str5.substring(iIndexOf + 1).trim();
                    if ("Content-Type".equalsIgnoreCase(strSubstring)) {
                        try {
                            aVar2.f29766t = MediaType.get(strTrim);
                        } catch (IllegalArgumentException e7) {
                            throw z.i(method2, e7, "Malformed content type: %s", strTrim);
                        }
                    } else {
                        builder.add(strSubstring, strTrim);
                    }
                    i22++;
                    i13 = -1;
                }
                aVar2.f29765s = builder.build();
            } else if (annotation2 instanceof zj.l) {
                if (aVar2.f29762p) {
                    throw z.i(method2, null, "Only one encoding annotation is allowed.", new Object[0]);
                }
                aVar2.f29763q = true;
            } else if (!(annotation2 instanceof zj.e)) {
                continue;
            } else {
                if (aVar2.f29763q) {
                    throw z.i(method2, null, "Only one encoding annotation is allowed.", new Object[0]);
                }
                aVar2.f29762p = true;
            }
            i14++;
            i13 = -1;
        }
    }

    @Nullable
    public abstract T a(Object[] objArr);
}
