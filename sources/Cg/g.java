package Cg;

import java.io.Serializable;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Pattern f1797a;

    public static final class a {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public g(String str) {
        Pattern patternCompile = Pattern.compile(str);
        kotlin.jvm.internal.l.e(patternCompile, "compile(...)");
        this.f1797a = patternCompile;
    }

    public final boolean a(String input) {
        kotlin.jvm.internal.l.f(input, "input");
        return this.f1797a.matcher(input).matches();
    }

    public final String toString() {
        String string = this.f1797a.toString();
        kotlin.jvm.internal.l.e(string, "toString(...)");
        return string;
    }

    public g(String str, int i10) {
        h[] hVarArr = h.f1798a;
        Pattern patternCompile = Pattern.compile(str, 66);
        kotlin.jvm.internal.l.e(patternCompile, "compile(...)");
        this.f1797a = patternCompile;
    }
}
