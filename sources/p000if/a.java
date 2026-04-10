package p000if;

import Ae.b;
import java.nio.file.Path;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends b {
    public static String u(Path path) {
        l.f(path, "<this>");
        Path fileName = path.getFileName();
        String string = fileName != null ? fileName.toString() : null;
        return string == null ? "" : string;
    }
}
