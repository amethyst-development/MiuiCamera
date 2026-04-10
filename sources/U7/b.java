package U7;

import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CharsetDecoder f8778a = StandardCharsets.UTF_8.newDecoder();
    public static final CharsetDecoder b = Charset.forName("CESU8").newDecoder();
}
