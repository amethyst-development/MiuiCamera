package J6;

import java.io.Serializable;
import y6.EnumC3669J;

/* JADX INFO: loaded from: classes2.dex */
public final class w implements Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final w f4033h = new w(Boolean.TRUE, null, null, null, null, null, null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final w f4034i = new w(Boolean.FALSE, null, null, null, null, null, null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final w f4035j = new w(null, null, null, null, null, null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f4036a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f4037c;
    public final String d;
    public final transient a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final EnumC3669J f4038f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final EnumC3669J f4039g;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final R6.j f4040a;
        public final boolean b;

        public a(R6.j jVar, boolean z4) {
            this.f4040a = jVar;
            this.b = z4;
        }
    }

    public w(Boolean bool, String str, Integer num, String str2, a aVar, EnumC3669J enumC3669J, EnumC3669J enumC3669J2) {
        this.f4036a = bool;
        this.b = str;
        this.f4037c = num;
        this.d = (str2 == null || str2.isEmpty()) ? null : str2;
        this.e = aVar;
        this.f4038f = enumC3669J;
        this.f4039g = enumC3669J2;
    }

    public static w a(Boolean bool, String str, Integer num, String str2) {
        return (str == null && num == null && str2 == null) ? bool == null ? f4035j : bool.booleanValue() ? f4033h : f4034i : new w(bool, str, num, str2, null, null, null);
    }

    public final w b(a aVar) {
        return new w(this.f4036a, this.b, this.f4037c, this.d, aVar, this.f4038f, this.f4039g);
    }
}
