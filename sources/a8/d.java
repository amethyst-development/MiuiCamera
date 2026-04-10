package a8;

import android.text.TextUtils;
import android.widget.TextView;
import e8.C2263b;
import java.lang.ref.WeakReference;
import java.util.Locale;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f10775a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Locale f10776c;
    public String d;
    public String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c8.e f10777f;

    public d(i taskManager, String jsonUrl) {
        l.f(taskManager, "taskManager");
        l.f(jsonUrl, "jsonUrl");
        this.f10775a = taskManager;
        this.b = jsonUrl;
        this.f10776c = Locale.getDefault();
        this.d = "";
    }

    public final void a(TextView textView) throws C1166a {
        l.f(textView, "textView");
        if (TextUtils.isEmpty(this.e)) {
            throw new C1166a("request require stringId");
        }
        C2263b c2263b = new C2263b(new WeakReference(textView));
        String str = this.e;
        l.c(str);
        String str2 = this.d;
        Locale locale = this.f10776c;
        l.e(locale, "locale");
        this.f10775a.a(new c8.d(c2263b, this.b, str, str2, locale, this.f10777f));
    }

    public final void b() {
        Ag.c cVar = new Ag.c();
        String str = this.e;
        l.c(str);
        String str2 = this.d;
        Locale locale = this.f10776c;
        l.e(locale, "locale");
        this.f10775a.a(new c8.d(cVar, this.b, str, str2, locale, this.f10777f));
    }
}
