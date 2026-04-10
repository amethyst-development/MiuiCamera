package n9;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.Locale;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: n9.G, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3014G extends Lambda implements lf.l<String, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3015H f26706a;
    public final /* synthetic */ Locale b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3014G(C3015H c3015h, Locale locale) {
        super(1);
        this.f26706a = c3015h;
        this.b = locale;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final Boolean invoke(String str) {
        String it = str;
        kotlin.jvm.internal.l.e(it, "it");
        Object obj = Cg.p.h0(it, new String[]{"-"}, 0, 6).get(0);
        String language = this.b.getLanguage();
        kotlin.jvm.internal.l.e(language, "locale.language");
        this.f26706a.getClass();
        String lowerCase = language.toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.l.e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        int iHashCode = lowerCase.hashCode();
        if (iHashCode != 3325) {
            if (iHashCode != 3355) {
                if (iHashCode == 3856 && lowerCase.equals("yi")) {
                    language = "ji";
                }
            } else if (lowerCase.equals(TtmlNode.ATTR_ID)) {
                language = "in";
            }
        } else if (lowerCase.equals("he")) {
            language = "iw";
        }
        return Boolean.valueOf(kotlin.jvm.internal.l.a(obj, language));
    }
}
