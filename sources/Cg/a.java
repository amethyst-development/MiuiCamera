package Cg;

import com.google.android.exoplayer2.C;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f1783a = new a();
    public static final Charset b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Charset f1784c;
    public static volatile Charset d;
    public static volatile Charset e;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        kotlin.jvm.internal.l.e(charsetForName, "forName(...)");
        b = charsetForName;
        kotlin.jvm.internal.l.e(Charset.forName(C.UTF16_NAME), "forName(...)");
        kotlin.jvm.internal.l.e(Charset.forName("UTF-16BE"), "forName(...)");
        kotlin.jvm.internal.l.e(Charset.forName(C.UTF16LE_NAME), "forName(...)");
        Charset charsetForName2 = Charset.forName(C.ASCII_NAME);
        kotlin.jvm.internal.l.e(charsetForName2, "forName(...)");
        f1784c = charsetForName2;
        kotlin.jvm.internal.l.e(Charset.forName(C.ISO88591_NAME), "forName(...)");
    }
}
