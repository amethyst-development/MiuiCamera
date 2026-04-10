package oe;

import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import com.google.common.net.HttpHeaders;
import com.xiaomi.okdownload.core.connection.a;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import pe.C3156a;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pattern f27224f = Pattern.compile("attachment;\\s*filename\\s*=\\s*\"([^\"]*)\"");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pattern f27225g = Pattern.compile("attachment;\\s*filename\\s*=\\s*(.*)");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f27226a;

    @IntRange(from = -1)
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public String f27227c;

    @Nullable
    public String d;
    public int e;

    @Nullable
    public static String a(a.InterfaceC0280a interfaceC0280a) throws IOException {
        String strGroup;
        String strF = interfaceC0280a.f(HttpHeaders.CONTENT_DISPOSITION);
        if (strF == null) {
            return null;
        }
        try {
            Matcher matcher = f27224f.matcher(strF);
            if (matcher.find()) {
                strGroup = matcher.group(1);
            } else {
                Matcher matcher2 = f27225g.matcher(strF);
                strGroup = matcher2.find() ? matcher2.group(1) : null;
            }
            if (strGroup != null && strGroup.contains("../")) {
                throw new C3156a("The filename [" + strGroup + "] from the response is not allowable, because it contains '../', which can raise the directory traversal vulnerability");
            }
            return strGroup;
        } catch (IllegalStateException unused) {
            return null;
        }
    }
}
