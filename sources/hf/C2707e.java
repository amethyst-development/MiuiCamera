package hf;

import java.io.File;
import java.io.IOException;

/* JADX INFO: renamed from: hf.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public class C2707e extends IOException {
    public C2707e(File file, File file2, String str) {
        kotlin.jvm.internal.l.f(file, "file");
        StringBuilder sb2 = new StringBuilder(file.toString());
        if (file2 != null) {
            sb2.append(" -> " + file2);
        }
        if (str != null) {
            sb2.append(": ".concat(str));
        }
        String string = sb2.toString();
        kotlin.jvm.internal.l.e(string, "toString(...)");
        super(string);
    }
}
