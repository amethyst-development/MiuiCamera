package vj;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.LinkedHashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;

/* JADX INFO: loaded from: classes8.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Method f29740a;
    public final HttpUrl b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29741c;

    @Nullable
    public final String d;

    @Nullable
    public final Headers e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final MediaType f29742f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f29743g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f29744h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f29745i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final q<?>[] f29746j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f29747k;

    public static final class a {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final Pattern f29748x = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final Pattern f29749y = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final v f29750a;
        public final Method b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Annotation[] f29751c;
        public final Annotation[][] d;
        public final Type[] e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f29752f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f29753g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f29754h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f29755i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f29756j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f29757k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f29758l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f29759m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        @Nullable
        public String f29760n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f29761o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f29762p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f29763q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        @Nullable
        public String f29764r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        @Nullable
        public Headers f29765s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        @Nullable
        public MediaType f29766t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        @Nullable
        public LinkedHashSet f29767u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        @Nullable
        public q<?>[] f29768v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public boolean f29769w;

        public a(v vVar, Method method) {
            this.f29750a = vVar;
            this.b = method;
            this.f29751c = method.getAnnotations();
            this.e = method.getGenericParameterTypes();
            this.d = method.getParameterAnnotations();
        }

        public static Class<?> a(Class<?> cls) {
            return Boolean.TYPE == cls ? Boolean.class : Byte.TYPE == cls ? Byte.class : Character.TYPE == cls ? Character.class : Double.TYPE == cls ? Double.class : Float.TYPE == cls ? Float.class : Integer.TYPE == cls ? Integer.class : Long.TYPE == cls ? Long.class : Short.TYPE == cls ? Short.class : cls;
        }

        public final void b(String str, String str2, boolean z4) {
            String str3 = this.f29760n;
            Method method = this.b;
            if (str3 != null) {
                throw z.i(method, null, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
            }
            this.f29760n = str;
            this.f29761o = z4;
            if (str2.isEmpty()) {
                return;
            }
            int iIndexOf = str2.indexOf(63);
            Pattern pattern = f29748x;
            if (iIndexOf != -1 && iIndexOf < str2.length() - 1) {
                String strSubstring = str2.substring(iIndexOf + 1);
                if (pattern.matcher(strSubstring).find()) {
                    throw z.i(method, null, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", strSubstring);
                }
            }
            this.f29764r = str2;
            Matcher matcher = pattern.matcher(str2);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (matcher.find()) {
                linkedHashSet.add(matcher.group(1));
            }
            this.f29767u = linkedHashSet;
        }

        public final void c(int i10, Type type) {
            if (z.g(type)) {
                throw z.j(this.b, i10, "Parameter type must not include a type variable or wildcard: %s", type);
            }
        }
    }

    public t(a aVar) {
        this.f29740a = aVar.b;
        this.b = aVar.f29750a.f29772c;
        this.f29741c = aVar.f29760n;
        this.d = aVar.f29764r;
        this.e = aVar.f29765s;
        this.f29742f = aVar.f29766t;
        this.f29743g = aVar.f29761o;
        this.f29744h = aVar.f29762p;
        this.f29745i = aVar.f29763q;
        this.f29746j = aVar.f29768v;
        this.f29747k = aVar.f29769w;
    }
}
