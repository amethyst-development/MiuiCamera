package L2;

import java.io.File;
import java.io.FileFilter;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements FileFilter {
    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        if (file.isFile()) {
            String name = file.getName();
            kotlin.jvm.internal.l.e(name, "getName(...)");
            if (Cg.m.H(name, ".webp", true)) {
                return true;
            }
        }
        return false;
    }
}
