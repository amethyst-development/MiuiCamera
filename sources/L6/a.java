package L6;

import J6.AbstractC0891a;
import R6.w;
import java.io.Serializable;
import java.text.DateFormat;
import java.util.Locale;
import java.util.TimeZone;
import z6.C3740a;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final TimeZone f4759h = TimeZone.getTimeZone("UTC");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a7.o f4760a;
    public final R6.r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC0891a f4761c;
    public final w.a d;
    public final DateFormat e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Locale f4762f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C3740a f4763g;

    public a(R6.r rVar, AbstractC0891a abstractC0891a, a7.o oVar, DateFormat dateFormat, Locale locale, C3740a c3740a, w.a aVar) {
        this.b = rVar;
        this.f4761c = abstractC0891a;
        this.f4760a = oVar;
        this.e = dateFormat;
        this.f4762f = locale;
        this.f4763g = c3740a;
        this.d = aVar;
    }
}
