package Z6;

import java.io.File;
import java.io.IOException;
import z6.AbstractC3745f;

/* JADX INFO: renamed from: Z6.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1144o extends P<File> {
    public C1144o() {
        super(File.class);
    }

    @Override // J6.n
    public final void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
        abstractC3745f.O(((File) obj).getAbsolutePath());
    }
}
