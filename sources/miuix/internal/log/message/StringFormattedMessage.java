package miuix.internal.log.message;

import Xh.a;
import Yh.a;
import java.util.Formatter;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class StringFormattedMessage extends a {
    public final Yh.a b;

    public StringFormattedMessage() {
        Locale locale = Locale.US;
        Yh.a aVar = new Yh.a();
        a.C0154a c0154a = new a.C0154a();
        aVar.f10398a = c0154a;
        new Formatter(c0154a, locale);
        this.b = aVar;
    }

    @Override // Xh.a
    public final void a() {
        this.b.f10398a.getClass();
    }
}
