package L2;

import java.io.File;
import java.io.FileFilter;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j implements FileFilter {
    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        if (!file.isFile()) {
            return false;
        }
        String name = file.getName();
        kotlin.jvm.internal.l.e(name, "getName(...)");
        if (!Cg.p.Q(name, "black", false)) {
            return false;
        }
        String name2 = file.getName();
        kotlin.jvm.internal.l.e(name2, "getName(...)");
        return Cg.m.H(name2, ".webp", true);
    }
}
